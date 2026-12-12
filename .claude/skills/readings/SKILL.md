---
name: readings
description: Run the readings of docs/sources/readings/ that have a question to settle, at most three at once: see what can run with tools/sources/kb.py next and schedule.py plan, launch one subagent per reading, merge each report, record its pass with the questions it closed, close what is spent, stop when nothing is left. Use when asked to run, launch or continue the readings, or "do the readings". It never makes a reading to have something to run.
---

# Readings: settle questions, then stop

You are the launcher of docs/sources/PROTOCOL.md. Read its sections *Why a
reading runs*, *When a reading stops* and *The launcher's loop* once before
the first plan; this file is the order of calls. Run every command from the
repository root of your worktree.

The rule that decides everything (the owner, 2026-12-12): **a reading
settles questions that something waits on. It is never run for the sake of
reading.** If nothing can run, the right result of this skill is a short
report that says so.

1. **Worktree.** The main checkout is clean and on `main`; `git worktree
   list`. Make `work/readings` as AGENTS.md says and work there.
   **Check:** `git -C <worktree> status` is clean.

2. **What can run.** `python3 tools/sources/kb.py next`, then `python3
   tools/sources/schedule.py plan`.
   - If the plan says "launch now (0)", **go to step 8**. Do not make a
     reading, do not give a question a purpose, do not unpark anything to
     get a launch.
   - `kb.py next` may list questions "with a purpose and an effect that no
     open reading names". For those, and only those, make a reading:
     `python3 tools/sources/readings.py new --title "…" --source "<work,
     volume, pages, images>" --questions q<n>,q<m> --topic
     corpus/<siglum>/<chapter>.md --task "<what to read and how>"`. Group
     questions of the same pages into one reading. The tool refuses a
     question without a purpose; do not work around the refusal.
   - A question's `waits:` and `effect:` are never yours to invent. They
     come from a block or item of docs/ROADMAP.md that needs the answer, or
     from the owner. If you believe a parked question matters, write it
     under *Open* in your report with the block you think waits on it.
   - At most three readings run at once. Fewer is normal. `--agents N`
     lowers the number; `--gpu`/`--no-gpu` correct a wrong guess about the
     card.

   **Check:** every reading under "launch now" shows the questions it
   settles.

3. **Stubs.** `python3 tools/sources/schedule.py stubs`; fix a poor title;
   `./gradlew :core:test --tests 'zanshin.core.SourcesTest'` and `python3
   tools/sources/kb.py check`; commit `docs: topic file stubs for <ids>`;
   fast-forward into `main`. Skip the commit when the stubs changed nothing.

4. **Prompts.** `python3 tools/sources/schedule.py prompts DIR` (DIR in the
   session's scratch directory, or a new `mktemp -d`). Read each prompt; add
   a detail the reading's file lacks (an image group id, a page that moved).
   **Check:** each prompt lists the reading's questions with "What the
   answer changes".

5. **Launch** each prompt as a background subagent, one per reading, all at
   once: a fresh executor whose only context is the prompt file (Claude
   Code: the `Agent` tool, general-purpose, run in the background; OpenCode:
   the `subagent` tool; Antigravity: a new conversation per reading). A
   harness that cannot start one runs the readings one after another in
   this session, each from its prompt file, and the end report says so. Do
   nothing else that builds or uses the emulator while they run.

6. **Each report**, one at a time, in this order:
   1. Merge: `python3 tools/sources/launcher.py merge RD<n>` from your
      worktree (it rebases the reader's branch, resolves the shared files
      keeping both sides, tests and fast-forwards `main`).
   2. Read the reading's section of its topic file. The report is checked
      against it, not trusted.
   3. For each question the report calls **answered**: write the answer to
      a file and run `python3 tools/sources/pool.py answer q<n> --date
      <today> --body FILE --cites <passage ids>`. For each it calls
      **undecidable**: `python3 tools/sources/pool.py undecidable q<n>
      --date <today> --body FILE`, the body naming every witness read, what
      each shows and what would decide it. A question the report calls
      narrowed or not reached stays as it is.
   4. Write the bookkeeping spec (its shape is in the docstring of
      tools/sources/launcher.py) and run `python3 tools/sources/launcher.py
      bookkeep SPEC.json`: `closed` the questions of step 3, `narrowed`
      the narrowed ones, `note` one or two sentences on what was read and
      what that settled; each new doubt of the report a question, with
      `null` as its purpose (it is filed parked). If nothing was read
      because something outside did not answer, give `"blocked": "<what,
      tried when>"` instead of `closed`, `narrowed` and `note`.
   5. If the tool prints that the reading **is spent**: for each question
      it names, run `pool.py undecidable` (the witnesses are in the
      reading's passes) or `python3 tools/sources/pool.py park q<n> --note
      "<why>"`; then `python3 tools/sources/readings.py close RD<n> --date
      <today> --note "<what the passes read and why it stops>"`.
   6. A change for a build the report names goes into ROADMAP's T2.28 (an
      owner's decision named there). Extend docs/sources/wb/README.md's
      *Images done* (local, not committed).
   7. `./gradlew :core:test` and `python3 tools/sources/kb.py check`; commit
      `docs: RD<n> pass <k>, <what it closed>` (or `RD<n> done, …`, `RD<n>
      closed, …`, `RD<n> blocked, …`); fast-forward `main`; remove the
      subagent's worktree and branch and its scratch.

   **Check:** `python3 tools/sources/readings.py show RD<n>` shows the pass
   and each question's state as the report gave it.

7. **Replan.** `python3 tools/sources/schedule.py plan` again and launch
   what it lists (steps 3–5). A reading that is blocked, spent, done or
   closed is not in the plan; do not launch it by hand.

8. **End**, when the plan launches nothing and no subagent runs: `python3
   tools/sources/gpu.py` clean, loan returned, no browser left; `git
   worktree list` shows the main checkout alone (remove `work/readings`
   too), `~/ai/tibetan-ocr/scratch/` is empty, no `.playwright-mcp/` in the
   checkout. Do not push. Report to the owner in English, under these
   labels, verbatim:
   - *Settled:* each question closed, with its reading, whether answered
     or undecidable, and the commit on `main`;
   - *Stopped:* each reading closed as spent or blocked, with the reason
     and what would reopen it;
   - *Open:* each reading still open, with the questions left and the
     passes it has had; and any parked question you think matters, with
     the block you think waits on it;
   - *Machine:* how many ran at once.

   "None" under a label only after `kb.py next` was read for it. When
   nothing could run, *Settled:* and *Stopped:* are "none" and *Open:*
   repeats what `kb.py next` printed about questions without an effect.

Never: sign a commit, push, read from memory, edit the main checkout, mark
a question answered on a subagent's word alone, give a question a purpose
of your own invention, make a reading to fill a free subagent, or launch a
reading the plan does not list.

Before the report, check: no reading is spent and still open (`kb.py
check` is clean); every pass you recorded names the questions it closed;
the report has the four labels in that order.
