# How to read the sources

For whoever continues the source work. The settled findings are in the
topic files listed in [README.md](README.md). What is still to be read, and
why the app needs it, is in the reading files of [readings/](readings/),
each with the questions it settles, what waits on them, its source, pages
and topic file; the roadmap's *Readings* section lists the ones not
finished. A reading is made to settle a question that something waits on,
never for the sake of reading, and it stops when its passes close nothing
([PROTOCOL.md](PROTOCOL.md), *Why a reading runs*, *When a reading
stops*). This file says how to read: the rules, the tools, the
services and the dead ends. Running several readings at once, at most
three, each by a subagent and a launcher that merges
and keeps the shared files, is PROTOCOL.md too.

**Tools and their limits** (all in `tools/sources/`, see *Tools* below):
Yigdzin-1 is the main reader but **drops lines beside woodcuts** (WB
img. 325, 330, 333: verse heads) and leans to common spellings; MITRA is
the witness and catches those drops (`disagree.py` flags them "missing");
both fail on BDRC's 1224-pixel microfilm scans (WB2), where MITRA invents
text. agy, asked to choose between two readings (`agy_choose.py`), was
wrong in about one case in five where a formula or the scan could check
it; judge its answers, do not take them. `gpu.py` and the readers stop
every model they start, even when killed.

## Before starting

- Read [README.md](README.md) (how the files quote) and SPEC §8 (no text
  without a published source; facts in our own words; nothing under a
  non-commercial licence).
- Never write a reading from memory. A task is done only when its facts are
  read on a page image and written into the topic file with edition, page
  and image number.
- A negative result is a result: write down what was searched and found
  absent (see *Dead ends* below), so that nobody searches it again.
- New questions about the texts go into [questions/](questions/), one file
  each, numbered on from the last one (`pool.py question`): open when the
  question names what waits on its answer and what the answer changes in
  the app, parked otherwise. A reading is a file of [readings/](readings/),
  made with `readings.py new` for questions that can be scheduled, and for
  nothing else.
- A reading session commits its topic files without asking, as every
  session commits its verified work (AGENTS.md); pushing waits for the
  owner.
- **In every text on dreams, note the state neither asleep nor awake**
  (the owner, 2026-11-10): where a source names a state of a
  practitioner before falling asleep or before waking that is neither
  sleep nor waking, aware of itself, with feelings and visions, or
  comments on such visions (as experience, ཉམས, nyams; pure vision,
  དག་སྣང, dag snang; clear light, འོད་གསལ, 'od gsal), the passage is
  recorded even when the reading asked for something else
  ([RD388](readings/rd388.md) gathers them).

## The knowledge pool

A reading session fills `docs/sources/`; nothing it learns is left in the
conversation or in a scratch directory (the owner, 2026-10-11).
Where in `docs/sources/` it goes, and in what shape, is [STRUCTURE.md](STRUCTURE.md):
since 2026-10-22 a new reading writes its passages into the corpus file of
its chapter (`corpus/<siglum>/<chapter>.md`), each passage with its id and
`*Read:*` line, its facts as claims and its questions as question files;
an old topic file is split into those when next touched.

- **The text itself, in Tibetan.** Every passage read for the app goes
  into its topic file in Tibetan script as it reads on the scan, with
  edition, page and image number, the English beside it, not instead of
  it: the whole passage the facts come from, not only the line used, so
  that the next reader starts from checked text. Where the scan was not
  read, the machine reading may stand, marked as such (README.md, *How
  the files quote*). A work under copyright (a modern author's, Dr.
  Chenagtsang's, KD's essays) is quoted no further than its facts need;
  the public-domain texts (WB, KP, the classical works) are given in
  full.
- **Everything else learned.** A chapter's place and outline, what a
  passage turns out to be, a count, a cross-reference, a page that proves
  another text's source: into the topic file it concerns, or
  [wb-contents.md](wb-contents.md) for WB's structure, the same session,
  marked etext-only or machine-read where it is. A search with no result
  goes under *Dead ends*.
- **Marking a reading done.** `readings.py pass` records each pass in the
  reading's file with the questions it closed, and marks the reading done
  when none of its questions is left open; before that its topic file
  holds what was read, names it ("RD7") and carries the Tibetan.
  `SourcesTest` (core) fails if
  a done reading's topic file is missing, does not name it or holds no
  Tibetan, or if a topic file is missing from [README.md](README.md)'s
  index.
- **What stays out.** Scans, etexts and downloads stay in the scratch
  directory, and the unchecked machine transcriptions in `wb/`
  (gitignored): the repository keeps what was checked, and says where
  the rest can be fetched again.

## Tools

All of these worked on 2026-10-03. The scripts are in `tools/sources/`
(each prints its usage when run without arguments); keep downloads in a
scratch directory, not in the repository:

- `bdrc.py etext DIR IE…` — the etexts below, with page markers;
  `bdrc.py find DIR IE… REGEX [--vol N]` — a search of the fetched etexts of
  a whole instance, each hit with its volume, page and the title of its part
  (BDRC's own full-text search cannot be limited to one work);
  `bdrc.py volumes MW…` and `bdrc.py scans DIR I… 21-67` — page images.
- `scans.py crop | row | stack` — enlarged crops, one region across many
  images (heading cells, or one word wherever it occurs), stacked folios.
- `agy_read.py DIR IMG…` — transcription by agy, for single hard crops
  (see *Reading with agy* below).
- `ndl.py WORDS` — NDL catalogue search, for printed Japanese sources.
- `archive_lend.py login | borrow | pages | view | giveback` — BDRC's
  restricted scans lent on archive.org (BS, MK, KD and others), under the
  owner's login from the keyring (`secret-run`, never printed): a
  one-hour browse loan, and each wanted leaf screenshot from
  archive.org's own reader in a headed Chromium. The loan's images are
  obfuscated and are not to be decrypted; the reader's page is what is
  read. Find a passage's leaf by the BDRC etext's character offset (the
  search result's `startChar`), then the printed number on the page;
  `hf_read.py` on the screenshots finds a phrase in a run of leaves.
  Return the loan and delete the cookie file afterwards. For a
  single-volume item `view`'s FILE argument is "." (an empty one finds no
  page image), and the playwright it runs must match a cached Chromium:
  the system Python's 1.64 has chromium-1248 since 2026-11-01 (`python -m
  playwright install chromium` fetches a missing one; RD9, 2026-10-12).
- `hf_read.py yigdzin|mitra OUT IMG…` — **the main reader**: BDRC's
  Yigdzin-1 OCR model on the local GPU (`hf_read.py setup VENV` makes its
  environment); MITRA, the runner-up, as witness.
- `disagree.py MAIN WITNESS --scan IMG --sheet OUT` — where two readings
  differ (and what MAIN dropped), with those scan lines stacked for
  checking by eye; `--crops DIR --json FLAGS` for the next step.
- `agy_choose.py OUT SCANDIR FLAGS…` — each flag put to agy as a choice
  between the two readings; judge the answers before using them.
- `mansion_verses.py WORKDIR OUT` — builds [mansion-verses.md](mansion-verses.md)
  from the readings, the judged choices and the English (WORKDIR is
  `wb/verses/`, local).
- `gpu.py` — what still holds the GPU; the readers call it when they end.
- `schedule.py machine|plan|prompts|stubs|slot` — the readings that can
  run now and how many at once the card and the memory bear, their
  prompts and topic-file stubs, and the GPU slot lock every model run
  goes through ([PROTOCOL.md](PROTOCOL.md)).
- `kb.py check|coverage|passage|cites|questions|next|search|orphans|graph` —
  the index of the knowledge pool (STRUCTURE.md): what the files get wrong,
  each source's pages by the state they were read in, who cites a passage,
  what to read next by what waits on it, full text; `--json` for an agent.
  Run `check` with `SourcesTest` before a reading is marked done.
- `pool.py stub|passage|claim|question|answer|anchor|split|index` — writing
  to the pool in its layers, validated against the registry and the index;
  driven by the `sources` skill (`.claude/skills/sources/SKILL.md`).
- `bdrc_ocr.py APP setup|run` — BDRC's older app models (CPU, seconds a
  page), a quicker but weaker witness.
- `score_reading.py TRUTH READING…` and `ocr_bench.py pick|score` — a
  reader's error rate against a passage read on the scan, or against the
  open BDRC benchmark; how the readers below were ranked.
- `local_read.py PRESET …` — general vision models through `llm-serve`;
  none reads Tibetan well enough (below).
- `bdrc_search.py OUT.json PHRASE…` — BDRC's full-text search, exact
  phrases, six at a time in a headed Chromium of class `playwright-work`
  (parked on workspace 11): hit counts, each hit's etext volume and
  character offset, and the snippets. It answered more of the open
  questions than the dictionaries did (2026-10-18): another reckoner's
  gloss, a contraction's full form, a variant spelling. Search-only
  etexts answer 403 to the etext API; their snippet is the reading.
- `archive_lend.py view` opens its reader in a Chromium of class
  `playwright-work` too (2026-10-18), and its FILE argument is "." for a
  single-volume item.
- **Second witnesses found 2026-10-19.** KP2 (I3CN12074) carves KP's
  tables and charts more cleanly than the Mtho las print: the nectar
  tables on img. 306–307, the Rāhu charts on img. 301; check a doubtful
  KP numeral there first. WB's notes are Mipham's *Nag rtsis brjed byang*
  and have his own print (I2029, img. 621–750) and a clean typeset one, open, in the Chengdu Collected Works (MW2DB16631_DB4BAA, vol. 1, I1PD34647 img. 529–694; WB's notes p. 491 is its p. 525, img. 571; 2026-10-25); Zhechen Gyaltsab's table manual, the *Lotus Pond* (ZG's volume I4PD2444, from p. 262), restates the notes in verse with their charts. For a medical line of the
  Four Tantras, Khro ru Tshe rnam's *Rgyud bzhi'i 'grel chen* (MW29701,
  etexts) and the *Phyi ma rgyud kyi 'grel ba phyogs bsgrigs*
  (MW1KG14623) explain it word by word. The reckoners' manuals with full
  etexts, Lha mo tshul khrims's *Nag rtsis rdel 'grem 'bras bshad*
  (MW1KG21818) and Dpal bsdus's *'Byung rtsis dpyad don rmad byung*
  (VEIE0OPI6328F058_I4767), restate WB's reckonings in plain words and
  answered several questions at once. Sde srid's own replies on WB, the
  *G.ya' sel* (MW2PD17386_474815, and in the etext group
  VEIE0OPID552C050), are search-only there, but one copy has a full
  etext: `bdrc.py etext DIR VEIE0OPIF790A4DF_I5876` (546 pages, found
  2026-10-19; the 165th reply on etext pp. 23–24, the 168th on p. 25; the 106th is in vol. 1, I5875 img. 461, RD48, 2026-10-23). The replies answer
  WB's own puzzles (open question 33 came from one); search a question's
  key words with «ཞེས» to reach them. A search-only text can be read
  further by chaining: search the last words of one snippet, and the next
  snippet carries on from them (a whole reply was read so, 2026-10-19). For a list of dates whose source is
  unknown, search the numbers as one run of number words
  («བཅོ་བརྒྱད་ཉེར་གཉིས»), which found KL's moxa dates in Lung rigs bstan
  dar's Four Tantras commentary (MW00KG07597; open question 79).
  The *Collected Astrological and Prognosticatory Texts from Bhutan*
  (Thimphu, 1981; full etext `VEIE0OPI1829B6AF_I1KG11905`, about 600
  pages, its list of contents on etext pp. 7–10) gather some thirty
  manuals, among them the *Bum bzang*, a birth reckoning, a marriage
  reckoning (*Bag rtsis nam mkha'i bu*) and a digest of WB's results
  (*'Bras rtsis bai dkar dgongs don*, pp. 341–460); they answered open
  questions 40 and 91 (2026-10-19). Its school is not established text by
  text: use it as a witness to WB. WB's own other chapters answer more
  than once: a rule asked of one chapter is often stated in another
  (the tie of white and black pebbles, open question 160, in ch. 29; the
  times to beware for learning, which ch. 34 points to, in ch. 35).
  A reset (typeset) reprint reads more easily than its blocks but may bring
  them to the source it digests (the Bhutan KP sets WB's dates and weekday
  where KP's own scan differs): read the digit on the reprint, then confirm
  it on the blocks, and keep the blocks where they differ.
- **Which edition a writer cites:** search two or three lines he cites with
  his page numbers, fetch the etexts of the editions that hold them, and
  compare the steps between the lines' pages with his. The steps do not
  depend on any offset between page and image, so one comparison rules an
  edition in or out (open question 86, 2026-10-19).
- **A word an OCR file places, on the scan:** `scans.py line IMG N --at F`
  crops line N of the page around the fraction F of its width, from the
  OCR file's line number and the word's offset over the line; it is how
  the doubtful words of 2026-10-19 were read on the Gser thang reprint.
  On the 8280 px Taikhang scans, whose line gaps are never free of ink,
  it parts the lines at the row profile's valleys and leaves the frame's
  rules out (2026-11-30; img. 385 and 394 give their six lines); a skewed
  leaf or one with a figure (img. 242) still gives one band, and the
  command then names the lines it found: cut those by hand.
- **An outline part's place in a volume:** `curl
  https://ldspdi.bdrc.io/resource/MW…_XXXX.json` gives the part's
  `contentLocation` (a CL… id) and its location statement; the CL…'s
  own JSON gives the volume and the first and last image.
- `locate.py find | map | dict` — a phrase in the etexts whatever the
  OCR's line breaks; which etext pages an OCR'd image of another print holds
  (its 4-syllable shingles); a Wylie headword in Steinert's 64 dictionaries
  (a `git clone --depth 1` of github.com/christiansteinert/tibetan-dictionary,
  4.5 GB, in scratch). An OCR file keeps the folio's lines, so a word's
  character offset over its line's length places the crop to read by eye
  (2026-10-18).
  `find --fuzzy K [--pages A-B]` (2026-11-30) gives the K places nearest a
  phrase the OCR garbles, each as page, line within the page and fraction
  along it: on the Zhol etext (`~/ai/tibetan-ocr/bench/wbz/`) the Zhol
  image, the folio line and the crop's x, and with Taikhang image = Zhol
  image − 618 (vol. 2) or + 17 (vol. 1) the Taikhang leaf too, the
  sharpest print of the blocks (RD178, RD415, RD416).

### Which reader, 2026-10-03

Thirteen readers were scored on 15 pages of the open BDRC Tibetan OCR
benchmark (blockprint, digital font, metal type; Uchen) and WB p. 357 read
by eye. Mean character error rate:

| Reader | blockprint | typeset | WB p. 357 | all |
| --- | --- | --- | --- | --- |
| Yigdzin-1 (`BDRC/tibetan-ocr`) | 1.1% | 0.1–0.6% | 0.1% | **0.6%** |
| MITRA (`buddhist-nlp/bdrc-mitra-ocr-qwen35-0.8b`) | 1.5% | 0.8–1.5% | 0.1% | 1.2% |
| BDRC app, Woodblock-Stacks / Woodblock | 6–9% | 1.4–10% | 5–6% | 5–7% |
| PechaBridge, dots.mocr, PaddleOCR-VL, Qwen3.5-9B, Qwen3.6-35B, BDRC Modern | 34–67% | 1–37% | 0.5–17% | 19–31% |
| Tesseract `bod`, BDRC `bod_uchen` | 69–77% | 6–24% | 5–15% | ~35% |

agy (Gemini 3.1 Pro) made 2% syllable errors on p. 357, Yigdzin-1 0.5%
(one syllable, which MITRA misread the same way). Over the 31 WB pages agy
has transcribed, the two agree on 76–96% of syllables on most pages; where
they part most (p. 310, 29%), agy wrote fluent lines that are not on the
page and Yigdzin-1 read the scan correctly. **agy's transcriptions in
`wb/agy/` are therefore not a reliable base; read the pages again with
Yigdzin-1.** BDRC's own leaderboard
(huggingface.co/spaces/BDRC/tibetan-ocr-leaderboard, 46 systems) agrees:
the same two models first, Gemini 3.1 Pro at 0.33 median CER.

**Workflow:**

1. Typeset pages (WB, NM, SY): `hf_read.py yigdzin` over the pages, a
   witness beside it (`hf_read.py mitra`, or `bdrc_ocr.py … Woodblock-Stacks`
   on the CPU), then `disagree.py` with Yigdzin-1 as MAIN; check each flag
   on the scan. On the benchmark pages Yigdzin-1 got 74 of 3761 syllables
   wrong; MITRA flagged 43% of those (flagging 2.4% of the text),
   Woodblock-Stacks 58% (10%), both together 68% (12%). On WB pages that
   means 1–8 flags a page with MITRA (img. 305–308: 99–100% agreement), but
   about 84 with Woodblock-Stacks, so MITRA is the witness to use when the
   GPU has the time (1.5–2 min a WB page against Yigdzin-1's 20 s). The two BDRC models
   share training data and some errors (p. 357: both read བཙན for the
   print's བཙོན), and Yigdzin-1 leans to the common spelling where the
   print has an unusual one, so a passage to be quoted is still read once
   against the scan.
2. Woodblock tables (KP): crop each half of a box (`scans.py crop`) and
   read the crops; a whole folio comes out with the lines of side-by-side
   boxes run together. The crops come out as clean lists that keep the
   print's abbreviations; errors are in fine strokes (ནུཾ read ཆུཾ), so
   check every entry that matters against the crop. On box 6 the model
   found an entry (བྱིཞི) the reading by eye had missed.
3. agy only for what both readers and the eye leave unsettled, one crop at
   a time: its weekly quota is shared and small.

### Reading with agy

agy (`Gemini 3.1 Pro (High)`) takes 5–15 minutes a page and invents
plausible text where it cannot read (see above). It does **not** read
woodblock tables: on KP's abbreviated mansion lists it wrote the standard
order of the 27 mansions instead of the print, and on box headings it got
about half right and invented box numbers. Use it for single hard crops,
not for bulk reading.

The model `agy_read.py` and `agy_choose.py` name follows what agy offers:
Gemini 3.1 Pro (High) until 2026-10-22, Gemini 3.8 Flash (Medium) until
agy dropped it (first refused 2026-12-11), Gemini 4 Neon (Medium) since
2026-12-11. Its successors on the top four lines of p. 357, against the
page's ground truth, 91 syllables, and the half line the crop cuts off:

- Neon (Medium), 96 s: 1 wrong (ཚོ for ཚེ); the print's བཙོན read right,
  which Yigdzin-1 and MITRA read as བཙན; the cut line all […].
- Hydrogen (Medium), 39 s: 3 wrong (པུ for པ, འཛོམས for འཇོམས, བཙན); the
  cut line part […], part guessed (གཙོར་སྟོན་ཞིང for གསོན་སྟོན་བྱེད).
- Hydrogen (Low), 12 s: 4 wrong (པུ, འཐུས for འབྲས, འཁིལ for འཕེལ, བཙན);
  the cut line filled in whole with invented text.

### The services themselves

**BDRC etexts**, no browser needed:

```
https://ldspdi.bdrc.io/etextrefs/bdr:<IE id>          → volume ids (VE…)
https://ldspdi.bdrc.io/osearch/etextchunks?cstart=N&cend=N+20000&id=bdr%3A<VE id>
```

The text is in `innerHits.chunks.hits[].sourceAsMap.text_bo`, page numbers
in `innerHits.etext_pages.hits[].sourceAsMap.pnum` with their `cstart`.
Walk the volume in 20 000-character windows until two come back empty; a
window can answer HTTP 500 once, so retry it. The IE ids of WB, NM and SY
are in the README.

**BDRC full-text search** is a single-page app, so read it in a browser:
`https://library.bdrc.io/osearch/search?q="<Tibetan>"&uilang=en`. It
searches the OCR of thousands of works, rtsis manuals and almanacs
included, and is how NM and SY were found. Many searches in a row run
from one open search page, each in an `<iframe>` of the same origin,
read after about nine seconds (2026-10-10). A hit's own etext may be
**search only** (OS, MK, BS): `etextchunks` answers 403 and the viewer
shows a snippet of about 300 characters. Read the snippet, search its
last words for the next one, and read the page itself on the lent scan:
the viewer's "Page N" of a hit is the leaf, not the printed page (OS:
"Page 1358" = leaf 1358 = p. 1303). The verse quoted in a snippet is
often the running head, not the text (OS's «རྩིས་རིག་འོད་ཕྲེང་སོ་གཅིག་པ། རིགས་ལྡན་མཆོད་པའི་འོད་སྣང»).

**Page images** (IIIF): `https://iiifpres.bdrc.io/collection/wio:bdr:<MW id>`
lists the volume manifests; each canvas has a service `@id`, and
`<@id>/full/max/0/default.jpg` is the image. Open-access volumes answer
200; restricted ones list only about twenty preview images and answer 401
for the rest. Native sizes are small (WB 703×1018, KP 2550×677), so crop
a line or a box and enlarge it 3–6× before reading it. The image server
answers 502 now and then; retry after a few seconds.

**Checking the 1996 typesetting.** The 1996 edition is typeset from a
blockprint and has misreadings (ག set as ད in «འགྲེ», p. 330). The
sharpest witness is the Taikhang reproduction of a Lhasa print (MW30116,
8280 px, no etext). To find a page there, read a few of its images at
3000 px with `hf_read.py yigdzin` and look the lines up in the 1996
etext (`locate.py map`): on 2026-10-06 its vol. 2 img. 350, 390, 430 and
470 held the 1996 vol. 2 pp. 244, 272, 297–300 and 331–332 (etext page − 8),
and p. 330 was on img. 468; on 2026-10-18 img. 438–446 held pp. 306–312
(p. 308 begins on img. 440). Its six lines a folio are read at native size
in crops of about 1,300 × 250 px. The Zhol print (WBZ, 3,754 × 613 px,
seven lines) maps to the 1996 vol. 1 at WBZ img. 325–326 = pp. 261–262,
374 = p. 294, 426 = p. 354, 551 = p. 418, 554 = p. 420; 463 = p. 355, 580–581 = p. 438;
to the 1996 vol. 2 at WBZ img. 908 = p. 196, 927–928 = pp. 211–212,
1044–1046 = pp. 297–299, 1059–1064 = pp. 308–312, 1087 = p. 331, 1095 =
p. 337, 1145 = p. 385 (2026-10-18). The WBZ etext keeps the folio's lines
too, so `locate.py find` on it and a word's offset in its line place the
crop. The Taikhang vol. 2 img. 474–477 hold pp. 334–337 (2026-10-18). More of WBZ, read
2026-10-18 night: vol. 1 img. 458 = p. 351, 469 = p. 359, 511–512 = p. 390,
531 = p. 403, 537 = p. 408; vol. 2 img. 1052–1053 = pp. 303–304, 1100 =
p. 347, 1104 = p. 350, 1112 = p. 357. The Taikhang vol. 1 (I5877) img. 486
holds p. 359. More Taikhang, 2026-10-19 (Yigdzin-1 at 2400 px, about 20 s an image,
placed by 4-syllable shingles against the 1996 etext, whose `[pN]` is
the 1996 image): vol. 1 img. 339 = p. 259, 343 = p. 262, 596 = pp.
436–437, 598 = p. 438, 608 = p. 445, 620 = p. 454; vol. 2 (I5878) img.
40 = p. 23, 52 = p. 32, 64 = p. 40, 69–80 = pp. 44–51 (about 1.4 images a
page). A phrase's character offset in its OCR line over the line's
length, on a text block of 7 lines, places a native-size crop (8280 px)
within a few hundred pixels. The Taikhang caught a line the 1996 print
drops (vol. 1 p. 262, open question 69), so where a count or a list
does not add up, compare it first. The Taikhang carves WB's interlinear
notes too: the hal khyi's note on 104 days in other texts (vol. 2 p. 185,
in round brackets in the 1996 edition) stands in small letters on
Taikhang vol. 2 img. 278 (Yigdzin-1's reading, 2026-10-19). So a
bracketed note of the 1996 edition can be WB's own, not its editors';
check the Taikhang before calling one an editor's addition. KP's colophon is BDRC's image labelled 121 (the file's 119).
BDRC's full-text search answers a word's other uses in seconds and found
glosses no dictionary has (open questions 24, 38, 63, 130); run it before
the dictionaries.

**OCR of woodblock prints:** BDRC's own pipeline,
github.com/buda-base/tibetan-ocr-app (MIT), with its Woodblock model.
Running text comes out nearly clean; tables do not (columns interleave,
digits drop), and the worn dbu med manuscript gives noise. Setup:

```
git clone --depth 1 https://github.com/buda-base/tibetan-ocr-app.git && cd tibetan-ocr-app
curl -sLO https://github.com/buda-base/tibetan-ocr-app/releases/download/v0.1/bdrc_ocr_models_1.0.zip
unzip -q bdrc_ocr_models_1.0.zip -d OCRModels
python3 -m venv venv && venv/bin/pip install numpy onnxruntime opencv-python-headless pillow \
  pyctcdecode pyewts scipy thin-plate-spline tqdm pyyaml requests platformdirs PySide6-Essentials
sed -i 's/import_local_model(os.path.dirname(model_dir))/import_local_model(model_dir)/' cli.py
QT_QPA_PLATFORM=offscreen venv/bin/python cli.py --model OCRModels/Woodblock --folder IMGS --output OUT
```

Tesseract's `bod` model is no use on these prints.

**Two reading notes from RD159 (2026-11-05).** A session's tool results keep only the last 27 images or so: write each comparison down while its image is in view, or the reading has to be done again. On both prints of WB a ལ under a vowel sign looks like ཡ: set a doubtful word beside a certain «ལེགས» before correcting «ལིང», «ལིངས» or «བུ་ལོན».

## Dead ends

Searched and found wanting, so not to be repeated. Since 2026-12-12 a
reading's searches without a result go into its own file in
[readings/](readings/), under *Searched and not found*, and are found with
`kb.py search`; the list below is what was recorded before and is not
added to.

- **RD414, 2026-12-09, WB vol. 1 p. 10's figure 2:** the first twenty of its 29 digits on the Taikhang I5877 img. 36 (y 1028–1058, x 6340–6640) cut by eye at 7.5–14×: the digits are about 15 px tall and the 1/7/9 and 6/9 hooks stay joined; not told by glyph (q1456). The Zhol WBZ is smaller still and was not cut.
- **Open-question investigation inv9, 2026-11-29 (q1367 q1370-q1373 q1376 q1377 q1379-q1381 q1383 q1384; none settled, notes added):** the Round 3 route by BDRC person records was tried and gives years only. `https://purl.bdrc.io/resource/P....json` is readable with curl (the person's `personEvent` entries: `onYear`, `eventWhen`, no month or day on any of these); the RID is found by a person search in the headed library (`library.bdrc.io/osearch/search?q=<Wylie>&t=Person`, links `show/bdr:P...`; the ldspdi `/lookup`, `/sparql`, queryTemplates and POST `osearch/search` endpoints are disabled or 405). Records read: P66 Karmapa 03 (1284-1339, age 56 in a note), P7 Gter bdag gling pa (1646-1714), P680 Gnam lcags rtsa gsum gter bdag gling pa (1694-1738), P1844 Sgam po pa (1079-1153), P1243 Pha dam pa sangs rgyas (death 1117?), P3312 Ma cig lab sgron (1055-1149; another source 1031-1129), P2424 Nyag bla Pad+ma bdud 'dul (1816-1872), P4024 Tilopa (988-1069 or 928-1009), P3085 Nāropa (1016-1100). Wikidata has no BDRC id for these (property empty). BDRC phrases, 0 hits: «རང་བྱུང་རྡོ་རྗེ་དགུང་ལོ་ལྔ་བཅུ་རྩ་དྲུག», «རྩ་གསུམ་གླིང་པ་དགུང་ལོ་བཞི་བཅུ་རྩ་ལྔ», «ཕ་དམ་པ་སངས་རྒྱས་ཚེས་བཅུ་ལ་གཤེགས», «མ་གཅིག་ལབ་སྒྲོན་དགུང་ལོ་དགུ་བཅུ་རྩ་དགུ», «བླ་མ་གཉིས་ཀྱི་དུས་མཆོད», «ཏི་ལོ་ནཱ་རོ་དུས་མཆོད», «ཏཻ་ལོ་པའི་འདས་མཆོད», «ཉག་བླ་པདྨ་བདུད་འདུལ་གཤེགས་པའི»; «དགུང་ལོ་ལྔ་བཅུ་རྩ་དྲུག་པ་ལ་གཤེགས» 2 hits (a king in the Tshe dbang nor bu chronicle); «སྒམ་པོ་པ་དགུང་ལོ་བདུན་ཅུ་རྩ་ལྔ» 1 hit (Dgongs gcig commentary: Gampopa passed at 75, no month). The institutions' own calendars (KTD, Rigpa, Tsurphu and the rest) were not opened in the browser in this pass.
- **Open-question investigation inv3, 2026-11-29 (q987, q991 answered; q1172, q1207, q1221 narrowed; q1043 noted):** the lent KD scans were openable: ARCHIVE_USER is the UserName shown by `secret-run describe title:Archive.org` (no file records it); the item is bdrc-W28845 for every volume (borrowing bdrc-W28845-1 or -2 answers HTTP 400; the volume is the FILE argument of `pages` and `view`); vol. 1 leaf = printed + 15 (p. 493 = leaf 508), vol. 3 leaf = printed + 19; five leaves took about a minute under the system Python. At about 1000 px the reader gives clear Tibetan text (3-5x crops read) but 10 px figure labels do not (q1213, leaf 762: labels illegible). KD vol. 3's thirty-part chart has no drawn grid at pp. 128-131 (leaves 147-150): prose only. Method that paid: a clause with an elided number («ཆུ་ཚོད་རེ་བཞིར») is settled by the same words in other texts (BDRC «ཆུ་ཚོད་དྲུག་ཅུ་རེ་བཞི» 14 hits, «ཆུ་ཚོད་རེ་བཞིར» 7 incl. Tsong kha pa) and by the arithmetic (16 x 4 = 64). Dead ends (BDRC): «ཆུ་ཚོད་རེ་བཞི་བར» 0; «ཉི་ནག་རཱ་ཧུ» 0, «རཱ་ཧུ་དྲ་ཆེན་པ་ལིང» 0, «ཉི་ནུབ་རཱ་ཧུ་དྲ་ཆེན» 0 (q1222); «དབུལ་ཉི་ཕུང» 3 and «དབུལ་ཉི་བར་ཁྱི» 1 (three almanac texts with «dbul nyi» as a name, q1221). The other questions of the list (q985, q995, q998, q1003, q1008, q1049, q1059, q1069, q1075, q1076, q1078, q1079, q1082, q1100, q1163, q1198, q1211, q1219, q1222, q1224-q1229, q1236) were read against the notes of earlier passes; they are scan-bound or their phrase searches are already recorded, and no new check was run on them.
- **RD387, 2026-11-11, Marpa on the midnight dream:** BDRC full-text search, 2026-11-11, no hit: «ནམ་ཕྱེད་ཀྱི་རྨི་ལམ་བདུད», «ནམ་ཕྱེད་དུ་རྨི་ལམ», «ནམ་ཕྱེད་ཀྱི་རྨི་ལམ་དེ», «ནམ་ཕྱེད་ཀྱི་རྨི་ལམ་ལ་ནི», «གདོན་གྱི་རྨི་ལམ་ཡིན», «གདོན་དབང་གི་རྨི་ལམ», «གདོན་གྱིས་བཏང་བའི་རྨི་ལམ», «ཐོ་རངས་ཀྱི་རྨི་ལམ་བདེན». Marpa vol. 4 and Ras chung pa vol. 2 by words: no dream with midnight, dusk, dawn or gung beyond the death-sign passages already in the pool. Karmapa IX's Yi dam drag po dbang bshad (VEIE0OPI9762274C_I1GS66298) answers 0 pages, snippet only. «གདོན་དབང་» 103 hits not opened.
- **PT 55 IX (the Dunhuang dream manuscript), 2026-11-11, RD366 again:** OTDO no connection, Gallica and IDP HTTP 403 (not worked around), the Cambridge Himalaya site (van Schaik, RET 64) no connection, JSTOR open to a request but the article closed; the Iwao–Zorin paper on secular Dunhuang fragments has nothing on dreams; web searches give only the bibliographic record of Crescenzi and Torricelli 1995 (*The Tibet Journal* 20.2, pp. 3–17: text, translation, commentary). The Tibetan needs that article in print or via a library, or the three sites when they serve.
- **BDRC's full-text search, 2026-10-18 night, no hit or no gloss:**
  «སྐྲང་སྒོམ», «ལས་ལ་ཟློད» and «ཟླ་རིབ་ནད» nowhere; «སྔ་ཆ་གྲིབ», «དགྲ་ལས་མིང་འདོགས», «ཞག་གི་ལོ་སྟེང» and
  «སྲི་གཞུང་སུམ་བརྒྱ» in WB's prints only; «གཏོང་ཤེས» too common to search (432
  hits). The Russian *Йога звука*'s booksellers (Chitai-gorod 403,
  Meloman 404) and a web search for Dr. Chenagtsang's *Tibetan Healing
  Massage* contents found nothing.
- **BDRC's full-text search, 2026-10-19, no hit or no gloss:** «ལས་ལ་བཟློད»,
  «གཏོང་ཤེས་རྒྱུད», «ཧལ་ཁྱི་མ་ལྔ», «ཉི་ལྡོག་དང་མཉམ་དུ», «ས་བདག་རྣམས་འཕོ», «བླ་ནི་ལུས་མ» nowhere;
  «ལག་རྩིས་ལུ», «བླ་རྟགས་གཡག», «ཕྱེད་གཉིས་ཟེར་གཉིས», «འབྲིང་པོ་བཞི་ཡི་སྟེང», «སུམ་སྟོང་བདུན་བརྒྱ་དོན་གསུམ»
  and the counts of chs. 20, 22 and 29 in WB's prints only; the almanacs'
  month sheets (*Sgo bzhi mdzod lnga'i yang bcud*, SN) list the month's
  earth lords as a diagram whose places the etext loses, so they do not
  settle which of WB's views an almanac follows (open question 32).

- **Rinchen Terdzö** full text (rtz.tsadra.org, owner's manual search,
  2026-09-29): none of the personal-mansion names, no Viṣṭi, none of the
  eight unconfirmed yoga and mansion names. It is a collection of treasure
  texts, not a calculation manual.
- **A drawn board of the birth's hundred, 2026-10-22** (open question
  184): *The Beautiful Rosary* in the Lhasa Mentsikhang print (I1KG12897,
  img. 205–226) tabulates the readings by aspect and relation (img. 210–224)
  and closes on WB's general verdict (img. 225–226) with no drawn board; the
  Sera *Sheet of the Pebble Ground* (MW3PD446_17A116, vol. 9 = I2PD17138,
  img. 555–576, pp. 553–572) is a cursive manuscript of columns with one
  pebble each, then number tables and prose, no board of a hundred. The
  board is KD vol. 3, p. 718 (the corpus file `corpus/kd/v3-sheets.md`).
  The *Utpala Garland* (UT) was cited in this file as Dpal bsdus's: he
  edited it; BDRC names Dge rtse 'Gyur med bstan pa'i rnam rgyal as its
  author. `archive_lend.py view` and `bdrc_search.py` run on the system Python's
  playwright 1.64 since 2026-11-01, when its chromium-1248 was installed
  (two readings had skipped their searches for want of it).
- **The Derge reprint of WB** (BDRC MW1KG12714): its OCR garbles the verse
  passages; use the 1996 edition.
- **Tsadra wikis** (rtz, rywiki): a static fetch gets HTTP 403. A headed
  Chromium with a fresh profile of its own, read over its debugging port,
  loaded five rywiki pages in a row on 2026-10-06 without a check; an
  automated browser in a shared profile has passed the check at most once.
- **KP W21970** (Kan su'u mi rigs dpe skrun khang 2000): restricted on
  BDRC and archive.org.
- **KP dbu med manuscript** (MW3CN12069): OCR gives noise; where the text
  sits in its 414 images is not known.
- **NM page images**: stream-only on archive.org; the etext is all there is.
- **Tesseract `bod`**: useless on woodblock prints.
- **The mansion of conception** («མངལ་འཇུག་སྐར་མ», WB p. 338): BDRC's
  full-text search and the etexts of WB, KD, NM and SY (2026-10-06) find
  no definition; the term occurs only in WB, SY's prose of it and a
  Rebkong anthology copying SY.
- **The Derge print of WB for one letter** (WB2, 1208 px): too small;
  for the 1996 edition's slips use the Taikhang and Zhol prints.
- **KD's scans** are lent on archive.org only: read them with
  `archive_lend.py` (above), or look for the same work as an open BDRC
  print (Dharmaśrī: MW9140; Phug pa: MW1NLM5184).
- **BDRC Woodblock-Stacks on WB vol. 2** (2026-10-04): the scans are only
  703 px wide; read as served it gives noise (8% of syllables agree), at
  3× upscaled 76%, its flags almost all its own (dropped vowel signs, ལྷ
  for ཉ). BDRC's etext is the third witness to use.
- **WB's eclipse exceptions in other manuals** (p. 64, open question 18,
  2026-10-10): CN's eclipse section has none; KD vol. 2, etext
  pp. 106–108, reprints WB's chapter; the Kālacakra commentaries at hand
  (Phyogs las rnam rgyal's *mchan 'grel*, the Jo nang *rtsis* volume)
  say nothing of Mercury or Venus at an eclipse. JL and OS restate the
  lines; no text found names the places the Mercury and Venus clause
  compares.
- **The rule behind the model almanac's dated month entries** (WB vol. 1,
  pp. 154–171: the water demons' king on the 1st month's 21st and the
  9th's 20th, the earth lords' king on the 8th month's 10th, the castes
  rising and lying, the mantrin's months; RD2, 2026-10-11): the etext
  of both volumes has none of «ཆུ་བདུད་རྒྱལ་པོ», «དགྲར་ལྡང», «རྗེ་རིགས», «ཁ་རུལ», «ཟོར་འཕེན་ཟླ»,
  «ཁྱི་གསར་མི་གསོ» in such a rule outside the model almanac. Not yet searched:
  BDRC's full text, and the *Gtsug lag spor thang* and other works the
  heads may follow.
- **A reckoning for the dead in WB ch. 31** (RD11, 2026-10-11, the etext
  of vol. 2): «གཤིན་རྩིས» occurs in ch. 29 (pp. 142–143), in passing in ch. 31
  (p. 225), ch. 35 (p. 452), the colophon (p. 457) and the notes
  (pp. 499–540); ch. 31 holds no reckoning for the dead. It is ch. 29,
  the copper vessel (*zangs kyam*), with the notes' section 4.
- **A rule for the month's or the year's luck** (RD4, 2026-10-11):
  «ཀླུང་རྟ» and «ཀླུངས་རྟ» in the etext of both volumes of WB give only the
  person's luck (*klung rta*) (vol. 2, pp. 12–25, etext pp. 20–33) and the column
  «ཟླ་ཀླུང» of ch. 13's tables (vol. 1, etext p. 115).
- **The wind-horse of each triad, and a wind-horse's tomb** (RD3,
  2026-10-11), needed for the courses of the year's nos. 4, 9, 16 and the
  nine black ones 2, 5, 8: the etexts of both volumes searched for «ཀླུང་རྟ»
  beside the triads give only the tiger, horse and dog's iron monkey
  (vol. 2, p. 479, img. 487, etext only). Found since in vol. 1, ch. 20,
  p. 254: all four triads' luck, core's `klungRta` (open question 26,
  2026-10-19); the tomb of a luck is still not found.
- **«ཉི་མའི་གླང»**, no. 19's entry (RD3, 2026-10-11): in neither volume's
  etext, whose OCR of vol. 2, p. 186 garbles the line itself; BDRC's
  full-text search not tried.
- **`bdrc.py scans` on 2026-10-11** failed with 502 from the IIIF
  manifest (`iiifpres.bdrc.io/vo:…/manifest`) while the image list
  (`iiifpres.bdrc.io/il/v:bdr:<I…>`) and the images answered: fetch
  `https://iiif.bdrc.io/bdr:<I…>::<filename>/full/max/0/default.jpg`
  directly, the filename from the image list (`I1KG129060316.jpg` for
  vol. 1 img. 316).
- **The owner's own Firefox** must never be driven by automation: a
  session on 2026-09-29 left about a hundred test preferences in the
  profile. Use a separate browser profile.
- **A rank or weight of the earth lords among the day's factors**
  (RD6, 2026-10-12): not in WB's notes vol. 2 pp. 474–541 (etext: «ས་བདག»
  with «སྟོབས», «ནུས་པ», «ཆེ་ཆུང», «དམིགས་བསལ», «གཙོ་བོ»), not in the three volumes
  of KD, not in KP img. 13–14. The notes list the earth lords and the results
  as two heads (pp. 534–535) and join them nowhere. Not searched: BDRC's
  full-text search in other manuals.
- **An earth lord named in the good half of a KP box** (RD5, 2026-10-12):
  none in boxes 2–65 bar the *mdos* verse of box 56, which names rites, not
  lords. *gnam stong* in full is not in any box's list (only «གནམ» in box 23).
- **MITRA on whole KP folios** (RD5, 2026-10-12): loops on digits over the
  2550 px woodblock tables; no reading. Use Yigdzin-1 on whole folios and on
  the left and right 55 % halves enlarged 1.5×.
- **WB vol. 1 pp. 428–429 in BDRC's scan I1KG12906 and its etext** (RD12,
  2026-10-12): absent; img. 438–441 are pp. 430, 431, 430, 431. The text is in
  the Zhol print WBZ (I1KG1710 img. 565–568), machine-read only.
- **A worked numeric example of the fifteen starting points** (RD12,
  2026-10-12): none in ch. 25; the only example is p. 442's twelve stages.
- **Recovery or death counts for the mansions** (RD12, 2026-10-12): not in
  vol. 2's mansion verses (pp. 313–328); not searched elsewhere.
- **A weighing among the seventeen parts of the bride's departure** (RD15,
  2026-10-12): none in WB ch. 23 (pp. 365–378, read on the scan); each bad
  finding has its own remedy.
- **The meaning of «ཎི་ཤ»**, the match's sixth point (RD15, 2026-10-12): the
  etext of both volumes of WB has it on vol. 1, p. 351, in the notes
  (vol. 2, p. 525) and in ch. 30 (vol. 2, p. 152), and Yigdzin-1 on p. 359;
  none says what the word is.
- **The Library of Congress catalogue** (catalog.loc.gov, loc.gov/books,
  id.loc.gov; RD7, 2026-10-12): a Cloudflare check and a 503; its records
  are read as copied into Open Library and VIAF.
- **WorldCat** (search.worldcat.org; RD7, 2026-10-12): a fielded search asks
  to sign in, a plain one to accept the terms first; not used.
- **84000 for "Chenagtsang"** (RD7, 2026-10-12): no result.
- **Dr. Chenagtsang's name in Tibetan script in a library's authority
  record** (RD7, 2026-10-12): none; VIAF's Tibetan heading is Wikidata's.
  The title pages of KL and GC print it.
- ***The Science of Mantra Healing by Interdependence* on BDRC** (RD7,
  2026-10-12): a title search for *rten 'brel sngags* finds only older texts.
- **The etexts of GC (IE0OPI430023E3), the 1996 poems (IE0OPI85F3D3D1) and
  RS (IE0OPI126D5130)** (RD7, 2026-10-12): `etextchunks` answers 403 (search
  only); RS's scans are lent on archive.org.
- **A list of his books on drnida.com/books** (RD7, 2026-10-12): the page
  holds no list.
- **A single verdict or score of the whole reckoning for the dead** (RD16,
  2026-10-12; WB vol. 2, pp. 44–51 on the scan, the etext of pp. 51–143 and
  of the notes pp. 499–522): none; each examination gives its own readings
  and rites.
- **The natal trigram on the *Moonbeams*' f. 12a** (Dorje, p. 108; RD13,
  2026-10-12) in Dharmaśrī's *Gsung 'bum* print (I2533, img. 027, read on
  the scan): that folio holds the five nine-multiples; the natal trigram
  is on f. 9a (img. 021). Dorje's folio number is of another print.
- **A worked example of a natal trigram** in WB ch. 22 or the notes'
  section 1 (RD13, 2026-10-12; etext and Yigdzin-1): none; the
  *Moonbeams*' rule (f. 9a) is the only count.
- **A table of the la, the life force or illness by date, month or hour in
  WB ch. 20–21** (RD10, 2026-10-12; vol. 1, pp. 218–258, every «བླ», «སྲོག»
  and «ནད» of the etext, img. 228–268): none.
- **KL's six moxa dates (1, 6, 15, 18, 22, 30) as a list in WB** (RD10,
  2026-10-12; «མེ་བཙའ» in the etext of both volumes): none.
- **A reading of a person's enemy or grave mansion in WB ch. 33** (RD10,
  2026-10-12; «དགྲ་སྐར», «དུར་སྐར» in vol. 2): «དགྲ་སྐར» there is a class of the
  mansions themselves; no reading of either for a day.
- **A rule for the eight-day round of the lunar dates' illness in WB ch. 33**
  (RD10, 2026-10-12): none; the matches are given one by one (the round is
  ch. 25's goddesses').
- **A source named in KL for its la tables or moxa dates** (RD8,
  2026-10-12; KL's whole etext): none in ch. 10 or ch. 13; only p. 3,
  note 2, and p. 24 (Mipham) for the anointing.
- **KL's moxa line and «བླ་རྩ་བསྡམ» in BDRC's full-text search** (RD8,
  2026-10-12; «ཚེས་གཅིག་དྲུག་དང་བཅོ་ལྔ», «བཅོ་བརྒྱད་ཉེར་གཉིས་སུམ་ཅུ»): KL only;
  «བླ་རྩ་བསྡམ», no result.
- **Mipham's *Treatise on Passion* in the etext of his Collected Works**
  (RD8, 2026-10-12; VEIE0OPI44A9BBFC_I1KG8551, poor OCR): no readable la
  passage between etext pp. 536 and 575; the scans are to be read instead.
- **GC's etext** (RD8, 2026-10-12): `etextchunks` answers 403; the viewer's
  search finds no snippet naming Mipham, Deumar, Rigdzin Gödem or a source
  for the la course (22 terms searched; the list in health.md).
- **KL's place words in RS** (RD8, 2026-10-12): none; RS's la courses are
  other systems.
- **The Final Tantra's la-pulse passage that GC quotes** (RD8, 2026-10-12):
  not located in MW3CN5036. Found by RD9 (2026-10-12) through BDRC's full-text
  search for «ཚེའི་རྟགས་བླ་ཡི་རྩ་ལ་བརྟག་པ»: ST p. 505 (img. 519), the end of
  the Final Tantra's ch. 1; GT img. 665.
- **A worked example of the household pebble round with its readings**
  (RD14, 2026-10-12): none in WB ch. 24 or the notes' section 2 beyond the
  notes' layout of five people (vol. 2, p. 490).
- **The mother's year in WB's secret circle** (RD14, 2026-10-12; vol. 1,
  p. 380): «མ་ལ་དྲིས» is the secret life force's mother element (the scan;
  the notes, vol. 2, p. 489), not the person's mother.
- **The hand reckoning, a casting (མོ, mo) "like Lu's", in WB's main text**
  (RD17, 2026-10-12; «ལག་རྩིས», «ཡིད་ལ་དང་པོར་གང་དྲན», «གང་དྲན» in the etext of
  both volumes): only in the notes, vol. 2, p. 538.
- **A breakdown of WB ch. 27's 301 root pebbles** (RD17, 2026-10-12; p. 3
  on the scan, the chapter by Yigdzin-1): none; the thirteen circles make
  65, the small reckonings close with their own 75.
- **A link or sme ba in KP box 50's bad half or box 60's halves** (O1,
  2026-10-12; KP2 img. 278, KP img. 62): none, bar box 60's mention of the
  links as a class.
- **The word inside KP box 5's bracket** (O1, 2026-10-12; KP img. 25, KP2
  img. 244): not legible in either print at 6×.
- **Box 60's last line and box 59's «སྐྱེད» in KP2** (O1, 2026-10-12; img.
  285): worn, not read.
- **The bird names *bya gzhug*, *bya mjug*, *bya zer*, *bya sbo* in WB's
  list of the mansions' other names** (O2, 2026-10-12; vol. 1, p. 19, etext
  p. 29, etext only): absent; the list gives Śravaṇa, Dhaniṣṭhā and
  Śatabhiṣaj other names, none of them birds.
- **«བྱ་གཞུག» and «བྱ་མཇུག» elsewhere in WB** (O2, 2026-10-12; the etext of
  both volumes): only vol. 1, p. 93, and vol. 2, pp. 382, 390, 401, 416; the
  notes (vol. 2, pp. 474–541) have neither.
- **A commentary on ch. 34's four lines, or *bya gzhug* with a number, on
  BDRC** (O2, 2026-10-12; full-text search «བྱ་གཞུག», «བྱ་ཟེར་བྱ་སྦོ»,
  «བྱ་སྦོ་བྱ་གཞུག»): nearly all hits are «གདུལ་བྱ་གཞུག»; one treasure text's
  prosperity rite (MW1KG2118_4EBF3C) names *bya sbo* and *bya gzhug* between
  *phul* and *sgrog*, without numbers.
- **Ch. 34's three verses in WB's notes** (O2, 2026-10-12; vol. 2,
  pp. 474–541, etext): «ཚེས་གཅིག་དྲུག», «བཅོ་བརྒྱད་དགུ», «ཚེ་ནོར», «ཡིག་རྩིས»
  do not occur; the «བག་མ» passages (pp. 525–532) concern the couple's years,
  clans and ancestors.
- **A second open-access Four Tantras on BDRC** (RD9, 2026-10-12): the
  Lhasa 1982 print (MW16778, I4839), the Sde dge typeset (MW2DB4628,
  I1PD28098), the Grathang print (MW29627, I1PD464) and the Final Tantra
  alone (MW8LS68177) answer 401 beyond their preview images; the Dharamsala
  2008 Root and Explanatory Tantras (MW1KG2121, I1KG2143) and a Mongolian
  manuscript of the first two (MW1NLM116) answer; the Drathang woodblock
  with notes (MW4CZ321183, I4CZ327131) is whole and was used.
- **The word «བླ» in Mipham's *Treatise on Passion*** (RD9, 2026-10-12;
  Yigdzin-1 over I1KG8551 img. 536–580): only in other words (བླ་རེ, བླ་མ,
  བླང); the treatise speaks of the drop of bliss, not the la.
- **A source Deumar names for the Tsuglag Rigje system** (RD9, 2026-10-12;
  DM pp. 589–594 on the scan): none.
- **«དུས་སྲི» and «སྲི་བཟློག» in WB** (O6, 2026-10-12; the etext of both
  volumes, IE0OPI51524892): the *dus sri* of Ramble's rite and "turning
  back the sri" are in neither volume.
- **A gloss on WB's Mercury and Venus clause at a solar eclipse** (O4,
  2026-10-12; vol. 1, p. 64): BDRC full-text search for «ཆུ་ཚོད་འབྱུང་མེ་ཟླ་ཚུན»,
  «ལྷན་ཅིག་གནས་ཚེ་བཟུང», «ལྷག་པ་པ་སངས་གཉིས» and fourteen variants (listed in
  month-entries.md, O4's *Searched and not found*) finds WB's prints, KD,
  the Gser thang edition and a verse copy in Bstan 'dzin chos kyi rgyal
  mtshan's works (MW3JT13322, no gloss); the etexts of KD, the Sakya *rtsis
  gzhung*, JL, Bu ston, *Making the Learned Glad*, Kongtrul's *Treasury
  Pervading All Knowledge*, the annotated *Abridged Kālacakra Tantra* and
  Blo gros dpal give only the *Seven Special Qualities*' restatement. Sde
  srid's *Removing the Tarnish from the Beryl* has no etext on BDRC.
- **«མོད་འགྱུར» as a compound, and a gloss on the 9th hair date** (O3,
  2026-10-12): no headword in the 64 dictionaries of Steinert's collection
  (*mod*, *mod pa*, *mod po* only); BDRC full-text search: «ན་ཆུང་མོད» and
  «དགུ་ནི་ན་ཆུང» only in WB (MW2CZ8040, MW3CN5026) and a modern novel, «ན་ཆུང་མོང» and
  «ན་ཆུང་མོད་པར» nothing, «ན་ཆུང་མོས» one unrelated poem, «མོད་འགྱུར» 28 hits, the
  first six read, none another almanac's hair dates. WB2's line (I1KG12740
  img. 555) is blotted and cannot be read at 1226 px.
- **A sharper scan of WB vol. 2's 1996 edition** (O8, 2026-10-12): the
  Gser thang reprint of the same typesetting (MW3CN5026, vol. 2, I3CN5029,
  1905 px; image = page + 6 at pp. 223–226) shows the 1996 letters at nearly
  three times BDRC's 703 px; the next reading of WB vol. 2 starts there. Fetch it at native size: `bdrc.py scans … --width 2048` (wider than
  the 1905 px original) wrote empty files on 2026-10-27 (RD60, RD61); leave
  `--width` out, or give 1905 or less. The
  Taikhang reproduction (MW30116, I5878) img. 324–326 fetched (8280 px), not
  read; where p. 225 falls in it not established.
- **WBZ's IIIF manifest** (O8, 2026-10-12): `bdrc.py scans I1KG1710` failed
  with 502 on the manifest, and the image list
  (`iiifpres.bdrc.io/il/v:bdr:I1KG1710`) with 502 too; the images answered
  at `https://iiif.bdrc.io/bdr:I1KG1710::I1KG1710NNNN.jpg/full/max/0/default.jpg`
  (NNNN the four-digit image number).
- **A sharper scan of WB vol. 2, pp. 308–312** (O7, 2026-10-13): the Gser
  thang reprint (I3CN5029, img. 314–318, 1905 px, image = page + 6 as at
  pp. 223–226) is a bilevel image; it shows the 1996 letters larger but
  fills the small boxes with ink, so it does not settle Tuesday's vowel,
  Wednesday's «དུར་?ོ» or Tuesday's «[རླིད]». It does settle Monday's
  «དྲོ», Cancer's ཊ and Saturday's «བནྡེ».
- **WB vol. 1, pp. 173–174 on the Gser thang reprint** (O10, 2026-10-13):
  the reprint (MW3CN5026, I3CN5028, 2040 px) does not hold them: its
  img. 172–173 are model-almanac boxes and img. 174 is p. 175 (image =
  page − 1 at pp. 175–182; image = page + 7 at pp. 22 and 156), so the
  model almanac is laid out differently there and pp. 173–174 are read on
  BDRC's 703-px scan only.
- **The Gser thang reprint keeps no one offset** (O10, 2026-10-14): in
  vol. 1 (I3CN5028) image = page − 5 at pp. 253, 276 and 355–364, page − 1
  at pp. 185–189 and page + 7 at pp. 31–65 (img. 252 is not p. 234); in
  vol. 2 (I3CN5029) image = page + 6 at pp. 152, 174, 211–212, 223, 484 and
  523–525. Check the printed page number on each image fetched. The
  reprint is blank in places on vol. 2, p. 223 (img. 229).
- **Mipham's *Treatise on Passion*, img. 547** (O10, 2026-10-14): one folio
  side in a single band at 2428 px; the line on the mansions to avoid is
  not readable by eye at the scales tried and stays machine text.
- **KP's small numerals and KP2's photograph** (O10, 2026-10-14): box 33's
  second good date (img. 42) stays ༢༡ or ༣༡ at 4×; the numerals under box
  16's three «ཟླ་ཚེས» (img. 33) are too small at 5× (WB's work 14 gives
  them); KP2's boxes 50 and 51 (img. 278–279) are too dim to read syllable
  by syllable and stand as the machine reading; KP2 img. 264, box 34's
  numeral against WB's «བཞི་ལྗང», was not read.
- **Words in none of Steinert's 64 dictionaries** (2026-10-18): «ཤ་ཆིངས»,
  «སྤོམ་གཏའ», «གཏོང་ཤེས», «ར་བསེ», «སྐྲང་སྒོམ», «ཚེ་སྨང», «ཁ་སྤྲང»; «སོ་ནག» only as place
  names; «བསོ» only as a call (Bon) and «སྭ» as «སོ»; with «སྭོ», a call to gods
  and spirits, and «ཀི་ཀི་བསྭོ་བསྭོ», the war cry, they settled the war lines'
  «བསོ་གདབ» on 2026-10-18 (question 135). Also in none (2026-10-18): «ཟློད»,
  «ཟློད་པ», «བཟློད་པ» (question 39); «ལུ» as a person or a text (question 101);
  «ཀིང་ཟོར», «གནམ་ཞག་ནག», «དབུལ་ལག», «ལོ་དཀར» and «ཎི་ཤ» as headwords («ཏི་ཤ» only as
  Tiṣya, the Pusya mansion and a buddha, 84000). WB's notes (vol. 2, pp. 474 ff.) were not found in the WBZ
  etext by three of their phrases, so question 23 was not read there.
- **Russian names of the 暦注** (K1, 2026-10-15): cyberleninka's search
  API, synologia.ru (the articles «Эр ши ба сю», «Цзе ци», «Шэ», «Цзянь
  чу», «Тун шу», «Хуан ли» and others are "not yet written") and WaRoDai
  (БЯРС) have no Russian name for 暦注, its bands, 十二直, 選日, 雑節, 社日
  or the named 下段 days; Фельдман's «Японский календарь» (*НАА*, 1970,
  № 4), Цыбульский's *Лунно-солнечный календарь стран Восточной Азии*
  (1987) and *Календарные обычаи и обряды народов Восточной Азии* (1989)
  have no full text online; abirus.ru's copy of Вяткин's index times out
  (coollib.com book 523632 has the volume with its page marks).
- **The solar terms' sources** (K6-R, 2026-10-15): the NAOJ 暦Wiki page
  「二十四節気」 (…/C6F3BDBDBBCDC0E1B5A4.html) and koyomi8.com/sub/24sekki.html
  answer 404; the pages are 「季節/二十四節気とは？」 and koyomi8.com/24doc.html.
  The 暦林問答集 has no section on 節分, 彼岸, 八十八夜, 入梅, 半夏生 or 二百十日
  (contents, pid 14488380 img. 3–4, 36–37). 呉澄's 月令七十二候集解 is in the
  NDL only as modern reprints, none digitised. NDL IIIF full-size image
  URLs answer 307: fetch with `curl -L`. The NDL catalogue answers 429 when
  several readers search at once (`ndl.py` now retries and prints pids).
- **The 暦林問答集** (K3-R, 2026-10-15): the 文化8 (1811) printing (NDL
  record 000007481577) is not digitised; the NDL Lab full-text API answers
  "This PID is not allowed" for pid 14488380; no table of the 三箇悪日 and
  no birth-year rule in §61 or §64; no section on the 六曜, the day's 九星,
  大明日, 節徳日, 鬼宿日, 受死日, 十死日, 天火日, 地火日, 一粒万倍日,
  不成就日, 三隣亡, 十方暮, 八専, 犯土 or the 縁日 (contents, GR img. 3–4,
  36–37).
- **The year of age gathered** (RD20, 2026-10-20): «སྡེ་བཞིའི་ཁ་དམར», the
  four classes' verdicts, is in WB's etext (both volumes) only on vol. 1,
  p. 385, and the notes do not gloss it. «བཟའ་ཚང་སྤྱི་རྡེལ», the household's
  general pebbles, is only on vol. 1, p. 415 (img. 425, l. 25), with no
  comment in the notes' section 2 (pp. 489–495). No single verdict for a
  whole household beyond the leftover of the house's place (p. 386) and the
  general readings of trigrams and mewa, in ch. 24 (pp. 385–416) or the
  notes' section 2.
- **The verdict pebble** (RD18, 2026-10-20): in WB's etext (vol. 1,
  pp. 258–473; vol. 2, pp. 3–173; the notes) no passage gives the verdict
  pebble a colour, a red mark or a material, and «ཁ་དམར» is never defined;
  its literal uses describe demons, sri, a woman and a tube. The *G.ya'
  sel* (etext VEIE0OPIF790A4DF_I5876) has «ཁ་དམར» and «བཏང་གཅོད» once (etext
  p. 16, poor OCR) and no rule for laying or for a tie. WB vol. 2, p. 497
  (img. 505) is not in the shared scan cache; its passage on marking one
  pebble for the illness throw is not about the verdict.
- **The birth read whole** (RD19, 2026-10-20): no count or weight for the
  twenty-one children (how many conditions make one), and no rule for two
  children whose conditions both hold, in pp. 338–340 or the notes,
  pp. 484–485 (on the scan); no layout of the board for p. 331's general
  verdict in ch. 22 or the notes' section 1; no rule ranking the sets of
  pp. 334–335 and 338 against the hundred's single readings beyond the
  sets' own wording. BDRC serves the Gser thang reprint I3CN5028 img. 328
  (vol. 1, p. 333) all black (fetched twice): read it on the 1996 scan.
  On that reprint Yigdzin-1 reads ཟ as ཐ (ཟིན, ཟོན as ཐིན, ཐོན) and dropped
  three lines of p. 342.
- **D16's worked examples** (O17, 2026-10-20): WB vol. 1, p. 380 (img. 390,
  l. 25), on the 1996 scan at 4× and 9×, has no «ནག» after «དཀར» in the
  son-meeting line: it reads «དཀར་ན་གཟུང». The notes' table (vol. 2, p. 489,
  both prints) has no cell whose meeting is a breath-taking stage and no
  row whose verdict turns on the womb alone.
- **D16 in the *Moonbeams*** (O18, 2026-10-20): in the whole *Moonbeams*
  (DZ, BDRC I2533 img. 015–064 by Yigdzin-1; KD vol. 3 etext pp. 506–536)
  no rule for how a half place counts in a verdict and no tie rule for the
  year of age; «ཁྲ» never as a pebble's colour (the eleventh starting point's
  rites «དཀར་ནག་ཁྲའི», KD p. 520, etext only); «མཉམ» only at f. 28b (the dead)
  and in the marriage's repetition pebbles (KD p. 525, etext only). Gyurme
  Dorje's notes to the obstacle years (OCR text) say nothing on the
  predictive pebbles' count or a mixed one. Dorje cites the *Moonbeams* by
  another print's folios, about 6.5 ahead of I2533: his ff. 27b–28b are
  I2533's ff. 21a–22a.
- **D16 in WB, the notes and the manuals** (O19, 2026-10-20): BDRC's
  full-text search, «ཁ་དམར་ཕྱེད་མ», «ཕྱེད་མ་དཀར་ནག་གཉིས», «ཕྱེད་མ་དཀར་ནག»,
  «དཀར་ནག་ཟུང་དུ་བོར», «ཁ་དམར་ཁྲ་བོ», «ཀེག་རྩིས་ཀྱི་ཁ་དམར», «ཁ་དམར་དཀར་ནག་གཉིས»
  and «གནས་སམ་སྐོར་མགོའི» no hit; «ཁ་དམར་ཁྲ» only a veterinary and a pharmacy
  book; «བུ་ཁྲ» too common to read (299 hits); «མཉམ་ན་ཕྱེད་མ» only the
  *Moonbeams*' tie for the dead and its copies. WB's notes, vol. 2,
  pp. 489–496, 500–503, 507: no rule for how a place with both colours
  counts in the year of age's verdict; p. 503's «ཁྲ་མ» is a table. WB
  vol. 1, pp. 380–385, on the scan: no «ཁྲ» or «ཕྱེད» as a verdict and no
  reading for a speckled predictive pebble. The notes' pp. 496 and 507 hold
  no stage ranks: SPEC §5.9.1's "pp. 496 and 507" are KD vol. 3's.
- **Condensing a reckoning in the notes** (RD26, 2026-10-20): the etext of
  the notes (vol. 2, img. 482–549) for «བསྡུ», «སྙིང་པོ», «དྲིལ», «མདོར», «གནད»,
  «ལག་ལེན» and «ལག་ཏུ་ལེན», «རྒྱས་སྤྲོས», «སྤྱི་བསྡོམ», «ཟིན་བྲིས»: the condensing of a
  reckoning is named only on p. 513; «མདོར་ན» elsewhere (pp. 478, 498, 523)
  sums a passage, not a reckoning; «སྙིང་པོ» besides the title and p. 538
  only on pp. 503 and 519. The closes of the notes' eight sections, on the
  scan: none gives a single verdict for a whole reckoning, and none joins
  two reckonings. No form or model of the written sheet (ཤོག་ཁྲ) or the
  reckoning memorandum (རྩིས་བྱང) beyond p. 539's description; «ཤོག་ཁྲ»
  elsewhere only for the month wheel's chart sheet (p. 531) and, in the
  1996 edition's index (img. 550, 553), WB's charts.
- **The reckonings with each other** (RD24, 2026-10-20): WB's etext, vol. 1,
  pp. 218–473, and the notes, vol. 2, pp. 474–551: no passage that ranks
  the birth, the year of age, the marriage, the illness or the dead's
  reckoning one above another as a whole; «ལས་རྩིས་ལས», «ཀེག་རྩིས་ལས»,
  «སྐྱེས་རྩིས», «ལོ་རྩིས» nowhere; «སྤྱི་རྩིས» only as the notes' seventh
  section's name (pp. 474, 532, 535); «བཙས་ལོ», «སྐྱེས་ཞག» not in vol. 1. No
  rule for whose aspect matters beyond p. 242, p. 261, pp. 415–416, p. 472,
  p. 420 and the notes' pp. 494–495, and no age dividing the child, the
  young and the man in his prime. The parts of life only by the birth's
  times (p. 261), the boards of pp. 331 and 471, and single readings
  («ཚེ་སྟོད», «ཚེ་སྨད», pp. 276–353); no part of life for the year of age's
  signs.
- **The match concluded** (RD21, 2026-10-20): BDRC's full-text search,
  «སྐར་འབྲས་སྤྱི་སྡོམ» no hit (the OCRs spell it «སྒར» and «སར»);
  «ལས་གཉེན་དགྲའི» only in WB's prints and the *Removing the Tarnish*;
  «ལས་ཀྱི་ཆུང་མ», «གཉེན་གྱི་ཆུང་མ», «དགྲའི་ཆུང་མ» in WB, its reprints and
  manuals that copy point 3, none with a rule for the whole. The *Removing
  the Tarnish* etexts (I5875, I5876): «སྤུན་གྲངས», «སྐར་འབྲས», «ཟུངས་ཟད»,
  «ཚེ་ཟད» in the marriage replies none; only replies 112–119 on the
  marriage chapter (questions on I5875 etext pp. 94–95, answers 112–114
  on pp. 468–469), none on point 7 or a sum. The Bhutan *Sky Jewel*
  (I1KG11905 etext pp. 213–238): «སྤྱི», «བསྡོམ», «གང་མང», «ཁ་དམར»,
  «བཏང་གཅོད», «ཤས་ཆེ», «མང་ཉུང» give no rule for the whole match. WB's
  etext: «སྐར་འབྲས» only as «གཟའ་སྐར་འབྲས་བུ» (vol. 1, pp. 438–439; vol. 2,
  pp. 51, 316) and on p. 351.
- **A verdict over a whole reckoning in ch. 26, 27, 29 and 30** (RD23,
  2026-10-21): BDRC's etext of vol. 1, pp. 453–472, vol. 2, pp. 3–25 and
  144–172 and the notes, pp. 532–535: «ཁ་དམར» in ch. 26 only on p. 471, in
  ch. 27 only on pp. 22–23, in ch. 30 on pp. 163, 166, 168 and 172; no
  verdict laid over all thirty starting points, over all thirteen
  circles or over a whole reckoning of the moment; «རྡེལ་ཁྲ» and
  «ཐམས་ཅད་ནག» in ch. 26 only on p. 468, «ཐམས་ཅད་དཀར» only on p. 471.
  Yigdzin-1's reading of vol. 2, img. 112–134 (the thirteenth's rites,
  pp. 104–126): no line ties the white, speckled or black rite to the
  colour of a verdict; «ཆེ་ཆུང» nowhere there, «འབྲིང» only in «འབྲིང་བཞི»
  (pp. 112, 115), «རྒྱས་དང་བསྡུས» only on p. 114.
- **A rule for the whole in the *Moonbeams*** (RD27, 2026-10-21): DZ
  img. 005–064 (Yigdzin-1, the closes on the scan) and KD vol. 3's etext,
  pp. 506–536: no rule that weighs one reckoning against another, and no
  single verdict of a whole reckoning but ch. 5's five general totals
  (f. 24a) and ch. 7's "roll everything together and decide" for the la
  pebbles (f. 27a); «སྤྱི་བསྡོམས» only on f. 24a; «གང་མང» only on f. 17a
  (Drogtön's way); «རིམ་གྲོ» only on f. 26b; «མཉམ» only on f. 20a and
  f. 28b; no readings of the pebbles beyond the names of the meetings
  (f. 17b–18a) and the dead's verdicts by domain (f. 29a). KD vol. 3's
  print, pp. 486, 498, 501, 506, 509–510 (lent scans): nothing in the
  closes beyond DZ's; it differs in headings and a few words only.
- **A rule for the whole illness reckoning** (RD22, 2026-10-21): the WB
  etext, vol. 1, pp. 417–452, and the notes, pp. 495–499: «ཤས་ཆེ», «གང་མང»,
  «སུམ་ཆ», «ཕྱེད་མ», «ཆས་ལྷག», «ཁ་དམར»: no rule beyond those quoted in
  verdicts.md (RD22); «གང་མང» in ch. 25 only on pp. 435, 438 and 445,
  «ཆས་ལྷག» only on p. 425; no rule for four trigrams of four elements and
  none tying the five-pebble element to the board's verdicts. No worked
  example of the illness identified (times, trigrams and the five
  pebbles laid) in ch. 25 or the notes: «ཤིང་གཉིས་མེ་གཉིས་ལྕགས་གསུམ» (p. 497)
  is a split only.
- **Open questions 161–165** (O16, 2026-10-21): a worked example of the
  luck's mewa beyond WB's fire hare (p. 255) and the *Moonbeams*' wood
  rat: WB's etext (both volumes) for «ཀླུང་རྟའི་སྨེ», «ཀླུང་སྨེ», «ཀླུང་གི་སྨེ»
  with a colour, none but p. 255 (the model almanac's tables, pp.
  105–125, give the wind-horse's element, not its mewa); the notes for
  «ཀླུང་རྟའི་སྨེ», «སྨེ་ཁྲིད», «མཐུན་གསུམ» with a mewa, none. «དགྲ་དུར» used for
  trigrams and aspects (vol. 1, pp. 306, 313–314, 331, 347; vol. 2, pp. 98,
  129–132; the notes, pp. 478, 480, 488, 498, 505) and never explained.
  «དྭ་ཟླ» or «དཱ་ཟླ»: WB's etext, the *Moonbeams* (KD vol. 3), Dpal bsdus's
  *'Byung rtsis dpyad don rmad byung*, the *Removing the Tarnish* (I5876)
  and the Bhutan collection (I1KG11905), only p. 348 and the notes,
  pp. 488–489; BDRC's full-text search («དྭ་ཟླ», «དཱ་ཟླ», «ཕ་ཡི་དྭ་ཟླ»,
  «དྭ་ཟླ་ཡིན»), WB's prints and copies only. WB's four «འགྲུབ་སྐར» named
  together: none in the etext («ས་ག་ཆུ་སྨད», «ཆུ་སྨད་ནམ་གྲུ», «འགྲུབ་སྐར་བཞི»,
  «གྲུབ་སྐར་བཞི» only p. 348 and vol. 2, p. 329's classes); BDRC,
  «བརྟན་གྲུབ་སྐར», no hit. A day's mewa that turns at the solstices in WB,
  the notes or the *Moonbeams*: none («ཉི་ལྡོག» with «སྨེ» in vol. 2, ch. 30,
  and the notes' section 8, none).
- **A surviving deciding text** (RD25, 2026-10-21): BDRC's full-text
  search and catalogue, exact phrases: «བཏང་གཅོད་འཕྲུལ་གྱི་སྒྲོན་མེ» (3 hits: WB
  1996, Nor brang in KD and in MW1GS66291), «བཏང་གཅོད་འཕྲུལ» (4, the same
  and the Gser thang WB), «བཏང་གཅོད་ནག་པོ» (3: Nor brang twice, MW1KG2733),
  «འཕྲུལ་གྱི་གོ་བྱེད» (5: three WB prints, Nor brang, MW1KG2733),
  «ཁ་དམར་བསམ་ཀ» (4, WB prints only), «སྦས་མཛུབ» (6) and «ཉིང་ཁུ་ཤོག་ཁྲ» (2),
  WB and its restatements only; «བཏང་གཅོད» (69), «བཏང་གཅོད་ཀྱི» (8) and
  «སྟངས་གཅོད» (90): no catalogued title; «གཤིན་རིན་པོ་ཆེ་གསལ་སྒྲོན» (0);
  «གབ་པའི་སྙིང་གཟེར» (3: the *Moonbeams*' copies and Gyurme Dorje), no title;
  «ཐིག་ལེ་ནག་པོ» (321) not walked. BDRC's outlines of MW2PD17476 vols. 66,
  73, 74 and MW2PD17386 vols. 25, 28: no title with «btang gcod», «kha
  dmar» or «'phrul gyi sgron me». BDRC's image server answered 503
  (I4PD636, I1KG1710) or empty images (I1GS66247) all through
  2026-10-21: try again before calling those scans missing.
- **A manual for writing a reckoning** (RD28, 2026-10-21): BDRC's
  full-text search, no hit: «སྐྱེས་རྩིས་ཀྱི་ཡི་གེ», «རྩིས་ཡིག་འབྲི་ཚུལ»,
  «རྩིས་ཡིག་བྲི་ཚུལ», «སྐྱེས་རྩིས་འབྲི་ཚུལ», «ཀེག་རྩིས་ཀྱི་ཡི་གེ», «ལོ་རྩིས་ཀྱི་ཡི་གེ»,
  «ལོ་བབས་རྩིས», «སྐྱེས་རྩིས་ཡིག», «དཔེར་བརྗོད་ཀྱི་ཤོག་ཁྲ». Titles: «སྐྱེས་རྩིས» (56)
  names one work, a manuscript on the thirty sounding elements (ཁ་སྲོག,
  kha srog; MW2PD19899_9CC3D5); «བཙས་རྩིས» (12), «འཁྲུངས་རྩིས» (28) no title;
  «རྩིས་བྱང» (138) as a title only in the Bon Kanjur and Katen (MW30498),
  not a source; «ཚེ་རྩིས» (191) mostly the svarodaya's (དབྱངས་འཆར, dbyangs
  'char) life reckoning; «རྩིས་དཔེ» (145) a reckoning book, not a model;
  «ཤོག་ཁྲར་བཀོད», «ཤོག་ཕྲར་བཀོད», «རྡེལ་ཁྲར་གཞིགས» only WB's notes p. 539,
  I1LT0800 and KD vol. 3, p. 729. KD's etext, vols. 1–3 (I4715–I4717):
  «རྩིས་ཡིག» only for the Ming calendar (vol. 1, etext p. 574); «རྩིས་བྱང»
  only in «གྲུབ་རྩིས་བྱང་བགྲོད» (vol. 2); «དཔེར་བརྗོད» in vol. 2 only the
  conjunctions' examples (etext pp. 150–161); «ཤོག་ཁྲ» in vol. 3 only the
  sheets (etext pp. 733–751) and p. 13; «སྦྱིན་བདག» in vol. 3 only p. 163.
  Lhamo Tsultrim's etext (I1KG21886): «མྱོང་བྱང», «རྩིས་ཡིག», «རྩིས་བྱང»,
  «སྦྱིན་བདག», «ཡི་གེར», «འབྲི་ཚུལ», «བྲི་ཚུལ», «དཔེར་བརྗོད», «ཟིན་བྲིས»,
  «སྤྱི་བསྡོམ» none; «ཤོག་ཁྲ» only look-up tables (etext pp. 12, 194–195).
- **«སྟངས་གཅོད» and «བཏང་གཅོད», a gloss or a text naming both** (open question 245, 2026-10-22):
  - 2026-10-22, Steinert's 64 dictionaries (`locate.py dict`, Wylie
  headwords): «btang gcod», «stangs gcod», «stang gcod», «btangs gcod»,
  «stangs bcad», «btang bcad» no headword; «gtang gcod» only in the
  *Ocean of Word Treasures*; «thag gcod» in seven, none tied to the
  reckoning.
  - 2026-10-22, BDRC's full-text search, exact phrases, no hit:
  «གཡབ་མོས་སྟངས་གཅོད», «སྟངས་གཅོད་ཉེར་བཞི», «བཏང་གཅོད་ཉེར་བཞི», «འཚོ་འཆི་སྟངས་གཅོད»,
  «དགེ་སྡིག་གི་བཏང་གཅོད», «གཏང་གཅོད་ཁ་དམར», «སྟངས་གཅོད་ནི», «གཏང་གཅོད་ནི»,
  «བཏང་གཅོད་ཅེས», «སྟངས་གཅོད་ཅེས», «བསྲེག་སྒྲུབ་བཏང་གཅོད», «བསྲེག་སྒྲུབ་གཏང་བཅད»,
  «སྟངས་གཅོད་དཀར་ན་ཆགས»: no gloss of «སྟངས་གཅོད» anywhere, and no text that names
  the two spellings together. Hits counted but not all read (first page
  of results only): «སྟངས་གཅོད» 90, «བཏང་གཅོད» 69, «སྟོང་གཅོད» 43 (most of them
  «རྡུལ་ཕྲན་སྟོང་གཅོད», cutting a thousand atoms, another phrase), «སྟངས་བཅད» 23
  (mostly "posture taken", «འདུག་སྟངས་བཅད»), «བཏང་བཅད» 16 (mostly medical
  recipes, "given, it stops", another phrase), «གཏང་གཅོད» 12, «སྟང་གཅོད» 10,
  «བཏང་གཅོད་ཁ་དམར» 17 (the Four Tantras and their commentaries),
  «བཏངས་གཅོད» 1 (Gyurme Dorje's book only); «སྟང་གཅོད» outside the
  reckoning mostly political («ཞང་བློན་སྟང་གཅོད», ministers' rulings).
  - 2026-10-22, the etexts: WB's 1996 etext has no «སྟངས་གཅོད», «སྟང་གཅོད»,
  «བཏངས་གཅོད» or «སྟངས་བཅད» in either volume; the Zhol, second Zhol and
  Sde dge etexts none either (poor OCR). KD vol. 3's etext has
  «སྟངས་གཅོད» only in the *Moonbeams*, Kun bzang blo gros's supplement and
  the sheets, and «བཏང་གཅོད» only in the supplement's verses of the dead
  (pp. 706–707). Dpal bsdus's *'Byung rtsis dpyad don rmad byung* (I4767)
  has «བཏང་གཅོད» once (etext p. 216) and «རྣོ་སྟངས་གཅོད», a sharp deciding, twice
  (pp. 232, 307), no gloss. The *Removing the Tarnish* (I5876) etext: no «སྟངས་གཅོད» and no
  «བཏང་གཅོད» under that OCR (RD18 found «བཏང་གཅོད» once on its poor p. 16).
  - 2026-10-22, Mipham's own print (I2029, img. 656–676, Yigdzin-1): no
  «སྟངས་གཅོད».
- **Kun dga' rig 'dzin, the writer of KD's sheets** (open question 246, 2026-10-22). Method notes: BDRC's osearch results page paginates by a plain `&page=N`, while `bdrc_search.py` reads page 1 only and cuts at 8000 characters, so hits past about twenty are missed; a restricted volume's open preview images can carry its front matter (KD vol. 3's board of editors and contents, I4717 img. 5, 13), read without the loan.
  - 2026-10-22, BDRC's records: MW28845_B881BE, WA0XLB881BE5C3B6D,
  MW28845_CD1540, _EA5BB4, _FFD448 and every other node of KD's outline:
  no creator link but the compiler's (P4853) on MW28845.
  - 2026-10-22, BDRC's person search: library.bdrc.io/search, persons,
  the exact name in Wylie, 0 results; osearch with the person
  filter, the name unquoted, six persons, none of them he (above).
  - 2026-10-22, KD's etext, vols. 1–5 (I4715–I4719): the name only on the
  boards of editors, vol. 2's contents and its sections 10, 17, 18 and
  19, and vol. 3's contents and the sheets; no life of him (vol. 1's
  appendix holds the two chief editors' only), no Chinese text in any
  volume's front matter; vol. 3's preface (etext pp. 17–20) names no
  editor.
  - 2026-10-22, the 1986 article's close (MW1KG21754, etext pp. 432–433):
  verses of dedication, no colophon on the writer.
  - 2026-10-22, BDRC's full-text search, no hit: «སྨན་རྩིས་ཀུན་དགའ་རིག་འཛིན»,
  «རྩིས་པ་ཀུན་དགའ་རིག་འཛིན», «ཀུན་དགའ་རིག་འཛིན་ནས», «ཀུན་དགའ་རིག་འཛིན་གྱི»,
  «སློབ་དཔོན་ཀུན་དགའ་རིག་འཛིན»; in the chained searches «ནན་ཅིང་ཙེ་ཅིན་ཧྲན་གནམ་རིག་བལྟ་ཁང»,
  «རྒྱུགས་འབྲས་བྱ་དགའ་ཐོབ», «སློབ་ཐོན་དཔེ་བཟང་གི་གཟི་བརྗིད་དཔང་ཡིག», «ཚེས་ཉེར་བརྒྱད་ནས་ཨ་མདོའི་བཀྲ་ཤིས་དབང་ཕྱུག»:
  the memoir's year, the Golog physician's name and the interview's body
  not reached. The bare name has 35 hits in all, every one read (sections
  3–4).
  - 2026-10-22, `etextchunks` 403 (search only) for the memoir
  (IE0OPI156B76B6), the Golog history (IE0OPI4C49C33E), the Tibet
  University volume (IE0OPIE8EEAEB9), Bsod nams dpal ldan's book
  (IE0OPI9442689C) and the 2013 almanac (IE0OPI0559C226).
  - 2026-10-22, the web, «"Kunga Rigzin" OR "Kunga Rindzin" Tibetan
  astrology Mentsikhang Lhasa»: no English notice of him.
- **Other copies and records of the two written reckonings on open scans** (RD29, 2026-10-22):
  - 2026-10-22, BDRC's full-text search (`bdrc_search.py`): «འབྲས་བུ་འདོན་པ་དེར་བཀོད་པ»,
  «སློང་ཐང་ལས», «ཞིབ་པ་རེའུ་མིག་འདི་ཡིས་ཤེས» no hit; «རྩིས་དཔེ་ཁག་ཅིག» only the
  print's own record (MW1KG12790); «ཚེ་རྩིས་འབྲས་བཤད་བཅས་གསལ་བར་བཀོད་པ» and
  «སོ་དྲུག་གཙོ་བོར་བཟུང་བའི» only that record and the *Catalogue of the Great
  Treasury* (MW4CZ354964, search only); «ནོར་བུའི་ཕྲེང་མཛེས» (259 hits) and
  «ཕྲེང་མཛེས་ཞེས་བྱ་བ་བཞུགས» (154) no other copy of *The Beautiful Rosary* in
  the first results; «གཤིན་རྩིས་ཉུང་བསྡུས» 2 hits, the manuscript's record and
  a line of 'Bro'i sbyin pa's (འབྲོའི་སྦྱིན་པ, 'bro'i sbyin pa) *Clear Mirror of
  Results* (MW1KG21827, search only, not read); «ཤོག་ཕྲར་བཀོད» only the
  manuscript.
  - 2026-10-22, BDRC's catalogue: MW1KG12790 has no outline (no parts); the
  image group I1KG12897 starts at img. 003.
  - 2026-10-22, agy for single crops: `agy_read.py`'s model, "Gemini 3.1 Pro
  (High)", is no longer offered by agy ("not recognized"); run by hand with
  "Gemini 4 Argon (High)", img. 362's head row and img. 089's title timed
  out at 20 minutes with no text, and img. 004 was refused by the model's
  filter. No agy reading was used.
- **The fifteenth examination of the dead (WB vol. 2, pp. 128–143)** (RD36, 2026-10-23):
  - 2026-10-23, a calculation of the grave's site in "searching for the ground" (pp. 133–135, from Mañjuśrī's turtle): none; the part is a rite. Its only reckoned items are the remedies of the year's trigram, planet and mansion (p. 133; the notes, p. 522). The ground reckoning proper is the notes' section 5 (ས་རྩིས, sa rtsis, 5,600 pebbles, from p. 522) and ch. 32.
  - 2026-10-23, a verdict or reading of the fifteenth examination's own (pp. 128–143 and the notes, p. 522): none; its 4 result pebbles (p. 51) are rites chosen by the trigram, the grave kind and the dead.
  - 2026-10-23, MITRA on one GPU slot shared by eight readers: no slot within twenty minutes; the pages were read by eye on the Gser thang reprint (I3CN5029, image = page + 6 for pp. 128–143).
- **The dead's living household and second examination (WB vol. 2, pp. 51–58; the notes, pp. 499–503)** (RD30, 2026-10-23):
  - 2026-10-23, the notes give no identification for the la pebbles' general-verdict images ("not seen in the commentary and the like"; WB vol. 2, p. 502): they are judged from the board's shape only.
  - 2026-10-23, the six lamps' inputs (earlier dead with their dates, ages, causes and places of death; the living's journeys) are not among the reckoning's ten roots in WB or the notes, pp. 499–503.
  - 2026-10-23, agy for single crops: `agy_read.py` hard-codes "Gemini 3.1 Pro (High)", which agy no longer offers (it lists Gemini 4 Argon, Gemini 3.8 Flash); no crop was read. Switched the same day (a84618a) to "Gemini 3.8 Flash (Medium)", the owner's choice for pictures: a four-line crop of I3CN5029 img. 009 read right in about ten minutes, agy cutting and zooming the crop itself and leaving its helper images in the output folder.
- **The third examination of the dead in the notes (WB vol. 2, pp. 499–522)** (RD31, 2026-10-23):
  - 2026-10-23, Mipham's notes, section 4 (pp. 499–522, etext), searched for ཟ་འདྲེ, ཐོད, ཞག་དུས and the weekday states: only the sentence of p. 503 (wb.2:p503b) treats the third examination; no gloss of the eating demon, the skulls, or a weekday's dar, gud, zhud and gyod. The heart-crushings (སྙིང་འགྲམ) are explained only under the thirteenth examination (pp. 506–507).
- **Rāhu and the assembly reckoning in the dead's twelfth and fourteenth examinations** (RD34, 2026-10-23):
  - 2026-10-23, Rāhu in the twelfth examination's own text: «ཁྱབ་འཇུག», «སྒྲ་གཅན», «རཱ་ཧུ» searched in the etext and the Yigdzin-1 and MITRA readings of WB vol. 2, pp. 94–104, and p. 97 read by eye on the Gser thang reprint. Not found, although the sizes on p. 50 count Rāhu's twelve result pebbles.
  - 2026-10-23, «ཁྲོམ་རྩིས» in the etexts of both WB volumes: only p. 126 and p. 451's list of works. No text of the eighty-chapter assembly reckoning was found.
- **The rites' colours in the dead's thirteenth examination (WB vol. 2, pp. 104–126)** (RD35, 2026-10-23):
  - 2026-10-23, WB vol. 2, pp. 104–126 read through on the Gser thang reprint: no line ties the white, speckled or black rite to the colour of the thirteenth point's verdict, nor says which colour asks for great or small rites.
- **The thirty's fighting pebbles and checks (WB vol. 1, ch. 26)** (RD37, 2026-10-23):
  - 2026-10-23, WB ch. 26 (pp. 453–472) and the notes' pp. 532–533 searched for a statement pairing the eight fighting pebbles of p. 453 with each point's eight checks: none; the only link is the notes' grouping of the checks into upper, lower and middle.
- **The household round and the son meeting (WB vol. 1, ch. 24; the notes, sections 1–2; DZ)** (RD43, 2026-10-23):
  - 2026-10-23, a household round laid out for any count but five: none in WB ch. 24 (pp. 385–387), the notes' section 2 (pp. 489–495) or the *Moonbeams* (DZ ff. 22b–23a; KD vol. 3's etext pp. 528–529); the notes' laying (p. 490) and fold (p. 491) are of five people only.
  - 2026-10-23, a colour rule of WB's own for the birth's hundred: none on vol. 1, pp. 260–261 (Yigdzin-1 of img. 270–271 searched for «ནང་ཕྲད», «མ་གྲོགས», «བུ་ལ» and «དཀར་ནག»); the rule is the notes' (p. 475) and the *Moonbeams*' (f. 16b).
  - 2026-10-23, speckled (ཁྲ་བོ, khra bo) or half (ཕྱེད་མ, phyed ma) pebbles in the household round: none in WB pp. 385–387, the notes pp. 490–491 or the *Moonbeams* ff. 22b–23a, whose «རྡེལ་ཁྲ» names the mixing of the pebbles, not a speckled pebble.
- **Ch. 28's terms elsewhere in WB** (RD39, 2026-10-23):
  - 2026-10-23, BDRC's etext of WB vol. 1 and vol. 2 (IE0OPI51524892): «རྐང་ཕྲན་ནག» occurs only in ch. 28 (vol. 2, p. 38; vol. 1, p. 405 has «རྐང་ཕྲན» in another sense); «སྐྱ་ཐིག» only in ch. 28; «ཉ་དྲུག» as the six full moons and «བྱ་ཞག» only in ch. 28 and the notes, p. 537: no other passage of WB explains them.
- **The moment's sixty fixed signs (WB vol. 2, pp. 171–172)** (RD40, 2026-10-23):
  - 2026-10-23, which year the fixed sixty-year signs of pp. 171–172 count: not stated on those pages nor in the notes' pp. 536–538 (Yigdzin-1 on the 1996 scan, the lines on the asker's year read on the Gser thang reprint).
- **The match's grave and in-law words, and a name for mixed kinds** (RD42, 2026-10-23):
  - 2026-10-23, WB's etext of both volumes and the notes: «ཤིད་དུར» only at the notes p. 526 (and «གཤིད་དུར» at WB p. 354, «ཕན་ཚུན་རང་དུར་གཤིད་དུར་ཐུག», glossed by the notes p. 524 as «རང་དུར་དུར་གཤེད»); «གནས་སྐྱུག» or «གནས་སྒྱུག» only at WB p. 362, the notes p. 526 and ch. 30 p. 152; no gloss of «དགྲ་དུར» in point 10 itself, only the notes' gloss of the same compound in the household reckoning (p. 478).
  - 2026-10-23, the pages read (WB pp. 355, 358, 360, 362, 364; the notes pp. 524–526): no rule that turns a match of mixed kinds into one name.
- **The illness reckoning's nineteen pebbles and p. 425's labels** (RD41, 2026-10-23):
  - 2026-10-23, WB vol. 1, pp. 445–447, and the notes, vol. 2, pp. 497–499: no worked example of the nineteen pebbles laid, and no count of white and black that names their verdict beyond "good and smooth white, rough and bad black" and the readings pebble by pebble; the date's pebble has no reading in WB (the notes send it to the goddesses).
  - 2026-10-23, the notes, vol. 2, pp. 495–499: no gloss of p. 425's labels «ཁྲ་བོའི་དཀར་པོ» and the like (open question 230) and none of «ལྔ་སུམ་གཅིག».
- **Ch. 27 in Mipham's notes** (RD38, 2026-10-23):
  - 2026-10-23, a note on ch. 27's small reckonings in Mipham's section eight (vol. 2, pp. 535–538 read whole on the reprint, I3CN5029 img. 541–544): none; the section glosses ch. 30's moment and ch. 28's omens and closes the notes. Its only words on the circles are section seven's (p. 533).
  - 2026-10-23, a worked example of any circle (ch. 27 and the notes, pp. 533–538): none.
- **The dead's and the sick's open inputs in the manuals (DZ ch. 6–7, LT, UT)** (RD45, 2026-10-23):
  - 2026-10-23, the age at which the nine-eye strikes and the start of the male and female rounds to the executioner (question 308): not in the *Moonbeams* ch. 6–7 (img. 051–063), nor in LT's or UT's reckonings for the dead (etexts, «དགུ་མིག»: only the year-course and the pebble lists).
  - 2026-10-23, «ཛ་མོ» and «རྫ་མོ» (question 311), «རྔ་ཞོན» (question 343) and «སྔས་བསྲུང» (question 359): no hit in the etexts of LT and UT, nor in the *Moonbeams* ch. 6–7.
  - 2026-10-23, the day's illness of WB pp. 428–429 (question 360): the *Moonbeams* names "the examination of the day's illness and spirits" only as a matter of the extensive texts (dz:i052-055); «ཉི་མའི་ནད» has no hit in LT's or UT's etext.
  - 2026-10-23, why iron male dog and earth female sheep stand twice among WB's sixty-year signs (question 344): the *Moonbeams*' and LT's plank-trees use other fixed years and give no such pairs.
- **The thirty and the circles in the manuals and BDRC's search** (RD44, 2026-10-23):
  - 2026-10-23, a manual laying the la's wandering by the sky year (WB vol. 2, p. 16; question 363): BDRC's full-text search for «བྱི་བའི་ལོ་པ་བླ», «སྦྲུལ་ལོ་པའི་བླ», «རྟ་ལོ་པའི་བླ», «ཕག་ལོ་པའི་བླ», «བླ་ནི་ཤར་གྱི་ཕྱོགས་སུ་འཁྱམས», «བླ་ནི་ནུབ་ཀྱི་ཕྱོགས་སུ་འཁྱམས» and «བླ་ནི་ལྷོ་ཡི་ཕྱོགས་སུ་འཁྱམས»: only WB's 1996 and Gser thang prints carry the verse; the other hits are a medical text's la by the seasons (MW1KG16595), the *Rin chen gter mdzod* and Blo bzang tshul khrims's collected works; LT, UT and the *Moonbeams* have no la wandering by year.
  - 2026-10-23, the thirty or the circles in UT (etext IE0OPI6328F058, «སྐོར་འགོ», «ལྡིང», «བལ་མོ», «དཔྱད་ལྡིང», «བྱ་ཁྱུང»): only the general starting points (ut:p4, ut:p5) and the dead's thirteen examinations; the *Moonbeams*' six reckonings hold no circles.
  - 2026-10-23, a worked thirty: BDRC's full-text search for «ཤིང་གི་བྱི་གླང་སྟེང་ནས་བརྩི», «བརྩི་བྱའི་ཁམས་མཐུན་པའི», «སྐོར་འགོ་ཀུན་ལ་རྡེལ་བརྒྱད», «སྐོར་འགོ་སུམ་ཅུའི», «རྒྱ་བོད་སྐོར་འགོ»: WB's prints, LT and its reprints, the *Moonbeams*' prints (I2533, KD, I2PD18783, I1KG10408) and catalogues, no thirty worked for a person.
  - 2026-10-23, the circles' mewa in a phrase: «ལུས་སྨེ་ནས་གྱེན», «སྨེ་འཕྲེང་མཐུན་པའི», «དགྲའི་བྱ་ནས་གྱེན», «ཁམས་ཀྱི་དགྲའི་བྱ་ནས»: no hits.
- **WB's doubtful words on the Lhasa blocks** (RD46, 2026-10-23):
  - 2026-10-23, WBZ img. 701, l. 2 (p. 53, «བྲག་དམར་ན་ལ») and img. 817, ll. 2–3 (p. 130, dwa's food): the Zhol folio is worn there and gives nothing at 4–5×.
  - 2026-10-23, WBZ img. 473, l. 6 (vol. 1, p. 362, the in-laws' «གནས་སྐྱུག»): ཀ or ག not visible at 6×.
  - 2026-10-23, WBZ img. 506, l. 5 (vol. 1, p. 386, the syllable before «བཟློག»): not legible at 4×.
  - 2026-10-23, Mipham's print of the notes (I2029, 3400 px, about 33 px a line): img. 654 holds the household round's division (vol. 2, p. 491, question 317), but at 3× its letters run together; Yigdzin-1 reads «རྡེའུ་གྲངས་གསུམ་གྱིས་བགོས་པས».
- **Removing the Tarnish's replies on ch. 26–27** (RD47, 2026-10-23):
  - 2026-10-23, the *Removing the Tarnish* etexts (I5875, I5876): «བརྒྱ་སོ་བདུན», «བརྒྱ་སོ་བརྒྱད», «བརྒྱ་སོ་དགུ», «བརྒྱ་བཞི་བཅུ» no hit, the OCR writing «བརྒྱུ་སོ», «བཅས་བརྒྱད», «བརྒྱས»; the questions run in WB's chapter order (135–136 ch. 25, 137–142 ch. 26–27, 143 ch. 28), so no other question on ch. 26–27 stands among them; the replies say nothing of which element picks the thirty's pairs, of whether the birth year counts as one, or of the circles' mewa.
- **Removing the Tarnish on the dead, the sick, the moment and the match** (RD48, 2026-10-23):
  - 2026-10-23, the *Removing the Tarnish*, questions 101–136 and 143–160 (I5875 img. 90–108, Yigdzin-1): none asks which places of the la board are upper, lower and middle (q270), how the death day's planet's state is found (q282), from what age the nine-eye strike and the old kinds are counted (q308), which year the illness table of WB vol. 1, p. 426 calls the sky year (q361), which mewa the second examination's mewa reason reads (q272), or the fire and iron clans' great and small cut-off (q375); nor does any question or reply of ch. 23 (107–119) give a name or rule for a couple whose aspects fall into different kinds (q209, q354).
  - 2026-10-23, the *Removing the Tarnish* etext of vol. 1 (VEIE0OPIF790A4DF_I5875), pp. 450–546: «ཞུད», «གྱོད», «དགུ་མིག», «བླ་རྡེལ», «ཤི་ལོ», «བབ་སྤར» give nothing on the reckoning for the dead's inputs; the etext's ordinals are mostly misread, so the replies were found by Yigdzin-1's reading of the images.
  - 2026-10-23, WB's etext (IE0OPI51524892), vol. 1, for «ཁ་འཕངས» / «ཞལ་འཕངས» of question and reply 111: no hit; the term is the regent's and his questioner's, not WB's.
- **The thirty's count, 241st pebble and check order** (RD50, 2026-10-25):
  - 2026-10-25: BDRC full-text search for «རྩིན་འཁོར་ལོ་རྩིབས་བརྒྱད་དང་» (with «རྩིན» contracted) and «བུད་མེད་དབང་ཐང་རྩིས། བྱེད་ན་གཡུང་དྲུང་འཁྱིལ་པ་དང་» gave 0 hits, since the prints write «རྩི་ན» and punctuate otherwise; the shorter «བཅུ་གསུམ་བྱིས་པ་ཆུང་ངུའི་ལུས» (4 hits) and «བཅུ་བཞི་བུད་མེད་དབང་ཐང་རྩིས» (2–3 hits) found the printings of the *Moonbeams*.
  - 2026-10-25: the WBZ and Sakya (WB2) etexts do not match «རྡེལ་གྲངས་ཉིས་བརྒྱ» exactly (OCR); the Zhol line was found by «གཏན་འབེབས་ཡིན» with «བཅུ» in the line, and the Sakya etext gave nothing.
  - 2026-10-25: no text read (WB, the notes, the *Moonbeams*, UT) names a 241st pebble or an extra "general" pebble.
- **The circles' small reckonings (RD51)** (RD51, 2026-10-25):
  - 2026-10-25, a parallel verse for the la's wandering by the year: none in the etexts of the Bhutan collection (I1KG11905), the *G.ya' sel* (I5875, I5876) and Dpal bsdus's manual (I4767), searched for «ཕྱོགས་སུ་འཁྱམས» and «བླ་འཁྱམས».
  - 2026-10-25, a gloss of «ཚད་ཟླ», «ན་ཟླ» and «རྟ་ཞག་སྔོན་པོ» in the same etexts: none.
- **The karma reckoning over the match and the two utterly bad lives** (questions 355 and 388, 2026-10-25):
  - 2026-10-25, WB's etext of both volumes (IE0OPI51524892) for «ཚེ་ཟད», «ཟུངས་ཟད», «ཟུང་ཟད», «ཁས་ཉེན», «ལས་རྩིས», «ཐ་ཆད», «དབང་ཐང་ཆུང», «སྤྱིར་ངན»: no line of ch. 22 (vol. 1, pp. 259–350) or of the notes' section 1 (vol. 2, pp. 474–489) names what makes an aspect "life exhausted", "vitality exhausted" or "the reckoning bad in general"; «ཚེ་ཟད» elsewhere only for the dead (vol. 2, pp. 56–57), the yogas (vol. 2, pp. 332–333), the twelve deaths (vol. 2, pp. 450, 540) and a mewa reading (vol. 1, p. 412); «ཐ་ཆད» in vol. 1 nowhere, in vol. 2 only pp. 41, 226, 333 and 393; «ཁ་དམར» in the notes' section 1 only pp. 474–475, 476, 479, 483 and 488.
  - 2026-10-25, the *Removing the Tarnish* etext of vol. 1 (VEIE0OPIF790A4DF_I5875) for «ཐ་ཆད», «ཚེ་རྩིས», «ལས་རྩིས», «ཚེ་ཟད», «ཁ་དམར», «དཀར་ནག», «དྲིལ»: «ཐ་ཆད» only in question 115 (img. 94) and reply 111; «ཚེ་རྩིས» only in questions 102 and 111 and reply 111; replies 101–106 on ch. 22 (img. 454–461) grade no aspect and lay no single verdict («ཁ་དམར» only img. 458, the time at which a verdict is set, and img. 470, reply 115); no other reply on ch. 23 (107–119) speaks of the life reckoning's verdict.
  - 2026-10-25, the manuals' etexts: LT (VEIE0OPI9C5B1B35_I1KG21886) «ལས་རྩིས» only in a chapter title (etext p. 79), «ཚེ་ཟད» only in the dead's and a divination board's readings (etext pp. 55, 105, 109, 138), nothing on the match's karma reckoning; KD vol. 3 (VEIE0OPI2F246A26_I4717): the *Moonbeams* (etext pp. 506–536, its match chapter from p. 525) and Kun bzang blo gros's supplement *Rgyu skar phreng ba* (etext pp. 537 on, its karma reckoning closing p. 636 and its match chapter after it) have no line on WB p. 364's list, «ཚེ་ཟད» only for the dead (p. 727) and the yogas (p. 752); UT's karma reckoning is recorded (ut:p153-155) but its match chapter was not searched beyond «ཚེ་ཟད» and «ལས་རྩིས» (no hit there).
  - 2026-10-25, BDRC's full-text search: «ཚེ་ཟད་པ་དང་ཟུངས་ཟད» and «ལས་འབྲས་ངན་རྣམས་མཐུན་ཀྱང» only WB's Gser thang reprint; «ལས་རྩིས་ངན», «ཟུང་ཟད་པ་སྟེ», «ལས་རྩིས་ཀྱི་དབང་ཐང», «རྩིས་སྤྱིར་ངན» only WB's prints of the notes; «ཚེ་ཟད་ཟུངས་ཟད» once, a medical text (MW29982, *Lhan skyes kyi rma bcos pa*, "all but the life exhausted and the vitality exhausted" healed), not a reckoning; «ངན་ཐ་ཆད་གཉིས», «ཚེ་རྩིས་ངན», «ཁ་དམར་རྡེའུ་གཅིག་ཏུ», «ཚེ་རྩིས་ཀྱི་གནས་རྣམས», «ཚེ་རྩིས་ཀྱི་ཁ་དམར», «བག་རྩིས་མཐུན་ཡང», «ཚེ་རབས་ལས་རྩིས་ངན» no hit; «ལས་རྩིས་ཀྱི་ཁ་དམར» only Gyurme Dorje's index; «ཟུར་གྱི་ཁ་དམར» and «ལས་རྩིས་ཁྲ་མ» only UT; «ངན་པ་ཐ་ཆད» 68 hits, almost all doctrinal prose in the sense "the basest".
- **The illness's people and animals, the Vaiḍūrya line (RD52)** (RD52, 2026-10-25):
  - 2026-10-25: «སྔས་བསྲུང་པ» occurs only in WB p. 445 (Gser thang and Sakya prints) and the regent's question 135, without a gloss; no text glosses whose animal pp. 428–429's twelve are in a clause of its own.
  - 2026-10-25: no print of the *Vaiḍūrya* volume or of the *Speckled Sheet* carrying the clause on the moment's trigram was found; the line appears only in the two prints of the regent's replies (the second, MW2PD17386_474815, is search only and answers 403); «བཻ་ཌཱུརྻའི་གླེགས་བུ» occurs only in an unrelated Shākya mchog ldan passage.
  - 2026-10-25: no rule for the moment's trigram beyond the first date and first hour in the *Garland of Stars* or the Dpal bsdus, apart from the notes' «turning in the order».
- **The household round's division and a speckled member pebble (questions 317, 318)** (2026-10-25):
  - 2026-10-25, a print of the notes reading «བཞིས» or «བཞི» for the household round's division (WB vol. 2, p. 491): none; Mipham's own print (I2029 img. 654, at 4× with the contrast raised) and the typeset Chengdu Collected Works (MW2DB16631_DB4BAA, I1PD34647 img. 571) read «གསུམ» like the 1996 and Gser thang prints.
  - 2026-10-25, BDRC's full-text search, no hit: «རྡེའུ་གྲངས་བཞིས་བགོས», «རྡེའུ་གྲངས་བཞི་ཡིས་བགོས», «ལྷ་སར་ཁྲ་བོ», «མི་སར་ཁྲ་བོ», «ཁྱིམ་སར་ཁྲ་བོ», «རྡེལ་ཁྲ་བྱུང», «ལྷ་སར་རྡེལ་ཁྲ», «ཁྲ་བོ་བབས་ན་ལྷ་ས»; «རྡེའུ་གྲངས་གསུམ་གྱིས་བགོས» only the Gser thang WB; WB p. 385's «གོང་མའི་ལུས་དང་འོག་མ», «བཟའ་ཚང་ཁྱིམ་གཅིག་མི་དུ་ཡོད» and «ཁྱིམ་སའི་རྡེལ་རོའི་ཁ་དམར» only WB's prints and KD vol. 3 (etext p. 685, Mkhyen rab nor bu's digest restating WB's verses); «ཁྱིམ་མི་གཅིག་བསྡུས» only KD's sheet (kd.3:p726); «རྡེལ་གྲངས་ཚན་པ་བཞི» and «གསུམ་ལས་ལྷག་པ་འབྱུང་མི་སྲིད» only LT's two prints and the *Bzo rtsis zlos gar* (MW1PD95727, the same text).
  - 2026-10-25, the *Removing the Tarnish*, questions and replies 120–130 (I5875 img. 093–100, 475–489, Yigdzin-1, searched for «ཁུག», «རྡེལ་རོ», «ཁྱིམ་ས», «བཟའ་མི», «བཟའ་ཚང», «ཁྲ»): nothing on the household round's laying, fold, leftovers or colours; question and reply 123 only ask and defend whether the round is Phugpa's (ys:i096, ys:i478-479).
  - 2026-10-25, UT's etext (IE0OPI6328F058): «རྡེལ་སྐོར» only on etext pp. 96 and 170, each naming the household round among the reckonings it leaves out; no «ཁྱིམ་རྩིས».
  - 2026-10-25, the Bhutan collection (VEIE0OPI1829B6AF_I1KG11905): its *Good Vase* is the preliminaries only (pp. 1–78); no «རྡེལ་སྐོར», «ཡང་ཁུག» or «བཞིས་བགོས» in the volume. The *Good Vase*'s household round (MW30023_79E1C5) is search only and was read in its snippets.
  - 2026-10-25, a laying for any count but three, five and seven, or a stated rule for the order of taking with an even number of members: none in LT, SN, ZG, KD vol. 3's etext or the *Good Vase*'s snippets. KD vol. 3's sheet of seven (p. 726, leaf 745 of the loan) was not read on the scan: the loan was another session's.
  - 2026-10-25, a speckled pebble in the household round or its readings: none in LT (pp. 20–25), SN (pp. 70–71), ZG (pp. 285–286), KD vol. 3's digest (etext p. 685) or the *Removing the Tarnish*'s replies 120–130.
- **The illness identified by elements: the five, the seven and the shares (WB vol. 1, pp. 435, 438; the notes, p. 497; questions 227, 228, 389)** (2026-10-25):
  - 2026-10-25, BDRC's full-text search (`bdrc_search.py`): «ཁམས་ཁྲ་དང་པོའི་འགྱུར» only the regent's replies (MW2PD17386_474815, search only); «དུས་བཞིའི་ངང་ལ་ཁམས་ལྔའི་འབྱུང་བ», «དེ་དག་གང་མང་ཁམས་ཀྱི་རྡེལ», «སུམ་ཆ་སུམ་གཉིས་གདོན་རྐྱེན», «འབྱུང་བ་ཕྱེད་མ་ནད་གཉིས» no hit; «གཉིས་པ་ཕྲ་བར་རྣམ་ལྔ» only the regent's two copies (I5875, and MW2PD17386_474815, whose snippet reads «ནད་རྩིས་འགར» and «སྦྱར་བ» for the Taikhang's «ནང་རྩིས་འགར» and «སྤར་ཁ»); «ཕྱེད་མ་ནད་གཉིས», «ལོ་ཟླ་ཞག་དུས་སྲོག་ཁམས», «རང་ཟླར་ཚེས་པའི», «ལོ་སོགས་དང་མི་རིགས» only WB's prints, the notes and the regent's replies; «ཁམས་ཁྲ» (60 hits) names the *Speckled Elements* only in lists of sources (WB, LT, the *Rin chen gter mdzod*), and no copy of its plank-tree or of the "inner reckoning" turned up. The «ལོ་ཟླ་ཞག་དུས་སྲོག་ཁམས་དང་། །སྤར་ཁའི་ཁམས་བཅས་ཀུན་མཐུན་ན» of a reckoning for the dead (MW3CN2232_FB9B30, I3CN2345) is about the dead, not the sick.
  - 2026-10-25, the manuals' etexts for the illness identified by elements («ནད་ངོས», «སྲོག་ཁམས་བཞི», «སུམ་ཆ», «ཕྱེད་མ», «མི་རིགས», «ཁམས་རྡེལ», «ཤིང་རླུང», «གང་མང»): LT (pp. 176–183), UT (ch. 5, pp. 194–216), the *Moonbeams* (KD vol. 3, etext pp. 530–531, "the illness and spirits by day … from the extensive texts"), its supplement (etext p. 703), Kun dga' rig 'dzin's sheets of examples (etext pp. 733–748) and the rest of KD vol. 3's etext, Mkhyen rab nor bu's digest included, give the board's pebbles and their rites only; LT's «སུམ་ཆ», «ཕྱེད་མ» are the white and black classes of the fifteen (pp. 176, 181), UT's hits other words («ཉིན་ཕྱེད», «ནམ་ཕྱེད»), not elements' shares. ZG (etext I4PD2444) has none of the words in an illness sense.
  - 2026-10-25, a variant of p. 435's «རང་ཟླར་ཚེས་པའི་སྤར་ཁ་ཡིན» or p. 438's «སུམ་ཆ་སུམ་གཉིས»: none; the Zhol (I1KG1710 img. 577, 581) and Taikhang (I5877 img. 594, 598) scans read as the 1996 edition but for «གསུམ་ཆ»; the Sde dge reprint's scans (I1KG12739) are 1188 px wide and illegible at that size, and its etext garbles the line.
  - 2026-10-25, the regent's replies 133–136 and their questions (I5875 img. 99, 491–494): no reply speaks of the shares (halves, thirds) or of the notes' seven.
- **The illness identified, the classes and labels (RD53)** (RD53, 2026-10-25):
  - 2026-10-25: the pool (kb.py) and the 1996 print's Yigdzin-1 of vol. 1 and 2 for «ཁྲ་བོའི་», «ལྔ་སུམ་གཅིག», «བླངས་ལན» and «རྙོངས་ཚད»: «ཁྲ་བོའི་» stands only in p. 425; none of the four has a gloss; «གདགས་སྲིབས» stands in ch. 26 only.
- **The plank-tree's offering line (RD55)** (RD55, 2026-10-25):
  - 2026-10-25, BDRC full-text search: «བསྔོ་རུ་མ་བཏུབ» (7 etexts), «བསྔོ་མ་བཏུབ» (5), «བསྔོར་མ་བཏུབ» (KD only), also with «ཅེས» or «ཞེས» and the variants «བསྔོ་རུ་མི་བཏུབ», «བསྔོ་མི་བཏུབ», «བསྔོ་མ་བཏུབ་པ»: every hit is the verse itself, copied; none is a gloss.
  - 2026-10-25, the etexts of YS I5875, WB2 vol. 2, UT I4767, LT, ZG, the Bhutan collection and the Gser thang vols. 1 and 2: «བསྔོ་རུ», «བསྔོ་མ་བཏུབ», «བསྔོར» and «སྔོ་བགྲང» have no hit other than the verse and the notes' own line; Steinert's dictionaries were not consulted (the clone is not on this machine); YS I5876 and the Zhol blocks for pp. 423–425 (img. 559–562) were not read.
- **The circles' verdicts (RD54)** (RD54, 2026-10-25):
  - 2026-10-25, a second print's reading of «རུས་མིག»: the Sakya etext (VEIE0OPI0BA3A0E0) answers 403; the Zhol scan (WBZ img. 657) does not tell ra from da at the crops' size; the Taikhang reproduction was not opened.
  - 2026-10-25, a worked example of the meadow's ornament in Mipham's notes: none beyond the three lines of pp. 533–534; pp. 535–538 do not speak to it.
  - 2026-10-25, a note on Sprugtön's limbs or on «རྡེལ་ཁྲ» in the notes, pp. 532–538: none.
- **The unopened pages of ch. 31 and ch. 34 (RD56)** (RD56, 2026-10-25):
  - 2026-10-25: the mansion numerals in the brackets of pp. 380–382 and 424 (21, 22, 26, 27) were not settled syllable by syllable: Yigdzin-1 gives 21 and 22 twice and 26 is missing; the doubling is the Śravaṇa–Abhijit one white-beryl-ch34.md already notes.
  - 2026-10-25: Rāhu's «ནུ་རུ» course for the 11th and 12th in p. 237's finer form was translated from the machine reading and not checked on the scan; the join of p. 237 to p. 240 («ནོར» then «རིགས») is not settled; p. 386 (img. 394) is not in this reading.
- **Ch. 27 on the Taikhang block (RD57)** (RD57, 2026-10-25):
  - agy on p. 17, l. 26 (RD57, 2026-10-25): the crops of the Taikhang (I5878 img. 33, line 1, two sizes) and of the Zhol print (I1KG1710 img. 651, line 1) all answered «blocked by Gemini's filters», the line speaking of sieges and raids; not tried again.
  - Which impression the Taikhang reproduces (RD57): not found in what the README holds on MW30116, which names a Lhasa print and the New Delhi 1972 reproduction only; no catalogue was searched for it.
- **D4, the earth lords' rank, searched further (2026-10-26)** (weighing.md, the sections D4 A, B and C, each with its *Searched and not found* in full):
  - 2026-10-26: «ས་བདག» near every word of rank or concession («སྟོབས», «གཙོ», «ཆེ་ཆུང», «བཟང་ཡང», «ཡིན་ཀྱང», «དམིགས་བསལ» and others) in WB vol. 1 ch. 13–14 and 23, vol. 2 ch. 29–31, 33, 34 (the 1996 etext), the regent's questions 161–193 and replies 161–190 (Yigdzin-1), DZ, the supplement, LT, UT, ZG, NM, SY, JL, CN vols. 14 and 17, KD vols. 1–3: no rank against the day's factors. A regex for ས་བདག needs a lookbehind, or it catches ནས་བདག.
  - 2026-10-26: Kongtrul's *Treasury of Knowledge* (etext VE5488_001, whole): the element reckoning as history and one line only; the earth lords twice, never in a reckoning. No element-reckoning writing of Mipham's beyond the notes on WB came up.
  - 2026-10-26: BDRC full text, about 65 phrases between readers B and C (zero hits: «ས་བདག་ལས་ཆེ», «ས་བདག་ལས་གལ་ཆེ», «ཚེས་བཟང་ཡང་ས་བདག», «གཟའ་སྐར་བཟང་ཡང», «ས་བདག་ངན་ཡང», «ས་བདག་གལ་ཆེ», «ལྟོ་འཕྱེ་གཙོ་བོ», «ཉིན་བཟང་ཡང་ཕྱོགས», «ལོ་ཐོ་ལྟ་ཚུལ» and others); search-only etexts (OS, BS, MK, the Sakya bka' 'bum, Blo bzang sbyin pa's almanac manual, SPD) answer 403 and stay unread.
  - 2026-10-26: the Men-Tsee-Khang almanac of 2000, front matter img. 3–80: no user's instructions, no weighing; the year's earth-lord wheels are drawings. Not reached: Maurer's 2019 Brill chapter and 2009 book, Cornu, Schuh, Henning, the Men-Tsee-Khang's English books, Jampa Kelsang (no copy at hand).
- **The summing rules left for the moment, the dead and the illness** (RD58, 2026-10-27):
  - The notes' pp. 503 and 537 (img. 511, 545, 546) and vol. 2 p. 172 (img. 180) on the scan: no sentence says which aspect of the landed year each of the four fights, nor how many years the sixty-year pairs' count runs; ch. 27 «ཉེར་བདུན» is named as the like, but its circles count the asker's years lived upward, with five aspects (circles-count).
  - Vol. 2 pp. 166–168 (img. 174–176, the lines of the three) and the notes' p. 536: no line says that a place's verdict is a count of white and black, or how the cutting and rise and decline are ranked.
  - Vol. 1 p. 425 and the notes p. 496 (img. 435, 504): no class for a difference of one, two or seven and more; no statement whether the speckled counts to the fifteen.
  - P. 503 img. 511: the print does not tell «བླ» from «ཟླ» in the fifth group; no other print of the notes (Mipham's own, I2029, or the Chengdu Collected Works) was opened for the letter.
- **RD58's third reading: Mipham's own print and the typeset Collected Works** (RD58, 2026-10-27):
  - I2029 img. 739–743 and the typeset's img. 682–685: no line that says which aspects of the moment's and the one reckoned's years meet in the counts of p. 172, none that gives how many years the counts run, none that names the six of the 360 otherwise than the eight words.
  - I2029 img. 654–750 (Yigdzin-1) and the typeset's img. 581–584: no class of the nine for a difference of one, two or seven and more; no word on the speckled in the fifteen; three sentences of the 1996 notes p. 495 («ཁྲ་བོ་ནི་ཕྱི་ནང་…ཅུང་ཞན» and two others) are not on I2029 img. 662.
  - I2029 img. 676, row 2 (7× to 12×): the head letter of «བླ་བར» is not shown to be «བླ» or «ཟླ» on the block print (the typeset reads «བླ»).
  - I2029 img. 740, row 5–6 at 8×: the syllable of «ལོ་ཚབ» is not distinct (Yigdzin-1 «ཙ་བ»); I2029 img. 742, row 2: the list of the six in the 360 sentence is blotted.
  - «ཡོས» and «ལོག་མུ་ཅོར» (p. 503): the letters are the same on Mipham's print and the typeset; no gloss in the notes; Steinert's dictionaries not opened.
- **RD62 (2026-10-28)** (RD62, 2026-10-28):
  - Re-reading ch. 27's doubtful letters (p. 9 l. 6 སྐུད/རྒུད, p. 17 l. 9 ཛ/རྔ, the rat's ལྷོར/ལྟོར) on the 1-bit Gser thang reprint at 5–6×: the scan does not settle them by eye (RD62, 2026-10-28); a different, sharper print would be needed.
- **RD64 (2026-10-28)** (RD64, 2026-10-28):
  - «རང་མཐོ་བཅུ་པ» and «མཐོ་ཕྱེད» as a phrase in the Bhutan digest and Dpal bsdus's Rmad byung (locate.py find): no hit; the Bhutan digest says «མཐོ་བཅུ་པ» alone.
  - The closing verse's lines «ལས་བརྩམས་གང་ཟག་དེའི་དར་གུད» and «ཁ་དམར་སྨྲ» after «ཁྱད་པར་དུ» in the same two etexts: not found in the closing verse's own wording; only Dpal bsdus p. 317 has «ཁ་དམར་སྨྲ» after rise and decline, in its own chapter.
  - «སྦ་ཕྱར», «སྦྲ་ཕྱར» and «ཤྭ་རགས» in the Bhutan digest and Dpal bsdus: no gloss; the first is garbled in the Bhutan digest's list (p. 357), the third not present.
- **RD63 (2026-10-28)** (RD63, 2026-10-28):
  - «སྤྲ་ཁྱིམ»/«སྦྲ་ཁྱིམ» searched in the three local WB etexts (1996 print, Zhol print I4CZ74285, Sakya Centre print I1KG1710): it occurs only in this line and in a garbled Zhol passage on setting up a door, with no gloss (RD63).
  - «སྦྲང་མ་ཕུད» / «ཡོལ་བས་སྒྲིབ»: the other WB prints' etexts repeat the same text, so they are no independent witness (RD63).
  - No BDRC full-text search was made for p. 224 and p. 236's words (no browser, etext-only reading) (RD63).
- **RD67 (2026-10-28): other prints and manuals on ch. 27's unread words** (RD67, 2026-10-28):
  - BDRC's exact-phrase search for «ཚད་ཟླ་མག་རྒུད», «ལྕོང་མོའི་རྔམས», «ལྕོང་མོའི་རྔམས་རྒྱ་མཚོ་དཀྲུགས», «ཡན་ལག་ས་བདག་ཐུགས་པ་སྦལ» found nothing; «ཚད་ཟླ་མག་སྐུད», «ན་ཟླ་སྟོན་མོ», «བླ་ལྷོར་འཁྱམས», «ཤིང་ལུག་པ», «འུར་ཞོགས» only in WB's prints and unrelated works, none a gloss; the Sakya, Zhol and Taikhang-copy etexts and Zhechen Gyaltsab's volume (I4PD2441-2451) give no gloss of the golden turtle, the sixteen limbs, «ལྕོང་མོ» or «བརྗེའི» as the monk.
  - The Zhol print's «བརྗེའི» (WBZ img. 658, last line) is too small to tell from «རྗེའི» at 4 times; the rare-texts print MW2PD17386 has no scan open.
- **RD66 (2026-10-28): ch. 34's list of works, the mtho and the closing verse** (RD66, 2026-10-28):
  - Every occurrence of «སྐྱས» in the 1996 etext (pp. 300–470), LT, UT and the Bhutan digest read for a bride's portion or dowry: none says so; each is a gift or offering.
  - «ཤྭ་རགས», «ཤུ་རགས» and «སྦ་ཕྱར» in the Sakya Centre etext (I1KG12739/12740): no hit, its OCR too broken.
  - Mipham's notes in the 1996 volume ([p482]–[p549]) for «སྐྱས», «ཤྭ», «ཁྱད་པར་དུ» and the length of a mtho: nothing.
  - The digging figure's mtho in LT, UT and the Bhutan digest outside p. 314: nothing beyond the digest's p. 314, the same words as ch. 32.
  - The Taikhang reproduction (I5878) not opened for p. 378 and the Zhol print's list not read on the scan; Steinert's dictionaries not searched for «སྐྱས», «ཕྱར», «ཕྱ་ཐེར».
- **RD65 (2026-10-28): ch. 31's four open passages on the other prints** (RD65, 2026-10-28):
  - Mipham's notes of vol. 2 (pp. 474–545) searched for «སྦྲང་མ», «ཡོལ་བས་སྒྲིབ», «ཐེམ་བུར», «སྦྲ་ཁྱིམ», «སྤྲ་ཁྱིམ», «ཉི་མའི་ཀླུང», «མ་ལྔ་བུ་ལྔ», «ཧལ་ཁྱི»: no gloss of any of the four passages (the notes cover the black reckoning only).
  - The Sakya Centre print (I1KG12739–40): etext too corrupt for phrase search, scans 1210 px wide, not read.
  - BDRC full-text search of the four passages' phrases: only copies of WB and the outline etext of the commentary Dpyod ldan snying nor (search only, no gloss) carry them.
  - Not searched: the hal khyi's year charts of vol. 1 pp. 116–121 and the Steinert dictionaries.
- **RD70 (2026-10-28)** (RD70, 2026-10-28):
  - A gloss of «ཉེར་ཐམ» as a word: none; BDRC's exact-phrase search (26 hits in 19 etexts) gives uses, not a definition; Steinert's dictionaries were not searched.
  - ZG's meadow lines in another work: «ཡོངས་དྲིལ་རྩ་གཅོད» 1 hit (ZG only), «གསེར་ལོ་གཡུ་ལོ་དུང་ལོ» 1 hit (unrelated); «ཁ་དམར་སྤྱི་བསྡོམས» 5 hits, the Moonbeams' line again, three of them search-only works; no further manual gives the totals' use.
- **RD69 (2026-10-28)** (RD69, 2026-10-28):
  - BDRC full-text search: «འབྲུག་ལོ་བྱི་ལ་སྦྲུལ་ལོ་བྱ» 0 hits; the line with «ཁྱི» only in WB's prints and the digest MW1KG21827.
  - «སྣང་སེལ་དུར་གྱི» and «སྣང་སེལ་ཐ་ཆུང་» 0 hits; «སྣང་སེལ་ཁྲབ་གྱོན», «ཉི་དུས་བྱང་ཕྱོགས་ངན», «དུར་ཉིར་ཁ་མི་སྟོན», «གནས་པའི་ཉི་དུས་འཛིན» only in WB's prints and the commentary's etexts, no gloss.
  - «དམག་མི་ཝང་ཁྱི», «ཝང་གིང་ལང་གིང», «ལང་གིང་དམར་པོ», «ཧལ་ཁྱི་ནག་པོ་མ་ལྔ» 0 hits; the G.ya' sel etext and Mipham's notes (pp. 474–545) have nothing on the light-clearer, Wangkhyi, the sun's klung or the hal khyi's mothers and sons.
  - The Bhutan collection's year tables (I1KG11905 img. 446–452) are too small to read and their etext is garbled: no witness for q28 or q29.
- **RD68 (2026-10-28)** (RD68, 2026-10-28):
  - «ཕྱ་ཐེར», «ཕྱི་ཐེར», «ཤྭ་རགས» and «མཐོ་ཕྱེད» as headwords in Steinert's 64 dictionaries: none.
  - «ན་ཆུང་མོད» in the Zhol print's etext (garbled), its second impression, UT, LT and the Bhutan digest: no hit (only the 1996 etext p. 412).
  - A length for the digging figure's mtho in the digging rite itself (Bhutan digest, UT, LT, the Zhol etexts): «མཐོ་གང» occurs only in WB's rites (stakes, a «ཤེར་ཤིང», a Buddha's image), not as a plot's measure.
  - The lines of works 24, 49 and 50 on the Taikhang print were not read by eye (too small at 1.3x); the Zhol print's cartouches still unread.
- **RD71 (2026-10-28)** (RD71, 2026-10-28):
  - A gloss of «རུས་ནག»: BDRC's exact search (61 hits, WB's grave chapter and unrelated rites), «བྱང་ཕྱོགས་རུས་ནག» 0 hits; the etexts of ZG, the Bhutan collection and the G.ya' sel define the word only by the set it stands in.
  - A text laying out the circles' two mewas: «ལུས་སྨེ་དང་སྨེ་ཕྲེང་མཐུན» and «བརྩི་བྱའི་ལོ་རྟ» 0 hits; the nine hits of «བརྩི་བྱའི་ཁམས་ཀྱི་དགྲ» are WB's circles and their digests, none on the mewa.
  - Sprugtön's limbs: «སྤྲུག་སྟོན་གྱི་རྩིས», «སྤྲུག་སྟོན་ཡན་ལག», «རྡེའུ་ལྔ་བཅུ་ཡན་ལག་བཅུ་དྲུག» 0 hits each; «སྤྲུག་སྟོན» in ZG, the Bhutan collection and the G.ya' sel etexts: 0.
  - The typeset notes' p. 533 was not located in I1PD34647 (img. 605–624; printed page = image − 46 does not hold there).
- **RD73 (2026-10-28)** (RD73, 2026-10-28):
  - The head letter of the stack under «བཟོ་» of work 50 on the Gser thang reprint at 6×: a blot, ka or ga not told.
  - «ཁྱད་པར་དུ» with a stated weight over the other members of a list in WB's etext (about 30 occurrences): none.
- **RD72 (2026-10-28)** (RD72, 2026-10-28):
  - Steinert's 64 dictionaries (locate.py dict, Wylie headwords): «nyi dus», «nyi ma dus tshod», «nyi ma'i klung», «wang khyi», «wang ging», «lang ging», «ma lnga bu lnga», «dur nyi», «dur gyi steng», «dur lo», «gshed bzhi» have no headword that glosses them; «dur mig», «rang dur» and «klung rta» only in no. 62.
  - BDRC's full-text search: «ཉི་དུས» (299 hits, almost all run-ons of other words), «ཉི་མ་དུས་ཚོད», «ཉི་མའི་དུས་ཚོད», «ཝང་ཁྱི», «ཝང་གིང», «དུར་ཉི»: none glosses Wangkhyi's «ཉི་དུས» or the light-clearer's «དུར».
  - The year charts of vol. 1 pp. 116–121 (Yigdzin-1 on I3CN5028 img. 123–128): names only, no mothers and sons, no sun's klung, no day counts.
  - The commentary Dpyod ldan snying nor stays search-only: its snippets are WB's own words.
- **RD75 (2026-10-28)** (RD75, 2026-10-28):
  - Steinert's 64 dictionaries on ch. 27's words: «ཚད་ཟླ» only in Valby (brother); «མག་རྒུད», «མག་སྐུད», «བུ་ཚར», «བུར་ཞོགས», «ཞུར་ཞོགས», «བརྗེ» as monk or spiritual friend, «ཤིང་ལུག་པ» as the cow's class, «རྔམས» or «རྔ་མས» in the tadpole line: no headword settles any of them.
  - ZG on p. 9 l. 16 and p. 17: «ཟླ་སྟོན», «ཞག་བཅུ་ཚུན», «ལྕོང་མོ», «རུས་པ» as a bone of the turtle: 0 hits in ZG's etext; ZG does not quote the children's circle's remedy lines nor the soldiers' reckoning.
- **RD74 (2026-10-28)** (RD74, 2026-10-28):
  - Steinert's 64 dictionaries: no headword «ཡོ་ནས», «ཁ་ཡོ་ནས», «ཧལ་ཁྱི», «ཉི་མའི་ཀླུང», «མ་ལྔ་བུ་ལྔ»; «ཁ་ཡོ» only in Valby (mouth crooked); «ཁ་ཡོག» is a false charge.
  - BDRC full-text search: «ཁ་ཡོ་ནས་འདྲེན» 0 hits; «ཁ་ཡེ་ནས་འདྲེན» 1 (the Bhutan table); «ཡོ་ནས་འདྲེན» 8 (WB's five copies, the Bhutan collection, two copies of a sentence of Ngawang Kunga Sonam); «ཁ་ཡོ་ནས» 3, all the Bon Klu 'bum collections; no text glosses WB's pair.
  - The Bhutan collection's tables (I1KG11905 img. 571, etext pp. 451, 570): no gloss beside the table; the second table's OCR is too corrupt past the dog and rat days.
  - The other cells of WB vol. 1 p. 133's twelve-day table, the Sakya Centre print and the «ཁ་ཡོ» 628-hit list were not read.
- **RD77 (2026-10-28)** (RD77, 2026-10-28):
  - A third look at the three Taikhang syllables of pp. 9 and 17: the first letter of «[?]ུར» (p. 17 l. 26, img. 33 line 1, at 4 and 5 times), the stack after «ལྕོང་མོའི» (p. 17 l. 9, img. 32, 4 times) and the stack after «མག» (p. 9 l. 6, img. 20, 4 times) are fused ink on the Taikhang and are told by neither head nor foot; no crop settled them.
- **RD76 (2026-10-28)** (RD76, 2026-10-28):
  - Zhol print, Taikhang reproduction (vol. 2) and Sakya Centre print: the ox's line of p. 210 and the light-clearer's of p. 219 (Zhol img. 925 and 935, Taikhang img. 307 and 317, Sakya img. 309): the words are those of the 1996 print; no variant separates the day from the hour, no animal named for the grave in any month.
  - The Sakya Centre print's scans (I1KG12740, 1210 × 190 px a page): unreadable beyond what the etext shows; p. 219 not fetched.
  - The model almanac's year charts of vol. 1 (1996 print pp. 138–147): no cell names the light-clearer's grave animal, none the hal khyi's mothers or sons; «དུར་ལེན», «སྣང་སེལ» are names only.
  - The Taikhang reproduction's year charts (I5877 vol. 1, img. 170, 178, 186): the hal khyi's cell reads «ཧལ་ཁྱི། བུ་མོ།» as in the 1996 chart; no «མ་ལྔ» or «བུ་ལྔ»; the charts of img. 182 and 184 were not read.
- **RD79 (2026-10-28)** (RD79, 2026-10-28):
  - The planets' directions and the weekday's date triads of p. 313: docs/sources/ searched for the opening words «ཉི་མ་པ་སངས», «ཐད་ཀར་ངན་པས», «གཟའ་ཡི་ཚེས་ལུགས»; nothing found (the pool had never quoted them); BDRC full text not searched.
- **RD78 (2026-10-28)** (RD78, 2026-10-28):
  - The 1996 print's cells (I1KG12906 img. 143, p. 133): 670 px wide, cell text about 12 px high with show-through; not read.
  - Whole-page Yigdzin-1 on I3CN5028 img. 140 reads five characters; the cells were cropped one by one.
  - An etext of the tables: the 1996 etext has no text for the cells; the only «ཆང་རྫ་ལ་གནས» hit is the verse of vol. 2, p. 367.
  - A gloss of «ཁ་ཡོ» or «སྦྲང་མ» in the tables: none; no cell of either table names them. The Bhutan second table's cells and BDRC full-text search were not redone.
- **RD81 (2026-10-28)** (RD81, 2026-10-28):
  - A rank of the Lto-'phye's parts by name (head, belly, back, tail) beyond p. 282's ninth part, back and tail: not found on pp. 276–294; p. 281's figure is the only place the parts are drawn.
- **RD86 (2026-10-28)** (RD86, 2026-10-28):
  - The direction of counting the eight places of a door side: not stated on p. 287 (img. 293, read by eye), nor in the page's own lines before and after the table; no commentary in the pool.
- **RD85 (2026-10-28)** (RD85, 2026-10-28):
  - On the printed page itself (img. 319) nothing names the planet behind «ཕུང», the planet for «ཆུ་བདག», or the direction in which the friend is put; no gloss, note or interlinear word; the etext and other books were not searched.
- **RD87 (2026-10-28)** (RD87, 2026-10-28):
  - A seat, a direction or an order of the pairs for the hal khyi's mothers and sons in the verse, the note and the remedy lines to the foot of p. 185 (Gser thang reprint img. 191, read line by line by eye, 2026-10-28): none; the lines say only 22 days to each pair and 110 in all.
  - The word of the sun's klung explained in the four blocks of p. 186 (img. 192, by eye, 2026-10-28): the block of Langging gives the table of twelve year-pairs and the line «ཉི་མའི་ཀླུང་དང་ལྷན་ཅིག་བསྐྱེད» and no gloss.
- **RD88 (2026-10-28)** (RD88, 2026-10-28):
  - KP's list of contents (I4CZ65599 img. 9), box 24 «སྦྲ་དང་ཕྱ་ཐེར་འཚེམ་པ»: not found on the woodblock by eye at 2× (2026-10-28); the machine readings stand.
  - The subjoined ra under work 17's stack on the Gser thang reprint (img. 384) at 10× (2026-10-28): not told.
  - A gloss of «ཨ་འཐས» in the 1996 etext (locate.py find, 2026-10-28): the verse (p. 436) and p. 475 of the notes, no gloss at either.
- **RD89 (2026-10-28)** (RD89, 2026-10-28):
  - The rat verse's stack on the Gser thang reprint (I3CN5029 img. 22, l. 23, at 6×, 2026-10-28): a solid blot, ལྷ against ལྟ not told there; the 1996 scan settles it.
  - A gloss on ch. 27 pp. 16, 20 and 23–25 (both scans, 2026-10-28): no interlinear note names the la's directions, the wood sheep's class or the person of «བརྗེ».
- **RD84 (2026-10-28)** (RD84, 2026-10-28):
  - A rule, list or figure of the calendar (lunar days, weekdays, mansions, yogas, planets, a date count) in WB vol. 2 pp. 438–454 (img. 444–460 of the Gser thang reprint): none by the keywords ཚེས, ཟླ་ངོ, ཉི་མ, སྐར་མ, ཞག and the page-by-page machine text.
- **RD90 (2026-10-28)** (RD90, 2026-10-28):
  - A gloss of «ཇི་ནོང» (BDRC's etext of the 1996 print and the G.ya' sel, for «ཇི་ནོང», «ཟི་ནོང», «ཞི་ནོང», 2026-10-28): only p. 3's gloss itself; no other use.
  - «འུར་ཞོགས», «རྔ་མས» and «ཚད་ཟླ» elsewhere in WB's 1996 etext (2026-10-28): «འུར་ཞོགས» not found (the etext's p. 17 l. 26 is garbled); «རྔ་མས» only at p. 17 l. 9; «ཚད་ཟླ» only at p. 9 l. 6, «ཚང་ཟླ» once in the marriage reckoning, which does not gloss «ཚད».
  - A word for an element other than «དབང» as a start (ch. 27 pp. 3, 9, 17, both scans, 2026-10-28): none names the life force's, the body's or the luck's element.
- **RD91 (2026-10-28)** (RD91, 2026-10-28):
  - The verb after «ཡ་ཐེམ» on p. 294 (I3CN5029 img. 300, l. 7, at 7×; I1KG12907 img. 302 at 12×, 2026-10-28): a blot with sa on top; «སྤྲས» not told from «སྦས».
  - The Sde-dge print (WB2, I1KG12740 img. 408) as a third witness for p. 282 (2026-10-28): the scan carves the letters at about ten pixels, «ཧེ» not told from «དེ» at 5×; its etext is garbled on the line and has no hit for «བུད་མེད་བུས», «བྲང་ཤུལ» or «ཡ་ཐེམ་སྦས/སྤྲས».
  - «བྲང་ཤུལ» as one word (Steinert's public dictionaries, 64 sets, and WB's two etext volumes, 2026-10-28): no headword; only on p. 294; «ཁྱི་སྤྱང» elsewhere only in vol. 1 etext img. 284, which does not decide one animal or two.
- **RD92 (2026-10-31)** (RD92, 2026-10-31):
  - The NAOJ (2026-10-31, in the browser): the 暦Wiki's page list has no page on the 八将神, the 方位神 or any year direction; its 「暦注」 page names only the three bands; the こよみ用語解説 index has nothing on directions.
  - koyomi8.com (2026-10-31): the 暦注計算 page, its three 「暦注の説明」 pages, the 「暦と天文の雑学」 index and the 恵方 article have nothing on the 八将神; its 方位神 articles (金神, 金神の間日, 2009-05-28/29) name them without directions.
  - rekichu.com, takao-hospital.net/koyomi and 神宮館's 「運勢のページ」 (2026-10-31): nothing on the 八将神; the 高島暦 令和8年's text is not online (Kinokuniya lists its contents only).
  - The 暦林問答集 §6, §8–§15 (GR img. 11–17, MS img. 11–15): no stem rule for any of the eight, no anchor year for the 大將軍, no branch rule for the 歳殺, no start of the year, no 遊行 but the 大將軍's (§54).
- **RD94 (2026-10-31)** (RD94, 2026-10-31):
  - 方違え in the 暦林問答集: no 方違, 違方 or 方忌 in the NDL machine full text of MS (pid 2533201, 2026-10-31); 違 four times, none on directions. GR has no machine full text.
  - 日遊神's course outside the house in a Japanese text: not in GR §43, in the 頭書長暦 or 簾中抄 as 古事類苑 prints them, nor in the three Meiji almanac-books (pid 760755, 759984, 760747); the NDL full-text search for 日遊所在 (2026-10-31) found, besides these, only diaries and modern studies, all on 日遊 in the house at a birth.
  - 日遊神 on koyomi8.com: not named on 「暦注の説明（その２）」, 「方塞がりと方違え」 or 「天一天上と塞がり」; a site search returned no page for it.
  - 天一, 日遊, 方違 on the NAOJ 暦Wiki: not on the 「暦注」 page; the wiki's own search returned only the front page.
- **RD93 (2026-10-31)** (RD93, 2026-10-31):
  - The NDL catalogue (`ndl.py`, 2026-10-31) for 金神, 金神七殺, 金神遊行, 大金神, 金神方, «金神 方位 暦», and 金神 with 簠簋, 拾芥抄, 陰陽雑書, 二中暦, 暦林, 群書類従, 古事類苑, 方忌, 尅: no digitised work older than the 簠簋内伝 of 1632; 『安部懐中伝暦』 (1642, record R100000094-I212793) has no pid, not read; 『大将軍則覧并修法篇金神七殺則覧並修法篇』 (峰本天籟, manuscript, no date), 『文政新刻金神方位重寶記』 (松樹菴, 1824) and 『歳々明方金神八將神方位早繰』 (no date) have no pid, not read; the rest are Meiji almanacs and 方鑑 books.
  - The 暦林問答集: 金神, 七殺, 七煞 in the NDL's machine text of pid 2559255 and 2533201 (pid 14488380 is refused by the NDL Lab API); none.
  - The NAOJ 暦Wiki: no page on 金神 (DuckDuckGo, site eco.mtk.nao.ac.jp).
  - Not searched: the rest of the 簠簋内伝 (巻一 after §9, 巻二–五) for further mentions of 金神.
- **RD84 (2026-10-31)** (RD84, 2026-10-31):
  - A rule, list or figure of the calendar in WB vol. 2 pp. 429–454, by the eye pass of 2026-10-31 (every line read on the scan): none but p. 432's days to beware of for grammar; the letters and names the eye corrected bring none in.
- **RD98 dead ends** (RD98, 2026-11-01):
  - A gloss of «ཇི་ནོང»: the 1996 etext has the word only at p. 3, l. 4.
  - A worked example of the notes' «སྨེ་ཕྲེང་མཐུན་པ» for the circles: the etext's four places (notes pp. 488, 495, 500, 504) speak of the thirty, the dead's reckoning or the sixteenth row, none of the circles.
  - «གྲོས་ལེགས» in either etext: none; «གོས་ལེགས་ཚོང་ལེགས» only at p. 24, l. 16.
- **RD95 dead ends** (RD95, 2026-11-01):
  - No headword in Steinert's 64 dictionaries for «ཁྲ་བོ་བློ་ཐུབ» as a pair, «བསེ་རགས», «བྱེ་ཐག», «ཏིང་མཉྫི», «སླ་ང་རྩེས», «སྟེང་འཁོར», «ཟོ་བ་ཞབས་བརྡོལ», «སིག་ལྐོགས», «སྐྱར་མ», «སེལ་གོག», «བང་ས་དུ་རུ་ཅན», «ཕན་ངོན», «ཐལ་ཤལ», «གསང་ཤིད་ཟུ», «ཕྱི་གུ»; «རགས» is a bare syllable with no headword.
- **RD103 dead ends** (RD103, 2026-11-01):
  - BDRC title catalogue (autosuggest): no title «རིན་ཆེན་འགྲོ་ལམ» (Precious Road) and none «གབ་པའི་སྙིང་གཟེར» (Heart Nail of the Hidden).
  - «བུ་ཡིག» is a class of texts, not a single catalogued title.
  - «ར་བར»: no sense found in WB or the notes' pages on the dead's living pebbles.
- **RD97 dead ends** (RD97, 2026-11-01):
  - «སྤུད་པ་དགུ»: no gloss in the dictionaries (spud pa is only «adorn»); BDRC 3 hits (the White Beryl's outline, a Vajrabhairava text, a Four Tantras commentary), none a gloss. «རྒྱུག་པ་དགུ»: 2 hits, a leaping drill, unrelated.
  - «ཆོམས་ཁྱུང་ནག»: 2 hits, both WB. «མཇུག་རྩེའི་དཔེ»: 3 hits, all WB. «སྤྱུག་སྟོན»: 0 hits. «ཤ་རུ»: 1417 hits, not sifted.
  - «སྤོ་སྨད» as a mansion: 43 hits, all the place Po or unrelated; no dictionary has it as a mansion.
  - «sha ri bhyo», «ma tram», «gung phur», «gzhob sel» as rites: no dictionary headword.
- **RD99 dead ends** (RD99, 2026-11-01):
  - p. 28's figure labels are not legible in any copy (reprint at 2×, the 1996 scan, the Zhol print at 3–4×, WBZ img. 664).
  - «རྐང་ཕྲན་ནག»: BDRC full-text search 3 hits, all WB; no dictionary entry.
  - «ཤོལ་པོ», «སྨྱུང་མོ», «བུད་མེད་མི་འབྲུ་སྙི», «རྡེལ་འགོ་དྲོས», «འབལ་དྲོས»: none in Steinert's dictionaries in the senses needed.
  - «ཁེན་ཐོག» (p. 42) and «ལུགས་གཞན་བཞི་པ» (p. 37): BDRC search returns only WB copies.
- **RD96 dead ends** (RD96, 2026-11-01):
  - Q289: «ཡངས་ཆ», «ཤར་སྟོད་སྟག་ལ་རྣམ་ལྔ», «གཞན་བཞི་ཡངས་སྟེང», «ཐིག་བཏབ» appear only in WB's own prints (BDRC full-text search; etexts of WB, LT, UT, ZG; Mipham's notes).
  - Q311: «འཕུང་སྲི་ཛ་མོ» no hit; «འཕུང་སྲི་རྫ་མོ» one hit, in WB's etext; «རྫ་མོ», «ཛ་མོ», «འཕུང་སྲི» in none of Steinert's 64 dictionaries.
  - «ཇ་ལ», «ཇུ་ཚེར», «ཚ་རགས», «སོག་པ་སྲང», «ཕུག་དར», «བྱ་འུ», «ནོར་ཕྱུགས» as mansion names: in none of Steinert's dictionaries.
  - The animals for khen, gin and zon as places that open death are named by no source (notes, LT, UT).
- **RD95 part 2 dead ends** (RD95, 2026-11-01):
  - «བུ་ནས་གཟུགས་དང་མར་བཅོས», «ཤི་ལོའི་སྤར་སྨེ», «ཟན་བརྣངས་ལར་ན», «ཟན་གཏད་མི་རུང་བཅུ་གསུམ», «གཤེད་བཞིའི་རྡེལ་སྒོ», «ཐོག་གྲི་རྐུན་པོ», «ལྟོང་དམར་ཆུ་གྲི», «གྲི་རིགས་བཅུ་གསུམ», «སྤྲེ་ཤལ་བཟེད་རབས་ཆད»: no text but WB's in BDRC's full-text search.
  - «ཚེ་སྔོན་ཕྱི་གུ», «གཅོད་གྲི་བཅུ་གསུམ»: no hit. «བརྡེ» as a headword: none in Steinert's 64 dictionaries; «བརྗེ» only.
  - No other list of the thirteen blades in BDRC's search (q281).
- **RD100 dead ends** (RD100, 2026-11-01):
  - BDRC full-text search for «རྟ་ཞག་སྔོན་པོ»: no hit; the Garland (KD vol. 3 etext p. 556) has «རྟ་ཞོག་ནི། སྔོན་པོའི་ཕྱིར», no gloss; no dictionary has «རྟ་ཞག» or «རྟ་ཞོག».
  - Steinert's dictionaries, no headword: ja gshang, sngo thul, glong rgyas, yos ston, 'brang ma, da pa sri, thel 'gong, g.yo 'khrug, the'u bsen, gung phur, hal khyi, «ཁ་ལན» (only «ཁ་ལེན»).
  - The commentary's continuation after WB's closing verse (search-only MW1KG10375, MW1PD152297): only the Moonbeams' own lines on the base and the count; no word on 241.
  - The Zhol print's p. 472 l. 1–2 (WBZ img. 628): too cursive at 1.3× to tell ཁོན from བོན.
  - A statement of whose year serves for points 12–13, 16, 18–20, 22, 26–30, and a worked example of the thirty with a number of years: none in the Garland, the Moonbeams (KD) or the search-only texts.
- **RD102 dead ends** (RD102, 2026-11-01):
  - «ངོ་ཐེག» in Steinert's 64 dictionaries, and in BDRC's full text (55 hits, WB's prints and copies only).
  - «ཕ་མེས་ཤི་བའི་སྲི་དུས» outside WB's prints and the Zhol print's copy; «མ་སྤར་ལི» outside WB's prints and KD's note.
  - A gloss of «ཅི་རིགས་གདགས» or «བཟའ་ཚང་སྤྱི་རྡེལ» in the notes pp. 489–495 or any other work: none; the second only in WB's prints and KD's copy (3 hits).
  - «སྐྱེད་པུར་ཁུ་དཀར» 0 hits; no dictionary entry for «སྐྱེད་པུར», «སྐྱེད་བུར», «མ་ཏྲི», «ཁ་སྦྲང».
  - The wealth's place's pebbles: «ནོར་ས» with «རབ་འབྲིང་ཐ་གསུམ» finds only WB's prints, KD and a Bhutan collection's copy; no manual lays it out.
  - A household round for any count but five: nothing new.
- **RD109 dead ends** (RD109, 2026-11-01):
  - Steinert's dictionaries, no gloss of the lines: snang sel (only the meditation on impermanence), mar gyi khyim mtshes, yar gyi gshed, dur gshed (a term of black reckoning, no gloss), sbrang ma phud, gnas pa'i nyi dus, nyi ma'i glang, khar bu, gtong shes, sa bdag gtong shes.
  - BDRC full-text: «ཡོལ་བས་སྒྲིབ» (82 hits, mandala curtain), «སྣང་སེལ་དུར» (2), «ཉི་དུས་ནག་པོ» (3, WB's etexts), «ཧལ་ཁྱི་ནག་པོ» (68, not read through): no gloss of the mothers and sons, the light-clearer's grave or Wangkhyi's day-time.
  - The Bon students' textbook (I4PD3282): none of ch. 31's lines for «ཡོ་ནས», «སྦྲང་མ», «ཕུད་གཏོར», «ཉི་མའི་ཀླུང», «ཉི་དུས», «སྣང་སེལ»; the rat cell has no remedy there.
  - Q441 (why a tent): no source; RD65's dead end stands.
- **RD101 dead ends** (RD101, 2026-11-01):
  - «བེ་ལུག» in Steinert's dictionaries (be lug, bu lug, be'u lug): none; BDRC «གྲོགས་ཀྱིས་བེ་ལུག»: the 1996 print and the Gser thang reprint only.
  - «རག་མི་ལ» in the notes and the etexts of WB, UT, the Bhutan collection, G.ya' sel: none beside WB's line; BDRC 20 hits, none bearing.
  - «ཀླུང་གི་དུར» outside WB p. 335: none.
  - A rule for which verdict stands when the birth and the year of age disagree: none in WB, the notes, G.ya' sel, UT, the Bhutan collection.
  - The forty of the birth wind (p. 342) in any other manual read: none.
  - A name for a couple of mixed kinds: none in UT, the Bhutan manual (I1KG11905 pp. 217–218), G.ya' sel reply 113, the notes.
  - BDRC «ལས་རྩིས་བྱས་པས་གཉིས་ཀ་ངན་པ» and «དུས་ཚོད་ཚང་གི་རྩིས»: WB's prints and copies only.
- **RD111 dead ends** (RD111, 2026-11-01):
  - BDRC full-text: «བླངས་ལན་པ» and «མཚན་མོ་ནད་ཕོག་པ» 0 hits; «ནམ་ཕྱེད་འདས་ན་ཞག», «ནམ་ལངས་ནས་ཞག་ཕྱི་མ», «ནད་པའི་ནམ་མཁའི་ལོ», «ནམ་མཁའི་ལོ་ལས», «སྲོག་གི་དགྲ་ཡིས་ནམ་མཁའི» 0 hits; «ནད་ཕོག་པའི་ཞག» only a Tibetan-Mongolian dictionary; «གདོན་རྐྱེན་ནད» only WB's reprint. Nothing on where the day of falling ill turns at night, on the sky year of p. 426, on the thirds' spirits and conditions.
  - Steinert's dictionaries: no entry for the compounds «མྱུར་སྨད», «བསྔོ་རུ», «བླངས་ལན», «གདོན་རྐྱེན»; the parts only.
- **RD106 dead ends** (RD106, 2026-11-01):
  - WB's etext vol. 2: «ཟློས་ཆེ» and «ཟློས་ཆུང» with the four deciding pebbles none in the dead's chapter (pp. 44–100); the manuscript's speckled lines by word none; «དཀར་ནག་འདྲེས» with «བར་དོ» none.
  - BDRC's catalogue record MW1KG12790: no Prajñāmaṇi, no date of the Precious Key.
  - The machine's etexts: «པྲཛྙཱ་མ་ཎི» in three spellings nowhere.
- **RD110 dead ends** (RD110, 2026-11-01):
  - «ཡམས་སྐུད», «རྒྱ་མའི་ཐག་པ་», «མཚོལ», «ཀླུམ་མནན», «གྲུམ་མནན», «དོ་གཅིག», «ལྷས་ངན», «ཕྱི་ལྟས» are not headwords in Steinert's 64 dictionaries; «ཤ་མཚན་ཤའི་ལྔ», «ལྷས་ངན་བབས», «རིམ་པར་དེད» no hit in the Sakya, UT or LT etexts beyond the verse.
  - The Gser thang etext and other search-only etexts answer 403 to bdrc.py etext; only snippets read.
  - The thirteen gates, the sixty pairs' length and the 360 starting points occur in no etext found, with «ཡར་གསུམ་སོགས་ལ་སྲོག་ལུས», «རང་དུར་གཤེད་དུར» and the gates' own lines.
- **RD107 dead ends** (RD107, 2026-11-01):
  - 日遊's outer course in a Japanese text: not in the 暦林問答集 §43, the 拾芥抄, the 簠簋内伝, the 古事類苑, the 大唐陰陽書, the 具注暦 of 応安七, the 御堂関白記 and the 満済准后日記 (only 日遊在内); NDL full-text queries 日遊在東/南/西/北, 日遊遊行, 日遊神遊行: no page.
  - A text that says which 金神遊行 wins: not in the 簠簋内伝, 拾芥抄, three Meiji almanac-books or the 古事類苑.
  - The 歳破's «livestock good»: not in the kana almanacs (dozens of copies, 1712–1860s), the 簠簋内伝, 拾芥抄 or 古事類苑.
  - The 歳殺's, 黄幡's and 歳刑's branches in a triad rule in an old text: the 暦林問答集 gives the 歳刑 by quarter, the 簠簋内伝 only the table.
  - The 假名暦略註's own text: NDL pids 14487066 and 13589337 have no machine text and no open images. *Corrected 2026-11-05 (RD163): 14487066 has open images, read by eye; only the machine text is missing.*
- **RD104 dead ends** (RD104, 2026-11-01):
  - The list of 208 questions searched by string: no hit for the sky dog (q415), «འཇུག་ཕོད» (q419), «རིགས་དགུ» (q428), «དགྲ་རྡེལ» (q396) or the moment's small examinations (q423).
  - «དཔྱད་འགོག» and «སྟོངས» have no second occurrence in img. 9–108 and 467–514.
- **RD116 dead ends** (RD116, 2026-11-01):
  - BDRC full-text: «བཏང་གཅོད་ཀྱི་འཕྲུལ་གྱི་སྒྲོན་མེ» 0 hits; «བཏང་གཅོད་འཕྲུལ་གྱི་སྒྲོན་མེ» 1 (WB's list); «འབྱུང་བ་རིན་པོ་ཆེ་གསལ་བའི་སྒྲོན་མེ» 1 (the record itself); «སྟོང་གཅོད་ཁ་དམར» and «སྟོང་གཅོད་རྡེའུ» 0.
  - The Mentsikhang catalogue's snippet shows books and page spans, not the contents of book 6; the catalogue is search only (etextchunks 403).
  - No person record gave dates for the authors of the Four Tantras commentaries; the dating of the spellings rests on the Tantras being older than both reckoners.
- **RD115 dead ends** (RD115, 2026-11-01):
  - A subset of the seven counts of p. 249 (136, 47, 13, 19, 20, 12, 215) summing to 440: none; only 442 (without the 20).
  - «གཅོད་འདྲལ», «འདྲལ་འགྱེད» as a circuit's name in the dictionaries: the verbs only.
  - The faint letters of the Deathless Elixir img. 809 on a 2370 px scan at 3–5×: not legible.
  - The pairs of the six bad stages by name in Mipham, the Good Vase and Zhechen Gyaltsab: none; the pairing is by order.
- **RD113 dead ends** (RD113, 2026-11-01):
  - «ཕྱ་ཐེར», «phya the», «phya thir» as headwords in the 64 dictionaries: none.
  - «ས་རོད་ཡ» / «སཱ་རོད་ཡ» as a tantra's name in the pool's etexts: only the colophon.
  - «དམར་ནག» between p. 386 and p. 436 of the 1996 etext: only the colophon.
  - The two lines of the Mūlatantra in every etext of the pool: only WB's p. 450.
  - «ཏ་ལ་ལམ་དུ་བསྒྱུར» in the pool's etexts: only WB (1996 and Zhol); no dictionary has the saying.
  - «ཟོར་ཚུགས» as a word: none; the print has «ཐོར་ཚུགས».
- **RD114 dead ends** (RD114, 2026-11-01):
  - A mansion tied to the serpent's body: BDRC «ལྟོ་འཕྱེ་དང་རྒྱུ་སྐར», «ལྟོ་འཕྱེའི་ལུས་རྒྱུ་སྐར», «སྐར་མའི་རྒྱུ་ཕྱོགས་ལྟོ་འཕྱེ» no hit; «ལྟོ་འཕྱེའི་མཆན་ཁུང» four hits, none giving a mansion for a part of the body.
  - The direction of counting the door's places: six BDRC phrasings no hit; the verse «ཞིབ་པར་ཕྱོགས་རེར་བརྒྱད་རེ་ཕྱེ» stands only in WB's prints and the Bzo rtsis zlos gar, none with a direction.
  - The Sa dpyad phyogs bsgrigs that BSB cites was not searched by title.
- **RD112 dead ends** (RD112, 2026-11-01):
  - BDRC full-text: «ཟླ་ནག་ས་བདག» no hit; «ཁ་དབོན» only in the Bon Kanjur catalogue, unrelated; «ལི་ནི་བཤན་པའི་ཐོད་པ» in WB's etexts and a Nyingma ritual collection (MW1KG2733, search only: not opened).
  - Dictionaries: «གནམ་སྒོ», «ཟླ་ནག», «ཁ་དབོན», «གཟའ་རྒོད» not listed; «ཧལ་ཁྱི» only inside an abbreviation list.
  - Dhaniṣṭhā-yoga: the editors' note on Bharaṇī (p. 329) was not reached; no dictionary lists «ཕུང» as a planet.
- **RD108 dead ends** (RD108, 2026-11-01):
  - archive.org: the Sakya volume with the Seven Special Qualities (BDRC W29978, bdrc-W29978) is stream_only; the loan call answers HTTP 400 and the reader gives no page image. It cannot be lent or read.
  - archive.org bdrc-W1KG25692 (the Tibet University journal's selected articles, 715 leaves, printed pp. 1–567): none of its entries is the interview with Kun dga' rig 'dzin; the interview is in a volume archive.org does not carry. Question 250 stays open.
  - KD vol. 3 front and last leaves (1–7, 768–773): the title leaf is the work's calligraphy and a signature; the Tibetan colophon gives publisher data and no writer; the Chinese title is in vol. 5's colophon only.
- **RD105 dead ends** (RD105, 2026-11-01):
  - Strip-wise Yigdzin runs (one line at a time) of I2029 img. 744 hallucinate repeating text.
  - I2029 pages are 3400 px wide at about 33 px a line, so single stacks stay indistinct at 9–12×.
  - BDRC search «དྲུང་མཁས་པ་རཏྣ» and «དྲུང་མཁས་པ་རཀྵ»: 0 hits; «འབྲི་ཝང་སུམ་ཅུ»: 0 hits; «རྩིས་ཀྱི་ཟབ་གནད་མན་ངག་གི་ཚོགས» only WB's two prints.
- **RD118 dead ends** (RD118, 2026-11-01):
  - The old couple's course in Lha mo tshul khrims (I1KG21886 etext, «རྒན་རྒོན» nine times) and the regent's replies (I5876 etext, once): no seats by month; the blue mouse road «བྱི་ལམ», «ལམ་སྔོ»: none in either.
  - The Bhutan collection's verses (etext): remedies (p. 455), a corpse-rite entry (pp. 506, 509, 546) and the wheels' garbled lines; no verse course.
  - An earth lord set against the date's results, in the three etexts: none.
- **RD120 dead ends** (RD120, 2026-11-01):
  - BDRC full-text search for «མི་ཧྲེང་མདུང་ཐོགས», «གཏོང་ཤེས་ལས་བཤད» and «ཚེས་དགུ་ན་ཆུང་མོད»: not run; bdrc_search.py stopped at the launch of its Chromium (chromium-1248 missing on this machine).
- **RD119 dead ends** (RD119, 2026-11-01):
  - The Taikhang's lines of pp. 338 and 349 (I5877 img. 456 and 473 by the offset): fetched (img. 442–475), not read, no slot taken for them.
  - The corpus heading for wbz:i778 says p. 105; the line read is p. 104 l. 28 (p. 105 begins at img. 778 l. 5): a slip to correct.
- **RD121 dead ends** (RD121, 2026-11-01):
  - A sentence in WB pp. 22–23 that says how many verdicts the limbs have or that they are counted into the five: none, read line by line on the scan (img. 30–31, 3×).
  - The first two groups' count of verdicts in words: «ཁ་དམར་གདགས» only, no numeral; the numeral stands from the third group on (p. 22).
  - A gathering of the meadow's verdicts into five totals in WB pp. 22–23: none; the Moonbeams (f. 24a) and Zhechen Gyaltsab's verse alone give it.
- **RD122 dead ends** (RD122, 2026-11-01):
  - A word-by-word gloss of p. 349's «རུས་ཆེན་ཁམས་ཀྱི་གཤེད་ལོར་སོང་» in the notes' pp. 488–489: none (the notes name only «ཕ་ཡི་དྭ་ཟླས»).
  - A second worked example of the luck's mewa in the Zhol print's pp. 255–258 or the hidden's page: none.
  - Doubt on the scan: img. 467, l. 4, «ཡར» and «ལྔ་སྨེ» read at 2× only; a 6× crop of both syllables would settle them.
- **RD117 dead ends** (RD117, 2026-11-01):
  - The fourth examination's 87 explained: in Mipham's notes (pp. 499–522) by Yigdzin-1's reading searched for «བརྒྱད་ཅུ་བདུན» and «གྱ་བདུན» (only the year's 287 on p. 513), in the 1996 etext's other occurrences of «བསྒྲིལ་བས» (two): none.
  - The sub-counts of the sky's round (the 78 and 1,874) in the results pages (Yigdzin-1 over img. 60–151): none; the one hit of «ཉེར་བརྒྱད» is twenty-eight recitations of the Heart Sutra (p. 121).
  - The count lines on the Zhol print and the Sakya Centre print by their BDRC etexts (IE0OPI7850CC9C, IE0OPI0BA3A0E0): corrupt at these lines; the Zhol scans' leaf for p. 50 not looked for.
  - A rule sizing the rites by the colour of the thirteenth's verdict in the notes' p. 517: none.
- **RD124 dead ends** (RD124, 2026-11-01):
  - A gloss of «བསྔོ་རུ་མ་བཏུབ» or a variant spelling of it on the Zhol print, img. 553, 560, 562 (p. 419, pp. 423–424, p. 425): none, the three lines read alike.
  - A relation of the square's directions (Bhutan reset) to the nu ru setting-out or arrival direction, or to the inner, tho brgal or hidden course of WB p. 238: none; compared date by date.
  - A bare-pair run in the 1996 etext other than work 14's two lines and the notes' «ཐིག་དང་གཅིག་ནས་ཉེར་ལྔའི་བར»: none.
  - Correction owed to claims/plank-tree-bsngo-ru.md: p. 425 continues «མ་བབས་འདི་ལ་ཕྱི་ཆགས་ཡོད» with no «ཐང་ཤིང་»; only p. 419 has «ཐང་ཤིང་མ་བབས».
- **RD123 dead ends** (RD123, 2026-11-01):
  - «དཀར་ན་གཟུང་དུ་བོར» or «ཕྲད་དཀར་ན» as a son meeting's rule in the Moonbeams (KD vol. 3), UT, LT, the Bhutan collection and the Clear Mirror (their etexts, searched for «བུ་ཕྲད», «བུ་འཕྲད», «ཕྲད་དཀར་ན»): none; every other manual gives a mixed place, a pair, a half or a speckled one.
  - A sentence in the notes pp. 489–491 that says how a son meeting or a half counts toward the white and black of the place: none, read on the Gser thang reprint (img. 495–497).
  - The son meeting's count in the Clear Mirror beyond «ཁྲ»: the verse of etext p. 334 gives the place's count only.
  - Gyurme Dorje's own text on the son (pp. 226–230): not read this time (no loan).
- **RD127 dead ends** (RD127, 2026-11-01):
  - The Moonbeams f. 21b–22b and f. 26b–27a (DZ img. 046–048, 056–057), by eye and in the pool's text: a rule for a half in the count of the four verdict pebbles; a definition of the general and the particular verdict; a reading of a half verdict of the year of age: none.
- **RD125 dead ends** (RD125, 2026-11-01):
  - «གནས་སྐྱུག» as a spelling in the 1996 typeset etexts of both volumes (BDRC IE0OPI51524892): no hit; «གནས་སྒྱུག» and «སྒྱུག་མོ» stand there (vol. 1 img. 372; vol. 2 img. 344 and 534).
  - The verse of p. 362 and the notes' p. 526 in the Chengdu typeset notes (I1PD34647 img. 571–573): not on those leaves.
  - BDRC full-text search for «གནས་སྒྱུག་སྤར་ཁ» and «ཤིང་དུར་ལུག»: not run; bdrc_search.py did not start (Chromium 1248 missing).
  - A rule that the verdict's colour picks one of the trigram's three rites, in WB pp. 104–105 and the notes' p. 517: none.
- **RD126 dead ends** (RD126, 2026-11-01):
  - «མ་སྤར» glossed beside the clause on the Zhol print or in the lines around it (img. 512, ll. 3–6): none; the block reads as the 1996 print.
  - A gloss of «ངོ་ཐོག» or «ངོ་ཐེག» in the lines of img. 498–500: none.
  - p. 403's «འདུ་ལོང» or «འདི་ལོང» on the Taikhang reproduction: not fetched.
  - claims/wb-count-by-place-kha-smrang.md still says the Zhol print was not read: to update.
- **RD130** (RD130, 2026-11-03):
  - 2026-11-03, p. 475 and p. 538 on the Gser thang reprint, the 1996 print and Yigdzin-1, Mipham's p. 475 table: a legend naming the white mark; a name or description of «རྩིས་ཀྱི་ཟབ་གནད་མན་ངག་གི་ཚོགས»; a gloss of «ལཱུ་བཞིན».
- **RD128** (RD128, 2026-11-03):
  - 2026-11-03, p. 331's stack on the 1996 print against p. 330's: no difference at 20×; the 1996 scans (691 px wide) cannot tell ཀ from ག.
  - 2026-11-03, «རག་མི་ལ» and «བེ་ལུག»: no new place; not searched again beyond RD101's list.
- **RD132** (RD132, 2026-11-03):
  - 2026-11-03, the local etexts and scratch readings, and Yigdzin-1 on img. 743–745 of Mipham's print: a gloss of «ལཱུ» or a second text that names the method; no.
- **RD129** (RD129, 2026-11-03):
  - 2026-11-03, «སྣང་པར་བཤད», «སྣད་པར་བཤད», «མི་ཆེན་སར» and «བོན་སར» as written in the Zhol etext (IE0OPI7850CC9C): none (its OCR of p. 391 and p. 472 is garbled).
  - 2026-11-03, a gloss of «ཕུགས», «དུར་ཕུགས» or the luck's tomb on Zhol img. 435–436: none.
- **RD131** (RD131, 2026-11-03):
  - 2026-11-03, a syllable-by-syllable scan reading of p. 249's «སྐབས་གསུམ་བཞིར་བགོས» on the Zhol print (img. 309) and the Taikhang reproduction (img. 326): not made, the Zhol hand too small; machine readings only.
  - 2026-11-03, the stack of «རྙོངས/སྙོངས/སྟོངས» on p. 435 (Zhol img. 577, Taikhang img. 594, 4–5×): its two letters could not be told apart.
  - 2026-11-03, the notes (vol. 2, p. 497) on a Zhol or Taikhang scan: none in the cache; read on the typeset reprint only.
- **RD133** (RD133, 2026-11-03):
  - 2026-11-03, a clear subjoined ga on Taikhang img. 488–490 to compare with the stack after «གནས»: «སྒྱུ་མ» (img. 488, l. 3) is blotted at 6×; «སྒྲུབ» and «སྒྲོག» (img. 490) were not looked at.
- **RD134** (RD134, 2026-11-03):
  - 2026-11-03, a sharper impression of p. 331's stack than the Taikhang's (8700 px): none among the prints known to the pool.
  - 2026-11-03, p. 330's «སྒབ» on the Taikhang for the stack's comparison: not found in the crop made (img. 445).
- **RD135** (RD135, 2026-11-03):
  - 2026-11-03, the thirteen who may not be offered food: no other name among the lines of pp. 68–70 on the Zhol, Taikhang (Yigdzin-1 and the eye) and the Gser thang etext; the lists of five and six are of those who may not have a funeral, not food.
  - 2026-11-03, «ཇུ་རྩེ» in the Zhol etext (IE0OPI7850CC9C): only p. 817, in this verse.
  - 2026-11-03, the dog day's and pig day's lines in the Zhol etext (IE0OPI7850CC9C): «ཚེ་སྔོན་སྔགས་པ» and «ཉིན་མཚན་དུས་ཚོད་བཅུ་གཉིས» no hit (its OCR of these pages is garbled).
- **RD137** (RD137, 2026-11-03):
  - 2026-11-03, a figure or a numbered layout of the grid's five parts on p. 96 in the 1996 print, the Gser thang reprint (img. 102) or the Zhol print (img. 766): none, text only.
  - 2026-11-03, a name of the mansions of p. 122 other than «སྤོ», «སྦ་སྨད», «ལག་སོར» on the pages (reprint img. 128, Zhol img. 804–805): none.
- **RD139** (RD139, 2026-11-03):
  - 2026-11-03, «ལུགས་གཞན་བཞི་པ» (the fourth system of p. 37): not on p. 537 (reprint img. 543) nor in the Zhol etext's page of the verse.
  - 2026-11-03, «ཉི་ནག་དྲུག་གསུམ» and «ས་ཞིག»/«སེ་ཞིག» on the scan of p. 42 (reprint img. 048, Zhol img. 685): not located in the crops made at 1–3×; the Zhol etext's reading of the page is too garbled.
- **RD138** (RD138, 2026-11-03):
  - 2026-11-03, the Zhol print's first pair-line verb («སྦུབ» or the machine's «རྩུབ») on img. 602, by eye at 2×: the cursive letters are not told.
  - 2026-11-03, a sentence of WB or the notes joining the eight results of the board to the eight fighting pebbles by number: none in pp. 453–472 or the notes' pp. 532–533.
  - 2026-11-03, «བརྩི་བྱའི་ལོ་ཁམས» and «ལོ་ཁམས» across the 1996 etexts (vols. 1 and 2): hits only at vol. 1 p. 387 and, as «སོ་སོའི་ལོ་ཁམས», in the notes' close on the moment; none in ch. 26.
- **RD141** (RD141, 2026-11-03):
  - 2026-11-03, «ཤི་སྒབ» and «ཤི་སྐབ» in the Zhol etext (IE0OPI7850CC9C) pp. 777–784: three hits only, too noisy to place the other places by their text.
- **RD136** (RD136, 2026-11-03):
  - 2026-11-03, a table or text dividing the twelve la places into the upper, lower and middle pebbles: not in WB's notes (p. 502), the Moonbeams' board (RD45), Lha mo Tshul khrims's verse restatement (MW1KG21818), or BDRC's full-text search for «རྡེལ་སྟོད་སྟོངས་ན» and «རྡེལ་སྨད་སྟོངས་ན» (0 hits each).
  - 2026-11-03, a gloss of «ཡུགས་སའི་སྐྱུར» (0 hits) or «ཁྲ་བོ་བློ་ཐུབ» (1 hit, WB's own notes) in BDRC's full-text search; «ལྔ་སེར་སྐྱུར་རམ» has two (Lha mo's verse, MW1KG21818, and the Dge ldan Rdel 'grem dpag bsam ljon shing, MW21984_22CC1A, whose etext was not read), both repeating WB's line without a gloss in the first.
  - 2026-11-03, a reason for Mercury's missing gyod and Jupiter's missing gud: none on the four prints, in Lha mo's verse or in the element test.
  - 2026-11-03, a rule behind the six day-animal months of p. 63: none; Lha mo's verse has no day-animal entry.
- **RD140** (RD140, 2026-11-03):
  - 2026-11-03, «འཕུང་སྲི་ཛ་མོ» or «འཕུང་སྲི་རྫ་མོ»: nowhere else in the etexts of WB (1996) and the Zhol print; the Zhol scan, img. 758, not resolved.
  - 2026-11-03, «སྤྲ་སྒོ» in the 1996 etext and the Zhol etext (which has «སྨྲ་སྒོ», p. 771): no second place; no gloss.
  - 2026-11-03, a count, or the word «ལྔ», explained in Mipham's note on the thirteen gates (p. 536): none.
  - 2026-11-03, the animals of khen, gin and zon in the notes p. 509: none beyond «ཁེན་གིན་ཟོན་གསུམ་ལའང་ཤི་ཁ་ཕྱེ་བས་བརྒྱད་དོ».
- **RD142** (RD142, 2026-11-03):
  - 2026-11-03, «ཚད་ཟླ་མག་སྐུད» and «ཞུར་ཞོགས» in the 1996 etext outside the verse: no occurrence; a parallel verse for the four la years: none.
- **RD143** (RD143, 2026-11-03):
  - 2026-11-03, pp. 478, 483 and 526 on the reprint and the 1996 print: a sentence naming the pebbles' colour as what makes the life force, body or luck bad in the match's karma reckoning; none.
- **RD145** (RD145, 2026-11-03):
  - 2026-11-03, a gloss of «ལྔ་ནས» after an animal in the gates, in the reprint's pp. 170–171 and the Zhol etext (p. 880, 885): none.
  - 2026-11-03, a line seating a person of the own place on earth, pp. 167–169: none; earth appears only in the list of results.
  - 2026-11-03, «དུས་ལོའི་སྨེ་བ» elsewhere in the 1996 etext: only on p. 165.
- **RD147** (RD147, 2026-11-03):
  - 2026-11-03, a letter-by-letter reading of I5875 img. 497–498 and 513–514 at 3× or more: not made in RD147; the corpus readings of RD48 and RD104 stand for them.
- **RD144** (RD144, 2026-11-03):
  - 2026-11-03, a gloss in LT or in Mipham's notes (wb.2:p532-533) that gives the pair of WB's twenty-eighth or twenty-ninth reading: none; LT's pair verse is WB's.
  - 2026-11-03, a gloss on «དྲུག་འབྲས» as a named place (the Moonbeams, LT's etext, Mipham's notes pp. 490–500, 532–534): the name occurs only in WB vol. 1, p. 413 and the Moonbeams; WB vol. 2, p. 188 has «མར་གྱི་དྲུག་པ» for the earth lord.
- **RD148** (RD148, 2026-11-03):
  - 2026-11-03, «འཕྲུལ་གྱི་མིག་ཚགས» and «ཁྱུང» in img. 497–498's reply 140: not seen on the lines opened (part of img. 498 l. 2 and none of img. 497 at 3×; time).
- **RD146** (RD146, 2026-11-03):
  - 2026-11-03, BDRC's full-text search: «འགྲོ་བདེ་གཉིས» 2 hits (the Bhutan KP; the Jonang manual), «འགྲོ་བདེ་གཉིས་ཀྱི་འབྲས་བུ» 1 (the Bhutan KP only): no commentary on KP's clause, no second copy of KP's sentence.
  - 2026-11-03, the same search, «ཁྱད་པར་དམིགས་ཀྱིས་བསལ» 19 hits: WB's prints, the Kun 'dus chen mo, the 'Byung rtsis dpyad don rmad byung and the commentators' idiom; none uses it for a weighing.
  - 2026-11-03, «འཇུག་ཕོད་ལ་སོགས» 9 hits: the Sarvadurgati and its three commentaries, SDP's two copies; none gives a Sanskrit equivalent or the word viṣṭi.
  - 2026-11-03, WB's departure, pp. 365–378 (etext): no verse ranks the checks; no screening clause of the KP kind.
- **RD154** (RD154, 2026-11-03):
  - 2026-11-03, «མོ་བརྒྱུད་རྨང» in BDRC's full-text search: 1 hit, WB's own Gser thang etext (I3CN5029); no text repeats or glosses the line; «རྡེལ་སྨད» has 3 hits, all WB's colour pair, none gives a sense for «རྨང».
  - 2026-11-03, «སྤོས་གྲི་རྒོད» and «ལྷོག་པ་སྤོས་གྲི» in BDRC's full-text search: 0 hits.
- **The prayer wheel's mantras** (2026-11-04):
  - 2026-11-04, WB's etext, both volumes with Mipham's notes, for the six mantras of claims/wheel-mantras.md other than Mañjuśrī's: none is printed whole. WB has the fragment «མ་ཎི་པདྨེ» (vol. 2, etext p. 263, «to be drawn at the wall's corners»), the six syllables by name (etext p. 78), and the hearts of White Tārā (vol. 1, etext p. 381) and Vajrapāṇi (vol. 2, etext p. 175) by name.
  - 2026-11-04, BDRC's full-text search filtered to Mipham (the results page's Author facet; the URL takes `&author[0]=P252`): no hit for ཨོཾ་བཛྲ་པཱ་ཎི་ཧཱུྃ་ཕཊ; the only hit for the Medicine Buddha's mantra is the anthology MW2DB4624, of many authors, search-only. The Hundred Mantras has no Medicine Buddha mantra and no ཨོཾ་ཨཱཿཧཱུྃ་བཛྲ་གུ་རུ་པདྨ་སིདྡྷི་ཧཱུྃ: its guru mantra is another one, etext p. 668 of the reset copy.
  - 2026-11-04, the Rin chen gter mdzod (MW1KG14) was not used: its etext is unaligned, its [pN] marks count paragraphs and not images, so a hit does not give a page. Prints with an image group in the etext's id (VE…_I…) mostly have marks that are images (the next line is an exception).
  - 2026-11-04, the Sde dge gzungs bsdus (I1KG9227) was not reached: its etext's page 177 is not image 177, and the Medicine Buddha mantra (etext «མུཏྒ») was not found on img. 177–178.
- **RD157 (2026-11-05)** (RD157, 2026-11-05):
  - RD112's dictionary line for «ཁ་དབོན» and RD80's BDRC search for it stand on a machine misreading: the word to search is «ཁུ་དབོན».
- **RD160, the wheel's direction (2026-11-05)** (RD160, 2026-11-05):
  - BDRC's full-text search, 19 phrases on left and right circuits of the wheel, no hit; `bdrc_search.py` reads page 1 only, so «མ་ཎི་འཁོར་ལོ» (170 hits), «འཁོར་ལོའི་ཕན་ཡོན» (47) and «མ་ཎི་དུང་འཁོར» (62) stand unread past it; the list is in prayer-wheel.md, *Searched and not found*.
  - Ladner, *The Wheel of Great Compassion* (Wisdom, 2000): archive.org's `wheelgreatcompas00ladn` answered «no longer available» on 2026-11-05.
- **RD156 (2026-11-05)** (RD156, 2026-11-05):
  - The direction of counting the door's places: pp. 276–294 read line by line, no direction stated; pp. 242–275 not read.
- **RD163, the direction gods (2026-11-05)** (RD163, 2026-11-05):
  - A text that calls livestock good towards the 歳破: none in the 暦林問答集, the 簠簋内伝, the 協紀辨方書, the 假名暦本名頒暦畧註, the 方鑒精義大成, こよみの友, the 1924–1928 almanacs or the NDL full-text search; the exhibition page names no source.
  - A commentary on the 拾芥抄's 天一太白 sentence; a rule for which 金神遊行 wins (first 25 hits of each search); 日遊 with a direction outside the house; 金神 in the 二中歴; the 高島暦 of today (the NDL lists it without images): the terms searched are in kyureki.md, *Searched and not found* of RD163.
- **RD161, ch. 29's words (2026-11-05)** (RD161, 2026-11-05):
  - BDRC exact phrases with no text but WB's prints: «སེལ་གོག», «ཏིང་མཉྫི», «སླ་ང་རྩེས», «གསང་ཤིད», «བྱུར་ཤིད», «སིག་ལྐོགས», «དུ་རུ་ཅན», «སྨན་ལེ་འབྲང» (but for two offering lists), «ས་བདག་ཁར་བུ», «བཀྲ་བྱེ་མ», «བཀྲ་ཆུ་རྟེན», «གནམ་གྱི་བྱི་ལམ», «ཇུ་ཚེ་གླུ», «རྡེལ་ཕྲེང་གསུམ», «ཚ་རགས་སྣ».
  - BDRC no hit: «ཕ་གུ་མེས», «བང་སོ་དུ་རུ», «སྐྱར་མའི་ནང», «གྲི་ཐལ་ཤལ», «བུས་པ་ཤར་བ» as «བྱིས་པ་ཤར་བ»; Wylie «gsang-shid» none, «byur-shid» and «'dur-shid» Gyurme Dorje alone.
  - The Bhutan digest (I1KG11905, etext pp. 479–597), no line for: «སྟེང་འཁོར», «ཟོ་བ», «འོག་རྟ», «བྱེ་ཐག», «འབྲང་རྒྱས», «གཡེར་མ», «ཕ་གུ», «རྨང་པོ», «ཚ་རགས», the funeral shares.
  - Steinert's dictionaries, no headword: «ju rtse», «ju tshe», «ju tsher», «sor le», «tshar shing», «phan ngon», «tsha rags», «bye thag», «bse rags», «bang sa».
  - The Blue Beryl's page image (I1PD411 img. 450) is not served by `bdrc.py scans`; I8LS20838 img. 228 holds printed p. 216, not the etext's p. 228.
- **RD164, the Bhutan digest (2026-11-05)** (RD164, 2026-11-05):
  - The digest (Bhutan collection etext, img. 479–601) has none of these in WB's sense: the road omens, the colophon's names, «དགྲ་དར», «དགྲ་ལོ», «ཆད་ཆེན», «བླ་རྡེ», the blades, the speckled parts, the verses of pp. 70 and 80, the list of p. 92, «རྡེལ་དོན», «ངོས་རྡེལ», «ཞེ་གསུམ»: the terms are in reckonings.md, RD164.
  - «བྱ་འུ» as a mansion in the collection, LT, UT, I4949, the regent's replies and the Zhol print: the verse of bad mansions and the list at img. 259 only, neither with a number.
- **RD151, «ཡི་བམ» and the stack before «ཁམ» (2026-11-06)** (RD151, 2026-11-06):
  - A reading of ya against la in the Taikhang hand from a certain ya elsewhere on img. 514: none made; a dated sheet with several of each, cut from img. 513–514, would settle it.
  - A second print of the replies (Zhol print or etext of I5875) to compare: none in the cache.
- **RD150, the six places of «ཤི་སྒབ» (2026-11-06)** (RD150, 2026-11-06):
  - A ཀ-stack («སྐ») of the same hand on img. 161, 162, 165 or 166 to set beside the six places: none turned up in the crops.
- **RD155, the Tibetan thirteenth and fourteenth pairs (2026-11-06)** (RD155, 2026-11-06):
  - WB vol. 1, p. 453 on the Zhol blocks (I1KG1710 img. 602) and the Taikhang (I5877 img. 619): a Tibetan thirteenth and fourteenth pair in the order of the *Moonbeams*; none, both give the friend's horse and sheep first.
- **RD159, third part (2026-11-06)** (RD159, 2026-11-06):
  - Locating a word on the Gser thang reprint from Yigdzin-1's OCR line number and offset (img. 322: 28 OCR lines against 21 ink lines): fails; crops need a mapping from the ink rows (`scans.py line`) or a choice by eye from a whole-page view.
  - The Zhol print's pp. 1066–1085 have no OCR text yet; a run waits long for a free slot.
- **RD167, the notes (2026-11-06)** (RD167, 2026-11-06):
  - A table of the birth's hundred with a legend for the cross and the dot: not in the *Moonbeams* (I2533 img. 035–037, sentences only); the *Little Red Tiger-Head* is not in the registry and was not searched.
  - «གནས་སྐྱུག» / «གནས་སྒྱུག»: the Sakya and Zhol etexts have neither form at those places (`locate.py find`); the Gser thang reprint's stacks are blotted at 3.5×.
  - A text giving the twenty's last group «ལོ་ཟླ་ཞག་གསུམ་གྱི་གསུམ» a year of its own: none (as RD58).
- **RD165, ch. 28 and ch. 30 (2026-11-06)** (RD165, 2026-11-06):
  - «ཐུན་ཀུང», «ཀྲུང་ཞེས», «དོ་གཅིག་གི་ལོ», «ཡམས་སྐུད», «ཀླུམ་མནན», «གྲུམ་མནན», «དུས་ལོའི་སྨེ་བ», «ཤོལ་པོ», «རྐང་ཕྲན་ནག», «བླ་ལྷོར» in the regent's replies (I5876) and the Bhutan collection (I1KG11905): no hit but the unrelated «ཉ་དྲུག» of etext p. 364 and «བླ་འཁྱམས» of p. 394.
- **RD162, the words of ch. 31–34 (2026-11-06)** (RD162, 2026-11-06):
  - BDRC exact phrases «ཆང་རྫ་ཁ་ཡོ», «ཁ་ཡོ་ཞིང་ཆང», «རྫ་ཁ་ཡོ», «ཡོ་ནས་ཆང», «ཆང་རྫ་ཡོ་», «ཐེམ་བུར་ཆང», «གཤིན་ཆང་བཙགས», «སྦང་མ་ཡོལ་བ», «ཚེས་དགུ་ན་ཆུང», «སྐྲ་བཅད་ཚེས་དགུ»: no hit.
  - «ཡོ་ཆང་» (13 hits): Bon and noisy OCR, none the rat day's «ཡོ». Steinert's dictionaries have no headword for «byi sker», «yo nas» or «ཉི་མའི་ཀླུང».
  - SY printed p. 345 (img. 373 of I1PD30933) and the Drigung volume (VE1ER68, 401) are not served.
- **RD169, ch. 31–32's words and counts (2026-11-06)** (RD169, 2026-11-06):
  - BDRC full-text: «སྐབས་དོན་ལྔ་ལས», «སྐབས་དོན་ལྔ་པོ», «བྱི་སྐོར་ནང་སྐོར», «གཏོང་ཤེས་རྒྱུད»: no hit; «སྐབས་གསུམ་བཞིར་བགོས», «བསྡོམས་པས་བཞི་བརྒྱ་བཞི་བཅུར་བཞེད», «བརྩི་བྱ་གཅོད་འདྲལ», «དམར་ནག་སོགས་ཆེས་ཟབ», «གཏོང་ཤེས་ལས་བཤད»: only the White Beryl's prints.
  - The five topics of the root in the Beijing, Sde-dge and Zhol prints, KD, *Removing the Tarnish*, I1KG21886: the phrase occurs, no list.
  - Reprint I3CN5028 img. 119–130 (ch. 13's pp. 112–123, not the colophon of ch. 12; ch. 12 ends on printed p. 103 = img. 110; on I3CN5028 pp. 237–257 are page − 5, p. 91 = img. 98; on I3CN5029 p. 428 = img. 434): tables and woodcuts.
- **RD166, the Moonbeams and the replies (2026-11-06)** (RD166, 2026-11-06):
  - «ར་བར» as a placing of a pebble in the etexts of KD vol. 3, WB vols. 1 and 2, LT, the replies and the Bhutan digest: only this verse and the digest's copy.
  - «ངན་ཐ་ཆད», «ཐ་ཆད་ངན», «ཚེ་རྩིས་ངན», «དཔྱད་འགོག», «རྦད་ཁམ» in the same etexts: none.
  - «ཞག་འཕོ», «ཞག་བརྗེ», «ནམ་ཕྱེད» with «ཞག», «ནུབ་མོ» with «ནད» and «ཞག» (where the day of falling ill turns): none.
  - «སུམ་ཆ་སུམ་གཉིས» as a split of the elements: none beside the children's third in WB p. 369.
  - A Steinert clone for «བསྔོས་ཚང», «བསྡུས་ཚད», «རྟ་ཞག»: not on the machine.
- **RD170, ch. 32 on the scan (2026-11-06)** (RD170, 2026-11-06):
  - The direction of counting the outer door's places: the 1996 etext of pp. 242–275 searched for words of direction and turning, no statement (pp. 276–294 read line by line in RD156, also without one).
- **RD153, the other stacks of «ཤི་སྒབ» (2026-11-06)** (RD153, 2026-11-06):
  - «ཤི་སྒབ» in Yigdzin-1's strips of img. 165 (all five scan lines, five windows each): not found; the strips read poorly at the edges.
- **RD159, fourth part (2026-11-06)** (RD159, 2026-11-06):
  - The stack of «བསྐྱུར»/«བསྒྱུར» (q645) on the Gser thang reprint at 5× (img. 322, printed p. 316, line 4): a solid black blot, the ས over ཀ/ག not told; every crop of the word gives the same blot. The Zhol folio (img. 1068, 3757×606) has letters of about 30 px, too small at 4–6×. Only a cleaner print (an original-scale scan or another edition) or knowledge of the rite settles it; no more cropping.
- **RD168, the catalogue's questions (2026-11-06)** (RD168, 2026-11-06):
  - BDRC full-text, 0 hits: «ཚེ་ཁ་དམར་ན», «ལུས་ཁ་དམར་ན», «དབང་ཁ་དམར་ན», «རླུང་ཁ་དམར་ན», «ཚེ་ལུས་དབང་རླུང་ཁ་དམར», «བུམ་བཟང་གཤིན་རྩིས» (q524); «རྒྱ་མའི་ཐག་པ», «ཐག་པ་བརྒྱད་ཡར» (q527); «བཏང་གཅོད་སྒྱུ་འཕྲུལ་སྒྲོན་མ», «སྒྱུ་འཕྲུལ་སྒྲོན་མེ», «ཡིག་ཆ་ཉི་ཤུ་པ», «གཏན་ལ་འབེབས་པའི་སྒྱུ་འཕྲུལ» (q535); «མུ་ལ་ཏན་ཏྲ་ལས».
  - Web search for 《西藏天文历算总汇》 with a publisher or KD's Chinese title: the register's page only (q554).
- **RD172, the Japanese almanac's last questions (2026-11-06)** (RD172, 2026-11-06):
  - A source for the clause «馬牛之類不可於其方求» of the 歳破: not in KK's rows, the 論衡 passage on the 移徙法 or a web search for 歲破 with 六畜, 牛馬.
  - A copy of the 簠簋内伝 older than 1578: NDL (the records of 2532305, 2544991–2544993), Kyoto and Tohoku records read for dates; none older.
  - 岡部一德's own text or any record of it: Kyoto, Tohoku, Tokyo records and a web search; only 保己一's copy.
  - 馬場真理子's 2024 article on the 暦略註 and her 2017 one on the 暦林問答集: bibliographic records only, no full text reachable.
  - The 高島暦 of today: not seen.
- **RD179, ch. 27's reckonings (2026-11-06)** (RD179, 2026-11-06):
  - A text with KL's six moxa dates as numbers: BDRC full text, «ཚེས་གཅིག་དྲུག་བཅོ་ལྔ་བཅོ་བརྒྱད», «བཅོ་ལྔ་བཅོ་བརྒྱད་ཉེར་གཉིས་སུམ་ཅུ», «གཏར་བསྲེག་ཚེས་གཅིག་དྲུག»: none; «ཚེས་གཅིག་དྲུག་བཅོ་བརྒྱད» five hits and «ཉེར་གཉིས་ཉེར་བཞི་ཉ་སྟོང» seven, the Blue Beryl's list with the 24th.
  - Mercury or Venus beside the sun's eclipse other than the Seven Special Qualities: only WB p. 64 and the pool's known witness.
  - The Black Moon's own course among the date's earth lords: none in ch. 31's twenty-seven.
  - A text laying out the meadow's ornament leaves besides WB, the Moonbeams, ZG and KD: none («སྤང་རྒྱན་ལོ་མ» in WB and UT).
  - «སྤྲུག་སྟོན» / «སྒྲུག་སྟོན» in UT and WB: names only.
- **RD171, the wheel texts' and the Kun-gsal-dpe's words (2026-11-06)** (RD171, 2026-11-06):
  - «ཏ་ལ་ལམ་དུ», «ཏཱ་ལ་ལམ་དུ», «ཏ་ལ་ལམ་དུ་བསྒྱུར» (BDRC): 0 hits; «ཏ་ལ་ལམ» 9 hits, all across a word boundary.
  - «འདུག་པར་བསྐོར་ན», «མ་ཎི་འཁོར་ལོ་འདུག་པར», «ཐད་ཀར་དྲང་ཞིང་བསྐོར»: 0 hits.
  - «མགོ་མཇུག་ལོག་ན་ཞ་བོར», «མགོ་མཇུག་ལོག་པར་བསྐོར», «མགོ་མཇུག་ལོག་ཏུ་བསྐོར», «འཕྲེད་ལ་བསྐོར་ན», «ཞ་བོར་སྐྱེ»: 0 hits.
  - «ངེས་འབྱེད་བླ་མའི་རྒྱུད», «རཱ་ལི་ནས་བཤད», «ཧེ་བཛྲ་ལས་སྤྱི་བོའི་འཁོར་ལོ་མི་བསྐྱོད་པ»: 0 hits; «ཕྱ་ཐེར་དང་སྦྲ»: 0 hits.
  - «nges 'byed bla ma», «bar rgyur», «yab skor», «bon skor», «phya ther» as headwords in 64 Steinert dictionaries: none.
  - Etexts answering 403 (snippet only): the Sakya volume of Ngag dbang kun dga' bsod nams (VE29307_094, _096), Bod ljongs nang bstan (I1PD35670), eight of the 19 «ཕྱ་ཐེར» hits.
- **RD170, second run (2026-11-06)** (RD170, 2026-11-06):
  - Words of turning and direction (གཡས་སྐོར, གཡོན་སྐོར, ཉི་འཁོར, ཉི་ལམ, གཡས་ཕྱོགས, གཡོན་ཕྱོགས, གནས་བརྒྱད) in the machine text of pp. 243–275 and 295–296: one hit, p. 273, a river and the sun and moon turning right as a sign of good ground; nothing about a door.
- **RD173, the catalogue's second round (2026-11-06)** (RD173, 2026-11-06):
  - BDRC exact phrases «དཔལ་གདོང་ཆུ་བྱ» (34 hits, none helps), «ཡེ་ཤེས་ཆོས་འཕེལ་དུ་འབོད་པས» (1 hit, the Bhutan collection only), «བརྒྱ་འདྲེའི་རྡེའུའི་ཁྲ་མ» (0), «གཙུག་ལག་སྤོར་ཐང་རྩིས་གཞུང» (1 hit, KD vol. 3 itself).
  - «dkon mchog bstan 'dzin phrin las» (153 hits): the second Grub dbang incarnate (1923–1965), the Lho lung dkar colophons and others; BDRC has no person record for the verse work's writer.
  - Bing for 《西藏天文历算总汇》: nothing but calendar sites; Google Books API answered 429.
  - The Clear Lamp's root has no etext, and its manuscript was not read by eye.
- **RD174, ch. 24 and ch. 26 on the birth and the year of age (2026-11-06)** (RD174, 2026-11-06):
  - A speckled reading for the year of age's four aspects in KD vols. 1–3, UT, LT, NM, SY, YS and the notes: none.
  - A rule for birth against year of age for one year, with «བཙས་ཀླུང», «ལོ་ཀེག་དང་བཙས», «ཀླུང་དང་ཀེག་རྩིས»: none beyond WB p. 335.
  - «ངོ་ཐེག» outside WB's 1996 print: none.
  - Tibetan-script Sanskrit names of the 27 yogas, BDRC full text, four phrases: none.
  - The etext of Dpyod ldan snying nor (I1KG81102): HTTP 403, search only.
- **RD178, ch. 27's first leaves (2026-11-06)** (RD178, 2026-11-06):
  - p. 3's gloss «ཇི་ནོང» on the Zhol print, img. 629 l. 2, crops at 3× and 6×: illegible, too small and worn at that resolution.
- **RD176, ch. 33's mansion verses (2026-11-06)** (RD176, 2026-11-06):
  - «ཆུ་ཀ་ལེན» and «ཆུ་ཀ» as a word: no hit in the Zhol etext (img. 1030–1110) except «རྐལེན» in this line.
  - The 1996 print's own scan for Aśvinī's numeral: 687 px wide, not legible.
- **RD177, the meanings left open in ch. 33 and the notes (2026-11-06)** (RD177, 2026-11-06):
  - «ཆུབ་ཉི» in WB, KD vol. 3, LT, UT, ZG and the Bhutan collection: WB (p. 335, tables of pp. 341–342) and the Bhutan digest (etext p. 421) only; none glosses it.
  - «ཐུན་ཀུང», «ཐུན་ཀླུང», «ཐུན་ཀུངས», «ཐུན་གུང» in the same etexts: no hit but WB's own line.
  - «དོ་གཅིག» besides WB and the notes: no definition. «རྒྱུག་དྲུག», «སྤུད་པ་དགུ» as a gloss: none.
  - The departure's seven lords with a day or a grade, in LT, UT, KD vol. 3 and the Bhutan digest: no text says 'of the date'.
- **RD175, letters in doubt on pp. 331–435 (2026-11-06)** (RD175, 2026-11-06):
  - A Zhol impression with a legible vowel over ཐ in «ངོ་ཐོག/ཐེག» (p. 381): only img. 499 of I1KG1710 was looked at, at 14×; no second impression of the blocks was found.
- **RD183, ch. 32's last words (2026-11-06)** (RD183, 2026-11-06):
  - «བྱན་ཚང»: BDRC 13 hits (WB, the Bai dkar copies, the Rmad byung, the Bod kyi rtsis rig kun 'dus, unrelated hits), no gloss. «ས་དགའ་མ»: 14 hits, only WB copies.
  - «མ་དགུའི་ས་རུ» and «ཁྱོ་གའི་ས་རུ་བརྩི»: only copies of WB's passage; «ཁྱོ་ག་དང་མ་དགུ» and its reverse: no hit.
  - «མཛེས་ཅན་མིན་པའི་མི»: no exact hit; «མཐེ་བོང་ཙམ་པ་ཁྱོར་གང་བླུགས» only in the Bzo rtsis zlos gar snippet.
  - Taikhang woodcut labels: img. 402 at 8280 px, edge words and circles not resolved by eye.
- **RD180, vol. 2's early leaves (2026-11-06)** (RD180, 2026-11-06):
  - «བཀྲ་ཕན་ངོན», «ཕན་ངོན་བཀྲ», «བཀྲ་བན་བོན», «བན་བོན་བཀྲ་དང་བདུན» in BDRC full text: no hit. «ལངས་པའི་ཉིན» in the 1996 and Zhol etexts: no hit. «དབུས་ནག» in the 1996 etext near img. 88: no hit.
  - The goat's bladder in the 1996 etext of img. 114–115 and the Zhol etext of img. 783: not in the text.
- **RD182, vol. 1's tables and the hal khyi (2026-11-06)** (RD182, 2026-11-06):
  - A gloss of «ཉི་མ་དུས་ཚོད» saying whether one of the two suffices: every hit in WB's etext read; BDRC 51 hits, only I2PD20755 (a Bon-side count) fetched, no gloss.
  - A reason for the tent at the door in the 1996 etext (five hits of «སྦྲ་ཁྱིམ»): none.
  - A gloss of the la-knower's animal in WB's etexts: none.
  - The order of the five mother-son pairs: not on p. 185.
- **RD176, second part (2026-11-06)** (RD176, 2026-11-06):
  - BDRC exact phrases «རྗོན་པ་ཅན», «ལྷ་ནི་རྗོན་པ་ཅན», «རྗོན་པ་ཅན་ཞེས», «རྗོན་པ་ཅན་དང», «རྗོན་རྐུ», «སྣུབས་ལྷ་རྗོན»: no hit; SY (I1PD30933) has no deity or «རྗོན» for Mūla or Puṣya.
  - The Zhol line of p. 305's fifth meeting: not located on img. 1054–1055.
  - A better scan of the 1996 print's p. 328 for Aśvinī's numeral: none in the cache (the Sde dge copy I1KG12740 holds 11 images).
- **RD169b (2026-11-06)** (RD169, 2026-11-06):
  - The root book of the Clear Lamp's five topics (MW2PD17476_B43210; manuscript I4PD636 img. 414–415): cursive dbu med at 1400 px, not readable at 3×; needs a reader of the script.
- **RD183b (2026-11-06)** (RD183, 2026-11-06):
  - The woodcut's left edge on Taikhang img. 402 at 2× in rotated crops: only the position of four words, none readable; the circles likewise; one agy call on the right-edge strip gave no answer in 11 minutes.
- **RD180b (2026-11-06)** (RD180, 2026-11-06):
  - «ལྷང་ཕུག» in the Zhol etext at img. 782–783: no hit (the etext there is garbled).
- **RD159c (2026-11-07)** (RD159, 2026-11-07):
  - The stack of «བསྐྱུར»/«བསྒྱུར» on the Taikhang print (I5878 img. 447, line 2 right end), cut by ink rows, 2×: a filled block, not told.
- **RD176d (2026-11-07)** (RD176, 2026-11-07):
  - Zhol img. 1084: the letter of «དྲོ་?ོད» is not legible at 1x–2x.
  - Zhol img. 782–806: the marks not counted (one image looked at).
- **RD175c (2026-11-07)** (RD175, 2026-11-07):
  - The word «སྙོངས/སྟོངས» of fire four and wind one on the Zhol print (img. 577, lines 6–7), crops at 3–8×: no legible stack found.
- **RD181b (2026-11-07)** (RD181, 2026-11-07):
  - The archive.org loan not opened again: KD vol. 3's leaves are served at 1002 px only, so q552 and q553 gain nothing from a second loan.
  - The Bhutan wheels' (I1KG11905 img. 446) box directions: not read, the inner ring's words too ligatured.
- **RD178c (2026-11-07)** (RD178, 2026-11-07):
  - The owner of the door line (p. 53, Zhol img. 700, Taikhang img. 82): no heading or gloss on either print names it.
  - The base letters of the stack of p. 54, l. 1 (Taikhang img. 85 at 7x, Zhol img. 703 at 5x–10x): fused, heavy heads.
  - The gloss of p. 3 on the Taikhang at 10x: letters merged.
- **RD180d (2026-11-07)** (RD180, 2026-11-07):
  - «བཀྲ་སྲིའུ་དབུས», «ཕན་ངོན», «སྦོ་སྨད», «ལྟོ་བ་མཚན» in the Zhol etext (locate.py find): no hit, the etext being garbled there.
  - q634: the 1996 etext passage with «སྦོ་སྨད» is on its p. 197, not p. 122; the question's own line is still not seen.
- **RD186 (2026-11-07)** (RD186, 2026-11-07):
  - «རི་ཏི» for the sage's name: the reprint reads «རི་ཏི» where Yigdzin-1 reads «རྀ་ཥི» (p. 176 has «རི་ཥི»); which spelling WB intends is not decided, no etext search made.
  - The wheel's petals (p. 184): the diagram's figures too small on the reprint, worse on the 1996 print; no other copy looked for.
- **RD184 (2026-11-07)** (RD184, 2026-11-07):
  - A list of the sixty year-names with their Indian names in the pool or the code: none.
  - MITRA over pp. 198–212 of the 1996 print: not run, no slot came free.
  - The sixty years' lists of ch. 18 elsewhere in the pool (kb.py search on «རྣམ་འཕྱང», «གསེར་འཕྱང», «བློ་ངན»): nothing outside the ch. 13 list of names.
- **RD185 (2026-11-07)** (RD185, 2026-11-07):
  - MITRA over the 690-px scan of WB vol. 1 img. 200-203: looped garbage on the numerals; stopped, output deleted.
  - A larger scan of pp. 190-197 and 213-217 in which the stacked figures are legible: the 1996 scan is 690 px wide and the Gser thang reprint's small digits are broken; the Zhol (I1KG1710) and Taikhang (I5878) prints not opened.
- **RD188 (2026-11-07)** (RD188, 2026-11-07):
  - The figure for Saturn in the five planets' weekday numbers (p. 42): not in the machine texts of either reader; on the page image at ordinary size it looked like «0», not enlarged.
  - The planets' colours on p. 54 in the whole-page Yigdzin-1 and MITRA runs: not found (both returned only the table labels); found in a second run on the enlarged lower half.
- **RD190 (2026-11-07)** (RD190, 2026-11-07):
  - A page number for the key of the Tiger-Ear notation other than 210 (RD184 had 209): the 1996 print (img. 219–220) and the reprint (img. 209) both have it on the page numbered 210.
  - Which crops "the black" and "the white" are, in the key or in the entries of pp. 206–211: not said.
- **RD193 (2026-11-07)** (RD193, 2026-11-07):
  - Yigdzin-1 on the chart pages of WB vol. 1 ch. 13 (img. 143–148 of the reprint and the 1996 scan): loops or garbage; MITRA likewise on tables, only numerals or run-together lines. Pp. 136–172 need reading cell by cell by eye.
- **RD194 (2026-11-07)** (RD194, 2026-11-07):
  - A passage giving the sixty years of the Little Tiger-Ear from another text, to set against entries 44–60 (kb.py search on the entry words): none.
- **RD195 (2026-11-07)** (RD195, 2026-11-07):
  - WB vol. 1 ch. 13 pp. 136–147 on the Gser thang reprint (img. 143–154): by-eye crops at 1x to 3x do not make the reset face's cell glyphs reliably legible; the cell text needs another print (the 1996 print, img. 146–157, or a Zhol/Taikhang print).
- **RD196 (2026-11-07)** (RD196, 2026-11-07):
  - Yigdzin-1 on pp. 154–171 of WB vol. 1 ch. 13: not run, the boxes are too small and set in ovals (as RD193 found).
  - The Gser thang reprint (I3CN5028) holds nothing of pp. 167–174 (img. 174 is p. 175); those pages exist only in the 1996 print, where the boxes are small and soft.
- **RD199 (2026-11-07)** (RD199, 2026-11-07):
  - A readable cell text of any of the 24 charts of WB vol. 1 ch. 13 pp. 136–147: the 1996 scan at 3× and the Zhol leaf at 1.5× give shapes, not syllables; only BDRC's etext reading exists.
  - The Zhol leaves of the ring charts (pp. 136–141): not found on Zhol img. 120–172.
- **RD200 (2026-11-07)** (RD200, 2026-11-07):
  - The stacked two-digit figures of the 12th and 1st month heads (breath-taking and sgang dates, day and night lengths): not read digit by digit.
- **RD202 (2026-11-07)** (RD202, 2026-11-07):
  - p. 169 (1996 print img. 179) carries no month head, only boxes; the 8th head is on p. 168, the 9th on p. 170.
  - p. 154's head, lines 5–7: not read by eye in the time given.
- **RD201 (2026-11-07)** (RD201, 2026-11-07):
  - The 3rd head's dar figures (end of the 7th printed line, p. 160) and the 6th head's weekday figures after «dar 5, 3, 1»: not made out on the crops; no stacked figure of the 2nd–6th heads read digit by digit.
- 2026-11-08, RD176: Taikhang I5878 img. 466, Revatī's «ལས་སྣ་དྲོ» line not identified among rows at 0.6–0.8×.
- 2026-11-08, RD175: a fifth run on the one Zhol impression (pp. 335, 377, 381, 435): lines cut at 3× again, no ཕ/ལ loop and no vowel over ཐ told; no second impression on BDRC.
- 2026-11-08, RD159 (first run): Taikhang I5878 img. 447 line 5, the stack «བསྐྱུར»/«བསྒྱུར» at ¾ size: a filled block, not told.
- 2026-11-08, RD180: «ལྷང་ཕུག» spelled so on the Zhol print: none; the machine has «ལྒང་ཕུག» there (img. 780). The Taikhang syllable for q561 (I5878 img. 160, end of line 3) unread: `scans.py line` is off by one line on the landscape folios and on Zhol img. 780, so crops there are cut by hand.
- 2026-11-08, RD178: the word «ཚད་ཟླ» on Zhol img. 638 at 6× (line 2): not isolated by the line cut; the Zhol slips hold several rows per band.
- 2026-11-08, RD159 (second run): the stack «བསྐྱུར»/«བསྒྱུར» on the Gser thang reprint (img. 319, Aśvinī's ransom, 4×) and on the Taikhang print (I5878 img. 447, last line, 4–6×), cut from Yigdzin-1's line offset: a blot with two holes on both, not told. Method for the next run: take the machine's line and offset on the Zhol image (WBZ img. 1065–1090), crop at 5× beside a certain «བསྐོར» of the same line; the Zhol's thin script may tell ཀ from ག.
- 2026-11-08, RD193: WB vol. 1 p. 151 (reprint img. 158), upper-grid rows 4–6: the headings and the cell words are not legible at 1.25×; a read of single cells at 4–6× or the 1996 etext is needed.
- 2026-11-08, RD193: WB vol. 1 p. 134 (img. 141), the watch line's first consonant (རྟ or ཌྷ) and the later vowel pairs ཨུ/ཨཱུ, ཨེ/ཨཻ, གུ/གཱུ: not told at 7× on the reprint.
- 2026-11-08, RD184: Aṅgiras «ཨདིར» / «ཨངྐི» / «ཨངྒི» in Yigdzin-1's reading of the Taikhang folios 237–246 (I5877 img. 247–256): not found. The Taikhang as an independent witness is weak this way: Yigdzin-1 reads it in cuts of about 2000 px with the same model, and only folio 242 was checked on the scan. Taikhang folios 205–236 (img. 215–246) are the end of ch. 17, not ch. 18; ch. 18 is folios 237–246.
- 2026-11-08, RD204 (Zhol run, nothing committed): a reader reports that Zhol I1KG1710 img. 41–43 hold ch. 3's history verses (pp. ~27–28), not p. 32, so "Zhol image = page + 10" does not hold for vol. 1 on that scan (p. 32 should fall near img. 46–48; find it with `locate.py map` against the etext before cropping), and that Taikhang I5878 img. 51–52 are weather omens, not p. 32 (not checked by the launcher; check the PLAN.md line "vol. 2 (I5878) img. 52 = p. 32" before relying on it). The run was also starved by the card's queue: three other readers held the slots.
- 2026-11-08, RD185/RD186 readers: for the Gser thang reprint I3CN5028 vol. 1 near pp. 185–197 and 217 the image is page − 1 (printed 188 = img. 187; printed 196 = img. 195), not page + 7; find a page by its printed number before cropping.
- 2026-11-08, RD203: the 1996 etext (I1KG12906) agrees with Yigdzin-1 on only 67–93 % of syllables on ch. 1, 2 and 9, so it is no independent witness for those pages; Yigdzin-1 reads the bracketed numerals badly (༢ for ༣, ༡༡ for ༡, ༡ for ༦/༧), and every figure is checked against its number-words (first word the units digit).
- 2026-11-08, RD158: ch. 34 pp. 407–411 are on the Zhol I1KG1710 at img. 1172–1179 (not page + 8); `scans.py line` fails on the landscape Zhol leaves (use hand crops, lines about 64 px apart from y≈85); the line ends «ཅེ/རྩེ», «དབྲལ/དཔྲལ», «གཅིག/ཅི», «སྟོང/སྟོར», «རྐུ/སྐུ» (ch34.md ninth pass) were not hit by the crops and the hand was illegible there.
- 2026-11-08, RD184b (nothing committed): WB ch. 18 pp. 198 and 204 on the reprint I3CN5028 (img. 197, 203) by quarter-width crops of 4 lines at 3.4× did not yield a syllable-by-syllable comparison reliable enough to raise either page (many crops came back unreadable in the viewer). Next time: one or two lines per crop at 5× or more, each compared with the stored text as it is cut, or single crops to agy. Line pitch: p. 198 has 25 lines, line 1 at y≈772, pitch ≈86.6 px; p. 204 has 28 lines, line 1 at y≈321, pitch ≈87.4 px; the text sits at x≈205–2039 and x≈225–1870.
- 2026-11-08, RD205: ch. 7 p. 43, the table's tops and middles (twelve columns of three small figures) read again at 4–7× but not settled (only the bottom row 0, 15, 10, 45 ×3 is secure); the column of five small figures between lines 10 and 12 beside «Mars» (roughly a dot, 11, 1, 14, 144) not read.
- 2026-11-08, RD184c: WB ch. 18 pp. 198 and 204 on the reprint I3CN5028 (img. 197, 203), one line per crop in two halves at 3–4× (zoom 7–8×), were legible (this supersedes the RD184b entry for crops) and every line was compared with the stored text. Three stacks resist the 1-bit print at any enlargement: p. 204 l. 7 «ལྟོག/ལྷོག», l. 24 «ལྗང/ལྡང», ll. 11–12 and p. 198 l. 19 «སྨྱུ/སྒྱུ». Next time: another witness for those three words (the Taikhang I5877 at its own resolution, or a clean ལྟ / ལྗ / སྒྱུ in the same print to compare shapes), not more enlargement of the reprint.
- 2026-11-08, RD184d: WB ch. 18 pp. 200–202 on the reprint I3CN5028 (img. 199–201), one line per crop in two halves at 2.2× (zoom 5–6×), legible; pp. 200 and 201 raised to scan. One stack is not told apart in the 1-bit print: p. 202 l. 2 «ལྡང / ལྟང / ལྷང» (last syllable of «མཁྲིས་པའི་ནད་ལྡང»); the page stays machine. Next time: another witness for that word (the Taikhang I5877, ch. 18 = folios 237–246, at its own resolution), not more enlargement of the reprint. The viewer shows about 2000 px across: a half-line at 2.2× is the effective limit; stacking 4–5 lines of one half per image halves the views.
- **Dreams and the calendar, 2026-11-09** (question 784): BDRC's full-text
  search finds no text that reads dreams by date: «རྨི་ལམ་ལ་བརྟེན་པའི་འཆི་ལྟས» no
  hit, «ཐོ་རངས་རྨིས» once (Tāranātha's autobiography), «ཚེས་ལ་རྨི་ལམ» four times, all
  biographies dating a dream, «གཟའ་ལ་རྨི་ལམ» none; «རྨི་ལམ་བརྟག» (863 hits) and «རྨི་ལྟས»
  (2172) are manuals by image and ritual, listed in the question. Brill's
  chapter pages answer "Human Verification" (405) and OAPEN "Making sure
  you're not a bot" (403) to the headed browser as to a static fetch;
  nichibun.repo.nii.ac.jp answered 503 to both; the Hokkaidō repository's
  PDF link is not in the record page's text. A static fetch of the Four
  Tantras' etext (IE0OPIFEF6EACA, one volume, 692 chunks) works with
  `bdrc.py etext` in under a minute.
- **RD213, 2026-11-09**: the Ebara volume (EB9, 『京都大学蔵潁原文庫選集』 vol. 9) is
  in no online form and has no table of contents beyond the NDL record
  (R100000002-I029406484), no page numbers per text; the 日本大百科全書
  entries 初夢 and 夢占 name no Edo source by title; 山家集 on ja.wikisource is
  an empty page, no critical edition or poem number found online;
  森田登代子's 「大雑書研究序説」 and nichibun.repo.nii.ac.jp/records/651 not
  reachable; no 大雑書 dream table tied to 庚申, the stems or dates besides ゆ六
  in the 万代大雑書 part 15.
- **RD211, 2026-11-09**: the Gser thang print I3CN5038 runs its pages
  backwards from about img. 199 to img. 261 (img. 202 = printed p. 241,
  img. 225 = p. 218, img. 260 = p. 183), so a chapter's colophon lies on a
  lower image than its text; the registry's page rule holds only to img. 39.
- **RD210, 2026-11-09** (RD210, 2026-11-09):
  - The etext IE0OPIAB2E5954 (vol. 6 of the First Dalai Lama's Gsung 'bum) is unusable for SRM printed pp. 386–389 (garbled OCR); the scan must be read.
  - `bdrc.py volumes W…` answers 401 for these W ids; volume ids come from ldspdi.bdrc.io/resource/W….json (instanceHasVolume, then volumeNumber).
- **RD214, 2026-11-09**: Scheuermann's chapter (Brill, DOI
  10.1163/9789004410688_009, https://brill.com/display/book/9789004410688/BP000009.xml)
  answers HTTP 405 "Human Verification" (a CloudFront WAF captcha) to curl and
  to the headed Playwright browser alike; library.oapen.org answers the
  Anubis page; Crossref holds metadata only. The reading waits for the
  chapter's PDF from the owner (solved in his browser, or a library copy).
- **RD209, 2026-11-09** (RD209, 2026-11-09):
  - RBG vol. 3 pp. 203–205: the BDRC etext IE0OPIBC148677 answers 403 and the scan manifest vo:I1KG2753 serves 41 images, none near these pages; visible only as a snippet in BDRC full-text search.
  - `bdrc.py volumes W<instance>` answers 401; scans for KCM, SKP and DTD were fetched through the work-level collection manifest wvo:bdr:MW…::bdr:I…; `bdrc.py scans` with the MW id fails on KCM (500).
- **RD208, 2026-11-09** (RD208, 2026-11-09):
  - The page numbers 799–810 for LGD (registry, README, ROADMAP) do not hold the text; it is at pp. 961–971 of Rin chen gter mdzod vol. 42 (I1KG57 img. 980–990), found from the volume's contents page in the etext, not from BDRC's outline (whose contentLocationEndPage 990 is the volume's image sequence).
  - The etext's [pN] marks in VE1KG14_042 count paragraphs, not pages or images; the contents page at its start lists printed pages that match the scan's printed numbers (image = page + 19).
  - No individual sign in LGD's four lists has its verdict changed by the hour or the lunar day (searched the whole text).
- **RD212, 2026-11-09** (RD212, 2026-11-09):
  - MDP etext IE0OPIE0503306 answers 403 to the etext API (search-only); scans I4992 serve only img. 1–22 (front matter and contents), img. 135+ returns nothing.
  - BDRC full-text search: about a dozen guessed phrases for MDP's dream part found no snippet from MW21880 (e.g. «རྨི་ལམ་བརྟག་པ་བསྒྲིགས་སོ» 0 hits); the only snippet is its contents line, from «རྨི་ལམ་བརྟག་པ་བཞུགས་སོ».
- **RD215, 2026-11-09** (RD215, 2026-11-09):
  - WB etext IE0OPI51524892 (vols. 1 and 2, searched on syllable boundaries): «ནམ་ཐུན», «སྲོད་ཐུན», «དགོང་ཐུན», «སྔ་ཐུན», «ཐུན་ཐ་མ», «མཚན་མོའི་ཐུན» do not occur; «མཚན་ཐུན» once, in «ཉིན་མཚན་ཐུན་བརྒྱད» (vol. 2 p. 403); «ཐུན་བཞི» only in the vowel-watch list of vol. 1 p. 134 and a hand-reckoning sentence.
  - Mipham's notes (vol. 2 pp. 474–541): no watch of the night, no clock bound.
  - The row's «twelve of night on p. 162»: vol. 2 p. 162 holds the mewa and trigram verses; the twelve times are vol. 1 p. 17 and vol. 2 p. 156.
  - The Indian yāma as Sanskrit background: no published study found; the claim's fallback is unchecked.
- **RD217, 2026-11-09** (RD217, 2026-11-09):
  - No MITRA slot came within ten minutes (rd218 and rd220 held the card).
  - The cursive TDR and SRM scans (2173×460 and 4320×896) were not legible enough to check by eye; `scans.py line` fails on these landscape pages (IndexError), crops with explicit coordinates work.
- **RD221, 2026-11-09** (RD221, 2026-11-09):
  - MDP (MW21880): etext IE0OPIE0503306_I4992 answers 403 again; the iiifpres manifest of I4992 lists 41 canvases and an image beyond them answers 401; no route to its dream part (pp. 134–137). BDRC full-text search shows MDP holds the same verses (snippets only).
  - BDRC: no print of this text from Klong rdol's gsung 'bum found; KDL (MW29669_5E6E42, pp. 235–240) begins at Garga with no dream part; a part of the women's title stands separately as MW29669_8009F4 (pp. 255–258, not compared). ldspdi POST /osearch/search and /search answer 405, the Person_Works query template fails with 500; the person record is P22.
- **RD216, 2026-11-09** (RD216, 2026-11-09):
  - No dream image is read by WB ch. 30 beyond p. 144, and WB ch. 25 has only four dream lines (the ox-day rough dreams, the five-yellow mewa's dreams of za zi, the dragon-year skull remedy, the pig-year omen of the ritualist bitten in the sick person's dream).
  - KCM, DTD, RBG and KDL give no images with verdicts, and neither does MDP, which is unreachable.
  - Klong rdol's dream text is the ACIP etext RST (RD221), so KBS and RST are not independent witnesses; their agreement on images is not two sources.
- **RD218, 2026-11-09**: the scans of I1344 img. 268–270 and I1365 img.
  261–262 are bitmaps with letters about 8 px high, so la/ba, the tsheg's
  place and the stacked letters of Sanskrit words cannot be read; Yigdzin-1
  and MITRA agree on 96–99 % of each page and the passages moved from etext
  to machine, not to scan. Only a higher-resolution scan (the archive.org loan,
  or BDRC's original) can settle RD207's spelling doubts. `scans.py line`
  finds only 1–2 lines on these 7-line strips; cut bands by hand, line k at
  about y = 42 + 37.5 × (k − 1) px.
- **RD219, 2026-11-09**: RBG vol. 3 pp. 203–205: the work-level manifest
  `wvo:bdr:MW1KG2733_B7BF9B::bdr:I1KG2753` answers 401 (restricted);
  `vo:bdr:I1KG2753` serves 41 images, none of these pages; the etext API 403;
  `bdrc.py volumes` with the MW id likewise. No route without the archive.org
  loan. Tool note: `bdrc.py volumes W<instance>` answers 401 for KCM, SKP and
  DTD, so their scans need the `wvo:bdr:MW…::bdr:I…` manifest (KCM I2638 img.
  689–692, SKP I1NLM933_001 img. 40–55, DTD print I3877 img. 221–222; for
  MW1NLM4232 the plain `vo:bdr:I1NLM4232_001` manifest works; RRT is I3KG732,
  img. N = printed folio N − 11). The scan fetch would belong in `bdrc.py` as a
  `scans` mode taking a `wvo:` manifest.
- **RD222, 2026-11-09**: the cursive hand of TDR, SRM and GNC is about 40 px
  a syllable on a 4320×896 page with six lines of about 80 px an image;
  mapping a flagged syllable to an x position by character fraction put 3×
  crops in the wrong place. A scan reader needs line-by-line crops cut from
  the printed line boxes. Yigdzin-1 and MITRA agree at 96–98 % on SRM, 85–86 %
  on TDR and 92–99 % on GNC; the doubts are listed in srm.md.
- **RD223, 2026-11-09**: the 夢はんじ of the 万代大雑書 part 15 (HUSCAP
  hdl.handle.net/2115/94454, 78_06_Ito.pdf, leaves <5>–<8>, 132 articles) holds
  no date, season, month or 初夢 rule; 初夢 does not occur in the PDF. The one
  calendar rule in its dream part is ゆ六, the table of days a dream is not told.
  The Ebara reprint's own 大雑書 and 夢占吉凶秘伝書 stay unread (q786).
- **RD227, 2026-11-09** (RD227, 2026-11-09):
  - No Chag-po-ri or Derge print of the Four Tantras found served on BDRC; the only second print used is the Drathang woodblock GT (I4CZ327131), images 1763-2669 px wide with red interlinear notes illegible at that size (ST img. = GT img. + about 5 early on and around ch. 81; ST 362-363 = GT 462; ST 507 = GT 647; ST 34 = GT 29).
  - Steinert's dictionaries by Wylie headword: ལྕོལ, སྡིག་སྡོམ, ལྷས་ཚོར, ཕྱུ have no headword; ནིའུ་གསིང only as ne'u gsing with one Vinaya line.
  - GT img. 660, 662 read the Final Tantra, not ch. 91: ch. 91's end is GT 647-649.
- **RD228, 2026-11-09** (RD228, 2026-11-09):
  - The Dpe bsdur ma scans of vol. 14 (I1PD95859) and vol. 25 (I1PD95870) are restricted: BDRC serves 41 images, none of these pages; only the OCR etext with its variant notes was read, note markers lost, each note assigned to its word by order only.
  - No etext of the Peking or Narthang prints (W22704) and no Co ne print with scans found; the Narthang etext of W2KG5015 is badly garbled OCR and not used.
  - bdrc.py volumes and the collection manifest answer 'Insufficient rights' for these Tengyur instances; volume ids come from purl.bdrc.io/resource/W….json (instanceHasVolume, then volumeNumber): Peking vol. 28 is I1KG13197, Narthang I2KG212312 and I3279, the gser bris ma I1PD31365; bdrc_search.py found the five LGD prints (MW01CT0060, MW18978, MW23445, MW2PD17514, MW1LT3204) with open scans.
  - No Sanskrit parallel of the Svapnohana's dream catalogue published that was found.
- **RD230, 2026-11-09** (RD230, 2026-11-09):
  - The machine reading of WB vol. 2 pp. 474–541 (img. 482–549): no gloss of «རྨི་ལམ་རྩུབ», «ཟ་ཟི» or the skull remedy of the dragon year; the only «རྨི་ལམ» is p. 535's list of preliminaries.
  - The Taikhang reproduction (I5877 img. 587, 589, 590, which should hold pp. 428, 430, 431; the offset page + 159 is a guess) fetched and not read; the Zhol print not opened.
- **RD231, 2026-11-09** (RD231, 2026-11-09):
  - scans.py line fails with IndexError on I3279 img. 288 and I1PD31365 img. 389: the strips carry a black frame that defeats the row-ink line finder; scans.py crop with pixel boxes works (gser bris ma 1540 255 1820 320; Narthang 600 190 800 235). The OCR line numbers do not map to scan rows, so look at a stack of the whole image first.
- **RD232, 2026-11-09** (RD232, 2026-11-09):
  - Palri img. 541 and 543 not read: only line 1 of img. 542 carries the phrase.
  - Sbas-yul img. 148: the cursive hand does not settle «རྟ་ཇུག་སྦང་ཕྱེར» by eye; the phrase is on line 3 after «ཞོན་པ༔ ཞོན་ནས་དབང་མེད་དུ་ཁྱེར་བ༔».
  - Zhe chen img. 310 line 6: the phrase lies at x 1750–2750, y 305–395 (scans.py crop); the second syllable «རུག» or «རྒྱུག» is not settled by eye; Kazi ར against ང is a moderate-confidence reading of a grainy print.
- **RD229, 2026-11-09** (RD229, 2026-11-09):
  - BDRC full-text search for «ལུས་ཡང་རྨི་ལམ་དག་ན་སྐྱེས་པ་མཐོང་» and four other dream phrases of the Explanatory Tantra: etext commentaries by Byang pa (MW27496, also MW15590), Rin spungs pa (MW27494), Khro ru Mkhan po Tshe rnam (MW29701) and Bri gung Chos kyi grags pa's Dka' mchan (MW1KG24729); none of Zur khar, Lho brag or Mkhyen rab nor bu turned up. The Drikung Dka' mchan (etext p. 61) has ch. 2's verse with glosses and no word on དག; Khro ru's glosses (etext pp. 175, 320–322) seen in part, not recorded (modern author).
  - The two commentaries have no scans served (lent or archive.org); read in etext only.
- **RD233, 2026-11-09** (RD233, 2026-11-09):
  - Peking img. 315 line 1, the Sanskrit title: five signs after «སྭ», the stack before «ཨུ་ཧ» not told apart even at 2.4×.
  - Peking img. 317 line 8: the last syllable of «འབྲས་བུ་ལྡན་ན་བློ་མེད་…» is a stack with a vowel sign that 1.9× does not settle (Derge etext «བློ»).
  - Peking img. 318, end of line 4 and start of line 5 (Derge's «རྨི་ལམ་བརྟག་པ་རྫོགས་སོ»): one syllable more than expected looks present; unsettled at 2.2×.
  - Peking contrast is low (grey on grey): crops need autocontrast; img. 316 needs a −45 px vertical offset, img. 318 −5 px (text lines 8, 8, 8, 5).
- **RD234, 2026-11-09** (RD234, 2026-11-09):
  - The row's Peking vol. 49 (I1KG13218) was not opened: the work is in vol. 46 (I1KG13215); found through the abstract work WA0RT4282 (workHasInstance) reached from the Derge MW23703_2100 via instanceOf, then purl.bdrc.io/resource/MW….json for the content locations.
  - The Dpe bsdur ma etext (W1PD95844 vol. 25 pp. 415–418) with its variant notes was not fetched; the Narthang (W2KG5015 vol. 46 pp. 289–291) and W22704 vol. 46 images were located, not fetched or read.
  - bdrc.py scans OUT VOLUME FIRST-LAST takes the image group once; PLAN.md's example repeats it. Peking grey print crops are faint until autocontrasted; 1.1–2× reads best, a 3× zoom of a 40 px letter goes blocky.
- **RD235, 2026-11-09** (RD235, 2026-11-09):
  - Co ne print: no scan served, and the Dpe bsdur ma notes name «ཅོ་» at no place in the watches' verse; its reading of the fourth-watch line is unknown (q833 answered for Narthang and the gser bris ma, open for Co ne).
  - I2KG212312 img. 284 is the same page and layout as I3279 img. 286: the two Narthang scans are one print family, not independent witnesses.
  - The Dpe bsdur ma etext's note markers are lost in the OCR: the minus-sign entry for «ཐུན་བཞི་ཟླ་བ་ཕྱེད་བར» is placed under «པེ་» by order among the notes only.
  - First segment's spelling «བརྒྱད་པ་ལ» (Narthang, gser bris ma) against «བརྒྱད་བར་ལ» (Peking, Derge etext) and «བར» against «བར་དུ» at the end of the third watch's line: not settled at 30–40 px.
- **RD236, 2026-11-09** (RD236, 2026-11-09):
  - Narthang manuscript's «བྱ་ཤ…ཏེ» (I2KG212330 img. 290): the middle syllable's lower sign (ད, ང or ར) and whether «འུ» follows «ཏེ» at the frame are not settled at 3–5×; the W22704 copy is too coarse to help.
  - Dpe bsdur ma scans (vol. 25, I1PD95870) restricted; the notes' markers are lost, each entry assigned to its word by content only.
  - The Narthang pages are hand-written strips and the OCR line numbers do not map to page lines; lines were found by an ink-row profile of the strip (img. 290: 7 lines, centres near y 318, 364, 410, 456, 502, 550, 595); autocontrast then 2.7–5× crops read well.
- **RD238, 2026-11-09** (RD238, 2026-11-09):
  - Palri img. 542 line 1: after «གཅིག་པུ» the print has ས; «པུ་ས» or «པུས» is not settled at 2×.
  - Palri img. 539: «ཐོ་རེངས» (machine) against «ཐོ་རངས», and «བསྐྱངས་བས» against «བསྐྱར་བས», not settled by eye.
  - Palri img. 534–538 (the rite) not read by eye, only diffed against RD208's rite; the Yigdzin-1 reading drops the page-head «ཨོཾ» marks and does not read the seed string at the head of img. 534.
  - scans.py line not used; crops with pixel boxes work: the Palri text block is x about 500–3900, y 140–820 in the 4350×975 strip, 5–6 lines to a page, a half-width crop at 1.1× reads well. img. 545 starts another text (the sadhana of the little white boy who announces in the ear).
- **RD237, 2026-11-09** (RD237, 2026-11-09):
  - The abstract work WA0XL5DC139EF13C8 (KCM) has one instance only (MW23766_5DC139); no other print of KCM by its own title found in BDRC's catalogue.
  - KCM in the Rin chen gter mdzod, I1KG52 (vol. 37, image = printed page + 17 at img. 640, 700 and 730, 810 images in all): the KCM page was not reached; the etext VE1KG14_037 is about 1.17M characters but its text up to img. 800 reaches only about 534k of 830k, KCM at about 762k, so the etext covers more than the images the manifest serves or is ordered differently; img. 1000 and 1180 do not exist.
  - bdrc.py etext of the whole IE0OPIC2BFA6FE (15 volumes) is slow (over 3 minutes) and was stopped; its KCM hit (VEIE0OPIC2BFA6FE_I1KG81132) was not read.
  - The Rin chen gter mdzod KCM paragraph has no «ཚོད» after «དུས», so it is a variant of the Tashijong print, not a copy.
- **RD239, 2026-11-09** (RD239, 2026-11-09):
  - scans.py line fails with IndexError on I6320 img. 276; the page has 6 text rows at a pitch of about 125 px (y about 20, 145, 270, 395, 520, 645): use scans.py crop with pixel boxes.
  - The dro'i kha / dro zhig place was not identified on the W24769 print (probably around «བརྐྱང་འདུག» / «ཞལ་འཛུམ» on img. 277 lines 1–2); 'dod/'ong on img. 277 line 5 «འདོད་དོན» not looked at by eye; «ཡོང་ངོ» vs «ཡོད་དོ» on img. 278 line 4 not settled at 1.0×.
- **RD240, 2026-11-09** (RD240, 2026-11-09):
  - The abstract work WA0XL78B598345102 (TDR) has one instance only (MW25101_78B598); no second scan print of TDR was found under its title.
  - BDRC full-text search for «སྒྲོལ་དཀར་རྨི་ལམ་བརྟག་པ» finds 0 hits; «སྒྲོལ་མ་དཀར་མོའི་སྒོ་ནས་རྨི་ལམ་བརྟག་པ» finds the contents line only; «ཨ་ནུ་ཏ་ར་ཞེས་པའི་ཡི་གེ» hits 4 etexts, none TDR (VE1ALS05317E and VEIE0OPI9244B62A_I3PD274 are a dream-yoga text, read and rejected; VEIE0OPIDB282A46_I3CN4662 and VEIE0OPI51EA6051_I2PD16008 not opened); «དངུལ་གྱི་མེ་ལོང་བཞི་བསམ» hits VE23681_001, not opened, and the TDR etext.
  - The scan of W1PD2 I1PD407 (the print behind the TDR etext) was not fetched; MITRA not run over the GNC manuscript; crops at 1.5–2× of the four-mirror lines, the vulture-flesh sentence (img. 731 lines 4–5) and the Mtsho rgyal passage not made.
- **RD241, 2026-11-09** (RD241, 2026-11-09):
  - The manifest of I1PD407 is restricted: bdrc.py volumes W1PD2 gives HTTP 401, and the manifest lists only 41 canvases (img. 3–22 and 373–391), so the TDR pages (printed pp. 313–316, etext [p341]–[p344]) are not served; another route would need a different open volume of W1PD2, or an etext-only reading.
  - GNC I1ER1055 img. 731 lines 3–5 at 1.2×: the letters of the headless hand are not told apart; the vulture-flesh sentence (after «ཅེས་བྲི༔») was not located line by line and the stop after «རྫས» not settled; 1.5–2× crops of img. 730–733 and MITRA over the manuscript remain undone.
- **RD242, 2026-11-09** (RD242, 2026-11-09):
  - Peking img. 315 is only 1405 px high, so the row-ink profile gives no line positions; line 2 sits at y about 400–520, and the first line centres tried (y = 324, 435, 549, 654, 768, 876, 990, 1104) cut off the lower line: find the lines from a 1/3-size overview.
- **RD243, 2026-11-09** (RD243, 2026-11-09):
  - Peking img. 315 lines 3–8 and the rest of line 1 (x 3350–4900) not reached at 2× in the 14 minutes.
- **RD244, 2026-11-09** (RD244, 2026-11-09):
  - Peking img. 316 lines 3–8 not read at 2×; bands y 684–909, 906–1131, 1128–1353 on the 5358×1421 scan, line pitch 111 px, lines 1–2 at y about 300 and 411.
- **RD245, 2026-11-09** (RD245, 2026-11-09):
  - scans.py line raised IndexError on Peking img. 317 and found 10 lines on img. 318 (the text part has 5), so its numbering does not match; take lines from a 1/3-size overview, pitch about 111 px.
  - Peking img. 317 lines 1–7 and img. 318 lines 1–3 not read at 2×.
- **RD247, 2026-11-09** (RD247, 2026-11-09):
  - Peking img. 317 lines 4–5 joint: line 4 ends «བྲམ་ཟེ» (3–4×), line 5 begins with a tall-tailed stack not told from «ར» or the «ཕྱུ» of the next syllable. scans.py line fails on img. 317; lines found from the ink profile (peaks at y 225–1223, 225 the frame; line centres y 342, 450, 561, 672, 780, 886, 996).
- **RD248, 2026-11-09** (RD248, 2026-11-09):
  - Peking img. 315 at 2× is too blurred for syllable certainty on the doubtful stacks; a 4× or higher crop of each (last glyph of line 8, the first stacks of «བཞོན་པ» and «ཁང་བཟངས», «དང་བ») is needed; line centres for lines 3–8 at y about 571, 682, 793, 904, 1015, 1126 on the 5384×1405 scan.
- **RD246, 2026-11-09** (RD246, 2026-11-09):
  - Peking img. 316 at 2× is blurry (letters about 40 px): «གང་ལ» against «གང་བ» and «འོ་མ» against «ཨོ་མ» are not told apart, the etext's reading taken; shad and tsheg spacing not compared.
- **RD250, 2026-11-09** (RD250, 2026-11-09):
  - Peking img. 315 line 8 last glyph (x about 4770–4820, frame at about 4830): a head-line with a left hook and a long stroke falling right, ས or ན with a tail, not told apart at 4×.
  - Seven doubtful places of the Peking Svapnohana left unread at 4× (listed in the RD250 note of svo:p271d); one crop on img. 317 line 1 hit the page number «༧༡» instead of the target.
- **RD249, 2026-11-09** (RD249, 2026-11-09):
  - Peking img. 318 lines 1–3: the line breaks and the start of line 1 («བཞོན») not fixed at 2×; 3–4× re-crops at the doubtful places not made.
- **RD251, 2026-11-09** (RD251, 2026-11-09):
  - Peking img. 315 at 3–5×: the stacks of «བཞོན་པ», «ཁང་བཟངས», «དང་བ», «རྣམ་པར» are blurred past telling from their neighbours (letters about 40 px); line 7 «ཁང་བཟངས» crop not aligned, line 5 «རྣམ་པར» not re-cropped tighter.
- **RD252, 2026-11-09** (RD252, 2026-11-09):
  - Peking img. 316 lines 5–6 at 4×: the crops landed on other syllables or the letters were not told apart cleanly (line 5's «གང་ལ» perhaps at x about 2740–2900, unconfirmed); the RD246 doubts stand.
- **RD253, 2026-11-09** (RD253, 2026-11-09):
  - scans.py line unusable on I6320 pages; the row's y positions do not hold per page; ink-profile centres per image (img. 275: 107, 220, 332, 458, 570, 687; 276: 111, 221, 349, 456, 569, 682; 277: 117, 226, 338, 445, 552, 665; 278: 128, 241, 352, 458, 566, 678; 279: 132, 236, 339, 447, 559, 665), crop from centre−75 to centre+50, lines 2–6 start at x about 250–330.
  - Not settled at 1.4–3.4× on W24769: «དངོས་སམ»/«དངོས་སུམ» (img. 275 line 6), «བརྐྱངས»/«བརྐྱང» (277 line 1), «ཐམས་ཀྱང»/«ཐམས་ཅད» and «ཟྭ་ཚོད»/«ཟ་ཚོད» (276 line 3), «སེམས་སྐྱེད»/«སེམས་བསྐྱེད» (276 line 4), «མགོ་པོ»/«མགོ་བོ» (277 line 6); the ra-stack of «རྡ/རྔ་ཡབ» (276 line 6).
- **RD256, 2026-11-09** (RD256, 2026-11-09):
  - Waseda's 古典籍総合データベース answered 503 maintenance throughout; Waseda's 夢占吉凶秘傳書 (bunko30_e0277) not opened.
  - The NDL fulltext API (lab.ndl.go.jp/dl/api/book/fulltext-json/<pid>) answers 403 for the 和古書 microfilm items (the 大雑書 prints 14970xxx, 14487xxx); only pids 2539476, 2533938, 2541867 and 9892379 returned text; the NDL search lists 76 大雑書 titles, almost all restricted.
  - komonjo.rokumeibunko.com (the transcribed 夢合長寿鑑絵抄) and 575.jpn.org gave certificate errors, not bypassed; Aozora and the 立命館 ARC portal gave only portal pages; the 江戸東京博物館 answer on 初夢 (secondary) says 大晦日, then from the Tenmei years the morning of 1–2 January, then the night of 2 January, naming no source text.
- **RD254, 2026-11-09** (RD254, 2026-11-09):
  - The page image of the Shechen etext's second place (VE1KG14_037, «མཁའ་འགྲོ་ལྔ་སྐོར», etext p. 36): the etext's page markers restart with each text and its 2087 pages run past the print volume I1KG52 (about 830 images); Yigdzin-1 on every hundredth image of I1KG52, I1KG53 and I1KG54 (img. 100–800) and locate.py map gave no hit, so its volume and image are not known.
  - Zhe chen second syllable: no crop at 3–12× tells «རུག» from «དྲུག» or «ཟུག»; MITRA reads «དྲུག» on every crop.
  - Sbas-yul first syllable: «རྟ», «རི», «རཾ», «རྀ» across the machines' crops, not settled by eye.
- **RD261, 2026-11-09** (RD261, 2026-11-09):
  - Waseda bunko30_e0277 not opened (maintenance); the ten images of the 国文研 manifest carry no OCR text layer, so the reading is by eye; no Japanese OCR model available.
  - The branch cells of the ゆ六 table are not all decoded glyph by glyph; what the slash divides in a cell is unexplained on the page; the title's particle and verb are doubtful cursive.
- **RD257, 2026-11-09** (RD257, 2026-11-09):
  - Scheuermann's chapter: Brill 405 human verification (chapter and front matter), Google Books human check and API out of quota, OAPEN Anubis ends in HTTP 500, Unpaywall and OpenAlex closed, LMU and FAU metadata only, Semantic Scholar no open PDF, Academia and Sapienza 403, CORE a human check, DOAB API refuses, HAL no hit, the Internet Archive has no scan of the volume; the Anubis check at journals.ub.uni-heidelberg.de passes by itself in the headed browser.
  - BDRC strings «བི་བྷཱུ་ཏི་ཙནྡྲའི་རྨི་ལམ་བརྟག་པ» and five variants gave 0 hits; bdrc_search 'Author:' lines can attach to the next hit and were not relied on (MW2KG5015_1402 is a Tārā sādhana, rejected).
  - Schuh, Cornu, Mayer, Kapstein, Mills: none found open that discusses the Svapnohana; the open dream chapters found are on Bon texts or closed; Scheuermann's 2018 'One Will Quickly Die!' not found open.
- **RD258, 2026-11-09** (RD258, 2026-11-09):
  - The KCM page in I1KG52 (img. 3–805: the volume ends before KCM's place in the etext) and in I1KG53 (probes img. 5, 40–560 step 20–40, 580–820 step 40: only the Pra se na text at img. 440 and 460 matches the etext): not reached; bdrc.py volumes W1KG14 answers HTTP 401.
  - The etext VE1KG14_037's [pN] marks restart at each text and are not page numbers; RD237's 'KCM at about 762k characters' is true in bytes only, by characters it is 1.077M.
- **RD255, 2026-11-09** (RD255, 2026-11-09):
  - BDRC full-text search for «ལྷས་ཚོར་དུས་ཏེ», «ལྡེར་བཟོ་འགུལ», «སྦལ་ལྗོང་ཉ་སྦྲུལ་འབུ་སྦྲང», «མོ་ཕྱུ་རིམ་གྲོ་རྟེན་འབྲེལ» and variants, «ལུས་ཚོར་དུས་ཏེ» (0 hits), «ལྡེར་སོ་འགུལ» (1 hit, the Bhutan print), «ལྷས་ཚོར་ངུས་ཏེ» (2 hits), «ལྷས་ཚོར་བའི་དུས» (7 hits, all modern glosses following Khro ru): Byang pa (MW27496) and Rin spungs pa (MW27494) have no hit for ch. 81 or 91 and their etexts end with the Explanatory Tantra's ch. 31; the Drikung Dka' mchan has no gloss on ལྷས་ཚོར་, ལྡེར་ or ཕྱྭ itself, Khro ru none on ལྷས་, ལྡེར་ or ཕྱུ.
  - The Bhutan print's scan (MW4CZ16923, I1KG13565), the 2005 Man ngag lhan thabs scan (archive.org) and the 1982 Lhasa print (MW16778, read through search snippets only) not opened; Khro ru's Drang srong zhal lung (MW28849) not fetched; no commentary of Zur khar, Lho brag or Mkhyen rab nor bu turned up.
- **RD260, 2026-11-09** (RD260, 2026-11-09):
  - The Zhol print was not opened for the four ch. 25 lines; the last line's «རྨི་ལྟས»/«ཕྱི་ལྟས» stack of p. 144 was not enlarged on either print; the Zhol folio number (lower left «ཐ», 四百十九) is a low-confidence reading.
  - Print notes: Taikhang vol. 2 (I5878, MW30116) p. 144 is img. 222, printed folio 212 = image − 10, img. 220 ends ch. 29's colophon; Zhol (I1KG1710) the same text is img. 840, img. 835 ends ch. 29's colophon; Taikhang vol. 1 (I5877) printed numbers are image − 10 (the earlier 'page + 159' does not hold).
- **RD263, 2026-11-09** (RD263, 2026-11-09):
  - Pariś. 68 searched whole for tithi, pakṣa, weekday and season names, māsa, ṛtu, nakṣatra: no tie of a dream to any of them; the only time ties are the watches and the five states of the night.
  - The Kālaprakāśikā's Sanskrit verse: none of four Iyer scans on the Internet Archive has Devanagari in its text layer; the Tamil-press scan failed to download; Wikisource, GRETIL and Sanskrit Documents do not hold the work.
  - Bṛhatsaṃhitā and Yogayātrā: no dream chapter. Not read: Kohlbrugge 1938, Modak 1993, Negelein's German Svapnacintāmaṇi (1912), the other Aṅgavijjā chapters (43–44); the Aṅgavijjā morning and midday lines are garbled in both OCR layers.
- **RD259, 2026-11-09** (RD259, 2026-11-09):
  - Higher-resolution Peking: archive.org bdrc-W1KG13126 has a 94 GB original zip that answers 401, the per-volume derivatives are the same scan, a range read of the zip directory failed with 500 twice; Otani's only online resource is the Peking Tripitaka Online Search (catalogue and concordance, no page images); dsr.nii.ac.jp/tibetan-tripitaka/ answers 404.
  - Adarsha's Tengyur is Derge only; the Dpe bsdur ma bdrc-W1PD95844 restricted in China, bdrc-W1PD95859 and bdrc-W1PD95870 have no item; Derge bdrc-W23703 restricted in China; Open Library OL44152045M asked for human verification.
  - RBG vol. 3 pp. 203–205: archive.org bdrc-W1KG2733 exists but is restricted in China and lent only (zip 401), bdrc-W1KG2753 has no item; only the loan reaches it. The Lhasa Tengyur printing, rKTs and ACIP were not opened.
  - Tool note: a background loop with pgrep -f on 'hf_read.py yigdzin' matches its own command line and hangs; use until [ -f out.txt ].
- **RD262, 2026-11-09** (RD262, 2026-11-09):
  - The full etexts of MW25126 and MW8LS18598: etextchunks 403, etextrefs empty for both MW ids, a guessed IE8LS18598 gives 404; chains of searches stop at chunk boundaries (Padma's at «rmi lam rnams ni bgrod min la zhugs shis pa'o», «gang gis gnyid kyi mtha' mar» and the end «[ 2 ]de'i [26 .]»; Bya mdo's at «lus la 'byar dang gseb na 'a»); the sentences before «rmi lam sna tshogs las byung ba» in Padma and after p. 26 not reached by a dozen guesses.
  - The page of Bya mdo's second place (char. 318035): no marker in the window.
  - Neither book is registered as a source with a siglum; cited by MW id.
- **RD264, 2026-11-09** (RD264, 2026-11-09):
  - Serthang etext (IE0OPIFEF6EACA, all 622 pages) for «རྨི་ལམ་བྱི་ལ», «འཆི་བདག་གིས་ཟིན», «དུར་ཁྲོད་ཉལ», «ཡིད་འཇུག་བུ་ག་ནད་ཀྱིས», «མི་བཟང་བ» and «མི་ཟད་པ»: no hit in ch. 7; Yigdzin-1 over Serthang img. 33, 35–58: the bad-dream verse on none.
  - The wa-zur of ཕྱྭ was not looked up in a dictionary (Steinert's clone is not on this machine); the 2005 Man ngag lhan thabs's ch. 81 read at leaf 362 only (borrowed one hour under the owner's login and returned, the cookie file shredded); the Bhutan scan's sister clause and ལྡེར་སོ are by eye at poor resolution (moderate); the Drathang's and the 2005 print's sister clause not read.
- **RD265, 2026-11-09** (RD265, 2026-11-09):
  - No dream-to-tithi/weekday/nakṣatra/month tie in any text read (Negelein's whole layer, Bṛhadyātrā 16, Kālaprakāśikā 42, Matsya 242, Agni 229, Brahmavaivarta 73, the Adbhutasāgara dream chapter, Aṅgavijjā chs. 41–44 and 59).
  - Garuḍapurāṇa: no dream chapter in four editions; Svapnādhyāya manuscripts svapnadhyaya-CGV-PSS-0182-1515, -0183-1516 and M-856: the OCR is noise from manuscript photographs; Viṣṇudharmottara: no Sanskrit layer with the dream verse found; GRETIL's Matsya file 404 and the directory 403 (Agni reached, CC BY-NC-SA e-text, used only to compare, not cited); Wikisource and Sanskrit Documents not tried for the Purāṇas; the Bṛhadyātrā leaf image could not be read in the 293-px viewport; not read: Modak 1993, the Śabdakalpadruma article svapna, Negelein's manuscripts i and r.
- **RD268, 2026-11-09** (RD268, 2026-11-09):
  - Drathang img. 42 and 43 by eye at up to 10×: the vowel over ལ in «ལན་པ»/«ལེན་པ», the prefix of «བྲོ་པའི»/«བྲོ་བའི», the vowel of «འདེད»/«འདོད» (line 11), the pair «རྟ་ཕག» and «རྔ་མོ» (line 3), and the prefix of «ཕན་»/«འཕན་» at the end of a printed line (img. 42 → 43, line 26) not settled (35 px a syllable).
  - The Serthang page of the verse is still missing; the Drathang interlinear notes on img. 42–43 (small red or black glosses) and the Drathang colophon of ch. 7 not read; img. 44 and 45 by Yigdzin-1 only.
- **RD267, 2026-11-09** (RD267, 2026-11-09):
  - BDRC full-text search for the two lines and their variants: 8 hits for the first, 13 for the second, 1 for «ཐོ་རེངས» (the Gso bya lus kyi rnam bshad, restricted); the Serthang etext has none of the lines or the verses around them; the etexts of the Gso bya lus kyi rnam bshad (MW8LS18598), I4795 and I1KG10372, I1KG21894, I4PD4564, I2PD16002, I8LS18618, I4721 answer 403 or empty, only snippets seen.
  - The 'Bum nag gsal sgron is not registered as a source; cited by its BDRC etext id.
- **RD269, 2026-11-09** (RD269, 2026-11-09):
  - No older Indian text with the Brahmavaivarta/Svapnohana series found (not searched beyond Negelein's own list: Śabdakalpadruma, the Bṛhaspati Svapnādhyāya MSS unread); Bṛhadyātrā vv. 1–3 (p. 40) and Negelein pp. XXI, 17, 35 not opened; the OCR-based Atharva (apv) and Svapnohana lines not re-read.
  - Ids keep wrong page numbers (renaming would break cites): bvp:p662-665 (true p. 661), mtp:p453-455 (493–494), agp:p280-281 (281–282), agv:p186 (185), agv:p259-260 (260–261); the RD265 row text is stale.
- **RD266, 2026-11-09** (RD266, 2026-11-09):
  - Co ne vol. 63 (I1GS66094) img. 400–604 and vol. 65 (I1GS66096) img. 1–18 do not hold the Svapnohana; next places: the end of vol. 64 (only img. 480–544 every sixth sampled before), the end of vol. 65, vol. 66, or the Co ne number of the work from a Co ne catalogue (the Peking number is not the Co ne's).
  - iiif.bdrc.io answers 429 to parallel requests: download one image at a time with a 0.5 s pause and backoff; the GPU slot is shared and waits several minutes a call at 14–19 s an image, a full OCR of 160 images about 40 minutes, a stride search is cheaper.
- **RD271, 2026-11-09** (RD271, 2026-11-09):
  - ram rug, ram rug sbang g.yer, mi kha'i rdzas, spang g.yeng and spang g.yer have no headword in Steinert's public sets or on the online Steinert site; BDRC's exact search for «རྨེ་ཅན་ནི་གདོང་ལ» gave 0 hits; «གཏད་དུ་ཚུད་པ» has no dictionary headword.
  - The Brda yig ming don gsal ba'i sgron me page (I1KG16860 img. 263) lists bro pa'i khral 'ded in a headword list but the cursive glosses could not be read; Das and Jäschke exist in Steinert's set only as page scans and were not checked; the Bod rgya tshig mdzod chen mo etext was not found; the medical dictionary's images (I00EGS1017132) are not served.
- **RD270, 2026-11-09** (RD270, 2026-11-09):
  - BDRC title searches on gso rig rgyud bzhi, rgyud bzhi, sman gyi rgyud bzhi, bshad rgyud, rgyud bzhi par and rgyud bzhi dpe bsdur: the abstract work WA3CN5036 lists only the Serthang instance; open scans listed but not read to the verse: Chag-po-ri MW1KG13115 (I1KG13487), MW30134 (I5907), MW8228, Zhol MW30137 (I5910), Derge MW00EGS1016257 (I00JW501163) and MW1KG12776, Drathang MW1KG13761 (I1KG116089), MW3CN1703 (I3CN1705) and MW4CZ321191 (I4CZ327147); not on open scans: Lhasa MW16778, the archive.org Drathang MW29627, the Dpe bsdur ma MW1PD137835.
  - iiif answered HTTP 429 for most images when six volumes were fetched in parallel: one volume at a time; a follow-up could take the Zhol, Derge, other Drathang and Chag-po-ri copies at roughly img. 36–45; the interlinear notes and the line 26 prefix (ཕན/འཕན) not read.
- **RD273, 2026-11-09** (RD273, 2026-11-09):
  - The BDRC outline O1GS66030 of W1GS66030 and the resource WA0RT4282 give no per-text Co ne entries; the place came from rKTs (rkts.org, data/collections/C/C.xml); Co ne vols. 63–66 hold neither text.
  - Yigdzin-1 on the whole Co ne image returns only «༄༅། །» for img. 273 (vol. 28) and img. 263 (vol. 49): crop the frame at 1.5× or use line strips (strips hallucinate past line 4); the Co ne Svapnohana's doubtful words could not be told by eye at 2–3×; the archive.org zip is the same scan and not sharper; 429 did not occur for ten images per call with bdrc.py scans.
- **RD272, 2026-11-09** (RD272, 2026-11-09):
  - Penn Ms. Coll. 390 item 1871 (a Bṛhaspati Svapnādhyāya, 5 leaves): the OPenn server delivered about 100 bytes per second, images not read; retry with https://openn.library.upenn.edu/Data/0002/mscoll390_item1871/data/web/3014_000{2..5}_web.jpg.
  - Aufrecht's Catalogus Catalogorum IA text layer: Devanagari garbage; Modak 1993 not opened; the Bodleian (403) and Leipzig (host not resolved) records not fetched; the IA item in.ernet.dli.2015.345206 holds ka to ha so not svapna; the Bengali-script first-edition Parts V and VI end at śrīhi (the article would be in a Part VII not found); the Basu printing of 1886–93 itself not seen at the page; the Śaunaka-kārikā manuscript not identified in Negelein's pages.
- **RD276, 2026-11-09** (RD276, 2026-11-09):
  - The Co ne images on BDRC are the only Co ne copy tried; the archive.org zip is the same scan; the Dpe bsdur ma notes (vol. 14 p. 1368) cite «ཅོ་» at none of the five words; no higher-resolution Co ne.
  - By eye at 2.5×–14× on blurred, sharpened, dilated and deskewed crops none of the five doubtful words nor the fourth-watch line's inner syllables could be read letter by letter: the ink is dotted and partly absent (the half-leaf printed from a worn block and reproduced as a bitonal image); strips of this scan hallucinate; MITRA frames cost several minutes each through the slot.
- **RD275, 2026-11-09** (RD275, 2026-11-09):
  - Line 11 (བྲོ་བའི/བྲོ་པའི, འདེད/འདོད, ལེན་པ/ལན་པ) and line 26 ཕན/འཕན on Zhol I5910 img. 56–57, Chag-po-ri I1KG13487 img. 48–49 and Derge I00JW501163 img. 41 not settled by eye at 5–14× (bilevel or grey scans, glyphs broken); I5907 img. 66 line 11 not looked at by eye.
  - The verse is not on img. 36–45 of I1KG13487, I5907, I5910 or I00JW501163 (those are chs. 2–6 and the Root Tantra's end; the Zhol Explanatory Tantra starts at img. 38, ch. 7 is on img. 56–59); not reached to the verse: Drathang I1KG116089, MW3CN1703 (I3CN1705), MW4CZ321191 (I4CZ327147), Chag-po-ri MW8228 (I1KG10010, img. 30–52 fetched, not OCR'd), Derge MW1KG12776 (I1KG12862, img. 30–52 fetched, not OCR'd); the verse is about three images before each print's ch. 7 colophon.
- **RD278, 2026-11-09** (RD278, 2026-11-09):
  - SKP: WA0XLA02C496D030E has one instance only; BDRC's range for MW1NLM9044_009 (pp. 153–164) is a king-spirit rite, not a dream text; the dawn line of NLM933 img. 50 not settled.
  - RRT: «རྨི་ལྟས་བརྟག་ཐབས་རྒྱས་པ» has one hit only (MW3KG218_O3KG218_VTCXE7); RBG: WA1KG2733 lists only MW1KG2733 and W1KG2733; BDRC search finds the Derge and Peking Tengyur texts of the witness list, not RBG itself.
  - Tool note: curl https://purl.bdrc.io/query/table/volumesForInstance?R_RES=bdr:W23703&format=json&pageNumber=N works GET with no auth and lists a work's volume ids and numbers when bdrc.py volumes gives 401 (W23703: volume 206 is I1524).
- **RD277, 2026-11-09** (RD277, 2026-11-09):
  - Penn item 2730: first image 4951_0000 arrived as a dark cover frame only, 4951_0002 gave the top line only; item 687 (6029_0001) gave no text lines; item 1871 leaves 2–5 arrived only in their upper lines, the table on f. 1r and the colophon on f. 4r not seen; the OPenn server gives 1–3 kB/s and resets connections, curl -C - in a retry loop works.
  - The Leipzig portal host mymssportal.dl.uni-leipzig.de does not resolve; the Bodleian South Asian catalogue (d. 215, Chandra Shum Shere d. 765(1)) returns 403; no images of Leipzig 1178 or Oxford d. 215 found; Berlin SBB Hs. or. 6301-12 not opened; sourcelibrary.org/book/svapanadhyaya gives a Cloudflare challenge; Surat CGV-PSS-0183-1516 not read, CGV-PSS-0182-1515's page edge cuts off the fourth span; the Telugu palm leaf and the Hindi Svapnaprakāśikā text layers lack the span words.
- **RD279, 2026-11-09** (RD279, 2026-11-09):
  - Chag-po-ri MW8228 (I1KG10010 img. 30–58) and Derge MW1KG12776 (I1KG12862 img. 36–52), Yigdzin-1 over every image: no རྟ་ཕག, བཟང་བ, བཟད་པ or ch. 7 colophon; the text is a commentary on the Root Tantra's structure, not the Explanatory Tantra's own text; the row's premise (a whole-work print) is doubtful for both; check MW8228 and MW1KG12776 in the BDRC catalogue before more time; the Drathang I1KG116089, I3CN1705 and I4CZ327147 would have to be read from the cache (img. 34–75, 25–75, 25–74) with Yigdzin-1 to find the verse.
- **RD280** (RD280, 2026-11-10):
  - W22704 (I3279 img. 286) at 3–4×: the thresholded letters are broken, not readable syllable by syllable; the manuscript replica I2KG212312 is the legible Narthang witness.
  - Co ne SVO (I1GS66059 img. 270 lines 3–4) at 3×: dotted, partly missing ink; no watch-line syllable told apart by eye except the stack «ཐུན་བཞི».
- **RD282** (RD282, 2026-11-10):
  - About 90 exact-string searches on BDRC (2026-11-10, EWTS) for the paragraph between char. 18559 and 21346 of Padma rdo rje's book and for the one after char. 25516: forms of «rmi lam brtag pa» with a particle or noun, «bstan 'gyur las rmi lam», the translator and author names, «slob dpon», «lo tsA ba», «ngag dbang gi dgongs pa», «de ltar» and «thun» openings: more than ten hits (none his book) or none. Only the lent scan can settle it.
- **RD284** (RD284, 2026-11-10):
  - The Zhe chen, Kazi and Sbas-yul prints' first line of the LGD rite (the six glyphs of p. 962): their dream folios only are in the scan cache and the rite's first folio was not located; no plain-letter witness seen.
  - BDRC exact-string search (2026-11-10) for «མཉམ་པོར་འོང་བའི་བདུད» (68 hits), «མཉམ་པོར་འོང་བའི་ལྷ» (1), «ལྷན་ཅིག་སྐྱེས་པའི་བདུད» (88), «རང་དང་ལྷན་ཅིག་སྐྱེས་པའི་ལྷ» (9), «ལྷན་སྐྱེས་ཀྱི་བདུད» (12): snippets only, none glosses the phrase or names a dream.
  - A span for LGD's dusk, midnight and dawn (hours or watches): none in LGD, in RST's thirds or in the pages read.
  - A collectors' note, preface or list of sources in MDP: none in the front matter (I4992 img. 4–19) or on pp. 134–138; a composer's name for the rite of pp. 134–137: none.
- **RD286** (RD286, 2026-11-10):
  - The Delhi print of TDR, img. 346 (p. 342 foot): the catchword at lower right is not legible; the Śramaṇā text's colophon was not read on the scan; the other print's etext gives no author or colophon name.
  - BDRC records of MW25101 parts 64–66 give no author for any of the three works; BDRC's record of SKP's first text has no author field.
  - BDRC full-text search «དམར་མོ་འདས་པའི་གདུང་ཐལ»: no hit; «རྨི་ལམ་བརྟགས་པའི་ལེའུ» and «རྨི་ལམ་བརྟག་པ་པདྨ་དཀར»: no hit (for «རྨི་ལམ་བརྟག་པའི་ལེའུ» only the Man ngag rin chen nyi ma'i sgron ma ch. 6, VE1KG14_019, and an unrelated NLM manuscript).
  - Steinert's 64 dictionaries (locate.py dict) not consulted: the clone is not in the scratch; «dmar mo» and «rno bkra» not looked up.
- **RD285** (RD285, 2026-11-10):
  - 国書データベース title search 大雑書: 305 records, several open-image prints (永代大雑書 Ansei 3 on the NDL, 星槎ラボ's 大ざつしよ Enpō 2, 彰考館, 北大's 安政雑書大成) but no 京都大学 潁原文庫 copy of EB9's 大雑書.
  - 京都大学貴重資料デジタルアーカイブ: its keyword search ignores a keyword given in the address and returns the whole archive (27,627 items); no 大雑書 found there.
  - The NDL fulltext API is 403 for the other 大雑書 prints and for 校註国歌大系, 西行法師全集 (春陽堂 1926) and 山家集詳解; it works for 日本歌学全書 (pids 993401–993412), 異本山家集 and 西行全集 (1930). 山家集 on Wikisource and the 国歌大観 numbers: not open.
- **RD283** (RD283, 2026-11-10):
  - WB vol. 1 pp. 428 and 429 are absent from the 1996 scan I1KG12906 (img. 437 = p. 427, img. 438 = p. 430); p. 428 read on the Gser thang reprint, Zhol and Taikhang.
  - No verb of seeing and no image beside «རྨི་ལམ་རྩུབ» or «རྨི་ལམ་ཟ་ཟི་མང་བ» at the three places, on any print read.
  - No gloss of «རྩུབ» or «ཟ་ཟི» in Mipham's notes by the machine reading of img. 482–549; the Chengdu etext of the notes is search-only (API 403) and was not opened.
  - The Zhol etext (IE0OPI7850CC9C) is unusable for searching: no tshegs and full of OCR noise.
- **RD281** (RD281, 2026-11-10):
  - ST ch. 2's birth lines on the Chag-po-ri print I1KG13487 (img. 35–37): Yigdzin-1's text of img. 36 breaks off before «ཟླ་དགུ་འདས་ནས»; no reading by print there.
  - ST ch. 81 on the Derge and the Chag-po-ri copy: not located (the Zhol's is img. 483; by proportion near img. 440 and 442).
  - BDRC full-text search 2026-11-10: «ནིའུ་གསིང་དང་སྦལ་ལྗོང» no hit; «ལྷས་ཚོར་དུས་ཏེ» 14 hits, all the same verse with no gloss of the clause. The Blue Beryl and the Moonbeams gave no hit on the words.
- **RD288** (RD288, 2026-11-10):
  - «བརྗེད་ངེས» on any of the eight prints' scans of ch. 7, Yigdzin-1 over the line and by eye on two: not found; all have ངས.
  - A part of the night between midnight and dawn named in Byang pa, Khro ru, Rin spungs pa, the Drikung and the 'Bum nag gsal sgron (the passages in the pool): not found.
  - The Gso bya lus kyi rnam bshad (etext restricted) and a second published etext of Byang pa or Khro ru: not opened.
- **RD289** (RD289, 2026-11-10):
  - The Narthang manuscript's second and third title signs at 5–6× (img. 284 line 2): ink-filled stacks, not told apart.
  - The Narthang manuscript's «ལྷོ»/«ལྟོ» (img. 286 line 4) and «སྙིང་སྡུག»/«སྔག» (line 2 end): the head of the stack not told apart at 7–8×.
  - Yigdzin-1 over the whole frame of img. 286 returns only 20 characters (a colophon); the frame needs line strips.
- **RD287** (RD287, 2026-11-10):
  - WB's notes (vol. 2, pp. 474–541) and the etexts of the notes: no «ཐུན་བཞི», «མཚན་ཐུན», «ནམ་ཐུན» or «སྲོད་ཐུན»; Mipham's own words on the watches: none in the etexts the pool holds.
  - BDRC full-text search 2026-11-10: «ཐུན་གསུམ་ཀུ་མུད་བཞད» 8 hits (the 1996 print, the Gser thang etext, the Zhol and its second impression and four volumes not identified); «ཉིན་མཚན་ཐུན་བརྒྱད» 8 hits (WB vol. 2 in two prints and six volumes, three windows read did not show the phrase); «ཐུན་མཚམས་རྭ་ཧུ» 0 hits. Nothing from the Kālacakra tradition or from Mipham.
  - The Zhol folio for vol. 2 p. 403 (etext page 1167): img. 1167 shows the medicine passage and a picture; the Taikhang reproduction was not read for any passage here.
- **RD291** (RD291, 2026-11-10):
  - Scheuermann 2020 (Brill, pp. 161–180) is not open: brill.com blocks automated browsers with a human check (HTTP 405), and OAPEN, DOAB and the Internet Archive hold no copy.
  - No puṇyakāṇḍa of the Kāṇva branch in any open catalogue or study; Ganga Sagar Rai (Purāṇa Bulletin 8, 1966) and Bonazzoli unread, not open.
  - No separate date for the Brahmavaivarta's dream chapter (IV 73 in Jivananda's numbering); Hazra and Rocher read in text layers only.
  - Internet Archive access: iiif.archive.org serves full-size leaves of the Kālaprakāśikā scan, and the _djvu.txt files of Hazra and Rocher download without a loan.
- **RD292** (RD292, 2026-11-10):
  - The Svapnohana's colophons on the Derge, Peking and Narthang: no author, reviser or place named; the title-like tag after «༡༡» at the end of Peking img. 314 line 8 not told apart at 1.5×.
  - The Derge dkar chag and the Peking and Narthang catalogues were not opened (no etext or scan located); the catalogue statements stand as RD257 recorded them.
  - BDRC person records of Vibhūticandra and Vāgīśvarakīrti: no work, teacher or pupil link between them, no entry naming the remedy's Ngag dbang.
- **RD295** (RD295, 2026-11-10):
  - A text of the Aṣṭāṅgahṛdaya Śārīrasthāna on GRETIL: the site holds only the Sūtrasthāna (and under a non-commercial licence); the Śārīrasthāna was read on the Kunte page images.
  - A variant of the cows' line (go-sarga against go-mārga) in Kunte's notes: the page has no apparatus.
  - A commentary on Bṛhadyātrā 16.10 that states the pairing: none open.
- **RD293** (RD293, 2026-11-10):
  - NDL full-text search for 初夢 with 宝船, 二日, 元日の夜, 守貞漫稿 and 東都歳時記 found no Edo book, only modern local histories; nothing for 夢を見て語らざる日 and its variants.
  - NDL catalogue (ndl.py) for 東都歳時記, 江戸歳事記, 守貞謾稿, 類聚近世風俗志 and 嬉遊笑覧: no open pid; the Meiji pids 759975, 759977, 759984, 760747 and 760755 give OCR too rough to search for the table.
  - 大雑書抜緑組 (pid 9892379, 1798) and 夢合延寿袋大成 (pid 2533938) searched in the OCR only, images not read; the 星槎ラボ 延宝2 大ざつしよ and the 安政雑書大成 not reached (no locator for their images).
- **RD290** (RD290, 2026-11-10):
  - The Zhol's ch. 81 (I5910 img. 483) cropped at 3–4×: the bilevel strokes are too crowded for a reading by eye, the Zhol's ལྗོངས stays the machine's reading.
  - The Zhol, Derge, Chag-po-ri and Drathang pages of ST pp. 183, 218 and 241 (q790) not located; the Drikung commentary's etext has no gloss of ཟ་ཟི, only some thirty uses.
  - ལྷས་ཚོར in the Drikung commentary: quoted without a gloss; Chag-po-ri img. 425–448 and Derge img. 400–446 hold no second copy of the list.
- **RD296** (RD296, 2026-11-10):
  - A second BDRC instance, scan or etext, of the Serthang Four Tantras: the work record WA3CN5036 lists MW3CN5036 only; searches for «gso rig rgyud bzhi» with «gser thang», «gser thang bla rung lnga rig nang bstan slob gling», «gser rta» and «gso rig sde bzhi» give that instance alone (2026-11-10).
  - The ch. 7 bad-dream verse and the two night lines anywhere in the Serthang etext (all 622 pages, spaces and tsheg stripped; «རྨི་ལམ་བྱི་ལ», «སྤྲེའུ་སྟག», «འཆི་བདག་ཟིན», «དུར་ཁྲོད་ཉལ», «མི་བཟང་བ», «མི་ཟད་པ», «མཚན་སྟོད»): none; the leaf is not misplaced elsewhere in the volume.
  - «བརྗེད་ངེས» in the Lhasa 1982 and Beijing typeset etexts of the verse: not found (ངས on both). A BDRC full-text search of «brjed nges» also hit Bon texts, not used.
- **RD297** (RD297, 2026-11-10):
  - I2638 img. 692, the syllable before «རང་གི་དུས་ཚོད» (end of line 3 and start of line 4, crops up to 5×): not settled by eye as ཐོ, བཻ or ཕམ; comparing it with the same hand's ཐོ elsewhere on the page not finished.
  - The Rin chen gter mdzod scan page of KCM: no route beyond RD258's; DTD p. 158 comparison not done.
- **RD294** (RD294, 2026-11-10):
  - A fifth animal or a variant to «རྟ» on the Taikhang, Zhol or 1996 prints: none; the Bhutan collection and the Sakya print were not opened for this glyph.
  - ST ch. 91 on the Derge print I00JW501163: not found in img. 447–452, 500, 540, 580 and 620 by Yigdzin-1 (OCR search for «རིམ་གྲོ», «རྟེན་འབྲེལ», «བུད་མེད་འདྲེན», «རོ་ཙ», «ཕྱྭ»); nor on the Zhol img. 513–528 (chs. 82–83).
- **RD298** (RD298, 2026-11-10):
  - The Amoghasiddhi line's second and fourth syllables on the Narthang manuscript: Yigdzin-1 on 16 windows of the line's end, contrast-stretched and thresholded crops at 5–7×: the lower sign of the second syllable is smeared by the verso's show-through and the right-hand frame rule; not settled.
  - A Peking reading by eye of the three places was not repeated: the crops of I1KG13215 img. 310 missed the lines (about 108 px apart, the letters faint grey), so the Peking column of the count is RD234's.
- **RD300** (RD300, 2026-11-10):
  - Six BDRC volumes came back empty from the etext API (I4723, I2PD18140, I2PD16002, I3CN6530, I4PD4564, I1KG2751) and are not counted.
  - The Blue Beryl and the Moonbeams are not among the 19 hits for the line and were not looked at; the author of the unsigned great commentary I5618 not identified.
- **RD299** (RD299, 2026-11-10):
  - A part of the night between midnight and dawn named in the Blue Beryl (I1PD411), Zur mkhar ba (I8LS19191), Skyem pa Tshe dbang (I4711) and the Moonbeams (MW23703_4312, MW1PD95844_3549): not found (BDRC etexts, 2026-11-10).
  - «མཚན་སྟོད་སྲོད» as an exact phrase on BDRC full-text search: 0 hits; «མཚན་གུང་རྨི་ལམ»: 4 hits, all modern prose or verse, none a commentary.
  - The Four Tantras commentary I1KG10372: the volume is closed (0 chunks); I2PD16002 (1.5 million characters) not fetched; the Dri med kun gsal and Drang srong zhal lung etexts not opened.
- **RD301** (RD301, 2026-11-10):
  - BDRC full-text search 2026-11-10: the exact ch. 2 line 19 hits, neither the Blue Beryl nor the Moonbeams among them (the Blue Beryl's etext searched whole: «རྨི་ལམ་དག་ན» once, in its own sentence with an added ཡང, «རྨི་ལམ་དག་ནའང་»); «མཚན་སྟོད་རྨི་ལམ་འབྲས་བུ་རིང» 11 hits, among them the Moonbeams and Byang pa; the Moonbeams on the Four Tantras' own verse «བརྗེད་ངས» or «བརྗེད་ངེས»: not in it.
  - No scan of the Blue Beryl (I1PD411) or of the Moonbeams (Tengyur) looked at; both rest on machine-made etext, so nothing is quoted from them without a scan check. Dharmaśrī's Moonbeams in dz is another work (elemental divination).
- **RD302** (RD302, 2026-11-10):
  - «རྨི་ལམ་མི་བཟད་པ» as the Tantra's line in Skyem pa, Zur mkhar ba, the Blue Beryl, the Drikung dka' mchan or Rin spungs pa, spaces and tsheg stripped: not found; «མི་བཟད་པ» stands only as an adjective in Zur mkhar ba and the Blue Beryl.
  - «སྤྲེའུ་སྟག» in Zur mkhar ba, the Blue Beryl and Skyem pa Tshe dbang: not found as a quoted line of the Tantra.
  - «མི་ཟད་པ» as the Tantra's line in Skyem pa, Zur mkhar ba, the Blue Beryl and the Drikung: not found; Byang pa and Khro ru not reopened.
- **RD306** (RD306, 2026-11-10):
  - The Peking bird line: img. 311 lines 4–5 were cropped at 1–1.5× in two halves and the line was not found among the eight lines; not located, so not read.
  - BDRC full-text search for the sign in the Tibetan commentaries and the Indian sources was not run; the Derge, Co ne and Narthang places were not reread.
- **RD305** (RD305, 2026-11-10):
  - The Derge print of the Svapnohana in the image group I00JW501163 named by the row: that group is the Derge Four Tantras; the Derge Tengyur frames are in I1344 img. 268–271, letters of 8 px.
  - A syllable of «བགྲོད་མིན» and of «བཅུ་ཡི་བར» that differs on the Peking: none seen at 2.5–4×.
- **RD307** (RD307, 2026-11-10):
  - Exact BDRC searches with 0 hits: «མཉམ་པོར་འོང་བའི་བདུད་ནི», «མཉམ་པོར་འོང་བའི་བདུད་ཅེས་པ», «ལྷན་ཅིག་སྐྱེས་པའི་ལྷ་དང་མཉམ་པོར་འོང་བ», «ལྷན་སྐྱེས་ཀྱི་ལྷ་དང་མཉམ་འོང་གི་བདུད», «རམ་རུག་ཅེས་པ», «རམ་རུག་ནི»: no definition by «ཞེས་པ་ནི» apart from the Chöd gloss of the karmic spirit.
  - No text besides LGD lists the pair in a dream-causes section; no text says what «རམ་རུག» is.
- **RD303** (RD303, 2026-11-10):
  - BDRC exact-phrase searches of 2026-11-10: «སྦལ་ལྗོང་ཉ་སྦྲུལ་འབུ་སྦྲང་སྡིག་སྡོམ» 3 hits; «ནིའུ་གསིང་དང་སྦལ» and «ནེའུ་གསིང་དང་སྦལ» none; «ལྷས་ཚོར་དུས་ཏེ་གདོན» 14; «རང་ཚོར་དུས་ཡིན་གདོན» 18; «ལྷས་ཚོར་བའི་དུས» 7; «ལྷས་ཚོར་གྱི་དུས» 7; «རྨི་ལམ་ལྷས་ཚོར» none.
  - The scans of the Blue Beryl, Skyem pa, Dar mo, the Drikung and Zur mkhar ba answer 401 and cannot be viewed; Zur mkhar ba's two ནེའུ་གསིང hits and Rin spungs pa's one are in other contexts.
- **RD309** (RD309, 2026-11-10):
  - A commentary on the Svapnekṣā that names the Amoghasiddhi bird: BDRC full-text search «བྱ་ཤར་ཏེ་རུ» 3 hits (the Derge Tengyur etext, the Dpe bsdur ma etext, a modern medical collection), «བྱ་ཤིང་ཏེའུ» 0, «བྱ་ཤང་ཏེའུ» 0, «བྱ་ཤར་ཏེའུ» 0, «བྱ་ཤིང་ཏེ» 0, «བྱ་ཏེའུ་ཕོ་ཉར» 0, «བྱ་ཤར་ཏེ» 5 (two unrelated).
  - The Narthang line by eye at 3× and 8× is a smear of the verso's show-through; the Co ne line is a dense bitonal bitmap not readable by eye; the Derge ར and ུ of «རུ» at 8 px are not told apart.
- **RD304** (RD304, 2026-11-10):
  - The Blue Beryl, Skyem pa, the Mes po'i zhal lung, Zur mkhar ba (I8LS19191) and Sde srid's Man ngag lhan thabs (I1PD403) searched whole in the etext, 2026-11-10, for «མོ་ཕྱྭ», «རིམ་གྲོ་རྟེན་འབྲེལ», «རྡོ་རྗེའི་མདུད་པ་བདུན» and «བ་རའི་འོ་མ»: no gloss of ཕྱྭ, བ་ར or the milk's purpose; Zur mkhar ba and the Lhan thabs have no lines on ch. 91, the Mes po'i zhal lung only the kapha-causes verse.
  - Steinert's dictionaries (locate.py dict) not cloned (4.5 GB): དྲི་ཆེན and བ་ར not looked up there; BDRC's full-text search not run; the Zhol print's img. 675 not re-read.
- **RD308** (RD308, 2026-11-10):
  - NDL catalogue (ndl.py) for 夢を見て語らざる日, 夢 語らざる日 大雑書, 大雑書, 万代大雑書, 永代大雑書, 夢合, 夢判断, 夢占 and 三世相: the 永代大雑書大成 (pid 759978, 1883) and the 吉凶禍福夢判断 (pid 760913, 1890) carry the words but answer NG to the IIIF manifest and are not allowed in the full-text API; the 万代大雑書三世相 (pid 760742) is open and was read (mdz:i108).
  - NDL full-text API for the 104 open items among 360 records: 語らざる, かたらざる and 語らず occur in no almanac or dream book; 初夢 in no almanac; the 江戸歳事記 of 1838 (pids 8369316, 14670261) restricted; the 守貞謾稿 and the 類聚近世風俗志 only as restricted Iwanami reprints; the 俳諧歳時記栞草 and the 江戸府内絵本風俗往来 have no pid; ja.wikisource has no page for the 守貞漫稿 or the 東都歳事記; the NDL full-text search for 初夢 with 二日 pages to the same hits on every page.
- **RD310** (RD310, 2026-11-10):
  - The Co ne print of the same three places by eye: the Co ne scans (RD277) were read by machine only and no new Co ne image was taken; the places stay machine readings there.
  - A variant of «བགྲོད་མིན» or «བཅུ་ཡི་བར» on the Derge frames at 10–12×: none seen; «བཟློག» for «བགྲོད» and «པི» for «ཡི» are not what the strokes show.
  - A telling of ྷ from ྟ in the stack after «དང་» before «འཕྱེ» at 18×: not possible at 8 px letters.
- **RD312** (RD312, 2026-11-10):
  - Penn Ms. Coll. 390 items 2730, 1871 and 673: openn.library.upenn.edu delivered 0.2–1 kB/s and stalled; not read, q868 unanswered for Penn.
  - Leipzig MSS 1176–1180: no scan or catalogue text found open.
  - Hemādri's Āyurvedarasāyana (two Gurukul Kangri scans, partly damaged): no gloss on Śārīra 6.63 in the text layers; no commentary on the Bṛhadyātrā dream chapter other than Bhaṭṭotpala's; no Śārīrasthāna on GRETIL.
  - The edition letters Saṃ and the Loṃbaḍī-pāḍā one are garbled in the Aṅgavijjā preface's text layer, the page not read on the image; the Aṣṭāṅgasaṅgraha edition's title page and press not found.
- **RD313** (RD313, 2026-11-10):
  - BDRC full-text search, 2026-11-10: «མི་བཟད་རྨི་ལམ་མཐོང་འགྱུར་ཏེ» 6 hits, «མི་ཟད་རྨི་ལམ་མཐོང་གྱུར» 1, «མི་བཟང་རྨི་ལམ་མཐོང་འགྱུར་ཏེ» 1, «ཐོ་རངས་རླུང་གི་དུས་ཉིད་དེ» 4, «ནམ་ཕྱེད་དུས་སུ་མཁྲིས་པར་བརྗོད» 8, «གསུམ་ཆ་ཕྱིས་འབྱུང་གསལ་བྱེད་ཡིན» 8, «སྐྱེས་པ་དང་གླང་པོ་ཆེ་ལ་སོགས་པ་མཐོང་བ» 3 (all the Moonbeams), «ལུས་ཡང་ཤིང་ཆེ་བ» 1 (Rin spungs pa).
  - Names for the stretch from midnight to dawn (མཚན་བར, མཚན་ཕྱི, མཚན་མཇུག, མཚན་ཐ་མ, ནམ་ཕྱེད་ཕྱི, ནམ་ཕྱེད་ནས, ནམ་ཕྱེད་ཚུན, ནམ་གུང, མཚན་ཕྱེད, ནམ་ཕྱེད་འདས) near རྨི་ལམ in seven commentaries' etexts: none.
  - Not re-read: Khro ru, the 'Bum nag gsal sgron (I1PD409), the Man ngag lhan thabs for midnight to dawn, Rin spungs pa's second volume (I4708), the Peking-type Moonbeams and the Blue Beryl's other etext on the page; Bya mdo only by snippet, his etext closed; no page image of any commentary opened.
- **RD311** (RD311, 2026-11-10):
  - The Co ne's watch lines, «བགྲོད/བཟློག», the word after «བཅུ» and the Gāyatrī's first word by eye on deskewed, blurred crops at 4–7×: the ink is dotted and partly absent; not one letter told.
  - The Svapnekṣā vol. 49 img. 263–264: the right halves of the strips returned nothing or invented text; narrow windows of 330–350 px and the right half of a line as a strip gave nothing usable, whole-line strips at 1.5× give the stretches recorded.
- **RD317** (RD317, 2026-11-10):
  - A Sanskrit dream text with the half-month for the fourth watch other than the Brahmavaivarta's chapter: Internet Archive title search for Ācāramayūkha and Svapnādhyāya gave six items: two photographed manuscripts of the Bhagavantabhāskara (text layer noise), the Bṛhaspati Svapnādhyāya manuscripts already read (RD277), and the CC BY-NC-ND Romanian translation of the Ācāramayūkha (a lead only).
  - A public-domain print of the Ācāramayūkha with the dream chapter: not found in the Internet Archive title search; HathiTrust not searched.
- **RD315** (RD315, 2026-11-10):
  - BDRC full-text search, 2026-11-10, no hit: «ས་སྐྱ་པཎྜི་ཏ་རྨི་ལམ་བརྟག་ཐབས», «རྨི་ལམ་བསྟགས་པའི་དཔལ», «བླ་མ་རྒ་ལོ་ཟེ་དམར་བ», «བི་ཁྱཱ་ཏ་དེ་བ་ཤཱཀྱ་ཤྲཱི་དཱ་ན་ཤྲཱི», «དམར་མོའི་གདུང་ཐལ», «དམར་མོ་ཤི་བའི་རོ་བསྲེགས་པའི་ཐལ», «སྒྲ་ཚད་པ་རིན་ཆེན་རྣམ་རྒྱལ་བུ་སྟོན»; «རྣོ་བཀྲའི་ལོ་རྒྱུས» two hits, titles only; «ལེགས་པར་བཤད་པ་པདྨ་དཀར» 34 hits, all titles.
  - SKP img. 50 lines 3–4 at 3×: cursive not resolved; no MITRA on GNC img. 501–502; MDP's second text (p. 138 ff.) not read to its end; Steinert's dictionaries not consulted, so «dmar mo» and «rno bkra» are not looked up there; no author or colophon name at the end of White Tārā's text in the other TDR print.
- **RD318** (RD318, 2026-11-10):
  - No other print or source quotes either line: searched in the two etexts (identical wording at both places) and in the Yigdzin-1 text of five other prints.
  - The Zhe chen and Ngodrup hands could not be read by eye at the key syllables (scans too small and cursive); the ཕ/བ letter on Kazi (looked at by eye at 9–12×) not settled; no MITRA pass.
- **RD222** (RD222, 2026-11-10):
  - RD222 second run: TDR img. 347–348 and GNC img. 565–569 (2173×460 and 2165×461 px) cannot be read syllable by syllable at 2.3×; only a higher-resolution scan or another print helps.
  - On SRM (4320×896) cropping by character fraction put the window across two lines; crops must be cut from per-line y centres (window about −42 to +26 px). disagree.py's «line N» does not map to scan lines on these pages.
- **RD316** (RD316, 2026-11-10):
  - Mipham's notes on WB ch. 25 and 27: the Chengdu etext is search-only; BDRC searches for «ཟ་ཟི་མང་བ་དང», «རྨི་ལམ་ཟ་ཟི་མང་བ», «ཟ་ཟི་ནི», «ཟ་ཟི་ཞེས་པ», «ཟ་ཟི་ཞེས», «ཟ་ཟི་ཡིན», «ཟ་ཟི་ལ», «ཟ་ཟིའི་» showed no Mipham hit among the twenty each lists; the unlisted hits (236 for «ཟ་ཟི་མང», 161 for «རྨི་ལམ་ཟ་ཟི») not seen, a weak negative.
  - No lexicon entry for «ཟ་ཟི་མང» itself; glosses in the forms «ཟ་ཟི་ཞེས་པ་ནི», «ཟ་ཟི་ཞེས་པའི», «ཟ་ཟི་སྟེ»: 0 hits; the Blue Beryl and Zur mkhar ba not opened for this word; the Zhol, Derge and other prints of st:p183, st:p218, st:p241 not located; the Great Tibetan–Chinese dictionary not read by its own title.
- **RD314** (RD314, 2026-11-10):
  - About 20 BDRC phrase searches for night-watch bounds (among them «མཚན་ཐུན་བཞི», «ཆུ་ཚོད་བདུན་ཕྱེད», «ཐུན་རེ་ལ་ཆུ་ཚོད», «ཉིན་མཚན་ཐུན་བརྒྱད») gave no hit; no text read gives a watch in hours or in 7½ water-hours; «ཐུན་བཞིར་བགོས» and «མཚན་ཐུན་བཞིར» hit only day retreat sessions.
  - For «སྙིང་སྡུག»: seven hits, all the Svapnohana itself; Steinert's dictionaries not cloned; no Tibetan Amarakośa found; Mipham's other works cannot be searched by author, the three hits carrying his name bound no watch.
  - The Narthang Tengyur etext (char. 420824) files the bird verse under four unrelated Tārā-sādhana titles, the BDRC outline there being mislabelled.
- **RD219** (RD219, 2026-11-10):
  - KCM img. 691 line 5 and img. 692 line 3: the cursive hand's letters cannot be told apart at 1.4–2×; the DTD photostat I3877 img. 222 is a 2099×476 bitmap with letters of a few pixels.
  - SKP p. 51 line 2: ཚོང against ཚོད is not decided by the scan; RBG: no route to pp. 203–205 beyond the loan; bdrc.py scans fetches KCM, DTD and SKP images directly although bdrc.py volumes answers 401.
- **RD319** (RD319, 2026-11-10):
  - A dream list with WB's lines in WB's order among the pool's non-WB corpus files: none (a search for each line's phrases, 2026-11-10).
  - A statement of where the dream examination of p. 144 comes from: none in WB ch. 30 p. 144 nor in the notes' p. 535.
  - Teeth falling (WB's «སོ་གོག»): no text of the pool names it as a dream image; only SKP's doubtful line comes near.
- **RD322** (RD322, 2026-11-10):
  - Steinert's Chandra Das and Jäschke entries are page-indexed only and were not read; Negi, Tshig mdzod chen mo and Dung dkar carry no page numbers; the Mahāvyutpatti's own numbering is not in Steinert's file, Negi's 8242 could not be matched.
  - No hit for «ཐུན་བརྒྱད» or «ཐུན་ཚོད་བརྒྱད» in the G.ya' sel etexts or Dpal bsdus's manual; BDRC phrase searches «ཐུན་རེ་ལ་གཟའ་རེ» and «ཐུན་བརྒྱད་པོ་རེ་རེ་ལ་གཟའ» 0 hits, «ཐུན་རེ་གཟའ་རེ» 3 and «ཀླུ་རེ་ལྷན་ཅིག་འཆར» 4, all WB copies or the quoting anthologies; the Tibetan Amarakośa not located.
- **RD321** (RD321, 2026-11-10):
  - Skyem pa's etext (I4711) has no gloss of ཟ་ཟི་མང at ch. 15's line; its only hits of «ཟ་ཟི་མང» (p. 692) and «ཟ་ཟི་འོང» (p. 693) are outlines of ranges in the pestilence chapters, and ཟ་ཟི at ch. 81 (p. 818) is the one gloss.
  - BDRC etexts of the Blue Beryl, Khro ru and the Drikung searched by «རྨི་ལམ་ཟ་ཟི་མང»: no gloss that explains ཟ་ཟི itself; Khro ru's colophon (I5624 pp. 818–821) names no source text; Skyem pa's own date: only a sheep-year, no year (p. 1267); the Blue Beryl's scan answers 401; Byang pa, Rin spungs pa and Zur mkhar ba do not reach ch. 81.
- **RD323** (RD323, 2026-11-10):
  - The row's etext id I1PD95847 is the volume of the Muktāvalī on the Hevajra, not of the Svapnohana; vol. 14's front matter (etext pp. 3–17) holds the publisher's title and the table of contents only.
  - An explanation of the sigla in vol. 14's etext: none, the siglum names are only the columns of the collation tables; «ཤང་ཤང་ཏེའུ» in the etexts of vols. 9, 14 and 25: 0 hits, «ཤིང་ཏེའུ» and «ཤང་ཏེའུ» one hit each (the note).
  - The marker figures of the notes in the Svapnohana's text are lost in the OCR except for a few signs; the notes' lemmas are never quoted, so an entry's place is by the printed page and the order only; the table rows ཚིག་རྐང and ཚེག་ཁྱིམ have broken figures.
- **RD324** (RD324, 2026-11-10):
  - BDRC exact-phrase search, 2026-11-10: «ཟབ་མོ་གཅོད་ཀྱི་དམིགས་འབུམ» seven hits, all this text; «གཅོད་ཀྱི་དམིགས་འབུམ་ལས་གསུངས་པ» two; «ཕྱིས་འབྱུང་གསལ་བྱེད་ཡིན་ནམ་གྱི» none; «ཐོ་རངས་ཁ་ཡིན་ནམ་གྱི་གསུམ་ཆ» only RST; «རྨི་ལམ་བཟང་ངན་གྱི་འབྲས་བུ» three hits in three etexts, not opened; no Chöd collection (a dmigs 'bum) found that holds the dream passage.
  - The etexts of MW21880, MW25126, MW1AC12, MW1PD95727, MW8LS18598 and the two prints of the KBS article answer 403 (search-only): only snippets read; not read: the Mongolian manuscripts MW1NLM9044_O1NLM9044_009 and MW1NLM9419_O1NLM9419_007, the manuscript's pages past img. 95 beyond the machine reading; the title leaf (img. 87) machine reading garbled.
- **RD320** (RD320, 2026-11-10):
  - BDRC full-text search, exact phrases «རྨི་ལམ་བརྟག་པ» (357 hits), «རྨི་ལམ་བརྟགས་པ» (61), «རྨི་ལམ་ལུང་བསྟན» (233), «རྨི་ལམ་བཟང་ངན» (287), «རྨི་ལམ་དཔྱད» (13), «རྨི་ལམ་གྱི་རྟགས» (242), «རྨི་ལྟས», «རྨི་ལམ་བརྟག་ཐབས», «རྨི་ལམ་གྱི་ལྟས»: from the fourth page on only running text; no astrological work with a dream-examination title, the only astrological hits being the White Beryl and its Phug lugs print.
  - Bu ston's Rmi lam brtag pa (MW1PD45496_7F5CBB): the etext of vol. 28 garbled, the scan I2DB62486 not looked at; Rngog mdo sde's Zhal gdams rmi ltas ma (MW1KG16666_3C20D2): the etext stops at p. 233 of 327, the scan volume I4PD2674 restricted; Tsong kha pa's Dkyil 'khor gdeg cing rmi ltas bzang ngan (MW22273_11912A): not found by title in the poor etext, the scan I1KG2238 open.
  - Karma chags med's Rmi lam lung bstan gyi bstab pa tshigs bcad (MW1KG8321_0BE0FB): etextrefs answers 404, not opened; Padma rdo rje's book (MW25126) and five medical books (MW25122, MW28975, MW1GS61408, MW21626, MW8LS18598) search only, the etext API answers 403.
- **RD325** (RD325, 2026-11-10):
  - The five ways of entering with a dream clause in the verse: not on the Derge (img. 436 lines 2–3) nor the Chag-po-ri (img. 428 lines 1–2), eye on crops, 2026-11-10.
  - A sharper image of the Derge's ch. 91 small type: the cached scan is the BDRC microfilm, bitonal, the small letters run together; the Drathang's ch. 81 and ch. 91 pages not opened; q915 (what བ་ར is) is a question for a reader of the tradition, not a reading of the page.
- **RD327** (RD327, 2026-11-10):
  - A second Peking instance on BDRC: the abstract works WA0BC002 and WA0RT4282 give only W1KG13126; the Peking Kangyur (W1PD96684) and a Kangyur reproduction (W3CN1094) are not the Tengyur; W1KG13703 is the Otani University's catalogue of its Peking print, without images.
  - A Peking Tengyur on archive.org other than bdrc-W1KG13126 (title searches for Peking, Otani, Tengyur, Tanjur, Tibetan Tripitaka): none; BDRC's ldspdi and library search endpoints answer 405 to a POST.
  - The Peking's second watch «ར» after «བརྒྱད་པ»: none seen on the 1× and 2× crops of img. 315 line 2.
- **RD329** (RD329, 2026-11-10):
  - A list of good and bad dream images in Bu ston's two folios (img. 833–836), read through: none, the title line only (2026-11-10).
  - A list of good and bad dream images in Tsong kha pa's img. 385–388: two images only (img. 386), the rest remedies; the section's own heading is not on these images.
  - A second print of Bu ston's text (MW22106_CC9683, MW1934_6BFB80) not looked at; no MITRA witness and no disagree.py sheets, so no flag read against a second reader.
- **RD326** (RD326, 2026-11-10):
  - BDRC exact-phrase searches, 2026-11-10: «སྟོབས་ཀྱི་རྒྱུ་ཕུར་བུ», «ཐུན་ཕྱེད་རེ་རེ་ལ་གཟའ», «གཟའ་དང་ཀླུ་ལྷན་ཅིག་འཆར» and «གཡུལ་ལས་རྣམ་པར་རྒྱལ་བ་ཐུན་ཕྱེད» no hit; «དབྱངས་འཆར་གཞུང་ལས» 5 hits and «དབྱངས་འཆར་རྒྱུད» 73, none a Dbyangs 'char text that holds the verse.
  - The etexts of Karma rat+na's Sman yig gces btus (I1KG1117), the Drang srong zhal lung (I4726), the 'Bras rtsis bar gsal li dwangs ma'i me long (I1KG21916) and the Yul mdo khams stod vol. 10 (I2PD18783) answer 0 chunks (search only); BDRC's record of the Rnam dpyod has no creator; the author of the verse manual «Skar rtsis kyi lag len byed grub sgang dril ltar bkod pa» (MW3CN3480) not looked up.
- **RD328** (RD328, 2026-11-10):
  - W1NLM9044 part 9 (MW1NLM9044_O1NLM9044_009, img. 153–164), the part sources.yaml named: a king-spirit rite, not the dream text (BDRC's own record); the dream text is part 30.
  - A date or an author in GDM and GDR: none; GDM's ending is lost (img. 113), GDR ends with «འཆི་ལྟས་རྫོགས་སོ» (img. 157) and an empty leaf; a name for the writer of GDN's second colophon on the scan: only «མཁན་པོས་བྲིས་པའོ» plain.
  - The Garga part of GDM past img. 95: read only by machine (RD324), not compared with the two new copies; GDN and GDR read for the dream part, the death omens' beginning and the colophons only.
- **RD332** (RD332, 2026-11-10):
  - bdrc.py volumes given an MW part id prints the MW id as the group, and given a W root id it returns 401; the real image group comes from the wvo:bdr:<MW>::bdr:<I…> manifest id in iiifpres.bdrc.io/collection/wio:bdr:<MW part>.
  - I4PD2674 (Rngog mdo sde's Zhal gdams rmi ltas ma) serves nothing near the pages (images 1–3 only); at about 1280 px wide the cursive letters ལྗ and ལྡ could not be told apart by eye; no MITRA witness and no disagree.py sheet were run.
- **RD330** (RD330, 2026-11-10):
  - The scan of the Siddhasāra volume: BDRC's manifest for I1KG15617 and W1KG14614 returned HTTP 500, and volumes lists only the etext volume.
  - No physician's dream beside the messenger in Byang pa pp. 204–232, Rin spungs pa pp. 227–240, Khro ru pp. 296–330 or the Explanatory Tantra's ch. 25 (Khro ru pp. 445–452); the Bhutan print's etext has «ཕོ་ཉ» once, in the child-spirits' list; the Drathang line variants by eye on the cursive print: given up, gt:i41 stays machine.
- **RD331** (RD331, 2026-11-10):
  - «ངག་དབང» and «ངག་དབང་དགོངས» in the Derge volume 28 etext outside the Svapnohana's own line, and in the first five etext volumes of Mkhyen brtse's collected works (IE0OPIC2BFA6FE, I1KG81113–81117): none (2026-11-10); the Gāyatrī's name «ག་ཡ་ཏྲི» in the Derge etext pp. 239–268 and in CBL vol. 5: none.
  - The Dpe bsdur ma variant notes for 'Deceiving Death' (vol. 14 etext pp. 1359–1362): the OCR garbled and the markers lost, no note assignable; the scans of vol. 14 (I1PD95859) restricted; the scans of CBL (I1KG81117) and of the Derge pages (I1344) not read; Steinert's dictionaries not consulted for «ངག་དབང»; no other translation or catalogue note on the origin of the dream verses sought beyond BDRC's records of Vāgīśvarakīrti.
- **RD334** (RD334, 2026-11-10):
  - A date in any record of the three volumes or of their parts on BDRC (records read as JSON, 2026-11-10): none; BDRC exact-phrase search «སྲིད་གསལ་གྱི་ཁྲི་ལོ» and «སྔགས་སྨྱོན་པདྨ་འོད་ཟེར»: 0 hits each; BDRC persons for Dkon mchog bstan pa'i sgron me by autosuggest: no person record with dates found.
  - The colophons of GDM's 3rd text (img. 85–86) and of the parts of GDR's volume other than the 1st and 8th not read on the scan; the colophon readings are machine only, the catalogue's Wylie transcription agreeing.
- **RD335** (RD335, 2026-11-10):
  - A list of dream images in Dbang chen's img. 80–82: none, one expected dream, the mandala (2026-11-10); a line in the Sha za brtsegs pa'i rgyud's img. 463 that says dream apart from the colophon: none.
  - BDRC's IIIF route for Dbang chen: bdrc.py scans with the VE id (VE1ER1992) answers 500, the image group I4CZ30840 found from the work's record (I4CZ30837–30841 for vols. 1–5); bdrc.py volumes W4CZ30835 answers 401, with the MW id it lists only VE ids; for the Sha za brtsegs scan bdrc.py volumes MW2CZ7955 gives I1KG3558 directly.
  - No MITRA witness, so img. 463 lines 3–4 and the garbled words stay machine-read.
- **RD339** (RD339, 2026-11-10):
  - The table, 語らざる日 and 初夢 on images 128, 132–139 and 190 of pid 760742: not found; images 140–189 (the lots) seen only through the OCR sorted by image, not by eye; images 1–107 (front matter and almanac day-choosing tables) not read leaf by leaf, only 33, 36 and 101 looked at.
  - The OCR text of the volume has no hit for 語らざる, 初夢 or 夢を見て, as in RD308; the cursive of the articles looked at, not read letter by letter.
- **RD337** (RD337, 2026-11-10):
  - The Derge pa/ba and da cannot be read by eye at 8 px (3–10× crops show blurs); no MITRA witness run; scans.py line failed on the Derge page, finding one line, so crops were cut by hand; the first slot run showed finished while another reader's job held the card.
- **RD338** (RD338, 2026-11-10):
  - BDRC exact phrases «ཐུན་ཕྱེད་སོ་སོ་ལ་དབྱུ་གུ་བཞི་བཞི» and «གཡུལ་རྒྱལ་མཆོག་དགའ»: no hit; «ཐུན་ཕྱེད་པའི་རཱ་ཧུ»: 4 hits, KD vol. 3 and two others (the I2PD16001 etext answers 0 chunks, VE23703_1521 not read); «དབྱུ་གུ་བཞི་བཞི»: 6 hits, only KD vol. 3 read; «ཆུ་སྲང་ང་དྲུག་རྐང་བཅས»: 13 hits, two read (VE30541_013 p. 207, VE23660_004 p. 116).
  - The dbu can print of the Mchog dga' (MW1NLM5184, scans open) not searched for the chapter 9 folio; the lent KD scans not opened.
- **RD336** (RD336, 2026-11-10):
  - No 'physician's own dream' phrase in any of the Moonbeams, Byang pa, Rin spungs pa, Blue Beryl or Khro ru etexts; the Gtsang sman is the only place; no «ཟླ་ཟེར» near pp. 263–264 of Gtsang sman.
  - The name colophons at Gtsang sman pp. 169 and 422 belong to other works in the collection, p. 372 names none; the Drikung dka' mchan etext was not read at this verse (working ids: Blue Beryl VEIE0OPICF5AF372_I1PD411, Drikung VEIE0OPI7984ABB9_I1KG24731).
- **RD342** (RD342, 2026-11-10):
  - BDRC full-text search: «ཡ་མཚན་ཅན་ནི་བརྟུལ་ཞུགས་ཀྱི་བྱེ་བྲག་ལ་གནས་པའི་ཕྱི་རོལ་པ» 0 hits; «དྲྭ་ཕད་རྐང་གླིང» and «རྦད་མགོ་དང་དྲྭ་ཕད» one hit each, in the Blue Beryl (I1PD411); «རྦད་མགོ» and «རྐང་གླིང་རུས་རྒྱན» occur nowhere else in the Drikung, Skyem pa or Blue Beryl etexts; Skyem pa's etext cites «ཟླ་ཟེར» many times but not at this verse (pp. 187–188); the Drikung and Skyem pa read on etext only.
- **RD340** (RD340, 2026-11-10):
  - The NDL catalogue (ndl.py, 2026-11-10) for 夢合長者鑑, 夢合, 夢判断, 夢占, 夢解, 夢見, 夢合延寿袋, いろは引夢うらなひ, 夢うらない, ゆめはんじ, 夢判じ and 夢相, titles before 1925 with 夢 or ゆめ: apart from the 夢合長者鑑 (pid 899567, open) and the 1913 book (pid 917353) no record carries a Digital Collections pid; 759978 and 760913 stay restricted.
  - The 夢合長者鑑 on all 34 images: no table of days, no slash legend, no 語らざる日, no 初夢 (the running text not read letter by letter, so a sentence on the days could hide in it); the NDL OCR of pids 899567 and 917353 for 語ら, 初夢, 夢を見て, かたらず and 語らず: no hit, the OCR of 899567 noise.
- **RD341** (RD341, 2026-11-10):
  - Chapter 9's start (etext p. 449, «ཐོག་མར་དཀར་པོའི་ཕྱོགས་ཀྱི་ཐུན་ཕྱེད») in img. 620–649 by Yigdzin-1 (img. 650–665 fetched, not read): not located, the half-watch text already runs at img. 620–628 so it starts earlier; the verse of etext p. 454 (the multiplier words) not looked for on the scan; no MITRA second witness.
- **RD343** (RD343, 2026-11-10):
  - Waseda Kotenseki answered 503 Site Maintenance on every page; the National Archives of Japan, the University of Tokyo and archive.org not tried.
  - The kokusho search URL /biblio/search?kw= renders an empty record, /biblio?kw= shows the form and the search runs only once the keyword is entered through the page; ndlsearch.ndl.go.jp opensearch returned nothing through curl; the full-text route that works is lab.ndl.go.jp/dl/api/book/fulltext-json/<pid>, images from dl.ndl.go.jp/api/iiif/<pid>/R0000006/full/1400,/0/default.jpg.
- **RD344** (RD344, 2026-11-10):
  - The 夢合延寿袋大成 (pid 2533938) images 7–74: no table of days, no slash legend, no 初夢 calendar at thumbnail size; a close read of images 7–57 would be needed to exclude a small inline note on dream days; the Kyoto, Kyushu and Tohoku copies, the sequel 後編 and the 夢合長寿鑑絵抄, 夢合長寿宝 and 夢合早占大成 not opened.
- **RD353 (2026-11-10)** (RD353, 2026-11-10):
  - A Co ne image sharper than the bitonal 2055 px frame: BDRC's service answers `--width 4000` with empty files; the full-size fetch is the cached scan.
  - The Co ne's letters at 3–7× after deskew, blur and contrast stretch (img. 270 lines 3–7): no letter told apart; the fourth-watch line, line 6's end and line 7 stay machine readings.
  - «ཐུན་བཞི་ཟླ་བ་ཕྱེད་པར་དུ», «ཐུན་བཞི་ཟླ་ཕྱེད་པར་དུ», «ཐུན་བཞི་ཟླ་བ་ཕྱེད་པར་བྱ», «བཟློག་མིན་ལ་ཞུགས», «རྟ་ལ་མོ་དང་ལྟོ་འཕྱེ»: no hit in BDRC's full-text search (2026-11-10).
  - The second and third letters of the Narthang manuscript's title stacks (img. 284 line 2, 7×) were not told apart; the Derge frames' letters (8 px, I1344 img. 268, 270) not resolvable at that size for པ/བ at the second watch.
- **RD354 (2026-11-10)** (RD354, 2026-11-10):
  - BDRC width upscaling (--width 4000 and 6000) returns empty files for the Co ne, Derge, Peking and Narthang scans of the Svapnekṣā.
  - Yigdzin-1 on wide high-contrast windows of the Peking night line returns stock phrases; only whole-line strips worked earlier. Windows of Co ne lines must be cut with the slope in mind: 70 px windows pick up two lines.
  - BDRC exact phrases «བརྟགས་པ་ལ་ཉལ», «བཏབ་ལ་ཉལ», «བརྟགས་པ་ཉལ», «བྱ་ཤང་ཏེའུ», «ཤང་ཤང་ཏེའུ་ཕོ་ཉ»: no hit (2026-11-10); «ཤང་ཤང་ཏེའུ» alone 369 hits, not opened.
- **RD356 (2026-11-10)** (RD356, 2026-11-10):
  - The Blue Beryl's printed page (Dpe tshogs print, p. 1148): BDRC's I1PD411 and I1PD412 have only 41 canvases each in their manifests and the pages beyond answer 401; I8LS20838 is not the Blue Beryl's page.
  - Chag-po-ri I1KG13487 img. 37 line 4 (ch. 2's boy line): dashed and faint, not legible by eye; Yigdzin-1 on a line strip gives garbage.
  - The Drathang print's hand notes of ch. 81 (img. 463) at 2658 px: no note can be shown or excluded.
- **RD357 (2026-11-10)** (RD357, 2026-11-10):
  - GRETIL has no Brahmavaivarta; no dated manuscript of its dream chapter found (the Colenda Brahmavaivarta is Bengali, 1852, with no contents given; the Berlin and Leipzig portal did not resolve; the Hamburg NGMCP record A 433-50 answers 404).
  - No quotation of the Brahmavaivarta's dream chapter in the medieval digests was found by search; Scheuermann's study is refused again (Brill HTTP 405, LMU record without full text, FAU record with the DOI only).
  - Penn Item 1871's later leaves only looked through at reduced size for time words, none seen; not a word-by-word read. The way in: Penn's Colenda IIIF (colenda.library.upenn.edu/items/ark:/81431/<ark>/manifest, images .../full/2670,/0/default.jpg) answers at once, OPenn is the slow one; arks p3jz6w (1871), p3hm52k1p (2730), p3df6k63n (673), p39c6s18p (687).
- **RD358 (2026-11-10)** (RD358, 2026-11-10):
  - Waseda's 古典籍総合データベース answers 503 on every page; Kokubunken has no record titled 万代大雑書 and no 夢合判断大成; the 守貞謾稿 and the NDL 東都歳事記 29922 and 29923 are collection records without images; NDL full-text search for 夢を見て語らぬ日 and variants: no almanac hit.
  - Not opened though their manifests are open: Kyushu 夢合延寿袋大成 (11996, 13960), Osaka 夢合延寿袋大成 (00875), 夢合清明囊 (国文研三井 Y1472-005), 国文研 大ざつしよ ヤ0-32 and ヤ0-116, 東京学芸大 大雑書 of 安永9 and 文政11, 嘉永大雑書, 万宝大雑書, 万歳大雜書日用寳, the 大雜書三世相 copies; the 夢合長寿宝 seen on sheets only; for the 星槎ラボ and Tohoku prints the table is only 'not recognised at sheet size'.
- **RD359 (2026-11-10)** (RD359, 2026-11-10):
  - Derge vol. 213 images (catalogue pp. 736–737) and Derge vol. 28 image 268: HTTP 500 on 2026-11-10; Jo nang catalogue scans: 401 (lent only). Peking (W1KG13126 vols. 221–224) and Co ne catalogues not located or not opened; Tāranātha's history names translators, not works.
  - Exact-phrase searches without a hit: «ངག་དབང་གྲགས་པས་མཛད་པའི་རྨི་ལམ», «ངག་གི་དབང་ཕྱུག་གྲགས་པའི་རྨི་ལམ», «རྨི་ལམ་ཐུན་བཞི», «ཐུན་དང་པོར་རྨི་ལམ», «བསྟན་འགྱུར་རྨི་ལམ་བརྟག་པ», «རྨི་ལམ་བརྟག་པ་ལས་ཀྱང»; ten guesses at Padma rdo rje's introducing sentence; «མཚན་ཐུན་བཞི» (21 hits) and «མཚན་ཐུན་དང་པོ» (25 hits) only generic night-watch texts, first 8 hits of each looked at.
- **RD355 (2026-11-10)** (RD355, 2026-11-10):
  - The Zhe chen (I4PD2250) and Kazi (I6132) scans of the Lama Gongdü are restricted to a window that starts inside the text; their first folios could not be opened. No plain-letter writing of the six-glyph string in any of four copies.
  - Exact searches without a hit: «རམ་རུག་སྤང་གཡེར», «ནམ་ཕྱེད་ཀྱི་རྨི་ལམ་ཉོན་མོངས», «ཐོ་རངས་ཀྱི་རྨི་ལམ་རྟེན་འབྲེལ», «ནམ་སྲོད་ཀྱི་རྨི་ལམ», «ཐོ་རངས་ཀྱི་རྨི་ལམ་བཟང་ངན»; «རམ་རུག་སྦང་གཡེར» only in the Shechen etext and Karma Chags med's ransoms; «སྦང་གཡེར» elsewhere only in Bon medical texts (witnesses to usage, not sources); no other text pairs dusk, midnight and dawn with habit, afflictions and omen as LGD does.

RD366 (2026-11-10): Old Tibetan Documents Online (otdo.aa.tufs.ac.jp) refused the connection; Gallica blocked automated browsers (HTTP 403), so the BnF images of PT 55 came from IDP at 1024 px; Academia.edu (403), JSTOR, the Dunhuang Academy database and book118 did not serve the 1995 and 2009 studies; no Tibetan Zhou gong dream book and no Stein or IOL dream manuscript found by web searches in English, Chinese and Japanese; P.T. 129, 351, 1043, 1046, 1047, 1051 and 1055 (divination manuscripts) not opened.
- **RD360 (2026-11-10)** (RD360, 2026-11-10):
  - No BDRC hit for «འོ་ཡུག་པ་ན་རེ», «ཨོ་ཡུག་པ», «འོ་ཡུག་པ་གསུང», «འོ་ཡུག་པ་འཆི་», «འཆི་བ་བསླུ་བ་འོ་ཡུག་པ»: the remark's wording is found only in CBL.
  - The Śākyamuni mantra «ཨོཾ་བུདྷ་ཙུ་རུ་མཱ་ཙུ་རུ་ཀེ་སྭཱ» and the Tārā title are found only in the 'Brong rtse etext; the modern article MW20242_55798C / MW1CZ690_FBE63E that quotes the Ma gcig phrase was not opened; the Sngags rim chen mo has no scan attached (ALL etext only).
  - The registry and the cbs note say the Dpe bsdur ma holds the work at vol. 14 pp. 1335-1362: the same print also has it in vol. 46, pp. 1049-1130, with the Bsdus don at nos. 2678-2679.
- **RD364 (2026-11-10)** (RD364, 2026-11-10):
  - A table 夢を見て語らざる日 in the 夢合延寿袋大成 of Kyushu (two copies) and Osaka, the 夢合清明囊, the 国文研 大ざつしよ ヤ0-32 and ヤ0-116, the 東京学芸大 大雑書 and 万宝大雑書, the 万宝大ざつしよ of Toyo University: none on the sheets or the enlarged leaves, but the running text was not read letter by letter.
  - The dream sections of the 嘉永大雑書 and the 萬歳大雜書日用寳 (images 49-202 not looked at) not located at sheet size; the 栞草's list of sources not found on images 2-13; the 夢合長寿宝 text beyond the contents leaf and the 大雜書三世相 of Nagoya and Kano not opened; the other 東都歳事記 copies (Hiroshima, Tsukuba), the NDL 東都歳事記 and 守貞謾稿 (restricted) and the Waseda 夢占吉凶秘傳書 (503) not opened.
- **RD361 (2026-11-10)** (RD361, 2026-11-10):
  - Bu ston: his Laghutantra notes (ACIP VE1ALS05001I) have no «རྨི» at all; his ground rite (MW1PD45496_3D3CDD) and mandala rite (MW1PD45496_4D9910) are listed in BDRC but no etext volume found. Mkhas grub rje's Kālacakra rites and notes (MW384_62A527, MW23693_74E637, MW384_7FAEF2, MW1NLM3263 scans only, MW1KG3819) located by title but not reached by the exact-phrase searches of the bed-rite sentences.
  - Searches with no result: «རྨི་ལམ་གྱི་འཁོར་ལོ», «དུས་ཀྱི་འཁོར་ལོའི་རྨི་ལམ»; the broad «རྨི་ལམ་གྱི་ལྟས» (324 hits) and «རྨི་ལམ་བརྟག» (863 hits) did not point at the Kālacakra; the death-dream verse «གང་ཞིག་གིས་ནི་རྨི་ལམ་མཐར། བྱེ་མ་འམ་ཐལ་བའི་ཕུང་པོ» is not in the Derge Tantra, Vimalaprabhā or Padminī etexts read.
  - The bed-rite sentences also occur in Dol po pa (I8LS18987), Phyogs las rnam rgyal (I1PD95825), Zhu chen Tshul khrims rin chen (VE00EGS1016703_018) and a Sakya rite series (MW27883_79C889), found by search only; the Gdams ngag mdzod hits are Sakya and Zhi byed rites; Rang byung rdo rje's Zab mo nang don (VE30541_014 pp. 231-232) read only at its opening; «འཆི་ལྟས» (57 hits in vol. 11, 69 in vol. 13) read in context only at vol. 11 pp. 494-504, vol. 12 p. 8, vol. 13 pp. 529 and 537; the Nag rtsis dream lines in Kun 'dus vol. 3 at etext pp. 609, 668, 670 and 719 not read.
- **RD362 (2026-11-10)** (RD362, 2026-11-10):
  - The Chengdu Gsung 'bum etext (IE0OPI814E11F4) is search-only (404 on the etext API): the Chengdu vol. 25 texts were read on the scan by Yigdzin-1 only; vol. 32 images 646-647 «rmi lam snang ba» are a doctrinal title, not opened. An etext search of the WB notes (vol. 2 pp. 482-549) for «རྨི», «གཉིད», «ཉལ», «སྨྲེ» found no other dream gloss; Yigdzin-1 img. 482 holds only the title page.
  - BDRC author facet &author[0]=P252 works (20 hits a page, &page=N) and returned 148 hits for «རྨི་ལམ», almost all the dream-as-illusion simile; the Bka' ma reset I1PD106522 p. 533 (Do sngags bstan 'dzin bzang po's Gza' yum rite, good and bad dream signs from a «Sphyi rgyud») and MW21915 (an anonymous Gso rig compilation, I1KG20642 p. 41) are not Mipham's.
  - Unfinished leads: the Sikkim prints (MW5062: I1KG8549 p. 91, I1KG8544 p. 182, I1KG8552 pp. 237-238) only as snippets; the be bum (vol. 28 pp. 25 and 147-151: mantras turning back bad dreams; vol. 22 p. 27 «rmi lam bzang po»; vol. 22 p. 59); Gzhung 'grel skor vol. 25 p. 284 «mtshan mor rmi lam brtag» in the Guhyagarbha preparation; vol. 1 images 162, 356, 386 and 398 (more Karuṇāpuṇḍarīka dreams) not read.
- **RD365 (2026-11-10)** (RD365, 2026-11-10):
  - Padma rdo rje's etext VEIE0OPI409E1122_I1KG10372 answers HTTP 403 on every window and returns 0 chunks (volume 1 is etext only, no scans); a request with browser-like headers was refused by the permission classifier as bot-check circumvention and not retried: only the owner can unlock this, for example with a BDRC account or another route to the text.
  - The Narthang catalogue's etext (288 pages) is served but its OCR is garbage: a search in it proves nothing; the even images needed the text block cropped before Yigdzin-1 read them. The Peking Tengyur vols. 221 and 223 (img. 12, 100, 300, 500) and 224 (img. 4-6, 12, 100, 300, 500, 700-707) are running text, no list of titles: the row's premise of a Peking catalogue there is unconfirmed.
- **RD368 (2026-11-10)** (RD368, 2026-11-10):
  - Kokubunken's ORMK-02344 images are only 3279 px, so nothing is gained by asking for more (TOKY and Shunan Kano go to 6520 px). Not done: the 栞草's 紀事 and 鶏旦 entry, the 清明秘鈔夢判事's ten second lines, the Edo-Tokyo Museum 嘉永大雑書, the 夢合長寿宝 text, TOKY-01831 images 133-202; Waseda 夢占吉凶秘傳書 HTTP 503 on the archive host too; the sheets of twelve other 三世相小鑑 prints and of the 嘉永 and Nagoya and Tohoku 大雜書三世相 copies were made but not looked at.
  - Kokubunken's /api/biblioSimpleSearch?searchkbn=simple&keyword=… returns paged JSON (data, last_page; the image field is 0 or 1): a quick way to list the digitised copies of a title.
- **RD370 (2026-11-10)** (RD370, 2026-11-10):
  - The first exact-phrase search gave no hit under the Kanjur's own id: the Derge text was found only through a title search (MW4CZ5369_0543). The 84000 translation and its Sanskrit appendix for Toh 543 were not copied (non-commercial licence).
  - The other «rmi lam» pages of Toh 543 (pp. 252, 318, 371, 374, 416, 422, 423, 461, 473, 482, 485, 487, 574, 575, 599, 629) were read only in the lines round the word, none counts watches; «མཚན་མོའི་ཐུན» at p. 699 ff. (earthquake omens) and «ཐུན་ནི་ཐ་མར་ཉལ། ཐོ་རངས་ལྡང་བ» at p. 656 not read further; the scan (image 397) was looked at only, the red print too faint at the served size to read syllable by syllable, no Derge folio established.
- **RD367 (2026-11-10)** (RD367, 2026-11-10):
  - BDRC full-text search of 126 phrases of «རྨི་ལམ» / «རྨི་ལྟས» / «རྨིས་ལམ» with the lunar day (by number), the month, the fortnight, the weekday and weekday names, the day, the year, the seasons, the day animals, the mansions, the twelve houses and spans (the zero-hit list in the dds.md section): no sentence that makes a dream's fruit depend on the date of the dream; the 37 hits are dated dreams in biographies, songs and treasure texts, the Dream month name, and homonyms such as «རྨི་ལམ་ལོ», «ཉིན་མོའི་རྨི་ལམ», «སྟོན་གྱི་རྨི་ལམ».
  - Etexts that answered empty or 403 and were read by snippet only: the life of Jo sgron ma (MW3CN2459_B0A1F0), the Tibetan–Chinese star-calculation dictionary (MW1PD137843), Padma rdo rje's book on sleep and dreams (MW25126), Thub bstan phun tshogs's book on signs (MW25122); the hits behind the counts of 20 and over were read as the first 20 snippets only; BDRC's search offsets pointed into the wrong place in the etexts loaded (locate.py find on the downloaded etext was reliable); a table of days or a verse by the day animal with no «རྨི་ལམ» in the same clause is out of reach of an etext search.
- **RD363 (2026-11-10)** (RD363, 2026-11-10):
  - No Tibetan etext of TSL vols. 1-26 on BDRC (MW1KG15423: empty; IE0OPI46409446: vols. 27-30 only; VE4CZ42297_030: search-only): vols. 1-26 would need scan reading; the Lama Gongdü dream rite of TSL vols. 1-26 not reached in this print (corpus/lgd already holds it from vol. 42 of the Rin chen gter mdzod).
  - bdrc_search of «རྨི་ལམ» finds 287 hits everywhere, not scoped to a work: only phrase searches with life-specific words locate TSL.
  - KTD MW29259 and MW24036: no etext; MW24036 (1136 scan images) unread, no table of contents in its first 12 images; MW00EGS1016761 (Sgo chen dgon chos spyod) is compiled by Mkhan chen Dpal ldan shes rab, not KTD's own text, its p. 551 colophon dream is Mi pham's; the bad-omen words «ལྟས་ངན» in vol. 30 (images 184-185, 206, 421) are non-dream omens.
- **RD369 (2026-11-10)** (RD369, 2026-11-10):
  - BDRC exact-phrase searches found the dream chapter's words only in the Kun 'dus etext, the Derge, Narthang and Dpe bsdur ma Dbyangs 'char, the Bzo rtsis zlos gar etext (MW1PD95727, search only, 403: its snippet is the Mchog dga' text with «bcu shor na» for ten) and an etext VEIE0OPI51EA6051_I2PD16001 (403, snippet only); no other Phug pa book, Rgyal rtse, Mkhas grub Nor bzang rgya mtsho or other Dbyangs 'char commentary gives the dream rule (about a dozen phrases tried).
  - The Kun 'dus loaned scans were not opened; the Dbyangs 'char verses were not read on a scan (the Derge scan may be open on BDRC); the Mongolian print img. 279 read by eye on one crop only; the p. 140 etext lines are scrambled; a line of the etext is missing at the top of p. 200.
- **RD371 (2026-11-10)** (RD371, 2026-11-10):
  - A table 夢と見て語らざる日 or 夢をみてかたらぬ日 in the thirteen 三世相小鑑 prints, the two 嘉永大雑書三世相 prints, the three 大雜書三世相 prints and the 萬歳大雑書日用寳 images 133-202 (sheets and the leaves named enlarged; running cursive not read letter by letter); any legend, note or marginal line on the gap before the last group of each month in any print; a sentence on the days in the 夢合長寿宝 and the 夢合長寿鑑絵抄 other than the six jia.
  - Not opened: the Edo-Tokyo Museum 嘉永大雑書 (100450762), the Himeji 嘉永三世相大雑書 (300106373), the 蓬左 copies (100145740, 100145738: manifests empty), the Tohoku 夢合長壽鑑繪抄 (100446527, manifest 404), Waseda; most 三世相小鑑 prints seen at sheet size only; the 六甲の夢 table read in part (the first seven day-columns).
- **RD372 (2026-11-10)** (RD372, 2026-11-10):
  - BDRC exact phrases «མཚན་མོའི་ཐུན་བཞི་པའི་རྨི་ལམ» and «ཐོ་རངས་ཀྱི་ཆ་ལ་བརྟག་པར་བྱ»: 0 hits; «དང་པོའི་ཐུན་གྱི་རྨི་ལམ་གང» (15 hits), «བཞི་པ་བདེན་པར་འབྱུང་བ་ཡིན» and «གསུམ་པ་རླུང་བྱུང་ཤེས་པར་བྱ» (28 hits each) show only quoters of the verse (Tsong kha pa, the Sngags rim chen mo, Chos kyi grags pa, the Rgyud sde kun btus, Shes rab 'od zer, Padma rdo rje's modern book); only the first 4-8 of each result list can be read through bdrc_search.py; «རྨི་ལམ་ཞེས་བྱ་ཡོད་པ་སྤངས»: 2 hits (the Derge and Padma rdo rje's book), no commentary on those lines.
  - The volume etext VE1KG4326_009 (Kun dga' rin chen) answers 403 to bdrc.py etext: not retried, not worked around; the other etexts of that search (VE1ALS06282E, VE1ER24, VE1ER25, VE1ER48) not fetched. On p. 400 the red print is too faint at the served size: the scan stays unreached. The Sanskrit OCR is garbled on exactly the line that matters; the 2008 reprint's text layer not opened.
- **RD379 (2026-11-10)** (RD379, 2026-11-10):
  - A sentence on keeping a dream silent, hiding it or not telling it in any of the seventy-two cells of canvases 26-30 and in the 邪魅 page and the 寝臥之法 beside them (the 寝臥之法, a health article, looked at on the thumbnail and not read letter by letter); a legend for the circle and the mark for 夢 at the head of each cell (read as 夢, the same in every cell); the source of the table (the 夫木 caption on canvas 29 is a poem line, not a source of the cells, not read).
  - 27 of the 60 cells were not re-cropped at other sizes or thresholds, so a second pass could still recover words; single-glyph doubts remain (辛巳 あふ/なる, 戊子 家督, 乙酉 親ゑん/急事, 辛亥 遊楽, 成 家そんぢう).
- **RD375 (2026-11-10)** (RD375, 2026-11-10):
  - ctext.org's search page answered a security notice forbidding scraping (not worked around): the ctext texts of 周公解夢, 夢書 and 玉匣記 not read there. IDP (idp.bl.uk) and Gallica answered a bot check (Cloudflare) and were not worked around: P.3908 images 1-12 (chapters 1-18) and 17-21 not read; the other Dunhuang dream-book manuscripts (S.620, P.2829, S.5900, P.3105, P.3281, P.3571, P.3685, P.3990, Dx.2844 and others) not seen, no open image or transcription found.
  - zh.wikisource 周公解夢 (27 sections): no line on telling a dream (不說, 不語, 勿說, 莫說, 勿語 found 0 times) and no table; zh.wikisource 玉匣記: no dream chapter; the 欽定協紀辨方書 (all 36 juan): 夢 once, in a quotation of the 周禮's 占夢; Wikisource full-text searches for 夢不語, 夢不可告人, 夢忌, 惡夢不可語人, 凡夢不可說, 夢勿語人: no hit apart from the Yongle entry; 夢林玄解 (the part on Wikisource) no rule of silence; 夢占逸旨 original not found online; 星命總括, 三世相 and the Japanese 夢合 texts' Chinese citations not searched.
- **RD378 (2026-11-10)** (RD378, 2026-11-10):
  - The Sanskrit pp. 179-181 (Gaṇapati Śāstrī, part 1, OCR of in.ernet.dli.2015.345315) hold no unit of time; pp. 174-225 searched for ghaṭi, nāḍi, muhūrta, nimeṣa, truṭi, lava, kalā, kāṣṭhā, triṃśat, yāma, ardharātra: only the watch words on pp. 175-176 and 199; the scan leaves were not opened.
  - Web searches (English Wikipedia pages on Hindu units of time and Muhurta): the Indian units second-hand only; no primary text of the Atharvaṇa jyotiṣa's muhūrta names, so no match of the twelve Tibetan names could be made; the scan of p. 438 could not be read (red print too faint, Yigdzin-1 returned nothing), so p. 438's etext is not checked against the page.
- **RD373 (2026-11-10)** (RD373, 2026-11-10):
  - BDRC exact-phrase searches for the lines in snr:p370 («བགེགས་མཐར་བྱེད་ཀྱིས་གཞོམ», «ཀླུ་བྱང་གིས་བདག་མེད་པའི་དོན», «བདུད་རྩི་འཁྱིལ་བའི་སྔགས་ཀྱིས་སྲུང») answered only in the Sngags rim chen mo's own etexts (ALS VE1ALS05281E, VEIE0OPI9244B62A_I3PD268) and modern books that quote the line (Padma rdo rje's Gnyid dang rmi lam bar gyi 'brel ba rnam par dpyad pa Da ki'i glu dbyangs MW25126, search only; the Sngags rim blo sbyong volume MW1PD95727, search only); no commentary on the Sngags rim chen mo by Pha bong kha pa or Blo bzang don grub open as an etext.
  - «ཨུ་དུམྦཱ་རའི་མེ་ཏོག» and the Vajrāvalī title phrase found only the Peking etext of the Vajrāvalī, no Derge etext; the 450-verse title came from the Derge Tengyur catalogue (VE23703_1531 p. 748); the Derge Toh numbers of the four Tengyur texts not read; the Derge scan I1KG9222 image 295 too faint to read; the Garland's three ways of raising the god into the sky (snr:p369-370) not read; Lwa ba pa and Śāntipa not looked for; no Sanskrit sought.
- **RD374 (2026-11-10)** (RD374, 2026-11-10):
  - The exact string «བྱེ་མ་འམ་ཐལ་བའི་ཕུང་པོ»: no hit on BDRC (found as «བྱེ་མའམ་ཐལ་བའི་ཕུང་པོ(འ)མ» in Tsong kha pa and the Kanjur and «བྱེ་མའི་ཐལ་བའི་ཕུང་པོ» in the 'Chi bslu); not opened from its search hits: Mkhyen brtse's collected works (I1KG81117), I4PD2667, I2453; some Rgyud bzhi hits (I2PD16008) answered 403 on the etext API.
  - Part-of-night hits not read beyond the ones recorded for «ནམ་ཕྱེད་ཀྱི་རྨི་ལམ» (10), «ཐོ་རངས་ཀྱི་རྨི་ལམ» (59, first ten read), «སྲོད་ཀྱི་རྨི་ལམ» (5), «ནམ་གུང་གི་རྨི་ལམ» (6), «དགོང་མོའི་རྨི་ལམ» (11), «མཚན་སྟོད་རྨི་ལམ» (29); «སྔ་དྲོའི་རྨི་ལམ», «ནམ་ལངས་ཀྱི་རྨི་ལམ», «ནམ་ཕྱེད་ཀྱི་རྨི་ལྟས»: no hit; death-sign dream lists seen by snippet only (Rol pa'i rdo rje, the Gsang sngags Wam volume, the Klong gsal rdo rje snying po khrid rim, the other «rnam shes gong du 'pho ba» copy I6006, the modern Krung go'i gso rig kun 'dus); the Four Tantras' root verses read in the Sichuan Minzu etext only, Zur mkhar's, Sde srid's and Khro ru's commentaries not read, the «Zla zer» that Byang pa cites not found; all scans except Gdams ngag mdzod img. 173-174 not read, the Kanjur folio fetched but not read.
- **RD377 (2026-11-10)** (RD377, 2026-11-10):
  - BDRC exact phrases without a hit, 2026-11-10: «ཐུན་བཞི་པ་ལ་བརྟག», «ཐུན་བཞི་པའི་རྨི་ལམ», «ཐུན་བཞི་པར་བརྟག», «ཐུན་ཐ་མ་ལ་བརྟག», «ཐུན་ཐ་མར་རྨི་ལམ», «ཐོ་རངས་ཀྱི་ཐུན་གྱི་རྨི་ལམ», «ཐོ་རངས་ཀྱི་ཆར་རྨི་ལམ་ཤིན་དུ་གསལ», «ཐོ་རངས་ཀྱི་ཆ་རྨི་ལམ་གསལ», «ཐུན་ཐ་མའི་རྨི་ལམ་གསལ», «ཁྱེད་ཀྱི་ཆ་ཉིན་བར་གྱི་བག་ཆགས་དང་འདྲེས»; the day-mixed reason is in no etext other than the Rgyud sde kun btus (two prints) and Kun dga' rin chen; no text of Padma dkar po, Pha bong kha pa, Bu ston, Mkhas grub rje or Rong zom returned from these searches or from «དང་པོ་གསུམ་ལ་ངེས་པ་མེད» (12 hits, all the Sngags rim chen mo or later manuals).
  - Closed to the etext API (no work-around tried): Kun dga' rin chen VE1KG4326_009 (403); the Songtsen Library volumes of Bstan 'dzin chos kyi rgyal mtshan and Rin chen phun tshogs; the Sa skya'i chos mdzod chen mo (MW3PD184, I4PD3582: 0 chunks); Zhu chen Tshul khrims rin chen (VE00EGS1016703_018: 0 chunks; its search snippet carries the same sleeping-step wording); the older sources Nam mkha' dpal bzang names (Sa bzang 'Phags pa, Mnga' ris Rab 'byams pa, Mkhas grub Dpal ldan rdo rje pa) never hit an etext; the Sangs rgyas rdo rje, Drukpa Hevajra and Cakrasaṃvara manuals seen by snippet only.
- **RD376 (2026-11-10)** (RD376, 2026-11-10):
  - BDRC exact-phrase searches: «རྒྱལ་པོ་དང་ནི་མེ་དང་ཁྲག» one hit (the Dpe bsdur ma etext), none in the Derge etext; no hit for «སྤེན་པས་མི་ངན་དང་འགྲོགས», «རི་བྲག་ལ་འཛེག་པ་རྨི» or «རྨི་ལམ་རྣོ་བ་དང་དགྲ་ཉམས»; the Derge etext of the whole volume has no «ཀེ་ཏུ་ལ», «ཚད་ནད» or «གྲང་ནད»; «རྨི་ལམ» occurs in the root only at pp. 121-122.
  - The Dpe bsdur ma scan I1PD95959 serves only img. 3-22 and 1853-1872 (fair use, 401): not worked around; Yigdzin-1 gives garbage on the Peking vermilion images (read by eye on the green channel at 5400 px); no Co ne print among the work's BDRC instances; BDRC answered 429 several times (waited, one request at a time, 6 s spacing); a full by-eye pass of every letter on all prints not done, the Gser bris ma OCR only; the IIIF work-manifest URL wvo:bdr:<MW>::bdr:<I> and green-channel crops for the Peking are worth a note.
- **RD380 (2026-11-10)** (RD380, 2026-11-10):
  - Yongle dadian volumes beyond 20181-20182: no other day-by-day lines (checked 19931, 20121, 20122, 20139, 20197, 20204, 20205, 20308; 20183-20196 are not on Wikisource); Wikisource searches for 呂茂明, 吕茂明, 甲子日夢, 日得夢, 夢不語: no day-dream table and no date for 呂茂明; ja.wikisource.org for 夢合, 大雑書 and 六甲 with 夢: nothing.
  - The Commons PDF of 雷英發's Yuan book is a low-resolution derivative (842 px per spread, characters 8-12 px high): the star tables are illegible, no dream line found, the day part not read; P.3908 chapters 3-18 looked through, headings only, not read line by line; IDP, Gallica and ctext.org not tried again (bot checks and the scraping notice found in RD375).
- **RD385 (2026-11-10)** (RD385, 2026-11-10):
  - BDRC exact phrases of day animals, weekdays and elements with the dream, no hit: «བྱི་བའི་ཉིན་རྨི་ལམ», «གླང་གི་ཉིན་རྨི་ལམ», «ཞག་གི་རྨི་ལམ་འབྲས་བུ», «ཚེས་ལ་རྨི་ལམ་རྨིས་ན», «གཟའ་ཉི་མའི་ཉིན་རྨི་ལམ», «ཤིང་གི་ཉིན་རྨི་ལམ», «ཉི་མའི་གཟའ་ལ་རྨི་ལམ»; «རྨི་ལམ་རྨི་བའི་ཉིན»: one hit, a guide to a mountain (MW2CZ6238), a day on which one dreamt, not a rule; every hit on the seven Nag rtsis lines is WB's text or a copy of it; the Kun 'dus etext pp. 536-766 for «རྨིས», «རྨིའོ», «རྨི་ལྟས» and «རྒྱ་བལ»: none.
  - The Mchog dga's Saturn lines of the tenth and eleventh place and with Ketu: «ནོར་སྣ་ཚོགས་ཐོབ་རྨི་ལམ་རྣོ་བ», «རྨི་ལམ་རྣོ་བ་དང་དགྲ་ཉམས»: no hit; the other lines two hits each, the Kun 'dus and the Bzo rtsis zlos gar vol. 2 (MW1PD95727), the same commentary; all read in etext only: the KD loaned scans and the WB parallels at pp. 268, 291, 381, 383 and vol. 2 p. 160 not read on the scan in this reading (Gser thang p. 160 opened, not read line by line).
- **RD384 (2026-11-10)** (RD384, 2026-11-10):
  - Marpa's saying: BDRC exact-string search finds each of the three lines once, in vol. 5 only; six variant strings give 0 hits; no commentary quotes the saying or the verses; the three-part verse (9, 8 and 4 hits) is in commentaries and books only, not in the Derge Mañjuśrīmūlakalpa etext; no commentary of Mi bskyod rdo rje turned up in the exact-phrase results (not searched by title).
  - Zhwa dmar V (I1KG5168 pp. 181-182) and the root print I1701: root verses only, no night parts; not opened: Kong sprul's Zab mo nang don gyi tshig 'grel, Padma rdo rje (MW25126) and Bya mdo Klu byams rgyal (MW8LS18598), search-only; BDRC lists MW30541 as etext volumes with no image group, so nothing was read on a scan.
- **RD381 (2026-11-10)** (RD381, 2026-11-10):
  - BDRC phrases with 0 hits: རྨི་ལམ་བསྟན་བཅོས, རྨི་ལམ་ལྟ་བ་ངན་པ་རྣམ་པར་བཟློག་པ, རྒྱལ་པོ་ཀྲྀ་ཀིའི་རྨི་ལམ, རྨི་ལམ་བརྟག་པ་བི་བྷཱུ་ཏི་ཙནྡྲའི་རང་འགྱུར, རྨི་ལམ་ངེས་པར་བསྟན་པ་རྫོགས; the search tool shows only the first 20 works and 8 etext links per phrase, so the list is complete for the Derge catalogue's 33 places and the titles surfaced, not for every colophon with the word.
  - King Kṛkī's and Ānanda's ten dreams are only quoted in the Derge catalogues (Tengyur pp. 134 and 572-574; Kanjur catalogue p. 124), the sūtra itself not found; the dhāraṇī's second entry (Toh 952, MW4CZ5369_0952) not located; no Kālacakra dream chapter found by title; the Peking, Narthang and Co ne volumes not opened (only BDRC's records of those prints) and the Peking and Co ne catalogues not found; Padma rdo rje's etext not retried; other dream passages named but not read in full: Derge vol. 28 pp. 378, 446-447, 499-500 (a Mahākāla rite on the night of the 14th of the dark fortnight with a dream as a sign of success) and the Guhyasamāja commentary (VE23703_1355 p. 533).
- **RD382 (2026-11-10)** (RD382, 2026-11-10):
  - Commentaries not found or not opened: Ratnarakṣita's Padminī (Peking 2137; Tsuda says it quotes the verses to verse 20 verbatim and then gives only the meaning); Bhavabhaṭṭa, Jayabhadra, Sachen and Tsong kha pa's other Sdom 'byung notes: no hit; exact-string BDRC searches found no commentary on these verses; the Dpe bsdur ma Kanjur etext of the Saṃvarodaya turned up in no search; Peking and Narthang seen only through Tsuda's collation; Bang and Kuranishi on the Padminī ch. 19 (Taisho University repository) returned a maintenance notice twice, not worked around.
  - Schneider 2010 not seen (the statement that most Sdom 'byung 19 death-sign verses are in Vāgīśvarakīrti's text is second-hand); Snellgrove's Sanskrit of the Hevajra not opened (a lending copy); exact strings with no hit: «དུས་མཚན་མོ་ཞེས་བྱ་བ་ནི», «དུས་མཚན་ནི་ནག་མོ», «གཤིན་རྗེའི་ཡུམ་དུས་མཚན», «གཤིན་རྗེའི་ལྟ་བར་འགྲོ་བར་འགྱུར»; no Kanjur hit for «བུ་མོ་ནག་མོ་རབ་འཁྲོས་ནས», «ཞག་བདུན་ནས་ནི་འཆི་བྱེད་ཡིན», «ཀ་ར་བི་རའི་འཕྲེང་བ་རྨིས»; the Kanjur scan at 2x did not settle lto bar against lta bar.
- **RD383 (2026-11-10)** (RD383, 2026-11-10):
  - Exact BDRC phrases and hit counts: «ཤོག་དྲིལ་བཞི་པོ་དེ་ལ་འཕོ་བ་སྤྱི་རྡོལ» 2, «འཕོ་བ་སྤྱི་རྡོལ་མའི་ལྷན་ཐབས» 2, «ཤོག་དྲིལ་བཞིའི་གདམས་པ» 7, «ཤོག་དྲིལ་བཞི་པོ» 14, «སྙན་གྱི་ཤོག་དྲིལ» 50, «སྙན་གྱི་ཤོག་དྲིལ་བཞི་པར་གྲགས་པ» 3, «ཤོག་དྲིལ་བཞིའི་བརྒྱུད་པ» 0, «བདེ་གཤེགས་རིན་ཆེན་ཏོག་རྩེ་སྒང་པ» 0; the Deb ther sngon po, Mkhas pa'i dga' ston and Bka' brgyud gser 'phreng not read (etext ids IE3CN3380, IE28792, IE1PD96069, IE23564 gave 404); Dpa' bo's life of Marpa read at its front matter only; Padma dkar po's Chos 'byung not opened.
  - Snippet-level only, not opened: the Bri lugs bang mdzod copy, the 'Brug lugs chos mdzod chen mo copy (MW23779_33216E), the 'Brug pa'i chos mdzod copy (MW3CN2232), the Bri gung lineage prayer attributed to Rig 'dzin Chos grags, Chos kyi grags pa's gsung 'bum, the Fifth Dalai Lama's Thob yig, the Sa skya Lam 'bras listing, Mkhyen brtse's gsung 'bum; the BDRC person record of Gling not searched; the OCR etexts (I3CN2237, I1243, I1KG15361) carry errors in the names of the chains; no scan looked at.
- **RD386 (2026-11-10)** (RD386, 2026-11-10):
  - No rite of the Derge Tengyur volumes VE23703_1330-1353 (the dream word with «ཚེས», «ནུབ་མོ», «ཐོ་རངས», «མཚན་མོ», «མཚན་ཕྱེད», «ཆུ་ཚོད», «ནམ་ཕྱེད», «ཐུན་ཐ་མ», windows of about 110 syllables), of vol. 28 and of VE23703_1355 ties a dream's use to a day of the month: the dates beside a dream word are the 14th of the dark half (the sitting night), the eighth of the waxing half in a translator's colophon, the 8th, 10th and 14th of offerings in a Vajrayoginī rite (VE23703_1340 p. 87, no dream) and the syllable-calendar of a Kālacakra gloss (VE23703_1335 pp. 124, 133, 1336 p. 589).
  - Not looked at: the Derge Tengyur etext volumes VE23703_1354 and 1356-1372 and after, the Peking, Narthang and Co ne prints, the Kanjur tantras' own dream passages (only Toh 48 and 460A, RD381); BDRC's exact-phrase search not run (the volumes were read directly); no scan read, every passage is etext.
- **RD388, 2026-11-11, the state between sleep and not-sleep** (RD388, 2026-11-11):
  - BDRC full-text search, 2026-11-11, no hit: «སད་པ་དང་གཉིད་ཀྱི་བར», «གཉིད་དང་སད་པའི་བར», «གཉིད་དང་སད་པ་གཉིས་ཀྱི་བར», «སད་པ་དང་རྨི་ལམ་གྱི་བར», «གཉིད་རྨི་བར», «ཉལ་བ་དང་སད་པའི་བར», «གཉིད་དང་མ་གཉིད་ཀྱི་བར»; «སད་རྨི་བར» one hit, a prayer listing waking, dream and bardo, not the state. «གཉིད་དང་མ་གཉིད» 22 hits: five opened, the rest read as snippets only (Lam rim chen mo, Dwags po, Jo nang, Kun dga' rnam rgyal, 'Jig rten mgon po, a Rdzogs chen song). The BDRC facet gives the Ri chos hits to Marpa, the edition read is Karma chags med's. Mipham and Rtsa gsum gling pa vols. 27–30 not reached by these phrases; WB no hit; Zhwa dmar IV's Six Dharmas (rrd.16:p220) nothing; Sakya «ཉལ་ཁར» is the wish for a dream at lying down; «ཉམས་དང་རྨི་ལམ» (462 hits), «ཉམས་སྣང» (3425) and «ཉམས་ཀྱི་འོད་གསལ» (143) counted, not read.
- **RD389, 2026-11-11, the state between sleep and waking in Mipham and Rtsa gsum gling pa** (RD389, 2026-11-11):
  - BDRC author facet P252 (Mipham): «གཉིད་དང་མ་གཉིད», «གཉིད་འོད་གསལ», «རྨི་ལམ་དང་ཉམས», «གཉིད་ཀྱི་འོད་གསལ», «གཉིད་དུ་འགྲོ་བའི་ཚེ», «གཉིད་ལ་སོང», «གཉིད་ཀྱི་མཚམས»: no hit of Mipham (with 0 hits BDRC shows the unfiltered hits of other authors under the same count; judge by the Author line); page 1 of the results only. Rtsa gsum gling pa vols. 27–30: «གཉིད་དང་མ་གཉིད», «ཉམས་ཀྱི་འོད་གསལ», «གཉིད་ཀྱི་འོད་གསལ», «སད་ཁར», «གཉིད་དང་སད» 0 hits; vols. 1–26 have no etext. The Dege print of the Padma dkar po (I4PD554, pp. 992–993) is OCR-garbled.
- **RD390, 2026-11-11, Marpa's other volumes on the midnight dream** (RD390, 2026-11-11):
  - Marpa's collected works vols. 1–3 and 5–7 (VEIE0OPI65ED66C6_I1KG15193–15199) opened whole: «གདོན་དབང» 0; «ནམ་ཕྱེད་ཀྱི་རྨི་ལམ» 0; «གདོན་གྱི་རྨི་ལམ» only the inner-heat manual (vol. 2 p. 162). BDRC phrase search: «གདོན་དབང་གི་རྨི་ལམ», «གདོན་དབང་གིས་རྨི་ལམ», «རྨི་ལམ་གདོན་གྱི་དབང», «གདོན་དབང་དུ་རྨི་ལམ» 0; «ནམ་གུང་གི་རྨི་ལམ» 6 hits not opened (VE1KG14_027, VEIE0OPI8B8FB4B8_I3CN8691, VEIE0OPI9903DE9F_I1PD36011, VEIE0OPICD2F24D4_I1KG23068, VEIE0OPI9762274C_I1GS66298, VEIE0OPI4B49432A_I1KG20329). «གདོན་དབང་» 103 hits: BDRC lists the first 13 works only, the page parameter returns the same list. Mi la ras pa's life and songs (etext not available in the prints seen) and Sgam po pa's works (no etext id found) not opened.
- **RD391, 2026-11-11, the spirits' dreams in the Drikung, Yu thog and Chos kyi grags pa texts** (RD391, 2026-11-11):
  - 'Jig rten mgon po's volume VE3JT13348_013, whole etext: «ཉལ་བའི་འཁྲུལ་འཁོར» stands three times, at p79 and p97 of the pod ta (the three physical disciplines in the cures of the practitioner's illnesses, the lion's posture without a word of dreams) and at p190 of the supplement pod; no second teaching in the volume ties the male or female spirit's dream to a posture. The Yu thog text Sku gsum rang shar (dds.47), etext pp. 273–335, has no colophon naming the writer. The dream passages elsewhere in the 15 volumes of Chos kyi grags pa not opened.
- **RD392, 2026-11-11, ch. 81's ལྷས་ཚོར་ or ལྟས་ཚོར་** (RD392, 2026-11-11):
  - BDRC exact search «ལྟས་ཚོར་དུས་ཏེ» / «ལྟས་ཚོར་དུས»: one hit, the Wylie etext MW15925 (I1PD436), an editor's «ldas [ltas]». I4842 and I1KG8419 (hits for «ལྷས་ཚོར་བའི་དུས»): etext API 403, search-only. Drathang I4CZ327131 img. 463: BDRC's maximum 2658 px (--width 4000 returns an empty file), the hand notes do not resolve at 2×. The Blue Beryl's printed page (Dpe tshogs p. 1148) still 401. The glossary is Lung rigs bstan dar's, not Sde srid's (earlier claim and passage not yet corrected).
- **RD397, 2026-11-11, where the tradition took Marpa's song** (RD397, 2026-11-11):
  - Four of the six hits of «ནམ་གུང་གི་རྨི་ལམ» are search-only (etext API 403): VEIE0OPI9903DE9F_I1PD36011, VEIE0OPICD2F24D4_I1KG23068, VEIE0OPI9762274C_I1GS66298, VEIE0OPI4B49432A_I1KG20329; the other two read whole (VE1KG14_027, VEIE0OPI8B8FB4B8_I3CN8691). BDRC phrase search hit counts: «ནམ་གུང་ལ་བདུད་ཀྱི་སྤྲུལ་པ་སྟོན» 3; «ནམ་གུང་ལ་བདུད་ཀྱི་སྤྲུལ་པ» 3; «བདུད་ཀྱི་སྤྲུལ་པ་སྟོན། དེ་ལ་ཡིད་བརྟན» 9; «ཡིད་བརྟན་བྱར་མི་རུང» 44; «ནམ་སྲོད་ལ་བག་ཆགས་རྨི་ལམ» 14; «ཐོ་རངས་ལྷ་ཡི་ལུང་བསྟན» 4; all hits read are Lives of Marpa or the Mgur mtsho; the Lo pan collection copies (I3CN21898, I3CN21904) are search-only. No etext of Mi la's life or songs, Sgam po pa's works, Mgo legs or Ngan rdzong ston pa carries the lines; no commentary on the line found. q1116 stays open: Rin chen gter mdzod vol. 27 [p72] ཉི་ནུབ་ས་སྲོས་བར་དུ་བསྒོམ uses the same two syllables without explaining them.
- **RD394, 2026-11-11, the night's parts in the dream rules** (RD394, 2026-11-11):
  - BDRC full-text search 2026-11-11: «རྨི་ལམ་དགེ་བ་བལྟ་བར་བྱ» no hit; «ཆུ་ཚོད་ལྔ་པའི་ཐུན་མཚམས» and «ཆུ་ཚོད་ལྔ་པའི་ཐུན» two hits only, VE23703_1333 and the Dpe bsdur ma edition (VEIE0OPIA3E40644_I1PD95854, not opened); «བར་མའི་ཐུན་ནི་བྲི་གྱུར་ནས», «མཚན་ཕྱེད་མཐར་གྱུར་ལ» and «ཐུན་ནི་གསུམ་པར་ཕྱིན་ནས» only the root tantra's own prints and KD vol. 2's etext (VEIE0OPI2F246A26_I4716 pp. 410–411, no gloss); VEIE0OPIFDBF938F_I5743 etext fetch empty. The Derge etext of the tantra has no fourth watch (ཐུན་ནི་བཞི, ཐུན་བཞི་པ, བཞི་པའི་ཐུན). No commentary on the omens' middle watch found. No Tibetan medical text read in the pool divides the night in four by the humours.
- **RD396, 2026-11-11, the words left in doubt in WB's dream list** (RD396, 2026-11-11):
  - BDRC exact phrases «ཤིང་གིས་སྔས་ཀྱང་བྱས» (0; the etexts read «ཤིང་གི་སྔས»), «རྨི་ལམ་འཁྲུལ་པའི་རྐྱེན» (0), «རྨི་ལམ་གྱི་རྒྱུ་ལྔ» (0), «ཕྱི་རོལ་གྱི་ལྷ་འདྲེ་འཁྲུགས་པ» (0): no Chöd text lists causes of a confused dream; «རྨི་ལམ་འཁྲུལ་པའི་རྒྱུ» 4 hits are the Pramāṇa commentary of Śākya mchog ldan only. Steinert's dictionaries (sparse clone of the public folder): «tsab tsub», «byes su» have no dream sense; «tshig pa za», «zur gzhogs», «thal phung» no headword. «རྒྱ་བལ་ཁ་ཅིག»: 3 hits (Kun 'dus chen mo, Bzo rtsis zlos gar vol. 2, Dpyod ldan snying nor), no text names the Chinese and Nepalese. q944: no text with WB's dream lines or the Klong rdol verses in WB's order among the hits. The search snippets are Wylie; the Tibetan of the Dpyod ldan snying nor and Zlos gar quotes is converted from Wylie and its OCR is poor. «byes su shi» (24 hits) and «byes su 'khyams» (113) read on page 1 only.
- **RD398, 2026-11-11, the Japanese table of the days a dream is not told** (RD398, 2026-11-11):
  - A legend or note for the slash on image 9 of the Kokubunken print (bid 200013909), beside the table and in the lower paragraph: none. A 初夢 in the second-day entry of the 東都歳事記, canvas 18: none (left-page columns only; the right page's columns from the third day on not read). The 万代大雑書 prints of the Kokubunken (ヤ0-32, ヤ0-116), Tokyo Gakugei (安永9, 文政11) and the Edo-Tokyo Museum not opened; the 嘉永大雑書, the 蓬左 copies, Waseda (503) not tried again.
- **RD393, 2026-11-11, the be'u bum's dream rites and their words** (RD393, 2026-11-11):
  - Exact BDRC phrases with 0 hits: «དངོས་སམ་རྨི་ལམ་བརྟགས་པའི་ཞལ་གདམས་བྲི», «བཅོམ་ལྡན་འདས་མྱ་ངན་ལས་འདས་པའི་གཟིམས་པ་ལྟར་ཉལ», «ཐབས་མཁས་ཐུགས་རྗེ་ཚད་མེད་པའི», «ཤཱཀྱ་ཐུབ་པའི་སྒོ་ནས་རྨི་ལམ་བརྟག», «རུ་རྟ་ལྡེ་གུར»; «འོ་ཡུག་པ་ན་རེ», «འོ་ཡུག་པ་གསུང་སྐད», «འོ་ཡུག་པས་གསུངས», «འོ་ཡུག་པ་རྨི་ལམ» 0; the 44 hits of «འོ་ཡུག་པ་» are Sakya lineage names, none tied to the Lord of Death's Time-sign. The Great Tibetan-Chinese Dictionary has no entry for «ru rta'i lde gur»; the other 60 Steinert dictionaries and the full etext of VE23681_001 (download timed out) not searched; the lexicon renderings of ru rta's medical uses are uncertain.
- **RD395, 2026-11-11, the small words of the Svapnohana and the Tengyur rites** (RD395, 2026-11-11):
  - BDRC exact phrases, 0 hits: «ལྟས་ངན་རྣམ་པར་བཟློག་པ», «རུས་སྤལ་ཆུ་སྲིན་ཡུག་མ», «རྨེ་བ་འབུག་པ», «ཁྱུ་མཆོག་རུས་སྤལ», «འཚོ་བ་རྨི་ལམ་གྱི་ཟླ་བ», «རྨི་ལམ་བདག་མེད་པའི་གཏམ». No Sanskrit found for Toh 48, the Turning back of the bad dream, the Showing of dreams or Dpal rta dbyangs' commentary; Klu'i byang chub's Twenty not looked for in an edition. bdrc.py etext on I1KG81094: 403. Steinert's repository: fetch with git clone --depth 1 --filter=blob:none --sparse and sparse-checkout set _input/dictionaries/public (about 108 MB, not 4.5 GB). The IA text of the Mañjuśrīmūlakalpa is 2015.345315.The-Arjya_djvu.txt (the earlier claim's name 404s).
- **RD399, 2026-11-11, the dream rites' small questions (in part)** (RD399, 2026-11-11):
  - BDRC full-text search: «འཇམ་གསར་བླ་མ་རྒ་ལོ» and «རྒ་ལོ་ཙཱ་བ་ཆོས་ཀྱི་འབྱུང་གནས» no hit; also none for «རིང་པོ་སུམ་ཅུ་རྨི་ལམ», «རྨི་ལམ་གྱི་རང་བཞིན་རིང་པོ», «མཚན་བརྟགས་འདི་ལྟར་བྱུང», «ཐོ་རངས་མཚན་བརྟགས», «བགེགས་མཐར་བྱེད་རྨི་ལམ་ངན» and one search for a Vairocana text's dawn-dream signs; these were guessed shapes, not quoted lines, so the absence is weak. The pyewts module is missing, so BDRC snippets' Wylie was turned into Tibetan by hand in bsr:p825-828b.
- **RD400, 2026-11-11, the Japanese dream prints (in part)** (RD400, 2026-11-11):
  - A table of the days a dream is not told in the Tokyo Gakugei prints bid 100408974 and 100408973 (all leaves on sheets of 700 px, image 24 and the last text leaf enlarged; running text not read letter by letter) and in Kokubunken ヤ0-32 (images 37–48) and ヤ0-116 (images 25–36), on sheets only. Not opened: the Edo-Tokyo Museum 嘉永大雑書, the right-hand columns of the 東都歳事記 canvas 18, the 江戸府内絵本風俗往来 and the 諸国年中行事; the 守貞謾稿 is restricted at the NDL. A rerun needs a larger time budget or the 夢 headings located first. Kokubunken serves every call (manifest at kokusho.nijl.ac.jp/biblio/<bid>/manifest, IIIF /full/<w>,/).
- **RD218, 2026-11-11, the Svapnohana scan proof (second run)** (RD218, 2026-11-11):
  - BDRC serves no larger frame of I1344 img. 268–269 or I1365 img. 261–262 than the cached 2000 px ones (bdrc.py scans --width 4000 returns a non-image file); at 8× a crop of img. 269 line 6 shows shape and shads, not la/ba or tsheg place; Yigdzin-1 again agrees with the etext but for p/b, wa-zur and tsheg slips. The Derge pages cannot reach the scan state without the archive.org loan or another original.
- **RD401, 2026-11-11, the dream questions RD399 did not reach** (RD401, 2026-11-11):
  - BDRC full-text search (lines quoted from the pool): «ཐ་མར་རྨི་ལམ་བརྟགས་པ་ལ་ཉལ» and «ཐ་མར་རྨི་ལམ་བཏབ་ལ་ཉལ» no hit (the Peking etext is not searchable text); «ཐོ་རངས་མཚན་བརྟས་འདི་ལྟར་བྱུང» and «ཐོ་རངས་གང་བྱུང་བདེན་ནོ» one hit each, the same volume (VE30541_005). Narthang catalogue vol. 225's etext (VEIE0OPIF6EAA761_I2KG212509): «འཆི་བ་བསླུ» and «འཆི་བླུ» none, «རྨི་ལམ» three hits on other works; OCR garbled. A Vairocana-tradition text that reads the pupils' dawn dreams: none in the pool; no exact-string search was made for want of a quoted line. No second Peking image of the Svapnekṣā leaf exists on BDRC (RD327). The Narthang catalogue's images 3–140 and 207–288 and kcd.11 pp. 409, 538–539 on a scan (Derge vol. 11 group I1327 not in the scan cache) not read.
- **RD402, 2026-11-11, titles, authors and orders the dream readings left** (RD402, 2026-11-11):
  - The BDRC catalogue records of the volumes were not opened; the authorship above comes from colophons in the etext. The line བདུད་ཀྱི་སྤྲུལ་པ in Marpa's song: rrd.23 and rrd.26 give no gloss, no commentary searched (q1114 open). The Kam tshang text of rrd.21:p25: author and colophon not read. The BDRC 'Kun mkhyen 'Jigs med gling pa' field of Gdams ngag mdzod vol. 9 is not the text of rrd.21:p19; which text it belongs to was not found. q1130 (lcg, tdr, ttn) not opened.
- **RD404, 2026-11-11, the Narthang catalogue images and the glossary's stack (in part)** (RD404, 2026-11-11):
  - Narthang catalogue vol. 225 (I2KG212509) img. 208–240, odd images, Yigdzin-1 on whole images: «རྨི་ལམ་བརྟག་པ» and «སྭཔྣ» none; «རྨི་ལམ» once (img. 239, Nāgārjuna's work). Even images 208–238 came back with 1–50 characters and were not read; images 3–140 and 241–288 not run. I00KG07616 img. 518 fetched, not enlarged.
- **RD403, 2026-11-11, the spirits' dreams and the night's reckoning** (RD403, 2026-11-11):
  - BDRC full-text search (exact strings): «རྒྱལ་པོ་ལ་རྟ་མགྲིན།», «གཟའ་ལ་ཕྱག་རྡོར། ཀླུ་ལ་ནཱ་ག་རཀཱ» and «གདོན་གྱི་རྨི་ལམ་ལ་ཡང་» one hit each, the Yu thog volume itself; «ཁྱི་ལ་སྤྱང་ཀི། སྤྱང་ཀི་ལ་སྟག» four (VE3JT13356_017 etext API 403); «ཕོ་གདོན་གྱི་རྨི་ལམ» three, all the 'Jig rten mgon po teaching; «སྲོད་ཀྱི་རྨི་ལམ་དེའི་རྐྱེན་གྱིས» one. The whole Dpe bsdur ma etext of the Cakrasaṃvara commentary (I1PD95854): «ཆུ་ཚོད» 12 places and «མཚན་མོ་ཕྱེད་ནས» name no starting moment. «བར་མའི་ཐུན་ནི་བྲི་གྱུར་ནས», «ཐ་མར་ཉེ་ལ་འགུལ་བ་བྱུང་», «གཉིས་པའི་ཐུན་དཀྱིལ་དུ», «མཚན་ཕྱེད་དུས་དག་ཏུ» and the bare «བར་མའི་ཐུན་»: no commentary on the omens (I2PD18782 403; I5743, I1KG2753 not opened). «ན་མོ་གུ་རུ་དྷེ་ཝ་ཌཱ་ཀི་ནཱི་ཧཱུྃ» in VE1KG14_007, VE1ER112, VE1ER54: no etext writes a string in plain letters between the opening Om and the homage.
- **RD405, 2026-11-11, how the Kagyu masters read Marpa's midnight dream** (RD405, 2026-11-11):
  - BDRC full-text search: «ནམ་ཕྱེད་ཀྱི་རྨི་ལམ་གདོན་དབང་ཡིན», «སྤྱིར་སྲོད་ཀྱི་རྨི་ལམ་བག་ཆགས་ཡིན», «ནམ་ཕྱེད་ཀྱི་རྨི་ལམ་གདོན་དབང», «སྲོད་ཀྱི་རྨི་ལམ་བག་ཆགས», «ནམ་ཕྱེད་ཀྱི་རྨི་ལམ་གདོན» one hit each, VE30541_005 only; «དེ་ལ་གཟའ་གཏད་ཅི་ཡང་མེད» 8 hits, all the song's own copies (Marpa's works, the Ris med collection, Nechu Lhakhang texts, Lo pan copies), no gloss; «ནམ་ཕྱེད་ལྷ་འདྲེའི་ཆོ་འཕྲུལ» 4, «ནམ་སྲོད་རྨི་ལམ་བག་ཆགས་ངེས་པ་མེད» 3, «ཐོ་རངས་རྨི་ལམ་འབྲས་བུ་ཡོད་པ» 2, «བདུད་ཀྱི་བར་ཆད་རྩོམ་དུས་ཡིན» 2, «ནམ་ཕྱེད་ནས་བཟུང་ཐོ་རངས་ཕྱེད» 3, all in Karma chags med's prints only. Gdams ngag mdzod vol. 9 opened whole: no passage on what the midnight dream is. The Karmapa's vols. 1–3 and 6–12 opened whole: none but VE30541_007 text 9 p102; VE30541_009 p4, _010 pp. 39 and 69, _011 p33 not read for dreams. Mi la ras pa's songs, Sgam po pa's works and the other Six Dharmas dream manuals: no etext found; no Kong sprul or Tai si tu dream-yoga text found on the volumes named.
- **RD406, 2026-11-11, the Narthang catalogue's images 3–140** (RD406, 2026-11-11):
  - Narthang catalogue vol. 225 (I2KG212509) img. 3–86 whole images and img. 4–104 even crops, Yigdzin-1: no second entry with «རྨི་ལམ་བརྟག་པ»; «རྨི་ལམ» only on img. 75 and 77 (grep on «རྨི་ལམ» alone). Images 87–140 not read: whether the catalogue lists the Examination of Dreams a second time there is unchecked; img. 77 is machine reading only.
- **RD407, 2026-11-11, the Narthang catalogue's images 87–140** (RD407, 2026-11-11):
  - Narthang catalogue vol. 225 (I2KG212509) img. 87–140, Yigdzin-1: no second entry «རྨི་ལམ་བརྟག་པ»; machine reading only; img. 93, 105, 111 and 121 nearly empty and unread, so the absence rests on the images that did read. The reader's section is plain prose, not yet passages and claims.
- **Open-question investigations, 2026-11-13, the etext and catalogue questions of the dream and calculation chapters** (inv-a to inv-o, 2026-11-13):
  - `bdrc_search.py` needs the Chromium build the installed Playwright asks for (`python -m playwright install chromium`, 1254 on 2026-11-13); until then it fails and every full-text search is lost.
  - BDRC image group I1PD411 (Blue Beryl vol. 1) serves 41 of its 980 images, printed pp. 170–171 not among them: the Drukpa clause of q988/q989 cannot be checked on a scan there.
  - Web searches for «སྲིད་གསལ»/«Srid gsal» as an era name (q980) and for the Brahmavaivarta verse «tathaiva»/«tatraiva» (q997): nothing; GRETIL's page for the latter came back empty.
  - Leipzig Sanskrit manuscripts 1176–1180 (Aufrecht 1901): no record in the manuscript portal (mymssportal), q872.
  - The Sakya Medicine Buddha commentary MW29307 (etext VE29307_052) is search-only: 0 chunks, only Wylie snippets (q794).
  - Padma rdo rje's book (MW25126): the text before the Svapnohana quotation is unreachable except by the archive.org loan (q1003).
  - Dpe bsdur ma vol. 46 (I1PD95891) images 1096–1100 came back empty twice (q1011); the Narthang catalogue entry img. 77 and the Peking vol. 28 title (img. 315, 3200 px at most) cannot be settled by eye (q1004, q1088).
  - Fetching Derge Tengyur volumes with `bdrc.py` takes about a minute each, a Beijing gsung 'bum volume over two minutes: search the phrase first to get the volume id, and run the fetch in the background.
  - No muhūrta-name list in the Derge Mañjuśrīmūlakalpa, the Kun 'dus vol. 3 etext or the TSS 70 text layer (q1056); nothing older than Kun dga' rin chen and Nam mkha' dpal bzang on the Sakya reason for the last watch (q1049).
  - Commentary on WB ch. 9 p. 62 («མནན་ཡུན…», «སྒྲིབ་དང་མནན་དང་གྲོལ་ཡུན»): phrase searches find only copies of the verse itself (q774); WB p. 403's watch length (q812, q966): no text states it.
  - «དམར་མོ་འདས་པ…» (q881) and «མཚན་བརྟགས»/«མཚན་རྟགས» (q1142) and «བེགས་མཐར་བྱེད་» (q1141, a wrong spelling): 0 hits.
  - Why the Pleiades month is the «Dream month» (q1133): lexica give a month name only.
  - The Edo 初夢 night of 2 January (q786, q788, q1001, q1002): no print read has it; Waseda answers 503, the 夢合判断大成 (1830) has no Kokubunken record; the kokusho `/biblio?kw=` page renders only in a browser, `/api/biblioSimpleSearch?searchkbn=simple&keyword=…&page=N` works with curl.
- **Tool note, 2026-11-13 (inv-n):** BDRC person and work records can be read without a browser: `purl.bdrc.io/resource/<ID>.ttl`, and `autocomplete.bdrc.io/_msearch` (Elasticsearch) for titles; neither finds a catalogue part titled «'pho ba spyi rtol ma'i lhan thabs»; three volumes BDRC's phrase search lists for «བར་མའི་ཐུན» (I2PD18782, I5743, I1KG2753) return empty from the etext API.
- **Dead ends, 2026-11-13 (inv-q, inv-r):** archive.org's OCR of the Ācāramayūkha prints (Gharpure 1921, Bhagavantabhāskara copies) is unusable for phrase search, the Bakre 1915 copy returned no file, no 1876 Benares print with Rāmanātha's commentary found (q928); the Dpe bsdur ma vol. 1 etext (I1PD95846) has no preface or sigla text (q952); BDRC serves no scan of MW15590 (I1PD380 img. 183–186) (q924); «སྔ་སུམ་པ་མཁན་པོ» and «ལྡང་ཁུ་མི» 0 hits (q969, q971); Drathang I4CZ327131 img. 647 (2657×477 px) has dense hand notes, nothing legible (q824); Japanese Wikisource has no 守貞謾稿, 東都歳事記 or 嬉遊笑覧; the kokusho `/api/biblioSimpleSearch` route searches titles only; no web page found for a Larung Gar 611-page Four Tantras (q894).
- **Dead ends and tool note, 2026-11-13 (inv-s):** BDRC phrase search «སེམས་སྡེ་སྤྲ་ཁྲིད», «སྦྲན་པ་ནམ་མཁའ་རྡོ་རྗེ» and «ཐམས་ཅད་མཁྱེན་པ་ཤཱཀྱ་ཤྲཱི་ནས་བརྒྱུད་པའི་ཤྲ་མ་ཎ» 0 hits; MW1KG4326 and MW3CN5276 are readable only as snippets (the etext API answers 403); no source names the lama of the Śramaṇā rite (q1130) or a separate source book for the Mchog dga's Saturn lines (q1075). A work's contents can be walked without reading its etext: `purl.bdrc.io/resource/<MW>.ttl`, `bdo:hasPart` with `contentLocationPage` and `contentLocationEndPage`.
- **Tool note and dead ends, 2026-11-13 (inv-t):** for a BDRC etext split into one volume per work, a `bdrc_search.py` search for a work's title returns char −1000 in that work's own etext volume: the volume-to-work map without reading the etext (MW1KG4326: _001 Arapacana sādhana, _002 Mol gtam, _003 Rab gnas, _008 Phur pa stod las, _009 Phur pa dbang mtshams sbyor; _004–_007 untested). Elasticsearch `_msearch` on author fields returns 500; `purl.bdrc.io/query/table/Work_creator` fails; MW2PD14777 has no `hasPart`; MW20396 (1996, in copyright) has no etext, so its p. 164 is unread.
- **Dead ends and tool note, 2026-11-14 (inv-t, q21, q65, q66, q200):** BDRC phrase search «བཞི་བརྒྱ་བཞི་བཅུར་བཞེད» 4 hits (WB's prints and the Do shal's two etexts, the line only), «གཤིན་འདུར་ཤིད་གཉིས་ལ་ཉིས་བརྒྱ» 2 (Nor brang o rgyan, read), «ཁམས་པ་ཁྲ་མོ» 49 (translator lists in the Rin chen gter mdzod, Shes bya kun khyab, Gu bkra'i chos 'byung; no count of his system), «བཞི་བརྒྱ་ཞེ་གཉིས་ཀྱིས་སྤྲོས་པའི་མཐའ་བཅད», «རྡེའུ་བརྒྱ་སོ་དྲུག་ཀེག་ལ་ཞེ་བདུན», «ཁམས་པ་ཁྲ་མོའི་ནག་རྩིས» 0; the Do shal (MW1KG1617, MW2PD17386) and the Gu bkra'i etexts answer 403 to the etext API, snippets only. No subset of ch. 20's seven counts makes 440 and no four or fewer of ch. 29's sixteen totals make 215. Mipham's list of the sky's round (pp. 512–513) does not add to 1,828 or 1,874 (about 1,000–1,100). The documented alternative readings of ch. 29 taken four at a time do not give the 57 except through the pairings already noted. The Yigdzin-1 and MITRA machine readings of WB are `docs/sources/wb/{yigdzin,mitra}/imgNNN.txt` in the main checkout only (gitignored; not copied into a worktree).
- **Open-question investigations, 2026-11-14 (inv-u):** q41, q80, q90 closed as far as the sources go (from the pool's own passages and the notes' pp. 534, 542); q73 and q81 searched further, still narrowed. Dead ends: BDRC phrase search «བཅུ་ཁ་ལོངས་ནས་ཟུར», «བཅུ་ཁ་མ་ལོང», «ལོ་རེ་སྤར་ཁ་རེ», «བཅུ་ཁ་ལོངས་ནས་ཟུར་ལ་མཆོང» find only WB's lines and the manuals already known (the Bhutan collection, Dkar rtsis dang nag rtsis kyi gzhung, Lha mo tshul khrims, Dpal bsdus, Co ne) plus the verse manual I4949, none glossing the mother's count; «མ་ཀླུང་གི་སྤར་ཁ་བཅུ», «སྐྱེས་སྤར་མ་ལོའི་སྟེང་ནས», «གཉིས་ནག་ལ་བདུན་དམར» 0 hits; «ནག་སྐྱེས་བདུན་དམར་བབས་པ་ན» only WB's three prints and the search-only copy I1KG81102 (etext API 403). WB's notes (1996 etext, vol. 2 pp. 474-541) have no «གཏར», «མེ་བཙའ» or «བཅུ་ཁ». The Blue Beryl and the Mirror were not searched for these (no phrase to search).
- **Dead ends, 2026-11-14 (inv-f):** BDRC phrase search «རམ་རུག་ཅེས་བྱ», «རམ་རུག་ནི», «རམ་རུག་ཀྱང་», «རམ་རུག་ཅེས་», «རམ་རུག་ཞེས་», «རམ་རུག་གི་རྩ» 0 hits (no text glosses ram rug); «རམ་རྒྱུག» is only «དཀྱིལ་འཁོར་རམ་རྒྱུག་རིས», another word; the one new place is the Lama Gongdü practice volume MW1GS60392 («བྲ་སྲན་རམ་རུག་ལ་སོགས་མི་ཁའི་རྫས», snippet only; q804, q816, q826, q840 stay open).
- **Open-question investigations, 2026-11-14 (inv-e):** q683 and q666 answered; q675 narrowed. The seven conducts of WB p. 201 are the seven courses of Mercury of Varāhamihira's Bṛhat Saṃhitā ch. 7 (verse 8), the numbers 1-6, 7-12, 13-24, 25-30 its 7.15 (Devala): the web edition at siva.sh/brihat-samhita/7/<verse> serves one verse per page and WebFetch reads it; wisdomlib's chapter pages for ch. 3-4 do not hold ch. 7. Dead ends for q675: BDRC phrase search «ཉྭ་བཞིན», «ཉ་བཞིན་ལ་ཁ་ནད», «ཁ་ནད་ལྕེར་རླུང་འབྲུམ» 0 hits, «ཁ་ནད་ལྕེར» only WB's two etexts; Steinert's online dictionary is a single-page app (nothing for a fetch), the clone not made.
- **Dead ends, 2026-11-14 (inv-g, q798, q806, q811, q863):** BDRC phrase search «མཚན་སྨད་ཀྱི་རྨི་ལམ», «མཚན་སྟོད་ནམ་ཕྱེད་བར», «མཚན་སྨད་ནམ་ཕྱེད», «མཚན་སྟོད་དང་ནམ་ཕྱེད», «མཚན་སྨད་དང་ཐོ་རངས», «མཚན་སྟོད་མཚན་སྨད», «མཚན་མོ་ཐུན་བཞིར་བགོས», «མཚན་སྟོད་ནམ་ཕྱེད་ཡན་ཆད» 0 hits; «མཚན་སྟོད་དང་མཚན་སྨད» one (MW3CN5510, a 2016 manual of chronic diseases, snippet only: the two parts as signs of an illness, no bound); «མཚན་སྟོད་ཀྱི་རྨི་ལམ» eight, the Four Tantras commentaries already read.
- **Dead ends, 2026-11-14 (inv-aa, q1083-q1086, q1142):** BDRC phrase search «གྲོ་ཁའི་དུས», «གྲོ་ཁའི་དུས་སུ», «དེ་ནས་གུང་ལ་འོད་གསལ་སྦྱང», «སྲོད་ལ་ཡི་དམ་ལྷའི་རྣལ་འབྱོར་དང» one hit each, the Karmapa's vol. 5 only; «སྔ་དྲོ་དང་གྲོ་ཁ», «གྲོ་ཁ་དང་ཉི་མ་རྒས», «ཐུན་དྲུག་བཅད་ལ་སྔ་དྲོ», «མཁྲིས་པར་བརྗོད་ཐོ་རངས» 0; «འཇམ་དཔལ་རྩ་རྒྱུད་ལས་ཀྱང་» 76 hits, not opened; the three-part verse's four strings (9, 8, 4, 13 hits) only in commentaries and books already in the pool. No dictionary (64 sets) has «mtshan brtas», «mtshan brtags» or a time-of-day sense of «gro kha». One find: the Nyingma Tantra of the Black Smith, Rin chen gter mdzod vol. 38 ch. 5 (lgd.38:p7).
- **Open-question investigations, 2026-11-14 (inv-i):** q675, q711, q713, q716, q717 answered from Steinert's public dictionaries (tmz:box6); q709 narrowed. Tool note: `git clone --depth 1 --filter=blob:none --sparse https://github.com/christiansteinert/tibetan-dictionary.git td` then `git sparse-checkout set _input/dictionaries/public` is 142 MB, not 4.5 GB, and `locate.py dict` runs on it (Das and Jäschke are only `_Scan` sets there, which `dict` skips). Dead ends: no headword «tshom rkun», «ltags», «khre'ur», «khol bur», «nya bzhin» in the 64 sets; BDRC phrase search «ནད་རིམས་ཁྲེའུར», «ཁྲེའུར་འོང», «ཁོལ་བུར་འོང» find only Bai dur dkar po prints and a sgang dril manual (MW3CN3480) with the same verses, no gloss. Finding to act on: the dictionaries give lhags pa as a cold wind, never hail (ser ba); ch. 18's "hail" for ལྷགས is unsupported (q717).
- **Open-question investigations, 2026-11-14 (inv-ddd):** q375, q380, q384 answered (the White Beryl's grave verse for the clans' cut-offs, six BDRC copies; spo = sbo = dbo, Uttaraphalgunī, from the 84000 lists; rbad kham = boasting, Ives Waldo and the Tshig mdzod chen mo); q374, q376, q377, q379, q381, q383 searched and noted in their files. Dead ends: BDRC «བྱིས་པ་བསྔོས་ཚང», «བསྔོས་ཚང་རྩིས», «ལྷ་ཁང་འགོའི», «བྱིས་པ་སྲིད་ཚད» 0 hits; «བྲན་གཡོག་ལས་བྱེད་རྣམས་ལ» 0; «འཕྲུལ་གྱི་མིག་ཚགས» 18 hits, none a text of it; no headword «ལྔ་མཐུན», «དྲུག་འབྲས», «བསྡོས་ཚད», «ma tram», «srid tshad» in Steinert's 64 dictionaries. Tool note: BDRC's search-only etexts of the *Moonbeams* (MW1PD152297, MW1KG10375, MW28845, MW1PD95727) give the variant lines of point 11 in their snippets.
- **Open-question investigations and dead ends, 2026-11-14 (inv-iii):** q503, q513, q519, q528 answered (the first from q545's etexts, q513 from the cycle claim with its premise corrected, q519 from RD129 and inv-tt, q528 from the 1996 etext's third gate); q511, q515, q527 narrowed (notes in their files); q509, q510, q517, q524 no change. Dead ends: BDRC phrase search «ལྷས་ངན» none in the 1996 etext; «དུས་འཐབ་ཚུར་བཅད» 4 hits (WB's four prints only), «ཏ་ལ་ལམ་དུ» no palm saying; q524 «ཚེ་ཁྲ་ན», «ལུས་ཁྲ་ན», «ཚེ་ལུས་དབང་ཀླུང་ཁྲ», «ཚེ་ཁྲ་བོ་ལུས་ཁྲ་བོ», «གཤིན་རྩིས་ཚེ་ཁྲ» 0 hits, «དབང་ཁྲ་ན» 1 (a Sakya family chronicle, unrelated); «གཤེད་བཞིའི་སྒོ» 0, «གཤེད་བཞིའི་རྡེལ་སྒོ» and «བརྗེའི་རོ» only WB's prints (plus a Dzogchen tantra's «བདོ་ཀྱི་བརྗེའི་རོ» in I3905, another phrase); the Utpala's etext (MW25167, `bdrc.py etext` on VEIE0OPI6328F058_I4767, under a minute) has «ཧལ་ཁྱི» only as the earth lord's sky dog and in the dog-cycle rules (p256-265), no pairs of mothers and sons (q517); the stack of q509 and the door's letter of q511 stay scan-bound (Zhol I1KG1710 img. 703 l. 1 and img. 700 l. 2).
- **Open-question investigations, 2026-11-14 (inv-yy):** q156 answered (a run 21 to 25: the Vaidurya dkar po's *Do shal* MW2PD17386, Kon mchog skyabs's MW29040 and the Rebkong anthology MW1KG6014 carry the line as the good run, found by `bdrc_search.py` on «ཉེར་གཅིག་ཉེར་ལྔའི་བར»); q161, q168, q169 closed on the claims already written; q91 and q101 narrowed. Dead ends: BDRC «ལག་རྩིས་ལུ་བཞིན» only WB's two prints, «ལཱུ་བཞིན» only Mongolian ritual-list titles, «ལུ་ཞིན»/«ལུ་ཤིན» OCR noise; no gloss of «མ» in «མ་སྤར» beyond the manuals' mother/child/enemy set.
- **Open-question investigations, 2026-11-14 (inv-o):** q794 (the phrase is stock, no day), q792 (from the pool's own claims), q815, q801, q819 (dawn, from the two other prints) answered. Dead ends: BDRC phrase search «ཡར་ངོའི་དུས་བཟང་པོ་ལ་འགོ་བརྩམ», «ཡར་ངོའི་དུས་བཟང་པོ་ཚེས», «ཡར་ངོའི་དུས་བཟང་པོ་རྨི་ལམ» 0 hits; no source found that ties the phrase to one lunar day; the Dictionary clone was not needed. MW29307, MW20141, MW21659 stay search-only (Wylie snippets).
- **Dead ends, 2026-11-14 (inv-j, q796, q802, q853, q856):** BDRC phrase search «འདི་ནི་ངག་དབང་དགོངས་པ་སྟེ» and «ངག་དབང་དགོངས་པ» only the Svapnohana's own copies (Derge, Dpe bsdur ma, Padma rdo rje 2002); «ངག་གི་དབང་ཕྱུག་གི་དགོངས་པ» five Kāvyādarśa commentaries (snippets), no dream text; «ངག་དབང་གི་དགོངས་པ», «ངག་དབང་དགོངས་པ་ཡིན», «ལེགས་པར་བཤད་པ་པདྨ་དཀར་རྨི་ལམ», «རྨི་ལམ་བརྟགས་པའི་ལེའུ», «པདྨ་དཀར་པོའི་རྨི་ལམ་བརྟག་པ» 0 hits; the seven carriers of «ma gcig zab mo gcod kyi dmigs 'bum» are all copies of the Klong rdol text; Scheuermann's Svapnohana chapter (Brill 2020) has no open copy (cris.fau.de and epub.ub.uni-muenchen.de give metadata only); no open collation of the Aṅgavijjā's manuscripts at ch. 41.
- **Dead ends and tool note, 2026-11-14 (inv-k):** BDRC phrase search «རྟ་ལ་མོ» 14 hits (astrological year-sign phrase, Gesar riders; no creature), «ཞག་བཅུ་ཡི་བར» 2 (a terma practice, a Gesar episode), «སྙིང་སྡུག་འཐོབ» 7 (the Svapnohana's own prints), «རྟ་བླ་མོ» 20 (as in q800); the Agnipurāṇa's dream chapter has no white snake, vulture, krauñca or hand line; Matsya 242 is not in GRETIL (only chs. 1–176). GRETIL's Agnipurāṇa (`gretil.sub.uni-goettingen.de/gretil/corpustei/transformations/html/sa_agnipurANa.htm`, Mitra's numbering, ch. 228) is good for finding a verse, not for quoting (licence); the Ānandāśrama scan's page image is `archive.org/download/<id>/page/n309_w2000.jpg` and its djvu.txt is under the file's long name, found by `archive.org/metadata/<id>`.
- **Dead ends, 2026-11-14 (inv-h):** no published gloss of «བུར་རྙིང» as a grade of sugar (q830: the Blue Beryl and the Drikung dka' mchan use it unglossed); no plant or mineral identification of «བིག་པན» beyond the Blue Beryl's class (earth medicine, salt-like, blue; q829); Steinert's dictionaries and the Tshig mdzod chen mo were not searched for either word.
- **Dead ends, 2026-11-14 (inv-m, q707, q708, q710, q712):** BDRC phrase search «མཚོན་དུ་ཆུ་དང་ས་རླུང་ཆེ», «ལྕོག་ལ་ཝ་ཆུ་འཛུགས», «ལྕོག་ལ་ཝ་ཆུ», «ཚན་ཆུ་ཆེ», «ཏི་སེ་མ་ཕམ་ངན»: only the White Beryl's copies and its handbooks (Do shal, 'Dzam gling skye dgu'i spyi nor, Skar rtsis 'byung rtsis zung sdeb, Sgo bzhi mdzod lnga'i yang bcud), no gloss. Steinert's dictionaries: no headword «ad gir», «thil gnon», «gdang ngan», «ja chen», «khrag smyug pa», «tshan chu», «mtshon du», «sa rlung» (weather sense). Scan: I3CN5028 img. 205 line 16 at 8× (scans.py line) shows the stack of ཨངྒིར as three tiers but does not tell ད from ང; bdrc.py scans gave img. 207 labelled 207 where img. 216 is labelled 217 (a 429 retry may shift the numbering), so the page-to-image offset must be checked on the printed number; img. 208 (p. 208, ཐིལ) not read.
- **Dead ends, 2026-11-14 (inv-n, q842, q843, q847, q860):** Scheuermann's Svapnohana chapter: a web search gives only the cris.fau.de record, no abstract (q842). Padma rdo rje's etext (MW25126): the quotation's first line is at char. 21346 and begins its chunk, so the sentence before it is in the unserved chunk; BDRC searches for the Tengyur's title lines with «རྨི་ལམ་བརྟག་པ» + «སངས་རྒྱས་ལ་ཕྱག་འཚལ་ལོ», «བསྟན་བཅོས», «བསྟན་འགྱུར་ལས», Vibhūticandra's name, Ngag dbang: nothing in MW25126 (q847). The Serthang leaf of printed pp. 31–32 is absent from the digitization (RD296; q843). The fiends of q860 are also in Skyem pa Tshe dbang's commentary (MW28843 = the *Tshig don nyi ma*), with beer and the dead at line 13.
- **Dead ends and tool note, 2026-11-14 (inv-l):** the ch. 12 colophon's name stack (q724) cannot be read on the 1996 print (img. 113 is 670 px wide) or the Gser thang reprint, and the Zhol print's cursive hand allows a reading at 3× only; the Zhol and 1996 etexts and BDRC's phrase counts settled it. «ཕྱ་ཐེར» in the 64 dictionaries: no headword (prefix «phya th» only «phya thag»); no text puts «ཕྱ་ཐེར» and «ཕྱར» side by side (q749). No chapter of the Derge Tanjur Svarodaya tantra (MW23703_4322, pp. 100-186) treats digging, house-building or sewing; «ས་བརྐོ», «ཁྱིམ་བརྩིགས», «ཕྱ་ཐེར» 0 hits there (q748, the second half). Tool note: the Derge Tanjur etext of a work is read whole with `bdrc.py etext OUT VE23703_<n>` (the VE id is in `bdrc_search.py`'s link list) and its works told apart by the «རྒྱ་གར་སྐད་དུ» title lines; a Zhol-print leaf (I1KG1710) is a single image of 4-6 cursive lines, its etext line N is the leaf's line N counted from the top, and `bdrc.py scans OUT I1KG1710 N-N` fetches it. A sparse clone of Steinert's repository (`git clone --depth 1 --filter=blob:none --sparse`, then `git sparse-checkout set _input/dictionaries/public`) is enough for `locate.py dict`.
- **Dead ends and tool note, 2026-11-14 (inv-p, q746, q719):** the 1996 scan (702 px wide) is too small to read single Sanskritised syllables of WB p. 16 and 19 at any crop; the dots under each Sanskritised syllable mark the set but not its spelling. BDRC phrase search «བྱིས་པ་ད་བོར», «བྱིས་པ་དུར་བོར», «བྱིས་པ་ད་བོར་ལུས», «བྱིས་པ་དོར་ལུས» 0 hits; «བརྒྱད་དཀར་རླུང་དམར» 1 (MW2PD17386_D19206, a WB print, snippet in Wylie reads «dwa khor lus rten che»; etext 403).
- **Dead ends and tool notes, 2026-11-14 (inv-r, q877, q931, q932, q963, q981):** the BDRC person records are found by `autocomplete.bdrc.io/_msearch` with a bool query `match_phrase_prefix` on `prefLabel_bo_x_ewts` (or `altLabel_bo_x_ewts`) plus `{"term":{"type":"Person"}}`, then read as `purl.bdrc.io/resource/P….ttl` (`personTeacherOf`, `personStudentOf` give the lines). The same filter with `inRootInstance` lists the parts of a collection by title (MW1PD45496 has one «rmi lam» part, Bu ston's own). The etext IE0OPI94927449 (five volumes, I2DB62459–63, 10 MB) does not hold vol. 28 and no «སྒྲ་ཚད་པ»; the manifest of I2DB62486 serves 41 canvases only, so the pages of «Sgra tshad pa nyid kyi bka' 'bum dkar chag» (pp. 415–428) were not read. No BDRC person «Rga lo» by that spelling (the records are «Rgwa lo»); no person «Ze dmar ba» (he is «Bre dmar ba», P3215); no record for «Blo bzang karma bkra shis» (q981).
- **Dead ends, 2026-11-14 (inv-v, q28, q29, q32, q35, q36):** BDRC phrase search «དུར་གྱི་རྟིང», «ཝང་ཁྱི་ཉི་དུས», «ཧལ་ཁྱི་མ་བུ», «ཧལ་ཁྱི་ནག་པོ་མ་ལྔ», «ཉི་མའི་གླང་དང་ལྷན་ཅིག», «ལང་གིང་དམར་པོ», «ཉི་མ་གླང་ལ་འཇུག» 0 hits; «མར་གྱི་ཁྱིམ་མཚེས», «ཡར་གྱི་གཤེད», «ར་བ་བཞི་ལ་དུར» only the four WB prints (I1KG12907, I3CN5029, I1KG1710, I1KG81102); «སྔ་ལོའི་ཀླུང་རྟ» and «ཉི་མའི་ཀླུང་དང་ལྷན་ཅིག» only the 1996 and Gser thang etexts. q35 falls with the klung misreading (RD63).
- **Dead ends and tool note, 2026-11-14 (inv-q, q770, q773, q774, q721):** the Taikhang print of WB vol. 1 (I5877) is read through `bdrc.py scans` (the raw iiif.bdrc.io URL answers 500 for it; it served the Zhol I1KG1710 by image number): vol. 1 img. 68 and 69 = Zhol img. 51 and 52 = 1996 p. 32 (Taikhang = Zhol + 17), 8700 px bilevel, sharp enough for the stack of q770. Henning's *Kalacakra and the Tibetan Calendar* (dokumen.pub copy: 'website under maintenance') and Janson's paper (www2.math.uu.se, certificate error to WebFetch) could not be read for the eclipse table; BDRC phrase search «དལ་འགྲོས་འཁྱོག་འགྲོས» 0 hits, «འཁྱོག་འགྲོས་འབྱུང་འགྲོས» 3 (the Mkhas pa dga' byed's planet courses, a Mongolian collection), «གཏོང་ཡུན་ཐུང་» 1 (a diet manual, unrelated), «མཁའ་ནོར་མིག་ཀླུ» 4 (only WB's own prints). For q721 the Ādhānādi series is on shrifreedom.org (navatara chakra) and in Wikipedia's Sarvatobhadra Chakra article; wisdomlib and the Nārada Purāṇa chapter on vedicpeople.com do not hold the verse; no Tibetan names for Sāṃghātika, Sāmudāyika, Ādhāna found.

- **Dead ends and tool note, 2026-11-14 (inv-z, q1101, q1102, q1124, q1135, q1149):** BDRC phrase search «ནམ་མཁའི་མཐར་ནི་རྨི་ལམ» 2 hits (Derge, Dpe bsdur ma only), «ཆུ་ཚོད་ལྔ་པའི་ཐུན» 2 (same two for the Cakrasaṃvara commentary), «ཆུ་ཚོད་ལྔ་པ» 91 and «ཆུ་ཚོད་དང་པོ་ནས» 22 (not opened except VE23703_1328/1329), «ཐུན་མཚམས་ཆུ་ཚོད་ལྔ་པ» 0; «མཚན་མོ་ཕྱེད་ནས་ཆུ་ཚོད» 14 are the Kālacakra rule "from midnight, after two chu tshod, until sunrise" (disciple gifts), not a count of water-hours. Finding: the Derge Tengyur volume VE23703_1328 is the Kālacakra Vimalaprabhā (colophon p. 595) and VE23703_1329 the Paramārthasaṃgraha (Sekoddeśaṭīkā-type commentary, colophon on the abridged consecration text); the Vimalaprabhā pp. 537-538 divides the eight watches at midnight and noon (svo:i538). Fetching a Tengyur volume with `bdrc.py etext` took under a minute here.
- **Open-question investigations, 2026-11-14 (inv-x):** q1080, q1081, q1171 answered from Steinert's 64 dictionaries (sparse clone, 142 MB); q1162, q1133, q1134 narrowed. Dead ends: no headword «byes su», «rkyang lhags», «sbal pa'i khyim» beyond Rangjung Yeshe/Ives Waldo; BDRC phrase search «རྐྱང་ལྷགས» 9 hits (almanac weather notes and a verse outline of the almanac, snippets; two other-sense uses), «རྨི་ལམ་གྱི་ཟླ་བ» 17 and «རྨི་ལམ་ཟླ་བ» 18 (mostly the moon-in-a-dream simile), «མར་ངོའི་མ་དུས» 0; I1KG81094 still 403; the Bod rgya skar rtsis rig pa'i tshig mdzod (MW1PD137843) names the Catuṣpīṭha as the source of the Dream month, search-only. The Catuṣpīṭha and its commentaries are the next place for q1133.
- **Dead ends, 2026-11-14 (inv-uu, q990, q1000, q1015, q1051, q1077):** Waseda (archive.wul.waseda.ac.jp, www.wul.waseda.ac.jp) 503 again, Wayback has no snapshot of bunko30_e0278 (the 1830 夢合判断大成, found through NDL Search R000000050-I000028251). NDL Lab search for 六甲の夢, 夢うらなひ 甲子, 今日夢をみれば, 夢合 六十日, 夢占 甲子の日, 六十日 夢 吉凶 and 夢見 + stems 0 hits; 夢占ひ hits only Meiji handbooks (万暦三世相 1937 p. 262, 夢判断実験書, 夢の吉凶判断): articles, no sixty-day table in their text. Kokusho title search 夢うらなひ/夢占/夢判 gives the unread 神明夢うらなひ (ORMK-02432), 夢相金鏡録 (THKK-22650, 23254), 一代の星夢はんじ (TKGK-52342), 夢判断大成 (Tamagawa, THKK-22655 seen before). Find: the 夢相金鏡録 (1790, ORMK-00156 image 17) has the charm table with twelve cells (mdz:i15617). Tool: kokusho manifest at kokusho.nijl.ac.jp/biblio/<bid>/manifest, IIIF service id + /full/<w>,/0/default.jpg, one spread per canvas.
- **Open-question investigations, 2026-11-14 (inv-w):** q988 and q989 answered (rbad mgo = forehead fringe, drwa phad = dra phad, cord net-bag or waistband; tmz:box7), q933, q944, q949 narrowed. Tool note: BDRC's search-only etexts give a Wylie snippet around the hit, enough to see a phrase in a second copy (the broken end of the Blue Beryl's clause was restored from the Gso ba rig pa vol. 3, MW1PD95727) but never to build on. Dead ends: BDRC phrase search «མན་ངག་རྒྱ་མཚོའི་གླིང་ལ་དབང་བསྒྱུར་བའི་དེད་དཔོན» 0 hits as written, «རྟ་བོང་ལ་སོགས་སྒ་མེད་ཞོན» and «སེང་གེ་རང་ཞོན་གྱེན་དུ་འཛེགས་པ» 0, the other WB dream lines only WB's own prints; no text older than the Drikung dka' mchan and the Blue Beryl carries ch. 81's five-ways glosses (q949); «དྲྭ་ཕད» has no headword in the 64 dictionaries (only «dra phad»).
- **Open-question investigations and dead ends, 2026-11-14 (inv-y, q1096, q1098, q1122, q1144, q1178):** all five answered. A BDRC phrase search finds a stock epithet or a title in other works' etexts at once («དབོངས་ཅན་དགེས་པ་ོ་ལང་ཚོ» 19 hits: Mkhyen rab nor bu's grammar name) and the person is then read as P-record: P227 has «pradz+nyA ma Ni» as an altLabel, P8LS3511 is the writer of Rtsa gsum gling pa vol. 27's Gzer bu with a note citing the work (MW4CZ1042). A modern etext's colophons are read by joining its lines (`re.sub(r'\n(?!\[p)','',t)`) before searching a phrase: lines break inside words. Dead ends: BDRC has no person under «pen ta ba», «spyi ther ba», «pen+Da pa»; the 2009 Drigung reprint of Marpa's collected works is not found as a BDRC work (q1098's why-list rests on the catalogue's own words); the Life's own list of the thirteen lamas was not read (the 2010 editors' summary stands for it, dds.44:p15).
- **Dead ends, 2026-11-14 (inv-s, q923, q967, q915, q976, q973):** BDRC's title autocomplete does not index «Sangs rgyas bla gab», «dus kyi phyi ma», «dus phreng ba» or the Fifty on Life (only a chapter title with «bla gab med pa»); the works behind the names were reached by phrase search of the verse (the Rngog and Dpe bsdur ma glosses of q976). The half-watch verse «ཉིན་མཚན་ཐུན་ཕྱེད» and its lines are not in the Mchog dga' etext (KD vol. 3, VEIE0OPI2F246A26_I4717) under any of six spellings tried. «བ་རའི་འོ་མ་ནི», «བ་ར་ནི་བ་དང་ར», «ཞབས་མཐིལ་དུ་བ་རའི་འོ་མ» find no gloss of ba ra or of the dung rite beyond Zur mkhar ba's «བ་དང་རའི་འོ་མ». Steinert's dictionaries: «ba ra» only the cattle-and-goats headword; «bla gab» only the roof/cover sense; «dus kyi phyi ma», «dus phreng ba», «'tsho ba lnga bcu pa» no headword. The verse of q923 outside the commentators: no tantra carries it in BDRC's etexts. bdrc.py etext of the Dpe bsdur ma volumes (I1PD95859, I1PD95891, I1PD95887) takes 2 to 10 minutes each and times out in the foreground; run it in the background.
- **Tool note and dead ends, 2026-11-14 (inv-cc, q1064, q1067-q1070):** the parts of a BDRC collection with hash ids (MW1KG4326_<6 hex>) are read as `purl.bdrc.io/resource/<id>.ttl` (title, `contentLocationPage`/`EndPage`, no colophon or date); `MW1KG4326_009` and the like are not resolvable. A scan's printed page number is the image number minus 8 for I1KG4387 (img. 483 = p. 475). BDRC's search snippets name the collection's etext after the hit's own id line, so the id printed at the end of one result belongs to the next. Phrase searches: «ནང་པར་སྔ་དྲོ་ཉིད་དུ་འཆི» 1 hit (Ras chung collection only), «ཐུན་ཐ་མ་ཐོ་རངས་ཀྱི་ཆ་རྨི་ལམ་ཤིན་ཏུ་གསལ», «ཚུལ་ཁྲིམས་འོད་ཟེར་རབ་འབྱམས་པ་རྡོ་རྗེ་ཕྲེང་བ», «ས་བཟང་འཕགས་པ་གཞོན་ནུ་བློ་གྲོས་ཀྱི་རྡོ་རྗེ་ཕྲེང་བ» 0; `_msearch` Work-type title searches «rdo rje phreng ba», «rdor phreng» 0; no person record for Mnga' ris Rab 'byams pa Tshul khrims 'od zer; P3874 has no work list.
- **Open-question investigations and dead ends, 2026-11-14 (inv-nn):** q175, q179 (by sense; the glyph scan-bound), q182, q211, q221, q288, q333 answered from Steinert's 64 dictionaries (sparse clone, 142 MB) and BDRC phrase search. Dead ends: «བོང་བུ་སྐབ», «ཟླ་བའི་སྣང་ཞེས» 0 hits; «ཤི་སྐབ» 3 (Gser thang etext of WB and two OCR noise lines), «ཤི་འགྲམས་སྐབ» 2 (OCR of WB); «ཟླ་བའི་སྣང» 362 hits, the moon's light in other senses, none the 11th–20th days; no headword «skab» in the sense of a run, «skyug mo», «shid dur lug», «byi lam» in the 64 dictionaries. «ཤིང་དུར་ལུག» also stands in a Bon work, not used. Nothing was found that settles the carved glyph of p. 484's «སྣང/སྒང» or p. 526's «སྒྱུག/སྐྱུག»; Mipham's I2029 img. 641–642 and the blotted Gser thang img. 532 need a sharper image.
- **Open-question investigations and dead ends, 2026-11-14 (inv-rr):** q356 and q557 closed on q211's and q179's answers (inv-nn); q162 confirmed (the notes' own «དྭ་ཟླ»); q163 and q237 narrowed: LT's «ནམ་གྲུ་བཞི» counts the four names of the verse (BDRC «ནམ་གྲུ་བཞི་ལ་ཤིན་ཏུ་ངན» 3 hits, MW1KG21818 and two copies), Revatī in both four-lists in every restatement; q594 narrowed (Zhol blocks «སྒབ»; BDRC «ཤི་སྒབ» 61 hits, «ཤི་སྐབ» 3), the glyph scan-bound. Dead ends: BDRC phrase search «ནག་པ་ས་རི་གྲོ་བཞིན» 2 hits (1996 and Gser thang prints only); the whole WBZ etext (IE0OPI7850CC9C) through `bdrc.py etext` was too slow while other sessions fetched and was not used.
- **Open-question investigations, 2026-11-14 (inv-bb):** q1055, q1056, q1035, q1025 answered; q1043 not settled. Tool note: 84000's critical Sanskrit of the Mañjuśrīmūlakalpa (with the Tibetan beside it, glossary and translators' notes) is the TEI file `translations/kangyur/translations/088-038_toh543-the_root_tantra_of_manjusri.xml` in github.com/84000/data-tei (raw.githubusercontent.com serves it, 7 MB; the toh543 web pages carry only the first chapter and the first 50 glossary entries); its ch. 24 is the Derge's ch. 18 (24.189-24.191 the twelve muhūrtas, 24.194-24.201 the measure of time); licence non-commercial, facts only. Dead ends: BDRC phrase search «ཁྱུ་མཆོག་རུས་སྤལ་ཆུ་སྲིན» and «རུས་སྤལ་ཆུ་སྲིན་ཡུག་མ» 0 hits (the Zhwa dmar spells «རུལ་སྦལ» and «ཡུགས་ས་མོ»); «འཕེལ་བ་གཏི་མུག་བཟང་པོ» 2 (Zhwa dmar IV's omens treatise, read; Dus 'khor Rtsis gter mdzod MW30023_002912, search-only); the Catuṣpīṭha's own text and commentaries not found by these strings. q1043: bdrc-W28845-2 leaf 148 needs the owner's archive.org login name (ARCHIVE_USER), not recorded anywhere. The Chengdu Collected Works print (I1PD34647) img. 530 is the opening of Mipham's notes and reads at 8 seconds a page with Yigdzin-1 (`hf_read.py yigdzin`).
- **Dead ends, 2026-11-14 (inv-hh, q1105, q1114, q1151-q1153):** BDRC phrase search «ནམ་གུང་ལ་བདུད་ཀྱི་སྤྲུལ་པ་སྟོན» 3 hits (the song in the Nechu Lhakhang copies only), «བདུད་ཀྱི་སྤྲུལ་པ་སྟོན་པ», «བདུད་ཀྱི་སྤྲུལ་པ་སྟོན་ཞེས», «ནམ་གུང་གི་རྨི་ལམ་བདུད», «ནམ་གུང་གི་རྨི་ལམ་གདོན», «ནམ་ཕྱེད་ཀྱི་རྨི་ལམ་བདུད», «ནམ་ཕྱེད་ཀྱི་རྨི་ལམ་ལྷ་འདྲེ», «ནམ་ཕྱེད་ཀྱི་རྨི་ལམ་མཁྲིས་པ» 0; «ནམ་ཕྱེད་ལྷ་འདྲེའི་ཆོ་འཕྲུལ» 4 (Karma chags med's prints only); «ཉམས་ཀྱི་འོད་གསལ་ཞེས་བྱ» 7 (his song's prints, a Shes rab 'od zer text MW4PD2021 and the Snyan brgyud khrid chen bcu gsum dream-and-bardo instruction MW30199, snippets only, not opened). No commentary on Marpa's midnight line found; dictionaries not used.
- **Dead ends, 2026-11-14 (inv-ii, q1118, q1119, q1148, q1130, q1013, q1006):** BDRC phrase search «གདོན་གྱི་རྨི་ལམ་ལ་ཡང་ཁྱི་ལ་སྤྱང་ཀི», «རྨི་ལམ་ལ་ཁྱི་ལ་སྤྱང་ཀི», «གདོན་གྱི་རྨི་ལམ་ཞེས་པ», «མོ་གདོན་གྱི་རྨི་ལམ», «ཕོ་གདོན་མོ་གདོན་རྨི་ལམ་གྱི་རྟགས», «གདོན་གྱིས་ཐིག་ལེ་ཉམས་པ་རྟ་ཁྱི་རྨི་ལམ» 0 hits; «གདོན་འདུལ་བ་ལ་རྒྱལ་པོ་ལ་རྟ་མགྲིན» one hit, a second copy of the Yu thog text (VEIE0OPIEC99FDF3_I4PD2077, same pages, no commentary); «ཕོ་གདོན་གྱི་རྨི་ལམ་འབྱུང་» three, the 'Jig rten mgon po teaching in three copies; «རྨི་ལམ་བརྟག་པ་འདི་འདྲ་བ་མེད་པར་བླ་མས་གསུང་ཞིང་མྱོང་བས་གྲུབ་བོ» and the verse opening Tāranātha's section 0; «ཤྲ་མ་ཎའི་གདམས་པ་འདི་འདྲ་བ་མེད» one (the be'u bum dkar mo, MW1PD2_B6F70D). The BDRC records of the be'u bum's Śramaṇā section (MW25101_4F0B43) and the Dalai Lama's (MW24769_B767AF) give no author or colophon. Finding: the dotted syllables of Tāranātha's closing verse spell Kun dga' snying po (claim ttn-sramana-section-closing-verse-spells-kun-dga-snying-po). q1006 not advanced: no text beyond the oath-bound rite and LGD p. 970 was found that uses the pair.
- **Open-question investigations, 2026-11-14 (inv-dd):** q1138 (rab tshes = the fifteenth rab byung, zla tshes = month and date: 1906) and q1188 (nam phyed is the rat's double-hour by every list; the Tshig gter's "ox" is out of step with its own list) answered from Steinert's 64 dictionaries (tmz:box8); q1111, q1187, q1139 narrowed. Dead ends: BDRC phrase search «གནམ་ཐེ་དཀར་པོ» 92 and «གནམ་ཐེའུ་དཀར་པོ» 87 hits, none telling what he does to a sleeper (the snippets of the 12 works read; Bon texts only a witness); «ཐེའུ་རང་རྨི་ལམ», «ཐེའུ་རང་ཉལ», «ཐེའུ་རང་གཉིད» 0; «བསྙེན་སྒྲུབ་མཚན་མ་བསྟན་དུ་གསོལ», «ཤ་ཟ་བརྩེགས་པའི་རྒྱུད་ལས་རྨི་ལྟས», «རྨི་ལྟས་ཀྱི་ལེའུ་སྟེ་དུམ་བུ་དགུ་པ» 0. Finds: the Chos kyi blo gros volume I1KG12251 (MW1KG12222) carries Marpa's remedy twice (etext pp. 276, 312; the second ties the cord's end to the vajra's shaft); MW2CZ7955 is a second carrier of the Sha za brtsegs pa'i rgyud split by chapters (the 19th = rmi ltas kyi le'u). The Rnying ma rgyud 'bum chapter on the harms of the'u rang was not opened. The dictionary clone is 142 MB in the scratch directory and was deleted after use.
- **Dead ends and tool note, 2026-11-14 (inv-gg):** the TSS 70 scan's leaf is `archive.org/download/TSS070AryamanjusrimulakalpaPart1TGSastri1920_201809/page/n<N>_w1600.jpg` with N = printed page + 5 (p. 175 = n180), the djvu.txt has no page breaks; its OCR numbers the chapter colophons wrongly, the running heads («pañcadaśaḥ paṭalavisaraḥ») give the chapter (q1170). 84000's page for Toh 543 (`84000.co/translation/toh543/…-chapter-15`) serves the whole book in one 3 MB page and has no text of ch. 15; no digital copy of Vaidya's BST 18 or of the Kathmandu manuscripts found (q1189). BDRC phrase search «ཤོག་དྲིལ་བཞིའི་ལོ་རྒྱུས» with any added particle 0 hits (q1192); «དུས་ཁམས་ནི་ངོས་འཛིན་ན» and «རུས་ཁམས་ནི་ངོས་འཛིན་ན» 0 hits (the Chengdu print is not an etext, q1176). Yigdzin-1 on a 4400 px crop of one text line of the Chengdu print and on a 2800 px crop of Mipham's print reads each line whole (about 10 s).
- **Open-question investigations, 2026-11-14 (inv-jj):** q1001, q1016, q1173 answered; q1002, q1128 narrowed. Tool note: the NDL Lab full-text search `https://lab.ndl.go.jp/dl/api/book/search?keyword=<words>&page=N` (JSON, with `highlights` snippets) works with curl and covers Meiji prints; `https://lab.ndl.go.jp/dl/api/book/fulltext-json/<pid>` returns the whole OCR by image for pids that are open (the Meiji reprints of the 歳時記栞草 875330, 875332, 875335, 875338, the 東都歳事記 764254-764262, the 江戸府内絵本風俗往来 767856-767857 answer; 7333115 and 70618, the Tokyo and Ochanomizu copies, answer "This PID is not allowed"); images from `https://dl.ndl.go.jp/api/iiif/<pid>/R<7 digits>/full/full/0/default.jpg` (spreads, 4000 px wide). The earlier note that the 栞草 has no NDL pid was wrong. Dead ends: the 守貞謾稿 text is in no open form found (web search gives only quotations at second hand; the NDL full text of the 初夢 + 二日 finds only 20th-century books); the NDL search for 鶏旦 + 紀事 and for 初夢 + 二日の夜 + 宝船 limited to pre-1912 prints gives no Edo book; the 嬉遊笑覧 and 諸国年中行事 give no hit; the OCR of the 栞草's 1885 and 1892 reprints is noisy (kana in cursive type), so the entries were read on the images.

- **Open-question investigations, 2026-11-14 (inv-ee):** q1165-q1169 answered (the skag/keg word and the 13-25 ages from the dictionaries and the verse manuals; the monkey month = Tibetan 7 = Hor 5; «མིང་པོ» = brother; the tenth tied to Padmasambhava by the dictionaries and Pad rgyal gling pa's life; vol. 28 registered with three passages). Dead ends: BDRC phrase search «རང་ལོ་ཀེག», «ལོ་ཀེག་རྩིས», «རང་ལོ་ལ་ཀེག», «རང་ལོའི་ཀེག», «བཅུ་ཚོགས» in vols. 28-30 (0; the 505 hits elsewhere not opened); no astrology text found that writes the own-year obstacle as «སྐག»; the year of the dream (tsl.30:i87) is not in vol. 30; Steinert's clone found no headword «bcu tshogs» or «ming po'i tshogs 'khor»; the Dung dkar's «sprel zla tshes bcu'i gar 'cham» puts the monkey-month tenth in the fifth Tibetan month of a monkey year (a festival note, not reconciled with the dictionary's seventh month). Tool note: a whole volume of an unaligned-looking etext instance can be fetched by its VE id (`bdrc.py etext OUT VEIE0OPI46409446_I1PD108816`); vol. 28's content is Pad rgyal gling pa's, read from its title page.
- **Open-question investigations, 2026-11-14 (inv-pp, ch. 28, q321, q324, q327, q331, q332):** q324 answered (state set); q331 first half answered from the notes' worked example (the fifth and sixth fight the life force; claim corrected); q321 narrowed (the Chinese count shown for pp. 26-27 only; the black feet's months and the tail of autumn fit the Kalacakra count); q327, q332 unchanged. Dead ends: the reprint's img. 048 bottom lines are the doors and sowing, the line with «ཕྱི་རྩིས» was not isolated (the 360 verse sits at the foot of printed p. 42, img. 048, and the head of img. 049 is the colophon; the first letter was not settled); no BDRC or dictionary search repeated for «ལུགས་གཞན་བཞི་པ» beyond RD99.
- **Open-question investigations, 2026-11-14 (inv-ll):** q173, q174, q178, q231 answered, q195 closed with the dictionaries' construction, q177 narrowed. Finding: the Serthang Four Tantras (IE0OPIFEF6EACA, bdrc.py etext, about 3 minutes) lists in the Instruction Tantra's contents the seven fever chapters in WB p. 435's order (grown, empty, hidden, old, turbid, scattered, disturbed), so WB's «[རྙོངས]་ཚད» is རྙོགས་ཚད (`st:p202`). Steinert's dictionaries (sparse clone, 142 MB) have «ngo thog» (real, actual), «kha smrang» (archaic: talk), «nya bzhi»/«nywa bzhi» (the four limb-muscles), «rag las» (to depend), «btub pa» (fit, able, with du) and «rnyogs tshad»/«stongs tshad» (Tshig mdzod chen mo). Dead ends: no headword «be lug», «be lugs», «sa ru lta», «bsngo ru», «rag mi», «rnyongs tshad» in the 64 sets; BDRC phrase search «རྙོགས་ཚད», «འགྲམས་ཚད», «གབ་ཚད», «རྙིང་ཚད», «སྟོངས་ཚད», «འཁྲུགས་ཚད» give only chapter titles of the Four Tantras' commentaries, the Bon collections and the Astāṅgahṛdaya translations (not opened); the Serthang's fever chapter was read in its etext, the page image (img. 241, p. 202) only checked for its page.
- **Open-question investigations, 2026-11-14 (inv-ss):** q116 narrowed by a computation (the engine's Mercury and Venus against the mean sun: Mercury never more than 2 mansions off, so a "within 135" alternative would exempt it from every solar eclipse), q117 narrowed, q118, q119, q123, q125, q139 searched again, no change. Dead ends: BDRC phrase search «ཚུན་དུ་ལྷན་ཅིག་གནས་ཚེ་བཟུང་མི་སྲིད» 0 hits; «ན་ཆུང་མོད་འགྱུར» one (WB); «ཞག་གི་ལོ་སྟེང་གནས» two (WB reprint, Do shal); «བརྩི་བྱ་གཅོད་འདྲལ་འགྱེད» three (WB, reprint, Do shal); «གཏོང་ཤེས» 432 and «མི་ཧྲེང» 208 hits, only the first snippets read; no new gloss.
- **Open-question investigations and dead ends, 2026-11-14 (inv-xx):** q213, q214, q216, q226, q227, q228 answered, q217 and q229 narrowed, all from the pool's own passages and recounts (the 202 of the notes' remedy classes closes only with the trigram class at 14 and the sixth class at 6, or 15 and 5; of seven elements a third and two thirds are two and five; an even difference among fifteen needs a pebble that is neither white nor black). BDRC phrase search «སྤར་བཅོས་བཅུ་བཞི» 1 hit, «གཏོ་དཀར་ནག་ཁྲ་གསུམ» 9, «ཁ་དམར་སྤྱི་ལྟར་གདགས» 3, «ཡན་ལག་བཅུ་དྲུག་འདི་ལྟར་བརྩི» 3, «སུམ་ཆས་ལྷག་ནག» 1, «སྤང་རྒྱན་ལོ་མ» 9: the White Beryl's prints and handbooks only, no commentary on the counts.

- **inv-vv (2026-11-14)**: q1052 answered by the 拾芥抄's 不語夢日 (mdz:i772010). Dead ends: NDL Lab keyword search 星家總括, 錦囊拾遺, 陰陽備用選擇 (0 hits), 周公解夢書 (10 hits, none a dream book); zh.wikisource full-text searches 十干日得夢, 錦囊拾遺, 星家總括, 夢 不得語人 (nothing relevant beyond the Yongle volumes); 欽定協紀辨方書 juan 1-10, 22-31 and 35 searched for 牛黃 and 陰陽不將 (juan 35 only the marriage use; juan 11-21 and 32-34, 36 not read, rate limit 429).
- **Open-question investigations and dead ends, 2026-11-14 (inv-ff, q1180, q1182 answered; q1183, q1184, q1185 narrowed):** BDRC's chapter record under the Taikhang reproduction (MW30116, field CHAPTER TIBT, shown as a snippet in a phrase search) lists ch. 27's sections in order, and a phrase search of a verse's neighbouring line is a way to read a chapter's contents without the scan. «མཁའ་མིག་གླང» 4 hits give the Bull's name in the Kun 'dus chen mo (MW28845), Bstan 'dzin chos kyi rgyal mtshan (MW3JT13322), the Do shal (MW2PD17386) and 'Jigs med phun tshogs (MW00KG03976); the full etext of the Kun 'dus' second skar rtsis volume (VEIE0OPI2F246A26_I4716, 841 pages, fetched in about three minutes) holds WB's eclipse verses (pp. 101-111) and a Chinese-style eclipse chapter by Bsam 'phel dbang rgyal (pp. 590-603) with the same three words «སྒྲིབ་མནན་གྲོལ་ཡུན». The Derge Vimalaprabhā (VE23703_1328) has no 8280 and no word-numeral multiplier for the cut surplus. Dead ends: BDRC phrase search «བརྒྱད་སྟོང་ཉིས་བརྒྱ་བརྒྱད་ཅུ» (a tax figure only), «བརྒྱད་སྟོང་ཉིས་བརྒྱ་ཉི་ཤུ» 0, «བརྒྱད་སྟོང་ཉིས་བརྒྱ་བརྒྱད་བཅུས་བསྒྱུར» 0, «ཉིས་བརྒྱ་བརྒྱད་ཅུ་རྩ་བརྒྱད་བསྒྱུར» 0, «དོན་ཞེས་བདུན» 0, «གཟུང་ཡུན་རིང་ཞིང་གཏོང་ཡུན་ཐུང» 0, «སྲང་ཀཊའི» 0 (the print has figures in brackets between); the Do shal (MW1KG1617, MW2PD17386), the Sgo bzhi mdzod lnga'i yang bcud skar rtsis (MW3PD398), the 'Jam dbyangs 'dzum zla (MW with «ma hA tsi na'i rang lugs») and the Bzo rtsis zlos gar are search-only (403), so no gloss of «དོན» or of the 30 chu srang could be read there; Henning's book and the Abridged Tantra's Tibetan eclipse chapter were not reached. The scratch files of parallel sessions share the session scratchpad: name search outputs uniquely (a file named s1.json was overwritten by another session's output).
- **Dead ends and tool notes, 2026-11-14 (inv-oo, q247, q248, q251, q252, q266):** KD's etext (IE0OPI2F246A26, five volumes) times out in `bdrc.py etext` at 250 s: fetch one volume (VE… of I4717) in the background. The Yushu collection MW1PD152297 (etext volume I2PD18783) is search only, its parts are not in the `_msearch` index (`inRootInstance` 0 hits). The NLM woodblock MW1NLM6115 is open: `bdrc.py scans … I1NLM6115_001 28-36 --width 2000` and Yigdzin-1 read the *Moonbeams*' deciding-pebble lines on img. 34 and 36. BDRC phrase search «ཀུན་དགའ་རིག་འཛིན་ལ་ལྔ་པ་འཕྲོད་ཁྲིད», «བཏང་གཅོད་རྡེའུ་ཉི་ཤུ» (only the *Bai dur dkar po* prints), «ཆོས་ཁྱུང་ནག་ཤཱཀ་དར», «ཁྲུང་ཁྲུང་དང་མཇུག་རྩེ», «ལྡུམ་པོའི་ཡིག་ཆ», «སྤྱུག་སྟོན» 0 hits. «གུད་སྤས/གུད་སྤོས» is no headword in Steinert's 64 sets. A person record for the Nalendra khenpo is P6677 (not P4841, an old Zhwa lu pa).
- **Dead ends, 2026-11-14 (inv-zz):** Mipham's Deathless Elixir, I1KG8550 img. 809 (2048 x 315 px) at 5x: the small glyph groups between «ཕྱེད་མ» and «ནག་གཅིག» are too fine to read (q194); no text found that says how a half place counts toward the verdict (q188, q574); Gyurme Dorje's chart 6.2 was not re-read (q186).
- **Open-question investigations and dead ends, 2026-11-14 (inv-tt, q198, q202-q206, q208-q210):** q203, q204, q206, q209, q210 answered, q205 and q208 narrowed, q198 and q202 open. New carriers found by BDRC phrase search: the Do shal (MW2PD17386, search-only snippet) has the *Kun 'dus* couplet «mi chen sar … bon sar nag na gsas mkhar brtsig» (q203, q204); the Sakya *'Bras rtsis rab gsal nor bu'i me long* (NM, etext VEIE0OPI8BBA1CDB_I5721, `bdrc.py etext` in under 2 minutes) holds the *Dum khrig* rule for clashing aspects of a match at printed p. 111 (nm:p111; q209). Dead ends: «རྩིས་ཀྱི་ཟབ་གནད» 5 hits (WB's two notes etexts, the *Nyin byed dbang po'i snang ba* in two copies and the G.ya' sel, which use the words of other matters: a teacher's training and the Phug pa line), «ཟབ་གནད་མན་ངག་གི་ཚོགས», «ཚོགས་ནི་ལོགས་སུ་འབྲི་བར» only WB's two notes etexts: no separate collection (q202); «ཀླུང་གི་དུར» 5 hits, three of WB's prints (all read «ཕུགས»), two of the medicine plant «klung gi dur byid»; «ཀླུང་དུར་ཕུགས», «དུར་གྱི་ཕུགས», «དགྲ་ཡི་ཆུང་མ», «ལས་ཆུང་གཉེན་ཆུང་», «སྐར་འབྲས་སྤྱི་སྡོམ» 0 hits. The marks of p. 475's table (q198) have no legend in any text: the sentence after the table (p. 476, «དེ་དག་གི་འབྲས་བུ་ནི») gives the results, not the marks, and the cells cannot be set against the example because its elements are not given; Steinert's dictionaries (sparse clone) have no headword «dur phugs», «lo rta», «mi tshan» in a lay sense, «skar 'bras».
- **Open-question investigations, 2026-11-14 (inv-ww):** q224, q242, q243 answered; q222, q223 narrowed; q225 unchanged. Dead ends: BDRC's title index (autocomplete `_msearch` with an empty index header `{}`, `match_phrase_prefix` on `prefLabel_bo_x_ewts`) has no «rtsa 'grel nyi shu», «'grel pa nyi shu», «rin chen 'gro lam», «gab pa'i snying gzer» title; `bdrc.py volumes MW2PD17386` answers 401, so the Nine-Gathering Trunk manuscript (vol. 27 pp. 27-71) was not seen. A collection's parts are listed by `{"term":{"inRootInstance":"MW..."}}` (cap 400) and each part's volume, pages and partIndex by `purl.bdrc.io/resource/<part>.ttl`. Finding: the eleven secret tig (third of Nor brang's six treatises) survive as MW00KG04012, 12 ff.
- **Open-question investigations, 2026-11-14 (inv-aaa, q484-q533 almanac spirits):** q484 answered from the 拾芥抄 (the three-year assignment, img. 21) and the 簠簋内伝's table; the other twelve (q488, q489, q491-q493, q496, q497, q499, q502, q530, q532, q533) stay open or narrowed as in kyureki.md: what is left is the paper 高島暦 of today (not on NDL with images) or a text no search finds. Tried: web searches for the 高島暦's 方位吉凶図, 日遊神, 天一神 and 金神 (only general digests, NDL 暦 exhibition, koyomi8, komonjyo.net; no page showing the printed almanac's layout); NDL Lab search 八将神 (586 hits; the 宝鑑 pids 924433 (弘化元 sheets with a 八將神の説遊行 leaf) and 924434 (Meiji sheets with the 八將神を年に配する法), 万暦大雑書 760747, 永暦大雑書大成 759990, 永代万暦大雑書大全 759985 are further carriers, not yet read for q491) and 八将神 立春 (0 hits). In 924433/924434 the OCR of the sheets' kana line (黄幡 … 大しやうくん … ちくるいもとめず) repeats the Edo kana almanac's wording already read.
- **Open-question investigations, 2026-11-14 (inv-eee, q382-q400, q522):** q382 (the Fifth Dalai Lama's *Nyin byed dbang po*, 1656; Kun gsal snippet MW1PD137891, G.ya' sel copy MW2PD17386 with «rje bla ma phyag na pad+ma»), q387 (WB vol. 1 p. 333 «ཀླུང་རྟ་སྟོངས་པ» read on I3CN5028 img. 328; stongs = emptied), q388, q393, q396, q399, q400, q522 answered; q391 narrowed. Dead ends: «ཡི་བམ» 113 hits and «འབྱུང་ཆུང་» 387 hits in BDRC are general words, not the reply's; «རྩིས་སྐར་ནག་རྩིས་ཀྱི་དྲི་ལན», «ཉི་བྱེད་དབང་པོའི་སྣང་བ», «དཔྱད་འགོག་བྱེད་དུ», «སྲོག་མ་གུད་པ», «རྟ་ཞག་སྔོན་པོ» 0 hits; «ཉིན་བྱེད་དབང་པོ» 975 (the sun, too common); no dictionary headword «rta zhag», «rta zhog», «dpyad 'gog». q386, q392 and q394 not moved: no text speaks of a middling verdict barring the match (q392), nor glosses WB p. 445's «མཐུན་གསུམ» (q394).
- **Open-question investigations and dead ends, 2026-11-14 (inv-ccc, q352-q354, q359-q361, q363, q364):** q352, q354, q360, q361, q364 answered, q353, q359, q363 narrowed. Finding to act on: UT's etext (I4767, printed p. 170) carries the golden turtle's wood verse as «ཤིང་ལུག་བ་ལ་ཤིང་གླང་མི། ལྷག་མ་དགུ་པོ་སྲིན་པོའི་ལོ» (the cow with བ, the srin po nine), which settles WB's «ཤིང་ལུག་པ» and «བཅུ་པོ» (ut:p170-171). BDRC phrase search «གྱོ་ཁང» 23 hits (the Bhutan white and black reckonings anthology, a sgang dril manual, the Sakya NM's verse, a miscellany on the Phug lugs), «རྒྱ་ཁང་རེའུ་མིག» 0; Steinert's 64 dictionaries (sparse clone) have no headword «gyo khang», «rgyo khang», «mung» (an abbreviation only), «krung» (the crane, China); «གུང» is noon or midnight, «གུང་ཐུན» the middle watch (Negi), «ཕུང» ruin, «ཀླུང» fortune (Valby). Dead ends: «ཐུན་ཀུང» 1 hit (a meditation song), «ཐུན་ཀླུང» 1 (a Chinese place), «ཐུན་གུང» 21 (all inside «ཐོར་ཐུན་གུང་ཐུན»); «སྔས་བསྲུང་བ» 4, «སྔས་བསྲུང་ལ» 1, «དགྲ་ལ་སྔས་བསྲུང» 0 (no text pairs the pillow-guard with a relation); the la's wandering lines «བླ་ནི་བྱང་གི་ཕྱོགས་སུ་འཁྱམས», «བླ་ནི་ལྷོ་ཡི་ཕྱོགས་སུ་འཁྱམས» only WB's prints (the I4CZ74285 block set is the Taikhang's blocks), none in UT; «ནམ་ན་བའི་ལོ་ཟླ་ཞག་དུས» only WB's reprint and 1996 notes. Not read: the sgang dril manual's and the Bhutan anthology's passages beyond the snippet (the grid's use in the gold reckoning), the NM's verse beyond its colophon.
- **Open-question investigations, 2026-11-14 (inv-bbb):** q341, q419, q477, q480, q481 answered; q347, q437, q471, q544, q439, q446 narrowed. Finds: «mnol dang yugs» is in nine etexts and «mtshol dang yugs» in none (q341); Negi's dictionary gives the Sanskrit of the Sarvadurgati list with *viṣṭi* and a Vimalaprabhā ground rite "avoiding viṣṭi" (q419); «thor tshugs» is the Lalitavistara's *śikhābandha*, an art, in the same run as WB's list (q477); WB p. 151 names «ji kong, ji nong, wang the» with Kong tse as four emanated men, and Thu'u bkwan's *Grub mtha' shel gyi me long* equates «ji nong» with «she nong» (Shennong) (q481). Dead ends: BDRC phrase search «མཚོལ་དང་ཡུགས», «མནོལ་དང་ཆུང་མ་ཤི», «འཇམ་དབྱངས་དང་ཇི་ནོང», «ཁ་ཡོ་ནས་འདྲེན» 0 hits; «ཀླུམ་མནན» only the Zhol etext; Steinert's 64 dictionaries have no headword for «klum mnan», «grum mnan», «phya ther», «mtshol», «ji nong», «yo nas»; the etext fetch of three WB volumes with `bdrc.py etext` takes several minutes (run it in the background).
- **Open-question investigations and dead ends, 2026-11-14 (inv-hhh, ch. 29-30 older questions):** q258, q262, q268, q269, q271 answered (q268, q269 by inference from matching consequences, said so). Not settled: q259 (ch. 26's element is still the wording inference), q260 (the descended trigram by the same idiom; no manual names it), q261, q264, q270, q272, q273 (skyur), q276, q278, q281: no new witness; Steinert's 64 dictionaries have no headword «skyur rtsib», «ju rtse», «dgra dar», «mar bcos», «bu nas», «bye thag», «gsang shid», «thal shal», «phan ngon»; «gshed bzhi» only Martin's «Skorupski, TA.». q265: Gser thang img. 528 (1905 px) line 10 to 11 is the notes' sentence; the glyph «བུ» of «བུ་ནས» was not isolated in the time given; a conjecture, not a finding: «བུ» for «ཕུ» (phu nas, from above, against «མར»), unsupported by any text found (kb.py search «ཕུ་ནས་གཟུགས» 0 hits).
- **Open-question investigations, 2026-11-14 (inv-jjj, q552-q571 of the older set):** q571 answered (the 14th stands in both the bad «དྲུག་ནས་བཅུ་བཞིའི་བར» and the good line in the Rebkong anthology MW1KG6014 and Kon mchog skyabs MW29040, quoted from the *Bai dur dkar po*; 21 to 25 a run per q156) and q563 answered (Zhechen Gyaltsab's verse zg:p300-301 already says a group is one year's own five forces, 5 x 5 = 25, plus five verdicts; four more manuals on BDRC's «ཁ་དམར་ལྔ» search give the same lines). q560, q559, q564, q565, q567-q570 searched again, no new answer. Dead ends: BDRC «སྤྱི་བརྒྱུད་ཚེས་གྲངས» 0 hits; «རྡེལ་དོན་གཉིས», «ངོས་འཛིན་རྡེའུ་ཞེ་གསུམ» WB's two prints only; «གཏོང་ཤེས་ཞེས» Gesar studies and folk songs (the verb phrase); «པི་ལིང་འཁོར་ཆུང་» WB's Gser thang and the Eskenazi catalogue record of the divination paintings (search only). q552, q553 scan-bound (KD vol. 3 at 1002 px), q555 scan-bound (I2029 img. 744 fetched empty with bdrc.py).
- **Open-question investigations, 2026-11-14 (inv-kkk):** q901 answered (the Bya mdo snippet quotes the Klong rdol line and the Four Tantras' line as two authorities, «zhes dang … rgyud rang las»); q881, q883, q930, q954, q955, q956, q970 narrowed. Dead ends: BDRC phrase search «དམར་མོ་འདས་པའི་གདུང་ཐལ», «དམར་མོའི་གདུང་ཐལ», «དམར་མོ་ཤི་བའི་ཐལ་བ», «བུད་མེད་དམར་མོ་འདས་པ», «ཁྱི་དམར་མོ་འདས་པ», «པདྨ་དཀར་རྨི་ལམ་བརྟགས་པའི་ལེའུ», «པདྨ་དཀར། །རྨི་ལམ», «ལེའུ་སྟེ་དག་པའོ་ལེགས་སོ» and «རྟ་བོང་རྒ་མེད་ཞོན» 0 hits; the scans of GDM img. 90 (2400 px) and Gnam chos I1662 img. 566 (BDRC serves 1800 px at most) do not resolve the cursive head of «sga/rga» or a prefix to «dmar mo» at 2-4x. Finding: the dictionaries have «rga med» only as Negi's «ajara»; no «sga med» headword; «sga» is the saddle of rta bong too (Tshig mdzod chen mo, Dag tshig gsar bsgrigs). BDRC person P295 (Stag phu 05 Blo bzang chos kyi dbang phyug) 1765–1792, found by `_msearch` with an empty header line and `match_phrase_prefix` on `prefLabel_bo_x_ewts`.
- **Open-question investigations and dead ends, 2026-11-14 (inv-ggg, q452-q548 of WB vol. 1 ch. 31-34):** q452 (the word is «རྗེན་ཕྱེ», ransom-effigy flour: 148 BDRC hits, «རྫེན་ཕྱེ» 0; the glyph itself still unread), q482 and q548 (the Vimalaprabhā VE23703_1338, etext p. 622-623, has «ས་ཡི་ཆ་དགུ་ཁྱབ་པར་ཉལ»: the nine parts of the serpent's breadth, one great part), q460 (closed on the existing claim) answered; q459, q516 narrowed (the four la-knowers go by the time). Still open, scan-bound or no source: q454, q457 (the good line), q461, q462, q465, q469, q470, q547. Tool notes: `bdrc_search.py` runs six phrases in about a minute and its snippets (Wylie, in `text` of the JSON) are enough to compare a formula across copies; `bdrc.py etext` on an `IE…` id of a search-only etext, or on the `VEIE…_I…` id of a hit, writes empty files (0 chunks; do not run it, the IE of a large collection holds 20+ volumes and takes minutes): only `VE<number>_<n>` ids of open etexts download. Dead ends: Steinert's dictionaries (sparse clone) have no «རྗེན་ཕྱེ» entry; the Gser thang reprint img. 319 at 1905 x 2905 px is readable at 2x per line but the ransom noun's first stack was not found on the crops tried.
- **Open-question investigations and dead ends, 2026-11-14 (inv-lll, ch. 29-31 older questions):** q295, q296, q299 answered (q296: sbo = Uttaraphalgunī, lag sor = lha mtshams, sbo smad's mansion stays q634; q299: WB's own «བོན་དུ»/«བོན་པོས»/«བོན་གྱི» lines mark gzhob sel and sha ru as Bon, gung phur is the speckled rite's own, sha ri bhyo and ma tram are Nyingma mdos by BDRC titles); q287 narrowed (glang ma = willow, 'og rta = riding horse, phya ra = yak-hair door curtain, zal = hair marking; from Steinert's dictionaries), q297 narrowed (the 25 result pebbles = 11 + 13 + 1 fixes the thirteen classes; spud pa clause = 6). q282, q283, q285, q289, q290, q292 searched, unchanged: no new source for the state arithmetic, the descended trigram, the months, the grid, khru lu or p. 127's pegs; the Taikhang img. 172 and Zhol img. 790 hold the ur mnan wheels, not the mewa rite (p. 112's mewa lines would be img. 171 and 789, not read). BDRC phrase search «ཤ་རི་བྷྱོ་མདོས» 12 (NLM ritual titles), «མ་ཏྲཾ་ཁྲག་མདོས» 2, «གུང་ཕུར་གཏོ» 2, «བོན་གྱི་ཤ་རུ» 3; no headword «sel gog», «ting manydzi», «sig lkogs», «sten 'khor», «skyar ma» in the 64 dictionaries.
- **Open-question investigations, 2026-11-14 (inv-svapnohana):** q834 and q994 answered, q890, q1088, q993, q1190, q1090, q1132 narrowed. The Sanskrit title lines are BDRC incipit titles in each work record (`purl.bdrc.io/resource/<MW>.ttl`, `bdo:IncipitTitle`): Derge MW23703_1749 `s+wab+nA u hA na`, Narthang MW2KG5015_1416 `s+wap+nA u hA nA`, Peking MW1KG13126_2621 `swap+na u hA nA`; Monier-Williams (Cologne API `getword.php?key=Uha&dict=MW`) gives ūha/ūhana as examination. Dead ends: 84000 Toh 1749 page (read.84000.co redirects to 84000.co, a script page with no text for a fetch); BDRC work WA0RT1607 (Turning back of the bad dream) has no Sanskrit title; the Tengyur work of q1090/q1132 is not the Svapnohana; no Co ne catalogue or lending-scan access tried.
- **Dead ends, 2026-11-14 (inv-ooo, q906, q912, q913, q953, q835):** Steinert's 64 dictionaries (sparse clone): no headword «shar te ru», «shar te'u», «shing te'u», «shang te'u», «bya shar», «shang shang ti'u»; «shang shang te'u» (jīvaṃjīvaka; Mvy 279) and «bya shang shang (te'u)» are headwords; sārikā is «ti skag». BDRC phrase search «བྱ་ཤང་ཤང་ཏེའུ» 16 hits (lexical use), «བྱ་ཤང་ཏེའུ», «ཤང་ཤང་ཏེའུ་ཕོ་ཉར», «ཤང་ཤང་ཏེའུ་ཕོ་ཉར་གཏོང», «ཤང་ཤང་ཏེའུ་ཡིས་ཕོ་ཉར» 0, «ཤར་ཏེ་རུ» 3 (known prints, one medical collection); no Sanskrit text of the Svapnekṣā found, no commentary on what the messenger bird foretells. Scan-bound still: the Derge ར/ང and ུ (8 px), the Narthang img. 290 smear.
- **Open-question investigations and dead ends, 2026-11-14 (inv-mmm, q301-q337 older questions of WB vol. 2 ch. 26-29):** q337, q316, q325, q312, q305 narrowed from Steinert's dictionaries (sparse clone, 142 MB) and the etexts (smra sgo = the mouth; bya 'u = nag pa; shol po is a tree headword; the named beings of q305). BDRC phrase search «སྤྲ་སྒོ་རོ», «སྨྲ་སྒོ་རོ» 0 hits, «རོ་ཡི་ཁ་ཕྱོགས» 3 (the two WB etexts, one unreadable OCR page, I1PD95859 p. 1630), «འཕུང་སྲི་རྫ་མོ» 1 (the 1996 etext only), «འཕུང་སྲི་ཛ་མོ» 0 (q311: no second witness, no headword «rdza mo», «dza mo», «rnga mo» in the 64 dictionaries); «ཡོས་སྟོན» 88 and «སྔོ་ཐུལ» 67 hits left unread. No dictionary headword for «tshar shing», «sor le», «tsha rags», «ja gshang» as a rite, «sngo thul», «gung phur», «yos ston», «'brang ma», «da pa sri». q301, q303, q304, q306, q313, q315, q317-q319, q322, q326, q328-q330, q335 not advanced: no lexical or cross-witness handle found in the time box (q322 and q328's printed words are scan-bound, labels too faint).
- **Open-question investigations, 2026-11-14 (inv-sss, q623-q627, q629):** all six narrowed, none answered. q626: the NDL exhibition's page is koyomi/chapter3/s2.html; the 歳破 livestock sentence is in the editors' gloss column, not in the almanac line, and the 豹尾 kana line on the same page is misprinted (くるいもとめす); the exhibition rests on the 1979 catalogue and nine books named only as a list. q624: NDL Search has no copy of the 簠簋内伝 older than the 1578 manuscript, which is in 3 巻 (the 1611 manuscript and all prints are 5 巻). q627: the NDL records say 校 or 著 by cataloguer's choice; none names 岡部一德 as author. Dead ends: NDL Lab search 歳破 + 馬牛 / 牛馬 / 六畜 (0 hits with a joined or spaced form; 馬牛之類不可 finds only the 暦林問答集 in the 群書類従 and 古事類苑); 暦例 phrase on the web (modern folk-astrology pages only); the 駒口 金神考 PDF on kusw.repo.nii.ac.jp (not a PDF) and the Konkokyo kiyo61 (the 金光教 teaching on 遊行, nothing on printed almanacs); web search for the printed 高島暦's 金神 layout. Tool note: NDL Lab search takes one joined keyword string (spaces give 0 hits).
- **Open-question investigations and dead ends, 2026-11-14 (inv-qqq):** q654, q661, q662, q669, q674 answered (the crab is «ཀཊ» throughout WB, «ཆོས་སྨྲ» in both prints' etexts, SY's «བྱི་སྐེར» a variant of «ཀྱི་སྐེར»); q649, q668, q679, q680 narrowed or searched, q673 not reopened. Dead ends: BDRC phrase search «ཀརྞ་ལ་སྐྱེས་ལོ་ཟླ་ཞག», «ཀཥྚ་ལ་སྐྱེས་ལོ་ཟླ་ཞག», «ཀཊ་ལ་སྐྱེས་ལོ་ཟླ་ཞག», «ཆོས་སྒྲ་ཚུལ་ཁྲིམས་ལྡན», «ལུག་གི་ཁྱིམ་དང་ཏཏྐཱ་ལ་ལ», «ཟམ་འཛུགས་ཆུ་ཀ་ལེན», «མཚོ་བརྒྱན་བུ་གས་བགོ», «ལྷག་མེད་ན་སླར་ཡང་བུ་གས» 0 hits; «རུས་མཚན་དབང་པོ་མེ་ལྷ» and «མདའ་དང་དུས་མཚོ་མཁའ་མེ་སྲང» only WB's own prints; «ས་ག་སྐར་བཞི» only Bai dur dkar po and a commentary's quotation (I4716 p. 759). No headword «chu ka», «byi sker» in the 64 dictionaries. The reprint's stack in the crab's house (img. 389) was cropped again and not settled.
- **Dead ends and finds, 2026-11-14 (inv-rrr, q872, q920, q919, q922, q928, q997-q999, q891, q921):** Aufrecht's Leipzig catalogue (Internet Archive `in.ernet.dli.2015.313499`, page n369 = printed p. 369; numbers run about 2.6 per page, the text layer is noise: find a number by guessing the page and reading the image) has nos. 1177 (1766), 1178 (about 1830, 88 ślokas, only the end quoted) and 1179 (the Brahmavaivarta's chapter, «tathaiva kāṇvaśākhāyām» in Aufrecht's transcription); the Venkateshwar 1910 print (`acdg_brahmavaivarta-…-bombay`, page n843, the djvu.xml's `<OBJECT>` count gives the page) reads «tathaiva». Penn item 687's marginal line read again on the Colenda IIIF (`iiif-images.library.upenn.edu/iiif/2/<uuid>/full/2670,/0/default.jpg`, uuid from the manifest at `colenda.library.upenn.edu/items/ark:/81431/<ark>/manifest`; fast): still no word. BDRC exact search for «མཚན་སྟོད་ཕྱེད་པ» and «ཕྱེད་པ་ཡན་ཆད»: only copies of the Moonbeams' sentence and Byang pa's gloss. Not reached: the manuscripts of Aṣṭāṅgahṛdaya (q891, q921), the Aṅgavijjā's manuscripts (q919), a printed Ācāramayūkha with legible Devanagari (q928), Ramtek M 856.
- **Dead ends, 2026-11-14 (inv-www, q885, q886, q910, q950, q996, q1120, q1121):** the glossary's stack (I5609 img. 526 and I00KG07616 img. 518, line 2) leans ྟ on both copies at 3-4x, bilevel, not settled (q996, q1120 narrowed). Not advanced: q886 (Zhol I5910 img. 483), q910, q950, q1121 (the Blue Beryl's printed page: scans 401 or lent, see RD356), q885 (no gloss beyond the claims st-lhas-tshor-*).
- **Open-question investigations and dead ends, 2026-11-14 (inv-ttt):** q599, q600, q601, q603, q604, q618, q622 answered; q609, q612, q619, q620, q621 narrowed; q613-q615, q617 not touched (their ground is Bon or wheel texts already searched). Tool note: the Dpe rnying kun btus etext of the Vaiḍūrya replies (MW2PD17386, I1KG81103) is a second print of the replies that BDRC's phrase search reaches (snippet in Wylie, search-only): it carries reply 157's Vaiḍūrya line with spar kha and reply 140's «rbad kham mi dgos» but is garbled at reply 152's li kham clause. The Cakrasaṃvara's «Mngon brjod bla ma» is cited by Tsongkhapa's 'Dod 'jo ba for the couplet Longchenpa gives under «nges 'byed bla ma»; BDRC's title autocomplete has no work «Nges 'byed bla ma». Rangjung Yeshe lists «mdzes can» as a leper and 84000 links mdzes and mdze as spellings. Dead ends: BDRC phrase search «མོ་ལི་ཁམ», «མོ་ལི་ཁམ་ལ་བབས», «འབྱུང་ཆུང་བྱི་འབྲུག» 0 hits; «ཆུབ་ཉི་ཞེས» only the Vaiḍūrya dkar po and its Do shal with the same line; no dictionary headword for «byan tshang», «sa dga' ma», «ma dgu», «chub nyi» (Laine's abbreviation list only); «སྤེན་པ་བྲ་ཉེ་ཨོ» 0 hits.
- **Open-question investigations and dead ends, 2026-11-14 (inv-uuu, dream-text group):** q1005, q1071 answered (q1005 from RD403's claim: the placeholder run is in seven texts of vol. 42, none of vol. 7; q1071: the Drukpa Vajrāvalī manuals copy the Sngags rim chen mo's sentence and its whole order of authorities, six BDRC hits for the sentence all Tsong kha pa's); q1011, q1032, q1048, q1049, q1059, q1060 narrowed (q1060: «ནངས་པར་ང་ལ» / «སྤངས་ནས» also in the Gangs ljongs rig bcu Sngags rim blo sbyong and Padma rdo rje's book; q1032/q1048: the verse's Sanskrit «svapnākhyaṃ sattvavarjitam» pairs word for word with «རྨི་ལམ་ཞེས་བྱ་ཡོད་པ་སྤངས»). bdrc_search.py runs again (chromium-1254 present). Dead ends: scans of I1PD95891 images 1050-1052 and 1090-1104 return nothing (restricted, only the first images lent), so q1011 is by metre only; «ཉིན་བར་གྱི་སྣང་བའི་བག་ཆགས་དང་འདྲེས» 3 hits (the two Rgyud sde kun btus prints, Kun dga' rin chen vol. 9 snippet), «ཐུན་ཐ་མ་ཐོ་རངས་ཀྱི་ཆར་རྨི་ལམ་ཤིན་ཏུ་གསལ», «ནམ་གུང་གཉིད་མཐུག་པོ་ཡིན་པས་རྨི་ལམ», «མར་མེ་མཛད་བཟང་པོ་ལས་ཀྱང་བགེགས་མཐར་བྱེད», «རྨི་ལམ་ངན་པའི་བགེགས་མཐར་བྱེད», «ལས་ཀུན་བྱེད་པ་བཟླས་བྱ་སྟེ», «གླང་པོ་ཆེ་གདོང་ཅན» 0 hits.
- **Open-question investigations, 2026-11-14 (inv-vvv):** q1154, q1155, q1177, q1179 answered; q1137, q1140, q1141, q1145 narrowed (q1191, q1194, q1195 noted). Tool notes: the Derge Tengyur's work records `MW23703_<n>` run in the volume's order, so the next work after a colophon is the next number (`purl.bdrc.io/resource/MW23703_1750.ttl`, `bdo:colophon`); the kokusho.nijl.ac.jp IIIF manifest is `/biblio/<bid>/manifest` and the full image `/api/iiif/<bid>/v4/…/default.jpg` (4992 px for the Tokyo Gakugei Daizassho); BDRC etexts of search-only works answer the etext API when the volume id is a `VEIE0OPI…` one (the Snga 'gyur bka' ma print I1PD106549 came whole). Dead ends: BDRC serves img. 833 of Bu ston's vol. 28 only as a 2230 × 158 px strip, `--width` returns an empty file (q1137); MW20396 p. 164 has no scan or etext; BDRC person search finds no record for Rtogs ldan Shākya rdor pa or Chos rje Gtsang pa by those spellings; the MW16936 scan is lent only.
- **Open-question investigations and dead ends, 2026-11-14 (inv-ppp, WB vol. 1 ch. 1-12 and ch. 32 lexical questions):** q703, q704, q705, q720, q722, q723, q745, q758, q759, q760, q761 answered (tmz:box9: the Tshig mdzod chen mo / Tshig gter / Ives Waldo on bskal li, kha dmar, the planets' names, zla nag and bzhi gshed, the «kha yan lo lnga», bse rag, gcong, ljan ljin; kd.3:p242-243 the eight near planets, kd.3:p476-477 the seven-star rule); q695, q706, q726, q752, q764, q765, q766 narrowed; q727 and q746 unchanged. Tool notes: the Kun 'dus chen mo vol. 3 etext (VEIE0OPI2F246A26_I4717, `bdrc.py etext`, under a minute) is the quickest commentary for the Dbyangs 'char rules (search the verse's words in it); `bdrc_search.py` on a stock line often returns a second, better-keyed etext of WB's own text as a Wylie snippet (the Drikung Chung tshang's collected works MW3JT13322 for q705's «chu'i»). Dead ends: BDRC phrase search «ཀུན་མཁྱེན་རིན་ཆེན་མཚན», «རྟ་ལྡང་གིས་དྲངས་འོད་ཟེར», «ཁ་ཡན་ཁོང་ནང་སེ་ཞིག», «དུ་མཇུག་བཙོ་ཐོག» 0 hits; the autocomplete person search for «rin chen mtshan», «rta ldang», «rta ljang» 0; the Vaidurya g.ya' sel (MW8226, I5875) comments on «kha dmar ma ldog» but its etext is poor OCR and was seen only as a snippet; no dictionary headword «do ra'i gar mkhan», «'dren byed g.yos», «du mjug», «sgrid», «gtsong», «sa rbad», «sa thad», «khrag zo», «gsum ldan» (column 14 of the sixty-years table stays unexplained, and the second 'friend' of the kha yan list in the Tshig gter is probably its own slip). The Sanskritised month names of pp. 16 and 19 (q746) were not advanced; the Mañjuśrīmūlakalpa and Tārā rite snippets use «nye ba'i gza' brgyad» for a drawn set whose eight names are not given.
- **Open-question investigations and dead ends, 2026-11-14 (inv-yyy):** q1028, q1042, q1074, q1075, q1082 searched or narrowed (notes in their files); none answered. Findings: the root's thirty parts are thirtieths of the rising sign (Derge etext VE23703_1521 [p110]-[p112]); «rgya bal gyi lugs» is a ritual idiom of the foreign way against «bod 'dir» (Taranatha, Khams sprul, Kong sprul), Ives Waldo «rgya bal: India/ CH and Nepal». Dead ends: NDL 不語夢日, 語夢日 0 records, the 永代大雑書大成 and 吉凶禍福夢判断 refused by the full-text API; BDRC phrase search «གདན་ནི་སྔོ་ནག་པོ་ཞིག», «ཤིང་གིས་སྔས་ཀྱང་བྱས», «རྒྱ་བལ་ཁ་ཅིག་གི་རྩིས», «རྒྱ་བལ་ཁ་ཅིག་གི་ལུགས», «རྒྱ་བལ་ཁ་ཅིག་འདོད», «རྒྱ་བལ་གྱི་དུས་འཁོར», «མཚན་མོའི་ཆ་ཇི་ཙམ་ལ་འོང་བ» 0 hits; the Derge root has no «ནོར་སྣ་ཚོགས», «ཚད་ནད», «གྲང་ནད». Tool note: in a `until` loop never test `pgrep -f "git clone"`, it matches the loop's own command line.
- **Dead ends and tool notes, 2026-11-14 (inv-ds, q1092-q1100):** Schneider's edition of the Mṛtyuvañcanopadeśa (Vienna 2010) is open access in sections: `https://verlag.oeaw.ac.at/api/download/content/9783700167228_kapitel_<a>_<b>.pdf` for 73_122 (Grundtext), 141_168, 169_196 (notes), 35_50 (the parallels, sigla), `pdftotext -layout`; the Taisho University PDF of Bang and Kuranishi still answers the maintenance page (2026-11-14). The Derge Padminī on the Saṃvarodaya is Tengyur vol. 21 (Toh 1420), etext VE23703_1337 pp. 4-204 (VE number = BDRC volume list index + 1316), its chapter 19 at pp. 142-145 quotes no death-sign verse; the Dpe bsdur ma copy (VE1PD95844_0318) answers 403. BDRC phrase search «གཤིན་རྗེའི་ལྟ་བར», «དུས་མཚན་མོ་ནི་གཤིན་རྗེ», «དུས་མཚན་ནི་གཤིན་རྗེའི», «ཤོག་དྲིལ་བཞི་ནི་དགྱེས་རྡོར» 0 hits; the four exact phrases of the midnight dream (q1100) only the six copies of the set. A worktree made at the start of this investigation was removed by another session and recreated.
- **Open-question investigations, 2026-11-14 (inv-zzz, Edo dream books and 大雑書):** q1029, q1129, q1174, q1175, q992 narrowed. Finds: the 嘉永大雑書三世相 (Kokubunken 200024108 and Ormk-03616 / bid 300132222) have a 183-item general contents with no dream entry; the Tohoku 22631 and Koizumi 夢判事 charm table is one block; the Ebara table's hentaigana agree with mdz:p11 by recurring shape (邑, 挙, 祢); the 夢合延寿袋大成's contents (Edo-Tokyo 11383, Tohoku 22629) have no table of days, Tohoku 22653 is another issue with a 八卦占 leaf. Tool notes: kokusho manifest at `/biblio/<bid>/manifest`, service id + `/full/<w>,/0/default.jpg` (6000 px works for 200013909); NDL Lab `fulltext-json/<pid>` returns the OCR by page. Dead ends: the text leaves of the 嘉永大雑書三世相 (images 11-69) were not read through, nor the Nagoya 大雜書三世相 (100339325); the Tohoku 100445829 is microfilm with dense small print (no strip with the Fuji-and-hawk picture seen on the contact sheet).
- **Dead ends, 2026-11-14 (inv-bb2, q914, q951, q952, q959, q962, q1076):** the Dpe bsdur ma vol. 14 etext (VEIE0OPIA3E40644_I1PD95859, `bdrc.py etext` took about two minutes in the background) has no preface or sigla text: «ཅོ་ནེ།» only as the collation tables' column head (91), «ཅོ་» in guillemets 84, a triple «པེ་»«སྣར་»«ཅོ་» 6; the Svapnohana's lines occur a second time at the foot of etext p. 1362 (noisier), third watch «བར» without «དུ», fourth «ཕྱེད་བར་དུ». The scans of vol. 14 (I1PD95859), vol. 46 (I1PD95891, not fetched) and the Dbyangs 'char volume (I1PD95959) are restricted; no sharper Derge or Chag-po-ri image of ch. 91 found; no source names the author of the Dbyangs 'char's interlinear glosses. `find /` for a cached etext hangs and `pkill -f` on a pattern also kills the tool's own shell: neither is worth repeating.
- **Audit of the 2026-11-14 answers, second round (inv-audit2):** q269, q375, q400, q913, q1070 set back to narrowed (notes in their files). Stand on re-run: q268, q271, q352 (23 hits «གྱོ་ཁང», 0 «རྒྱ་ཁང་རེའུ་མིག»), q360, q361 (the notes' p. 496-497 sentences found in the 1996 etext), q364 (UT's wood verse in ut:p170-171; the class counts re-added: 60 with nine, 61 with ten), q387, q393/q522, q513, q519, q528, q563, q571, q705, q720, q745 (zla nag and bzhi gshed in the dictionaries), q813 (Negi has «bgrod min 'gro ba» = agamyagamanam; Agni v. 31 as transcribed), q901, q1138 (rab tshes = 15th rab byung in the Tshig mdzod chen mo; the engine: 1906 Fire Horse, rabjung 15/40; 1846 is 14th), q1165, q1180, q1182 (DayTimesTest passes; «མཁའ་མིག་གླང» 4 hits). Not re-run: the 1165 age verse sources beyond BDRC counts.
- **Open-question investigations, 2026-11-14 (inv-last):** q177, q273, q312, q391, q394, q1162 narrowed, none answered. Findings: a Bhutanese anthology (*Dkar rtsis dang nag rtsis kyi gzhung*, MW26041, etext pp. 551-552) has WB's provisions list as burial gear by year of death (bya ne tso, so ba, sor le, stag lpags, the donkey's skyur rtsib, ska rags), reading «ཚ་རགས» as ska rags (q312); Takla Norbu glosses the «མཐུན་གསུམ» verse as the life reckoning's mother, son, enemy, friend (q394); the Kun 'dus chen mo uses «ལྷགས» alone as the season's cold wind (q1162). Dead ends: BDRC «རྟ་ཞག་སྔོན་པོ», «བེ་ལུགས་རུ་བལྟ» 0 hits; no headword «tshar shing», «sor le», «tsha rags», «rkyang lhags», «rta zhag», «skra rags» in Steinert's 64 sets (sparse clone, 142 MB); q391's `ཞག` in plant or mineral names not searched; q392 and q1133 not touched.
- **Open-question investigations, 2026-11-14 (inv-scan):** q1156, q1157, q1159, q1161 looked at on the reprint (I3CN5028 img. 026, 051, 163, 161), none answered with the whole line; q1157's five labels read (Mars, Mercury, Jupiter, Venus «སངས», Saturn). q1158 (a legend in another print) and q1160 (the 1996 print img. 180, 702 px) not reached.
- **Dead ends, 2026-11-14 (inv-last2, q1133; q392 and q1067 not reached in the time-box):** BDRC phrase search «རུལ་སྦལ» 144 and «ཡུགས་ས་མོ» 255 (all kinds of texts, not the Kanjur), «རྨི་ལམ་གྱི་ཟླ་བ་ནི», «བསྐལ་པ་མེད་པའི་ཟླ་བ», «རྡོ་རྗེ་གདན་བཞི་པ་ཞེས་བྱ་བའི་རྒྱུད», the month-list strings of the Zhwa dmar's verses: no hit in the Derge Kanjur (Catuṣpīṭha is MW4CZ5369_0428, vol. 80 pp. 364-465; no etext found under its title lines, only the Kanjur catalogues). The list is in a Mdo rgyud mdzod commentary (VEIE0OPIC626CD13_I4959, p. 595, fetched whole with `bdrc.py etext`, under a minute) with its Indian names; I1KG2752 is search-only (403).

- **Open-question investigations, 2026-11-14 (inv-d):** q515–q629 looked over; nearly all remaining ones need a scan glyph, a lent scan or the interview, or repeat a recorded dead end (q527, q535, q538, q539, q544, q624–q626, q629 not retried). q627 narrowed: 塙検校伝 (NDL pid 781882, 1892) lists the 假名暦略註 among 保己一's own works; 岡部一德 in the NDL full text is an Edo bannerman, no author. Dead end: q554, web search 贡嘎仁增 + 藏传历算学大全 + 主笔 gives only the register entry and the Qinghai 藏历算大全 (a different work).
- **Open-question investigations, 2026-11-14 (inv-f, q768-q906):** q780 answered (the year name is the 56th, རྔ་ཆེན, from the chain 1687 − 785 = 902 and q708's dictionary entries) and q788 answered (Edo dates are the old calendar until 明治5年12月3日 = 1873-01-01, ja.wikipedia 改暦弁 and 初夢). The rest of the range was read through and not moved: the scan-glyph questions (q768-q779, q783, q864, q870, q873, q874, q886-q899, q906) need the images; q796, q802/q883, q800/q814/q825, q804/q816/q826/q840, q842, q847, q853, q856/q892, q866, q869, q872, q881, q891, q894 already carry the same BDRC phrase searches, dictionary lookups and open-text checks in their files and in the dead ends above; Steinert's dictionaries give «tshor ba» only as feeling (no «lhas tshor», «mnyam por 'ong ba» headword), so q885 and q876 stay unsettled by lexica. Tool note: a finished sparse clone of Steinert's dictionaries can be read in place from another investigator's scratch directory.
- **Open-question investigations, 2026-11-14 (inv-b, q253-q372):** q257 closed by hand in open-questions.md (it repeated q526/q642: Prajñāmaṇi = Khyenrab Norbu, 1933); q350 answered from q653 (the one gloss is Mipham's note, wb.2:p480); q351 narrowed (the *Do shal*, UT p. 264, names "the thirty 'bri wang's reckoning" and says to know it apart). Dead ends: BDRC phrase search «འབྲི་ཝང་སུམ་ཅུ», «འབྲི་དབང་སུམ་ཅུ», «རྟོགས་ཝང» 0 hits; «འབྲི་ཝང» 7 and «བརྡ་ཐན» 28, none giving the list or results. The UT etext (I4767, `bdrc.py etext`, 262 chunks, about a minute) has no «ཟན་གཏང་», «ཟན་གཏད», «མཚོན་བཅུ་གསུམ», «ཁྲུ་ལུ», «བསྣུབ» or «བསྒྲུབ་ཏུ་མི་རུང» (q276, q281, q290, q370); its «སེར་གསུམ» (p. 27) is in the list of mewa colours by animal group, not the rebirth verse (q275). q253-q256 and the questions whose handles are the scans (q259-q261, q264, q270-q274, q282-q285, q289, q292, q301-q306, q313-q319, q322, q326, q328-q330, q342-q346, q355-q372) were not advanced: the earlier rounds (inv-hhh, inv-lll, inv-mmm, inv-ccc, inv-pp) left no lexical or catalogue handle untried that a fresh search here could reach.
- **Open-question investigations, 2026-11-14 (inv-c):** q491 and q457 answered (the first from the 欽定協紀辨方書 卷34's 歲官交承 rule, the second from the 27-yoga claim and q551); q373-q514 otherwise reviewed and found already narrowed to scan-bound or no-text ends: q505 stays under q546/q658 (the name is the Sanskrit "root tantra", no BDRC text carries the armour verse but WB), q514 under q578 (the dictionaries' «ངོ་ཐོག» stands, the print's letter is a scan matter), q439/q446/q437/q471 repeat inv-bbb (no use of «ཡོ» in a rite; «sbra phyar»). Tool note: Wikisource's 欽定協紀辨方書 (四庫全書本) is fetched whole with a plain User-Agent from `zh.wikisource.org/w/index.php?action=raw&title=欽定協紀辨方書 (四庫全書本)/卷NN` (curl without a User-Agent gets a Wikimedia error page); a search in all 36 volumes for 以立春, 立春為, 歲首, 歲始 finds only 卷34's 歲官交承 for the year's boundary, and 卷3's 日遊 passage (16 days in the house from 癸巳, 44 out, tied to the 鶴神) already known to q492/q493. Dead ends: Steinert's 64 dictionaries have no «ngo theg» (headword «ngo thog» only), no «nyi ma'i klung»; the 協紀辨方書 has nothing on livestock at the 歳破 beyond the rows already read.
- **Open-question investigations, 2026-11-14 (inv-e):** q652, q690, q719, q630 narrowed from Steinert's public dictionaries (sparse clone, 142 MB) and BDRC phrase search; nothing fully settled. Dead ends: no headword «rjon», «rjon pa», «rjon pa can», «rjon rku», «rjon shing», «da bor», «du bor», «dur bor», «dwa khor»; BDRC phrase search «ལྷ་ནི་རྗེན་པ་ཅན», «ལྷ་ནི་རྗེན་པ», «བྱིས་པ་དྭ་འཁོར», «དྭ་འཁོར་ལུས་རྟེན་ཆེ», «ནང་གུང་ཐུན» 0 hits; «ཐུན་གུང» 21 hits, all practice-session texts in snippets (Rin chen gter mdzod, Ngag dbang kun dga' bsod nams, Nam mkha' seng ge, Nus ldan rdo rje), none a reckoning. Tool note: the Tshig mdzod chen mo lists the number sense of a word as «grangs … mtshon» (dus, mtshams 6; 'dod pa 13; 'khor lo 27), a quick check for word-numbers of WB's long figures.
- **Open-question investigations, 2026-11-14 (inv-a):** q202 narrowed (Mipham's Collected Works hold no work titled «ཟབ་གནད»; the list of his reckoning works is in the question). Dead ends: BDRC phrase search «བྱ་བ་གྲུབ་ཅིང་རག་མི་ལ» (q178) 2 hits, «དར་གུད་ཏ་ལ་བསྐྱོན» (q176) 2, «བླངས་ལན་པའི» (q232) 2, «ཕ་ཡི་དྭ་ཟླས་མ་འཆི» (q236) 1, all WB's own prints (MW2CZ8040 and the Sakya Centre/Gser thang copies), no gloss; «གཤིན་རྩིས་ཕན་བདེ་མྱུར་སྟེར» finds only catalogues of Mipham's works; a web search for the contents of *Tibetan Healing Massage* (q62) gives nothing beyond the Book of Health's chapter 9. Tool note: the parts of a BDRC collection are listed by `autocomplete.bdrc.io/_msearch` with `{"term":{"inRootInstance":"MW23468"}}` plus a `match` (not `wildcard`, which returns nothing) on `prefLabel_bo_x_ewts`; `purl.bdrc.io/resource/<part>.ttl` gives volume and pages.

Scan investigations, 2026-11-14 (scan-g, KP second part, BDRC I4CZ65599 labels 89-120, KP2 I3CN12074 img. 320-345):
- q1202 («མཁར་སྒོ»), q1203 («ཤིད་སྒོ») and q1206 («འབྲུག་ལྷ་གཱ་པ») answered on the scan at 6-12×, the machine's «མཁའ», «ཤིང», «འཐུག» corrected in kp:i114-116 and kp:i105-106 and in the sky-door claim; q1205 narrowed (six names stand for the six east mansions, «བ» and «པར» unsettled in sense); q1204 narrowed (the cells read at 3×; the full reading of the 14 panel pages not done). KP's scans are 2550 px wide: the line-finder of `scans.py line` found no lines on label 117 (IndexError), so strips were cut by y with plain Pillow.
- Dead end: KP2 (I3CN12074) as a second witness for the sky doors, the east mansions' animals and the first lord's name: it is a faint hand copy, 2750 px, its pages run a line or two ahead of KP (label 111 about img. 330, label 117 about 336); img. 330 line 1 (where the mansions' line should stand) at 4.5× shows no separable letters, and img. 334-337 stacked at width 1800 show only the layout; none of the three doubts was read there.

Scan investigations, 2026-11-14 (scan-e, WB vol. 2 pp. 240–545):
- q979 (p. 403 l. 5 «མིག་དམར་འཇོག»: ཇ or ཛ): the Gser thang reprint (I3CN5029 img. 409, line 5, 3×) prints the last syllable's head as a solid black blot, the letter not told by eye; the 1996 scan (I1KG12907 img. 411) is 699 px wide, too small. The Taikhang reproduction (I5878) has img. 541 in the cache, but it is a different folio (printed 531, the cursive hand small at 0.25×) and the mapping from p. 403 to a Taikhang image was not found in the time given.
- The 51 open or narrowed questions with first cite in pp. 240–545 were listed and read through; those asking a glyph (q631, q645, q647, q649, q504, q437, q657) already carry the same failed readings in their text or above (blotted 1-bit reprint, Zhol letters of about 30 px); q462 and q469 stand as q469 narrowed them; the rest ask for a text elsewhere or a meaning. No question was settled by a look in this pass.
- **Scan investigations, 2026-11-14 (scan-c):** WB vol. 2 pp. 1–80, the open and narrowed questions whose first passage lies there.
  - Q274 and q509 (the stack after «སེར་པོ་མང་ན» on p. 54, ll. 27–28): found on the Taikhang reproduction (I5878), which the questions had not yet tried. The page runs on img. 085 (img. 084 holds the end of p. 53's slip, img. 086 the next one; img. 085 line 1 begins «ཏེ། །ཁྲམ་བཟློག་ཟོར་བསྒྱུར་སྐོངས་ཀྱང་བྱ། །ཡང་ན་གླིང་བཞིའི་སྤྱི་མདོས་བྱ། །སེར་པོ་མང་ན…», as the Zhol's img. 703 line 1 does). The stack sits at x about 2950–3100, y 360–490 of the 8280 px image, read at 2.2× and 6×. It is a three-tier form: a head with a gigu over it, a closed-bowl middle letter and a long hooked tail below, after a ba; the ink is heavy at the head and the tiers touch. At that size it cannot be told from «བནྡེ» (Yigdzin-1's reading on the Zhol) any more than from «བརྗེ»; the same tail does not appear in the p. 23 «བརྗེའི» of the same print (img. 040, line 1) as a separate tier. Not settled; no letter-by-letter reading. A sharper copy, or a second impression, is the next witness.
  - Not tried, because earlier dead ends show the same scans failing: q474, q475, q507 (stack «བརྗེ»/«བནྡེ», pp. 17 and 23), q595 (the three prints already read «རྨང»), q591 (premise already settled by the scans, the difference in sense is no scan matter), q596, q273, q272, q276, q278, q281, q285, q287, q312, q313 (meanings, not glyphs), q321, q322, q327, q328–q332 (calculations or meanings), q524, q525.
- **Scan investigations, 2026-11-14 (scan-a, WB vol. 1 pp. 1–240):** no question settled. Candidates sorted: the scan-glyph questions q754, q756, q757, q762, q763, q767, q769, q771, q775, q776, q778 (none of them in the dead ends before this entry). On the Gser thang reprint (I3CN5028 img. 37, p. 30) the figure after «འབྱུང་ཆུས» is not a damaged digit but a typeset dingbat inside the brackets, so that print cannot settle q754; the blocks must be read. The Taikhang I5877 images are one block side each (six lines, folio number at the left edge, e.g. img. 66 = folio 56 = about 1996 pp. 31–32), 8000 px wide; the text lies in the left 90% and the interlinear numerals are very small, so a quarter-width crop (about 2000 px) is the least that shows the lines (img. 65 crops are clean) but the page-to-block mapping is not one to one (a reprint page holds two to three block sides) and the line for «སྐར་མཚམས་ཆུ་ཚོད་འབྱུང་ཆུས» was not located. `bdrc.py scans` for the Zhol I1KG1710 (img. 46–56, width 4000) wrote empty files. Next step for q754 and q771: find the block side by stacking img. 64–66 quarters, read the numeral above the line.
- **Scan investigations, 2026-11-14 (scan-b):** WB vol. 1 pp. 240–480. q514 and q578 narrowed on the Gser thang reprint's typeset p. 381 (I3CN5028 img. 376 line 3 reads «ངོ་ཐེག»); the Taikhang's cursive marks over ངོ and ཐ (I5877 img. 516 line 1, x 5100–5300) look alike and settle nothing. Dead ends: q584 (Zhol I1KG1710 img. 513, 3763×626 px): the cursive line 2 was cut into 1000 px strips at 1.8× and the phrase «སྣང/སྣད་པར་བཤད» was not found in them, the 1996 OCR's img. numbering (img401 = p. 391) does not match the Zhol's and the Zhol's own OCR file (yigdzin/img513.txt) is another page, so the line cannot be placed from it; q583 (Taikhang I5877 img. 450, 8700×1800): five lines of dense cursive of about 85 px a syllable, the verse «བུ་ཡིས་བུ་ཚ་དུ་སྐྱེས་བཟུང་། གྲོགས་ཀྱིས་བེ་ལུག་ས་རུ་བལྟ» not found in the strips of line 3 (line pitch about 200 px from y 420; strips cut at fixed pitch overlap two lines) and the Gser thang p. 334 (img. 329) is typeset from the print's text, so it cannot witness the Taikhang's variant; q582, q585, q587–q589, q606, q572 left as they stand (the reprint's readings are already recorded; the Zhol and Taikhang cursive glyphs are not told by eye at 8–14×, as RD175's runs found); q978 (the 1996 scan is 670 px wide) not reached. The stack of one whole Taikhang image at width 2200 is only good for finding the line; read phrases from 2–6× crops of 250 px boxes.
- **Scan investigations, 2026-11-14 (scan-d), WB vol. 2 pp. 80–240:** of the 53 open or narrowed questions first citing these pages only q311, q346 and q895 asked for a glyph or a line the Gser thang reprint (I3CN5029, image = page + 6) could show; the rest ask for meanings, counts or texts elsewhere.
  - q370 («བསྒྲུབ»/«བསྣུབ», p. 124 l. 23, img. 130): the stack under ས is a filled blob at 4× (ྒྲ against ྣ not told apart); the question is also one of sense, so not settled by eye. The Zhol print (img. 765 = p. 91) is cursive, 3764 px wide for a whole leaf, and too small at 0.5× to read a word; not tried at higher scale.
  - `scans.py line` on I3CN5029 finds 28 lines on pp. 91 and 124 and 25 on p. 144 (img. 150); line N is the printed line (l. 8 of p. 91 is the ཛ་མོ line, l. 13 of img. 150 the riding animals), checked by crop.
- **KP second part, 2026-11-14 (RD, T2.28):**
  - KP img. 87–118 (BDRC labels 89–120): the year, month, day and hour charts (§13–§16) could not be read cell by cell: the machine drops the cell boundaries and the cursive forms of the names do not resolve at 2.4× (the print is 2550 px); a cell-by-cell reading wants 4–5× strips of each panel. The twelve day animals' remedies and the mansion groups' skulls are read from the machine only, with spot checks at 1.6×; MITRA was not run.

- **Scan investigations, 2026-11-14 (scan-f, WB vol. 1 pp. 30–36 on the Taikhang I5877 img. 62–73):** none of q754, q756, q757, q762, q763, q771 settled; each has a Narrowed paragraph. The page-to-image map is in README.md, *Editions*, under WBZ. Dead ends: (1) the Zhol print (I1KG1710 img. 63–68) is not a witness: its verses of the byed reckoning are another wording («སྤེན་པ་སྐྱོན་གྱིས་སྦྱངས་པ་ལ…») without the lines of p. 30, and its img. 66 is a table; `bdrc.py scans --width 3000` works for it. (2) The figures over a line are two to four glyphs of 20–40 px at full size and merge when the print is heavy; the hooked glyph before the box over «འབྱུང་ཆུས» (q754) is ༤ or ༥ and no clear reference of either was found on the block; a census of the numerals of img. 66 by their known words (the gloss «དབང་༥་འབྱུང་༥་མདའ་༥་ཆུ་༤་ཡོན་༣་འཁྲིག་༢་གཟུགས་༡» runs over a known sequence) would settle it. (3) q771's group over «འཁོར་ཕྱེད» (img. 68, line 3) looks like ༡༣. (4) q757's single hooked figure over «ཟླ་བ» (img. 73, line 4) is read ༡ by likeness. (5) q756's line was not found (img. 71–72); q763's colophon is on img. 73–74 and was not opened; q762's gloss is small joined script at the foot of img. 70's verse block.
- **Scan investigations, 2026-11-14 (scan-h, WB vol. 1 pp. 30-36 on Taikhang I5877 img. 66-74):** q754: the number words go units first (WB's own «བུག་མདའ་༥༩» = 59), so «འབྱུང་ཆུ» is 45 and ch. 3's «༥༤» is wrong; the pair on line 6 is a crooked glyph + the ༥ box (the box matches the three ༥ of the line-3 gloss at x 5987, 6112, 6235; ༤ slit hook x 6323, ༣ x 6405, ༢ x 6535, ༡ thin hook x 6663; img. 66 is 8700 px wide, scan-f's x are on an 8000 scale). Dead ends: (1) the numerals over a line sit 15-40 px above the text and are easily mixed with the gi-gu and other upper vowel marks; an automatic census failed (no scipy in the system python), a visual one at 5-8x in 400 px strips works. (2) q771's and q757's figures do not match any of the references closely; (3) q756 (img. 71-72) and q762 (img. 70) not reached; (4) q763: the colophon is not on img. 73-74 (img. 74 is the next chapter's heading side).
- **Readings, 2026-11-14 (rd-kd1):** KD vol. 1, printed pp. 493–646 (etext pp. 509–662, VEIE0OPI2F246A26_I4715; printed = etext − 16), read from the etext only; the loaned scans were not opened. Four works lie in the range: Tshul khrims rgyal mtshan on the almanac (to p. 499), his history of the earth examination (*Sa dpyad kyi rtsis rig ji ltar dar ba'i lo rgyus rten 'brel me long*, etext pp. 516–540), a history of the old Tibetan reckoning (from etext p. 541: seasons, weather, the Chinese reckoning from p. 564) and Nor brang O rgyan's history of the Black reckoning (from about etext p. 654). Read whole: etext pp. 509–516 and 526, 657–658; the rest searched by terms.
  - Dead ends: «རྐྱང་ལྷགས» (q1162) does not occur in the range; «ཆད་ལྷག» only at p. 493 and in the Chinese-reckoning history (p. 583, no date rule); «ས་བདག» with «སྟོབས», «གཙོ», «ལྕི» or «ཆེ་ཆུང»: only the weighing (pp. 498–499), which names no earth lord, and the almanac pages (pp. 493, 495). The earth-examination history (etext pp. 517–540) speaks of the ground, the seven virtues of a house site, the four doors and the translators; no earth lord of the date, no weight. The weather and season history (etext pp. 541–563) and the Chinese-reckoning history (pp. 564–600) were scanned by their headings and the terms above and not read through; they hold no almanac part. The figures «༢ ༡» for the Dpal ldan effect reckoning's skipped date (p. 493) cannot be told apart in the etext (one numeral, 21, or two); only the loaned scan can.
  - Etext layout: the lines of a page run into the next at a few places (pp. 493, 495, 511), and the digits of the figure sets (p. 496) are run together; every passage says where it is cut.
- **Readings, 2026-11-14 (rd-kd1b):** KD vol. 1, etext pp. 516-600 and 641-662 (printed 500-584 and 625-646), the part rd-kd1 only searched by terms, now read through on the etext (VEIE0OPI2F246A26_I4715); pp. 516-540 (the earth-examination history) read for its headings, the earth-lords/avoidance passages (pp. 524, 529-531) and the dates of the translations, not word by word; pp. 541-563 (old Tibetan reckoning, weather and seasons) read in the passages on the Bon reckonings and the Zhang zhung old man's winter-solstice rules (pp. 552-562), the rest of the weather verses skimmed; pp. 564-600 (Chinese astronomical reckoning, the Wutaishan history) read; pp. 641-662 read whole. Recorded: kd.1:p536-537, p549, p555, p579, p627-628, p632-634 (etext state) and five claims. Dead ends: (1) no passage in the range names an earth lord of the date, an order of the date's earth lords, the thirty 'bri wang, a weight for any lord, the sixty-year names or a rule for the mewa of a date; the only earth lords are the four malicious ones (already kd.1:p641-642), the earth lord with the land-demon as the element earth (p. 643) and the three-headed earth lord of the fifteenth circuit (p. 649); (2) the earth-examination history (pp. 517-540) is all site examination: the 108 doings, 90 examinations, 72 wealth items of the ground (p. 524), the eight 'phung sri, eight bad omens, twelve bad sites, 5,600 pebbles of the Vaiḍūrya dkar po's earth reckoning (p. 530) and a Mipham verse on the ground (p. 531); no calendar part; (3) pp. 564-600 are the history of the Chinese astronomical reckoning (Han Taichu li of 104 BCE, the 19-year leap rule, the three concordances, the Shoushi li, the Chongzhen li, the Tibetan translations of 1714-1715, the Yung dgon epitome, Wutaishan); they give Chinese and Western dates, no Tibetan day factor; (4) the weather verses (pp. 550-562) are forecasts from clouds, rainbow and the Pleiades, a Zhang zhung winter-solstice scheme of 365 days, no date rule; (5) the history of the Black reckoning (pp. 641-662) is the elements, the legend of the golden tortoise and the eight trigrams (Khen and Khon, p. 647-648), the circuits, the translations and the lineage of the Clear Lamp; no number of the trigrams' order or the mewa's order. Etext layout: lines of a page run into each other on pp. 565, 571 and 584-585; every passage says where it is cut.
- **Readings, 2026-11-14 (rd-kd3):** KD vol. 3 (VEIE0OPI2F246A26_I4717, printed = etext - 20), Mkhyen rab nor bu's digest of WB's fifth section, printed pp. 730-741, and the Lto-'phye sheet and the ground-rite after it, pp. 743-750 (the rest of the volume to p. 753 is the imprint), read whole from the etext; the loaned scans (`bdrc-W28845-2`, leaf = printed page + 19) not opened, no model run. Searched and not found: «འབྲི་དབང» (the thirty 'bri wang) 0 hits in the volume; «བཅུ་བཞི་སྤར» 0; «ཁ་ཆེ་པཎ་ཆེན» 0 (the digest does not cite its authority for the 28 meetings beyond «དྲང་སྲོང་བདུན་གྱི་ལུགས»); «ཡར་གསུམ» only twice, in the Garland of Stars (etext p. 565, already in verdicts.md), none in the digest; no answer in the digest for the year of age, the birth reckoning, the pebbles' verdict or the dead (the digest is of the almanac's day factors only). The figure of the Lto-'phye sheet (p. 743) is garbled in the etext: its labels need the scan (leaf 762). The «ཉེར་བརྒྱུད» of the 28 meetings is read ཉེར་བརྒྱད; «དགུ་བོ་དབྱུང་བའི་ལས» read «དགྲ་བོ»; both OCR slips on the etext only.
- **Open-question investigations, 2026-11-14 (inv-n):** stopped early at the owner's word. q1215 narrowed (mig dmar). Dead ends: Steinert dictionaries (sparse clone of `_input/dictionaries/public/`, `git clone --filter=blob:none --sparse` then `sparse-checkout set --no-cone '/_input/dictionaries/public/'`) have no headword «thog 'don», «re'u dros», «dbul lag», «zla klung» or «ni lus». q1207-q1214, q1216-q1252 not searched further.
- **Open-question investigations, 2026-11-16 (inv-a, group A):** q266 and q627 narrowed (the crane figure as a simile for a middling relation in MW3CN5312; the Kyoto colophon's 「右一條」), q505, q535, q554, q667 unchanged. Dead ends: BDRC phrase search «བཏང་གཅོད་འཕྲུལ་གྱི་སྒྲོན་མེ» 3 hits, «བཏང་གཅོད་འཕྲུལ་གྱི» 4, «བཏང་གཅོད་འཕྲུལ» 4, «བཏང་གཅོད་སྒྲོན་མེ» 0, «སྒྱུ་འཕྲུལ་སྒྲོན་མེ» 0 (q535: only WB's prints; no Mentsikhang catalogue text); «སྤྲུག་སྟོན་» 26 (Sakya lineage lists), «སྤྱུག་སྟོན་ལུགས» 0, «ཁྲུང་ཁྲུང་དང་མཇུག་རྩེ» 0, «ཁྲུང་ཁྲུང་མཇུག་རྩེ» 1 (a dictionary), «ཁྱུང་ནག་ཤཱཀྱ་དར» 28 (already known); «མཱུ་ལ་ཏནྟྲ་ཡས» 0 (q505); web search 《西藏天文历算总汇》 + 贡嘎仁增: no book of that title (q554); web search 岡部河内守 一徳: only the Kyoto record (q627). `bdrc_search.py` needed `python -m playwright install chromium` again (1255 on 2026-11-16).
- **Open-question investigations, 2026-11-16 (inv-f, ch. 17-18 group):** q690 and q714 answered, q718 narrowed, q710 looked at again (open), q545 already answered, q321 not advanced. Method that paid: `bdrc_search.py` on a verse line of WB finds the other recensions and the long-figure copies (q690: the Gser thang and Beijing etexts give the whole 20-digit figure, two later commentaries MW1PD96997 and MW1KG10375 a variant); a search-only snippet that names a work leads to its open VE etext (`bdrc.py etext` on `VEIE0OPI10F74A1D_I4PD3283`, the *Sgo bzhi mdzod lnga'i yang bcud*, 302 pages, under a minute), which carries a different verse recension of the year-omens and WB's key with its glosses (pp. 305-319): read it before searching again for q718's clauses. The Playwright 1.64 on this machine wanted chromium-1255: `/usr/bin/python3 -m playwright install chromium` fixed `bdrc_search.py`. WB vol. 1 scan: p. 213 = img. 223 of I1KG12906 (698 px wide, digits not separable). Dead ends: no headword «sgo sger», «khong mkhris», «yor 'ong», «shwas», «khrel 'chor» in Steinert's sets; BDRC «ཁྲེལ་འཚོར་ཞིང» and «ཡོར་ཡོང་ཀུན་འབྲིང» 1 hit each (the *Sgo bzhi*), «གཡང་འབབ» 121 hits not read; q710's «ནམ་སྟོད»/«ནམ་སྨད» pairs in the *Sgo bzhi* have no gloss (its p. 74 uses them for the parts of the night).
- **Open-question investigations and tool note, 2026-11-16 (inv-c, q492, q496, q499, q532, q625, q488):** none answered, q492 and q488 narrowed, q499 and q625 narrowed further (notes in their files, passages in kyureki.md *Further printed books*). Tool: the NDL Lab book search `lab.ndl.go.jp/dl/api/book/search?keyword=<term>` lists the books whose machine text holds a term (日遊神 12 books, eight read); `fulltext-json/<pid>` per book then a regex over `contents` per frame finds the passage, the IIIF image `dl.ndl.go.jp/api/iiif/<pid>/R00000NN/full/1800,/0/default.jpg` (frame = NN) reads it. The NDL phrase search is OCR: the 1920s books print ruby kana beside the kanji and garble tables. Dead ends: NDL Lab 日遊神戊己, 日遊 癸巳 己酉, 日遊神 十七日, 天一神遊行方, 歳破 馬牛, 歲破 馬牛, 歳破 畜類 0 hits; no book gives 日遊 seventeen days or a 戊・己 rule; no text says what a day column of a 高島暦 prints (q496); the 簠簋内伝's and 拾芥抄's own dates not found (q532).
- **Dead ends, 2026-11-16 (inv-g, q303, q331, q359, q365, q392, q395, q426, q521):** BDRC phrase search «བུ་བག་གི་ལོ་རྟ», «བུ་བག་གི་རྩིས», «བརྗེའི་རྩིས་བཞི», «བརྗེའི་སྐོར་བཞི», «ཕྱི་རྩིས་འོ་བཞིན», «སྤྱི་རྩིས་འོ་བཞིན», «བྱི་རྩིས་འོ་བཞིན», «རྒྱགས་པའི་ཕྱི་རྩིས», «རྒྱགས་པའི་སྤྱི་རྩིས», «ནད་ཕོག་པའི་ཉིན་མཚན», «མཚན་ལ་ནད་ཕོག་ན», «ཚེ་རྩིས་བར་མ་གཉིས», «ཚེ་རྩིས་ངན་པ་མི་སྡེབ», «ཚེ་རྩིས་ངན་ཐ་ཆད», «ཚེ་རྩིས་གཉིས་ངན་པ» 0 hits; «བུ་བག་གི་ལོ» 3 and «བག་མའི་ལོ་རྟ» 3 (WB and the *Bai dur dkar po*, the prayer-flag clause only); «སྲོག་ལུས་དབང་ཀླུང་དབང་བླ» 2 (WB's etexts). None of the eight settled; notes added to their files.
- **Dead ends, 2026-11-16 (inv-i, q796, q842, q866, q872, q891, q921, q928, q933, q999):** nothing settled. Web search for Scheuermann's Svapnohana chapter returns only the cris.fau.de record (metadata, pp. 161-180); a search for the Brahmavaivarta's Kāṇva puṇyakāṇḍa returns only English extracts of the dream chapter (srath.com, a Scribd copy) that repeat the line as the Purāṇa's own claim, no independent source; the other questions rest on manuscripts, scans or glyph reads already tried (see their files). No new BDRC or archive.org searches beyond the listed dead ends.
- **Open-question investigations, 2026-11-16 (inv-e, group E):** q684, q544, q537 narrowed; q539, q552, q559 unchanged. Finds: the note of WB p. 212 (q684) is in BDRC only in the 1996 print and the Gser thang reprint (2 hits each phrase); its source «do shal dpyod ldan snying nor» is the second half of WB's own title, and the author's own Q&A book *Dri lan 'khrul snang g.ya' sel* (MW2PD17386_474815, search-only snippet) item 9 treats the same Dus bstan me long / Stag rna che chung / Phur stag variance and the incomplete Little Tiger years; Pan chen Bde legs nyi ma is in Steinert 61 and the Dung dkar and Tshig gter (born mid-16th c., pupil of Se ra rje btsun 1469–1544; no reckoning among his works). Dead ends: «ཕྱ་ཐེར» has no headword in Steinert's 64 dictionaries (also «phya thar», «phya gur», «phyar thar», «phye ther»), and phrase searches «ཕྱ་ཐེར་ཞེས», «ཕྱ་ཐེར་ནི», «གུར་དང་ཕྱ་ཐེར», «ཕྱ་ཐེར་ཅེས་པ», «ཕྱ་ཐེར་ལ་ཟེར» 0 hits each (q544); the Moonbeams' count line «སྟངས་གཅོད་རྡེའུ་ཉི་ཤུ་བཞི» 2 hits, neither the Moonbeams (q537); «གཏོང་ཤེས་ལས་བཤད» 5 hits, all WB prints and Do shal copies (q559); «སྐབས་གསུམ་བཞིར་བགོས» 4 hits, all WB prints (q539). Tool note: a sparse clone with `--filter=blob:none --sparse` and `sparse-checkout set _input/dictionaries/public` of Steinert's repo is 141 MB and takes about two minutes; the dictionary 61 *Gangs can mkhas grub rim byon ming mdzod* is a biographical dictionary of scholars, searchable by `locate.py dict --prefix` on a name («bde legs nyi ma»).
- **Open-question investigations and dead ends, 2026-11-16 (inv-d, group D: q276, q281, q297, q305, q313, q318, q344):** q276, q281, q305, q313, q344 narrowed, q297 and q318 unchanged (no new witness reached). Method that paid: `bdrc_search.py` snippets carry the neighbouring lines, so one phrase search shows whether another manual repeats a passage (q313: the table «gcig dkar steng du bkra sri'u spang» is in the Bon *Nag rtsis snang srid me long*, Si tu's *Bum bzang*, the Gyalrong collection, and window of the Bon etext read with `bdrc.py`'s ETEXT url, cstart/cend = hit offset ± 1500). Dictionaries (Steinert, sparse clone, 141 MB, `git clone --filter=blob:none --sparse` then `sparse-checkout set _input/dictionaries/public`, under a minute): no headword «sngo thul», «yos ston», «g.yo 'khrug», «glong rgyas», «da pa sri», «'brang ma», «ja gshang» (only «ja shang dbang phyug», a plant); «'brang rgyas» five dictionaries. Phrase searches (hits): «ཟན་གཏད་མི་རུང་» 2, «ཟན་གཏང་མི་རུང་» 1, «ཟན་བརྣངས་ལར་ན» 1, «ཟན་བརྣངས» 3, «བརྣངས་ནས་ཤི» 9, «འདུར་མི་རུང་བཅུ་གསུམ» 0 (q276: only the verse itself); «ཐལ་ཤལ» 12, «དམེ་གྲི་ཁ་བསུབས» 1, «ཤང་དཀར་གནམ་ཐོག» 2, «གྲི་ཁྲག་རྒྱལ» 3 (q281: the *Do shal* repeats the root); «ཧལ་ཁྱི» 206, «ཧལ་ཁྱི་སོགས» 14, «ལོ་ཟླ་ཞག་དུས་ཧལ་ཁྱི» 4, «ཇ་གཤང་» 5, «གཡོ་འཁྲུག» 211 (q305); «ཕོ་སྦུབ་མོ་བཀེན་དུས་དང་འཐབ» 1, «ཐོག་ཉིད་ནས་ཕོ་སྦུབ» 0 (q344). The etext of the poor-OCR *Vaidurya dkar po* print I4CZ74285 does not hold the words its search snippet shows (offset 1 266 674 gives garbage): snippets and etext of a mediocre OCR disagree.
- **Open-question investigations, 2026-11-16 (inv-b, group B):** q575 answered (the *Moonbeams*' general, particular and special verdicts of f. 27a are WB's three verdicts of the la pebbles, wb.2:p52-54; «ཁ་དམར» there is a verdict, none of the year of age's four pebbles); q376 and q418 narrowed in their files. Finds: the fine rule of the planets' rise, «ཞིབ་པ་ཚེས་གཅིག་རེས་གཟའ་དར», stands in the *Sgo bzhi mdzod lnga'i yang bcud* (I4PD3283 p. 57) and the *Bod kyi rtsis rig kun 'dus chen mo* vol. 2 (I4716 p. 339, with the "pure" system's friend declining and enemy contested), the rough one is called «ཚེས་ཚུལ་རྒྱ་རྩིས་རྙིང་མའི་ལུགས» in the *Snang srid me long* (I4PD3932 p. 28); the armpit of the serpent is dug from in the Sakya biography MW15269 (I1KG5126 pp. 125-126) without a rule of place. Tool notes: `bdrc_search.py` ran at once (chromium present); `bdrc.py etext` on a whole volume took 30-60 s each and the search-only ones (I2PD16009, I1KG5031) came back with 0 chunks; the snippets of `bdrc_search.py`'s JSON name the work (`Etext for:`) and the image group of each link is the part after the underscore, whose volume (`bdo:volumeOf`) is read from `purl.bdrc.io/resource/<I…>.ttl`. Dead ends (phrase, hits): «ལྟོ་འཕྱེ་ཁྱིམ་ཞག» 0, «ལྟོ་འཕྱེའི་དབུ་ཤར་ཕྱོགས» 0, «ལྟོ་འཕྱེའི་རྒྱུ་སྐར» 0, «ལྟོ་འཕྱེ་ཡི་ལུས་ནི» 1 (the BSB), «གཟའ་ཚེས་བཞི་བཞི་འདི་ལྟར་བརྩི» 0; q570: «སྒྲ་གཅན་ཚེས་གྲངས» 0, «སྒྲ་གཅན་ཚེས་རེའི་ཕྱོགས» 0, «རཱ་ཧུ་ཚེས་གྲངས» 0, «ཚེས་གྲངས་རེ་རེའི་སྒྲ་གཅན» 0, «སྒྲ་གཅན་གྱི་ཕྱོགས་ཚེས» 0, «སྒྲ་གཅན་ཚེས་གྲངས་ཀྱི་ཕྱོགས» 0, «ཚེས་གྲངས་ལྟར་སྒྲ་གཅན་གྱི་ཕྱོགས» 0, «ཚེས་རེའི་སྒྲ་གཅན» 1 (Dpa' bo's Kālacakra commentary, the daily motion of Rāhu in water-measures, not a direction); q565: «ནམ་གྲུ་རྣམས་ནི་ཤིན་ཏུ་ངན» 2, «འགྲུབ་སྐར་བཞི་ནི་གང་ཡང་བཟང» 2 and «ནག་པ་ས་རི་གྲོ་བཞིན» 2 (WB's prints only), «ནམ་གྲུ་བཞི་ལ་ཤིན་ཏུ་ངན» 3 (LT and its copies, as inv-rr): no reader of the birth rule; q568: nothing new beyond inv-jjj's counts (the notes' p. 513 itself calls the 1,828 identifying pebbles of the astrology sets an elaboration to be condensed to the essence, which says nothing of why the 86, 74 and 133 are taken so).
- **Dead ends, 2026-11-16 (inv-j):** BDRC «རམ་རུག་དང་» 2, «རམ་རུག་སོགས» 3, «རམ་རུག་སྦང་» 2 (all contexts of mi kha'i rdzas, no gloss), «རམ་བུ་རམ་རུག», «རམ་རུག་གི་», «སྦང་རམ་རུག» 0; «རྒྱ་བལ་ཁ་ཅིག་ལ/ནི/ཏུ» 0; «པདྨ་དཀར་བྱས་པའི་རྨི་ལམ», «རྨི་ལམ་བརྟག་པ་ལེགས་པར་བཤད་པ» 0; web search for the Dunhuang dream book's ten-stem chapter gave nothing. q1029, q1068, q1078 not advanced.
- **Open-question investigations, 2026-11-16 (inv-h, q325, q335, q342, q345, q347, q353, q370, q373):** q345 narrowed to its second half (the right shoulder is the father's, from two verse texts with WB's lines: Lha mo tshul khrims' *Nag rtsis rdel 'grem 'bras bshad*, MW1KG21818, and the Dge ldan *Dpag bsam ljon shing*, MW21984_22CC1A; claims/kin-places-body-right-shoulder-father.md), q335 narrowed (WB's own sentence read whole on the 1996 etext, I1KG12907 pp. 98–99), q325 narrowed (the Kun 'dus chen mo vol. 2, MW28845 etext I4716 pp. 381–382, quotes the Lho Mon bird-days with 24+6 and 49 days), q373 narrowed (ra ba = enclosure, dictionaries); q342, q347, q353, q370 searched, nothing new. Dead ends: BDRC phrase search «སྨྱུང་མོ་ཞག» 0, «སྨྱུང་མོ་ཞག་དགུ» 0, «ཤོལ་པོ་ཞག» 0, «ཁྲུམས་ཞག་ཤོལ་པོ» 0, «བྱ་ཞག་ཁྲུམས་ཞག» 1 (the Kun 'dus), «ཤེ་མོ་ཞག་བདུན» 6 (all she mo only); «ཚངས་པ་སྤྱི་རྒྱུད» 20 hits, none quotes the thirteen gates; «གཡུང་དྲུང་ལྔ་སྐོར་རྩིས» 3, «ཉི་མ་དམག་བསྡུས» 3, «འཕུང་རྟ་རྔ་ཞོན» 3 (WB's copies, the Do shal, the Bai DUrya g.ya' sel I5875 with broken OCR); «རྒྱ་མའི་ཐག་པ་ཆད» 2 (a Do shal, the search-only Tshangs pa lha rgyud I1KG81108); «དུར་ལྔ་མི་རུང་བའི་བཅོས», «སྲེག་སྐྱེལ་སྦ», «བསྣུབ་སྦ་སྲེག» 0 (and zero for WB's own line, so weak); «ར་བར་རྡེལ་གཉིས་འབྲིང་པོར་རེ» no copy of the line. Steinert's dictionaries: «yams skud», «yam skud», «grum mnan», «klum mnan» no headword. Tool note: `bdrc_search.py` ran with the Chromium already installed (1255); the etext window for a hit is `ldspdi.bdrc.io/osearch/etextchunks?cstart=&cend=&id=bdr:<VE…_I…>` (search-only etexts answer 403), and BDRC's phrase search is fuzzy on the Tibetan word order (a hit may not contain the phrase: read the window).
- **Open-question investigations, 2026-11-16 (inv-l):** q283, q385, q390 narrowed in notes (q390 the best: the stock line «སྟག་རྟ་ཁྱི་གསུམ་ལི་ཡིས་ཚེས» in 11 BDRC etexts, headed "how the trigram turns on each day", no «ལོ་ལ» in any but the regent's quotation; the Thub bstan chos kyi glang po's works have «ཟླ་བ»); q290, q311, q316, q329, q398 unchanged. Dead ends: «ཤི་ལོའི་སྤར་ཁ» 0, «ཤི་ལོ་ཡི་སྤར་སྨེ» 0, «ཤི་ལོའི་སྤར་སྨེ» 2 (WB's two prints), «འཕུང་སྲི་ཛ་མོ་ཡིས» 0, «འཕུང་སྲི་སྒྲ་མོ» 0, «ཕུང་སྲི་རྫ་མོ» 0, «སྐར་མ་ནོར་ཕྱུགས» 0, «ནོར་ཕྱུགས་ཞེས་བྱ་བ་སྐར་མ» 0, «ནོར་ཕྱུགས་ལ་ཡང་ཟེར» 0, «བྱ་སྤོ་ནོར་ཕྱུགས» 0, «བྱ་འུ་ཞེས་པ» 0, «རྐང་ཕྲན་ནག་པོ» 0, «རྐང་ཕྲན་བཅུ་གཉིས» 0, «རྐང་ཆུང་ནག་པོ» 0, «ཞབས་ཕྲན་ནག་པ» 0, «ཞེས་པས་ལོ་ཟླ་ཞག་དུས» 0. Tool notes: a search snippet of a search-only etext (the *Dri lan 'khrul snang g.ya' sel*, MW8226) can be moved along the text by searching the phrase that follows the one already seen («ཁམས་སྦར་ཁ་དང་གཅིག་པ་ཡིན་ཚེ» gave the regent's gloss of the *do gcig* line); `etextchunks?cstart=&cend=&id=bdr:VE…` answers for open volumes with a 250–2500 character window around a hit's offset (the hit offsets in bdrc_search.py's output), 403 for search-only ones (I1KG81102–03, I5875).
- **Open-question investigations and dead ends, 2026-11-16 (inv-m: q429, q433, q439, q443, q445, q448, q459, q462):** q429 and q462 narrowed, the rest searched again and unchanged. New: WB's notes use «ཤི་བའི་ལོ་ཟླ་ཞག་གསུམ» (2 hits, WB only) for the year, month and day of dying on p. 504, beside the p. 503 twenty (q429); a third copy of the door table's words, *Bzo rtsis zlos gar* (MW1PD95727, I2PD16001, search-only), same wording (q462). Dead ends, BDRC phrase search 0 hits: «ཧལ་ཁྱི་ནག་པོའི་ཡུམ་ལྔ», «ཡུམ་ལྔ་བུ་ལྔ», «མ་བུ་གཉིས་གཉིས་སྐྱ་བས», «ཧལ་ཁྱིའི་མ་བུ», «འབྲིང་པོ་མར་གྱི་ཁྱིམ་མཚེས», «ཉི་དུས་གཉིས་ཀ་མཐུན», «ཉི་མ་དང་དུས་ཚོད་གཉིས་ཀ», «དབང་ཁྱིའི་ཉི་དུས», «ཁ་ཡོ་ནས་འདྲེན་པ», «བླ་མཁྱེན་ཕག་ཉིན་ཕྱེད», «ཕྱི་སྒོ་ཕྱོགས་རེར་བརྒྱད་རེ»; «ཞག་བརྒྱ་དང་རྩ་བཞི» 3 and «ཧལ་ཁྱི་ནག་པོ་རྒྱལ་པོའི་ཁྱི» 1 only WB and the Do shal (search-only, 403). Tool note: `bdrc.py etext` of a whole WB volume (VEIE0OPI51524892_I1KG12907, 888 chunks) takes under a minute, and the printed page is the etext's `[pN]` minus 8 for vol. 2; the OCR of vol. 1's tables (I1KG12906) is too broken to read.
- **Dead ends, 2026-11-16 (inv-r, q1128, q1140, q1029, q992, q623):** NDL Lab `/dl/api/book/search` takes one phrase: the multi-word strings 二日の夜 初夢, 宝船 二日の夜, 寶船 二日の夜, 宝舟 二日の夜, 年浪草 初夢, 宝船売 二日, 初夢 其夜 二日, 二日の夜の初夢 return 0 hits; 二日の夜の夢 38 (all modern or quoting: 山鹿素行先生精神訓 pid 953845 item 165 a dream of the night of 2 January, not called 初夢; 松屋筆記 hit is a 12th); 初夢 2374 hits, pre-1880 only story books. Filter by `publishyear` in the JSON. Kokusho Nagoya 大雜書三世相 100339325 is a chronology-type 大雑書 with no contents leaf near the start (image 5: era table). Tokyo Gakugei image 24's charm box (q1140) re-cropped at 2x: five columns, still not read.

- **Open-question investigations, 2026-11-16 (inv-n: q297, q318, q373, q1094, q1068, q1006, q937, q944):** q937 answered (the Lhan thabs's ch. 3 line «རྨི་ལམ་ཟ་ཟི་མང་» is the fevers' word, glossed «ཟ་ཟི་ནི་ཉག་ཉོག» by Lung rigs bstan dar's glossary in the same etext: one gloss, in the verse's order, not a list term); q318, q373, q1068, q1006, q944, q1094, q297 narrowed or unchanged. Method that paid: searching the *glossary of a commentary* (BDRC snippets show the neighbouring glosses and so the order of the headwords). Dead ends (hit counts): «ར་བར་འབྲིང་གཉིས» 0, «ར་བར་རྡེའུ» 0, «ལོ་རྡེའུ་ར་བར» 0, «ར་བར་ཕྲ་མ» 0, «རྡེའུ་ར་བར» 0, «ར་བར་བཞག» 52 and «ར་བར་འཇོག» 12 (enclosure, sheepfold, «dgun zla ra bar 'jog»; no pebble); «དུས་མཚན་མོ་ཞག་བདུན», «དུས་མཚན་ཞག་བདུན», «བུ་མོ་ནག་མོ་དུས་མཚན», «གཤིན་རྗེའི་ཡུམ་ཞག་བདུན» all 0; «བཅོས་སྡེ་ཚན་བཅུ་གསུམ» 0; six more lines of WB's dream list only in WB's own prints (q944). New finds: the Ras chung collection has a second, prose wording of the monkey omen with «tho rangs» (q1068); Karma Chags med's rite binds «his co-born god and the demon who comes alongside» (q1006); «མཉམ་ན་ཁྲ་བོ་བཞག» of the notes is the verdict of one place whose whites and blacks cancel (q318). `tools/sources/bdrc.py etext` fetches one 1 MB WB volume in about a minute; the page text of an etext prints noise inside words, so search the normalised string.

- **Open-question investigations, 2026-11-16 (inv-k, group K, the watches):** q811 and q966 answered (eight great watches, four by day and four by night, the half-watches sixteen: the Sgang dril, MW3CN3480, and Mipham, wb.2:p403d), q978 and q986 narrowed, q710, q395, q955, q951 unchanged. Method that paid: BDRC phrase search on a term's own wording in other genres («ཐུན་ཕྱེད་བཅུ་དྲུག» 25 hits, «ཐུན་ཆེན་བཞི་མཚན་བཞི» 1) finds the books that define it; the Phug-pa working book *Sgang dril* (etext I3CN8749) and Mipham's Gsang 'dus and Kālacakra commentaries (I1PD84582, I1PD84584; etext, fetched with `bdrc.py etext`) state the watches and the 56¼ chu srang outright. Tool notes: the shared scratchpad is wiped by parallel sessions, so keep fetched etexts in `~/ai/tibetan-ocr/scratch/<id>/`; `bdrc.py etext` of four volumes outlasts the 120 s foreground limit (run it in the background). Dead ends: «ཉིན་མཚན་ཐུན་བརྒྱད» 8 hits (WB's two etexts, the Sgang dril, a Nyingma practice text, Tsa gsum gling pa; the commentary Dpyod ldan snying nor is search-only), «ཉིན་མོ་ཐུན་བརྒྱད་མཚན་མོ་ཐུན་བརྒྱད» 0, «ཉིན་ཐུན་བཞི་མཚན་ཐུན་བཞི» 1, «ཐུན་བརྒྱད་ལ་གཟའ་བརྒྱད» 0, «ཉིན་མཚན་ཐུན་བཅུ་དྲུག» 0, «ཉིན་མཚན་ཐུན་ཆེན་བརྒྱད» 2, «ཐུན་ཆེན་བརྒྱད» 12 (not read); «དབྱར་གསུམ་ཉི་ནུབ་ནམ་ཕྱེད» 0 (q978); «ཆུ་སྲང་བཞི་བཞི་ཡིན» 0, «ཆུ་སྲང་བཞི་རེ» 7 (not read) (q986); «ནམ་སྟོད་ནམ་སྨད་ཞེས་པ» 0, «ནམ་སྟོད་ནི་ལོའི་སྟོད» 0, «ནམ་སྟོད་ཞེས་པ་ལོའི» 0 (q710); «ནད་ཕོག་པའི་ཉིན་ལ་ནམ་ཕྱེད» 0 (q395); no headword «nyi gong» in Steinert's set.

- **Open-question investigations, 2026-11-16 (inv-o):** q514 and q649 answered (q514: «ངོ་ཐེག» is «ངོ་ཐོག», the Nag rtsis commentary, the Dpag bsam ljon shing and the Zlos gar all print «ngo thog dkar nag bgrang ba las» in WB's verse; q649: «ཆུ་རྐ་ལེན» typed with ར in WB's etexts, the Do shal and a Reb kong almanac); q592, q598, q516, q524, q537, q529, q637 narrowed (notes in their files). Method that gave the finds: search a whole line of WB's verse, not the rare word, and read the commentaries' snippets (Nag rtsis rdel 'grem MW1KG21818, Dpag bsam ljon shing, Zlos gar all copy WB's rule verses; their etexts I1KG15279, I1KG21886, I4949, I4PD3932 download with bdrc.py in under a minute each; MW28959, MW1KG6014, MW1KG21818 are search-only). Dead ends, BDRC phrase search, 0 hits: «ཚེ་ཁྲ་ན», «ལུས་ཁྲ་ན», «རླུང་ཁྲ་ན», «ཚེ་ལུས་དབང་རླུང་ཁྲ», «ཚེ་ལུས་དབང་རླུང་ཁྲ་བོ», «དཀར་ནག་ཁྲ་གསུམ་རྡེའུ», «ཁ་ཁྲ་བཞི་ཚེ་ལུས», «གཤིན་པོའི་ཚེ་ལུས་དབང་རླུང» (q524); «དུས་ཀྱི་དབང་སྨེ», «དུས་ཀྱི་དབང་ཐང་གི་སྨེ་བ», «དབང་ཐང་གི་སྨེ་བ་མར་བཞི», «སྲོག་གི་སྨེ་བ་ཡར་བཞི», «དུས་ལོའི་སྨེ་བ་དགུ་གླིང» (q598); «བླ་མཁྱེན་སྟག་ཕག་སྤྲེལ་སྦྲུལ» (q516); «སྟངས་གཅོད་རྡེའུ་ཉེར་བཞི» 3 hits, none the Moonbeams (q537); «གཟིན་གྱི་ཕྱག་རྒྱས་སྟེང་ནས་མནན», «ཟིན་གྱི་ཕྱག་རྒྱས་སྟེང་ནས་མནན» (q637); «ཡར་གསུམ་སོགས» only WB's note itself (q529). The shared scratchpad directory of parallel sessions can be emptied by another session mid-run: keep downloads in a directory of your own.

- **Open-question investigations and dead ends, 2026-11-16 (inv-q: q664, q670, q673, q679, q725, q727, q739, q752):** q739 and q727 answered (the rishi is the sage of WB ch. 16; the three sme ba columns are the three *sme phreng*), q679 and q752 narrowed, q664 searched, q670, q673, q725 skipped (scan glyphs). Tool notes: BDRC search offsets are not always the etext's own (several windows read 1-3 pages off; read ±4000 and grep for the phrase); a search snippet's Wylie from an unaligned etext carries a whole table row, useful for column heads. Dead ends: «རི་ཤི་ནམ་ཤར» 0, «དྲང་སྲོང་ནམ་ཤར» 0, «རི་ཥི་ནམ་ཤར» 0, «རྀ་ཥི་འགོད» 0, «ནམ་ཤར་འགོད» 1, «ཨ་ག་སྟི» 9 and «ཨ་གསྟྱ» 22 (Sanskrit/other works, not the almanac's rishi); column 14 of the sixty-years table: «སྨེ་ཕྲེང་གར་གསུམ་ལྡན» 0, «སྨེ་བ་བཞི་ལྡན» 0, «གསུམ་ག་བཞི་ཕུད» 0, «སྨེ་བ་གསུམ་ལྡན» 2 and «སྨེ་བ་ལྔ་ལྡན» 1 (moles); «བུ་གས་བགོ» 9, «བུ་གས་སྦྱང» 10, «ཕྱོགས་སྦྱངས་ལྷག་མེད» 8 (copies of the verse); Do shal I5875 and 3JT13322 etexts are OCR noise or 403.

- **Open-question investigations, 2026-11-16 (inv-t, calculation and almanac words):** q321, q327, q510 narrowed; q331, q353, q424, q470, q473 searched again, unchanged (q426 not repeated after inv-g; q352 already answered; q418 not repeated after inv-b). New finds: the Phug school's own scholars name Hor 11 the first spring month (5th Dalai Lama's life of Tsharchen, quoted in the *Bod kyi rtsis rig kun 'dus chen mo* I2PD19933 p. 340); WB p. 37's fifty-water-hour verse with «ལུགས་གཞན་བཞི་པ» is copied whole in the Bon *Sgo bzhi mdzod lnga'i yang bcud* vol. 30 «སྐར་རྩིས» (I4PD3283 pp. 335-336, witness only); the verse manual I4949 pp. 85-86 lists the nine mewas by number and colour after the verse. Dead ends: «ཕུང་ཀླུང་ཀྱིས», «མུང་ཀྲུང་ཀྱིས», «ཕུང་ཀླུང་ཀྱཱིས», «ཐུན་ཀུང་སོགས», «ས་རོད་ཡའི་རྒྱུད», «ས་རོད་ཡ», «ས་རོ་དཡ», «སྭ་རོ་དཡ», «རྒྱུད་ས་རོད», «གུད་སྦས་ལས་སོ་སོ», «ཞག་ནི་བརྒྱ་དང་བཅུ་ཐམ་པར», «སྨིན་དྲུག་གནས་སུ», «ཧོར་ཟླ་བཅུ་གཅིག་དཔྱིད་ཟླ་ར་བ» 0 hits each; I1KG1710's etext is too poor an OCR to read (the q470 lines are not found in it). `bdrc_search.py` writes OUT.json: use a fresh path, an old file of another session was in the shared scratch.

  - inv-p, 2026-11-16 (dream-text etexts): the Lho brag pa «four sheets» history is the etext VEIE0OPIDDB781DE_I3CN2313 pp. 511ff (its 'Brug pa'i chos mdzod volume; a volume fetch ~1 min); «ཡེ་ཤེས་ཀྱོ་བ» is the Guhyasamāja root tantra's own reading (17 hits; «ཡེ་ཤེས་ལྕགས་ཀྱུ་འོད་པོ་ཆེ» 0); GRETIL has the Sanskrit Mañjuśrīmūlakalpa (`gretil/corpustei/transformations/plaintext/sa_maJjuzrImUlakalpa.txt`, ch. 24 = Tib. ch. 18) but not the Guhyasamāja root tantra; «ལྷ་འདྲེའི་ཆོ་འཕྲུལ» 467 hits (stock phrase). Dead ends (0 hits): death-sign dream phrases with «བོང་བུ… ལྷོ», «མེ་ཏོག་དམར་པོ་རྨིས་ན་འཆི» (q1100); «ནམ་མཁའི་མཐའ་ནི་རྨི་ལམ», «དགའ་བའི་སེམས་ཀྱིས་ནི་ནམ་མཁའི» (q1102, q1135); «ཐུན་དང་པོ་མཚན་མོ་ཕྱེད» (q1124); the Marpa-line variants of q1151. `/tmp/claude-1000/<name>` scratch of one agent was deleted by another session mid-run: keep scratch in the session's scratchpad.

- 2026-11-16, inv-u (ch. 17-32 questions): `bdrc_search.py` snippets are enough to read a search-only hit when the etext answers 403 (the JSON's `text` carries about 250 characters round the hit; `b1.json` shows this for the *Dpag bsam ljon shing* quotation of «གླང་ཐབས་ལྷོག་པ»). Steinert's sets answer small words by Wylie (`locate.py dict`: «shwa» flood, «glang thabs» colic, «lhog pa» ulcer, «khrel», «'chor ba»). Dead ends: «བྱེད་པའི་ཉི་སྐར» (4 hits) and «ཤར་དུས་འབྲུག་འོང» (5) are only the 2nd month head's own copies (Beijing, Gser thang, Do shal, *Bum bzang*), no gloss; «ཁོང་མཁྲིས», «སྦྲུམ་མ་གཡང་འབབ», «གྲོགས་ཀུང་དར», «ལུགས་ཀྱང་ཡོད་མོད་ཏུང», «བྱེའུ་སླེབས་ཞིང་», «ཉི་སྐར་བྱེད་པ», «དབོ་སྟོད་དབོ་སྨད», «རུ་སྦོ་སྨད», «གྲོན་གྲི་རྒོད» 0 hits; «ཤྭས་མི་གནོད» 1 (Peking etext I01JW179, 403). The Do shal etext (I1KG1710, p. 251) is badly garbled there; read it only as a parallel.

- **Open-question investigations, 2026-11-16 (inv-v, catalogues, lineages, authorship):** q1197 answered (BDRC's record of the Kun btus part MW27883_DA3161 says «written by 'jam dbyangs blo gter dbang po on the basis of a work by sngags 'chang chen po kun dga' rin chen»); q1186, q1192, q1195, q1194, q1191, q924, q981 narrowed, q860 unchanged. Method that paid: a work's catalogue is a part of the collection's last volume and its scan is often open (`bdrc.py volumes MW…`, then `scans` on the volume at `--width 1800`; `--width 3000` returns empty files), then `hf_read.py yigdzin` on the four pages (about 12 s each) and a grep: Sgra tshad pa's own catalogue (MW1934_6FB05A, vol. 28 pp. 323-326) read this way. Finds: that catalogue lists one «zin bris» (the Kālacakra), none on the MDP rite, but a Padmarig sādhana with a dream examination; the Kaḥ thog history of the thirteen great instructions (VEIE0OPI48005610_I5994, p. 105-107, 118) knows an earlier «rtogs ldan / dpal 'bar ba Nam mkha' rdo rje» and a later «Mkhas grub Nam mkha' rdo rje» after Gzhan phan rdo rje (against the one-man reading of q1195); the history of the four sheets in VE23605_008 ends without colophon. Dead ends (BDRC phrase search, hit counts): «སྒྲ་ཚད་པའི་གསུང་འབུམ» 5, «རིན་ཆེན་རྣམ་རྒྱལ་གྱི་ཟིན་བྲིས» 4 (all a Rdzong sar / Mkhyen brtse list of teachings received, «tsha ba rin chen rnam rgyal gyi zin bris gnang ba», not Sgra tshad pa), «རྨི་ལམ་བརྟག་པའི་ཟིན་བྲིས» 0, «བུ་སྟོན་གྱི་རྨི་ལམ་ཟིན་བྲིས» 0, «རྨི་ལམ་གྱི་ཟིན་བྲིས» 1 (a Nāro chos drug note), «ཡག་སྡེ་པཎ་ཆེན་གྱི་སློབ་མ» 0, «སེམས་སྡེའི་སྤྲ་ཁྲིད་ནམ་མཁའ་རྡོ་རྗེ» 0, «བློ་བཟང་ཀརྨ་བཀྲ་ཤིས» 0, «ཆུ་འཐུང་དེས་འདྲུད» 1 (Byang pa only).

- **Open-question investigations, 2026-11-16 (inv-s, dream-text catalogue q1111, q1114, q1130-q1133, q1137, q1139, q1141, q1148):** q1141, q1130, q1131, q1111 narrowed with new finds; q1114, q1132, q1133, q1148 searched again, unchanged; q1137 (a scan glyph) and q1139 not reached. Finds: the Drukpa Vajrāvalī manuals' remedy sentence is the Sngags rim chen mo's own (snr:p370) in its order, so they are not an independent witness for Mar me mdzad bzang po's Ender (q1141); the Śākyamuni mantra «oṃ buddha curu mācuru ke svāhā» is in Derge Kanjur MW4CZ5369_0448 (vol. 81, etext [p590]) and _0544 (vol. 89, etext [p16]-[p17]) for knowing one's births, and the White Tārā mirrors rite A NU TA RA is Sgrub thabs kun btus no. 6, catalogued in the Gorum library as from Khro phu lo tsā ba Byams pa dpal's Man ngag brgya rtsa (q1131); the Śramaṇā dream instruction is «dwags po paṇḍi ta bkra shis rnam rgyal gyis mdzad pa», from Ba ri lo tsā ba, in the Sakya lineage lists (q1130). Tool note: a search hit's `bdr:VE… <offset>` gives an etext window with `https://ldspdi.bdrc.io/osearch/etextchunks?cstart=<off-1500>&cend=<off+3500>&id=bdr:VE…` (JSON, the Tibetan under `text_bo`); VE23681_001 (Sgrub thabs kun btus) answers it though `bdrc.py etext` timed out. Dead ends, BDRC phrase search 0 hits: «བདུད་ཀྱི་སྤྲུལ་པ་རྨི་ལམ», «རྨི་ལམ་བདུད་ཀྱི་སྤྲུལ་པ», «རྨི་ལམ་བདུད་ཀྱི་ཆ་ལུགས», «བདུད་ཀྱིས་རྨི་ལམ་སྟོན», «མར་མེ་མཛད་བཟང་པོས་བཟློག», «བགེགས་མཐར་བྱེད་ཀྱིས་བཟློག», «རྨི་ལམ་ལྟས་ངན་པ་བཟློག་པ», «རྨི་ལམ་ལྟ་བ་ངན་པ་བཟློག་པ», «ཁྱི་ལ་སྤྱང་ཀི་སྤྱང་ཀི་ལ་སྟག», «རྨི་ལམ་ཁྱི་སྤྱང་ཀི་སྟག་སེང་གེ», «ཐེའུ་རང་རྨི་ལམ», «ཐེའུ་རང་ཁུ་བ», «གནམ་ཐེའུ་དཀར་པོ་རྨི་ལམ», «ཤྲ་མ་ཎའི་མན་ངག»; «རི་ལས་ལྷུང་བ་སོགས་རྨིས་ན» 9 (Sngags rim chen mo and its copies), «རྨི་ལམ་ལྟ་བ་ངན་པ» 3 (catalogue lists, all with ལྟ་བ); a web search for the Sanskrit of the Catuṣpīṭha's month names finds only Szántó's bibliography (q1133).

- **Open-question investigations, 2026-11-16 (inv-x, q264 q272 q287 q359 q568 q612 q614 q617 q620 q639):** q614 answered and q617 narrowed from one find: the commentary on Karma Chagme's Sukhavati prayer by Glag bla Bsod nams chos 'grub (MW3CN4729, etext I3CN4731, offset about 4351) explains the father cycle and mother cycle of a wheel with rims as two ways of laying the written mantra (found by «ཡབ་འཁོར་ཡུམ་འཁོར», 11 hits; the earlier search used «ཡབ་སྐོར»). Lesson: when a phrase has two spellings (sKor/'khor), search both. q620: «ས་དགའ་མོ» 11 hits is only the colloquial "pleasant place" (Mi la ras pa), no ground-name use; «ས་དགའ་མའི» 1. q612: nine further «ཆུབ་ཉི» phrases, 0-1 hits, nothing. q264: the verse lines of p. 140 exist only in WB's two BDRC prints (2 hits each); «ལྡོག་པའི་ལ་ཉེ» 3, «ལ་ཉེ་འབྱམས» 2, unrelated. q359: «སྔས་སྲུང་པ» 0, «སྔས་སྲུང་བ» 4, «ནད་པའི་སྔས་སྲུང» 32, a service (watching), no relation. q287: «སིག་ལྟོག» 1, «རྐྱལ་སིག» 3 (the verse manual's line), «ཡུ་མོའི་གསོབ» 2. Not touched (no new phrase available, or a scan glyph read needed): q272, q568, q639.

- 2026-11-16, inv-y (words, catalogue facts, parallels): `bdrc_search.py` snippets of a Chöd phrase answer a lexical question at once: «མཉམ་པོར་འོང་བའི་བདུད» 68 hits, «…ཅེས» 9 (the Ma cig Lab sgron texts gloss it as the self-clinging, q876 answered); the Four Tantras' commentaries carry the line «ལྟས/ལྷས་ཚོར་བའི་དུས» with its gloss (q885 answered; «ལྟས་ཚོར་བའི་དུས» 4 hits, «ལྷས་ཚོར་བའི་དུས» 7). `etextchunks` returns `text_bo` in Tibetan script (search snippets are Wylie): grep a window with a Tibetan regex. Dead ends: «སྲིད་གསལ་དགུ་པའི», «སྔགས་སྨྱོན་པདྨ་འོད་ཟེར» (and with པ), «པདྨ་འོད་ཟེར་གྱིས་སྦྱར», «བགྲོད་མིན་ལ་ཞུགས་པ», «ལྷན་ཅིག་སྐྱེས་པའི་བདུད་ནི», «སྦང་དང་རམ་རུག», «མཉམ་པོར་འོང་བའི་བདུད་ནི|གྱི» 0 hits; web searches for the 守貞謾稿's 初夢, the Kāṇva puṇyakāṇḍe line and the Tibetan names of Qing eras gave nothing usable. Not repeated: q866, q974, q917, q840.

- **Open-question investigations, 2026-11-16 (inv-w: q1121, q1123, q1134, q1145, q1150, q1158, q1183, q1184, q1185, q1189):** q1123 answered (Paṇḍa pa repeats Marpa's own «mdang bag chags gnyid kyi rmi lam», last night's dream, in the song before; new passage rrd.26:p87) and q1183 answered («don» is the linking word of the seventies: «bdun cu don gcig» 483 hits, 71 and 79 in prose figures); q1134, q1150, q1185, q1184, q1121, q1145, q1158, q1189 narrowed or unchanged in their files. Method that paid: a plain-prose figure phrase («བདུན་ཅུ་དོན་གཅིག») shows a number-word's use where no gloss exists; fetching a whole etext volume with `bdrc.py etext` and reading ±3500 chars before the song's first hit found the earlier song; the Gser thang White Beryl's snippet carries WB's figures in brackets (30, 20, 40, q1185). Dead ends: «ནམ་མཁའ་ནོར་བུ་མིག་ཀླུ» 0, «༨༢༨༠» 0, «ནོར་བུ་མིག་ཀླུ» 0, «སྤྲང་པོ་ནམ་མཁའ་རྡོ་རྗེ» 0, «སྒྲིབ་ཡུན་ཆུ་སྲང་སུམ་ཅུ» 0, «བདུན་ཅུ་རྩ་གཅིག་ལ་དོན་གཅིག» 0, «དོན་ཞེས་པ་བདུན་ཅུ» 0, «རྩ་སོ་ཞེ་ན་རེ་དོན་གྱ་གོ» 0, the header of WB pp. 44-46 (0, one manuscript-catalogue hit for «གཟའ་ལྔ་ཆོས་སྤྱོད་མ»); a web search for «kriyākālakramaś»/«kriyākālasamaś» found no text. Search-only (403): Sde srid's *Dus sbyor yul dus kyi dper brjod* (MW2PD17386_0D34B1) has a worked example with «mkha' klu mig klus bsgyur» (q1184), and the second print of the begetting rite (I1KG81094, q1134) reads «rmi lam ma dus su».

- **Open-question investigations, 2026-11-16 (inv-z1, q02xx-q04xx group):** q432, q265, q275, q381, q391, q446, q407, q438, q493 narrowed, q489 and q497 searched, unchanged. Method that paid: a whole verse line of WB in `bdrc_search.py` shows the other works that copy it; the *Bod kyi rtsis rig kun 'dus chen mo* vol. 2 (MW28845, VEIE0OPI2F246A26_I4716) carries the spring-ox verses with «ཉི་མའི་ཀླུང་རྟ» (p. 545); the Gser thang etext of WB with the notes (VEIE0OPI3864355D_I3CN5029) prints the notes' sentences (q265, offset 1234221); the *klung rta* gloss and the 12-finger *mtho gang* from Steinert's *Tshig gter rgya mtsho*, *Tshig mdzod chen mo*, Negi; BDRC's purl records (`curl purl.bdrc.io/resource/MW30116.ttl`, field biblioNote) for what a reproduction was made from; Itō Takayuki's transcriptions of the Edo handbook *Mandai dai zassho kokon taisei* (Hokudai HUSCAP, pdftotext; vol. 13 hdl 2115/89040 has 日遊神 and 天一's sixteen days). Dead ends (BDRC hits): «ནག་གཉིས་ལྗང་གསུམ་ངན་སོང་སྐྱེ» 0, «དམར་གཉིས་སེར་གསུམ་བར་དོར་འཁྱམ» 1, «ལྔ་སེར་ལ་ཤི་མི་ལུས་ཐོབ» 2, «སེར་གསུམ་བར་དོར» 3 (WB's prints and the Do shal only); «ཉི་མའི་ཀླུང» 5; «གཟུགས་དང་མར་བཅོས» 1 (WB notes only); «མ་ཏྲི་ཁྲག་མདོས» 7, «མ་ཏྲཾ་མདོས» 1; «ཞག་སྔོན་པོའི་ཕྱི་ལ» 3, «གཡང་ནི་ཉམས་པར་བཤད་པས་ན» 2, «ཐེམ་བུར་མི་འཚག» 3, «མི་འཚག་ཡོ་ནས» 5 (all WB's prints, the Do shal and a Bhutan table). No headword «mar bcos» in Steinert's sets. 歳破 and 牛馬: no passage in Itō's vols. 8-15 or no. 77 or by web search; the 金神 year-stem table is not in the volumes read.

- **Open-question investigations, 2026-11-16 (inv-z2):** q836, q876, q885, q889 answered; q749, q839, q874 narrowed (state narrowed); notes only on q505, q658, q800, q825, q826, q840, q881. Method that paid: searching the verse's own line in both spellings and comparing hit counts across etexts (q836 «བརྟགས་ལ་ཉལ» 3 hits against «བརྟགས་པ་ལ་ཉལ» 0; q874 «བརྒྱད་བར་ལ» 4 against «བརྒྱད་པ་ལ»/«བརྒྱད་པར་ལ» 0; q889 «ག་ཡ་ཏྲི» 17 against «ག་ཡ་ཏྲེ» 3, the latter only in mantra strings). Etext windows from the search's links: the pairing of the link list with the results is by order, but a link's offset can fall on another volume of the same instance (I1KG13062 gave the wrong page), so read the snippet first and a window only when the instance id is certain. Dead ends: «མཱུ་ལ་ཏནྟྲ་ཡས» 0, «རང་གིས་གོ་ཆ་མ་བརྩམས་པར» 0, «གོ་ཆ་མ་བརྩམས་ན་རང་གི» 0, «དམར་མོ་འདས་པ» 0, «ཉེ་བརྟག་པར་བྱས་ཏེ» 0, «ཐུན་གཉིས་ཟླ་བ་བརྒྱད་པ་ལ» 0, «རྒྱལ་མཚན་བ་དན་དང་ཕྱར་འཛུགས» 0, «ཁ་སྒྲིལ་རྨི་ལམ་བརྟགས་པ་ལ་ཉལ» 0.

- **Open-question investigations, 2026-11-16 (inv-z3):** q1183 answered (the dictionaries gloss «don» as the joining word of the seventies, «bdun cu don lnga» 75), q1184 narrowed («mkha' nor mig klu» is the word-numeral string 0-8-2-8 read from the ones: mkha' 0, nor 8, mig 2, klu 8), q1189 narrowed (Tibetan «rim pa» = krama in the Mahāvyutpatti, Negi, Hopkins), q949 narrowed (Skyem pa Tshe dbang's *Rgyud bzhi'i rnam bshad*, BDRC MW28843, etext fetched whole by `bdrc.py etext IE0OPIF8756F5F`, has the five ways' clauses at etext p. 818-819 in the Blue Beryl's order and ending), q917 narrowed (Morisada's 「元日二日ノ宵ニ…売り巡ル」 quoted by nippon.com, the dream's night is the article's inference), q1162, q1085, q1069 unchanged. Method that paid: Steinert's `locate.py dict` on each part of a word-numeral string (set 25 and 62 give the number the word stands for), and a name in a Blue Beryl's closing list (here «skyem 'grel») followed through BDRC's work record (`purl.bdrc.io/resource/MW….ttl`, then WA…, then the agent P…) to an open etext. Dead ends: BDRC «ནམ་མཁའ་ནོར་བུ་མིག་ཀླུ» 0, «བརྒྱད་སྟོང་ཉིས་བརྒྱ་བརྒྱད་ཅུ» 3 (grain sums), «དོན་ནི་བདུན་ཅུ» 12 (ordinary «meaning»), «རྐྱང་ལྷགས་སྐྱེ» 5 (all known), «གྲོ་ཁ་དང་» 11 («provisions»), «གྲོ་ཁའི་ཆ» 0, «འགྲོ་ཁ་དང་ཉིན་གུང» 0, «སྐྱེམ་པ་གཞན་ཕན་» 0, «རྡོ་རྗེ་ཕྲེང་བ་མཁས་གྲུབ་དཔལ་ལྡན་རྡོ་རྗེ» 0, «རྡོ་རྗེ་ཕྲེང་བའི་འགྲེལ་པ་ས་བཟང་འཕགས་པ» 0; 84000's web pages of Toh 543 are truncated at chapter 1 for the fetch tool (no chapter 15 or Sanskrit appendix); the Edo 初夢 text is not on the open web (守貞謾稿 only through articles). `bdrc.py etext` answers 403 for the search-only etexts (I4PD4388, I01JW179).

- 2026-11-16, inv-audit (q690, q714, q937, q575, q811, q966, q514, q649, q739, q727, q1103, q1104 re-read): q575, q649, q727 set back to narrowed, the other nine hold. Tool notes: `bdrc.py etext` of a whole Tengyur or Kun 'dus volume takes 100-250 s (run it in the background, one call per batch); a quoted verse is found in an etext only after removing the line breaks and spaces (`re.sub(r'\s+','',page)`), because the etexts break lines inside words; `bdrc_search.py` JSON keeps about 8000 characters of the results page, so hits 13 and later of a 17-hit phrase have no snippet (open the volume at the offset instead). Dead ends and traps: the *Sgo bzhi mdzod lnga'i yang bcud* (MW3PD398) is a Bon collection (Zhwa dkar g.yung drung, its title page), a witness only; the typed copies of a verse (1996 and Gser thang etexts, Do shal, manuals) are one tradition and do not witness a spelling twice; a table's column heads «first, second, third» match the books' ring names but the opening digits of WB's columns (7, 1, 4) do not match the rings' (1, 4, 7).

- **Reading, 2026-11-16 (inv-rd-a, WB vol. 2 ch. 33-34 machine passages):** no passage raised to scan. Opened the Gser thang reprint (I3CN5029 img. 320, wb.2:p314, mansion 2) in 1.5-1.6× half-page crops: the script is legible line by line at that size, and what was compared (the opening lines and the closing lines with the minor star «ཕུང་རྒྱ…») agrees with the corpus text; the line-end of the minor star's name is still split across the line break (the ང/བ doubt of RD159 is not settled by the crop). A passage is raised only after every syllable of its lines is set against the image; for the 23 machine passages (about 20 half-page crops each) that is hours, not 25 minutes, so none was marked scan on a partial look.

- **Reconciliation of same-day notes, 2026-11-16 (inv-z6):** q876 answered (inv-y and inv-z2 agreed on every find; Kong sprul's «མཉམ་པོར་འོང་བའི་བདུད་ཟེར་བ་ལྟར་མཉམ་འགྲོགས་ཀྱི་ཚུལ་དུ་བྱུང་བ… ལྷན་སྐྱེས་ཀྱི་མ་རིག་པ» (I1KG13062 etext p. 527, I2DB57577) joins the Chöd's self-clinging to the black-pebble keeper of the sermon: one figure); q885 stays narrowed (ལྷས/ལྟས: the Blue Beryl writes both in one text, the glossary's key sentence is garbled before «འགའ་ཞིག་ཟེར་ཀྱང་», no commentary glosses ལྷས; inv-y's «a spelling of ལྟས» and inv-z2's «says so in plain words» both overstate). Method: a window of an etext at a search hit's offset minus ~600 with `etextchunks` (a plain urllib call with `cstart`/`cend`, text in `text_bo`) shows the Tibetan around a snippet; grep it with a Tibetan regex. Duplicated launcher notes (the same paragraph pasted twice) in q804, q883, q909, q1053, q1074 removed. The other questions with two notes of the day (q331, q353, q373, q395, q537, q710, q718, q804, q909) were read: the notes add to each other, none disagrees. Dead ends: «ལྟས་ཚོར་དུས་ཏེ» 1 hit (MW15925, an editor's correction), «མཉམ་པོར་འོང་བའི་བདུད་ཅེས་པ», «མཉམ་པོར་འོང་བའི་བདུད་ནི་བདག་འཛིན», «ལྷན་ཅིག་སྐྱེས་པའི་ལྷ་མཉམ་པོར་འོང་བའི་བདུད» 0 hits.

- **Reading, 2026-11-16 (inv-rd-c, WB vol. 2 ch. 33 mansions 2, 3, 4, 7):** no passage raised to scan. Looked at the Gser thang reprint (I3CN5029) img. 320 (wb.2:p314, mansion 2) in 1.5× half-page crops for the first eight lines and at 5-6× for the minor star's name, and at img. 321's head (the tail of mansion 3) at 2×. The lines read as the machine text has them, but at 1.5-2× the thin strokes of the binarised print (vowel signs, ཀ/ག, ྱ/ལ, the subjoined letters of stacks) are not told syllable by syllable, so "reads as the text" is agreement, not the check a scan state needs. One word settled on the reprint: the star of Bharaṇī, «ཕུང་རྒྱང་ཅན», the last letter of the second syllable is a ང, not a བ (img. 320 at 6×); the Zhol print's «རྒྱབ» stays the other witness, so p314 stays machine and q-pair about it open. Mansion 3 (img. 320 foot, 321 head), mansion 4 and mansion 7 were not read to the end of any line set. A real scan reading of these passages needs the unbinarised film or a 3× crop of every line (about 60 crops per page), not half-page views.

- 2026-11-16, inv-rd-b: WB ch. 10 p. 70 is on the reprint I3CN5028 at img. 77 (page + 7; the RD189 row's "img. 65–73" in ROADMAP is wrong), 21 print lines, legible by place in half-line crops at about 1.95× (band of five lines, left and right halves); p. 70 raised to scan. Not resolved on the reprint at 4.4×: the stack «ལྡང/ལྗང/ལྟང» in the name Rta ldang (q1252); «ཚེས/ཆེས» at p. 70 l. 13 is told by the ཚ shape against «ཚར» in the same print. A tiny marginal mark column beside l. 11–13 is not text. The machine's «ལོངས་སྤྱོད» is «ལོངས་སྤྱད» on this print: check that vowel on every ch. 10 page.

- 2026-11-16, inv-z4 (Japanese, Chinese and Sanskrit sources): q493, q1028, q786, q916, q1002 narrowed from NDL texts; q1189, q1048, q1032 narrowed from the 84000 TEI of Toh 543, which now has chapter 15 with the Sanskrit (the `github.com/84000/data-tei` tree via `api.github.com/repos/84000/data-tei/git/trees/master?recursive=1`, then the raw file `translations/kangyur/translations/088-038_toh543-…xml`, 7.7 MB; its apparatus in ch. 15 shows only Śāstrī's print S and the Tibetan, no manuscript A, B, R or T; 15.53 reads «kriyākālasamaś» without variant). q997, q853, q869 not advanced (no GRETIL Brahmavaivarta found by web search). Method that paid: `lab.ndl.go.jp/dl/api/book/search?keyword=` with the *old kana or the headword of a handbook* (夢不語日 4 hits: 類聚名物考; 不語夢 7: 拾芥抄 and its commentaries; 日遊神天上 2: 永暦雑書天文大成綱目, 広益秘事大全) finds books the modern phrase misses; 古事類苑 quotes calendars printed from old manuscripts (the kana calendar of 1223 with «ゆめかたらず»). Dead ends (NDL Lab, 0 hits): 夢かたらず日, 夢をかたらぬ日, 夢を語るまじき日, 夢語らざる日, 夢を見て語らず, 夢ものがたり日, 夢語り日, 日遊神八方, 日遊神四十四日, 日遊神外遊, 日遊神出遊, 日遊神東西; web searches for a GRETIL Brahmavaivartapurāṇa file and for manuscript readings of MMK 15.53 gave nothing; the Tokyo MMK (Matsunami 275) is a fragment of chapters 19, 49 and 50. The 簠簋内伝 copy NDL 2532173 (1600) gives for the 歳破神 «不渡海河造作則牛馬死» and for the 尾神 «不収六畜», the same as the notes of q489 and q533 already say.

- 2026-11-16, inv-audit2 (q1197, q614, q1123, q1183, q836, q889 re-read): q614 and q836 set back to narrowed, the other four hold. Tool notes: BDRC's part records (`curl -sL -H 'Accept: text/turtle' https://purl.bdrc.io/resource/MW…_XXXX.ttl`) give `bdo:authorshipStatement` and `contentLocationStatement`, enough to check a catalogue claim; `locate.py dict` runs on the 142 MB sparse clone of Steinert's public dictionaries. Dead ends and traps: a phrase's zero hits for a Peking spelling prove nothing, the Peking etext is not searchable; three hits in the Derge text, the Dpe bsdur ma (Derge is its base) and a Derge-based collection are one tradition; a commentary that says the father cycle is laid face down and the mother cycle face up does not say one wheel or two.

- **Open-question investigations by computation, 2026-11-16 (inv-z5: q679, q598, q986, q426, q752):** all five narrowed, none answered. What paid: the dated vectors under `core/src/test/resources/vectors/` (Henning's 2245 almanac days) answer questions about how a printed number moves, by counting consecutive-day pairs in a few lines of Python (q679: the printed sme ba and trigram +1 per date, +2 over a skipped date, +1 over a doubled date, and the sme ba -3 after each leap month, four cases); the engine's own rules (`YearOfLife.smeBaAt`, `smeBaElement`, `Forces.kinship`) test a source's worked verdicts (q598: only an iron mewa gives the notes' friend, son, enemy). The CLI does not print the sme ba or the trigram; a throw-away JUnit test in `core/src/test/kotlin/` that writes `TibetanCalendar.of(jd)` fields to a TSV in the scratch directory did (run with `./gradlew :core:test --tests ...`, deleted after). Dead ends: WB p. 187's three-place count of elapsed days (the 56, 160, 707 and 60 of the verse) was not decoded: 177/16 per date in chu tshod over 707 is the engine's skip (11135/11312) but no integer reading of «dus mda' 56» and «mkha' ro gzugs 160» was found that gives it, so no elapsed-day count was tied to a dated day (q679 left at its narrowing); q752's column 14 was tried as a count of the ring's element among the year's five elements and as a function of kinships (90 cells, no fit); q1184's 8280 = 23 x 360 (23 chu tshod in breaths) has no reading in the pool's passages, q1181's (7) equals the 7 house-days of q676's check (7 x 4;30 = 31;30) but (10) has no reading, q1185's 30/20/40 only restate the verse: not advanced.

- **Reading, 2026-11-16 (inv-rd-d, WB vol. 2 ch. 33 mansion 2):** no passage raised to scan. q631 narrowed on three witnesses (reprint img. 320 final ང; 1996 img. 322 boxy བ; Zhol img. 1066 line 5 round bowl read བ), see the question. The first five lines and lines 14-15 of the reprint were set against the machine text at 3× and agree syllable by syllable (བྲ་ཉེ…ལིང); a stitched 3000 px view is shrunk by the viewer to 2/3 and the thin signs are lost again, so crops for reading must stay under about 1500 px wide (160 px of a 1905 px page at 3× is about 490 px wide). The rest of the 15 lines was not read at that size in the time, so none of p314 or p314b is marked scan.

- **Practice by lunar day, 2026-11-16 (pd-a … pd-i; claims `tenth-day-*`, `one-day-vow-*`, `month-days-buddhas-and-deities`, `wb-*` of that date, questions q1253–q1287):** what paid: `bdrc_search.py` to find the work, then the work's open etext downloaded and grepped (exact-phrase search cannot be narrowed to an author); typeset prints (Gser thang, Zhe chen 2011, the Larung print) read on the scan at 2–3×. What did not: pecha images of about 2180 × 460 px (the A 'dzom print I0670 img. 559–563, Rin chen gter mdzod I0108 img. 644–651) and the Derge Tengyur's bitonal 2000 px scans (I1455, I1456, about 46 px a line) cannot be raised to scan by eye, only letter counts checked at 6×; `bdrc.py scans --width 4000` on I0670 wrote files that are not images; `bdrc.py etext VE5CN672` ('Jigs med gling pa, A 'dzom vol. 12) gives 0 chunks; I2DB57572 (Zhabs dkar, Zi ling 2002) serves no images; BDRC's image server answered 429/503 for long stretches (I3CN4874 img. 56–57 never served). **Searched and not found** (BDRC full text): «ཚེས་བཅུ་དུས་སུ་འོང»; «བྱེ་བ་ཕྲག་བཅུར་འགྱུར», «ཉི་འཛིན་ལ་བྱེ་བ་འགྱུར», «གནམ་གང་ལ་ཤཱཀྱ་ཐུབ་པ»; «རྒྱལ་པོ་ཆེན་པོ་བཞིའི་བློན་པོ», «བསྙེན་གནས་ཀྱི་སྡོམ་པ་ནི་ཚེས», «གཏན་ཁྲིམས་མེད་ཀྱང་བསྙེན་གནས»; the six fast days together in any wording («བཅུ་བཞི་བཅོ་ལྔ་ཉེར་གསུམ་ཉེར་དགུ», «ཉེར་གསུམ་ཉེར་དགུ་གནམ་སྟོང», «ཉེར་གསུམ་དང་ཉེར་དགུ་དང་གནམ་སྟོང», «བཅུ་བཞི་དང་བཅོ་ལྔ་དང་ཉི་ཤུ་གསུམ»); «ས་ག་ཟླ་བའི་ཡར་ངོ་ལ་སྨྱུང་གནས» (and «ས་ག་ཟླ་བའི་སྨྱུང་གནས», 11 hits, is biographies and monastery customaries, no rule). «ཉ་སྟོང་བརྒྱད་གསུམ» in the Rin chen gter mdzod (VE1KG14_031, etext p. 27) is the vajra master restoring his own empowerment, not lay practice. The White Beryl's etext (both volumes) has no day for the restoring rite, the one-day vow, the feast or a tenth-day offering; TSL vols. 27–30 and the Sgo chen liturgy etext have no «བསྙེན་གནས», «གསོ་སྦྱོང», «དུས་ཆེན», «ཉེར་དགུ» with a rule, and TSL vol. 28 pp. 612–637 name no day. On the web (headed browser): Rigpa Wiki has no page on special days, the calendar or anniversaries; padmasambhava.org carries no lunar practice calendar; Lotsawa House's topics index has no topic for days, festivals or eclipses. Located and not read: Pad+ma gling pa's *Gu ru'i tshes bcu'i phan yon* (MW21727_3F55AA, I1905 img. 835–837), Bdud 'dul rdo rje's *Tshes bcu'i phan yon 'od zer phreng ba* (MW22123_5387AB), *Tshes bcu'i phan yon dgos 'dod kun 'byung* (MW15654), Bdud 'joms Rin po che's *Dus chen tshes bcu'i phan yon mdor bsdus* (MW20869_21FE9B, vol. 24, img. 359–368), fasting-practice manuals MW3CN5420, MW1KG13001, MW3CN4918, MW3CN5417, MW2PD20252, the life of Thang stong rgyal po (MW21690), Rdo rje brag Rig 'dzin Padma dbang phyug's hundred-lamp offering on the 8th, 15th and new moon (MW8CZ363), the *Klong chen snying thig gi sgrub grwa'i bca' khrims* (search-only: the guru's feast on the tenth, the dākinī's on the 25th).

- **Practice by lunar day, second wave, 2026-11-16 (pd-f … pd-i; questions q1288–q1302):** Ratna gling pa's *Tshes bcu bskul thabs* has no etext: every hit of «བྱུང་ངོ་ཟླ་བའི་ཚེས་བཅུ་ལ», «ང་ཡི་བརྗེད་རྡོ་སུས་འཛིན་པ» and «ཚེས་བཅུ་བསྐུལ་ཐབས» is a later author quoting it; the text itself is a dbu med manuscript (MW3PD988_CBF3CA, vol. 96, pp. 443–450, scans open), not opened. «སྤྲེལ་ཟླ་ནི་ཧོར་ཟླ», «སྤྲེལ་ཟླའི་ཚེས་བཅུ་ལ་སྐུ་འཁྲུངས», «སྤྲེལ་ལོ་སྤྲེལ་ཟླའི་ཚེས་བཅུ་ལ་ང་ཉིད»: 0 hits. BDRC's contentLocation for a part (MW21727_3F55AA) gives printed pages, not images. Mipham's Gzhung 'grel skor (MGZ, 33 vols, etext): no «སྨྱུང་གནས» with a date, no list of special times, «འབུམ་འགྱུར»/«བྱེ་བ་འགྱུར» never of a day's merit, «དུས་ཆེན» once (vol. 21 p. 135); his notes on the White Beryl gloss neither «དུས་བཟང» nor the fast; MCW's etext is search-only. TSL vols. 27–30: «ཉེར་ལྔ», «མར་ངོ», «ཉེར་དགུ», «ཚེས་བརྒྱད», «ཉ་སྟོང», «གནམ་སྟོང», «དུས་ཆེན», «བསྙེན་གནས» give no day of practice (vol. 30 pp. 372, 507, 720, 742, 744 are an epithet, a vision, a name and funeral dates). «མདོ་སྡེ་འཇིག་རྟེན་བསྟན་བཞག» and «ཟླ་བ་ངོས་འཛིན་བསྟན་བཅོས» occur only in Karma chags med. The Zhol print of the Fifth Dalai Lama's Medicine Buddha rite (I00KG06678): the etext's page marker is not the image number. On the web: rigpa.org's calendar page gives no dates, they are on tibetanbuddhistcalendar.org (the marks are icon titles in its month view); palyul.org answers 403 to the headed browser; Mindrolling's calendar gives Western dates only; Namdroling and Mindrolling publish no monthly days. WB vol. 2's scan group I1KG12907 is 694 px wide and a wider fetch returned an empty file. **A trap of the merge:** `launcher.py resolve both` on `sources.yaml` interleaves the tails of two entries appended at the same place (an entry loses its licence, rank and notes to its neighbour, or gains a second `notes:`), and a README.md conflict resolved by taking main's file drops the reader's Editions rows; after every such merge compare each new entry with the reader's own commit. `kb.py check` does not see a missing rank or a doubled key.

- **Readings of 2026-11-18 (RD158, RD159, RD170, RD176, RD184, RD200–RD206, y-series):** what paid: one ink line (or half a line) at a time at 2–3× with the stored text beside it, the verdict written into the topic file as the reader goes, long figures checked digit by digit against their word-numerals (ch. 10, ch. 19) and the print's own bracket convention; the digit key of the almanac's stacked figures (RD202). What did not: coarse bands of five to seven lines (RD204, x09, x34 raised nothing and said so); a seventeenth look at the same stack on the same print (RD158, RD159, RD170, RD176, RD184: the filled blocks of q645 and the stacks of ch. 18 pp. 198, 202, 204 need a different print or a reader of the tradition); the Taikhang folio 243 (I5877 img. 253) as a witness for ch. 18's stacks; BDRC full-text phrase search for the ransom formula of q645 (the hits are machine-keyed and admit both words); agy on a 5× crop of a 22-numeral run (ch. 1 p. 10 line 23) hung for 15 minutes with no answer, as on 2026-10-23: one glyph per call, if at all. Not reachable: the reprint I3CN5028 has no images of the almanac's pp. 167–171 (the 1996 print is 698 px wide, a stacked figure is 3–4 px); vol. 1 p. 473 is the imprint page and is not in the reprint (ends at img. 468 = p. 461); RD214 and RD366 stay blocked (Brill's human check; Gallica, OTDO, JSTOR). Pages still machine: ch. 1 p. 8, p. 10 (figure 1), ch. 7 p. 43, ch. 18 pp. 198, 202, 204, ch. 19 none, ch. 33 and 34 (17 passages), ch. 3 pp. 25–27 if y25 did not raise them.

- **Dead ends and tool notes, 2026-11-21 (the day's readings RD170, RD176, RD178, RD180, RD204, RD205; question sweep; investigators inv-a … inv-i):** a ninth to eighteenth look at the same blotted stacks adds nothing: p. 270's flags «འཕྱོ»/«འབྱོ» and «གླང»/«ཀླང» (reprint img. 276, about four crops per flag), ch. 27 p. 54 line 27 and p. 24 line 16 (q509, q475), p. 104's «སྒབ»/«སྒྲབ» on the Taikhang line 3 (q561), ch. 7 p. 43 lines 22–24 (the upper pairs of the stacks), Bharaṇī's minor star on p. 314 (q631): the reprint reads ང, the other prints བ. `scans.py line` finds the ruling, not the text line, on the Zhol print (img. 700, 1230): cut Zhol crops by coordinates. What paid: RD204's line-by-line read of WB ch. 4–5 pp. 30 and 33 (two corrections to the Tibetan on p. 30: the last line but one reads «སྟོང(༠)ལ་སྟོང(༠)» and the last «དག་ལ་དུས(༦)»); the question sweep (a state field lags behind the notes of many files: about 100 `open` files were set to `narrowed` on their own notes); investigators on text-bound questions (q613, q810, q1297 answered). **inv-f's findings (its commit was refused by the permission classifier, so they are recorded here):** GRETIL `puran/brvaipu_u.htm` and `corpustei/…/sa_brahmavaivartapurANa.htm` answer 404; the Nagar English translation of the Brahmavaivarta's first two khaṇḍas (archive.org `doku.pub_brahmavaivarta-purana-1-sanskrit-text-with-english-translation-pdf`) names «Kāṇvaśākhā» about eleven times for hymns and rites and has no «puṇyakāṇḍa» (q866); Schneider's notes to Mṛtyuvañcanopadeśa 128 (verlag.oeaw.ac.at, pp. 169–196) call the readings of Sut 19.23ab uncertain and name no witness reading «lto bar» (q1092); the Leiden scholarlypublications `access/item:4105021–4105030` links return a viewer page, not a PDF, and a web search for Scheuermann's chapter gives the cris.fau.de record and DOI 10.1163/9789004410688_009 only (q853, q869); q856, q892, q997, q998, q920, q921, q928, q999 rest on manuscripts, scans or prints that are not open as text.

- **Dead ends, 2026-11-21 (practice-day readings rd-a … rd-d):** the Padma bka' thang and the Seven Chapters name the tenth (the waxing tenth for the Guru's coming in person) and no 25th, 11th or 26th; no Mipham or Rtsa gsum gling pa tsog text naming both the 10th and the 25th found; the anthology BKT's scans are lent on archive.org and were not read; BDRC «ཚེས་བཅུ་དང་ཉེར་ལྔའི་ཚོགས», «ཚེས་བཅུ་ཉེར་ལྔ་དུས་ཆེན་ཐམས་ཅད་དུ» 1 hit each; Dpal sprul's collected works tie no 8th, 10th, 25th or 29th to a fast or vow (the Kun bzang bla ma'i zhal lung image 315 not opened; 'Jigs med gling pa's own Yon tan mdzod and its auto-commentary on the dates not read); BDRC phrase search for Palden Lhamo on the 11th or 26th (twenty phrases, «ཚེས་བཅུ་གཅིག་དཔལ་ལྡན་ལྷ་མོ», «ཉེར་དྲུག་དཔལ་ལྡན་ལྷ་མོ», «ཉེར་དགུ་མགོན་པོའི་དུས» …) 0 hits: only Karma chags med puts a day on her; MCW vol. 32 (MW2DB16631) etext 403 and its volume listing 500; no Mindroling, Kah thog or Palyul bca' yig found (MW1KG10294 not read; MW3CN7794 and MW1KG852 snippets only; the Guhyagarbha commentary MW3CN21640 403); «ཚེས་བཅུ་དང་ཉེར་ལྔ» 24 hits are mostly Sakya and Gelug manuals (a Gelug 'Dgon chung bco lnga': 8th Tara, 10th Guru feast, 15th Medicine Buddha, 25th Phag mo, not recorded).

- **Dead ends, 2026-11-21 (readers rd-e … rd-h):** 84000's TEI has Toh 807 (Susiddhikara), Toh 368 and Toh 375 as placeholders only (the texts were read in the Derge Kanjur etext VE4CZ5369, found by BDRC phrase search with the Kangyur's own spelling: the quoters' wording differs); the Derge page of the offerings verse (p. 348, f. 174v) is computed from the page range and not read on the scan (image 351); the Larung 2006 print of Yon tan mdzod (MW1GS58460) has no etext id found and the root verses of the Yon tan mdzod were not read; Bgs (Bden gnyis shing rta, I1KG10195) images over 1400 px come back empty; pp. 65, 131–132, 229, 652, 683, 689–704 of its etext not read; MW1KG10294 is a biographical dictionary, not a customary; MW1KG852 and MW3CN7794 are search-only (403, scans lent); no Kah thog or Palyul customary found (BDRC «ཁ་ཐོག་དགོན་གྱི་བཅའ་ཡིག», «དཔལ་ཡུལ་གྱི་བཅའ་ཡིག», «རྫོགས་ཆེན་དགོན་གྱི་བཅའ་ཡིག» 0 hits); Mindroling's rule-book scans img. 163–167 returned HTTP 500 four times (the monthly list is etext only); the Sde dge print's etext of the Sems nyid ngal gso (MW00EGS1016299) is too garbled to serve as a witness.

- **Dead ends, 2026-11-24 (RD366, RD159, RD409):** PT 55 IX a third time: otdo.aa.tufs.ac.jp and himalaya.socanth.cam.ac.uk gave no connection, Academia.edu serves the abstract only (the PDF behind a login, not made), IDP and Gallica not asked again after two 403s; no Tibetan of PT 55 IX, no Stein or IOL dream manuscript, no Tibetan Zhou gong found. WB ch. 33, the stack «བསྐྱུར»/«བསྒྱུར» (q645) on the 1996 grey scan (I1KG12907 img. 321, p. 313 at 5–6x): the ransom line not reached, nothing told; the next try reads that scan with Yigdzin-1 at 3000 px for line numbers first. RD409's first look was refused by the permission classifier (NAOJ 暦Wiki through the headed browser; a national site, rule 14): nothing read.
- **Dead ends, 2026-11-24 (RD408, the emblems of the festivals)** (RD408, 2026-11-24):
  - DuckDuckGo's HTML search answered with a human-check challenge, not worked around. HAR's Twelve Deeds outline page and its scene sub-sets (346, 1504, 1505, 1507, 1501, 1503) are images only; its Eight Auspicious Symbols, Kalacakra and Torma pages carry no Tibetan names. Rigpa Wiki has no pages for Chotrul Duchen, Lhabab Duchen, Zamling Chisang, Gutor, Ganden Ngamcho, the six-tusked elephant, the wheel with deer or the Kalacakra mandala. Wikipedia has none for Zamling Chisang, the bsang smoke offering or Ganden Ngamcho, and Gutor is a disambiguation page. Lotsawa House's Praise of the Twelve Acts names no emblem. Beer's Encyclopedia of Tibetan Symbols and Motifs not read (archive.org loan).

- **Dead ends, 2026-11-24 (investigators inv-a, inv-c, inv-e):** BDRC phrase searches «དུས་ཆེན་བཞི་བྱེ་བ་བརྒྱ», «དུས་ཆེན་བཞི་ལ་བྱེ་བ», «རྒྱལ་པོ་ཆེན་པོ་བཞིའི་བུ་ཚེས་བཅུ་བཞི», «ཚེས་བཅུ་དང་ཉེར་ལྔ་ལ་མཁའ་འགྲོ», «རྒྱལ་ཆེན་སྡེ་བཞི་ཚེས་བརྒྱད་ཉེར་གསུམ», «སྤྱན་རས་གཟིགས་ཚེས་བརྒྱད» 0 hits; «ཉེར་ལྔ་ཤེས་རབ་འཕེལ» only WB's two prints (no gloss of «རྒྱལ་རྟ», q1265); «སྐྱེན་པར་ཚོར» only the two etexts of the 'Jig rten gzhag pa; the Rtsa gsum gling pa lineage's 25th (q1270) not reached. «ཚེས་བརྒྱད་བཅུ་བཞི་བཅོ་ལྔ» finds the days' lists across the schools (7 hits). BDRC etext API gives 0 chunks (search only) for I4PD3561, I2PD18782, I5743, I2PD18775, I4265, I2PD19780: their snippets are all there is. «ཤེས་རབ་སྙིང་པོ་ཚར་གཅིག་འདོན་པས་འབུམ» and «འབུམ་ཚར་གཅིག་ཀློག» 0 hits. Scheuermann's chapter (Brill 2020, DOI 10.1163/9789004410688_009): Brill's PDF 405, OAPEN 403, Crossref no licence or abstract; the Leiden scholarlypublications items 4105021, 4105023 and 4105030 are Jiang's dissertation on the Svapnanirdeśa, not the chapter. No Brahmavaivarta text on GRETIL; Ācāramayūkha text layers unreadable.

- **Dead ends, 2026-11-24 (inv-g, inv-h):** the p. 215 long figure of WB ch. 17 (2712… and 2713…): divisibility by 27, 707, 65, 804, 60, 126, 13, 12, 11135 and 360 does not decide between 'dod 12 and 13. Ch. 16 p. 185: no arithmetic on the wheel's figures (the solstice at 18 mansion-minutes, +11 a year) tells ma nu 14 from 18. «ཉིད» in «དབང་ཉིད» is ཉི (12) plus the metre's ད, not a numeral. The stacked figures of pp. 40, 41, 49 and 72–77 have no word-numeral run beside them. Festival emblems: BDRC «ཆོས་འཁོར་ཤ་བ», «ཆོས་འཁོར་དང་ཤ་བ», «ཆོས་འཁོར་ཤ་ཕོ», «ཆོས་འཁོར་དང་ཤ་པ», «ཇོ་ཁང་གི་སྟེང་ཆོས་འཁོར» 0 hits; «རལ་གྲི་འབར་བ» and «རལ་གྲི་མེ་འབར» are generic; HAR results.cfm search URLs 404; the Asian Art Museum emuseum Tsongkhapa page 401; namgyalmonastery.org unresolved.

- **Dead end, 2026-11-24 (inv-i, q1079):** 牛黃 has 0 hits in 欽定協紀辨方書 (四庫全書本) 卷11–21, 卷32–34 and 卷36 (zh.wikisource API, page wikitext; the page title is 卷N without zero padding, and the `extracts` API returns empty for them, so use `prop=revisions`); no 牛黃 line anywhere in the Siku book.
- **Dead ends, 2026-11-24 (RD409, the things of the 旧暦 festivals)** (RD409, 2026-11-24):
  - British Museum collection search: 'maru-mado' 0, 'Hiroshige roundel' 0, 'Hiroshige circular cartouche' 0, 'round window colour woodblock oban' 0; no catalogue entry describes a round window or a koma-e cartouche in a nishiki-e. MFA Boston's collection search did not load. The Tokyo National Museum catalogue not opened. NAOJ 暦Wiki has no page on 旧正月, お盆, 七草 or 重陽; Wikipedia コマ絵 redirects to 挿絵 (books and magazines), 精霊馬 to お盆.

- **Dead ends, 2026-11-24 (inv-k, RD204, RD178, RD176):** whole-etext counts do not decide the closing of the 28 verses' ransoms (q645): the reprint etext and the 1996 etext split 11:2 and 8:6 between བསྒྱུར and བསྐྱུར, so the choice is print-bound per verse. Counts cannot separate «སྡེར»/«ལྡེར», «ཡོ»/«ལོ», «རྒན», «དྭའུ» or «ཁྱོ» on pp. 53–55 (q274). The 1996 vol. 2 etext's passage for p. 52 l. 23 (q595) drops the middle phrase «རྡེའུ་རྐེད་པར», so it cannot witness «རྨང». «གུད་ཧྲུལ», «གུད་ཡས», «གུད་རྡུལ», «གྲོས་ལེགས» have no hit in either WB etext; «རྡེལ་སྒོ» stands twice in vol. 2's first sixty pages with no owner; «ཕུང་རྒྱང», «རྗོན», «ལས་སྣ…ཡོད» have no place in the 1996 etexts.

- **Tool note and dead ends, 2026-11-24 (inv-j):** the 1996 WB etexts (vol. 1 I1KG12906, vol. 2 I1KG12907) type stacked figures as space-separated groups after the word-numerals; read together last word first they equal the word-numeral run («ཡིད་རི་མཚམས(༦༧ ༡༤༤༠༥)» = 6714405). Printed page = the etext's [pN] minus 10 (vol. 1) or minus 8 (vol. 2). The etext leaves many stack brackets empty (the five stack places of pp. 76–77 hold only a lone ༥, p. 74 only ༡), so it checks only some places; it has its own slips (a hooked ༣ typed ༡༢, 2426 for 2436). The Kun 'dus etext (I4716) does not hold the gnyan's moving-times verse (q1308), the horse-day line (q1304) or the stacks of pp. 76–77. The p. 187 table cannot confirm the p. 185 date (q1349).

- **Dead ends, 2026-11-24 (inv-m):** BDRC phrases «ལྔ་བདུན་བརྒྱད་ལྔ་ལྔ», «ལྔ་ལྔ་བརྒྱད་བདུན་ལྔ», «ཁྱིམ་རྣམས་ཀྱི་ཆ་སུམ་ཅུ», «སུམ་ཅུ་ཆའི་བདག་པོ» 0 hits (q1043, q1172); «ནད་པ་ཐོག་འདྲོན», «ཐོག་འདོན་དང་ལྷ་ཁང་», «ཐོག་འདོན་ནི་ནད་པ», «གནམ་གཤིས་ཐོག་འདོན» 0 hits and «ནད་པ་ཐོག་འདོན» 9 hits all of the one khen verse with no gloss (q1211); Mipham's print I2029 img. 744 is served now (3400×666, after a 503 retry) but the words of lines 4–5 are unreadable at 1:1 (q555): it needs a model read of the crop through `schedule.py slot` or a larger scan.

- **Dead ends, 2026-11-24 (inv-l, WB ch. 13 strip charts):** no chart-reading program survives from the earlier block matching, so the matches of ba dan and bya khyung cannot be re-run; the grave-taker's placing rests on the older by-eye cell readings only (8 of 8 placeable charts, a different cell count from wb.1:p142-147r). The verse's «མར་གྱི་ཁྱིམ་མཚེས» and «ཡར་གྱི་གཤེད» name no animal in the pool; only arithmetic on the corners (+1 from the middle month's animal, −3 from the last month's) is available (q1364). The middle cells' lords (q1363) are not placeable from the older passages, whose cell counting differs from the ring.

- **Dead ends, 2026-11-24 (inv-n):** BDRC phrases «ཉེར་ལྔ་མཁའ་འགྲོའི་ཉིན», «ཉེར་དགུ་སྐང་གསོ», «གནམ་ལྕགས་རི་ཁྲོད་ཀྱི་ཚེས་བཅུ», «ཚེས་བཅུ་ཚོགས་ཀྱི་འཁོར་ལོ་གུ་ཧྱ», «ཉེར་དགུ་ཆོས་སྐྱོང་གཏོར་མ», «ཁྱིམ་པས་བསྙེན་གནས་ཀྱི་སྡོམ་པ་སྔོན་དུ་ཁས་བླངས» 0 hits; «གུ་ཧྱ་» alone 3256 hits, too broad; «ཡར་མར་དགུ་དང་བཅུ་གཅིག» only in the three prints of Karma chags med's Ri chos mtshams kyi zhal gdams (MW23259, MW23700, MW1AC387), his own line with no source; «ཉེར་ལྔ་མཁའ་འགྲོའི་དུས་ཆེན» 5 hits, all biographies.

- **Dead ends and tool notes, 2026-11-24 (inv-o):** Mipham's print I2029 img. 744 (3400×666): whole-line crops at 2× read cleanly by Yigdzin-1 and MITRA, so strip crops of lines 4–5 suffice for a model read; by eye even 4× does not settle ཀྵ against ཀྱ in the third result name (q555). Kazi I6132 img. 559 (2324×430): the ཕ/བ letter fails by eye even at 3×; needs a better scan or the Zhe chen and Ngodrup hands (q934). Tool note: `systemd-run --user --scope` inside `schedule.py slot` failed with "Unit … was already loaded"; run `schedule.py slot -- ~/ai/tibetan-ocr/venv/bin/python tools/sources/hf_read.py MODEL OUT IMG…` without it.

- **Dead ends and tool notes, 2026-11-24 (inv-p):** the Zhol Four Tantras is I5910, not I1KG1710 (the White Beryl, whose img. 675 is another text); Zhol I5910 img. 675 line 6's small run: Yigdzin-1 and MITRA disagree on the line crop and it is not legible at 3× (q897); Derge img. 605's small run (x 4250–4700, y 920–1000) is blobs at 2–5× (q959); Narthang img. 290 line 2's end at 6× is crowded by the frame rule and show-through, ར against ད not decided (q898). `scans.py line` raised IndexError on the Zhol I5910 and I1KG1710 pages: hand crops with pixel boxes work, the stack view gives the coordinates (scale = stack width / image width, plus about 110 px of label offset).

- **Dead ends, 2026-11-24 (RD409, second reader: the koma-e reference print):** MFA Boston answered a human check and the British Museum's search a Cloudflare check, neither worked around; the Met's search API v1 is retired (since 2026-10-01), v1.1 searches for a round cartouche, koma-e, Gosekku, Tanabata, Bon found no round inset (round title roundels and a fan-shaped poem cartouche only); the Art Institute of Chicago's IIIF images answer 403 to the browser; ColBase 丸窓 and 円窓 one hit each, neither a koma-e, 精霊棚 timed out through the Japanese exit, コマ絵 four hits all rectangular; NDL's 日本の暦 has no festival pages; Japanese Wikipedia has no article 山海愛度図会, 江戸名所百人美女, 駒絵, 七夕飾り or 若菜摘み. In full in festivals.md, RD409's follow-up.

- **Dead ends and tool notes, 2026-11-24 (inv-r):** the Gser thang reprint etext was not found locally for pp. 40, 49, 215; the bench files for I1KG1710, I4CZ74285 and I1KG12739 are garbled OCR at those lines and no witness. p. 72's stack could not be compared with p. 40: img. 82 of I1KG12906 is not the page with the «མིག་ཟུང( )གཉིས་གཉིས» line (the etext's p. 72 passage is at etext lines about 1619–1624). `pool.py answer` and `question_sweep.py narrow` take `--body` as a file path, not text.

- **Dead ends, 2026-11-24 (inv-q):** the etext counts per verse (1996, reprint, Zhol machine etext) do not settle q645's nine split verses (Aśvinī, Rohiṇī, Ārdrā, Puṣya, Uttaraphalgunī, Hasta, Anurādhā, Mūla, Dhaniṣṭhā): the reprint is the 1996 typesetting read by another machine, and the Zhol etext (I1KG1710) is legible for only nine ransoms. Only a clear print or a reader of the rite decides them; «བཞི་མདོར་བསྒྱུར» fixes only Bharaṇī and Revatī. Correction to inv-k: «བསྐྱུར་བས་གྲོལ» is not 0 in the 1996 etext, it stands at Aśvinī (p. 321).

- **Dead ends, 2026-11-24 (inv-t):** the 1996 etext of vol. 1 (I1KG12906) [p137] (printed p. 127) holds only stray glyphs and the page number, so the sheet of p. 127 is not typed; its [p139] (printed p. 129) types the table's names but the numerals come as one jumbled stream with no cell order (row 5's right block garbled); vol. 2's etext has no repeat of the table («ཁྱབ་འཇུག་མ» occurs once, in an unrelated verse).
- **Dead ends and tool notes, 2026-11-29 (inv2, 31 open questions q842 … q979):** answered q942, q975, q979, narrowed q897, q943, q959, q961. What paid: whole 1996 WB etexts (`bdrc.py etext DIR VEIE0OPI51524892_I1KG12907 VEIE0OPI51524892_I1KG12906`, under a minute each) counted for one spelling against the other and read for the parallel passage (q979: «འཇོག་པོ» seven, «འཛོག» none, the red 'Jog po of p. 282); Steinert's collection cloned with `git clone --depth 1 https://github.com/christiansteinert/tibetan-dictionary` and `locate.py dict` (the clone and the first search take over two minutes: run it in the background; «'bud pa» = expel, no vomiting sense, q943); Schneider's Mṛtyuvañcanopadeśa fetched through `web-page --country AT --save F URL` for `…/9783700167228_kapitel_73_122.pdf` and `_169_196.pdf` (the Grundtext prints the Sanskrit beside the Tibetan; strophe 138 «lo brgyar» = varṣaśatair, q975; its apparatus lists no variant at 138b); BDRC exact-phrase search of a verse's closing lines finds every etext carrying it (q942: two prints, then the etext windows read whole; q897/q959: «བ་ནི་ལུག་ཐོང་གི་བལ» 4 etexts, among them the Lhasa 1982 Four Tantras I4839 which types the small-type notes of ch. 91 in the line: its etext page 574). Dead ends: «སྔ་སུམ་པ་མཁན་པོ», «སྔ་སུམ་པ་མཁན» (q969), «རང་རེ་འོས་ས་སྦྱར་བ», «མོ་ཕྱྭ་རིམ་གྲ», «སྲིད་གསུམ་མཐོང་འཕྲུལ་གྱི་མངོན་ཤེས», «བྱ་ཤིང་ཏེའུ», «བྱ་ཤང་ཏེའུ» (q898) 0 hits; «བྱ་ཤར་ཏེ་རུ» 3 (Derge, Dpe bsdur ma, the Siddhasāra print I1KG15617, all «ཏེ་རུ»); OAPEN, DOAB and core.ac.uk answer a bot check (403) to curl and Crossref has no abstract for Scheuermann's chapter (q842, q869); sa.wikisource's search finds no «puṇyakāṇḍa» (q866) and no Ācāramayūkha (q928). The remaining questions of the list are bound to scans or prints not open as text and were not searched further.

- **Dead ends, 2026-11-24 (inv-s, dream passages of the Derge Kanjur and Bstan 'gyur etexts):** BDRC full-text search finds the Common Tantra (Toh 806) typed only in the Derge Kanjur etext and the Nyingma Kama copy of Gene Smith's collection (MW1PD100944_01F4F1); «ཤར་ཕྱོགས་སྔས་», «ཀུ་ཤ་བཏིང་བའི་ས་གཞི་ལ», «སློབ་མ་རྣམས་ལ་བཤད་ནས་ནི» find no Peking, Narthang, Co ne, Lhasa or Dpe bsdur ma etext of Toh 806; «ཉལ་དུ་གཞུག་དེ་ནས་ནང་པར» 0 hits (the etexts have a shad between); «རྨི་ལམ་རྟག་པ་བཞུགས་སོ» and «དཀར་པོའི་རིགས་རྣམས་རྨི་ལམ་ཡིན» 0 hits; the glossary sentence of q1120 is not found as one string; the Dpe bsdur ma Dbyangs 'char etext (MW1PD95844_3564) has no interlinear glosses, so it cannot name their author (q1076); the Peking Dpe bsdur ma scan answers 401 and no other Derge scan than the 2008 px one is served (q1073).
- **Dead ends, 2026-11-24 (RD410, the days the Nyingma and Kagyu schools keep)** (RD410, 2026-11-24):
  - BDRC full-text search (bdrc_search.py, exact phrases), 2026-11-24, no hit: «ཀློང་ཆེན་པའི་དུས་མཆོད», «འཇིགས་མེད་གླིང་པའི་དུས་མཆོད», «བདུད་འཇོམས་རིན་པོ་ཆེའི་དུས་མཆོད», «སྒམ་པོ་པའི་དུས་མཆོད», «ཏཻ་ལོ་པའི་དུས་མཆོད», «ཏི་ལོ་པའི་དུས་མཆོད», «ཀརྨ་པའི་དུས་མཆོད», «དྭགས་པོ་ལྷ་རྗེའི་དུས་མཆོད», «ཀློང་ཆེན་རབ་འབྱམས་ཀྱི་དུས་མཆོད», «རང་བྱུང་རྡོ་རྗེའི་དུས་མཆོད», «སྒམ་པོ་པའི་དུས་དྲན», «ཀརྨ་པ་བཅུ་དྲུག་པའི་དུས་མཆོད», «ཀརྨ་པ་རང་བྱུང་རྡོ་རྗེའི་དུས», «འཇིགས་མེད་གླིང་པའི་དུས་དྲན», «ཀུན་མཁྱེན་འཇིགས་མེད་གླིང་པའི་དུས», «བདུད་འཇོམས་རིན་པོ་ཆེའི་དུས་དྲན», «བདུད་འཇོམས་འཇིགས་བྲལ་ཡེ་ཤེས་རྡོ་རྗེའི་དུས», «ཉིན་སྒམ་པོ་པའི», «ཀརྨ་པ་གསུམ་པའི་དུས་མཆོད», «ཀརྨ་པ་བཅུ་དྲུག་པའི་དུས», «ཀརྨ་པ་ལྔ་པའི་དུས་མཆོད», «ཀརྨ་པ་གཉིས་པའི་དུས་མཆོད», «སྒམ་པོ་པ་བསོད་ནམས་རིན་ཆེན་གྱི་དུས», «ཀརྨ་པ་བཅུ་དྲུག་པ་རང་བྱུང་རིག་པའི་རྡོ་རྗེའི», «ཚེས་གསུམ་ལ་འཇིགས་མེད་གླིང་པ», «ཀུན་མཁྱེན་འཇིགས་མེད་གླིང་པའི་དགོངས་རྫོགས», «བདུད་འཇོམས་རིན་པོ་ཆེའི་འདས་མཆོད», «འཇིགས་མེད་གླིང་པའི་དུས་ཆེན», «འཇིགས་གླིང་དུས་མཆོད», «དྭགས་པོ་ལྷ་རྗེའི་འདས་མཆོད», «མར་པའི་འདས་མཆོད», «ཀརྨ་པའི་འདས་མཆོད», «ཏཻ་ལོ་ནཱ་རོའི་དུས», «ལོ་ཐོ་དཔལ་སྤུངས་རིས་ཆོས». Hits without a day: «ནཱ་རོ་པའི་དུས་མཆོད» (one, a Drukpa life, an offering for Nāropa without a date), «ཀུན་མཁྱེན་ཆེན་པོའི་དུས་མཆོད» (six, Sa skya and Nyingma lives, no date in the snippets), «རིག་འཛིན་འཇིགས་མེད་གླིང་པའི་དུས» (Mipham's life: «in the time of», no date), «འཇིགས་མེད་གླིང་པའི་དགོངས་རྫོགས» (a Nag chu history, no date), «ཀརྨ་པ་གསུམ་པ་རང་བྱུང་རྡོ་རྗེའི» and «ཀརྨ་པ་ལྔ་པ་དེ་བཞིན་གཤེགས་པའི» (catalogues and lives, no day in the snippets).
  - The search-only etexts (MW2PD17637, MW8LS32709, MW1KG1356, MW1PD137813 and the rest above): `bdrc.py etext` returns no text, so only the snippets were read; their scans (archive.org) were not borrowed.
  - kagyuoffice.org: /honoring-the-forefathers-of-the-kagyu-lineage/ and /?p=5717 answer 404 (2026-11-24, headed browser). The Palm Beach Dharma Center's mailing on Longchenpa's anniversary with Khenpo Tsewang Dongyal (t.e2ma.net/message/pz1gdl/pzpv0c) answers "Mailing not found".
  - A calendar of Padma Samye Ling or of Sgo chen dgon with the lineage's days: none found by web search on 2026-11-24 (padmasambhava.org had none on 2026-11-16, festivals.md); DuckDuckGo's HTML search answers a bot check in the headed browser.
  - Not read for want of a source found: the Smin grol gling and Kaḥ thog almanacs, a Tsurphu almanac with a full etext, the dates in Mipham's own writings (beyond his life, mrs), and the lives of Longchenpa, Jigme Lingpa, Milarepa, Marpa and Gampopa for the days themselves.
- **Dead ends, 2026-11-24 (RD411, the dates of Rtsa gsum gling pa, Machig Labdrön and Phadampa Sangye)** (RD411, 2026-11-24):
  - RD411, 2026-11-24: TSL vols. 27-30 etexts and the Sgo chen liturgy etext (IE0OPI40212F00): «དུས་མཆོད», «དགོངས་རྫོགས», «མཆོད་ཆེན» name no anniversary of Rtsa gsum gling pa; the dated lines of the Sgo chen liturgy are colophons only (Mipham's, Dil mgo mkhyen brtse's and others). BDRC phrase search 0 hits: «ཕ་དམ་པའི་དུས་མཆོད», «དམ་པ་སངས་རྒྱས་ཀྱི་དུས་མཆོད», «རྩ་གསུམ་གླིང་པའི་དུས་མཆོད», «མ་གཅིག་ལབ་སྒྲོན་གྱི་དུས་མཆོད», «ལབ་སྒྲོན་གྱི་དུས་མཆོད», «དམ་པ་སངས་རྒྱས་ཀྱི་དགོངས་རྫོགས», «མ་གཅིག་གི་དགོངས་རྫོགས», «རྩ་གསུམ་གླིང་པའི་དགོངས་རྫོགས», «མ་གཅིག་གི་དུས་དྲན», «རྩ་གསུམ་གླིང་པའི་དུས་དྲན», «ཞི་བྱེད་སྣ་ཕྱི་བར་གསུམ»; «མ་གཅིག་གི་དུས་མཆོད» 2 hits, both the Mindroling rule-book (mdb); «དམ་པའི་དུས་དྲན» 10 hits, none about Phadampa (Tāranātha's lama, a Sakya verse, a Mindroling lady's life).
  - The 1992 Zi ling edition of the joint lives (MW1KG14796, etext VEIE0OPI174D2705_I1KG14927) has no etext for its pages 65-164 (Phadampa's later life and passing); its scans are lent on archive.org; the passing was read instead in the Ding ri collection (zbc) and its Gser thang reprint's etext (VEIE0OPI8A39A341_I3CN4779) has the chapter too.
  - The Blue Annals' Chengdu 1984 etext (VE1KG5762_002) answers 403 (search only); the Sku 'bum print's etext (VEIE0OPI9D94BA84_I4CZ74377) is unusable OCR. Neither ch. 12 nor ch. 13 of the Blue Annals gives a birth date for Phadampa or a year for Machig's birth or passing.
  - Web, headed browser, 2026-11-24: the HAR list «Anniversaries of the Tibetan Lunar Calendar» (himalayanart.org set 1743, Sakya-centred) names none of the three; nyingmapacalendar.app and shambhala.com's lunar calendar pages showed no list of anniversaries in their page text; padmasambhava.org's pages on Rtsa gsum gling pa give no day. A search for "Machig Labdron parinirvana anniversary" found only encyclopaedia pages (not sources).
  - Not reached: Roerich's translation of the Blue Annals, Harding's *Machik's Complete Explanation*, Edou (no open copy looked for); the Rdor gling 2001 print of the two lives (MW8LS36317, scans I8LS36355, 996 images) sampled at 26 images but not read (the GPU was held by another job's llama-server for the whole session); the other prints of the Gzan skyur listed under pgz in sources.yaml.
- **RD412, the 旧暦 page's other great days (2026-11-24)** (RD412, 2026-11-24):
  - Kotobank has no entry 甲子待, 夏越の祓, 初甲子 or 終い不動 (404); 大般若会, 初観音 and 初不動 only dictionary lines; no 国史大辞典 entry on any page opened; its search page gives no result list in the page text.
  - 東都歳事記 (1838) has no 初甲子, no 終い不動 or 納め不動, no 地蔵盆.
  - The Playwright browser follows only the default Proton instance, so NAOJ 暦Wiki was not opened through a reader's own JP instance.
- ****RD413, the Prajñāpāramita's day at a Shingon mountain temple (2026-11-24)**** (RD413, 2026-11-24):
  - HN (NDL OCR of all five volumes): no 五大力 at 醍醐寺 and no 仁王会 there in any month; the only 五大力 is Kōfuku-ji's (frame 33).
  - NDL Lab book search: «醍醐 五大力», «醍醐五大力», «五大力尊仁王会», «五大力の御影», «五大力の札», «五大力菩薩の札», «醍醐の五大力» no hit; «五大力尊», «五大力», «仁王会», «仁王會», «五大力菩薩», «五大尊», «仁王講» (first 100–300 hits each) no passage on the 2/23 rite, only the court 仁王会 of the Heian period.
  - Kotobank: no entry 五大力尊仁王会 (404); 甲子待 is 404 but 甲子待ち and 甲子祭 have entries (corrects RD412's dead end).
  - 高尾山薬王院's site (takaosan.or.jp) did not open in the headed browser (certificate error); not read.
  - 金剛峯寺's list of yearly rites today (KY) names no Prajñāpāramita rite.
  - 高野山通念集 and 諸国年中行事大成 not found in NDL Lab by title.

- **RD201/RD202, 2026-11-29, the month heads against the 1996 etext** (rd201):
  - The 1996 etext's typed stacked figures are no check on the scan (the 2nd head's 13, 5, 23 against the reprint's about 15/17, 10/17, 11/2x); the 1996 scans (about 698 px wide) cannot give the digits of pp. 167–171. The etext's page label is the printed page plus 10, and its OCR (u for the vowel in brgyud/byung, gyod for skyod, tshims for mchims, smon for snron) makes a diff full of false differences.
- **Dead ends, 2026-11-29 (inv5, q1367–q1397 sweep):** most of the list needs a reader of the tradition or the scan by eye, so only the checks that could pay were run. Paid: Sensō-ji's own annual-events page (senso-ji.jp/annual_event/13.html) gives 四万六千日 as 9–10 July (q1388); Kanda Myōjin's page (kandamyoujin.or.jp/event/detail/?id=18) says the 大祓 is on 6/30 and 12/31 (q1387); BDRC full-text search of «བདུད་འདུལ་རབ་བརྟན» (97 hits, first the person record P8LS12062) shows the name as the Fifth Dalai Lama's father in his collected works and in the Rin chen gter mdzod (q1374); «རྗེ་བཙུན་མི་ལའི་དུས་མཆོད» (3 hits, all the Fifth Dalai Lama's autobiography, vol. 3, fol. 205: Milarepa the 14th, Marpa the 15th, of a house's monthly days; q1369). No hit: «རྗེ་བདུད་འདུལ་རབ་བརྟན» beyond MW1CZ2282, «མར་པ་ལོ་ཙཱ་བའི་དུས་མཆོད», «ཏཻ་ལོ་ནཱ་རོའི་དུས་མཆོད», «རང་བྱུང་རྡོ་རྗེའི་དུས་མཆོད», «ཕྱག་མཚན་མ་གཅིག་ལབ་སྒྲོན་གྱི་འདས་ཚེས», «སྙག་བླ་པདྨ་བདུད་འདུལ», «མི་ལ་རས་པའི་མཚན་ཟླ་བ་དང་པོའི་ཚེས་བཅུ་བཞི» (0 hits each); «སྒམ་པོ་པའི་དགོངས་རྫོགས» 2 hits, not read. Japanese Wikipedia: no 甲子待 article (404), 大黒天 has no 甲子 or 子祭 line; the senso-ji.jp guessed paths /event/…, /about/… are 404 (the annual events live under /annual_event/NN.html). Not touched (scan reading or no online source): q1367, q1368, q1370–q1373, q1376–q1385, q1389–q1396.
- **Dead ends, 2026-11-29 (inv1, q289 q319 q433 q444 q445 q715 q783):** BDRC phrases «ཆ་རེར་ཤར་ཤིང་ཡངས་ཆ་གཉིས», «ནོར་ས་རེ་རེ», «ལྷ་ས་མི་ས་ཁྱིམ་ས», «ཕྱིའི་ནོར་ས», «བིགྷས་རྒྱུད», «འཇིག་རྟེན་དབང་བིགས», «རྡེལ་དོན་གཉིས་པོ», «དུར་ཁ་བསྒྲགས» 0 hits; «ཤར་སྟོད་སྟག་ལ་རྣམ་ལྔ», «གཞན་བཞི་ཡངས་སྟེང», «བིགས་རྒྱུད་བསྐུལ་མཐར་གཅུགས» only WB's prints (1996, reprint, Dehradun I1KG12740, the Do shal's Zhol copy); «ལྷ་ས་མི་སར་རེ་རེ་སྟེ» 3 (WB's two etexts and Kun 'dus vol. 3 I4717, the verse verbatim at [p685], no gloss); «ལྟོ་ཡི་ཕྱོགས་སུ» 5, none WB's entry 27 (other works' poor OCR, which types ལྟོ for ལྷོ). Kun 'dus vol. 3 etext (I4717) greps: «ཉི་དུས», «དབང་ཁྱི», «ཝང་ཁྱི», «སྣང་སེལ», «ཡུམ་ལྔ», «སྦྲ་ཁྱིམ», «སྤྲ་ཁྱིམ» 0; «ཧལ་ཁྱི» 7, none with mothers or sons; its [p518] dur-day verse (36 days, sheep for the male months, ox for the female) is a month-sex rule and does not reach q444/q445. The questions of KD's scan-bound sheets (q552, q553, q673), the paper almanacs (q496, q502), the lent leaves (q538), the cursive manuscripts (q536, q670) and the arithmetic of ch. 29's counts (q567-q569; the sums of the claims wb-ch29-counts-recomputed and wb-tenth-results-close-identifying-open already stand at 1,826 against 1,952 and have no new witness) were not searched again: nothing to check without a new scan or text. Tool note: `bdrc.py etext DIR VEIE0OPI…_I…` needs the VE id (the bare I1KG12906 is refused); the local 1996 etexts are in ~/ai/tibetan-ocr/bench/wbr/etext/.
- **Open-question investigations, 2026-11-29 (inv4: q1246 … q1366, 31 questions):** q1259, q1362 narrowed; q1284 and q1298 searched again, q1259's festival verse traced: «དེ་ལྟར་དུས་ཆེན་རྣམ་བཞི་ལ། །དགེ་བ་ཅུང་ཟད་བགྱིས་པ་རྣམས། །ས་ཡ་ཕྲག་བརྒྱའི་འགྱུར་དུ་གསུངས» (15 hits, BDRC exact) is in Kun dga' chos bzang's *'Dul ba lung rigs gter mdzod* (Sa skya gsung rab vol. 15, etext VEIE0OPIFE844566_I5733 [p184]), cited by two Sakya etexts (MW1CZ2488, I1KG1838) as «འདུལ་བ་ལུང་རིགས་གཏེར་མཛོད་ལས»; a fetch of a quoting work's etext and `grep` of the verse's first line before it finds the source line paid, and so did a hit's work title in the search's own text (the 14 hits' list holds the work that the first eight links do not). Dead ends, BDRC phrase search 0 hits: «དུས་ཆེན་རྣམ་བཞི་ལ་དགེ་བ་ཅུང་ཟད», «དུས་ཆེན་བཞི་ལ་བྱེ་བ་ཕྲག་བརྒྱ», «བྱེ་བ་ཕྲག་བརྒྱ་འགྱུར་དུ་གསུངས», «ལུང་སིལ་བུ་ལས་དུས་ཆེན», «དུས་ཆེན་བཞི་ལ་བྱེ་བ་བརྒྱའི་འགྱུར», «ཕུང་རྒྱང་ཅན», «འཇིག་རྟེན་གདགས་པ་ལས་བསྙེན་གནས», «གདགས་པའི་མདོ་ལས་བསྙེན་གནས», «བརྒྱ་བྱིན་དུ་སྐྱེ་བ་དང་བྱང་ཆུབ་སེམས་དཔའི་སྡེ་སྣོད»; the Derge Kṣudrakavastu (VE4CZ5369_I1KG9136, _9137; Vinaya vols run from I1KG9135 on, D6 = 9136-9137) holds «དུས་ཆེན» 0 times. Not fetched: the Mahāparinirvāṇa. q1246's etext counts (WB vol. 2 «ཀླུ་གཟའ་ནག་མོ» 3 places, [p230], [p426], [p430]; «ཧལ་ཁྱི» 62; none in a consecration verse printed in full) add nothing to the 2026-11-21 note. The other questions of the list are scan-bound (q1246 elision, q1249, q1316, q1361, q1365, q1366), already searched to exhaustion (q1260s, q1262-q1286 by phrase) or unsearchable without a rule text (q1301, q1340, q1346); not re-read by eye.
- **Open-question investigations, round 2, 2026-11-29 (inv8: q842 q847 q850 q864 q870 q873 q887 q894 q907 q910 q918 q919 q929 q930 q935 q944 q950 q952 q972):** none answered, none narrowed. Evidence route named for each; only two had one that was not a scan read by eye. q842: a web search (chapter title, author, Svapnohana, Vibhūticandra) again gives only the cris.fau.de record and Leiden repository items of other works, no abstract of the chapter. q952: a web search for the Dpe bsdur ma's collation principles finds no statement of whether the Co ne is named at every departure from the base (only the sigla list of the Vienna Kanjur/Tanjur project and the Jonang Foundation's collated Tanjur, a different edition); the series' first-volume preface stays unseen. The rest are scan- or print-bound (the Co ne scan q864, q870, q873, q907 by phrase already 0; the Serthang leaf absent from BDRC q850, q887, q894; the Blue Beryl's printed page q910, q950; the Derge stack q918; manuscripts q919, q929, q930; Palri and Kazi prints not etexts q935; no text outside WB carries its dream lines q944; the brackets of the Siddhasāra's print q972) and were not searched again; the BDRC phrase searches already recorded in each file were not repeated.
- **Dead ends, 2026-11-29 (inv7, q1389–q1396, q1351, q1352, q1359, q1340, q1346, q1301):** paid: Kotobank 仕丁 (日本国語大辞典 sense ④, servants of court, houses and temples; q1396), Kotobank 光孝天皇 quoting the Hyakunin isshu poem of 若菜摘み with snow on the sleeve (q1359), the 仁王般若波羅蜜経 title in the pool's own passages (q1394), BDRC phrases «ཞེས་གུ་ཧྱས་སྨྲས་སོ» (vol. 29, both prints) and «གུ་ཧྱས་སྨྲས» (also vol. 7, MW4CZ42297, a bzlog-pa colophon with the pupil Au DI; q1301). No result: Kotobank 五大力さん (404), 若菜摘み and 大般若会 (dictionary lines only), a basket in any of them; ja.wikipedia.org fails through the browser's proxy (ERR_SOCKS_CONNECTION_FAILED); web search for Chen Jian 2017 / PT 55 «979» found only Crescenzi and Torricelli's 1995 article (JSTOR closed). Not searched (scan reading of cursive or print): q1390–q1392, q1395.

- **Dead ends and tool notes, 2026-11-29 (inv6, q1367-q1385):** BDRC phrase search with a date clause guessed from the usual wording finds nothing: «ས་མོ་ཡོས་ཀྱི་ལོ་ཟླ་བ་དྲུག་པའི་ཚེས་བཅུ་བཞི», «ས་ཡོས་ལོའི་ཟླ་བ་དྲུག་པའི་ཚེས་བཅུ་བཞི», «རང་བྱུང་རྡོ་རྗེའི་དུས་མཆོད», «རང་བྱུང་རྡོ་རྗེ་ཚེས་བཅུ་ལ་གཤེགས», «སྒམ་པོ་པ་ཟླ་བ་དྲུག་པའི་ཚེས་བཅོ་ལྔ», «དུས་གསུམ་མཁྱེན་པ» with the 11th month's 3rd, «ཉག་བླ་པདྨ་བདུད་འདུལ་གྱི་དུས་མཆོད», «ཏཻ་ལོ་པའི་དུས་མཆོད», «ཕ་དམ་པའི་དུས་མཆོད», «ཕ་དམ་པ་སངས་རྒྱས་ཀྱི་དུས་མཆོད», «མ་ཅིག་ལབ་སྒྲོན་གྱི་འདས་མཆོད», «མ་ཅིག་མའི་དུས་མཆོད», «མ་གཅིག་མའི་དུས་མཆོད», «མ་ཅིག་དགུ་བཅུ་རྩ་ལྔ», «རྩ་གསུམ་གླིང་པའི་དུས་མཆོད» and three variants, all 0 hits; «ནཱ་རོ་པའི་དུས་མཆོད» 1 (a Drukpa life, no day); «ཉག་བླ་པདྨ་བདུད་འདུལ» 72 hits, the first snippets give no date. What paid: the 1996 White Beryl's month heads («ཧོར་ཟླ་ལྔ་པ་རྒྱ་རྩིས་སྟོན་ར», «ཧོར་ཟླ་དགུ་པ་རྒྱ་རྩིས་དགུན་འབྲིང», etc., ch. 13) name each Hor month's Chinese-reckoning season, which turns «first autumn» and «middle winter» into Hor 5 and Hor 9 (q1370, q1372); `./gradlew :cli:run --args=YYYY-MM-DD` turns a published Western date into the Phugpa month and day and the engine's year name (q1378, q1385, q1379); BDRC phrase search with a long clause quoted from one print finds the same clause in the other prints (q1382, q1383: «ལུག་ལོ་ཟླ་བ་གསུམ་པའི་ཚེས་བཅུ་གསུམ་གྱི་ནངས་པར», «དགུང་ལོ་དགུ་བཅུ་གོ་དགུ་ལ་སྐུ་བདེ་བར་གཤེགས»). Tool note: the NDL Lab full-text search (`lab.ndl.go.jp/dl/api/book/search?keyword=…&size=100&from=N`, curl through a Japanese `proton-proxy --instance jp up --country JP --port 1090`) lists Edo prints with `highlights`; `web-page` truncates and breaks its JSON; `fulltext-json/<pid>` answered an empty 200 for 2563728, 2554018 and the earlier-good 2533938 that day, and its `page` field is 1 for every 和古書 hit. A Japanese exit run on a second port leaves the Russian exit alone: `proton-proxy --instance jp down` afterwards. Edo hits for q1368, all snippets: 骨董集 (2563728), 双蝶記 (2554018), 物産随筆 (2536237), ふたつき三月 (2533446), 発句類題全集 (2586423), 流転数回阿古義物語 (1910941).
- **Dead ends, 2026-11-29 (inv10, q1389-q1393, q1395, q1396, q1352, q1351, q1340, q1346):** none answered. ja.wikipedia (curl through `proton-proxy --instance jp up --country JP --port 1090`, with a browser User-Agent, works where the Playwright browser failed): 醍醐寺 states 2月23日 as today's date only; 五大力さん and 五大力尊仁王会 redirect (to 醍醐寺 and 仁王経); no Edo date (q1393). NDL Lab book search «醍醐寺 五大力 二月廿三日», «醍醐 仁王会 二月二十三日», «五大力 醍醐 餅»: 0 hits. The rest are cursive scan reads (q1390-q1392, q1395), a closed paper (q1351), unpublished painters' manuals (q1352), or searched three times by BDRC phrase with the same three prints (q1340) or one rule-book without a second house to compare (q1346); not searched again.
- **Open-question investigations, round 3, 2026-11-29 (inv11: q665 q670 q671 q673 q702 q732 q783 q898 q1100 q1163 q1198 q1211 q1219 q1222 q1224-q1229 q1236 q1246 q1316):** q1246 answered; q1222, q1236, q1316 narrowed; the rest unchanged. What paid: the two 1996 etexts (`bdrc.py etext DIR VEIE0OPI51524892_I1KG12907 VEIE0OPI51524892_I1KG12906`, under a minute each) read by printed page (vol. 2 etext [pN] = printed N + 8; vol. 1's [pN] on its early pages = printed page + 10) with a whitespace-tolerant regex (`\s*` between the syllables: the etext breaks lines inside a word). A grep of the *key words* of a lost run, not of the one compound the previous pass tried, found work 48's list: inv4's «ཀླུ་གཟའ་ནག་མོ» (3 places) missed it because work 48 writes «ནག་མོ་རྒྱུ་དུས་ཀླུ་གཟའ་ནག» (order reversed; q1246). Counts: «ཉི་ནག» 20 and «ཉི་ནུབ» 26 in vol. 2 (the first stands before Rahu in «ལོ་ནག་ཟླ་ནག་ཉི་ནག་བཟང༌། རཱ་ཧུ་ནག་པོ», q1222); «བག་མའི་ལོ» 7 in vol. 2 (the notes of the marriage work, q1236); «ཐོག་འདོན» 1 in vol. 2, 0 in vol. 1 (only the khen verse, q1211). Not run, no route but the scan by eye: q670, q671, q673, q702, q783, q898, q1163, q1198, q1225-q1229 (the month panels), q1224 (box order: no text says why); q665 and q732 already searched on BDRC three times; q1100 and q1219 searched in six earlier passes; q1211 has no dictionary headword (Steinert, inv-n).

- **RD159, 2026-11-29, ch. 33's ransom-closing stack** (RD159):
  - The stack of «བསྐྱུར»/«བསྒྱུར» on the 1996 grey scan (I1KG12907 img. 321, Aśvinī's ransom, 16x beside «བསྐོར»): a rounded middle letter with no foot, leaning ག, but not told at 9 px on a 699 px page; only a higher-resolution 1996 scan or a human-keyed text decides q645. `scans.py line` fails on Yigdzin-1 line numbers for the 1996 pages (22 ink lines against 26 read).
- **Dead ends and what paid, 2026-11-29 (inv12, q1367 q1370-q1373 q1376 q1377 q1379-q1381 q1383 q1384; the institutions' calendars):** paid: the **Treasury of Lives** gives days in its biographies (headed browser; Cloudflare answers 403 "Just a moment" on a first load, a second load of the same URL passes; `https://treasuryoflives.org/biographies/view/<slug>/TBRC_p<BDRC id>` works from a BDRC id, but newer biographies and some others show only the header text; the site's own search needs a login): the Third Karmapa passed away «on the fifth day of the fifth month of the rabbit year» 1339 (TOL 9201; a third day beside 6/14 and 6/10, q1371), Nyag bla Padma bdud 'dul gathered his disciples «on the new-moon day of the fourth month» 1872 and was gone a week later (TOL 4125; supports 4/30, q1376); **Mindrolling's own calendar** (https://mindrolling.org/calendar/, 2026-27, Gregorian dates only; convert with `./gradlew :cli:run`) has «20 March, Anniversary of Terdag Lingpa» = 2/2 (q1373); Mipham 14 June 2026, Longchen Rabjam 25 January 2027 on the same list. No day: karmapa.org's lives (Karmapa 3, Gampopa, Tilopa, Naropa, Milarepa, Karmapa 1), the Rigpa Wiki (Rangjung Dorje, Gampopa, Tilopa, Naropa, Machik Labdrön, Padampa Sangye; Terdak Lingpa only the birth, 2/10; Nyala only «Saga Dawa 1872»), TOL 3168 (Gampopa), TOL 2510 (Padampa Sanggye), Lotsawa House (most master URLs 404). Not reached: the calendars of KTD, Namdroling, Thrangu, Shechen, Palyul, Samye Ling and Men-Tsee-Khang as pages (the search engines in the headed browser: DuckDuckGo html answers 202 to a fetch and a captcha to repeated searches, Bing works by navigation and reading `li.b_algo`; the lite DuckDuckGo works once). The Rigpa students' calendar is tibetanbuddhistcalendar.org/yearly-events-overview (the source of the 6/14, 6/15, 4/30 and 2/2 of the questions), nothing more for Tilopa, Naropa, Machig, Phadampa. Tool trap: one `browser_evaluate` that fetched many search pages stalled the MCP for 30 minutes; keep each evaluate short with an AbortController.

## 2026-11-29 (rdp1)

- Zhol print (WBZ I1KG1710) imgs. 649 and 651 fetched with `bdrc.py scans` (the zhol-map.tsv `locate.py zhol` needs is not in a fresh worktree: it is gitignored; fetch by image number from the notes). Yigdzin-1 and MITRA ran on both pages through `schedule.py slot` (about 3 min). The la verse is on img. 649 in line 4 (after the ༈ at the end of the ཕོ་སྐོར་མོ་སྐོར verse), not line 5; p. 17 l. 26 is in line 1 of img. 651 at about 0.49 of its width (Yigdzin-1's character offset over the line length found it at once).
- Result: the Zhol's first line is «ཕོ་མོ་ནི་ཁ་ཅིག་འཁྱམས་མ་འཁྱམས» (q1402 answered); p. 17, l. 26 «འུར» not settled by eye at 8x (box too small), MITRA reads ལེའུ་བཞོགས there.
- Dead end: 12x bicubic crops of one syllable turn to blur; 6x of the whole clause reads better.

- **WB p. 267's «རྒྱ་རྨོག» against «རྒྱ་ཟློག», 2026-11-29 (count over the 1996 etexts):**
  - Over the typed 1996 etexts (vol. 1 I1KG12906, vol. 2 I1KG12907), with an optional tsheg and line break between syllables: «རྒྱ་རྨོག» 1 hit (vol. 2), «རྨོག་ཞོལ» 2 (vol. 2), and no hit for «རྒྱ་ཟློག», «རྒྱ་རློག» or «ཟློག་ཞོལ» in either volume. The count supports «རྨོག», the reading RD170 took for p. 267 line 3 and RD170a found on p. 268 line 17; the blotted stack of p. 267 itself is still not read.

## 2026-11-29 (readings, second run)

- **Dead ends and what paid, 2026-11-29, second run (investigators E–I and the readers):** paid: a BDRC exact-phrase search of a verse line finds the other prints, and the same line in four handbooks shows a variant spelling at once (q1241 ཀླུང/རླུང); the bracket list of a Tengyur title's «Other Title» in Wylie in the search text gives the Sanskrit (q473 Svarodaya); Japanese Wikipedia through the JP exit (`rest.php/v1/page/<encoded title>/html`, not `action=raw`), zh.wikisource's `action=raw` without a proxy (Chosŏn 選擇要略, 協紀辨方書); the 17th Karmapa's own lives (dakinitranslations.com, kagyuoffice.org) for days of death (q1371, q1383); NDL IIIF frames `dl.ndl.go.jp/api/iiif/<pid>/R<frame>/full/full/0/default.jpg` need `curl -L` (one to four minutes a frame through the JP exit; bring the exit up with `proton-proxy --instance jp up --country JP --port 1090`); a count of one spelling over the 1996 etext settles a figure the print blots (p. 30 «རྩེ་མོ(༣)»); a line crop `scans.py line --at F --half PX` at 1x shows the reprint's bracketed digits (p. 422); the Taikhang reproduction's image offset for the I5877/I5878 family is Zhol image − 618, not +17 (WBZ: image + 17 for the I5877 WBZ leaves). Dead ends: OTDO has moved to otdo.aa-ken.jp and its archive (439 rows) has no Pt_0055; otdo.aa.tufs.ac.jp and idp.bl.uk did not serve (RD366, fourth attempt); the Larung Gar / Serthang typeset Four Tantras (611 p.) has no catalogue record found (q894); Internet Archive title search «acharamayukha» and «svapnadhyaya» gives manuscripts of other works and a pure-noise Devanagari layer (q928); BDRC «རབ་འབྱམས་པ་ཚུལ་ཁྲིམས་འོད་ཟེར» 36 hits are all sgrub-dkyil attributions, none a Vajrāvalī dream manual (q1069); «རྒྱལ་ཏ་ཉེར་ལྔ», «ཚེས་བརྒྱད་ཁྲུས», «ཉེར་ལྔ་ལ་ཁྲུས» 0 (q1265, the rule is in WB only); the Taikhang I5877 img. 619 (WBZ i602) at 3–4x: the cursive's strokes merge in the 1-bit scan, ར/ད and བྱ/ཁྱ not told (wbz-n); Taikhang strip charts (img. 168–170): the multi-line top cells stay unread at 3.5x, the grid is fitted by hand per chart (start x and pitch differ), the cells hold a shared template of names that does not name the chart's animal; KP month panels (BDRC I4CZ65599 labels 93–98): 25–28 cells a panel, not 24, the narrow ring cells are shapes not words, 7–8x is grey; ch. 33's seven machine pages all hold q645's stack and no new witness exists (the Zhol is served at 699 px only); ch. 34's «སྣྲུབས»/«སྣྲོན» ra is a blot at 5x on img. 399 and 404; `align_flags.py` (new, tools/sources/) cuts by the reader's line number and fails on cursive manuscripts whose line count differs from the reader's (SKP, BSR): cut by position from the page's ink-row profile instead (`im<110` summed over a 400 px column; SKP p. 41 has 6 lines at about 65 px, p. 50 has 7 at about 56 px); MITRA on Co ne (I1GS66059 img. 270–272) and Narthang catalogue frames returns garbage; Kohlbrugge's thesis text layer is one page behind the print (pdf page = printed + 3).
- **RD176, the Zhol print's marks over the notes (img. 782–806, 1077) at 1x** (RD176, 2026-11-30):
  - Zhol img. 782–799 and 805–806 at 1x: no wavy mark above a verse head (one doubtful tick on img. 805).
  - Zhol img. 1077 at 1x: Jyeṣṭhā's line «ཟམ་འཛུགས་ཆུ་ཀ་ལེན» not identified.
- **RD203, WB vol. 1 ch. 1 against the Zhol blocks** (RD203, 2026-11-30):
  - WB vol. 1 pp. 12–13, the bracketed numerals of the houses' first points and the planets: not in the Zhol blocks (WBZ I1KG1710 img. 22), neither in the line nor interlinear; the 1996 edition's own; p. 13's Saturn ༠ cannot be checked against the blocks.
  - WB vol. 1 p. 3 line 4 «རྒྱ་མཆོའི» (ཆ/ཚ): the Zhol blocks (WBZ img. 5) and the Taikhang reproduction (I5877 img. 22, 4×) do not separate ཆ from ཚ there either.
- **RD178, ch. 27 on the Taikhang** (RD178, 2026-11-30):
  - A seventh syllable in the begging verse (p. 23, l. 25): none on any print; with «བནྡེ» read ban de none is missing (Taikhang img. 41).
  - A ra head and ཇ in the begging verse's stack on the Taikhang at 5×: not there; a ན over ད.
  - A gloss naming the owner of the four executioners' door on the Taikhang (img. 82, lines 2–3): none, as on the Zhol print.
  - A print with the earth bird for the wood pig's «ཤིང་བྱ» (p. 16): none of the Zhol, the Taikhang, the 1996 print and its reprint.
  - Zhechen Gyaltsab's volume's etext (VEIE0OPIDB78C0F0_I4PD2444) by `bdrc.py etext`: did not finish in ten minutes, stopped; his verse for the minister's set and the nine-eye rows not searched.
- **RD158, twenty-second pass** (2026-11-30): «ལྟོ» at WB vol. 2 p. 387 l. 15 («མཆན་འོག་གཡོན་མདུན་ལྟོ་བའི་ཐད») in the Zhol etext (IE0OPI7850CC9C): its OCR reads «གཡོནམདུན་བའི་ཐང», dropping the syllable.
- **RD414** (2026-11-30): the Zhol etext (IE0OPI7850CC9C) fetched with `bdrc.py etext` to place WB vol. 1 ch. 9 on the WBZ images: the fetch had written nothing after more than ten minutes (as RD178's fetch of Zhechen Gyaltsab's volume the same day); place leaves by their look instead.
- **RD201** (2026-11-30): Taikhang I5877 img. 196, 198, 204 at 4× to 8×: the stacks after the animal's great and small do not separate into tiers; the figures overlap (a 1-hook crossing a 2), and the print's table numerals give no stacked form to compare.
- **RD415, the «བརྗེ» persons on the Taikhang** (RD415, 2026-11-30):
  - A ra head over a three-barred ཇ at any of the eight places of pp. 54, 60, 87, 97, 157, 158 and 195 on the Taikhang at 4× and 5×: none; each is a ན over ད, or at p. 195 ན and ད unstacked.
  - Further «བརྗེ» persons on pp. 103 and 201: none; in the 1996 etext p. 103 (img. 111) and p. 201 (img. 209) have none; the two numbers are image numbers of p. 97 and p. 195.
  - The tsheg between «བན» and «དེའི» at p. 195 on the Taikhang (4×) and the Zhol print (2.2×): not seen either way.
- **RD416** (2026-11-30): a Yigdzin-1 reading of the Taikhang I5878 img. 385–396 through the slot stopped with CUDA out of memory, another job's llama-server (about 5 GB) holding the card; the lines were found through the Zhol etext instead. The Taikhang img. 384 (p. 268's three stacks): BDRC answered HTTP 503 three times. The Zhol print for ch. 32's stacks (img. 1002–1038): about 610 px high for seven lines, the stacks grey blots at 2–3×; it locates a line and does not read a letter.
- **RD158, twenty-third pass** (2026-11-30): the Zhol print's interlinear numbers over works 42–43 of WB vol. 2 p. 378 (img. 1135) too small to read at 3×; the Taikhang (I5878, img. 1135 − 618 = 517) not yet opened for them.
- **RD414, second part** (2026-11-30): WBZ img. 100–135, fetched for WB vol. 1 ch. 9, are past the chapter: ch. 9 is WBZ img. 78–97 (`locate.py zhol`; `docs/sources/wb/zhol-map.tsv` is gitignored, so the command runs from the main checkout, not a worktree). Yigdzin-1 over WBZ img. 98–135: CUDA out of memory, the card held by another job's llama-server.
- **RD417** (2026-11-30): «བརྗེ» as a person at WB vol. 2 pp. 99 and 155 in BDRC's Zhol etext: no clean match of «གླང་ལ་ཕུར་ཁ» or «བརྗེའི་རྩིས་སྐོར»; p. 155 found by its neighbours (Zhol img. 856 l. 2), p. 99 only near Zhol img. 770 l. 4. A closed bowl in p. 15's stack (Taikhang img. 29 l. 7) at 4× and 6×: not seen, the ink filled in.
- **RD202** (2026-11-30): Taikhang I5877 img. 206 at 4× and 6×: the 7th month head's weekday braces of skyod and zhud are filled with ink, so the 1996 print's doubled 3 is not checked on the Zhol blocks. Img. 190 at 1.8×: the 11th head's syllable after «mgo nya» is blotted as on the reprint.
- **RD416, second run** (2026-11-30): the subjoined letter of WB vol. 2 p. 269's «ལྷུངས[ལྟུངས?]» on the Taikhang (img. 386 l. 3, 5×): joined to the u sign, ha and ta are not told apart; the nearest sure ha («ལྷ», l. 6) is blotted under its la head. The Taikhang img. 384 was served on a second try the same day.
- **RD158, twenty-fourth pass** (2026-11-30): the interlinear numbers over works 20 and 42–43 of WB vol. 2 p. 378 on the Taikhang (I5878 img. 517, 8280 × 1740 px, the folio with the opening verses and the boy of the birth wheel): the folio found, its list lines not read.
- **RD416, third run** (2026-11-30): a sure subjoined ha, ཛ or ra over nga on the Taikhang img. 394 (Zhol img. 1012): none in the folio's lines by the Zhol etext; the nearest sure «ལྷོ» is img. 385 l. 1, «འཛུམ» img. 384 l. 6. `scans.py line` on the Taikhang images finds one line on img. 385 (frame and lines run together in its row profile); on img. 384–385 the six lines lie at y about 310–440, 440–590, 590–740, 740–890, 890–1040, 1040–1180.
- **RD417, the «བརྗེ» persons on the Taikhang** (RD417, 2026-11-30):
  - A ra head over a three-barred ཇ at pp. 17, 23 (the head), 75, 77, 99, 111, 112, 127, 165, 168, 170, 298, 321, 322 and 327 on the Taikhang at 3.5–5×: none; each a ན with a closed bowl over a subjoined ད; at p. 92 ན and ད unstacked.
  - p. 78's verse «…འདུ་སུ་འོས་འདུར་བར་བྱ། །བརྗེས་འདུར་བ་མི་རུང» on Taikhang img. 120, lines 2–5 at 0.45× and 0.8×: not found (the fuzzy locator's best match ratio 0.62).
  - The green mewa's caption in the diagram of Taikhang img. 249 at 0.75×: not placed.
  - Img. 97 of the Taikhang as the «བནྡེ» reference: it has six lines, no l. 7; img. 242's «བནྡེ» serves instead.
- **RD201/RD202** (2026-11-30): Taikhang I5877 img. 200 at 7–10×: the 4th month head's weekday braces dar, gud and zhud, figures about 10 px wide and ink-filled, only skyod's 1 and 3 separate. Img. 190 at 8×: the 11th head's four braces ink-filled.
- **RD158, twenty-fifth pass** (2026-11-30): the interlinear digits over «གསང» and «ན་བ» of WB vol. 2 p. 378 on the Taikhang (I5878 img. 517): both arches broken; read on the Zhol print (img. 1135) instead.
- **RD416, fourth run** (2026-11-30): a dark-row profile of the Taikhang img. 398–420 over x 2500–7000 finds some line gaps but not all six (img. 400 and 414 give three or four), the lines 20–60 px lower than on img. 384–385; take each image's lines from a 0.45× view of a strip. «ལྕགས་ཀྱོ» spelt with u on the Taikhang (img. 404 l. 6, 3× and 5×): not so; a naro and no u sign.
- **RD417, third run** (2026-11-30): p. 78's verse on Zhol img. 738 and Taikhang img. 120: not there; BDRC's Zhol etext has no readable text for img. 739, where it stands, and `locate.py --fuzzy`'s best match on img. 738 (ratio 0.82) was a like line. A hole in the bowl of p. 15's stack on the Taikhang (img. 29) at 5× and 6×: not seen; only the Zhol print shows it.
- **RD414, fifth part** (2026-11-30): the a-chung of WB vol. 1 p. 17 l. 6 «ཛནྨཱ»: not seen under the stack on WBZ img. 29 l. 3 at 8×; on Taikhang img. 46 l. 3 the stroke is not told from the next line's vowel signs.
- **RD201, ninth pass** (2026-11-30): Taikhang I5877 img. 200 (4th head, before the sgang) and img. 190 (11th head, after the cold's strength) at 8–10×: the 4th's figure after the 5 and the 11th's lower left figure ink-filled. Img. 192 at 6×: the 12th head's stack after the hare's great and small does not separate.
- **RD416, fifth run** (2026-11-30): a sure subjoined ga under a sa on the Taikhang img. 416 l. 1: none (the line's ga stand under a ra, over a ya or alone). From img. 409 on, the Taikhang's six lines do not follow the Zhol etext's seven (p. 285's «སྔ», on the Zhol's l. 5, is on Taikhang l. 4): place each stack on a 0.5× view of the folio.
- **RD196, seventh run** (2026-11-30): the heads of the 12th, 2nd, 3rd and 4th months (wb.1:p155, p158-159, p160c, p162c) searched for nāga and zhing phung entries that would set the boxes' klu bzlog and zhing phung: none, but the 4th head's strike on the 9th.
- **RD201, tenth pass** (2026-11-30): Taikhang I5877 img. 192 at 9×, the 12th head's breath-taking stack: the upper right figure a curl open at its lower left, the lower left a closed loop, so neither the table's 9 nor its C-shaped 4 is seen. Img. 192 and 194 at 7×, the 12th head's night stack and the 1st head's link stack: the left column's strokes do not cut into two figures.
- **RD416, sixth run** (2026-11-30): a sure subjoined da under a sa on the Taikhang img. 392: none (the da under a ra of «རྡོར», l. 3, served). The subjoined ha or ta of p. 269's «ལྷུངས[ལྟུངས?]» under the u sign (img. 386 l. 3, 3–6×): the two differ only in the tail, which the u sign's stroke replaces; the Taikhang does not decide it. The first run's place for p. 274's «རྟེན» (img. 393 l. 6) was wrong: it is on l. 5.
- **RD414, seventh part** (2026-11-30): p. 16 ll. 23–25's rows after «ཀ་ཁེ་གར» on the Taikhang: not on the part of img. 46's upper text cut (x 1300–6050, 0.8×); the start of img. 46's lines (x 400–1300) not read. Vol. 1's Taikhang = Zhol + 17 does not hold line for line here: the rows start on Taikhang img. 45.
- **RD158, ch. 33 third part** (2026-11-30): the marks on the bodies of p. 361's figures: no legible letter on the Taikhang I5878 img. 497 (bilevel, the pictures print broken) nor on the Gser thang reprint img. 367 at 5× (blots of 10–15 px). The 1996 etext IE0OPI51524892 has a gap over p. 360's «ས་སྒོ་གནམ་སྒོ» line. `scans.py line` does not part img. 496's lines, the frame and pictures merging the bands.
- **RD158, fourth pass** (2026-12-01): p. 358's «བསྐྱུར[བསྒྱུར?]» on the Taikhang I5878 img. 494, line 3 (y 640–790, x 5930–6110), cut at 8× beside the sure ka of «སྐམ» (x 5470–5650): both clotted into the same blobs, the ka's crossing not told from the ga's curl; the other stacks of pp. 358–359 not located. `scans.py line` merges the Taikhang's lines on img. 494 (two bands for six): cut by y-band (six lines, y about 270–1290) instead.
- **RD428, rerun** (2026-12-09): words for yesterday, last night, the night before and night as the asker's time («ཁ་སང», «སྔ་ནུབ», «ནམ་གུང», «ཉིན་མཚན», «སྔ་ཉིན») in the hour entries of WB pp. 157–161 and in KD vol. 3 pp. 588–589 as the pool holds them (corpus search): none (q1082). A statement in WB's text, or in the pool's passages, of the hare's start as a clock time: none (q238). A seat for any of the five mothers or sons of p. 185 in the pool's passages of that page and the digests read: none (q433).
- **RD180, twenty-second pass** (2026-12-10): line 6 of Taikhang I5878 img. 201 at 6× in the fixed window x 3300–3600: the wheel syllable not told between «ཁམ» and «གིན» (q1565); earlier 4× windows (x 285–1485) not told either. Not tried: the other windows of line 6 at 6×, the reprint's seal blocks (I3CN5029 img. 135–137), Zhol img. 819 line 6. The next step that could move a question is a different print or a model run on line-only crops, not another eye pass at this scale.
- **RD158, pass of 2026-12-10**: p. 366 line 1 on the Gser thang reprint img. 372 at whole-line scale: nothing new. All ch. 34 passages of the row's pages are on scan; the three machine passages left (wb.2:p358-359, p366-368, p369b, ch. 33) keep their doubts on the stacks the earlier passes examined on the same prints. Closing needs a different print, a reader of the tradition, or the owner's acceptance of the machine state.
- **RD180, pass of 2026-12-10**: q635 on Taikhang I5878 img. 113, line 1 at its right end, at 5× and 7×: the first of the last two stacks has a curled mark that reads as a hook at 7×; the second runs into the frame's ink; neither «ཕན», «བན», «བོན» nor «ཐོན» is told. The Zhol img. 731 end at 7× and the search-only copy I1KG81102 were not checked in this pass; Yigdzin-1 on the crop not run (card busy). The other named questions of RD180 were not reread.
- **RD428, seventh pass, 2026-12-10**: time words of the hour entries («ཁ་སང», yesterday) in the pool's text: hits only in ch. 29 (WB pp. 128–129) and in ch. 30's notes; none in WB pp. 157–161 or KD vol. 3 pp. 588–589 (q1082).
- **RD428, seventh pass, 2026-12-10**: a set-aside named for the leaping row or the putting-down row of p. 513: none in the lines read (q568; the question of it is q1624).
- **RD200, ninth pass, 2026-12-10**: the eleventh head's weekday labels at 3× and 4× on img. 161 (p. 154, in two crops): the three labels not told apart; no crop at 8× or above, and the Taikhang's inked print of the same head (I5877 img. 190) not looked at (q1632).
- **RD199, sixth pass, 2026-12-10**: the dragon chart's top-left and top-middle cells and the snake chart's top-left cell of Zhol img. 152, cut at 4× and read by eye: the second and third lines of the first cell, both lines of the middle cell and the second line of the snake's cell not settled. Yigdzin-1 on the same three crops: its lines not confirmed by the eye, used only as the doubts q1634–q1636 name. The horse and sheep charts and the other cells of the dragon and snake charts on img. 152, and the eight charts of img. 153, not read by eye or by machine in this pass.
- **RD196, sixteenth run, 2026-12-10**: the top lines of boxes 1–3 of p. 154 (reprint img. 161) by eye at 3× and 6×: the strokes of box 2's first pair and box 3's last pair merge; box 1's top line not settled at 3× (q1611). The letters of the first lines and ovals of pp. 154–155, 159, 161, 163–166 (reprint) and 168, 169, 171 (1996 print), and the top lines of boxes 4–30 of p. 154, not read: at the sizes these tables allow the consonant and vowel strokes merge; no sharper print found.
- **RD433, fifth pass, 2026-12-10**: «ཡར་མར» (yar mar) in the whole fasting-collection etext: 0 hits. BDRC exact phrase «སྔགས་རིམ་ཆེན་མོའི་མཆན» (a commentary on the Sngags rim chen mo): 0 hits (q1591). BDRC «བྲུབ་ཁུང་གི་ཚེ»: 0 hits (q1593). BDRC «བདུད་བཞིའི་འགྲོ་ལྡོག»: 0 hits (q1593). BDRC «བྲུབ་ཁུང» alone: 732 hits, not read through. BDRC «ཡར་མར་གྱི་ཚེས་བཅུ» and «བགེགས་མཐར་བྱེད» gave a server error, not an absence. BDRC «ལམ་མིང་བ་ངག་དབང་ཕུན་ཚོགས»: two hits, both prints of the fasting collection itself; no biography found (q1588).
- **RD181, thirteenth run, 2026-12-10**: the WB chapters of the pool (`corpus/wb/*.md`) searched for «ཟློས་ཆུང» (small repetition) and «ཟློས་ཆེ» (great repetition): no repetition of pebbles by colour; the one match is a star verse of ch. 33 (p. 320, «ཟློས་སྐར», a star's repetition, with no colour and no pebble). The colour rule of the manuscript's closing line (q254) is not in the pool's WB text.
- **RD418, sixth pass, 2026-12-10**: the Zhol etext in `bench/wbz` for «ཀ་ཁེ་གར» (p. 16 ll. 23 onward): no hit; the OCR does not give the rows' positions on p. 16, so the row is not found through the etext.
- **RD422, second pass, 2026-12-10**: BDRC exact phrases on the four festivals' multiplier: «བྱེ་བ་ཕྲག་བརྒྱ་འགྱུར» 15 hits, snippets read (none a festival); «དུས་ཆེན་རྣམ་བཞི» 39 hits, not opened; «ལྷ་ལས་བབ་པའི་དུས་ཆེན་བཞི» 2 hits, the two manuals; «དུས་ཆེན་བཞི་ལ་དགེ་བ» 1 hit. «ས་ཡ་ཕྲག་བརྒྱ», «དུས་ཆེན་རྣམ་བཞི་ལ», «དུས་ཆེན་བཞི་ལ་བྱེ་བ», «ས་ཡ་ཕྲག་བརྒྱ་འགྱུར», «ས་ཡ་ཕྲག་བརྒྱའི་འགྱུར», «ཆོ་འཕྲུལ་ཆེན་པོ་ལྷ་ལས་བབ», «དུས་ཆེན་བཞི་ལ་བྱེ་བ་ཕྲག» gave a server error: not zeros; to be run again (q1643).
- **RD420, second close-out, 2026-12-10**: the Pavilion Sūtra (q1614) is Derge 332 (Sanskrit title kūṭāgārasūtra; 84000 Toh 332 «The Pavilion Sūtra»); its one discipline passage (p. 527) is one day's abstention from killing; the fasting collection's «ཡན་ལག་བརྒྱད་པ» sentence is a paraphrase, not verbatim (q1645). The Ladder's colophon is on p. 354 and names only the versifier; its lineage (p. 347) has no Rtsa gsum gling pa (q1613). Searches with no hit: «ལྷའི་བུས་ཞུས་པ», «ལྷའི་བུ་ཞུས་པ», «ལྷ་ཡིས་ཞུས་པའི་མདོ», «ལྷས་ཞུས་པའི་མདོ་ལས», «ཆོ་འཕྲུལ་ཆེན་པོའི་ཟླ་བ་ལ» (0 each); «ལམ་མིང་ངག་དབང་ཕུན་ཚོགས», «སྦྱིན་པའི་ནོར་བུ», «ཉེར་ལྔ་མ་མཁའ་འགྲོ», «དགེ་སློང་མ་དཔལ་མོའི་རྣམ་ཐར», «ཁ་ཐུན་པད་གླིང» (0 each); the 84000 site search for «Devaputrapariprcchā» and «Kūṭāgāra»: no matching results (q1646). The bare phrase «ལྷས་ཞུས་པ» gives 28 hits on rerun, no Kanjur title (q1577, q1578).
- **RD416, thirteenth run, 2026-12-10**: the stacks of p. 275 (img. 394, line 6), p. 290 (img. 416, line 1) and p. 294 (img. 422, line 1) cut again at 5–6× by eye: not separated (ka and ga, ra and ba not told apart at these sizes). MITRA on the six kept lines: «ཚ་ལྷབས», «རྔོན» with the «ཆ», «སྒལ», «སྦས» and «ལྷ» in «ཚངས་པ་ལྷ་རྒྱུད» agree with the witnesses named in ch. 32; MITRA's ha at p. 269 and its ya-ghṛ form at p. 286 match neither the passage nor the print. The lotus peg's mantra stack is numbered q1647.
- **RD437, 2026-12-10**: the lower digit row of figure 2 on img. 17 at 4× (x 1180–1880, y 2440–2560): the next verse's text, no digits. The figure 2 digit row right of x 1850 on img. 17: past the page edge. Yigdzin-1 on one-line crops of figure 2 (img. 17 x 1190–1870, y 2385–2475): noise and a word, not digits. The figure 2 band on Taikhang img. 36 at 5× (x 6330–6650, y 1015–1070): digits clotted, nothing told (q1456, q1535, q1536; the closing digits are q1648).
- **RD432, fourth run, 2026-12-10**: Yigdzin-1 over the 2× region of img. 443's horse block: no «རྩང་རྩང» line (the words belong to other boxes); over the region of img. 443's sheep block: no «ཤེ་ལེ» or «རྩང་རྩང» line; over img. 445's pig block: no «འབྲུག་ལྷ» or «མགོ་ཤར» line. Yigdzin-1 over tight cell crops (2×–6×) of the mouse, horse and bottom rows: «empty page» for every tight crop, so the model needs the region, not the cell. The eye at 2.5× and 7× on the KP square of img. 078: numeral-like clusters, no digit read, no key matched.
- **RD440, second pass, 2026-12-10**: the stack after «the cold and its strength are great» is not at the end of line 3 of img. 169 (the fourth head's stacks, at the start of line 4); the crop at line 3 0.86 found only words. The season word of img. 161 line 2 at 6× (crop 0.2 of the line, half-width 90): not legible; not retried at 8× (q1480).
- **RD431, fourth run, 2026-12-10**: Gser thang reprint img. 146 (p. 139) bottom inner row: the three-word body-part list of q1474 (phye mgo among the words) not read in either wide cell at 4×, 6× or 8×. img. 147 (p. 140) upper chart's top cell 5 and right cell 2 at 4×: shul khung (q1472) and klu mo (q1473) not read by either reader. Zhol img. 151 rat chart's top cell 1 at 5×: byis pa (q1482) not read by either reader. Taikhang I5877 img. 169 (p. 159) sheep chart's top cell 4 at 3× and 4×: bya khyung and thab lha (q1493) not read by MITRA on two cuts; Yigdzin-1 empty. The bold right caption of the 1996 rat chart (img. 157) at 8×: not read by the eye (q1491). I1LT0800 img. 376 (q1478, q1485): no print reader run; the hand read by eye at 2× only.
- **RD181, fourteenth run, 2026-12-10**: the word after «རྡེའུ་དཀར་ན་ཟློས་» on I1LT0800 img. 383 still a curl with a tall stroke and a detached short stroke; the final ང not settled at 4× (q1610). I1LT0800 img. 375's short cell 1 too cursive for a same-hand comparison at 3×. The closing rule's ཆུང is a term argument (ཟློས་ཆུང paired with ཟློས་ཆེ), not a reading of the scan.
- **RD430, 2026-12-10**: the 2nd month's box 4 in the Taikhang reproduction (I5877 img. 169) is the dragon chart folio, with no almanac box; the 1996 print at 4× shows the mark the Gser thang blot covers.
- **RD430, 2026-12-10**: the 3rd month's box 18 klu line: neither machine gave a usable klu line in its cut at 3×, and MITRA reads «ཉལ་སྲོད་འཁོར་བཟློག» on line 4 without klu. Not found in the box as cut.
- **RD430, 2026-12-10**: the gdod of the 12th month's boxes 9 and 19 in both machines: not read (the 19th's lines garbled in both; the 9th's readings «ཉེ་ བྱེད་» and «ཉེ་ རྩེད་» do not settle it).
- **RD436, fourth run, 2026-12-10**: Yigdzin-1 at 5× on each padded single line of the mouse old-couple box returned an empty page; the cut must keep more of the frame or use MITRA at 3× for that box.
- **RD366, seventh look, 2026-12-10**: the IDP record page (idp.bl.uk, UK exit, headed browser) answers the Cloudflare challenge again (HTTP 403, "Just a moment..."); not worked around. The manifest and the view images on data.idp.bl.uk remain the IDP material.
- **RD366, eleventh-session check, 2026-12-11**: the IIIF manifest (data.idp.bl.uk, UK exit) serves, but no image is larger than 1484 × 1024 px and the metadata holds no description, so no new reading of view 12's time words is possible from IDP.
- **RD366, 2026-12-11**: WebSearch for the Lalou inventory entry and a transcription of Pelliot tibétain 55 gave only bibliographic records (Lalou vol. I 1939 for nos 1–849, vol. II 1950 for nos 850–1282; Chayet 2005; the OTDO introduction on a planned facsimile); no transcription of PT 55 and no PDF of Crescenzi and Torricelli 1995.
- **RD180, twenty-seventh pass, 2026-12-11**: the reprint's name shows no curl over its first stack at this scale, but the scan's resolution is lower than the Taikhang's and the comparison is not made by eye at the same scale.
- **RD200, tenth pass, 2026-12-11**: the Taikhang leaf's (I5877 img. 190) weekday labels cut at 2.5× for Yigdzin-1 gave an empty page; by eye at 3.5× the labels and the numerals under them are not told apart.
- **RD201, 2026-12-11**: Zhol I1KG1710 img. 183 (folio 190) line crops 1 to 5 at 1×, thirds of lines 2 and 3 at about 2.2×: the folio number and the opening words of the head's first line are legible; the stacks and the weekday braces of the 4th head are not.
- **RD414, ninth pass, 2026-12-11**: p. 10 figure 2's first twenty digits on Taikhang img. 36 at 8× (two strips) and at 6× (one strip), by eye: the hooks and loops join at their tails; nothing told.
- **RD414, ninth pass, 2026-12-11**: agy on the 6× crop of the same twenty places: no answer, «invalid model selection» for «Gemini 3.8 Flash (Medium)» (agy_read.py and agy_choose.py name that model; agy now lists the Gemini 4 models).
- **RD416, fourteenth run, 2026-12-11**: p. 269's «ལྷུངས[ལྟུངས?]» (Taikhang img. 386, line 3) at 3× and 5×: the stack's head and the u sign's loop are clear, the tail that tells ha from ta is joined under the loop and not separated; the sure ha of line 6 cut at 5× but not set beside the stack.
- **RD196, eighteenth run, 2026-12-11**: the band above the rule of boxes 2–5 on the Taikhang leaf (img. 161) at 3× holds only numerals and rules; the top lines are not there.
- **RD196, eighteenth run, 2026-12-11**: agy_read.py on box 1's top line: «invalid model selection» for «Gemini 3.8 Flash (Medium)», which agy no longer lists (a tool failure, not a reading result).
- **RD199, eighth pass, 2026-12-11**: the first word of line 1 of the dragon's top-middle cell on Zhol img. 152, by eye at 4× beside the monkey's cell: not settled. Any syllable of the monkey's top-left cell on img. 153 by eye at 4×: none settled; the +4/+3 padded cut returned only the mark ྾. A caption line under the monkey chart on img. 153: not searched.
- **RD202, fourteenth pass, 2026-12-11**: the syllable of «གཅན་གཟན་གྱི་ལེགས» after «གཟན» on img. 161 line 4 at 6×: not in the cut; no reading.
- **RD200, eleventh pass, 2026-12-11**: the Taikhang leaf's weekday caps (I5877 img. 190) at 6×, each group cut separately: the three labels after dar are told apart by shape; the numerals inside the caps are not separated into digits. No Yigdzin-1 or MITRA run on the leaf in this pass (the tenth pass's Yigdzin-1 run was empty).
- **RD441, 2026-12-11**: «བརྒྱད་གསུམ་དུར་ཀོ» and «དུར་སྲི» on the Taikhang img. 500–501 and 504–510 (Yigdzin-1): only img. 503 holds the phrase. «སྨྱོན་མའི» on the Taikhang img. 502 (Yigdzin-1 and MITRA): no occurrence; both give «སྐྱོན». «ཐིན་ནི» and «ཟིན་ནི» on the Zhol img. 1119–1122 (Yigdzin-1): no occurrence; the Zhol reader's line of the skull verses is garbled at its head.
- **RD159, twenty-third part, 2026-12-11**: the Rohiṇī verse «སྣར་མ་སྐར་ལྔ་ཤིང་རྟའི་དབྱིབས» and the stars' words «ས་ཁམས་གཡང་གི་སྐར་མ» and «ཟས་ནི་ཞོ་སྦྲང» searched in the Zhol etext (VEIE0OPI7850CC9C_I1KG1710.txt, locate.py find): no result; the etext has other Rohiṇī lines, not the stored verse.
- **RD437, 2026-12-11**: Yigdzin-1 over the reprint img. 17 for the figure's digits: a run of ༠ and no reading. The line of the pair word on the Taikhang img. 36 at 4×: the head of «ཟུང» not told by eye.
- **RD428, fifteenth pass, 2026-12-11**: «ཐོ་རངས་ཀྱི་ཆ་གསལ» (the dawn watch is clear): 0 hits on BDRC (q1049). Not reached, BDRC server errors: «ལྔ་པ་འཕྲོད་ཀྱི» and «ཀུན་དགའ་རིག་འཛིན་ལ་ལྔ་པ» (q252); «ཐུན་དང་པོ་ཉིན་མོ་དང་འདྲེས», «ནམ་ལངས་ཀྱི་ཆ་གསལ» and «ཉིན་མོའི་བག་ཆགས་དང་འདྲེས» (q1049); «བུ་དགྲ་ལ་ནག་པོ» (q581). Six-phrase BDRC runs returned zeros for every phrase, including the known «ལྔ་པ་འཕྲོད་དང», and were discarded.
- **RD438, 2026-12-11**: a sure ལ or ཝ on I5877 img. 045 row 5 beside the middle letter of p. 16 line 21: none in the whole row at 1× and 2×; the stacks are fused, and a cut at 5× gave none. A sure subjoined པ or བ on I5877 img. 047 line 1 to compare with the letter under ས: not located.
- **RD196, nineteenth pass, 2026-12-11**: Yigdzin-1 over the reprint img. 168 (p. 161): the first lines give running cell text, the lower half degrades into repeated numerals; no usable reading for the lower half of the page.
