# This Source Code Form is subject to the terms of the Mozilla Public
# License, v. 2.0. If a copy of the MPL was not distributed with this
# file, You can obtain one at https://mozilla.org/MPL/2.0/.
"""The quote lock: a body written into a question file quotes the pool as the pool has it.

An answer (`pool.py answer`) or a narrowing (`question_sweep.py narrow`) written from text
already in the repository rests on that text, and its quotations prove it: every run in «…»
in the body (Tibetan exactly as written, tsheg and shad included) must stand verbatim in a
file the body cites, and a body in English carries no Chinese or Japanese outside «…» that
those files do not hold, and no full-width mark («，», «：», «（») at all. Both commands run
this before they write and refuse on a problem. No model is called.

Machine rule 16 (owner, 2026-12-06): any model may run the sweep unattended, and a model
quoting from memory or «tidying» a quotation, or leaking a Chinese word or mark into English,
reads as well as one that copied; the script looks instead of trusting the prompt.

Which files a body cites, all of them read together:
  - the question file itself (the answer may quote the question or its earlier notes);
  - a passage id in the body or in --cites (`wb.2:p331`, `kp:box12`): every pool file with a
    passage that overlaps it (kb.py's index);
  - a Markdown file named in the body (`wb-contents.md`, `corpus/wb/ch29.md`);
  - a question named in the body (q634, q0634): its file.
When the body cites nothing beyond the question file (a reading's name such as RD180 or
inv-e is not a file), the whole of docs/**/*.md is read instead.

Verbatim means after Unicode NFC and with every run of whitespace, a line break included, as
one space; an ellipsis («…» or «...») inside a quotation marks an omission, and each part
must stand in the file. Nothing else is forgiven: a footnote figure «(༥)» dropped from a
quotation, a conjectured letter «(ི)» put inside one, are problems.

  quote_lock.py check QID --body FILE [--cites IDS]   the problems of a body, exit 1 on any

Origin: ~/automation/system/lib/model_output.py (foreign_text, the CJK ranges) and
fact_lock.py (source_lock), 2026-12-06; the quotation rule is this pool's own.
"""
import argparse
import re
import sys
import unicodedata
from pathlib import Path

HERE = Path(__file__).resolve().parent
sys.path.insert(0, str(HERE))
import kb  # noqa: E402

QUOTE = re.compile(r"«([^«»]+)»")
ELISION = re.compile(r"…|\.\.\.")
# Han (extension A, compatibility), kana, Hangul and the CJK marks («、», «。», «「»).
CJK_RUN = re.compile("[、-〿぀-ヿ㐀-䶿一-鿿豈-﫿가-힯]+")
FULL_WIDTH = re.compile("[＀-￯　]+")
PASSAGE_ID = re.compile(r"(?<![\w.])([a-z][a-z0-9]*(?:\.\d+)?:(?:p\d+(?:[-–]\d+)?[a-z]?|i\d+(?:[-–]\d+)?[a-z]?|box\d+|f\d+[ab]?))(?!\w)")
MD_FILE = re.compile(r"[\w./-]+\.md\b")
QUESTION = re.compile(r"\bq0*(\d{1,4})\b")


def norm(text):
    return re.sub(r"\s+", " ", unicodedata.normalize("NFC", text)).strip()


def question_file(root, qid):
    m = re.fullmatch(r"q?0*(\d+)", qid.strip())
    if not m:
        return None
    hits = sorted((Path(root) / "docs/sources/questions").glob(f"q*{int(m.group(1))}.md"))
    hits = [p for p in hits if int(re.search(r"q0*(\d+)", p.name).group(1)) == int(m.group(1))]
    return hits[0] if len(hits) == 1 else None


def cited_files(root, body, qfile, cites=(), ix=None):
    """The files the body cites, the question file first; the index is read when a passage id is named."""
    root = Path(root).resolve()
    files = [Path(qfile).resolve()]
    docs = root / "docs"
    for m in MD_FILE.finditer(body):
        name = m.group(0)
        for c in (root / name, docs / name, docs / "sources" / name):
            if c.is_file():
                files.append(c.resolve())
                break
        else:
            same = [p for p in docs.rglob(Path(name).name)]
            if len(same) == 1:
                files.append(same[0].resolve())
    pids = [kb.parse_pid(kb.norm_dash(m.group(1))) for m in PASSAGE_ID.finditer(body)]
    pids += [kb.parse_pid(kb.norm_dash(c)) for c in cites]
    pids = [p for p in pids if p]
    if pids:
        if ix is None:
            ix = kb.Index(root)
            ix.read_all()
        for _pid, p, _state, rel, _h, _n, _a in ix.passages.values():
            if any(p["siglum"] == q["siglum"] and p["vol"] == q["vol"] and kb.overlaps(p["lo"], p["hi"], q["lo"], q["hi"])
                   for q in pids):
                files.append((root / rel).resolve())
    for m in QUESTION.finditer(body):
        f = question_file(root, m.group(1))
        if f:
            files.append(f.resolve())
    return list(dict.fromkeys(files))


def problems(root, body, qfile, cites=(), ix=None):
    """[str] — every quotation not verbatim in the cited files, every Chinese or Japanese run outside «…» that they do
    not hold, every full-width mark; [] when the body is clean."""
    root = Path(root).resolve()
    files = cited_files(root, body, Path(qfile).resolve(), cites, ix)
    if len(files) > 1:
        scope = files
        where = ", ".join(str(f.relative_to(root)) if f.is_relative_to(root) else str(f) for f in files)
    else:
        scope = sorted((root / "docs").rglob("*.md"))
        where = "docs/ (the body cites no file, passage or question but its own)"
    hay = norm("\n".join(f.read_text(encoding="utf-8", errors="ignore") for f in scope))  # 36 MB of docs/ in about a second
    out = []
    for m in QUOTE.finditer(body):
        q = norm(m.group(1))
        missing = [p.strip() for p in ELISION.split(q) if p.strip() and p.strip() not in hay]
        if missing:
            out.append(f"«{q}» is not verbatim in {where}" + (f" (the part «{missing[0]}»)" if missing[0] != q else "")
                       + " — quote it exactly as the pool has it, or drop the «» if it is not a quotation")
    outside = QUOTE.sub(" ", body)
    for m in FULL_WIDTH.finditer(outside):
        out.append(f"«{m.group(0)}»: a full-width mark in the English — the English one is wanted")
    for m in CJK_RUN.finditer(FULL_WIDTH.sub(" ", outside)):
        if norm(m.group(0)) not in hay:
            out.append(f"«{m.group(0)}»: Chinese or Japanese outside «…» that {where} does not hold — the English "
                       f"body names a Japanese title or term only as the pool writes it")
    return out


def refuse(root, body, qfile, cites=(), ix=None, cmd="pool.py"):
    """Exit with the problems, writing nothing, when the body has any."""
    found = problems(root, body, qfile, cites, ix)
    if found:
        sys.exit(f"{cmd}: the quote lock refuses the body ({len(found)} problem(s)):\n  - " + "\n  - ".join(found))


def main(argv=None):
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("--root", default=".")
    sp = ap.add_subparsers(dest="cmd", required=True)
    p = sp.add_parser("check")
    p.add_argument("qid")
    p.add_argument("--body", required=True, help="the body's file, or - for stdin")
    p.add_argument("--cites", default="", help="passage ids, as `pool.py answer --cites` takes them")
    a = ap.parse_args(argv)
    root = Path(a.root).resolve()
    qfile = question_file(root, a.qid)
    if not qfile:
        sys.exit(f"question file not found: {a.qid}")
    body = sys.stdin.read() if a.body == "-" else Path(a.body).read_text(encoding="utf-8")
    found = problems(root, body, qfile, [c for c in re.split(r"[,\s]+", a.cites) if c])
    for x in found:
        print(f"  - {x}")
    print(f"{qfile.relative_to(root)}: " + (f"{len(found)} problem(s)" if found else "the quote lock is clean"))
    return 1 if found else 0


if __name__ == "__main__":
    sys.exit(main())
