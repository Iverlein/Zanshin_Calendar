---
name: question-sweep
description: Mark the knowledge pool's open, narrowed and parked questions that a later reading already settled. tools/sources/question_sweep.py lists the candidates in batches; one subagent per batch answers or narrows each question from the pool's own text; you merge. Use when asked to sweep, close or tidy the open questions, or for "question sweep" by name.
---

# Question sweep

Why: a reader who settles an old question usually corrects the passage and moves on, but
leaves the question file open. This sweep updates those files. It uses only text already in
the repository: no scans, no web, no model, no memory. When unsure, a question stays as it
is. A parked question (nothing waits on it) is swept like an open one: it can be answered,
and it is never unparked here.

Follow the steps in order. Do not skip one.

1. **Check the start.** In `~/Documents/Git/Zanshin_Calendar`: `git status` is clean and on
   `main`; `git worktree list`. Make your own worktree as AGENTS.md says:
   `git worktree add -b work/qsweep ../Zanshin_Calendar-wt/qsweep main`, and work there.

2. **Find the candidates.** In your worktree:
   `python3 tools/sources/question_sweep.py find <SCRATCH>/sweep --batches 5`
   (`<SCRATCH>` is the session's scratch directory, or a new `mktemp -d`). It writes `batch1.json` … `batch5.json` and
   `prompt1.txt` … `prompt5.txt` and prints the counts. Keep the counts for the report.

3. **Launch.** One background subagent per batch, all at once: a fresh executor with no
   context but its prompt (Claude Code: the `Agent` tool, general-purpose, run in the
   background; OpenCode: the `subagent` tool; Antigravity: a new conversation per batch). Each
   gets this prompt: "Your full instructions are in `<SCRATCH>/sweep/prompt<i>.txt`; read it
   and do exactly that. Never sign commits; do not push or merge."
   Five at once is enough; use fewer batches if the owner asks for a small run. A harness
   that cannot start a subagent runs the batches one after another in this session, each
   from its prompt file, and the report says so.

4. **On each report**, one at a time:
   - A report without the five labels of its prompt (Branch, Answered, Narrowed, Left,
     Odd) is not merged: read the subagent's commits instead and judge them as below.
   - Check two or three of its answers yourself: open the question file and the place it
     names, and see that the text there says what the answer says. If one is wrong, open
     that subagent's worktree, revert that question file (`git checkout main -- <file>`),
     commit, and say so in your report.
   - Merge: `python3 tools/sources/launcher.py merge qs<i>` from your worktree (it rebases
     `work/qs<i>`, runs the checks, and fast-forwards `main`).
   - Clean: from the main checkout, `git worktree remove --force ../Zanshin_Calendar-wt/qs<i>`
     and `git branch -d work/qs<i>`.

5. **End.** When all batches are merged: `./gradlew :core:test` in your worktree;
   `python3 tools/sources/kb.py check`. Remove your own worktree and branch the same way.
   `git worktree list` shows the main checkout alone; delete `<SCRATCH>/sweep`. Do not push.

6. **Report to the owner**, in English, under these labels, verbatim: *Candidates:* the
   counts of step 2; *Answered:*, *Narrowed:*, *Left:* the totals over all batches;
   *Reverted:* each answer reverted in step 4 with its reason, or "none"; *Odd:* what the
   subagents reported under that label, or "none"; *Commits:* the commits on `main`.

If you stop early: stop the subagents, remove every `qs<i>` worktree and branch that has no
commit (`git log --oneline main..work/qs<i>` is empty), and merge the ones that have commits
only after step 4's check.
