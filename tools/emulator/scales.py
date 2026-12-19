#!/usr/bin/env python3
# This Source Code Form is subject to the terms of the Mozilla Public
# License, v. 2.0. If a copy of the MPL was not distributed with this
# file, You can obtain one at https://mozilla.org/MPL/2.0/.
"""The app at font scales, in landscape and at a tablet's width, for SPEC §10.1 (ROADMAP A2).

Each mode sets the emulator's font scale, rotation and size, then walks both pages (top, then two scrolls), the
hours panel, the day in brief, a mansion's sheet with its ring, the election's month for weddings, the meditation
timer, the Health screen, the date picker and the 旧暦's mansion ring, a screenshot with its text at each step
(emu.Shots). Look at every PNG for clipped or overlapping text; the tool finds nothing by itself.

Modes: s10 s13 s15 s20 (portrait at font scale 1.0 … 2.0), land, land20 (landscape at 1.0 and 2.0), tab (a tablet's
800 dp, upright: wm size 1600x2560, density 320), tabland. The font scale, rotation and size are put back at the
end, and emu.restore() with them.

Traps it handles: in landscape and on the tablet the page stands in two columns that scroll apart, so a row is
looked for by scrolling its column; the launcher is upright, and after a Back to it the rotation falls back to
portrait, so the rotation is set again before every launch; the menu's groups remember being open, so a group is
tapped only when the row in it is not already in sight.

The Reckonings (ROADMAP U30–U35, "Large text, landscape and Russian"): the walk "reckonings" opens the section in
three states, no one chosen, a birth date alone and the whole test family (a man of 1976, his parents, his wife, her
son and a grandmother who has died), and photographs the front page scrolled through, the year, the birth, the match
and, from a birth date alone, the dialog one of its asks opens. The walk "health" opens Health (U35) with no one
chosen and with the test family, scrolls it, opens "To read", then the illness asked first (U34), chooses Dolma,
reads the illness and opens a fold.

Usage: tools/emulator/scales.py OUTDIR MODE[,MODE…] [LANG,…] [WALK,…]   (languages en and ru, both by default;
walks pages, reckonings and health, pages by default)
"""
import re
import sys
import time

import emu

SCALE = {"s10": "1.0", "s13": "1.3", "s15": "1.5", "s20": "2.0", "land": "1.0", "land20": "2.0", "tab": "1.0", "tabland": "1.0"}

LABELS = {
    "en": dict(hours="^Hours", brief="^In brief", mansion="^lunar mansion:", menu="Open menu", calendar="^CALENDAR$",
               practice="^PRACTICE$", election="^Choose a day$", work="^Weddings", meditation="^Meditation$",
               health="^Health$", shuku="^.宿$", group="^RECKONINGS$", reckonings="^Reckonings$", year="^Your \\d+\\w* year$",
               birth="^Your birth$", match="^You and ", ask="^Add your mother", pebbles="(?i)^the pebbles",
               counts="(?i)^other counts for this year", how="(?i)^how it is reckoned", circles="^The thirteen circles",
               ill="^Someone fell ill$", read="^Read the illness$", to_read="^The humours", dolma="^Dolma$",
               moment="(?i)^the moment of falling ill"),
    "ru": dict(hours="^Часы", brief="^Вкратце", mansion="^лунное созвездие:", menu="Открыть меню", calendar="^КАЛЕНДАРЬ$",
               practice="^ПРАКТИКА$", election="^Выбрать день$", work="^Свадьбы", meditation="^Медитация$",
               health="^Здоровье$", shuku="^.宿$", group="^РАСЧЁТЫ$", reckonings="^Расчёты$", year="^Ваш \\d+-й год$",
               birth="^Ваше рождение$", match="^Вы и ", ask="^Добавьте год рождения матери", pebbles="(?i)^камни",
               counts="(?i)^другие подсчёты этого года", how="(?i)^как это считается", circles="^Тринадцать кругов",
               ill="^Кто-то заболел$", read="^Прочесть болезнь$", to_read="^Жизненные начала", dolma="^Dolma$",
               moment="(?i)^мгновение"),
}

# The test family of the Reckonings' plan, as Settings stores relatives (app/.../Relatives.kt, Relatives.encode): the
# mother and father, the wife, her son entered under her, and the mother's mother, who has died; all but the
# grandmother of the household.
FAMILY = "\n".join("\t".join(f) for f in [
    ["0", "1", "-", "MOTHER", "", "", "1950", "", "h"],
    ["0", "2", "-", "FATHER", "", "", "1948", "", "h"],
    ["0", "3", "-", "SPOUSE", "Dolma", "f", "1979-04-12", "", "h"],
    ["0", "4", "3", "CHILD", "", "m", "2005", "", "h"],
    ["0", "5", "1", "MOTHER", "", "", "1925", "d1998-03-14T14:30", ""],
])

size = [1080, 2400]  # the screen in pixels as the mode turns it
two_columns = [False]


def setup(mode):
    tablet = mode.startswith("tab")
    w, h = (1600, 2560) if tablet else (1080, 2400)
    land = "land" in mode
    size[:] = [h, w] if land else [w, h]
    # 600 dp: the phone (420 dpi) in landscape is 914 dp wide, the tablet (320 dpi) 800 dp either way.
    two_columns[0] = land or tablet
    emu.sh(f"settings put system font_scale {SCALE[mode]}")
    emu.sh("settings put system accelerometer_rotation 0")
    if tablet:
        emu.sh("wm size 1600x2560")
        emu.sh("wm density 320")
    else:
        emu.sh("wm size reset")
        emu.sh("wm density reset")
    rotate()


def rotate():
    emu.sh(f"settings put system user_rotation {1 if size[0] > size[1] else 0}")
    time.sleep(1)


def reset():
    emu.sh("settings put system font_scale 1.0")
    emu.sh("settings put system user_rotation 0")
    emu.sh("wm size reset")
    emu.sh("wm density reset")


def start(wait=5):
    rotate()
    emu.start(wait)


def swipe(x=None):
    w, h = size
    x = w // 2 if x is None else x
    emu.adb("shell", "input", "swipe", str(x), str(h * 3 // 4), str(x), str(h // 4), "800")
    time.sleep(0.8)


def scroll_top():
    """Fling the page back to its top, whichever way the screen is held."""
    w, h = size
    for _ in range(4):
        emu.adb("shell", "input", "swipe", str(w // 2), str(h // 4), str(w // 2), str(h * 3 // 4), "150")
    time.sleep(0.8)


def column_x(column):
    w, _ = size
    if column == "drawer":
        return 200
    if not two_columns[0]:
        return w // 2
    return w // 4 if column == "left" else w * 3 // 4


def visible(pattern):
    return any(re.search(pattern, t) or re.search(pattern, d) for t, d, _, _ in emu.nodes())


def find_tap(pattern, column="left", tries=6):
    """Scroll [column] ("left", "right" or "drawer") until [pattern] shows away from the bars, then tap it."""
    w, h = size
    x = column_x(column)
    # Upright the bottom 250 px are kept clear of the day page's drawer edge; held sideways that is a quarter of the
    # height, and at a page's end (a swipe moved nothing) its last row sits there: down to 120 px then.
    previous = None
    for _ in range(tries):
        found = emu.nodes()
        bottom = h - (120 if w > h or found == previous else 250)
        previous = found
        for t, d, nx, ny in found:
            if (re.search(pattern, t) or re.search(pattern, d)) and 200 < ny < bottom:
                emu.adb("shell", "input", "tap", str(nx), str(ny))
                time.sleep(1.2)
                return True
        emu.adb("shell", "input", "swipe", str(x), str(h * 2 // 3), str(x), str(h // 3), "800")
        time.sleep(0.8)
    print(f"not found: {pattern}")
    return False


def menu_row(l, group, row):
    """A row of the menu, its group opened only when the row is not in sight."""
    emu.tap(l["menu"], desc=True)
    if not visible(l[row]):
        find_tap(l[group], "drawer")
    find_tap(l[row], "drawer")


def walk(mode, lang, out):
    l = LABELS[lang]
    people = [("Tenzin", emu.BIRTH_1976_06_01, "m"), ("Yuki", 9000, "f")]
    for calendar in ["TIBETAN", "KYUREKI"]:
        emu.prefs(calendar, people=people, person=0)
        emu.language(lang)
        shots = emu.Shots(f"{out}/{mode}-{lang}-{calendar.lower()}")
        start()
        shots("top")
        # In one column the sections stand in the drawer (SPEC §10.1): pulled up, it is what scrolls.
        if emu.drawer():
            shots("drawer")
        for column in ["left", "right"] if two_columns[0] else ["left"]:
            swipe(column_x(column))
            shots(f"{column}-scrolled")
            swipe(column_x(column))
            swipe(column_x(column))
            shots(f"{column}-further")

    emu.prefs("TIBETAN", people=people, person=0)
    shots = emu.Shots(f"{out}/{mode}-{lang}-screens")
    start()
    # Back only where the tap opened something: with nothing open it leaves the app.
    if find_tap(l["hours"], "left"):
        shots("hours")
        swipe()
        shots("hours-2")
        emu.back()
    emu.drawer()
    if find_tap(l["brief"], "right"):
        shots("brief")
        swipe()
        shots("brief-2")
        emu.back()
    # The lunar mansion's row by its second line, whatever the day's mansion.
    if find_tap(l["mansion"], "right"):
        shots("mansion")
        swipe()
        swipe()
        shots("mansion-2")
        emu.back()
    emu.drawer(False)
    # The header's date button: the first figure in the top bar.
    top = [n for n in emu.nodes() if re.search(r"\d", n[0]) and 130 < n[3] < 400]
    if top:
        emu.adb("shell", "input", "tap", str(top[0][2]), str(top[0][3]))
        shots("picker")
        emu.back()

    menu_row(l, "calendar", "election")
    emu.tap(l["work"])
    # The family opens its works; the first is the work of the family's name.
    hits = [n for n in emu.nodes() if re.search(l["work"], n[0])]
    if len(hits) > 1:
        emu.adb("shell", "input", "tap", str(hits[1][2]), str(hits[1][3]))
    time.sleep(5)
    shots("election")
    swipe()
    shots("election-2")
    emu.back()
    emu.back()

    start(3)
    menu_row(l, "practice", "meditation")
    shots("meditation")
    swipe()
    shots("meditation-2")
    emu.back()

    start(3)
    menu_row(l, "group", "health")
    shots("health")
    emu.back()

    emu.prefs("KYUREKI", people=people, person=0)
    start()
    emu.drawer()
    if find_tap(l["shuku"], "right"):
        shots("shuku")
        swipe()
        shots("shuku-2")
        emu.back()


def reckonings(mode, lang, out):
    """The Reckonings in three states: no one chosen, a birth date alone, the test family."""
    l = LABELS[lang]
    states = [
        ("none", dict(people=[("Tenzin", emu.BIRTH_1976_06_01, "m")], person=-1)),
        ("alone", dict(people=[("Tenzin", emu.BIRTH_1976_06_01)], person=0)),
        ("family", dict(people=[("Tenzin", emu.BIRTH_1976_06_01, "m")], person=0, strings={"relatives": FAMILY})),
    ]
    for name, kwargs in states:
        emu.prefs("TIBETAN", **kwargs)
        emu.language(lang)
        shots = emu.Shots(f"{out}/{mode}-{lang}-reckonings-{name}")
        start()
        menu_row(l, "group", "reckonings")
        time.sleep(1)
        shots("front")
        for i in range(3):
            swipe()
            shots(f"front-{i + 2}")
        if name == "alone":
            scroll_top()
        if name == "alone" and find_tap(l["ask"]):
            shots("ask-dialog")
            emu.back()
        if name == "family":
            # The year in U32's form: folded, one section opened, the counts and one of them, Back to the year.
            scroll_top()
            if find_tap(l["year"]):
                shots("year")
                swipe()
                shots("year-2")
                if find_tap(l["pebbles"]):
                    shots("year-pebbles")
                    find_tap(l["pebbles"])
                if find_tap(l["counts"]):
                    shots("year-counts")
                    if find_tap(l["circles"]):
                        shots("year-circles")
                        emu.back()
                        shots("year-back")
                if find_tap(l["how"], tries=12):
                    shots("year-how")
                    swipe()
                    shots("year-how-2")
                emu.back()
            # Back from a reckoning returns to the front page, scrolled to its top.
            for screen in ["birth", "match"]:
                scroll_top()
                if find_tap(l[screen]):
                    shots(screen)
                    swipe()
                    shots(f"{screen}-2")
                    emu.back()
        emu.back()


def health(mode, lang, out):
    """Health on one page (U35) and the illness asked first (U34): no one chosen, and the test family with Dolma ill."""
    l = LABELS[lang]
    states = [
        ("none", dict(people=[("Tenzin", emu.BIRTH_1976_06_01, "m")], person=-1)),
        ("family", dict(people=[("Tenzin", emu.BIRTH_1976_06_01, "m")], person=0, strings={"relatives": FAMILY})),
    ]
    for name, kwargs in states:
        emu.prefs("TIBETAN", **kwargs)
        emu.language(lang)
        shots = emu.Shots(f"{out}/{mode}-{lang}-health-{name}")
        start()
        menu_row(l, "group", "health")
        time.sleep(1)
        shots("page")
        swipe()
        shots("page-2")
        swipe()
        shots("page-3")
        if find_tap(l["to_read"], tries=12):
            shots("to-read")
            emu.back()
        scroll_top()
        if find_tap(l["ill"], tries=12):
            shots("ill-asked")
            if name == "family" and find_tap(l["dolma"]):
                shots("ill-dolma")
            # with no one chosen the button stands disabled: nothing to read
            if name == "family" and find_tap(l["read"]):
                shots("ill-read")
                swipe()
                shots("ill-read-2")
                if find_tap(l["moment"]):
                    shots("ill-moment")
                swipe()
                shots("ill-read-3")
            emu.back()
        emu.back()


def main():
    out, modes = sys.argv[1], sys.argv[2].split(",")
    langs = sys.argv[3].split(",") if len(sys.argv) > 3 else ["en", "ru"]
    walks = sys.argv[4].split(",") if len(sys.argv) > 4 else ["pages"]
    try:
        for mode in modes:
            setup(mode)
            for lang in langs:
                if "pages" in walks:
                    walk(mode, lang, out)
                if "reckonings" in walks:
                    reckonings(mode, lang, out)
                if "health" in walks:
                    health(mode, lang, out)
    finally:
        reset()
        emu.restore()


if __name__ == "__main__":
    main()
