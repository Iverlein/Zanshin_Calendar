"""
"Use my location" on a phone without Google services (SPEC §10.5), on the
`zanshin-aosp` emulator: a plain AOSP image with no network location, only
the gps, fused and passive providers, as on LineageOS without microG.

The emulator's own GPS replays the last position sent to it, even after a
restart, so the scenarios put a test provider in place of gps (Android's
`cmd location providers`), which reports only when told to. Each scenario
opens the Location screen, taps the button and reports what the app saved
and whether its requests were turned off:

  stale  only a fix three hours old; no new one comes: the old fix is taken
         after the two-minute wait
  leave  the screen is left while locating: the requests stop
  late   a new fix comes 45 s after the tap: it is taken

Run on a freshly booted emulator (a fix of the last hour is taken at once,
and "late" leaves one), with the debug build installed and the location
permissions granted:

  ~/Android/Sdk/emulator/emulator -avd zanshin-aosp -port 5556 -no-snapshot-save -no-snapshot-load
  adb -s emulator-5556 shell pm grant io.github.iverlein.zanshin.beta android.permission.ACCESS_FINE_LOCATION
  ZANSHIN_SERIAL=emulator-5556 python3 tools/emulator/location.py [stale leave late]

The places are Lhasa's region, never the owner's (AGENTS.md).
"""

import subprocess
import sys
import time

import emu

STALE = (30.0, 90.0)
LATE = (27.33, 88.6)


def sh(command):
    return subprocess.run(["adb", "-s", emu.SERIAL, "shell", command], capture_output=True, text=True, timeout=30).stdout.strip()


def saved_label():
    """The saved place's label, as the app wrote it."""
    for line in sh(f"run-as {emu.PKG} cat shared_prefs/zanshin.xml").splitlines():
        if 'name="label"' in line:
            return line.split(">", 1)[1].rsplit("<", 1)[0]
    return None


def requests():
    """The last two provider requests the location service logged: the app's fused and gps, or their OFF."""
    return [line.strip() for line in sh("dumpsys location").splitlines() if "provider request" in line][-2:]


def screen_state():
    texts = [n[0] for n in emu.nodes() if n[0]]
    if "Locating…" in texts:
        return "locating"
    if any("No location" in t for t in texts):
        return "unavailable"
    return "on the screen" if "Use my location" in texts else "left the screen"


def open_and_tap():
    """Opens the Location screen from the menu and taps "Use my location"; the time of the tap."""
    emu.adb("shell", "am", "force-stop", emu.PKG)
    emu.start(8)
    emu.tap("Open menu", desc=True)
    time.sleep(1)
    if not emu.tap("^Location$", timeout=2):
        emu.tap("^SETTINGS$")
        emu.tap("^Location$")
    time.sleep(3)
    for _ in range(3):  # a tap while the screen slides in can be lost
        emu.tap("Use my location")
        if screen_state() == "locating":
            return time.monotonic()
        time.sleep(2)
    raise SystemExit("the app never showed Locating…")


def watch(t0, seconds, step):
    while time.monotonic() - t0 < seconds:
        state = screen_state()
        print(f"  {time.monotonic() - t0:5.0f}s {state}", flush=True)
        if state != "locating":
            return
        time.sleep(step)


def set_fix(lat_lon, age_ms=0):
    now_ms = int(sh("date +%s")) * 1000
    sh(f"cmd location providers set-test-provider-location gps --location {lat_lon[0]},{lat_lon[1]} --time {now_ms - age_ms}")


def stale():
    print(f"stale: only a fix three hours old at {STALE}, no new one")
    set_fix(STALE, age_ms=3 * 3600 * 1000)
    t0 = open_and_tap()
    watch(t0, 150, 10)
    print("  saved:", saved_label())
    print("  requests:", requests())


def leave():
    print("leave: back to the day page 10 s after the tap")
    open_and_tap()
    time.sleep(10)
    print("  while locating:", requests())
    emu.adb("shell", "input", "keyevent", "KEYCODE_BACK")
    time.sleep(2)
    print("  after leaving:", requests())


def late():
    print(f"late: a fix at {LATE} 45 s after the tap")
    t0 = open_and_tap()
    time.sleep(max(0.0, 45 - (time.monotonic() - t0)))
    set_fix(LATE)
    print(f"  fix sent at {time.monotonic() - t0:.0f}s")
    watch(t0, 60, 2)
    print("  saved:", saved_label())
    print("  requests:", requests())


SCENARIOS = {"stale": stale, "leave": leave, "late": late}


def main():
    names = sys.argv[1:] or list(SCENARIOS)
    unknown = [n for n in names if n not in SCENARIOS]
    if unknown:
        raise SystemExit(f"unknown scenario: {', '.join(unknown)}; known: {', '.join(SCENARIOS)}")
    sh("appops set com.android.shell android:mock_location allow")
    sh("cmd location providers add-test-provider gps --requiresSatellite")
    sh("cmd location providers set-test-provider-enabled gps true")
    try:
        for name in names:
            SCENARIOS[name]()
    finally:
        sh("cmd location providers remove-test-provider gps")


if __name__ == "__main__":
    main()
