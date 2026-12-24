---
description: Readings and the written sources — published sources only, naming every Tibetan word, the shape of a reading (SPEC §8.1), the knowledge pool, the White Beryl above all and no Bon text, the tools in tools/sources/
trigger: glob
globs: '**/docs/sources/**, **/tools/sources/**, **/core/src/main/resources/texts/**, **/core/src/main/kotlin/zanshin/core/texts/**, **/.claude/skills/readings/**'
paths:
- docs/sources/**
- tools/sources/**
- core/src/main/resources/texts/**
- core/src/main/kotlin/zanshin/core/texts/**
- .claude/skills/readings/**
---

# Readings and the written sources

`docs/sources/` is the project's knowledge pool: the Tibetan texts behind the readings, one topic per file today and, since 2026-10-22, the layers of `STRUCTURE.md` (a corpus file per source chapter with passage ids, claims, question files, the registry `sources.yaml`; a new reading is written in them, an old topic file split when next touched) (personal mansions, yogas, karaṇas, lunar dates, mansions, the *kun phan me long*, …), in Tibetan script as read on the scans with the English beside, editions, pages and open questions; `wb-contents.md` maps WB's 35 chapters and what has been read of each; `PLAN.md` says how to read and record (rules, tools, the knowledge pool, dead ends), `PROTOCOL.md` why a reading runs, when it stops and how readings run in parallel (at most three subagents, a launcher that merges and bookkeeps; the `readings` skill in `.claude/skills/`), and `docs/sources/readings/`, one file per reading, what is still to be read, apart from what is to be built (`docs/ROADMAP.md`'s *Readings* lists the ones not finished). Read both before building any of them.

`tools/sources/` holds the reading tools: `bdrc.py` (BDRC etexts, a search of them, and scans), `scans.py` (crops, rows, stacks and an OCR line's place on the page, for reading by eye), `hf_read.py` (the main reader: BDRC's Yigdzin-1 OCR model on the GPU, MITRA as witness), `ocr_bench.py` (readers scored against the BDRC benchmark), `agy_choose.py` (agy picks between two readings at each flag), `mansion_verses.py` (builds docs/sources/mansion-verses.md), `gpu.py` (checks no model is left on the GPU), `agy_read.py` (agy, for single hard crops), `bdrc_ocr.py` (BDRC's local OCR), `disagree.py` (where two readings differ, with the scan lines to check), `align_flags.py` (a pool passage's Tibetan aligned with a reader's page text: `flags` lists the differing places with reader line and fraction along it, `sheet` cuts each from the page image with the `scans.py line` crop into contact sheets of 10, for re-reading a passage on another print), `score_reading.py` (a reader's error rate against a scan reading), `local_read.py` (general vision models via `llm-serve`; none reads Tibetan well), `ndl.py` (NDL catalogue), `archive_lend.py` (BDRC's scans lent on archive.org, read in its reader under the owner's login), `locate.py` (a phrase in the etexts, another print's image mapped to the etext's pages, a word in Steinert's 64 dictionaries), `bdrc_search.py` (BDRC's full-text search, exact phrases, in a headed work browser), `readings.py` (the readings, one file each in `docs/sources/readings/`: `new` for questions that have a purpose, `pass` a pass with the questions it closed, `block`/`unblock`, `close` a spent one, `sync` parked and open in step with the questions, `table` the roadmap's list, `purpose QID` why a question can or cannot be scheduled), `schedule.py` (which readings can run now, at most three at once, their prompts and stubs, and the GPU slot lock), `kb.py` (the index of the pool, `docs/sources/STRUCTURE.md`: `check` what the files get wrong, `coverage` each source's pages by reading state, `passage`/`cites` who cites what, `next` what can be read and which questions it settles, `search`, `serve` the index in a browser through Datasette with the saved queries of `datasette.yaml`; `check` runs beside `SourcesTest`), `pool.py` (writing to the pool in its layers: `stub`, `passage`, `claim`, `question`, `answer`, `park`, `unpark`, `undecidable`, `drop`, and `anchor`/`split`/`index` for the migration; driven by the `sources` skill in `.claude/skills/`, which is the method for finding the passage behind a fact and recording what a session learns)), `launcher.py` (the launcher's mechanical steps of PROTOCOL.md step 6: `merge` rebases a reader's branch on `main`, resolves the shared files keeping both sides, runs `kb.py check` and `SourcesTest` and fast-forwards `main`; `bookkeep` files a report's doubts as question files (parked unless a purpose is given), records the pass in the reading's file with the questions it closed, has its topic files name it and puts its dead ends into the reading's file; `resolve` alone for a conflict by hand). `numwords.py` (`spell` a run of word-numerals, `check FILE` every «words(figure)» of a corpus file against the figure printed beside it: OK, NO or ??; WB spells most long figures twice, so a NO is a lead for a second check, and the figures of q1317–q1332 and the ch. 17 «victor»/nāga glosses were settled this way on 2026-11-21; a script, no model). `question_sweep.py` (`find` lists the open questions a later text names as possibly settled, in batches with a prompt each; `narrow` marks one narrowed; driven by the `question-sweep` skill in `.claude/skills/`). `quote_lock.py` (the quote lock `pool.py answer` and `question_sweep.py narrow` run before they write, refusing on a problem: every «…» of the body verbatim — Tibetan exactly, tsheg, shad and footnote figures kept — in a file the body cites by name, passage id, `--cites` or question number, or anywhere in `docs/` when it cites none; no Chinese or Japanese outside «…» those files do not hold, no full-width mark; `check QID --body FILE` alone; tests `test_quote_lock.py`; a script, no model). Downloads stay in a scratch directory.

## Rules

- **No text without a published source** (SPEC §8). Readings live in
  `core/.../texts/Texts.kt`, each with a `Source` and `License`, their text in
  `core/src/main/resources/texts/texts.properties`; `TextsTest` fails if an
  annotation lacks a source, `CatalogTest` if a text lacks its catalog entry. Never write a reading from memory, and never
  copy copyrighted wording: state its facts in your own English (F-Droid needs
  every asset licensed).
- **Name every Tibetan word so that it can be found** (SPEC §8.1):
  English name first, then its Tibetan script and Wylie in brackets,
  "the la, the life-spirit (བླ, bla)". Every word, not only titles:
  terms, spirits, deities, persons, publishers, words written in
  phonetics (Losar, tsok); everywhere: readings, notes, list wordings,
  source lines, rows, labels, balloons, diagrams, the store listing.
  Never script or Wylie alone; the bracket at the first mention in each
  text, the name alone after it; in code `Ewts.named(english, wylie)`.
  `CatalogTest` and `TranslationsTest` check it. Identify an abbreviated
  title from the source or a catalogue (BDRC, 84000), never from memory.
- **དཔའ་བོ (dpa' bo) is a ḍāka, not a hero** (the owner, 2026-12-24): "not
  heroes and dakinis, but dakas and dakinis, as it is more traditional to
  translate pavo as daka"; the heroic, even daring character is meant in
  the word, and stays in it unsaid. So the ones who gather with the
  ḍākinīs, come with Guru Rinpoche on the tenth and are offered to at the
  feast are "the ḍākas (དཔའ་བོ, dpa' bo) and ḍākinīs", in Russian «даки и
  дакини»: in the catalog, the interface, the listing and the pool's own
  English alike (`CatalogTest`). དཔའ་མོ (dpa' mo) beside them is a ḍākinī
  as well, never a "heroine": དཔའ་བོ་དང་དཔའ་མོ is "the ḍākas and ḍākinīs"
  (the owner, the same day, on "ḍākas and heroines"). A hero of the world
  stays one: the yoga
  named Hero, the hero's tiger funeral, the fighting ground, the hero
  among the five qualities of ground, and Mañjuśrī the solitary hero in a
  tantra's title.
- **Every reading in the shape of SPEC §8.1** (*The shape of a reading*,
  13 rules): the ruling first in a paragraph of 20–60 words, every other
  fact a row in the fixed order and labels, *How it falls* today's line
  only, boilerplate once per family, one vocabulary (goes well, goes
  badly, Good for, Avoid, Remedy:), a verse's image marked as an image,
  nothing about the app and no editor's note in a reading, plain
  sentences, names uniform, the family's pattern matched, the Russian
  the same shape. The reader is a beginner (D32, 2026-12-16): the text says
  what the verse means, what a family's entries share stands once, as its
  line `about.<Family>` or its class's text, and a rite or a spirit has its
  line `word.<Wylie>`; run `python3 tools/text_audit.py <Family>` on what
  was written, since `CatalogTest` lets a family's repeated share only
  fall. Read the rule and its three examples before writing
  any reading; the old readings are brought to it by ROADMAP X3–X10.
  A row is a catalog entry `<reading>.<row>` (SPEC §8.2), never a
  sentence of the paragraph. `CatalogTest` holds the shape: rows only
  of `ReadingRow`'s, the Russian with every row, no
  paragraph over 60 words, none of rule 8's and 9's words, and D7's
  one name and one bracket per Tibetan word across the catalog, the
  interface and the listing (`ReadingShape.kt`). Families not yet in
  the shape are allowed their breaks in its `ALLOWANCE`, one line per
  ROADMAP item with a count: a block of X3–X10 deletes its item's line
  once its families pass, a count may only fall, and nothing new is
  ever added to it; a new family is mapped to its item in `FAMILIES`.
- **Readings fill the knowledge pool** (docs/sources/PLAN.md, *The
  knowledge pool*): everything a session learns from a source goes into
  `docs/sources/` in that session and is committed, each passage in its
  verified Tibetan script with the English beside it, finds made in
  passing too (WB's structure in `wb-contents.md`), searches without a
  result in the reading's file. A reading is marked done only
  when its topic file holds it; `SourcesTest` checks that.
- **A reading settles points; it is never run for the sake of reading**
  (owner, 2026-12-12; docs/sources/PROTOCOL.md, *Why a reading runs* and
  *When a reading stops*). A question is read for only when it names what
  waits on its answer (`waits:` a block, a roadmap item, a SPEC section)
  and what the answer changes in the app (`effect:`); any other is
  parked, a doubt met in passing too. A reading is made with
  `readings.py new` for such questions and for nothing else: not to fill
  a subagent, not because a chapter is unread, not because a question has
  no reading. Two passes in a row that close no question and the reading
  is spent: it is closed, each question left marked undecidable with its
  witnesses or parked, and not launched again. One that waits on a site,
  a loan or a file is blocked, not retried. At most three run at once,
  a ceiling. `kb.py check` enforces all of it.
- **No text under a non-commercial licence** (CC BY-NC and the like): F-Droid
  would label the app *Non-Free Assets*.
- **The White Beryl counts above every other source but the Four Tantras on
  medicine, and no Bon text is a source** (SPEC §8.1). A source that differs
  from WB on a medical point is traced to what it rests on first: from the
  Four Tantras it is followed, from anything else WB stands. **Mipham
  comes next** (owner, 2026-10-20): his notes on WB (vol. 2, pp. 474–541)
  and his other writings decide where WB is silent or terse, above the
  *Moonbeams*, the manuals and modern authors such as Gyurme Dorje (SPEC §8). The Bon *snang srid me long* (`docs/sources/README.md`,
  SN) is a witness to WB only: read it to check WB, never build or cite
  what only it gives.
  **The treasures of Rtsa gsum gling pa (TSL), everything that traces
  back to him, and every text of Khenpo Tsewang Dongyal (KTD) are
  sources** (owner, 2026-11-07): the treasures (TSL) rank equal to
  Mipham's word, below WB; a disagreement between the two is the owner's
  to settle; KTD ranks beside the manuals; the same licence rule for both
  (the modern works facts only, never their wording).
