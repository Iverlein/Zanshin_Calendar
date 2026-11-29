# This Source Code Form is subject to the terms of the Mozilla Public
# License, v. 2.0. If a copy of the MPL was not distributed with this
# file, You can obtain one at https://mozilla.org/MPL/2.0/.
"""Where a reader's page text differs from a corpus passage, and the scan cut at each place.

  align_flags.py flags PASSAGE_ID READER.txt [--nth K] [--json]
  align_flags.py sheet PASSAGE_ID READER.txt IMG OUTPREFIX [--nth K] [--half PX] [--scale S] [--per N] [--shift D]

PASSAGE_ID is a passage of the pool (`kb.py passage`); its quoted text, the
blockquote under the K-th place it is quoted at (default the first), is
aligned syllable by syllable (difflib, the syllables of disagree.py) with
READER.txt, a page as hf_read.py writes it (Yigdzin-1 or MITRA). Where the
page is longer than the passage (header, page number, the next passage) the
reader's text outside the stretch that matches the passage is left out, and
so are figures in brackets and Tibetan numerals, which no print has.

`flags` lists every differing place: its number, the reader's line and the
fraction of that line's length it lies at (by letters, from the left of the
line's first letter to its last), the passage's syllables and the reader's.
`sheet` cuts each place from IMG with the line crop of scans.py (`line --at
F --half PX`) and stacks the crops, labelled, into OUTPREFIX-1.png,
OUTPREFIX-2.png, ... of N tiles (default 10). The reader's line numbers
count the text's lines; if the page has a header or a woodcut the scan's lines
are shifted against them: say so with --shift D (scan line = reader line + D),
found from the first sheet; where the line counts differ both are printed.
The labels carry numbers only (the default font has no Tibetan): the key is
the `flags` list. Where reader and passage agree, both can still be wrong.
"""
import argparse
import difflib
import json
import re
import subprocess
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).parent))
from disagree import joined, tokens  # noqa: E402

KB = Path(__file__).parent / "kb.py"


def passage_text(pid, nth=1, root="."):
    """The blockquote under the nth place the pool quotes the passage at."""
    out = subprocess.run([sys.executable, str(KB), "--json", "--root", root, "passage", pid],
                         capture_output=True, text=True, check=True).stdout
    quoted = json.loads(out)["quoted"]
    if len(quoted) < nth:
        sys.exit(f"{pid}: quoted in {len(quoted)} place(s), no number {nth}")
    q = quoted[nth - 1]
    body = []
    lines = (Path(root) / q["file"]).read_text().splitlines()
    # kb.py counts a corpus file's lines after its frontmatter
    skip = lines.index("---", 1) + 1 if lines and lines[0] == "---" else 0
    for line in lines[skip + q["line"]:]:
        if line.startswith("#"):
            break
        if line.startswith(">"):
            body.append(line[1:].strip())
    if not body:
        sys.exit(f"{pid}: no blockquote under {q['file']}:{q['line']}")
    return "\n".join(body)


def clean(text):
    """Figures in brackets and numerals out: they are the corpus's own, not the print's."""
    return re.sub(r"[༠-༩]+", " ", re.sub(r"[(༼][^)༽]*[)༽]?", " ", text))


def align(passage, reader):
    """(flags, number of the reader's lines): flags are dicts of n, line, frac, passage, reader, before, after."""
    a = [s for s, _ in tokens(clean(passage))]
    rt = tokens(reader)
    b = [s for s, _ in rt]
    anchors = [m for m in difflib.SequenceMatcher(None, a, b, autojunk=False).get_matching_blocks() if m.size >= 3]
    if not anchors:
        sys.exit("the reader's text and the passage share no run of 3 syllables")
    a0, a1 = anchors[0].a, anchors[-1].a + anchors[-1].size
    b0, b1 = anchors[0].b, anchors[-1].b + anchors[-1].size
    width = {}
    for s, n in rt:
        width[n] = width.get(n, 0) + len(s) + 1
    flags = []
    for tag, i1, i2, j1, j2 in difflib.SequenceMatcher(None, a[a0:a1], b[b0:b1], autojunk=False).get_opcodes():
        i1, i2, j1, j2 = a0 + i1, a0 + i2, b0 + j1, b0 + j2
        if tag == "equal" or joined(a[i1:i2]) == joined(b[j1:j2]):
            continue
        j = min(j1, len(rt) - 1)
        line = rt[j][1]
        first = next(k for k, (_, n) in enumerate(rt) if n == line)
        left = sum(len(s) + 1 for s, _ in rt[first:j])
        mid = left + sum(len(s) + 1 for s, _ in rt[j:max(j + 1, j2)]) / 2
        flags.append({"n": len(flags) + 1, "line": line, "frac": round(mid / width[line], 3),
                      "passage": "་".join(a[i1:i2]) or "∅", "reader": "་".join(b[j1:j2]) or "∅",
                      "before": "་".join(a[max(0, i1 - 3):i1]), "after": "་".join(a[i2:i2 + 3])})
    return flags, max(n for _, n in rt)


def show(flags):
    for f in flags:
        print(f"{f['n']:3d}. line {f['line']} @{f['frac']:.2f}: {f['before']} [{f['passage']}] {f['after']}   reader: {f['reader']}")


def sheet(flags, img, prefix, half, scale, per, shift, reader_lines):
    import scans
    from PIL import Image, ImageDraw
    im = scans.grey(img)
    n_scan = len(scans.text_lines(im))
    if n_scan != reader_lines:
        print(f"# the reader has {reader_lines} lines, the scan {n_scan}: --shift if they are offset", file=sys.stderr)
    for k in range(0, len(flags), per):
        tiles = []
        for f in flags[k:k + per]:
            n = min(max(1, f["line"] + shift), n_scan)
            crop, _ = scans.line_crop(im, n, f["frac"], half, scale)
            tiles.append((f"{f['n']}. line {f['line']} (scan {n}) @{f['frac']:.2f}", crop))
        head = 22
        out = Image.new("L", (max(c.width for _, c in tiles), sum(c.height + head for _, c in tiles)), 255)
        draw, y = ImageDraw.Draw(out), 0
        for label, c in tiles:
            draw.text((4, y + 4), label, fill=0)
            out.paste(c, (0, y + head))
            y += c.height + head
        path = f"{prefix}-{k // per + 1}.png"
        out.save(path)
        print(path, f"flags {flags[k]['n']}-{flags[k + len(tiles) - 1]['n']}")


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    sub = ap.add_subparsers(dest="cmd", required=True)
    for name in ("flags", "sheet"):
        p = sub.add_parser(name)
        p.add_argument("passage")
        p.add_argument("reader")
        if name == "sheet":
            p.add_argument("img")
            p.add_argument("prefix")
            p.add_argument("--half", type=int, default=350)
            p.add_argument("--scale", type=float, default=1.5)
            p.add_argument("--per", type=int, default=10)
            p.add_argument("--shift", type=int, default=0)
        else:
            p.add_argument("--json", action="store_true")
        p.add_argument("--nth", type=int, default=1)
        p.add_argument("--root", default=".")
    args = ap.parse_args()
    flags, reader_lines = align(passage_text(args.passage, args.nth, args.root), Path(args.reader).read_text())
    if args.cmd == "flags":
        if args.json:
            print(json.dumps(flags, ensure_ascii=False, indent=1))
        else:
            show(flags)
        print(f"# {len(flags)} places", file=sys.stderr)
    elif flags:
        sheet(flags, args.img, args.prefix, args.half, args.scale, args.per, args.shift, reader_lines)


if __name__ == "__main__":
    main()
