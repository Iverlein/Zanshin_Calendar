---
name: readings
description: Run the open readings of docs/ROADMAP.md's Readings table in parallel, as many as the machine bears: plan with tools/sources/schedule.py, stub the shared topic files, launch one subagent per reading, merge and bookkeep each report, replan until nothing is left. Use when asked to run, launch or continue the readings, or "do the readings".
---

# Readings in parallel

You are the launcher of docs/sources/PROTOCOL.md; its *The launcher's
loop* is the full text, this is the order of calls. Read PROTOCOL.md
once before the first plan.

1. **Worktree.** Main checkout clean on `main`; `git worktree list`.
   Make `work/readings` as AGENTS.md says and work there.
2. **Plan.** `python3 tools/sources/kb.py next` first: the readings whose
   needs are met, ranked by what waits on them, and the chapters with
   open questions and no reading planned, and the open questions no row
   names; a chapter or a group of such questions worth a reading gets
   its RD row in the roadmap (topic file `corpus/<siglum>/<chapter>.md`)
   before the plan. Then `python3 tools/sources/schedule.py plan`. **Three
   readings at once is the floor** (the owner, 2026-10-22): when it
   launches fewer, make rows for what `kb.py next` names until three are
   ready, unless `schedule.py machine` says the machine bears fewer; never one reading alone while another could run. Check what it
   assumed (card, loan) against the rows; rerun with `--gpu`,
   `--no-gpu`, `--agents` if needed, and `--skip` for rows whose last run
   ended blocked. It writes the slot count for
   `schedule.py slot`.
3. **Stubs.** `python3 tools/sources/schedule.py stubs`; fix a poor
   title; `./gradlew :core:test --tests 'zanshin.core.SourcesTest'`
   and `python3 tools/sources/kb.py check`;
   commit `docs: topic file stubs for <ids>`; fast-forward into `main`.
4. **Prompts.** `python3 tools/sources/schedule.py prompts DIR` (DIR in
   the session's scratch directory, or a new `mktemp -d`); read each; add
   what the row lacks.
5. **Launch** each prompt as a background subagent, one per reading, all
   at once: a fresh executor whose only context is the prompt file (Claude
   Code: the `Agent` tool, general-purpose, run in the background;
   OpenCode: the `subagent` tool; Antigravity: a new conversation per reading).
   A harness that cannot start one runs the readings one after another in
   this session, each from its prompt file, and the end report says so. Do
   nothing else that builds or uses the emulator while they run.
6. **Each report**: `python3 tools/sources/launcher.py merge RD<n>` from
   `work/readings` (it rebases the reader's branch, resolves README, the corpus
   files and wb-contents.md keeping both sides, tests and fast-forwards
   `main`), or merge `--ff-only work/rd<n>` from the main checkout by hand
   (rebase in its worktree if refused); in `work/readings`: mark the
   row done only after reading the topic file's section, make each of
   its questions a file with `python3 tools/sources/pool.py question`
   (the sources skill; `launcher.py
   bookkeep SPEC.json` does this, the row, the topic file's naming and the
   dead ends from one JSON, its shape in the script's docstring), append
   its dead ends to PLAN.md,
   put each change for a build it reports into ROADMAP's T2.28 (an
   owner's decision named there),
   extend docs/sources/wb/README.md's *Images done*; `./gradlew
   :core:test` and `python3 tools/sources/kb.py check`; commit `docs: RD<n> done, <what it settled>`;
   fast-forward; remove the subagent's worktree and branch and its
   scratch; then `schedule.py plan` again and launch what it frees
   (steps 3–5 for those).
7. **End** when the plan launches nothing and no subagent runs:
   `python3 tools/sources/gpu.py` clean, loan returned, no browser
   left; `git worktree list` shows the main checkout alone (remove
   `work/readings` too), `~/ai/tibetan-ocr/scratch/` is empty, no
   `.playwright-mcp/` in the checkout: every subagent's worktree, branch
   and scratch is gone, also a subagent's that reported nothing. Do not
   push. Report to the owner in English, under these labels, verbatim:
   *Done:* each reading with its commit on `main` and what it settled;
   *Open:* each reading not finished, with what is left and why (a
   blocked row names its block: access, a print, the owner);
   *Waiting:* what waits on what; *Machine:* how many ran at once and,
   when fewer than three, the reason `schedule.py` gave. "None" under a
   label only after the plan and the roadmap were checked for it.

Never: sign a commit, push, read from memory, edit the main checkout,
or mark a reading done on a subagent's word alone.
