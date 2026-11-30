# This Source Code Form is subject to the terms of the Mozilla Public
# License, v. 2.0. If a copy of the MPL was not distributed with this
# file, You can obtain one at https://mozilla.org/MPL/2.0/.
"""Crops and contact sheets for reading page scans by eye.

  scans.py crop IMG X0 Y0 X1 Y1 [--scale S] [-o OUT]
      one region, in the image's own pixels, enlarged (default 2×), greyscale
  scans.py row OUT X0 Y0 X1 Y1 IMG... [--scale S]
      the same region of several images side by side: the heading cells of
      a run of folios, or one word wherever it occurs, to compare glyphs
  scans.py stack OUT IMG... [--box X0 Y0 X1 Y1] [--width W]
      whole images (or one region of each) one under another, labelled with
      their file names: a few folios per view
  scans.py line IMG N [--at F] [--half W] [--scale S] [-o OUT]
      the N-th text line of a page (1-based, found by the rows' ink), around
      the fraction F of its width (default the whole line): where an OCR
      file puts a word (its line number and its offset over the line's
      length), to read it on the scan; prints the number of lines found

Small woodblock scans (KP folios are 2550 px wide) need crops enlarged 3–6×
before a vowel sign can be told apart; see docs/sources/mansions.md for the
ཆུཾད/ཆོད and ཁྲུཾད/ཁྲོད cases. Needs Pillow.
"""
import argparse
from pathlib import Path

from PIL import Image, ImageDraw


def grey(path):
    return Image.open(path).convert("L")


def enlarge(im, scale):
    return im.resize((int(im.width * scale), int(im.height * scale)), Image.LANCZOS)


def crop(args):
    out = args.o or f"{Path(args.img).stem}_crop.png"
    enlarge(grey(args.img).crop(tuple(args.box)), args.scale).save(out)
    print(out)


def row(args):
    tiles = [enlarge(grey(p).crop(tuple(args.box)), args.scale) for p in args.imgs]
    gap = 20
    sheet = Image.new("L", (sum(t.width for t in tiles) + gap * len(tiles), max(t.height for t in tiles)), 255)
    x = 0
    for t in tiles:
        sheet.paste(t, (x, 0))
        x += t.width + gap
    sheet.save(args.out)
    print(args.out, sheet.size)


def stack(args):
    tiles = []
    for p in args.imgs:
        im = grey(p)
        if args.box:
            im = im.crop(tuple(args.box))
        im = im.resize((args.width, int(im.height * args.width / im.width)), Image.LANCZOS)
        tiles.append((Path(p).stem, im))
    margin, gap = 110, 20
    sheet = Image.new("L", (args.width + margin, sum(t.height + gap for _, t in tiles)), 255)
    draw = ImageDraw.Draw(sheet)
    y = 0
    for name, t in tiles:
        sheet.paste(t, (margin, y))
        draw.text((8, y + t.height // 2), name, fill=0)
        y += t.height + gap
    sheet.save(args.out)
    print(args.out, sheet.size)


def text_lines(im, min_ink=0.01, min_height=15):
    """The (top, bottom) rows of each text line: runs of rows with ink on more than min_ink of the width.
    Columns inked down most of the page (a binding edge, a scanner's bar) are left out of the count."""
    w, h = im.size
    px = im.load()
    cols = [x for x in range(0, w, 2) if sum(1 for y in range(0, h, 4) if px[x, y] < 128) * 4 < h / 2]
    rows = [sum(1 for x in cols if px[x, y] < 128) > len(cols) * min_ink for y in range(h)]
    lines, top = [], None
    for y, inked in enumerate(rows + [False]):
        if inked and top is None:
            top = y
        elif not inked and top is not None:
            if y - top > min_height:
                lines.append((top, y))
            top = None
    return lines


def valley_lines(im, frac=0.35, min_height=15):
    """Text lines where the gaps between them are never clean (tall stacks, vowels and frame rules keep
    some ink in every row, as on the 8280 px Taikhang scans): the row profile smoothed over about 1% of
    the height, cut where it falls below frac of its 90th percentile; bands much thinner than the median
    line (the frame's rules) are left out."""
    w, h = im.size
    px = im.load()
    cols = [x for x in range(0, w, 2) if sum(1 for y in range(0, h, 4) if px[x, y] < 128) * 4 < h / 2]
    prof = [sum(1 for x in cols if px[x, y] < 128) / max(1, len(cols)) for y in range(h)]
    k = max(1, h // 100)
    smooth = [sum(prof[max(0, y - k): y + k + 1]) / len(prof[max(0, y - k): y + k + 1]) for y in range(h)]
    level = sorted(smooth)[int(0.9 * (h - 1))] * frac
    bands, top = [], None
    for y, v in enumerate(smooth + [0.0]):
        if v > level and top is None:
            top = y
        elif v <= level and top is not None:
            if y - top > min_height:
                bands.append((top, y))
            top = None
    if not bands:
        return bands
    median = sorted(b - a for a, b in bands)[len(bands) // 2]
    return [(a, b) for a, b in bands if b - a >= 0.75 * median]


def line_crop(im, n, at=None, half=350, scale=1):
    """The n-th text line of a grey page image, around the fraction `at` of its width: (crop, number of lines).
    Where the clean-gap count finds fewer than three lines, the valleys of the row profile part them."""
    lines = text_lines(im)
    if len(lines) < 3:
        lines = valley_lines(im) or lines
    if not 1 <= n <= len(lines):
        raise SystemExit(f"line {n} asked, {len(lines)} found: {lines}")
    top, bottom = lines[n - 1]
    px = im.load()
    cols = [x for x in range(im.width) if any(px[x, y] < 128 for y in range(top, bottom, 3))]
    x0, x1 = cols[0], cols[-1]
    if at is not None:
        mid = int(x0 + at * (x1 - x0))
        x0, x1 = max(0, mid - half), min(im.width, mid + half)
    return enlarge(im.crop((x0, max(0, top - 25), x1, min(im.height, bottom + 25))), scale), len(lines)


def line(args):
    crop_, n_lines = line_crop(grey(args.img), args.n, args.at, args.half, args.scale)
    out = args.o or f"{Path(args.img).stem}_line{args.n}.png"
    crop_.save(out)
    print(out, n_lines, "lines")


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    sub = ap.add_subparsers(dest="cmd", required=True)
    c = sub.add_parser("crop")
    c.add_argument("img")
    c.add_argument("box", nargs=4, type=int)
    c.add_argument("--scale", type=float, default=2)
    c.add_argument("-o")
    c.set_defaults(fn=crop)
    r = sub.add_parser("row")
    r.add_argument("out")
    r.add_argument("box", nargs=4, type=int)
    r.add_argument("imgs", nargs="+")
    r.add_argument("--scale", type=float, default=1.4)
    r.set_defaults(fn=row)
    s = sub.add_parser("stack")
    s.add_argument("out")
    s.add_argument("imgs", nargs="+")
    s.add_argument("--box", nargs=4, type=int)
    s.add_argument("--width", type=int, default=2000)
    s.set_defaults(fn=stack)
    l = sub.add_parser("line")
    l.add_argument("img")
    l.add_argument("n", type=int)
    l.add_argument("--at", type=float)
    l.add_argument("--half", type=int, default=350)
    l.add_argument("--scale", type=float, default=1)
    l.add_argument("-o")
    l.set_defaults(fn=line)
    args = ap.parse_args()
    args.fn(args)


if __name__ == "__main__":
    main()
