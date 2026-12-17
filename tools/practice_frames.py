#!/usr/bin/env python3
# This Source Code Form is subject to the terms of the Mozilla Public
# License, v. 2.0. If a copy of the MPL was not distributed with this
# file, You can obtain one at https://mozilla.org/MPL/2.0/.
"""The painted frames of the practice days and the festivals (SPEC §10.3, §10.4, ROADMAP T6.1–T6.4) into the app.

The paintings are kept in art/practice/, art/festivals/ and art/kyureki/ (the
旧暦 festivals, kyureki_<romaji>) as they came, in
lossless WebP, each with an alpha channel or on a flat key colour (magenta by
default). The script keys the background out (removing the key's spill from
the soft edges), takes the part of the painting its frame uses, clears the
plain disc round the numeral to a faint glow, and writes
app/src/main/res/drawable-nodpi/<name>.webp (practice_8, festival_losar, kyureki_tanabata …);
``sheet`` renders a contact sheet of the results on four page colours with
the numeral in each.

    python3 tools/practice_frames.py cut art/practice art/festivals art/kyureki [--key ff00ff] [--only festival_]
    python3 tools/practice_frames.py sheet <out.png> [--src <dir of webp>] [--only festival_]
"""

from __future__ import annotations

import argparse
import sys
from pathlib import Path

import numpy as np
from PIL import Image, ImageChops, ImageDraw, ImageFilter, ImageFont

ROOT = Path(__file__).resolve().parent.parent
OUT = ROOT / "app/src/main/res/drawable-nodpi"
MINCHO = ROOT / "app/src/main/res/font"  # Shippori Mincho, the numeral's face

SCALE = 3  # the pictures are written at 3× their size in dp
# name: (the part of the painting taken, in its pixels; width and height in dp; the numeral's window in dp).
# The six large paintings share one geometry (1024 × 896, the inner disc x 251–772, y 221–664): the window is the
# disc less a margin, so that a two-digit numeral's cap box stands in it with room round it.
LARGE = ((96, 14, 928, 873), 250, 258, (54, 72, 196, 186))
FRAMES = {
    "practice_8": LARGE,
    "practice_10": LARGE,
    "practice_15": LARGE,
    "practice_25": LARGE,
    "practice_29": LARGE,
    "practice_30": LARGE,
    # The small days' wreath (966 × 976 of its painting, the disc x 135–884, y 155–906): a window as large a part of
    # its disc as the large frames', so the numeral stands as large and the wreath round it is narrower.
    "practice_small": ((27, 23, 993, 999), 170, 172, (26, 41, 144, 137)),
    # The festivals (T6.2, T6.4), painted on the large frames' geometry; named by TibetanFestival in lower case.
    **{f"festival_{name}": LARGE for name in (
        "losar", "chotrul_duchen", "birth", "saga_dawa_duchen", "mipham", "guru_birth", "zamling_chisang",
        "chokhor_duchen", "entry_into_womb", "jigme_lingpa", "lhabab_duchen", "dudjom", "longchenpa", "protectors")},
    # The 旧暦 festivals (T6.3), in the manner of ukiyo-e on the same geometry; named by their romaji.
    **{f"kyureki_{name}": LARGE for name in (
        "kyu_shogatsu", "jinjitsu", "joshi", "tango", "tanabata", "jugoya", "choyo", "jusanya", "obon",
        # The deities' yearly days, 節分 and the two 彼岸 (T6.5).
        "hatsuuma", "kinoene", "hatsufudo", "godairiki", "shiman", "jizobon", "juya", "nagoshi", "setsubun",
        "higan_haru", "higan_aki")},
}
# The numeral each frame is shown with on the sheet: the day of the month.
SAMPLE = {"practice_small": "9", "festival_losar": "1", "festival_birth": "7", "festival_chokhor_duchen": "4",
          "festival_lhabab_duchen": "22", "festival_mipham": "29", "festival_guru_birth": "10", "festival_jigme_lingpa": "3",
          "festival_dudjom": "18", "festival_longchenpa": "18", "festival_protectors": "29",
          "kyureki_kyu_shogatsu": "1", "kyureki_jinjitsu": "7", "kyureki_joshi": "3", "kyureki_tango": "5",
          "kyureki_tanabata": "7", "kyureki_jugoya": "15", "kyureki_choyo": "9", "kyureki_jusanya": "13", "kyureki_obon": "15",
          "kyureki_hatsuuma": "3", "kyureki_kinoene": "21", "kyureki_hatsufudo": "28", "kyureki_godairiki": "6",
          "kyureki_shiman": "26", "kyureki_jizobon": "12", "kyureki_juya": "6", "kyureki_nagoshi": "30",
          "kyureki_setsubun": "16", "kyureki_higan_haru": "4", "kyureki_higan_aki": "11"}
PAGES = {"Ink": (0x11, 0x13, 0x11), "Night": (0x00, 0x00, 0x00), "Maroon": (0x3A, 0x11, 0x17), "Paper": (0xF5, 0xF1, 0xE8)}
GLOW = 0.14
SUMI = (0x1F, 0x1D, 0x19)  # the numeral on a 旧暦 cartouche, KyurekiPage's SUMI
# The plain disc of the large geometry in its 1024 × 896 painting, as ``disc_circle`` finds it on the practice days'
# paintings (the median of the 10th, 15th, 25th, 29th and 30th): its centre and radius. A festival painting comes at
# another size or with its disc a little larger or smaller, and is scaled and moved so that its disc lies here before
# it is cut (``register``). A 旧暦 cartouche is a whole circle with no seat before it, so its centre goes to the
# centre of the numeral's window instead (CARTOUCHE_Y in the painting's pixels).
SIZE = (1024, 896)
DISC = (511.6, 484.5, 270.5)
CARTOUCHE_Y = 443.5
SPECK = 4  # fewer painted pixels than this in a row or column are the generator's stray ones, not the painting


def key_out(img: Image.Image, key: tuple[int, int, int]) -> Image.Image:
    """The picture with its key colour cut away, the key's spill taken out of the soft edges."""
    img = img.convert("RGBA")
    if img.getextrema()[3][0] < 250:  # a real alpha channel: keep it
        return img
    rgb = np.asarray(img, dtype=np.float32)[..., :3]
    k = np.array(key, dtype=np.float32)
    # How far a pixel is from the key decides its cover: the key and its JPEG noise go, a mixed edge pixel stays part.
    d = np.abs(rgb - k).max(axis=2)
    a = np.clip((d - 40) / 110, 0, 1)
    # Unmix the key: the pixel is a·colour + (1−a)·key.
    safe = np.maximum(a, 1e-3)[..., None]
    colour = np.clip((rgb - (1 - a)[..., None] * k) / safe, 0, 255)
    out = Image.fromarray(np.dstack([colour, a * 255]).round().astype(np.uint8), "RGBA")
    # A pixel ring of left-over fringe goes with a one-pixel erosion of the alpha.
    out.putalpha(out.getchannel("A").filter(ImageFilter.MinFilter(3)))
    return out


def corner_key(img: Image.Image) -> tuple[int, int, int]:
    """The background colour as the painting's corners give it: the generator's magenta is not always #FF00FF."""
    rgb = np.asarray(img.convert("RGB"), dtype=np.int32)
    corners = np.concatenate([rgb[:8, :8], rgb[:8, -8:], rgb[-8:, :8], rgb[-8:, -8:]]).reshape(-1, 3)
    return tuple(int(v) for v in np.median(corners, axis=0))


def contour(img: Image.Image, cx: float, cy: float) -> np.ndarray:
    """The first contour round the plain disc, as the points where RAYS rays from ([cx], [cy]) meet the first pixel
    darker than the disc. A ray may slip through a gap in a thin line and stop at the next contour."""
    light = np.asarray(img.convert("L").filter(ImageFilter.GaussianBlur(1.5)), dtype=np.float32)
    h, w = light.shape
    base = light[int(cy), int(cx)]
    points = np.zeros((RAYS, 2))
    for i in range(RAYS):
        th = 2 * np.pi * i / RAYS
        dx, dy = np.cos(th), np.sin(th)
        r = 1.0
        while True:
            x, y = int(cx + dx * r), int(cy + dy * r)
            if not (0 <= x < w and 0 <= y < h) or light[y, x] < base - 25:
                break
            r += 1
        points[i] = cx + dx * r, cy + dy * r
    return points


def fit_circle(points: np.ndarray) -> tuple[float, float, float]:
    """The circle most of [points] lie on (RANSAC, the same at every run): a lotus or a leaf hanging over the disc, the
    seat before it and the rays that slipped through its rim do not move it."""
    rng = np.random.default_rng(1)
    best, found = 0, None
    for _ in range(4000):
        p = points[rng.choice(len(points), 3, replace=False)]
        m = np.c_[2 * p, np.ones(3)]
        if abs(np.linalg.det(m)) < 1e-3:
            continue
        x, y, c = np.linalg.solve(m, (p**2).sum(axis=1))
        r = np.sqrt(max(c + x * x + y * y, 0))
        on = int((np.abs(np.hypot(points[:, 0] - x, points[:, 1] - y) - r) < 2.5).sum())
        if on > best:
            best, found = on, (float(x), float(y), float(r))
    if found is None or best < RAYS / 3:
        raise ValueError(f"no plain disc found: {best} of {RAYS} rays on one circle")
    return found


def disc_circle(img: Image.Image) -> tuple[float, float, float]:
    """The centre and radius of the plain disc of a painting."""
    return fit_circle(contour(img, img.width // 2, int(img.height * 0.49)))


def rekey(img: Image.Image, key: tuple[int, int, int], to: tuple[int, int, int]) -> Image.Image:
    """[img] with its background, the area of [key] joined to the corners, flooded with [to].

    A painting on a magenta darker than the asked one keys badly: a dark pink of the lotus lies as near to it as to
    the painting's own colours. The background is made the asked key first, then keyed as the others are.
    """
    img = img.convert("RGB").copy()
    w, h = img.size
    for xy in ((0, 0), (w - 1, 0), (0, h - 1), (w - 1, h - 1)):
        if img.getpixel(xy) != to:
            ImageDraw.floodfill(img, xy, to, thresh=60)
    return img


def register(img: Image.Image, key: tuple[int, int, int], asked: tuple[int, int, int], y: float) -> tuple[Image.Image, float]:
    """[img] scaled and moved so that its plain disc lies on [DISC] of the large geometry, its centre at the height
    [y], on a canvas of [SIZE].

    The disc's radius sets the scale, its centre the place; a painting reaching past the part the frame takes
    (``LARGE``'s crop) is made smaller about that point until it fits, so nothing is cut off. [key] is the colour of
    the painting's corners, [asked] the key asked for: one painting has a plain margin round its key. The disc's
    radius as it comes out is returned with the picture.
    """
    ax, ay, radius = disc_circle(img)
    tx, ty = DISC[0], y
    rgb = np.asarray(img.convert("RGB"), dtype=np.int32)
    painted = np.logical_and.reduce([np.abs(rgb - np.array(k)).max(axis=2) > 60 for k in (key, asked)])
    xs, ys = (np.nonzero(painted.sum(axis=i) >= SPECK)[0] for i in (0, 1))
    bx0, by0, bx1, by1 = xs.min(), ys.min(), xs.max() + 1, ys.max() + 1
    cx0, cy0, cx1, cy1 = LARGE[0]
    k = min(
        DISC[2] / radius,
        (tx - cx0) / max(ax - bx0, 1), (cx1 - tx) / max(bx1 - ax, 1),
        (ty - cy0) / max(ay - by0, 1), (cy1 - ty) / max(by1 - ay, 1),
    )
    scaled = img.resize((round(img.width * k), round(img.height * k)), Image.LANCZOS)
    out = Image.new(img.mode, SIZE, (*key, 255) if img.mode == "RGBA" else key)
    out.paste(scaled, (round(tx - ax * k), round(ty - ay * k)))
    return out, radius * k


def fit(img: Image.Image, crop: tuple[int, int, int, int] | None, w: int, h: int) -> Image.Image:
    """The part [crop] of [img] (its painted part when None) scaled to [w]×[h]."""
    if crop is None:
        crop = img.getchannel("A").point(lambda v: 255 if v > 24 else 0).getbbox() or (0, 0, *img.size)
    return img.crop(crop).resize((w, h), Image.LANCZOS)


RAYS = 720


def centre(window: tuple[int, int, int, int]) -> tuple[float, float]:
    x0, y0, x1, y1 = (v * SCALE for v in window)
    return (x0 + x1) / 2, (y0 + y1) / 2


def disc_radii(img: Image.Image, window: tuple[int, int, int, int]) -> np.ndarray:
    """The plain disc round the numeral's window, as the length of rays from the window's centre to the first contour:
    the rim's gold line, the seat's edge. For the practice days [cut] takes the median of the paintings, which share
    one geometry to the pixel, so that a ray slipped through a line is pulled back."""
    cx, cy = centre(window)
    points = contour(img, cx, cy)
    return np.hypot(points[:, 0] - cx, points[:, 1] - cy)


def own_radii(img: Image.Image, window: tuple[int, int, int, int], circle: tuple[float, float, float]) -> np.ndarray:
    """[disc_radii] of one painting alone, no ray past its [circle] or past the curve of the seat's upper edge, for the
    festivals, whose discs and seats lie a little differently from one painting to the next. The circle is the one
    found on the painting at its full size: scaled down, a thin rim between two light colours no longer stops a ray."""
    cx, cy = centre(window)
    points = contour(img, cx, cy)
    x, y, r = circle
    th = 2 * np.pi * np.arange(RAYS) / RAYS
    dx, dy = np.cos(th), np.sin(th)
    along = (x - cx) * dx + (y - cy) * dy
    to_circle = along + np.sqrt(r * r - (x - cx) ** 2 - (y - cy) ** 2 + along**2)
    radii = np.minimum(np.hypot(points[:, 0] - cx, points[:, 1] - cy), to_circle)
    # The seat: the points below that stop short of the circle, less those that slipped through to its lower edge.
    seat = points[(dy > 0.5) & (radii < to_circle - 4 * SCALE)]
    seat = seat[seat[:, 1] < seat[:, 1].min() + 5 * SCALE]
    curve = np.poly1d(np.polyfit(seat[:, 0], seat[:, 1], 2))
    for i in np.nonzero(dy > 0.2)[0]:
        while radii[i] > 1 and cy + dy[i] * radii[i] > curve(cx + dx[i] * radii[i]):
            radii[i] -= 0.5
    return radii


def clear_disc(img: Image.Image, window: tuple[int, int, int, int], radii: np.ndarray, k: int) -> Image.Image:
    """[img] with the disc of [radii] turned to a faint glow of its own colour, its edge feathered; each ray is drawn
    in to the shortest of its [k] neighbours on either side."""
    padded = np.concatenate([radii[-k:], radii, radii[:k]])
    radii = np.array([padded[i:i + 2 * k + 1].min() for i in range(RAYS)]) - SCALE
    x0, y0, x1, y1 = (v * SCALE for v in window)
    cx, cy = (x0 + x1) / 2, (y0 + y1) / 2
    mask = Image.new("L", img.size, 0)
    points = [(cx + np.cos(2 * np.pi * i / RAYS) * r, cy + np.sin(2 * np.pi * i / RAYS) * r) for i, r in enumerate(radii)]
    ImageDraw.Draw(mask).polygon(points, fill=255)
    mask = mask.filter(ImageFilter.GaussianBlur(SCALE))
    cap = mask.point(lambda m: round(255 - m * (1 - GLOW)))
    img = img.copy()
    img.putalpha(ImageChops.darker(img.getchannel("A"), cap))
    return img


def cut(srcs: list[Path], key: tuple[int, int, int], only: str) -> None:
    OUT.mkdir(parents=True, exist_ok=True)
    fitted, circles = {}, {}
    for name, (crop, w, h, window) in FRAMES.items():
        if not name.startswith(only):
            continue
        path = next((s / f"{name}{ext}" for s in srcs for ext in (".png", ".webp") if (s / f"{name}{ext}").exists()), None)
        if path is None:
            print(f"missing {name} in {', '.join(map(str, srcs))}", file=sys.stderr)
            continue
        img = Image.open(path).convert("RGB")
        if not name.startswith("practice_"):
            corner = corner_key(img)
            y = CARTOUCHE_Y if name.startswith("kyureki_") else DISC[1]
            img, radius = register(img, corner, key, y)
            img = rekey(img, corner, key)
            s = w * SCALE / (crop[2] - crop[0])
            circles[name] = ((DISC[0] - crop[0]) * s, (y - crop[1]) * s, radius * s)
        fitted[name] = fit(key_out(img, key), crop, w * SCALE, h * SCALE)
    # The practice days' paintings of one geometry share one disc: the median of their rays.
    shapes: dict[tuple, list] = {}
    for name, img in fitted.items():
        if name.startswith("practice_"):
            shapes.setdefault(FRAMES[name], []).append(disc_radii(img, FRAMES[name][3]))
    for name, img in fitted.items():
        window = FRAMES[name][3]
        # A 旧暦 festival's cartouche is the print's paper and stays, the numeral printed on it in sumi on every
        # page colour; a thangka's disc is cleared, the numeral standing on the page.
        if name.startswith("practice_"):
            img = clear_disc(img, window, np.median(shapes[FRAMES[name]], axis=0), 9)
        elif name.startswith("festival_"):
            img = clear_disc(img, window, own_radii(img, window, circles[name]), 2)
        dest = OUT / f"{name}.webp"
        img.save(dest, "WEBP", quality=88, method=6, alpha_quality=100)
        print(f"{dest.relative_to(ROOT)}  {dest.stat().st_size // 1024} KB")


def numeral_font(size: int) -> ImageFont.FreeTypeFont:
    return ImageFont.truetype(str(MINCHO / "shippori_medium.ttf"), size)


def sheet(dest: Path, src: Path, only: str) -> None:
    """The frames in rows, one row per page colour, with the day's numeral in each window."""
    names = [n for n in FRAMES if n.startswith(only) and (src / f"{n}.webp").exists()]
    cell_w, cell_h = max(f[1] for f in FRAMES.values()) * SCALE + 40, max(f[2] for f in FRAMES.values()) * SCALE + 40
    out = Image.new("RGB", (cell_w * len(names), cell_h * len(PAGES)))
    for row, (page, bg) in enumerate(PAGES.items()):
        for col, name in enumerate(names):
            text = (0xEC, 0xE8, 0xDF) if page != "Paper" and not name.startswith("kyureki_") else SUMI
            _, w, h, (x0, y0, x1, y1) = FRAMES[name]
            cell = Image.new("RGBA", (cell_w, cell_h), (*bg, 255))
            img = Image.open(src / f"{name}.webp").convert("RGBA")
            ox, oy = (cell_w - img.width) // 2, (cell_h - img.height) // 2
            cell.alpha_composite(img, (ox, oy))
            label = SAMPLE.get(name, name.removeprefix("practice_") if name.startswith("practice_") else "15")
            d = ImageDraw.Draw(cell)
            # The numeral as the app sets it: its cap box fills the window's height, its baseline on the window's foot.
            size = round((y1 - y0) * SCALE / 0.72)  # 156 sp in the app, its cap box 0.72 of it
            d.text((ox + (x0 + x1) / 2 * SCALE, oy + y1 * SCALE), label, font=numeral_font(size), fill=text, anchor="ms")
            out.paste(cell.convert("RGB"), (col * cell_w, row * cell_h))
    out.save(dest)
    print(dest)


def main() -> None:
    p = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    sub = p.add_subparsers(dest="cmd", required=True)
    c = sub.add_parser("cut", help="key, fit and write the frames into the app")
    c.add_argument("src", type=Path, nargs="+", help="folders of the paintings, searched in order")
    c.add_argument("--key", default="ff00ff", help="the flat background colour, hex")
    c.add_argument("--only", default="", help="only the frames whose name starts so (practice_, festival_, kyureki_)")
    s = sub.add_parser("sheet", help="a contact sheet on the four page colours")
    s.add_argument("dest", type=Path)
    s.add_argument("--src", type=Path, default=OUT)
    s.add_argument("--only", default="", help="only the frames whose name starts so")
    a = p.parse_args()
    if a.cmd == "cut":
        cut(a.src, tuple(int(a.key[i:i + 2], 16) for i in (0, 2, 4)), a.only)
    else:
        sheet(a.dest, a.src, a.only)


if __name__ == "__main__":
    main()
