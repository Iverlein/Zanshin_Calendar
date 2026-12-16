# This Source Code Form is subject to the terms of the Mozilla Public
# License, v. 2.0. If a copy of the MPL was not distributed with this
# file, You can obtain one at https://mozilla.org/MPL/2.0/.
"""Drive Zanshin Calendar on the zanshin-test emulator: preferences, language,
taps by on-screen text, screenshots with the screen's text beside them.

Test values only (AGENTS.md: no personal data): Kyoto, zone Asia/Tokyo, and a
birth date of 1976-06-01, a fire dragon year, the subject of Gyurme Dorje's
charts 6.2 and 8.1. The app must be a debug build, so that run-as can write
its preferences. The emulator is booted with
  ~/Android/Sdk/emulator/emulator -avd zanshin-test -no-snapshot-save -no-boot-anim
and each boot returns to its snapshot; restore() puts back the snapshot's
own preferences after a run.
"""
import html
import os
import re
import subprocess
import tempfile
import time
from pathlib import Path

SERIAL = os.environ.get("ZANSHIN_SERIAL", "emulator-5554")  # another port when a different emulator holds 5554
PKG = "io.github.iverlein.zanshin.beta"  # the debug build (applicationIdSuffix in app/build.gradle.kts)
BIRTH_1976_06_01 = 2343  # epoch days
KYOTO_LAT = 4630125598962940169  # 35.0211 as Double raw bits, as the app stores it
KYOTO_LON = 4638980428775913266  # 135.7538
# Places as the app stores them: zone, latitude and longitude bits, label.
KYOTO = ("Asia/Tokyo", KYOTO_LAT, KYOTO_LON, "Kyoto · 35.02°N 135.75°E")
LHASA = ("Asia/Shanghai", 4629038950741599846, 4636111009531455078, "Lhasa · 29.65°N 91.10°E")


def adb(*args, capture=False):
    r = subprocess.run(["adb", "-s", SERIAL, *args], check=True, capture_output=True)
    return r.stdout if capture else None


def sh(command):
    return adb("shell", command, capture=True).decode(errors="replace")


def prefs(calendar="TIBETAN", birth=BIRTH_1976_06_01, kigaku=True, place=KYOTO, people=None, person=0, strings=None, first_run=3):
    """
    Write the app's preferences; the app is stopped first. birth=None leaves it
    unset; it is written as the single birth date of before the saved people,
    which the app reads as one unnamed person, chosen. people, a list of
    (name, epoch day) or (name, epoch day, "m" or "f"), replaces it: the saved people, person the index chosen
    (-1 for no one). strings: more string preferences by key, such as the
    timer's plan and presets (app/.../bell/BellSettings.kt). first_run: the opens each page has had of its
    first-run line (app/.../Settings.kt); 3, the default, has it gone, so that tours and store shots do not show
    it, and 0 is a fresh install's.
    """
    zone, lat, lon, label = place
    extra = "\n    ".join(
        f'<string name="{k}">{html.escape(v).replace(chr(9), "&#9;").replace(chr(10), "&#10;")}</string>' for k, v in (strings or {}).items()
    )
    birth_line = f'<long name="birth" value="{birth}" />' if birth is not None else ""
    if people is not None:
        lines = "&#10;".join(f"{p[1]}&#9;{html.escape(p[0])}" + (f"&#9;{p[2]}" if len(p) > 2 else "") for p in people)
        birth_line = f'<string name="people">{lines}</string>\n    <int name="person" value="{person}" />'
    xml = f"""<?xml version='1.0' encoding='utf-8' standalone='yes' ?>
<map>
    <string name="calendar">{calendar}</string>
    <string name="zone">{zone}</string>
    {birth_line}
    <long name="lon" value="{lon}" />
    <string name="label">{label}</string>
    <boolean name="kigaku" value="{'true' if kigaku else 'false'}" />
    <long name="lat" value="{lat}" />
    <int name="first_run_tibetan" value="{first_run}" />
    <int name="first_run_kyureki" value="{first_run}" />
    {extra}
</map>
"""
    with tempfile.NamedTemporaryFile("w", suffix=".xml", encoding="utf-8", delete=False) as f:
        f.write(xml)
    adb("shell", "am", "force-stop", PKG)
    adb("push", f.name, "/data/local/tmp/z.xml")
    Path(f.name).unlink()
    sh(f"run-as {PKG} sh -c 'cat /data/local/tmp/z.xml > shared_prefs/zanshin.xml'")


RELEASE_PKG = "io.github.iverlein.zanshin"  # the release build, signed with the debug key for a check (.agents/rules/release.md)


def prefs_release(calendar="TIBETAN", **kwargs):
    """
    The same preferences as prefs(), written into the release build, which run-as cannot reach: written for the debug
    build first (which leaves them in /data/local/tmp/z.xml), then copied by root into the release build's data, owned
    by its user. Needs `adb root` (the zanshin-test image allows it) and the release build installed; it is started
    once so that its data directory exists, and stopped.
    """
    prefs(calendar, **kwargs)
    adb("root")
    adb("wait-for-device")
    adb("shell", "am", "start", "-n", f"{RELEASE_PKG}/zanshin.app.MainActivity")
    time.sleep(5)
    adb("shell", "am", "force-stop", RELEASE_PKG)
    uid = sh(f"stat -c %u /data/data/{RELEASE_PKG}").strip()
    data = f"/data/data/{RELEASE_PKG}/shared_prefs"
    sh(f"mkdir -p {data} && cp /data/local/tmp/z.xml {data}/zanshin.xml && chown -R {uid}:{uid} {data} && restorecon -R {data}")


def language(tag, package=PKG):
    """The app's own language (per-app locale): "ru", "en", or "" to follow the system; [package] the release build's for a release check."""
    sh(f'cmd locale set-app-locales {package} --locales "{tag}"')


def restore():
    """The snapshot's preferences and language, as they were before a run."""
    prefs("KYUREKI", birth=20706)
    language("")


def start(wait=6, package=PKG):
    adb("shell", "am", "start", "-n", f"{package}/zanshin.app.MainActivity")
    time.sleep(wait)


def nodes():
    """The screen's nodes as (text, content description, centre x, centre y)."""
    sh("uiautomator dump /data/local/tmp/ui.xml")
    xml = sh("cat /data/local/tmp/ui.xml")
    out = []
    for m in re.finditer(r'<node [^>]*?text="([^"]*)"[^>]*?content-desc="([^"]*)"[^>]*?bounds="\[(\d+),(\d+)\]\[(\d+),(\d+)\]"', xml):
        t, d, x1, y1, x2, y2 = m.groups()
        out.append((html.unescape(t), html.unescape(d), (int(x1) + int(x2)) // 2, (int(y1) + int(y2)) // 2))
    return out


class Shots:
    """Numbered screenshots in a folder, each with the screen's text beside it, also printed."""

    def __init__(self, folder):
        self.folder = Path(folder)
        self.folder.mkdir(parents=True, exist_ok=True)
        self.n = 0

    def __call__(self, name):
        self.n += 1
        time.sleep(1.2)
        stem = self.folder / f"{self.n:02d}-{name}"
        stem.with_suffix(".png").write_bytes(adb("exec-out", "screencap", "-p", capture=True))
        texts = [f"{t}\t{d}" for t, d, _, _ in nodes() if t or d]
        stem.with_suffix(".txt").write_text("\n".join(texts) + "\n", encoding="utf-8")
        print(f"== {self.n:02d} {name}")
        print("\n".join(f"  {line}" for line in texts))


def tap(pattern, desc=None, timeout=8):
    """
    Tap the first node whose text or description matches; desc=True matches the
    description only. Waits up to [timeout] seconds for it to appear: a cold
    start after an install takes longer than start()'s wait.
    """
    deadline = time.monotonic() + timeout
    while True:
        for t, d, x, y in nodes():
            hit = re.search(pattern, d) if desc else (re.search(pattern, t) or (desc is None and re.search(pattern, d)))
            if hit:
                adb("shell", "input", "tap", str(x), str(y))
                time.sleep(1.2)
                return True
        if time.monotonic() > deadline:
            print(f"not found: {pattern}")
            return False
        time.sleep(1)


def widgets():
    """
    Put the small and the wide widget (SPEC §10.6) on the home screen, unless both are there: each boot returns to
    the snapshot, which has none. The snapshot's home screen holds a Gemini widget where the wide one goes; it is
    removed first. Each is dragged from the launcher's widget list, found by searching it for the app's name.
    """
    home()
    if dump().count("widget_root") >= 2:
        return
    for t, _, x, y in nodes():
        if t == "Gemini":
            adb("shell", "input", "swipe", str(x), str(y), str(x), str(y), "1200")
            time.sleep(1.5)
            tap("^Remove$")
    # Each by the launcher's size under its preview: the names follow the app's language.
    for size, drop in (("2 × 2", (250, 700)), ("4 × 2", (540, 1300))):
        adb("shell", "input", "swipe", "250", "1900", "250", "1900", "1200")
        time.sleep(1.5)
        tap("^Widgets$")
        tap("Browse widgets", desc=True)
        tap("Search", desc=True)
        adb("shell", "input", "text", "Zanshin")
        time.sleep(2)
        tap("^Zanshin beta$")
        time.sleep(1.5)
        # The preview stands above its name and size; it is dragged by its middle.
        x, y = next((x, y) for t, _, x, y in nodes() if t == size)
        adb("shell", "input", "draganddrop", str(x), str(y - 290), str(drop[0]), str(drop[1]), "2500")
        time.sleep(3)
    home()


def home():
    adb("shell", "input", "keyevent", "KEYCODE_HOME")
    time.sleep(1.5)


def dump():
    """The screen's view tree as uiautomator writes it."""
    sh("uiautomator dump /data/local/tmp/ui.xml")
    return sh("cat /data/local/tmp/ui.xml")


def back():
    """Back: closes a sheet or balloon; with none open it leaves the app."""
    adb("shell", "input", "keyevent", "KEYCODE_BACK")
    time.sleep(1)


DRAWER = ("The day's sections", "Разделы дня")  # the handle's description (drawer_sections)


def drawer(open=True):
    """
    Pull the day page's drawer up, or let it down (SPEC §10.1): the sections stand in it on an upright phone, and
    a row there is not on the screen until it is up. Taps the handle when the drawer is not where it is wanted,
    which its place tells: at the foot when down, under the header when up. False where the page has no drawer
    (two columns: landscape, a tablet) or another screen is shown.
    """
    handle = [n for n in nodes() if n[1] in DRAWER]
    if not handle:
        return False
    _, _, x, y = handle[0]
    if (y < 1200) != open:
        adb("shell", "input", "tap", str(x), str(y))
        time.sleep(1.5)
    return True


def up():
    adb("shell", "input", "swipe", "540", "1900", "540", "900", "2000")
    time.sleep(0.8)


def top():
    for _ in range(6):
        adb("shell", "input", "swipe", "540", "700", "540", "2000", "150")
