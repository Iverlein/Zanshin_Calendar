#!/usr/bin/env python3
# This Source Code Form is subject to the terms of the Mozilla Public
# License, v. 2.0. If a copy of the MPL was not distributed with this
# file, You can obtain one at https://mozilla.org/MPL/2.0/.
"""What a beginner meets in the catalog's readings (ROADMAP X11, SPEC §8.1): how much a family repeats itself,
its longest paragraphs, its rows of four words and fewer, and the runs it repeats most.

  python3 tools/text_audit.py                      every family with ten entries or more, the most repeated first
  python3 tools/text_audit.py Weekday Mansion      those families, with their repeated runs and short rows
  python3 tools/text_audit.py --ref main           beside the same figures at a git revision
  python3 tools/text_audit.py --lang ru            the Russian catalog

A repeated word stands in a run of six words that three or more of the family's entries hold, Tibetan brackets left
out. `CatalogTest` (the day pages' families do not repeat themselves) measures the English alike and lets the share
of the two day pages' families only fall.
"""
import argparse
import collections
import pathlib
import re
import subprocess
import sys

ROOT = pathlib.Path(__file__).resolve().parent.parent
TEXTS = "core/src/main/resources/texts/texts{}.properties"
BRACKET = re.compile(r" ?\([^()]*[ༀ-࿿][^()]*\)")
WORD = re.compile(r"[^\W_][\w'’-]*")
RUN = 6


def catalog(suffix, ref=None):
    path = TEXTS.format(suffix)
    if ref:
        text = subprocess.run(["git", "-C", str(ROOT), "show", f"{ref}:{path}"], check=True, capture_output=True, text=True).stdout
    else:
        text = (ROOT / path).read_text(encoding="utf-8")
    return dict(line.split("=", 1) for line in text.splitlines() if "=" in line and line[0] not in "#!")


def families(entries):
    out = collections.defaultdict(dict)
    for key, text in entries.items():
        if key.startswith("reading."):
            out[key.split(".")[1]][key] = WORD.findall(BRACKET.sub("", text).lower())
    return out


def runs_of(words):
    return [tuple(words[i:i + RUN]) for i in range(len(words) - RUN + 1)]


def measure(family):
    count = collections.Counter(run for words in family.values() for run in set(runs_of(words)))
    total = repeated = 0
    for words in family.values():
        hit = set()
        for i, run in enumerate(runs_of(words)):
            if count[run] >= 3:
                hit.update(range(i, i + RUN))
        total += len(words)
        repeated += len(hit)
    return 100 * repeated // max(total, 1), total, count


def main():
    p = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    p.add_argument("family", nargs="*", help="families to show in full (reading.<Family>.*)")
    p.add_argument("--lang", default="en", help="the catalog's language, en by default")
    p.add_argument("--ref", help="a git revision to set beside the working tree")
    args = p.parse_args()
    suffix = "" if args.lang == "en" else f"_{args.lang}"
    now = families(catalog(suffix))
    then = families(catalog(suffix, args.ref)) if args.ref else {}
    unknown = [f for f in args.family if f not in now and f not in then]
    if unknown:
        sys.exit(f"no such family: {', '.join(unknown)}")
    chosen = args.family or sorted((f for f, e in now.items() if len(e) >= 10), key=lambda f: -measure(now[f])[0])
    head = f"{'family':22} {'entries':>7} {'words':>6} {'repeated':>8} {'over 60':>7} {'under 5':>7}"
    print(head + (f"   {args.ref}: words, repeated" if then else ""))
    for f in chosen:
        family = now.get(f, {})
        share, total, count = measure(family)
        line = (f"{f:22} {len(family):7} {total:6} {share:7}% {sum(len(w) > 60 for w in family.values()):7} "
                f"{sum(len(w) < 5 for w in family.values()):7}")
        if then:
            old = measure(then.get(f, {}))
            line += f"   {old[1]:6} {old[0]:7}%"
        print(line)
        if args.family:
            for run, n in count.most_common(8):
                if n >= 3:
                    print(f"    {n:3} × {' '.join(run)}")
            for key, words in family.items():
                if len(words) < 5:
                    print(f"    {key}: {' '.join(words)}")


if __name__ == "__main__":
    main()
