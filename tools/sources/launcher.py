"""The launcher's mechanical steps (docs/sources/PROTOCOL.md, step 6).

  launcher.py resolve corpus|row|both FILE   a rebase conflict in FILE resolved keeping both sides
  launcher.py merge ID...                    each reader's branch rebased on main, the shared files
                                             resolved, kb.py check and SourcesTest run, main fast-forwarded
  launcher.py bookkeep SPEC.json             a reading's report filed: its new doubts as question files
                                             (parked unless a purpose is given), its pass in the reading's
                                             file, its topic files naming it, its dead ends there too

`resolve corpus` merges the passages of both sides in page order (an `## Open`
or `## Searched` heading met twice has its items joined); `row` keeps our table
row and adds what theirs appended after the part both share; `both` keeps ours
then theirs. `merge` resolves README.md by `readme` (a three-way merge of its
written parts, the generated index left to `pool.py index`), corpus files by
`corpus`, wb-contents.md by `row`, and stops on any other file.

The bookkeeping spec is JSON:

  {"rd": "RD36", "date": "2026-12-14",
   "closed": ["q412"],                      the reading's questions this pass closed: each answered, marked
                                            undecidable or dropped with pool.py before this runs
   "narrowed": ["q413"],                    those it brought nearer without closing
   "note": "what the pass read and what that settled, one or two sentences",
   "blocked": "BDRC's search answers 500",  instead of closed/narrowed/note: nothing was read, the reading
                                            waits on this and is not launched again until `readings.py unblock`
   "topic": ["corpus/wb/ch29-grave.md"],   files that must name the reading
   "pages": "WB vol. 2, pp. 128–143 …",    the sentence naming it, if one is missing
   "files": ["corpus/wb/ch29-grave.md"],   files whose "- Doubt: …" lines become question files
   "titles": [...], "cites": [[...], ...],  one title and one list of passage ids per such line
   "purposes": [null, {"waits": "block-31", "effect": "…"}, ...],
                                            one per such line: null parks the doubt (the rule: a doubt met in
                                            passing is parked), an object opens it and adds it to the reading
   "questions": [{"title", "cites", "body", "waits", "effect"}, ...],   doubts given in the report only
   "dead_ends": ["…", ...]}                 searches without a result, into the reading's file

Run from the repository root of a worktree (the launcher's `work/readings`).
"""
import argparse
import json
import os
import re
import subprocess
import sys
import tempfile
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))

CONF = re.compile(r"^<<<<<<< [^\n]*\n(.*?)^=======\n(.*?)^>>>>>>> [^\n]*\n", re.S | re.M)
NUMBERED = re.compile(r"^- Question \d+ \(\[q\d+\]\([^)]*\)\): ")
PASSAGE = re.compile(r"^## <a id=\"[^\"]+\"></a>\S+?:[pi](\d+)(?:-(\d+))?", re.M)
INTRO = "text's order, each under its id, with its `*Read:*` line.\n"
INDEX = re.compile(r"<!-- pool index: generated.*?<!-- end pool index -->", re.S)
def main_checkout():
    """The main checkout: the parent of the repository's common git directory."""
    common = subprocess.run(["git", "rev-parse", "--path-format=absolute", "--git-common-dir"],
                            capture_output=True, text=True, check=True).stdout.strip()
    return Path(common).parent


def run(cmd, cwd=None, check=True):
    out = subprocess.run(cmd, cwd=cwd, capture_output=True, text=True)
    if check and out.returncode:
        sys.exit(f"{' '.join(cmd)}: {out.stdout}{out.stderr}")
    return out


# resolve

def _passages(block):
    return [p for p in re.split(r"(?=^## )", block, flags=re.M) if p.strip()]


def _key(p):
    m = PASSAGE.match(p)
    if not m:
        return (10**6, 0)                       # Open, Searched: at the end
    lo = int(m.group(1))
    return (lo, int(m.group(2) or lo))


def _corpus(m):
    out, seen = [], {}
    for p in sorted(_passages(m.group(1)) + _passages(m.group(2)), key=_key):
        head = p.splitlines()[0]
        if head in seen and not head.startswith("## <a"):
            i = seen[head]
            have = out[i].splitlines()
            numbered = {NUMBERED.sub("", l).lower() for l in have if NUMBERED.match(l)}
            add = [l for l in p.splitlines()[1:] if l not in have
                   and not (l.startswith("- Question: ") and l[12:].strip().lower() in numbered)]
            if add:
                out[i] = out[i].rstrip("\n") + "\n" + "\n".join(add).strip("\n") + "\n\n"
            continue
        seen[head] = len(out)
        out.append(p.rstrip("\n") + "\n\n")
    return "".join(out)


def _row(m):
    ours, theirs = m.group(1).rstrip("\n"), m.group(2).rstrip("\n")
    if "\n" in ours or "\n" in theirs:
        return m.group(1) + m.group(2)
    shared = os.path.commonprefix([ours, theirs])
    cut = shared.rfind("; ") + 2
    return ours.rstrip(" |") + "; " + theirs[cut:].rstrip(" |") + " |\n"


def _cell(line):
    """A table row's first cell, its key (the file, the siglum); None for any other line."""
    return line.split("|")[1].strip() if line.startswith("| ") and line.count("|") > 2 else None


CONF3 = re.compile(r"^<<<<<<< [^\n]*\n(.*?)^\|\|\|\|\|\|\| [^\n]*\n(.*?)^=======\n(.*?)^>>>>>>> [^\n]*\n", re.S | re.M)


def _union(m):
    """A conflict hunk of README.md (diff3: ours, base, theirs) with both sides' changes.

    A table row is taken by its key (the file, the siglum): the side that changed it from the base wins, and where
    both changed it `_row` keeps ours with what theirs appended; a row only one side added stays; any other line of
    either side is kept, ours first.
    """
    ours, base, theirs = (g.splitlines(keepends=True) for g in m.groups())
    was = {_cell(l): l for l in base if _cell(l)}
    out, done = [], set()
    for l in ours:
        k = _cell(l)
        mine = next((t for t in theirs if k and _cell(t) == k), None)
        if k and mine is not None and mine != l:
            if l == was.get(k):
                l = mine
            elif mine != was.get(k):
                l = _row(re.match(r"([^\n]*\n)([^\n]*\n)", l + mine))
        done.add(k or l)
        out.append(l)
    for t in theirs:
        k = _cell(t)
        if (k or t) in done or (k and was.get(k) == t):
            continue
        out.append(t)
    return "".join(out)


def readme(w, f):
    """README.md in conflict during a rebase, merged three ways outside the generated index.

    The index between pool.py's markers is emptied on all three sides and regenerated afterwards, so its rows never
    conflict; the written parts (the Files table, the Editions table, the prose) take main's and the reader's
    changes both. Where both changed the same lines, both are kept, a row of the same key (file, siglum) once.
    Main's copy alone, the old way, dropped every row a reader added to the Editions table.
    """
    side = {}
    with tempfile.TemporaryDirectory() as d:
        for n, name in ((1, "base"), (2, "ours"), (3, "theirs")):
            text = run(["git", "show", f":{n}:{f}"], cwd=w).stdout
            side[name] = Path(d) / name
            side[name].write_text(INDEX.sub("<!-- pool index: generated by tools/sources/pool.py index, do not edit -->\n"
                                            "<!-- end pool index -->", text))
        out = run(["git", "merge-file", "-p", "--diff3", str(side["ours"]), str(side["base"]), str(side["theirs"])],
                  cwd=w, check=False)
        if out.returncode < 0:
            sys.exit(f"{f}: git merge-file failed: {out.stderr}")
    text = CONF3.sub(_union, out.stdout)
    if "<<<<<<<" in text:
        sys.exit(f"{f}: conflict markers left")
    (w / f).write_text(text)


def resolve(mode, path):
    path = Path(path)
    fn = {"corpus": _corpus, "row": _row, "both": lambda m: m.group(1) + m.group(2)}[mode]
    text = CONF.sub(fn, path.read_text())
    if "<<<<<<<" in text:
        sys.exit(f"{path}: conflict markers left")
    path.write_text(text.rstrip("\n") + "\n")
    print(f"resolved {path}")


# merge

def merge(ids):
    MAIN = main_checkout()
    for rid in ids:
        w = MAIN.parent / "Zanshin_Calendar-wt" / rid.lower()
        if run(["git", "rebase", "main"], cwd=w, check=False).returncode:
            while True:
                for f in run(["git", "diff", "--name-only", "--diff-filter=U"], cwd=w).stdout.split():
                    if f == "docs/sources/README.md":
                        readme(w, f)
                    elif f.startswith("docs/sources/corpus/"):
                        resolve("corpus", w / f)
                    elif f == "docs/sources/wb-contents.md":
                        resolve("row", w / f)
                    else:
                        sys.exit(f"{rid}: {f} is not a file this tool resolves; resolve it by hand")
                run(["python3", "tools/sources/pool.py", "index"], cwd=w)
                run(["git", "add", "-A", "docs"], cwd=w)
                env = dict(os.environ, GIT_EDITOR="true")
                cont = subprocess.run(["git", "rebase", "--continue"], cwd=w, env=env, capture_output=True, text=True)
                if cont.returncode == 0:
                    break
                if not run(["git", "diff", "--name-only", "--diff-filter=U"], cwd=w).stdout.strip():
                    sys.exit(f"{rid}: the rebase stopped: {cont.stdout}{cont.stderr}")
        print(run(["python3", "tools/sources/kb.py", "check"], cwd=w).stdout.strip().splitlines()[-1])
        t = run(["./gradlew", "-q", ":core:test", "--tests", "zanshin.core.SourcesTest"], cwd=w, check=False)
        if t.returncode:
            sys.exit(f"{rid}: SourcesTest fails\n{t.stdout[-2000:]}{t.stderr[-2000:]}")
        run(["git", "merge", "-q", "--ff-only", f"work/{rid.lower()}"], cwd=MAIN)
        print(f"{rid} merged: {run(['git', 'log', '--oneline', '-1'], cwd=MAIN).stdout.strip()}")


# bookkeep

def _question(title, cites, body, date, purpose=None):
    """A doubt filed; returns its number and whether it came out open (a purpose and an effect given)."""
    with tempfile.NamedTemporaryFile("w", suffix=".md", delete=False) as f:
        f.write(body.strip()[0].upper() + body.strip()[1:] + "\n")
    cmd = ["python3", "tools/sources/pool.py", "question", "--title", title, "--cites", ",".join(cites), "--body", f.name, "--date", date]
    if purpose:
        cmd += ["--waits", purpose["waits"], "--effect", purpose["effect"]]
    out = run(cmd)
    os.unlink(f.name)
    n = int(re.search(r"q(\d+)", out.stdout).group(1))
    print(f"q{n}: {title}" + ("" if "[open]" in out.stdout else " (parked)"))
    return n, "[open]" in out.stdout


def bookkeep(spec_path):
    import readings as rd
    spec = json.loads(Path(spec_path).read_text())
    rid, date = spec["rd"], spec["date"]
    src = Path("docs/sources")
    r = rd.get(".", rid)
    opened = []
    for q in spec.get("questions", []):
        n, is_open = _question(q["title"], q["cites"], q["body"], date, q if q.get("waits") and q.get("effect") else None)
        if is_open:
            opened.append(n)
    lines = [(f, l) for f in spec.get("files", []) for l in (src / f).read_text().splitlines()
             if l.startswith(("- Doubt: ", "- Question: "))]
    titles, cites = spec.get("titles", []), spec.get("cites", [])
    purposes = spec.get("purposes") or [None] * len(lines)
    if not len(lines) == len(titles) == len(cites) == len(purposes):
        sys.exit(f"{len(lines)} doubts in the files, {len(titles)} titles, {len(cites)} cites, {len(purposes)} purposes")
    for (f, line), title, c, purpose in zip(lines, titles, cites, purposes):
        body = line.split(": ", 1)[1]
        n, is_open = _question(title, c, body, date, purpose)
        if is_open:
            opened.append(n)
        up = "../" * (len(Path(f).parts) - 1)
        p = src / f
        p.write_text(p.read_text().replace(line, f"- Question {n} ([q{n:04d}]({up}questions/q{n:04d}.md)): {body}", 1))
    r = rd.get(".", rid)
    if opened:                                      # a doubt with a purpose is the reading's to settle
        r.questions += [n for n in opened if n not in r.questions]
        r.save()
    if spec.get("dead_ends"):
        r = rd.get(".", rid)
        r.body = r.body.rstrip("\n") + f"\n\n## Searched and not found, {date}\n\n" + "".join(f"- {d}\n" for d in spec["dead_ends"])
        r.save()
        print(f"{len(spec['dead_ends'])} dead ends into {r.path}")
    if spec.get("blocked"):
        r = rd.get(".", rid)
        r.state, r.blocked = "blocked", spec["blocked"].strip()
        r.save()
        print(f"{rid} blocked: {r.blocked}")
    else:
        rd.record_pass(".", rid, date, spec.get("closed", []), spec.get("narrowed", []), spec["note"])
    for f in spec.get("topic", []):
        p = src / f
        t = p.read_text()
        if not re.search(rf"\b{rid}\b", t):
            if INTRO not in t:
                sys.exit(f"{f}: no intro to name {rid} after")
            p.write_text(t.replace(INTRO, INTRO + f"\nRead by {rid} ({date}): {spec['pages']}.\n", 1))
            print(f"{f}: names {rid}")
    rd.sync(".")
    rd.write_table(".")
    run(["python3", "tools/sources/pool.py", "index"])


def main():
    ap = argparse.ArgumentParser(description=__doc__.split("\n")[0])
    sub = ap.add_subparsers(dest="cmd", required=True)
    r = sub.add_parser("resolve"); r.add_argument("mode", choices=["corpus", "row", "both"]); r.add_argument("file")
    m = sub.add_parser("merge"); m.add_argument("ids", nargs="+")
    b = sub.add_parser("bookkeep"); b.add_argument("spec")
    a = ap.parse_args()
    if a.cmd == "resolve":
        resolve(a.mode, a.file)
    elif a.cmd == "merge":
        merge(a.ids)
    else:
        bookkeep(a.spec)


if __name__ == "__main__":
    main()
