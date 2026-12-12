# Reading in parallel: the protocol

How the readings of [readings/](readings/) are run, at most three at a
time. One session, the **launcher**, picks the readings that can start,
gives each to a subagent of its own, and does the bookkeeping that many
hands cannot share; the subagents read. The rules of reading are
[PLAN.md](PLAN.md)'s and are not repeated here. The arithmetic of this
file is `tools/sources/schedule.py` and `tools/sources/readings.py`; the
launcher's steps are also the `readings` skill
(`.claude/skills/readings/SKILL.md`, a plain file any agent can open and
follow).

## Why a reading runs

Decided by the owner on 2026-12-12, after a month in which 889 commits
named a reading and 17 finished one, no block waited on any open reading,
and single rows had been passed over more than forty times: **a reading
settles points; it is never run for the sake of reading.**

1. **A question has a purpose or it is parked.** A question file names
   what waits on its answer in `waits:` (a block `block-31`, a roadmap
   item `S3` or `T2.28`, a SPEC section `SPEC §5.9.4`, a text of the
   catalog `text:<key>`) and, in `effect:`, what the answer changes in the
   app: which text, row, list entry or rule comes out differently for one
   answer than for the other. A question that names neither is `parked`:
   kept in the pool, found by `kb.py questions --parked`, and never read
   for. A reading is not a purpose, and neither is "the text would be
   more certain". The effect is on something the app computes or shows
   today, or on what a roadmap item not yet built says it will compute
   or show. A question whose answer would only let something new be
   added (a lord the app leaves out for want of a seat, a row it does
   not show) is parked with a note that begins "Would add:", until a
   roadmap item plans the addition: whether to add is the owner's
   choice, not a reading's (`grep -l "Would add:" docs/sources/questions/*`).
2. **A reading is a list of such questions.** `readings.py new` refuses a
   reading without at least one question that can be scheduled. Nothing
   else makes a reading: not a chapter nobody has opened, not a list of
   questions no reading names, not a free subagent.
3. **A doubt met in passing is filed parked.** What a reader reads still
   goes into the pool with its Tibetan (PLAN.md, *The knowledge pool*);
   the doubts it meets on the way are recorded, as parked questions. One
   becomes open only when the launcher can name what waits on it and
   what its answer changes.
4. **A build pulls, a reading does not push.** When a block or an item
   needs a fact, its builder looks for the parked questions on that
   passage (`kb.py cites <passage>`, the saved query *Parked questions
   that cite a passage*), gives the ones it needs their purpose
   (`pool.py unpark QID --waits … --effect …`), and a reading is made
   for them.

`readings.py purpose QID` says why a question can or cannot be scheduled.

## When a reading stops

1. **Done**: none of its questions is left open or narrowed. Each was
   answered (`pool.py answer`), found undecidable (`pool.py
   undecidable`: every witness read, what each shows, what would decide
   it), dropped as no question (`pool.py drop`) or parked.
   `readings.py pass` marks it done by itself.
2. **Spent**: its last two passes closed no question (`budget:` in its
   file, 2 unless the owner gives more). Narrowing is recorded and does
   not count: a pass counts when a question leaves the open set. A spent
   reading is not launched again; `kb.py check` fails until the launcher
   closes it (`readings.py close`), which is refused while one of its
   questions is still open: each is marked undecidable with its
   witnesses, or parked.
3. **Blocked**: what it needs from outside did not come (a site that
   does not answer, a loan that does not open, a file of the owner's).
   The reader tries once more after ten minutes and reports the block;
   the launcher records it (`readings.py block RDn --why …`, or
   `"blocked"` in the bookkeeping spec). A blocked reading is not
   launched and its attempt is not a pass; `readings.py unblock` when
   the outside thing has come. It is never retried to see whether it
   still fails.
4. **Parked**: none of its questions can be scheduled (`readings.py
   sync` does this, and opens it again when one can).

A plan that launches nothing is an end, reported as such. The launcher
does not make readings to have something to run.

## What bounds the number

At most three readings run at once (`MAX_AGENTS`; the owner,
2026-12-12, in place of the floor of three of 2026-10-22): a ceiling,
never a number to fill. Below it the bounds are the machine's, each with
a margin, and a few things that exist once:

| Resource | Cost of one reader, measured 2026-10-11 | Margin kept free | Bound |
| --- | --- | --- | --- |
| The card (RTX 4060 Laptop, 8 GB; the desktop holds about 2 GB) | Yigdzin-1 2.0 GB, MITRA 2.3 GB | 1 GB | GPU slots = (free − margin) ÷ 2.3 GB, at most 4 |
| RAM (31 GB) | a reader 2.5–2.8 GB; a subagent's Gradle test run about 2 GB | 4 GB | slots again, and one more subagent per 2 GB left |
| The archive.org loan (BDRC's lent scans, the owner's login) | — | — | one subagent at a time |
| agy's quota | — | — | one subagent at a time, for single crops |
| The launcher's own context | each report a few thousand tokens | — | the subagent cap, `--agents N`, when the machine's number is more than the launcher can merge in a sitting |

A reader shares the card's compute with the others, so two readers do
not read twice as fast; the gain of parallel slots is that one
subagent's reading by eye and writing overlap another's model runs. A
slot is held only while a model runs, never for a whole session.

`schedule.py machine` prints the live numbers and what they give. On
2026-10-11, with 12.7 GB of RAM free, that was 2 slots and 3 subagents;
with the memory hogs closed it is 2 slots and more subagents.

## Which readings, in what order

`schedule.py plan` reads the reading files and sorts:

1. **Can run**: state `open`, every reading in its `needs` done or
   closed, at least one of its questions schedulable, not spent. Its
   `after` readings are *best after*: the reading starts, and its prompt
   names them, so the subagent reads what they produced if it is there.
2. **Priority**: the reading that gates the most unfinished readings
   first, then the one with the most questions to settle, then the
   lowest number.
3. **Resources**: a reading needs the card if its source names images,
   scans, crops or boxes, and the loan if it names lent scans; `--gpu`
   and `--no-gpu` overrule the guess, and the plan prints what it
   assumed. The slots are filled first with card readings, then the
   remaining subagents with etext and catalogue readings, then more card
   readings, which queue on the slot locks. The loan goes to the
   highest-priority reading that needs it; the agy turn to the first
   launched.
4. **Held**, each with its reason: blocked, spent, the cap, the loan.

The plan is recomputed each time a subagent reports, from the files as
they then stand. `kb.py next` shows the same with each reading's
questions, the questions with a purpose that no open reading names, and
how many questions name what waits but not what their answer changes.

## The launcher's loop

1. **The checkout.** The main checkout is on `main`, clean; `git
   worktree list` shows the other sessions' worktrees, which are not
   touched. The launcher's own edits go into its worktree,
   `work/readings`, made as AGENTS.md says (*One worktree per session*).
2. **The plan.** In its worktree, rebased on `main`: `python3
   tools/sources/kb.py next`, then `python3 tools/sources/schedule.py
   plan`, and look at what it assumed for the card and the loan; rerun
   with `--gpu`/`--no-gpu`/`--agents` if a reading's source misled it.
   The plan writes the slot count to
   `$XDG_RUNTIME_DIR/zanshin-gpu-slots`, which `schedule.py slot` reads.
   **If it launches nothing, go to step 7**: there is nothing to settle,
   and the report says so. A reading is made only by rule 2 of *Why a
   reading runs*: for the questions `kb.py next` lists as having a
   purpose and no open reading, with `python3 tools/sources/readings.py
   new --title … --source … --questions q1,q2 --topic … --task …`. The
   launcher gives no question a purpose of its own invention: `waits:`
   and `effect:` come from the roadmap item or block that needs the
   answer, or from the owner.
3. **The stubs.** `schedule.py stubs` gives every new topic file of the
   plan, and every existing file two launched readings share, a section
   per reading, `## <reading> (RDn)`, far enough apart that two
   subagents' writing never meets in one hunk, and a new file its row in
   README.md's index; a new file under `corpus/` gets the frontmatter of
   [STRUCTURE.md](STRUCTURE.md), and the reading's file names it so
   (`corpus/<siglum>/<chapter>.md`). Correct a new file's title if the file name made a
   poor one. Commit, `docs: topic file stubs for <RDa, RDb, …>`, merge
   fast-forward into `main`.
4. **The prompts.** `schedule.py prompts DIR` writes one prompt per
   launched reading, from its file: the questions it settles with what
   each answer changes, its task, its pages, its topic file and section,
   the `main` it starts from and its resources. Read each once: a prompt
   that needs a detail the file lacks (an image group id, a page that
   moved) gets it added by hand.
5. **Launch** every planned reading as a background subagent with its
   prompt: a fresh executor with no context but the prompt (Claude Code:
   the `Agent` tool, run in the background; OpenCode: the `subagent` tool;
   Antigravity: a new conversation per reading). A harness that cannot
   start one runs the readings one after another in this session, each
   from its prompt file, and the end report says so. Then wait; nothing
   is built from this session meanwhile, so
   the emulator and the build stay free for other sessions.
6. **On each report**, in the order they arrive:
   The mechanical part of what follows is `tools/sources/launcher.py`
   (`merge`, `bookkeep`, `resolve`); judging the report stays the launcher's.
   - **Merge**: from the main checkout, `git merge --ff-only work/rd<n>`.
     A refusal means `main` moved: rebase in that subagent's worktree
     keeping both sides, run `SourcesTest` there, merge again.
   - **Bookkeep**, in `work/readings` rebased on the new `main`, in
     this order:
     1. Read the reading's section of its topic file (the subagent's
        checks of step 5 are read, not trusted).
     2. For each question of the reading the report calls answered:
        `pool.py answer`; undecidable: `pool.py undecidable` with the
        witnesses the report names; neither: left as it is.
     3. Each new doubt the report lists becomes a question file. It is
        parked unless the launcher can name what waits on it and what
        its answer changes, from a block or item of the roadmap and not
        of its own invention.
     4. The pass goes into the reading's file with the questions it
        closed and narrowed and a note of one or two sentences; a block
        instead, if nothing was read. `python3 tools/sources/launcher.py
        bookkeep SPEC.json` does 3 and 4, the topic file's naming, the
        dead ends (into the reading's file) and the roadmap's table from
        one JSON, its shape in the script's docstring; by hand they are
        `pool.py question`, `readings.py pass` or `block`, `readings.py
        table`.
     5. If the tool says the reading is **spent**: dispose of each
        question left (`pool.py undecidable` or `pool.py park`), then
        `readings.py close RDn --date … --note …`. It is not launched
        again.
     6. Every change for a build the report names (a list entry or a
        reading the scan reads otherwise) goes into the roadmap's
        corrections item, [T2.28](../ROADMAP.md#t2-28), with its reading
        and topic file, and one that waits on the owner is named as a
        decision there; `docs/sources/wb/README.md`'s *Images done*
        extended (local, not committed).
     7. `./gradlew :core:test` in full and `python3 tools/sources/kb.py
        check`; commit `docs: RD<n> pass <k>, <what it closed>` (or
        `RD<n> done`, `RD<n> closed`, `RD<n> blocked`); merge
        fast-forward.
   - **Clean**: `git worktree remove --force` and `git branch -d` for
     that subagent; its scratch directory deleted (also when the subagent
     reported nothing: a run that read nothing still leaves a worktree, a
     branch and crops), the shared scan cache and the transcriptions
     under `docs/sources/wb/` kept.
   - **Replan**: `schedule.py plan` again; what became available, within
     the subagents now free, is stubbed, prompted and launched as above.
     A reading that just reported is launched again only if its pass
     closed a question or it has a pass left in its budget.
7. **The end**, when the plan launches nothing and no subagent runs:
   `gpu.py` clean, no browser left running, the loan returned, `git
   worktree list` showing the main checkout and `work/readings` alone
   (then that one removed too), `~/ai/tibetan-ocr/scratch/` empty, no
   `.playwright-mcp/` in the checkout (owner, 2026-11-07: nothing is left
   behind), and the report to the owner: each reading with the questions its
   passes closed, what was closed as spent or blocked and why, what
   stays open, what waits on what. Pushing waits for the owner's word;
   a push carries every session's commits.

## The subagent's sequence

Each step ends with its check; the next step does not start before the
check passes. `$W` is the subagent's worktree; `$S` its scratch
directory, `~/ai/tibetan-ocr/scratch/rd<n>/`.

### 0. The worktree

```bash
cd ~/Documents/Git/Zanshin_Calendar
W=../Zanshin_Calendar-wt/rd<n>
git worktree add -b work/rd<n> $W main
cp local.properties $W/
mkdir -p ~/ai/tibetan-ocr/scratch/rd<n>
```

No vectors are needed: a reading runs `SourcesTest` only. **Check:**
`git -C $W log -1` shows the `main` the prompt names (the stub commit).

### 1. The rules and the reading

Read, in this order: [README.md](README.md) (sigla, how the files
quote), [PLAN.md](PLAN.md) (*Before starting*, *The knowledge pool*,
*Tools*, *Workflow*, *Dead ends*), SPEC §8 (no text without a published
source, facts in our own words, no non-commercial licence), the
reading's file `readings/rd<n>.md` (its questions, its task, and its
log of earlier passes: a place a pass already read with the same
witnesses is not read again), each question file it names, the item
sections that wait on them, the topic file as it stands, `wb-contents.md`'s rows for the
chapters it will open, and the questions that name its pages
(`kb.py questions --open`, `kb.py cites`). Write down the page and image numbers to read (WB vol. 1:
image = page + 10; vol. 2: image = page + 8; check on the first scan).
**Check:** the list of pages, which are already machine-read
(`docs/sources/wb/README.md`, *Images done*), and the questions already
open on them.

### 2. The texts

- The etext of the volume, for searching: `bdrc.py etext $S/etext <IE
  id>` (the ids in README.md). The outline of a chapter, a count of
  pebbles, a search for a term: from the etext first, the scan after.
- The scans of the pages, into the shared cache so that the next reading
  finds them: `bdrc.py scans ~/ai/tibetan-ocr/scans/<image group>
  <image group> FIRST-LAST`; pages already there are not fetched again.
  KP and other works the same way, by their group. Lent scans (KD, BS,
  MK): only the subagent with the loan, by PLAN.md's *Tools*; the loan
  is returned and the cookie file deleted in the same step.
- A reading launched for the etext does all of its etext and catalogue
  work here; if a scan turns out to be needed after all, it takes a
  slot in step 3 like any other: the slots are locks, not assignments.

**Check:** every page of the list is on disk, and the first and last
image carry the printed page numbers expected.

### 3. The readers (the GPU)

Every model run goes through the slot lock, which waits for a free slot
and caps the run's memory at twice a reader's peak:

```bash
python3 tools/sources/schedule.py slot -- ~/ai/tibetan-ocr/venv/bin/python \
  tools/sources/hf_read.py yigdzin OUT IMG...
```

1. **Yigdzin-1 over all the pages** first: seconds a page, and the base
   text. OUT is `docs/sources/wb/yigdzin/` for WB vol. 2 (one file per
   image, as the folder has them) and `docs/sources/wb/vol1/yigdzin/`
   for vol. 1; other works under `$S`. Pages already read are skipped.
2. **MITRA as witness** over the pages that will be quoted, not over
   every page: 1.5–2 minutes a WB page, through the same `slot`. OUT is
   `docs/sources/wb/mitra/` or `wb/vol1/mitra/` likewise.
3. **Free the card** between the two and at the end: the reader exits by
   itself and the slot with it; `python3 tools/sources/gpu.py` must not
   name any process of this subagent's.

A slot that does not come free within twenty minutes is reported to the
launcher (a message), not worked around. **Check:** a `.txt` per image
in both folders for the quoted pages, one for Yigdzin-1 for the rest,
and `gpu.py` clean.

### 4. The scan

For each page to be quoted: `disagree.py yigdzin/N.txt mitra/N.txt
--scan IMG --sheet $S/dis-N.png`, then every flag read on the sheet and
the base text corrected, and the passage read once against the scan
itself (`scans.py stack` or `crop`, enlarged 3× or more; PLAN.md,
*Workflow*). Tables and lists are read digit by digit and entry by
entry. What the sheet and the eye leave unsettled, and only that, goes
to agy, one crop at a time (`agy_choose.py`, `agy_read.py`), by the
subagent that holds the agy turn; the others write the doubt down as a
doubt. **Check:** no flag of any quoted page left unread; each agy
answer judged against the scan, not taken.

### 5. The writing

Into the reading's own section of its topic file (the whole file, when
the file is its alone). **A topic file under `corpus/`** is a corpus file of
[STRUCTURE.md](STRUCTURE.md): there each passage is written with
`python3 tools/sources/pool.py passage <id> --title … --state … --tibetan F
--english F` (its id the printed pages, its state what was really done), the
facts in our own words as claims with `pool.py claim`, and the points
below apply to the claims' bodies; the `sources` skill
(`.claude/skills/sources/SKILL.md`) is the method. In a topic file of the
old shape:

- each passage in Tibetan script as it reads on the scan, with edition,
  page and image number, and the English beside it, the whole passage
  the facts come from; where the scan was not read, the machine reading
  marked as such;
- the facts the app will need, in our own words, in the shape the item
  section asks for (a course, a list of works, a count);
- every Tibetan word named English first, then script and Wylie in
  brackets at its first mention (SPEC §8.1; "the la, the life-spirit
  (བླ, bla)"); bla is never "soul", sri never "vampire";
- a modern author's text (Dr. Chenagtsang, KD's essays) quoted no
  further than the facts need; the public-domain texts in full;
- under a heading *Open* at the end of the section: every doubt met on
  the way that is not one of the reading's questions, **unnumbered**,
  each starting "Doubt:"; and under *Searched and not found*: each
  search without a result, with where it was made. The launcher files
  the doubts as questions (parked, unless something waits on them) and
  moves the dead ends into the reading's file, so neither is edited by
  the subagent.

Besides the topic file: the chapter's row in `wb-contents.md` (what has
now been read of it), and the topic file's row in README.md's index
(*State*: what was read on the scan, with the date; a stub's "nothing
read yet" replaced). Nothing else: not the roadmap, not PLAN.md, not
`questions/` or `readings/`, not SPEC or code. **Check**, against the list of
pages from step 1: every page appears with its image number;
`grep -c '[ༀ-࿿]'` on the section is not zero; no sentence about the
app or its code in the section; no Tibetan script or Wylie without its
English; nothing written from memory, nothing under a non-commercial
licence, no personal data; every doubt met in steps 3–5 (a flag left
unsettled, an agy answer not confirmed on the scan, a page not found, a
word not identified) is either settled in the text or a "Doubt:"
line under *Open*, and every search without a result is under
*Searched and not found*.

### 6. The tests and the commit

```bash
cd $W && ./gradlew :core:test --tests 'zanshin.core.SourcesTest'
cd $W && python3 tools/sources/kb.py check
python3 tools/sources/gpu.py
```

Both clean. Then one commit on `work/rd<n>` in the repository's style:
subject `docs: RD<n> read, <subject>`; body: the pages and images read,
with which readers and what was checked by eye, what was found, and
what stays open. No assistant signature of any kind (AGENTS.md).

### 7. The rebase, and stop

```bash
cd $W && git rebase main
```

A conflict is resolved keeping both sides (another subagent's section
or row is never dropped); after a rebase that touched a shared file,
`SourcesTest` runs again. Then the subagent **stops**: no merge into
`main`, no push, no edit in the main checkout, no removal of the
worktree. The launcher merges.

### 8. The report

The final message, for the launcher, in this order, every sentence
English (Tibetan script only in quoted passages and questions), each
item under its number, "none" only where the section holds nothing of
the kind:

1. the branch, the commit hash, and whether `main` moved under it;
2. the pages and images read, and with what (Yigdzin-1 only, with
   MITRA, by eye, agy for N crops);
3. what was found, in a few lines, with the topic file's section named;
4. each question of the reading on a line of its own, `q<n>:` and one of
   **answered** (the answer, with its passage id), **narrowed** (to
   what), **undecidable** (each witness read and what it shows, and what
   would decide it) or **not reached** (why); then, under "New doubts:",
   the "Doubt:" lines verbatim, or "none";
5. the dead ends, verbatim;
6. what the reading asked for and was not done, and why (pages missing
   on BDRC, a restricted volume, a *best after* reading not yet there,
   time), and any block: what did not answer, tried when, twice;
7. the scratch directory, and whether the shared scan cache gained
   pages;
8. `gpu.py`'s last line.

A subagent that is blocked (a loan that will not open, a volume that
answers 401, a site in error, no slot for twenty minutes) tries once
more after ten minutes, then says so in its report and stops, rather
than working around it with a new tool or a reading from memory.

## The prompt for a subagent

`schedule.py prompts DIR` writes it; this is its shape, for a prompt
written by hand:

```text
Read RD<n> for Zanshin Calendar: <the reading's Task, verbatim>.

The reading exists to settle these questions, and nothing else decides
whether it succeeded:
- q<n> (docs/sources/questions/q<nnnn>.md): <its title>
  What the answer changes: <its effect>

You are one of several readers working at once; follow
docs/sources/PROTOCOL.md, "The subagent's sequence", step by step, and
docs/sources/PLAN.md for how to read. Your worktree is
../Zanshin_Calendar-wt/rd<n>, branch work/rd<n>, from main at <hash>.
The reading's file, with its earlier passes:
docs/sources/readings/rd<n>.md. Read its log first and do not repeat a
pass it records.
Pages: <the reading's source>.
Your topic file: <file>; section "<heading>" in <file>.
[when the topic file is under corpus/:] Your topic file is a corpus file:
each passage with `pool.py passage`, the facts as claims (the sources skill).
Resources: <card | etext>, <loan>, <agy>, <best after RDm>. A model
runs only through `python3 tools/sources/schedule.py slot -- ...`, which
waits for a free GPU slot. The archive.org loan is <yours | not yours>;
agy is <your turn | not your turn: write doubts down as doubts>.

When to stop on a question: once every witness the reading's file and
PLAN.md name for the place has been read, and they still disagree or
none is legible, the question is undecidable on these witnesses. Say so,
name each witness and what it shows, and name what would decide it. Do
not enlarge the same crop again and do not look for one more witness
than the place has. A site that does not answer, a loan that does not
open or a file that is missing is a block: try it once more after ten
minutes, then report it as a block and stop.

Do not merge, push, edit the main checkout, number questions, edit
ROADMAP.md, PLAN.md, questions/ or readings/, or sign anything. Stop
after the rebase and report in the shape of step 8.

Before the report, check: step 5's check passed; each of the questions
above has its line under item 4 (answered, narrowed, undecidable or not
reached); every doubt met in steps 3-5 that is not one of those
questions is a "Doubt:" line under *Open* in your section; the report
has step 8's eight items in that order, every sentence English (Tibetan
only in quoted passages and questions), and items 4 and 5 say "none"
only where there is nothing of the kind.
```
