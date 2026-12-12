# This Source Code Form is subject to the terms of the Mozilla Public
# License, v. 2.0. If a copy of the MPL was not distributed with this
# file, You can obtain one at https://mozilla.org/MPL/2.0/.
"""Which readings of docs/sources/readings/ can run now, and how many at once the machine bears.

  schedule.py machine                 the card, the memory, the readers' costs, the slots
  schedule.py plan [--agents N] [--gpu RDn...] [--no-gpu RDn...] [--json]
                                      the readings to launch now, in order, with their roles
  schedule.py prompts DIR [plan options]
                                      one prompt file per launched reading, for the subagents
  schedule.py stubs [plan options]    the planned readings' sections in their topic files
                                      (new files made, README's index extended)
  schedule.py slot [-n N] -- CMD...   run CMD in a free GPU slot (waits for one), memory-capped

The rules are docs/sources/PROTOCOL.md; this is their arithmetic, run from the
repository root (a worktree). The costs below were measured on 2026-10-11
(RTX 4060 Laptop, 8 GB): Yigdzin-1 2.0 GB of the card and 2.5 GB of RAM for
a 1400 px page, MITRA 2.3 GB and 2.8 GB; a subagent's test run (Gradle) about
2 GB of RAM for a minute. The margins keep 1 GB of the card and 4 GB of RAM
free whatever the plan.

A reading (readings.py) is launched only when it is open, its `needs` are
finished, at least one of its questions can be scheduled (it names what
waits on its answer and what the answer changes) and it is not spent
(`budget` passes in a row that closed no question). Its `after` readings
are "best after". A reading needs the card if its source names images,
scans, crops or boxes, and the archive.org loan if it names lent scans;
--gpu and --no-gpu overrule the guess. At most MAX_AGENTS run at once: a
ceiling, never a number to fill. A plan that launches nothing is an end.
"""
import argparse
import fcntl
import json
import os
import re
import subprocess
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
import readings as rd  # noqa: E402  the readings' files, their questions and states

SOURCES = Path("docs/sources")
RUNTIME = Path(os.environ.get("XDG_RUNTIME_DIR", "/tmp"))
SLOTS_FILE = RUNTIME / "zanshin-gpu-slots"

# Measured 2026-10-11 (MiB); the larger reader sizes a slot, so two readers of either kind fit it.
READER_VRAM = 2300
READER_RSS = 2800
READER_CAP = "6G"        # MemoryMax for one reader: twice its peak
AGENT_RSS = 2048         # a subagent's Gradle test run
VRAM_MARGIN = 1024
RAM_MARGIN = 4096
MAX_SLOTS = 4            # more readers than this only share the card's compute
MAX_AGENTS = 3           # the ceiling (the owner, 2026-12-12, in place of the floor of 2026-10-22): at most
                         # three readings at once, and fewer whenever fewer have a question to settle


# --- the readings ---------------------------------------------------------------------------

def readings(root="."):
    """Every reading and the same by id (readings.py reads the files)."""
    return rd.load(root)


# --- the machine -----------------------------------------------------------------------------

def nvidia(query, what):
    try:
        out = subprocess.run(["nvidia-smi", f"--query-{what}={query}", "--format=csv,noheader,nounits"],
                             capture_output=True, text=True, check=True).stdout
    except (OSError, subprocess.CalledProcessError):
        return []
    return [[c.strip() for c in l.split(",")] for l in out.splitlines() if l.strip()]


def machine():
    gpu = nvidia("memory.total,memory.used", "gpu")
    total, used = (int(gpu[0][0]), int(gpu[0][1])) if gpu else (0, 0)
    apps = nvidia("pid,process_name,used_memory", "compute-apps")
    readers = [(int(p), n, int(m)) for p, n, m in apps if "python" in n]
    reader_vram = sum(m for _, _, m in readers)
    mem = {}
    for l in Path("/proc/meminfo").read_text().splitlines():
        k, v = l.split(":")
        mem[k] = int(v.split()[0]) // 1024
    avail = mem["MemAvailable"]
    # what the card can take: its free memory plus what readers already hold, less the margin
    by_vram = max(0, (total - used + reader_vram - VRAM_MARGIN) // READER_VRAM) if total else 0
    by_ram = max(0, (avail + len(readers) * READER_RSS - RAM_MARGIN) // READER_RSS)
    slots = min(by_vram, by_ram, MAX_SLOTS)
    agents = slots + max(0, (avail + len(readers) * READER_RSS - RAM_MARGIN - slots * READER_RSS) // AGENT_RSS)
    return dict(vram_total=total, vram_used=used, readers=readers, ram_total=mem["MemTotal"], ram_avail=avail,
                cpus=os.cpu_count(), slots=int(slots), slots_by_vram=int(by_vram), slots_by_ram=int(by_ram),
                agents=int(max(agents, 1)))


def print_machine(m):
    print(f"card: {m['vram_total']} MiB, {m['vram_used']} MiB used"
          + (f", readers on it: {', '.join(f'{p} {n} {v} MiB' for p, n, v in m['readers'])}" if m["readers"] else ""))
    print(f"RAM: {m['ram_total']} MiB, {m['ram_avail']} MiB available; {m['cpus']} CPUs")
    print(f"a reader: {READER_VRAM} MiB of the card, {READER_RSS} MiB of RAM, capped at {READER_CAP};"
          f" margins {VRAM_MARGIN} MiB and {RAM_MARGIN} MiB")
    print(f"GPU slots: {m['slots']} (by the card {m['slots_by_vram']}, by RAM {m['slots_by_ram']}, at most {MAX_SLOTS})")
    print(f"subagents the machine bears: {m['agents']} (the slots, and {AGENT_RSS} MiB of RAM for each one more); "
          f"at most {MAX_AGENTS} are launched")


# --- the plan --------------------------------------------------------------------------------

def plan(args):
    all_, by_id = readings()
    questions, known = rd.load_questions(), rd.targets()
    m = machine()
    agents = args.agents or min(MAX_AGENTS, m["agents"])
    for r in all_:
        if r.id in args.gpu:
            r.gpu = True
        if r.id in args.no_gpu:
            r.gpu = False
    done = {r.id for r in all_ if r.done}
    waiting, ready, held = [], [], []
    for r in all_:
        if r.done or r.state == "parked":
            continue
        if r.id in args.skip:
            continue
        if r.state == "blocked":
            held.append((r, f"blocked: {r.blocked}"))
            continue
        r.settle = r.schedulable(questions, known)
        if not r.settle:
            held.append((r, "none of its questions can be scheduled: `readings.py sync` parks it"))
            continue
        if r.spent:
            held.append((r, f"spent: {r.barren} passes in a row closed no question; close it (`readings.py close`)"))
            continue
        missing = [n for n in r.needs if n not in done]
        (waiting if missing else ready).append((r, missing))
    # priority: what gates most first, then the most questions to settle, then the lowest number
    ready.sort(key=lambda x: (x[0].filler, -x[0].gates, -len(x[0].settle), rd.number(x[0].id)))
    launch, loan_taken, agy_taken, slots_left = [], False, False, m["slots"]
    # first the card's slots, then whatever else fits, then more card readings (they queue on the locks)
    card = [x for x in ready if x[0].gpu and not x[0].filler]
    order = card[:m["slots"]] + [x for x in ready if not x[0].gpu and not x[0].filler] + card[m["slots"]:] \
        + [x for x in ready if x[0].filler]
    seen = set()
    for r, _ in order:
        if r.id in seen:
            continue
        seen.add(r.id)
        if len(launch) >= agents:
            held.append((r, "no subagent left: the cap is %d" % agents))
            continue
        if r.loan and loan_taken:
            held.append((r, "the loan is taken"))
            continue
        role = []
        if r.gpu:
            role.append("card" if slots_left > 0 else "card, queued")
            slots_left -= 1
        else:
            role.append("etext")
        if r.loan:
            role.append("loan")
            loan_taken = True
        if not agy_taken and not r.filler:
            role.append("agy")
            agy_taken = True
        later = [n for n in r.after if n not in done]
        if later:
            role.append("best after " + ", ".join(later))
        launch.append((r, role))
    held += [(by_id[s], "skipped by the launcher") for s in args.skip if s in by_id and not by_id[s].done]
    for r, _ in launch:
        r.ask = [(q, questions[q]) for q in r.settle]
    return m, launch, held, waiting, done


def title_of(fm):
    for line in rd.front_of(fm["path"].read_text())[1].splitlines():
        if line.startswith("# "):
            return line[2:].strip()
    return ""


def prompt_for(r, head, files_sections):
    sections = "; ".join(f'section "{h}" in {f}' for f, h in files_sections.get(r.id, []))
    role = ", ".join(r.role)
    task = re.sub(rf"^Read {r.id}\b:?\s*", "", (r.prompt or r.name)).rstrip(".")  # the task may repeat the opening
    asks = "\n".join(f"- q{q} ({fm['path'].as_posix()}): {title_of(fm)}\n  What the answer changes: {str(fm.get('effect')).strip()}"
                     for q, fm in r.ask)
    corpus = ("Your topic file is a corpus file (docs/sources/STRUCTURE.md): write each passage with "
              "`python3 tools/sources/pool.py passage <id> --title ... --state ... --tibetan F --english F` and the facts "
              "as claims with `pool.py claim`; the method is .claude/skills/sources/SKILL.md.\n") if "corpus/" in r.topic else ""
    text = f"""Read {r.id} for Zanshin Calendar: {task}.

The reading exists to settle these questions, and nothing else decides whether it succeeded:
{asks}

You are one of several readers working at once; follow docs/sources/PROTOCOL.md,
"The subagent's sequence", step by step, and docs/sources/PLAN.md for how to read.
Your worktree is ../Zanshin_Calendar-wt/{r.id.lower()}, branch work/{r.id.lower()}, from main at {head}.
The reading's file, with its earlier passes: docs/sources/readings/{r.id.lower()}.md. Read its log first and
do not repeat a pass it records: the same place read with the same witnesses gives the same doubt.
Pages: {r.source}.
Your topic file: {r.topic}{'; ' + sections if sections else ''}.
{corpus}Resources: {role}. A model runs only through `python3 tools/sources/schedule.py slot -- ...`,
which waits for a free GPU slot. The archive.org loan is {'yours' if r.loan else 'not yours'};
agy is {'your turn, for single crops the readers and the eye leave unsettled' if 'agy' in r.role else 'not your turn: write doubts down as doubts'}.

When to stop on a question: once every witness the reading's file and PLAN.md name for the place
has been read, and they still disagree or none is legible, the question is undecidable on these
witnesses. Say so, name each witness and what it shows, and name what would decide it (another
print, a person who reads the hand). Do not enlarge the same crop again and do not look for one
more witness than the place has. A site that does not answer, a loan that does not open or a file
that is missing is a block: try it once more after ten minutes, then report it as a block and stop.

Do not merge, push, edit the main checkout, number questions, edit ROADMAP.md, PLAN.md,
questions/ or readings/, or sign anything. Stop after the rebase and report in the shape of step 8.

Before the report, check: step 5's check passed; each of the questions above has its line
under item 4 (answered, narrowed, undecidable or not reached); every doubt met in steps 3-5
that is not one of those questions is a "Doubt:" line under *Open* in your section; the report
has step 8's eight items in that order, every sentence English (Tibetan only in quoted passages
and questions), and items 4 and 5 say "none" only where there is nothing of the kind.
"""
    return text


def head_hash():
    return subprocess.run(["git", "rev-parse", "--short", "HEAD"], capture_output=True, text=True).stdout.strip()


def cmd_plan(args):
    m, launch, held, waiting, done = plan(args)
    for r, role in launch:
        r.role = role
    if args.json:
        print(json.dumps(dict(machine=m, launch=[dict(id=r.id, name=r.name, role=role, gpu=r.gpu, loan=r.loan, settles=r.settle,
                                                       files=[f for f, _ in r.files], gates=r.gates) for r, role in launch],
                              held=[dict(id=r.id, why=w) for r, w in held],
                              waiting=[dict(id=r.id, needs=n) for r, n in waiting]), indent=1, ensure_ascii=False))
        return
    print_machine(m)
    print(f"\nfinished: {len(done)} readings")
    print(f"\nlaunch now ({len(launch)}):")
    if not launch:
        questions, known = rd.load_questions(), rd.targets()
        asked = {q for r in readings()[0] if not r.done for q in r.questions}
        free = [q for q, fm in questions.items() if rd.why_not(fm, known) is None and q not in asked]
        if free:
            print(f"  nothing yet: {len(free)} questions name what waits on them and what their answer changes, and no open\n"
                  "  reading names them. `kb.py next` lists them; make a reading for those of the same pages\n"
                  "  (`readings.py new`), then plan again.")
        else:
            print("  nothing: no question names what waits on it and what its answer changes.\n"
                  "  That is an end, not a gap. Do not make readings to fill the slots; a reading is made when a build\n"
                  "  or the owner needs a point settled.")
    for r, role in launch:
        print(f"  {r.id:5} {r.name[:60]:60} settles {', '.join('q%d' % q for q in r.settle)}  [{', '.join(role)}]  -> {', '.join(f for f, _ in r.files)}")
    if held:
        print("\nheld:")
        for r, why in held:
            print(f"  {r.id:5} {r.name[:60]:60} {why}")
    if waiting:
        print("\nwaiting on:")
        for r, needs in waiting:
            print(f"  {r.id:5} {r.name[:60]:60} needs {', '.join(needs)}")
    SLOTS_FILE.write_text(str(m["slots"]))
    print(f"\nslots written to {SLOTS_FILE}")


def sections_for(launch):
    """Topic files shared by two launched readings, or new: each reading's section heading in them."""
    users = {}
    for r, _ in launch:
        for f, new in r.files:
            users.setdefault(f, []).append((r, new))
    out = {}
    for f, rs in users.items():
        if len(rs) > 1 or any(new for _, new in rs):
            for r, _ in rs:
                out.setdefault(r.id, []).append((f, f"{r.name} ({r.id})"))
    return out


def cmd_prompts(args):
    m, launch, _, _, _ = plan(args)
    for r, role in launch:
        r.role = role
    head = head_hash()
    sections = sections_for(launch)
    out = Path(args.dir)
    out.mkdir(parents=True, exist_ok=True)
    for r, _ in launch:
        (out / f"{r.id.lower()}.txt").write_text(prompt_for(r, head, sections))
        print(f"{out / (r.id.lower() + '.txt')}")


def index_row(text, row):
    """The index with the row added at the end of its table, the first
    table whose rows link a topic file."""
    lines = text.splitlines(keepends=True)
    first = next((i for i, l in enumerate(lines) if l.startswith("| [")), None)
    if first is None:
        return text.rstrip("\n") + "\n" + row
    end = first
    while end < len(lines) and lines[end].startswith("|"):
        end += 1
    return "".join(lines[:end] + [row] + lines[end:])


def cmd_stubs(args):
    m, launch, _, _, _ = plan(args)
    sections = sections_for(launch)
    index = SOURCES / "README.md"
    index_text = index.read_text()
    files = {}
    for rid, lst in sections.items():
        for f, h in lst:
            files.setdefault(f, []).append((rid, h))
    for f, heads in files.items():
        path = SOURCES / f
        if not path.exists():
            title = Path(f).stem.replace("-", " ").capitalize()
            path.parent.mkdir(parents=True, exist_ok=True)
            up = "../" * (len(Path(f).parts) - 1)
            front = ""
            if f.startswith("corpus/"):             # the layered layout (STRUCTURE.md): a corpus file names its source
                sig = Path(f).parts[1]
                front = f"---\nkind: corpus\nsource: {sig}\nread: machine\n---\n"
            path.write_text(f"{front}# {title}\n\nSigla, numbering and quoting rules are in [README.md]({up}README.md).\n")
            ids = ", ".join(rid for rid, _ in heads)
            row = f"| [{f}]({f}) | {title}: the sections below, one per reading | {ids} | Stub: nothing read yet |\n"
            index_text = index_row(index_text, row)
            print(f"made {path}")
        text = path.read_text()
        for rid, h in heads:
            if re.search(rf"^## .*\({rid}\)$", text, re.M):
                continue
            text = text.rstrip("\n") + f"\n\n\n## {h}\n\nNothing read yet: {rid}'s passages, with the English beside them, go here.\n"
            print(f"{f}: section for {rid}")
        path.write_text(text)
    index.write_text(index_text)
    if not files:
        print("no shared or new topic file among the launched readings: no stubs needed")


def cmd_slot(args):
    n = args.n or (int(SLOTS_FILE.read_text()) if SLOTS_FILE.exists() else 2)
    n = max(n, 1)
    cmd = ["systemd-run", "--user", "--scope", "--quiet", "-p", f"MemoryMax={READER_CAP}"] + args.rest
    locks = [RUNTIME / f"zanshin-gpu-slot-{i}.lock" for i in range(n)]
    handles = [open(l, "w") for l in locks]
    held = None
    while held is None:
        for i, h in enumerate(handles):       # the first free slot, without waiting
            try:
                fcntl.flock(h, fcntl.LOCK_EX | fcntl.LOCK_NB)
                held = i
                break
            except BlockingIOError:
                continue
        if held is None:                      # none free: wait on the first (any would do)
            fcntl.flock(handles[0], fcntl.LOCK_EX)
            held = 0
    print(f"# GPU slot {held + 1} of {n}", file=sys.stderr, flush=True)
    try:
        return subprocess.call(cmd)
    finally:
        fcntl.flock(handles[held], fcntl.LOCK_UN)


def main(argv):
    p = argparse.ArgumentParser(description=__doc__.split("\n\n")[0])
    sub = p.add_subparsers(dest="cmd", required=True)
    sub.add_parser("machine")

    def plan_options(sp):
        sp.add_argument("--agents", type=int, help=f"subagents at once (default: what the machine bears, at most {MAX_AGENTS})")
        sp.add_argument("--gpu", nargs="*", default=[], help="readings that need the card, overruling the guess")
        sp.add_argument("--no-gpu", nargs="*", default=[], help="readings that do not")
        sp.add_argument("--skip", nargs="*", default=[],
                        help="ready readings the launcher holds back this run; one blocked from outside is `readings.py block`ed instead")
        sp.add_argument("--json", action="store_true")
    plan_options(sub.add_parser("plan"))
    sp = sub.add_parser("prompts")
    sp.add_argument("dir")
    plan_options(sp)
    plan_options(sub.add_parser("stubs"))
    sp = sub.add_parser("slot")
    sp.add_argument("-n", type=int, help="the number of slots (default: the last plan's)")
    sp.add_argument("rest", nargs=argparse.REMAINDER, help="-- CMD...")
    args = p.parse_args(argv)
    if args.cmd == "machine":
        print_machine(machine())
    elif args.cmd == "plan":
        cmd_plan(args)
    elif args.cmd == "prompts":
        cmd_prompts(args)
    elif args.cmd == "stubs":
        cmd_stubs(args)
    elif args.cmd == "slot":
        args.rest = args.rest[1:] if args.rest[:1] == ["--"] else args.rest
        return cmd_slot(args)


if __name__ == "__main__":
    sys.exit(main(sys.argv[1:]))
