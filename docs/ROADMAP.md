# Zanshin Calendar — Roadmap

Planned work that is not yet built. [SPEC.md](SPEC.md) describes what the app
does; this file describes what it is meant to do next. When an item is built,
its settled design moves into the SPEC and the entry here is removed.

The rules of the SPEC apply to everything below: no text without a published
source (§8), nothing the app cannot calculate, no `INTERNET` permission (§2).

## By effort

The items below, easiest first. Sizes: **S** a sitting, one or two files;
**M** a few days, new code with its tests; **L** a week or more, touching
most screens or needing a generator in `tools/`; **XL** several weeks,
mostly research or design before any code. The rank counts the work of
building an item, not its prerequisites; "Needs" gives those, so the build
order can differ from the rank: it is under *Blocks*. An item with no use on its own is ranked
with the one that gives it a use. "Later" is not ranked.

| # | Item | Size | Why | Needs |
| --- | --- | --- | --- | --- |
| 1 | T3 Element colours — built 2026-10-09 | S | The day sign moved to the Lunar day section, its element in colour | — |
| 2 | L4 Hosted Weblate | S | The repository is ready (docs/weblate.md); the project, its three components and the review rules are set up on Weblate with the owner's account; the translating itself is outside the code and open-ended | Not before 2026-12-28 (three months of development, for the Libre plan) |
| 3 | L3 Russian — closed 2026-12-02 | S | Translated and passing `CatalogTest`, with the store listing and the language switch; what is left is the owner's read-through on the phone and the fixes it brings | X1–X10, which reword every reading, so the owner reads them once |
| 3 | [L5](#l5) The Russian rewritten by the translation rules — planned 2026-11-21, built 2026-12-02 | L | The Russian is right in its terms and grammar (L3) but often English in Russian words; 10,569 units, about 140,000 words, in thirteen blocks, each handed to the owner by letter | — |
| 4 | T2 The Tibetan page's gaps — built by 2026-10-26 (T2.1–T2.28; D11 and D13 settled 2026-12-02) | L | The page's readings are built, the hour of KP's rule 2 too (T2.4, built 2026-10-10): a work plan of nine items below, T2.1–T2.9 built; then WB above all (T2.10–T2.18): WB's seasons (built), its almanac page (built; it added T2.20 the times within the day (built), T2.21 the month's own entries (built), T2.22 the *dbyangs 'char* entries and twelve links (built), T2.23 the five planets and the *byed rtsis* (built: the eclipses; the rest left out by the owner's rule)), WB's day animals (T2.24, built 2026-10-10), the burning dates (built), the eight classes' and nāgas' strikes, 11/6 (built), hair by date (built), the la's place (built), Russian terms (built) | — |
| 5 | E Election: the best day for a work — built 2026-10-09 | L | E1–E6 built (SPEC §5.13, §5.14, §7.6, §10.8): the day's weighing read across days for one work, best first, with the hours of each month, the works' own rising signs of WB ch. 34 first; on the 旧暦 page the annotations' days for it, unranked (E5) | — |
| 6 | T4 Element calculation, with the T5 settings — built 2026-10-09 | XL | The year of age (SPEC §5.9.1): natal and yearly mewa, trigram and progressed sign by gender, the 24 decisive pebbles with the predictive ones, the sectors, the harsh years, nine-multiples and the mewa's obstacles, all with WB's readings; the gender on each person. Left: what needs the mother's year, a spouse or the dead, and the rules WB leaves unclear (below). Mo is not planned | — |
| 7 | M1 Meditation timer and bell — built 2026-10-09 | M | A screen of its own from the menu (SPEC §10.9): the timer in a foreground service, the mindfulness bell by exact alarms, fixed or random, the bells synthesised | — |
| 8 | U The Tibetan page's UX — built 2026-10-08 to 2026-10-09 (U1–U5) | M | Five small items, all built: the deciding factor named (U2), the combination as one row (U1), the page in weighed / yours / also-today sections (U3), the brief grouped by voices (U4), the hours on the In brief row (U5); no side or tone changes | — |
| 9 | T2.27 WB's days of the twelve links — built 2026-10-15 | S | WB's own reading of each link's day (vol. 2, pp. 351–356), found unread on 2026-10-11: works, directions, illness, remedy; it joins the link's lists | — |
| 10 | A1 Light theme and colour themes — built 2026-10-15: System, Ink, Paper and Night (block 33), Maroon and Sepia (block 38) | L | The palette is one dark `Palette` object, read about 510 times in 20 files, 29 of them in Canvas code; it becomes a theme chosen in Settings, with a light theme and dark and light alternatives, every tone and printed colour kept legible on each; the checks of the review of 2026-10-11 in its section | — (D5 settled 2026-10-11); U8–U18 and X2 first, so the screenshots are retaken once |
| 11 | T2.26 The year's and the month's earth lords — built 2026-10-26 | L | WB's almanac writes them at the head of the year and of each month, and ch. 31's pp. 175–221 are unread; Year and Month tabs, outside the weighing with their remedies (D4, the owner, 2026-10-26) | — |
| 12 | H1–H3 The health screen, and the menu's groups collapsible — built: H1 and H3 2026-10-15, H2 2026-10-26 (H2a 2026-10-22) | L | A screen of its own from the menu, with Tibetan medicine beside WB (Dr. Nida Chenagtsang, trusted by the owner): the element's mansions by the life force (left by T2.19), the la's place, vitality and body, the day's illness readings, then WB's illness reckoning; with it the menu's groups collapsible, closed by default, each remembering its last state (H3, S), since the screen is the first of several that lengthen the menu | T2.27; R1 for H2 |
| 13 | P1–P3 Relatives, the obstacles that need them, the bride's departure — built: P1 and P2 2026-10-15, P3 2026-10-26 | L | The readings T4 left for want of other people's dates, and WB ch. 23's bride's departure, on relatives added to each saved person | P1 first |
| 14 | R The reckonings, a section of their own — R1 built 2026-10-15, the reckonings R2 and R3 by 2026-11-06; what R4 and R5 leave waits on readings | XL | WB's pebble divinations, chapters 20–30, in a menu section as Meditation has; the section is open with the year of age in it (R1), the reckonings one by one follow (R2…) | R1 first; P1 for those that need relatives |
| 15 | U8–U18 The UX review of 2026-10-11 — built 2026-10-11 | M | Eleven small items, each S, none changing a side, a tone or a reading: the sky line as one line, the date picker's jump, the brief's rows in the 旧暦 brief's form, the hours in short form, dots that read, second lines that state the fact, the election's civil dates, the calendar toggle, the two briefs alike, the bell's time picker, a first-run line; all eleven built 2026-10-11, blocks 34 to 37 | — |
| 16 | N1 The morning notice — built 2026-10-16 | S | One notification a day with the brief's tone, reason and hours, on the bell's alarms (SPEC §10.9); SPEC §3 moves it into scope | U11, for the hours' short form |
| 17 | A2 Large font and landscape — built 2026-10-16 | M | The page at font scale 1.5 and 2.0, in landscape and on a tablet: labels at 12 sp least, label columns measured, two columns or a capped width, diagrams that scale | U8–U18 and X2, so the rows and the sheets' label column it measures are final |
| 18 | W1 The widget — built 2026-10-16 | M | A widget in two sizes with the day's tone, its reason and the hours, plain RemoteViews rather than Glance; SPEC §10.6 written | A1 (the theme), U8–U18 (the header and rows), U11 (the hours' short form) |
| 19 | X1–X10 The readings' wording — built 2026-10-11 to 2026-10-18 | L | Every reading of the Tibetan page's sheets in one shape: the ruling first in a paragraph of 20–60 words, the rest as labelled rows in a fixed order, *How it falls* today's line only, boilerplate once, one vocabulary, the verse's headword as an image; the catalog carries rows and `CatalogTest` holds the shape (X1–X2, block 42, built 2026-10-11; X10 and the year sheet, blocks 49 and 57, built 2026-10-16; X5, block 44, built 2026-10-16; X6, block 45, 2026-10-17; X7, X8 and X9, blocks 46 to 48, and X3–X4, block 43, 2026-10-18, the last); 459 readings, family by family, the Russian with each; no side, tone or list changes | — for X1–X2; X1–X2 for the rest; L3's read-through (block 15) waits on all of it, A1 and A2 on X2's sheet |
| 20 | K1–K6 The 旧暦 page after the expert's review of 2026-10-12 (K3 and K5's year sheet built 2026-10-31; K1 done 2026-12-02; K4 waits on D12) | M | The Russian terms by the scholarly literature (K1), the festivals' names she corrected (K2, built 2026-10-14), the old texts behind the readings (K3, her advice: 暦林問答集 over 簠簋内伝), the claims to settle on the sources (K4, with 天一天上 and 歳徳神 as printed today), the direction gods (K5), every row opening as on the Tibetan page (K6, planned 2026-10-14: the solar term with its reading, details and full ring, 2026-10-16, the 干支 rows, the month and year stars, the date and moon); the purpose and the frame are settled (SPEC §7: the printed almanac's set, read by the old texts; her second answer, 2026-10-14) | D8 and D9 settled 2026-10-30 but for their open points (the 十二直's lists, the terms' voice; 金神 and the daily directions, read in RD93–RD94); a paper 高島暦 (D12) |
| 21 | T2.28 Corrections from the readings — built 2026-10-15, the year of age's pebble 2026-10-20, D11's lunar dates 2026-12-02 | S | Five entries the O readings found otherwise on the scan than the app has them: KP's table, ch. 34's marriage and learning, the 9th hair date, Tuesday's saddling, the horse day's witness; three lunar dates settled by the owner 2026-12-02 (D11) | — |
| 22 | U19 Pinned works — built 2026-10-21 | S | The works one cares about first in the Works section, left by U6 as a later item | — |
| 23 | R4 Combining the readings — the match's, the birth's and the year of age's Together built by 2026-10-25; the twenty-one children and the karma reckoning over the match wait on readings (q355, q392) | M | Each reckoning's sections joined by WB's own ladder (the verdict of each aspect, the sets, whose aspect and which part of life, the rule for the whole) into a conclusion read for action, with its remedies; planned 2026-10-20, the readings first | RD18–RD28; block 31 |
| 24 | [C1](#c1) The knowledge pool in layers — the questions and the test built 2026-12-02; the topic files split when next touched | M | The structure of docs/sources/STRUCTURE.md, decided 2026-10-22 and indexed by `tools/sources/kb.py`, applied to the files: the topic files split into corpus files with passage ids, claims and question files, README's index and State column generated from their frontmatter, `SourcesTest` covering the layers; done file by file as each is next touched, and this item closes the remainder | — |
| 25 | R5 The Together everywhere WB sums up — built 2026-10-31 (block 60); the dead's twenty roots and q428's differences left | M | The moment, each of the dead and the illness get a Together atop, by WB's own summing rules, as the birth, the match and the year of age have one (R4); planned 2026-10-27 | RD58; R4 |
| 25 | [R9](#r9) The household round — built 2026-11-05 (block 58) | M | The year of age read for a whole house: each member's deciding pebbles and mewa zigzagged, folded into the god's, people's, house's and enemy's places | Question 258 |
| 26 | R6–R8 Ch. 27's small reckonings: by the year, the rounds by age, and those of the asking time — R6, R7 and R8 built 2026-10-31 (blocks 61–63) | M | What WB gathers at the end of the circles' chapter and the app left out: the four starting points of p. 17, the la's wandering and decline, the grave entered, the end of the womb, the birth by the year's power (R6); the rounds by age of pp. 18–19 (R7); the month for one gone abroad and the reckonings of the asking time, pp. 13–14 and 19 (R8). The meadow's ornament (p. 22) stays out: what the five of a group are is open (question 216), and KD's worked sheet, recomputed, fits its first group only (claims/kd-meadow-sheet-not-reproduced.md) | R6 first |
| 27 | [U22–U26](#u22-26) The third UX review: the common day's first screen — planned 2026-12-12, built 2026-12-13 (blocks 93–95) | M | The common Tibetan day reads as a trading screen: red and green told apart by hue alone (1.33–1.47:1 between them), counters, pills, a filled toggle. Five items by the studies the section names: tones with a shape each and, by D25, without green; the tone beside the numeral; the counts only where they say something; marks that are not buttons; the header and the sky line quieter. No side, tone or reading changes | D25–D28 decided 2026-12-13, the recommended option of each |
| 28 | [U27–U29](#u27-29) The fourth UX review: the day as a leaf — planned and built 2026-12-13 (blocks 96–98) | M | The third review took the colours off the common day and left its forty-odd marks on one screen. Of five front pages built as prototypes the owner chose the leaf and the drawer (D29): the first screen holds the date, the month and year, the day's statement and the hour strip, and everything else stands in a drawer whose edge names the sections; both pages (D30), the In brief row first in the drawer (D31) | D29–D31, decided |
| 29 | [X11–X18](#x11-18) The readings for a beginner — built 2026-12-16 (blocks 99–105); X18's two readers are still to read ten sheets | L | The texts say what the verse says and not what it means: terms, rites and spirits are never explained, five families of the day pages repeat most of their words, and the strongest voices answer in images. A card per term, class texts written once, the day pages reworded, then the reckonings | D32–D36; four small readings |
| 30 | [U30–U35](#u30-35) The fifth UX review: the reckonings and Health — planned 2026-12-17 (blocks 106–109) | L | The Reckonings are a list of eleven in the White Beryl's chapter order, ten of them under one icon, and each opens on up to five screens of rows of one weight; the illness is reckoned unasked for the moment the screen is opened. The front page leads with the year's verdict, each reckoning with its answer and what to do, and an illness is asked about before it is read | D37–D43 decided 2026-12-17, the recommended option of each |
| 31 | [A4](#a4) Multicolour marks — asked and built 2026-12-21 (block 110) | S | The new design's colours (U22, D25: good in the text's colour) suit not everyone; a switch in the Theme dialog gives good back its green on any theme, the shapes kept | D44, decided 2026-12-21 |
| 32 | [M4](#m4) The wheel follows the day — planned and built 2026-12-24 (block 111) | M | The wheel set as a wallpaper is the same every day while the page beside it marks the practice days and festivals; on those days it turns the day's mantra in the day's colours, each to change by hand | D45, decided 2026-12-24; RD449, RD450 for the two new mantras |

## Blocks

The build order, by what each item waits on rather than by its size. A
block is built in one go and is done when each of its items meets its own
"Done when" below. **"Build the next block"** means the lowest-numbered
block not marked built; a built block keeps its number, marked built with
its date, so each prompt stays valid. Each block links to its items;
"Readings" names the readings it waits on (their files, [sources/readings/](sources/readings/)) and "Builds" the blocks
it needs; a new item names its block the same way. A block blocked from outside (14)
moves up as soon as it is unblocked.

| # | Block | Readings | Builds | Prompt |
| --- | --- | --- | --- | --- |
| <a id="block-1"></a>1 | [U1](#u1) + [U3](#u3) — built 2026-10-09 | — | — | Build block 1: U1 and U3, one combination row and the Almanac in weighed, yours and also-today sections. |
| <a id="block-2"></a>2 | [E6](#e6), the "For you" half — built 2026-10-09 | — | — | Build block 2: E6's "For you" half, every work to avoid on the person's enemy weekday and death mansion. |
| <a id="block-3"></a>3 | [U4](#u4) + [U5](#u5) — built 2026-10-09 | — | [1](#block-1) | Build block 3: U4 and U5, the brief grouped by voices and the hours on the In brief row. |
| <a id="block-4"></a>4 | [T3](#t3) Element colours — built 2026-10-09 | — | [1](#block-1); the day element's place is the owner's choice | Build block 4: T3, a place for the day's element on the page and its colour. |
| <a id="block-5"></a>5 | [T2.11](#t2-11) WB's almanac page — built 2026-10-09 | — | — | Build block 5: T2.11, read WB pp. 171–178 on the scan and inventory every entry against the app. |
| <a id="block-6"></a>6 | [T2.15](#t2-15) Hair by date — built 2026-10-09 | — | [5](#block-5) | Build block 6: T2.15, read WB p. 404's washing results and settle the haircut sheet against FPMT. |
| <a id="block-7"></a>7 | [T2.14](#t2-14) The 11th month's 6th — built 2026-10-09 | — | [5](#block-5) | Build block 7: T2.14, read WB p. 226's nine bad days, put them on WB's day and remove Rabten's festival. |
| <a id="block-8"></a>8 | [T2.13](#t2-13) The eight classes and the nāgas — built 2026-10-09 | — | [5](#block-5) | Build block 8: T2.13, read WB pp. 226–235 and build the eight classes' and nāgas' strikes and turnings. |
| <a id="block-9"></a>9 | [E1](#e1) + [E2](#e2) + [E3](#e3), with [E6](#e6)'s election half — built 2026-10-09 | — | [2](#block-2) | Build block 9: the election, E1 engine, E2 screen and E3 hours, with E6's election half. |
| <a id="block-10"></a>10 | [E5](#e5) The 旧暦 election — built 2026-10-09 | — | [9](#block-9) | Build block 10: E5, the 旧暦 election on E2's screen, unranked. |
| <a id="block-11"></a>11 | [E4](#e4) The works' own rising signs — built 2026-10-09 | — | [9](#block-9) | Build block 11: E4, read WB ch. 34's rising signs for each work and build them as the work's own hours. |
| <a id="block-12"></a>12 | [M1](#m1) Meditation timer and bell — built 2026-10-09 | — | — | Build block 12: M1, the meditation timer and the periodic bell. |
| <a id="block-13"></a>13 | [T4](#t4) + [T5](#t5) Element calculation and gender — built 2026-10-09 | — | — | Build block 13: T4 with T5, the element calculation and the gender setting. |
| <a id="block-14"></a>14 | [T2.4](#t2-4)'s reading half + [T2.9](#t2-9) — built 2026-10-10 ([T2.9](#t2-9) 2026-10-09) | — | — (the lent scans are read with the owner's account, `tools/sources/archive_lend.py`) | Build block 14: T2.4's reading half and T2.9, from the borrowed scans. |
| <a id="block-15"></a>15 | [L3](#l3) Russian read-through — the project's read-through built 2026-10-10; the owner's on the phone open | — | The blocks before it that change wording, [42](#block-42)–[51](#block-51) above all | Build block 15: L3, fix what my Russian read-through on the phone found. |
| <a id="block-16"></a>16 | [L4](#l4) Hosted Weblate | — | [15](#block-15); not before 2026-12-28 | Build block 16: L4, set up Hosted Weblate as docs/weblate.md says. |
| <a id="block-17"></a>17 | [T2.20](#t2-20) The times within the day — built 2026-10-09 | — | — | Build block 17: T2.20, read WB ch. 15 on the sun's terms, then build the second mansion, the skipped yoga, Viṣṭi's span and the sun's terms. |
| <a id="block-18"></a>18 | [T2.21](#t2-21) The month's own entries — built 2026-10-10 | — | — | Build block 18: T2.21, read WB's black months, the month's length, the weekday's rise by month, eclipses and seasonal signs, and build what is calculable. |
| <a id="block-19"></a>19 | [T2.22](#t2-22) The *dbyangs 'char* entries and the twelve links — built 2026-10-10 | — | [17](#block-17) | Build block 19: T2.22, read the *dbyangs 'char*'s rules and the twelve links' and write them on the day as WB's almanac does. |
| <a id="block-20"></a>20 | [T2.23](#t2-23) The five planets and the *byed rtsis* — built 2026-10-10, re-scoped by the owner's rule and accepted | — | — | Build block 20: T2.23, the five planets by Janson and the *byed rtsis* by WB, in the month's heading. |
| <a id="block-21"></a>21 | [U6](#u6) The page in the order of strength — built 2026-10-09 | — | [3](#block-3) | Build block 21: U6, the hours above the brief, the works' verdicts apart from the Almanac, only the deciding voice's dot solid. |
| <a id="block-22"></a>22 | [T2.24](#t2-24) The day animals by WB — built 2026-10-10 | — | — | Build block 22: T2.24, read WB's results of the twelve day animals on the scan and join them to the day animal's lists. |
| <a id="block-23"></a>23 | [T2.25](#t2-25) The Lunar day section by use — built 2026-10-10, released as 2.4.1 | — | — | Build block 23: T2.25, keep in the Lunar day section only what can be used or weighed, the hundred feet in Your day. |
| <a id="block-24"></a>24 | [T2.27](#t2-27) WB's days of the twelve links — built 2026-10-15 | [RD1](sources/readings/rd1.md) | [42](#block-42), the shape its readings are written in | Build block 24: T2.27, join WB's days of the twelve links (RD1) to the day's link. |
| <a id="block-25"></a>25 | [T2.26](#t2-26) The year's and the month's earth lords — built 2026-10-26 | [RD2](sources/readings/rd2.md), [RD3](sources/readings/rd3.md), [RD4](sources/readings/rd4.md), [RD5](sources/readings/rd5.md), [RD6](sources/readings/rd6.md) | [42](#block-42), the shape its readings are written in ([D4](#t2-26) settled 2026-10-26) | Build block 25: T2.26, the Year and Month tabs from RD2–RD6, outside the weighing with their remedies as D4 says. |
| <a id="block-26"></a>26 | [H1](#h1) The health screen + [H3](#h3) The menu's groups collapsible — built 2026-10-15 ([D14](#h1) decided the same day) | [RD1](sources/readings/rd1.md), [RD7](sources/readings/rd7.md), [RD8](sources/readings/rd8.md), [RD9](sources/readings/rd9.md), [RD10](sources/readings/rd10.md) | [42](#block-42), the shape its readings are written in | Build block 26: H1, the Health screen from RD1 and RD7–RD10, with the element's mansions, and H3, the menu's groups collapsible, closed by default, each remembering its last state. |
| <a id="block-27"></a>27 | [P1](#p1) Relatives — built 2026-10-15 | [RD13](sources/readings/rd13.md), [RD14](sources/readings/rd14.md), [RD15](sources/readings/rd15.md), [RD16](sources/readings/rd16.md) | — | Build block 27: P1, the relatives of each saved person. |
| <a id="block-28"></a>28 | [R1](#r) The Reckonings section — built 2026-10-15 | [RD11](sources/readings/rd11.md) | — | Build block 28: R1, open the Reckonings section from RD11's inventory, with the year of age moved into it. |
| <a id="block-29"></a>29 | [P2](#p2) The natal trigram and the obstacles — built 2026-10-15 | [RD13](sources/readings/rd13.md), [RD14](sources/readings/rd14.md) | [27](#block-27), [28](#block-28) | Build block 29: P2, the natal trigram and the spouses' and the dead's obstacles. |
| <a id="block-30"></a>30 | [P3](#p3) The bride's departure — built 2026-10-26 | [RD15](sources/readings/rd15.md), [RD3](sources/readings/rd3.md) | [25](#block-25), [27](#block-27) | Build block 30: P3, the bride's departure for a couple, from RD15. |
| <a id="block-31"></a>31 | [R2](#r)… The reckonings one by one — the birth's parts R2a–R2l (the year's nature, body, mewa, aspects, glory and misfortune, line of births, rise and decline, raising, the precious pebbles) and the marriage match's points R3a–R3m built 2026-10-19; the release build checked over them the same day; R3n–R3q (the hidden and the deeper hidden, the siblings' number, the couple's bad-year pebble, the kinds of wife) built 2026-10-22; R2m the hundred pebbles, R2n the dead's time of death and R2o the moment's trigram and mewa built 2026-10-22; R2z the moment built whole 2026-10-27 | [RD12](sources/readings/rd12.md), [RD13](sources/readings/rd13.md), [RD15](sources/readings/rd15.md), [RD16](sources/readings/rd16.md), [RD17](sources/readings/rd17.md), each for its reckoning | [28](#block-28); [27](#block-27) for those that need relatives | Build block 31: the next reckoning of R1's list. |
| <a id="block-32"></a>32 | [H2](#h2) The illness reckoning — built: H2a, the elements' illnesses, 2026-10-22; H2b–H2g, the reckoning itself, 2026-10-26 (the moment of falling ill, the five pebbles, the nineteen, the year, the household, the board of the fifteen starting points), with stated choices where the texts are silent (SPEC §5.9.8); left out: the nine classes (229), the masters' reckonings off the board, the verdict on death, the pillow-guard (359), the rites for aspects in decline | [RD12](sources/readings/rd12.md), [RD8](sources/readings/rd8.md), [RD22](sources/readings/rd22.md), [RD41](sources/readings/rd41.md), [RD52](sources/readings/rd52.md) | [26](#block-26), [28](#block-28) | Build block 32: H2, the illness reckoning on the Health screen, from RD12. |
| <a id="block-33"></a>33 | [A1](#a1) Light theme and colour themes, the first four — built 2026-10-15 | — | [34](#block-34), [42](#block-42), so the screenshots are retaken once | Build block 33: A1, the palette as a theme chosen in Settings: System, Ink (the default), Paper and Night, with the review's checks, the light screen first. |
| <a id="block-34"></a>34 | [U8](#u8) + [U12](#u12) + [U13](#u13) + [U15](#u15) + [U16](#u16) + [U18](#u18) — the day page — built 2026-10-11 | — | — | Build block 34: the day page's review items, the sky line as one line, dots that read, second lines that state the fact, the calendar toggle, the two briefs alike and the first-run line. |
| <a id="block-35"></a>35 | [U9](#u9) + [U17](#u17) — the pickers — built 2026-10-11 | — | — | Build block 35: U9 and U17, the date picker's year and month jump and the bell's time picker. |
| <a id="block-36"></a>36 | [U10](#u10) + [U11](#u11) — the brief's rows and the hours in short form — built 2026-10-11 | — | — | Build block 36: U10 and U11, the Tibetan brief's rows in the 旧暦 brief's form and the hours row in short form. |
| <a id="block-37"></a>37 | [U14](#u14) The election's civil dates — built 2026-10-11 | — | — | Build block 37: U14, the civil day in every cell of the election's grid and the voices line only where a voice stands beside the deciding one. |
| <a id="block-38"></a>38 | [A1](#a1) Maroon and Sepia — built 2026-10-15 | — | [33](#block-33) | Build block 38: A1's Maroon and Sepia, Maroon with its own accent pair and tone set. |
| <a id="block-39"></a>39 | [N1](#n1) The morning notice — built 2026-10-16 | — | [36](#block-36) | Build block 39: N1, the morning notice on the bell's alarms, with the hours in U11's short form. |
| <a id="block-40"></a>40 | [A2](#a2) Large font and landscape — built 2026-10-16 | — | [34](#block-34), [36](#block-36), [42](#block-42) (the sheets' label column) | Build block 40: A2, the page at font scale 1.5 and 2.0, in landscape and on a tablet. |
| <a id="block-41"></a>41 | [W1](#w1) The widget — built 2026-10-16 | — | [33](#block-33), [34](#block-34), [36](#block-36) | Build block 41: W1, the widget in two sizes, in the app's theme. |
| <a id="block-42"></a>42 | [X1](#x1) + [X2](#x2) The shape of a reading, and rows in the catalog — built 2026-10-11, with the lesser black day's example and rule 2's 20-word floor; the examples read by the owner 2026-10-11 | — | — | Build block 42: X1 and X2, the shape rule in SPEC §8.1 with its three examples, the catalog's rows on the sheet and `CatalogTest` holding the shape. |
| <a id="block-43"></a>43 | [X3](#x3) + [X4](#x4) The lunar dates, the weekdays and the goddesses' days — built 2026-10-18, dates 1 and 6 changed by D11 on 2026-12-02 | — | [42](#block-42), [50](#block-50) (D11 for dates 1, 3 and 6) | Build block 43: X3 and X4, the 30 lunar dates, the 7 weekdays and the 8 goddesses' days in the shape, with their Russian. |
| <a id="block-44"></a>44 | [X5](#x5) The combination and the special days — built 2026-10-16 | — | [42](#block-42) | Build block 44: X5, the named combinations, the element pairs, the special days, the burning date and the Vajra Treatise's days in the shape, with their Russian. |
| <a id="block-45"></a>45 | [X6](#x6) The yogas, the karaṇa and the mansions — built 2026-10-17 | — | [42](#block-42) | Build block 45: X6, the yogas, the karaṇa and the mansions in the shape, with their Russian. |
| <a id="block-46"></a>46 | [X7](#x7) The earth lords, Rāhu and the month's entries — built 2026-10-18 | — | [42](#block-42), [50](#block-50) | Build block 46: X7, the earth lords, Rāhu's courses and the month's entries in the shape, each *How it falls* row the shown day's line, with their Russian. |
| <a id="block-47"></a>47 | [X8](#x8) Your day — built 2026-10-18 | — | [42](#block-42) | Build block 47: X8, Your day's readings in the shape, the app's mechanics left to the notes, with their Russian. |
| <a id="block-48"></a>48 | [X9](#x9) The hours panel — built 2026-10-18 | — | [42](#block-42) | Build block 48: X9, the hours panel's readings in the shape, with their Russian. |
| <a id="block-49"></a>49 | [X10](#x10) The rest — built 2026-10-16 | — | [42](#block-42) | Built ahead of 43–48 at the owner's word: the astrologer spirit, the date's mewa and the haircut in the shape, X10's allowance line deleted. (The year sheet went with Y1, block 57.) |
| <a id="block-50"></a>50 | [T2.28](#t2-28) Corrections from the readings — built 2026-10-15, D11's lunar dates and D13 on 2026-12-02; the year of age's predictive pebble (RD18, D16) built 2026-10-22; the match's entries built with block 31 (R3n–R3q); point 10's month and day and the orphaning month built 2026-11-05; the moment's fighting mewa (RD145) built 2026-12-02 | [O1](sources/readings/o1.md), [O2](sources/readings/o2.md), [O3](sources/readings/o3.md), [O7](sources/readings/o7.md), [O8](sources/readings/o8.md) | — | Build block 50: T2.28, the corrections the O readings found: KP's table, ch. 34's marriage and learning, the 9th hair date, Tuesday's saddling, the horse day's witness; the lunar dates 1, 3 and 6 once D11 is settled. |
| <a id="block-51"></a>51 | [K1](#k1) The 旧暦 terms by the literature (K2 built 2026-10-14) — built 2026-10-19; D15 settled 2026-12-02 | K1's reading (kyureki.md) | — | Build block 51: K1, the Russian terms by the literature. |
| <a id="block-52"></a>52 | [K4](#k4)… The 旧暦 claims one by one — 二十七宿, the red writing and the 六曜 settled 2026-10-19 | K4's, each for its claim | — (D12 for 天一天上 and the 選日/下段 check) | Build block 52: the next K4 claim whose reading is in kyureki.md. |
| <a id="block-53"></a>53 | [K3](#k3) The old texts behind the 旧暦 readings, in order — D8 settled 2026-10-30, built 2026-10-31; the 十二直's lists and the solar terms 2026-12-02 | K3-R, the 暦林問答集 (kyureki.md) | — | Build block 53: K3 as D8 settled it: the 暦林問答集 first in SPEC §8.1, §64's ranking in §7.5 and the election, 日遊's wording, the 三箇の悪日 kept from the 簠簋内伝. |
| <a id="block-54"></a>54 | [K5](#k5) The direction gods — D9 settled 2026-10-30: a year sheet, built 2026-10-31; 金神 and the daily 天一 row decided and built the same day | [RD92](sources/readings/rd92.md); [RD93](sources/readings/rd93.md), [RD94](sources/readings/rd94.md) for 金神 and the daily rows | [53](#block-53) (D9's open points: 金神, the daily directions) | Build block 54: K5, the year sheet of the 八将神 from the 恵方 row, from RD92; 金神 and the daily directions as the owner decides on RD93 and RD94. |
| <a id="block-56"></a>56 | [K6](#k6) Every 旧暦 row opens — built 2026-10-18 | K6-R, the 24 terms' readings (kyureki.md) | — | Build block 56: K6, a sheet for the solar term from K6-R with its reading, details and the full ring, balloons on the 干支 rows and on the date and moon, the month and year stars opening their own sheets. |
| <a id="block-55"></a>55 | [U19](#u19) Pinned works — built 2026-10-21 | — | — | Build block 55: U19, pinned works in the Works section, with a chooser and a preference. |
| <a id="block-57"></a>57 | [Y1](#y1) The year of age read for action — built 2026-10-16 | WB vol. 1, ch. 25, pp. 440–442, the twelve stages' spirits and rites (read in the block, health.md) | — | Built: Y1, the year sheet in the shape with its remedies as rows, what matters most, the stages named as the energy's. |
| <a id="block-58"></a>58 | [R4](#r) Combining the readings: each reckoning's verdicts, its sets read whole, what to do — the match's Together built 2026-10-22; open questions 184–185 answered 2026-10-22 (the hundred's board from KD vol. 3, pp. 716–718; no count of a child's conditions in any text) and the birth's Together built the same day, its twenty-one children not named; the year of age's Together built 2026-10-25 by D17 (the four classes gathered, its obstacles graded by Mipham's meetings); the household round built 2026-11-05 as [R9](#r9) | [RD18](sources/readings/rd18.md), [RD19](sources/readings/rd19.md), [RD20](sources/readings/rd20.md), [RD21](sources/readings/rd21.md), [RD23](sources/readings/rd23.md), [RD24](sources/readings/rd24.md), [RD25](sources/readings/rd25.md), [RD26](sources/readings/rd26.md), [RD27](sources/readings/rd27.md), [RD28](sources/readings/rd28.md), [RD29](sources/readings/rd29.md); [RD22](sources/readings/rd22.md) with H2 | [31](#block-31) | Build block 58: R4, a Together part atop each reckoning built, from RD18–RD28: the verdicts, the sets, whose aspect and which part of life, the rule for the whole and the remedies gathered. |
| <a id="block-59"></a>59 | [A3](#a3) Glyphs of their own for the works their family draws badly — built 2026-10-25 | — | — | Built: A3, `CueGlyphs.WORK`, 53 works with glyphs of their own in the breakdown and the election. |
| <a id="block-60"></a>60 | [R5](#r) The Together everywhere WB sums up: the moment, the dead, the illness — built 2026-10-31; the dead's general verdict over its twenty roots and a class for q428's differences left | [RD58](sources/readings/rd58.md) | [58](#block-58) | Build block 60: R5, a Together section atop the moment, atop each of the dead and under the illness's first row, by WB's summing rules as RD58 reads them, the remedies below gathered; the thirty and the circles keep none. |
| <a id="block-61"></a>61 | [R6](#r6) Ch. 27's small reckonings by the year — built 2026-10-31 | — (read: RD38, RD51, RD89, RD90) | [28](#block-28) | Build block 61: R6, the small reckonings of ch. 27 pp. 16–17 and 20 in a view of their own, stepped by year: the four starting points of p. 17, the la's wandering and decline, the grave entered, the end of the womb, the birth by the year's power. |
| <a id="block-62"></a>62 | [R7](#r7) The rounds by age of pp. 18–19 — built 2026-10-31 | — (read: RD38, RD51, RD90) | [61](#block-61) | Build block 62: R7, the rounds by age of ch. 27 pp. 18–19 in the small reckonings, the man's or the woman's: their cuts and the signs as printed. |
| <a id="block-63"></a>63 | [R8](#r8) The reckonings of the time of asking — built 2026-10-31 | — (read: RD38, RD51) | [62](#block-62) | Build block 63: R8, Brahmā's month for one gone abroad and the signs of the time of asking (ch. 27 pp. 13–14, 19) on the moment's view. |
| <a id="block-64"></a>64 | [M2](#m2) The prayer wheel: a screen and a live wallpaper — built 2026-11-04 | — (the mantras: claims/wheel-mantras.md) | [M1](#m1) | Build block 64: M2, the prayer wheel on a screen of its own and as a live wallpaper. |
| <a id="block-65"></a>65 | [M2](#m2) Counter-clockwise for a line of one's own — built 2026-11-05 | — | [64](#block-64) | Build block 65: a switch under "Your own", off by default, turning the wheel counter-clockwise, with the owner's caution beside it. |
| <a id="block-72"></a>72 | [R2](#r) The clan taken out of the app — done 2026-11-06 | — | — | Done: the person's clan, the special pebble and what cuts the father removed; only Tibetans have a clan (the owner). |
| <a id="block-73"></a>73 | [S2](#s2) Read a dream: the watch of the night, the images, the dreamer ill — built 2026-11-11 | [RD207](sources/readings/rd207.md)–[RD212](sources/readings/rd212.md), [RD215](sources/readings/rd215.md), [RD216](sources/readings/rd216.md), [RD387](sources/readings/rd387.md)–[RD390](sources/readings/rd390.md), [RD405](sources/readings/rd405.md) ([RD214](sources/readings/rd214.md) beside) | — | Built: S2, "Read a dream" in the Reckonings and from the moment's signs (SPEC §5.9.11, §10.11): the night before the day with its part as chips or a clock time on four equal quarters, only the dawn dream read, 94 images in a grouped, searchable picker, each tradition's verdict under its heading, one Remedy row, "The dreamer is ill" with the Four Tantras' rule and rows; no net verdict, no fruit date or span. |
| <a id="block-74"></a>74 | [L5](#l5) Pilot: the screens read every day, and the catalog's vocabulary — built 2026-11-21 | — | — | Built: L5, the Russian of block 74 of `tools/ru_plan.toml`. Of 1,503 units (5,900 words: the interface of the day page, the hours, the 旧暦 page, the menu, the notice, the widgets, the election; the catalog's `wording`, row labels, works and their families) 40 were rewritten: 24 interface strings, 16 list wordings and works, among them «изготовление подношений» for "making offerings". The vocabulary kept (D1). `ru_check --block 74` clean, the tests green, the brief, the hours sheet and the election read on the emulator in Russian; the owner approved the letter on 2026-11-21 with no corrections, so no new rule went into `docs/translation-style.md`. |
| <a id="block-75"></a>75 | [L5](#l5) The rest of the interface — built 2026-11-25 | — | [74](#block-74) | Built: L5, the Russian of block 75 of `tools/ru_plan.toml` rewritten as L5 says, with the owner's single choices (translation-style.md S3), approved 2026-11-25. 930 units, 5,400 words: every other screen's strings. |
| <a id="block-76"></a>76 | [L5](#l5) The Tibetan day's readings — built 2026-11-25 | — | [74](#block-74) | Built: L5, the Russian of block 76 of `tools/ru_plan.toml` rewritten as L5 says, with the owner's single choices (translation-style.md S3), approved 2026-11-25. 1,470 units, 16,800 words: dates, weekdays, mansions, yogas, karaṇas, special days, festivals, links, harsh days, combinations, hours, months, Rāhu, the hundred feet, haircut and building. |
| <a id="block-77"></a>77 | [L5](#l5) The earth lords — built 2026-11-25 | — | [74](#block-74) | Built: L5, the Russian of block 77 of `tools/ru_plan.toml` rewritten as L5 says, with the owner's single choices (translation-style.md S3), approved 2026-11-25. 521 units, 10,400 words: of the day, the month and the year. |
| <a id="block-78"></a>78 | [L5](#l5) The 旧暦's readings — built 2026-11-25 | — | [74](#block-74) | Built: L5, the Russian of block 78 of `tools/ru_plan.toml` rewritten as L5 says, with the owner's single choices (translation-style.md S3), approved 2026-11-25. 390 units, 3,300 words: bands, selected days, solar terms, festivals, directions. |
| <a id="block-79"></a>79 | [L5](#l5) Health and the illness reckoning — built 2026-11-25 | — | [74](#block-74) | Built: L5, the Russian of block 79 of `tools/ru_plan.toml` rewritten as L5 says, with the owner's single choices (translation-style.md S3), approved 2026-11-25. 800 units, 15,200 words. |
| <a id="block-80"></a>80 | [L5](#l5) The year of age, the birth and the household — built 2026-11-25 | — | [74](#block-74) | Built: L5, the Russian of block 80 of `tools/ru_plan.toml` rewritten as L5 says, with the owner's single choices (translation-style.md S3), approved 2026-11-25. 1,268 units, 22,700 words. |
| <a id="block-81"></a>81 | [L5](#l5) The marriage match — built 2026-11-25 | — | [74](#block-74) | Built: L5, the Russian of block 81 of `tools/ru_plan.toml` rewritten as L5 says, with the owner's single choices (translation-style.md S3), approved 2026-11-25. 289 units, 5,500 words. |
| <a id="block-82"></a>82 | [L5](#l5) The circles, the starting points and the small reckonings — built 2026-11-25 | — | [74](#block-74) | Built: L5, the Russian of block 82 of `tools/ru_plan.toml` rewritten as L5 says, with the owner's single choices (translation-style.md S3), approved 2026-11-25. 1,027 units, 16,900 words. |
| <a id="block-83"></a>83 | [L5](#l5) The dead — built 2026-11-25 | — | [74](#block-74) | Built: L5, the Russian of block 83 of `tools/ru_plan.toml` rewritten as L5 says, with the owner's single choices (translation-style.md S3), approved 2026-11-25. 565 units, 10,200 words. |
| <a id="block-84"></a>84 | [L5](#l5) The bride's going — built 2026-11-25 | — | [74](#block-74) | Built: L5, the Russian of block 84 of `tools/ru_plan.toml` rewritten as L5 says, with the owner's single choices (translation-style.md S3), approved 2026-11-25. 475 units, 9,600 words. |
| <a id="block-85"></a>85 | [L5](#l5) The present moment and the dreams — built 2026-11-25 | — | [74](#block-74) | Built: L5, the Russian of block 85 of `tools/ru_plan.toml` rewritten as L5 says, with the owner's single choices (translation-style.md S3), approved 2026-11-25. 1,320 units, 17,800 words. |
| <a id="block-86"></a>86 | [L5](#l5) What is left, and L3 closed — built 2026-12-02 | — | [74](#block-74)–[85](#block-85) | Build block 86: L5, the Russian of block 86 of `tools/ru_plan.toml` rewritten as L5 says. The families no other block takes (11 units today), then the owner's read of the app in Russian on the phone, which closes [L3](#l3). |
| <a id="block-87"></a>87 | [T6.1](#t6-1) The practice-day frames painted, and release 3.5 — built 2026-11-22 | — | — | Built: T6.1 and release 3.5 (versionCode 20); the six large frames accepted by the owner on 2026-11-22, store shots 12–14 for a practice day and a common day of each calendar. Was: Build block 87: T6.1, the frames of the practice days painted by Gemini 4 Neon in the Tibetan manner, shown to the owner, then built into the page as T6.1 says; then release 3.5 (versionCode 20): the practice days and the L5 Russian of block 74 since 3.4, with the changelog drafted in the work state of 2026-11-21. |
| <a id="block-88"></a>88 | [T6.2](#t6-2) The festival frames painted — built 2026-11-24 | [RD408](sources/readings/rd408.md) | [87](#block-87) | Build block 88: T6.2, the eleven festival frames painted by Gemini (machine rule 15, the `paint` skill) by the motifs RD408 confirmed, shown to the owner, then built into the Tibetan page's festival headline as T6.2 says. |
| <a id="block-89"></a>89 | [T6.3](#t6-3) The 旧暦 festival frames painted — built 2026-11-27 | [RD409](sources/readings/rd409.md) | [87](#block-87) | Built: the nine frames, accepted by the owner on 2026-11-26, released in 3.6 (versionCode 21). Was: Build block 89: T6.3, the nine 旧暦 festival frames painted by Gemini in the manner of ukiyo-e (machine rule 15, the `paint` skill) by the motifs RD409 confirmed, shown to the owner, then built into the 旧暦 page's festival headline as T6.3 says; `FestivalGlyph` removed once block 88 is in. |
| <a id="block-90"></a>90 | [T6.4](#t6-4) The days of the Nyingma and Kagyu schools and of the owner's lineages — days built 2026-11-24, frames 2026-11-27 | [RD410](sources/readings/rd410.md), [RD411](sources/readings/rd411.md) | [88](#block-88) | Built: the five days and their frames, Saga Dawa repainted, released in 3.6 (versionCode 21). Was: Build block 90: T6.4, the festival list of SPEC §5.7 extended by the days RD410 and RD411 confirm and the owner chooses, each with its reading from the pool, and a frame painted for each as T6.2's (machine rule 15, the `paint` skill), shown to the owner. |
| <a id="block-91"></a>91 | [T6.5](#t6-5) Frames for the 旧暦 page's other great days — built 2026-11-27 | [RD412](sources/readings/rd412.md), [RD413](sources/readings/rd413.md) | [89](#block-89) | Built: the deities' yearly days and their eleven frames, released in 3.6 (versionCode 21). Was: Build block 91: T6.5, frames for 節分 and the two 彼岸 and for the days RD412 and RD413 found and the owner chose (Inari, Daikoku, Fudō, Jizō, Kannon, Amida, the Prajñāpāramita, 夏越の祓), each new day with its reading from the pool, painted in T6.3's ukiyo-e hand (machine rule 15, the `paint` skill), shown to the owner. |
| <a id="block-92"></a>92 | [M3](#m3) The wheel's colours as pairs: dark, light and the five elements — planned 2026-12-08, built 2026-12-14 | — (the elements' colours: T3, Berzin 4) | [64](#block-64) | Build block 92: M3, the prayer wheel's script and ground chosen as one of seventeen pairs in three groups (dark, light, five elements), each swatch ཨོཾ on its ground, M2's choices carried over, the wallpaper telling Android its colours for dark text on light grounds. |
| <a id="block-93"></a>93 | [U22](#u22) Tones told apart without colour — built 2026-12-13 | — | D25 | Built: a shape for each tone, the strips' half-height cue, good the text colour (D25 a). Was: Build block 93: U22, a shape for each tone and a second cue on the hour strip, with the palette D25 decides; the shapes shown to the owner on a sheet first. |
| <a id="block-94"></a>94 | [U23](#u23) + [U24](#u24) The tone beside the numeral, the counts where they say something — built 2026-12-13 | — | [93](#block-93); D26, D27 | Built: the tone by the numeral (D27 a), the count against it in words only on the days that run against it (D26 a). Was: Build block 94: U23 and U24, the day's tone beside the numeral and the In brief counts as D26 decides. |
| <a id="block-95"></a>95 | [U25](#u25) + [U26](#u26) Marks that are not buttons, the header and the sky line — built 2026-12-13 | — | [93](#block-93); D28 for the toggle | Built: "decides", "begins today" and the repeated day's tag as text, the toggle as tabs (D28 a), the noon's altitude in the balloon. Was: Build block 95: U25 and U26, "decides" and "begins today" as plain text, the toggle as D28 decides, the noon's altitude in the balloon. |
| <a id="block-96"></a>96 | [U27](#u27) The leaf and the drawer: the page's frame — built 2026-12-13 | — | D29, D31 | Built: `PageColumns` in one column a leaf with a drawer over its foot, the sections' names on its edge, one drawer for the pager's days. Was: Build block 96: U27. |
| <a id="block-97"></a>97 | [U28](#u28) The Tibetan leaf — built 2026-12-13 | — | [96](#block-96) | Built: the numeral, the month and year on one line, the tone, the strip and the present period's line; the In brief row first in the drawer. Was: Build block 97: U28. |
| <a id="block-98"></a>98 | [U29](#u29) The 旧暦 leaf — built 2026-12-13 | — | [96](#block-96); D30 | Built: the numeral, the moon by the month, the 六曜 as the statement, the solar term on the day it begins; the In brief row and the term's box first in the drawer. Was: Build block 98: U29. |
| <a id="block-99"></a>99 | [X11](#x11) The measure and the rule — built 2026-12-16 | — | D32–D35 | Built: `tools/text_audit.py`, the form in SPEC §8.1, the repetition ceiling in `CatalogTest`. Was: Build block 99: X11, tools/text_audit.py, the form of a reading for a beginner in SPEC §8.1 and the repetition ceiling in CatalogTest. |
| <a id="block-100"></a>100 | [X12](#x12) The cards — built 2026-12-16 | A, B for the rites and spirits | [99](#block-99) | Built: by D33 one line always under the title, 25 families' `about.*`, and 34 rites' and spirits' `word.*` at the sheet's foot. Was: Build block 100: X12, a card per term opened from the sheet, the calendar terms first. |
| <a id="block-101"></a>101 | [X13](#x13) Written once — built 2026-12-16 | — | [99](#block-99), [100](#block-100) for the la | Built: the dates, mansions and lodges composed from class texts, one bracket to a sheet, the omens folded. Was: Build block 101: X13, the lunar dates, mansions, lodges and Rāhu's months composed from class texts; one bracket per sheet and the omens folded. |
| <a id="block-102"></a>102 | [X14](#x14) The strongest voices in plain words — built 2026-12-16 | C, D | [101](#block-101) | Built: the combinations, pairs, yogas, weekdays, mansions, special days and periods reworded from the Tibetan. Was: Build block 102: X14, the combinations, pairs, yogas, weekdays, mansions, special days, periods and links rewritten from the Tibetan. |
| <a id="block-103"></a>103 | [X15](#x15) Fragments and notes — built 2026-12-16 | A, C, D | [100](#block-100) | Built: the weekdays' and dates' fragments whole phrases, eleven notes of the day pages cut. Was: Build block 103: X15, every fragment a whole phrase, every note over 60 words cut. |
| <a id="block-104"></a>104 | [X16](#x16) The 旧暦 page — built 2026-12-16 | — | [99](#block-99), [101](#block-101) | Built: the stations, lodges, stars, markers and selected days. Was: Build block 104: X16, the stations, lodges, stars, markers and selected days in the 六曜's manner. |
| <a id="block-105"></a>105 | [X17](#x17) The reckonings — built 2026-12-16 | A, B | [99](#block-99)–[104](#block-104); D36 | Built: some 190 families with their line under the title, crossed readings composed, 36 words explained, eleven long notes cut. Was: Build block 105: X17, the reckonings' readings, section by section, the most repeated first. |
| <a id="block-106"></a>106 | [U30](#u30) + [U31](#u31) The Reckonings' front page, and what is missing asked for where it is missing — built 2026-12-19 | — | — (D37, D42, D43 decided) | Build block 106: U30 and U31, the front page with the year first, the family and what happened under it, each row with its verdict, and a missing birth year asked for from its own row. **Not done until** looked at in large text, landscape and Russian ([the screens to look at](#u30-35-looks)). |
| <a id="block-107"></a>107 | [U32](#u32) + [U33](#u33) One form for every reckoning, the year first, with its counts gathered into it — built 2026-12-19 | — | [106](#block-106) (D38, D39 decided) | Build block 107: U32 on the year of age and U33, the answer, what to do, what to watch, the sections folded, the workings last, and the circles, the starting points and the small reckonings opened from the year. **Not done until** looked at in large text, landscape and Russian ([the screens to look at](#u30-35-looks)). |
| <a id="block-108"></a>108 | [U32](#u32) The form on the birth, the match, the household, the dead and the moment | — | [107](#block-107) and [the check with people](#u30-35) (D39, D41 decided) | Build block 108: U32 on the other five, the birth first. **Not done until** looked at in large text, landscape and Russian ([the screens to look at](#u30-35-looks)). |
| <a id="block-109"></a>109 | [U34](#u34) + [U35](#u35) The illness asked before it is read, and Health on one page — built 2026-12-19 | — | [107](#block-107) (D40 decided) | Build block 109: U34 and U35, who fell ill and when before any reading, and the Health screen without its tabs. **Not done until** looked at in large text, landscape and Russian ([the screens to look at](#u30-35-looks)). |
| <a id="block-110"></a>110 | [A4](#a4) Multicolour marks — built 2026-12-21 | — | — (D44 decided) | Built: the switch under the themes, each theme's green kept as `green`, the widget and the swatches following it. Was: Build block 110: A4. |
| <a id="block-111"></a>111 | [M4](#m4) The wheel follows the day: the practice days' and festivals' mantras and colours — planned and built 2026-12-24 | RD449 (the ḍākinīs' mantra), RD450 (Amitābha's) | [92](#block-92) (D45 decided) | Build block 111: M4, a switch that lets the wheel take the day's mantra and colours on the practice days and the festivals of the Buddha, the Guru and the protectors, with one switch each for the wallpaper and the screen, every day's mantra and colours to change by hand, and the days' pairs as a fourth group of colours. |
| <a id="block-71"></a>71 | [R2](#r) Who does not handle the corpse — built 2026-11-06 | — (read: RD33) | [31](#block-31) | Built: p. 93's offices by the mewa and the trigram of death. |
| <a id="block-70"></a>70 | [R2](#r) The death's eye, in part — built 2026-11-06 | — (read: RD33) | [31](#block-31) | Built: p. 94's eight sending places by the trigram of death, and the living of the dead's year animal and its seventh named. |
| <a id="block-69"></a>69 | [R9](#r9) The mewa's copper vessel — built 2026-11-06 | — (read: RD30) | [58](#block-58) | Built: pp. 54–55's readings for a birth mewa half the household or more share, a section of the household round. |
| <a id="block-68"></a>68 | [R2](#r) Who is not made an old one — built 2026-11-06 | — (read: RD33) | [66](#block-66) | Built: the old born and dead on the two-black, p. 82, a row in place of the kind. |
| <a id="block-67"></a>67 | [K5](#k5) The 大将軍's outings as a daily row — built 2026-11-06 | — (read: RD92, RD172) | [54](#block-54) | Built: the 大将軍's day by the 暦林問答集 §54 under 天一神's row, its five-day outings and its own place. |
| <a id="block-66"></a>66 | [R2](#r) The old dead's kinds, and what cuts the father by the clan (taken out the same day, block [72](#block-72)) — built 2026-11-06 | — (read: RD33, RD164, RD174) | [31](#block-31) | Built: the nine rounds of the old by sex and year of age, the ages they leave read by WB's other round (q309), and in The clan the birth's month and year that overcome the clan's element (p. 349, q566). |

## Readings

A reading settles questions, and it is made only for questions that have a
purpose (the owner, 2026-12-12; [sources/PROTOCOL.md](sources/PROTOCOL.md),
*Why a reading runs* and *When a reading stops*). Each reading is a file
of [sources/readings/](sources/readings/): its questions, what waits on
them, its task, and its passes, each with the questions it closed. A
question is scheduled when it names what waits on its answer (a block, an
item of this roadmap, a SPEC section) and what the answer changes in the
app; one that names neither is parked, kept and not read for. A reading
none of whose questions can be scheduled is parked with them; one whose
last two passes closed no question is spent and is closed, not read again;
one that waits on something outside (a loan, a site, a file of the
owner's) is blocked until that comes. `python3 tools/sources/kb.py next`
says what can run and why; a list that names nothing is an end, not a gap
to fill.

Reading the sources stays apart from building (the owner, 2026-10-11): a
reading needs no code, no emulator and no build, only the readings in its
`needs`. What it reads goes into the knowledge pool with the Tibetan kept
([sources/PLAN.md](sources/PLAN.md), *The knowledge pool*), finds made in
passing too; a doubt met in passing is filed parked.

The table below is generated from the files (`python3
tools/sources/readings.py table`) and lists the readings not finished.

<!-- readings: generated by tools/sources/readings.py table, do not edit -->

| # | Reading | State | For | Questions | Passes |
| --- | --- | --- | --- | --- | --- |

428 readings done and 33 closed, each in its file under [sources/readings/](sources/readings/).

<!-- end readings -->

## 旧暦 page

### <a id="k"></a>K. The expert's review of 2026-10-12

The Russian dossier of 2026-09-30 on the 旧暦 page (built by `tools/pdf/`,
gitignored: the page as built and planned, seventeen questions, the whole
glossary) came back from a Japanologist on 2026-10-12, annotated by hand
from memory; her answers, notes and counter-questions are in
[sources/kyureki.md](sources/kyureki.md), *The expert's review*. Two
things it settled at once: the page's purpose (SPEC §7: an almanac on the
old rules and readings for a present-day practitioner of onmyōdō, Shinto
or Shingon, not the modern printed almanac; the owner, 2026-10-12), and
that the page's refusals stand (no whole-day colour, no weighing, no
verdict, no free readings: her ticks). Nearly everything else she marked
"needs checking in the sources", so the items below are mostly readings.
They are kyūreki readings, kept apart from the *Readings* table above,
whose test expects Tibetan script in a done reading's topic file; a K
reading is done when [sources/kyureki.md](sources/kyureki.md) holds it
with edition, page and image number, as the Tibetan ones are. Nothing in
the app changes until its item is built.

Her second answer (2026-10-14, [sources/kyureki.md](sources/kyureki.md),
*Her second answer*) set the frame: a reconstruction of "the old rules"
has no bound, since the annotations that ever existed are far more than
any living practice and some are reckoned otherwise today, so the page's
frame is the set of annotations the traditional almanac printed today
carries (the 神宮館高島暦 and its kind), which is what a present-day
practitioner reads; the old texts give the readings within it (SPEC §7).
The shrines' own 神宮暦 carries no luck annotation at all, and no shrine
calendar is online; the app's set already matches the printed one, so
what is left on the page is the terms (K1, K2), the claims (K4), the
direction gods (K5) and a check against a paper almanac (D12).

#### <a id="k1"></a>K1 The Russian terms by the scholarly literature — built 2026-10-19, done 2026-12-02

- **Gap.** The glossary's Russian renderings were made for the app. She
  marks as having established translations, or none: the month names
  («исправить потом») and the 二十四節気 («тоже»), the 二十八宿 (the
  sinologists' established names), 暦注下段, 選日 and 縁日 and their days
  (not found in Russian at all, «нужна сверка»), 暦注 itself
  («календарные примечания», not «пометки альманаха»), 仏滅 («смерть
  Будды»), and the dossier's band names of question 14 («двенадцать
  станций», «лунная стоянка», «нижняя полоса», «избранные дни», «дни
  божеств», «сезонные вехи», «принятие смерти», «нисходящий пожиратель
  года», «Тэнъити на небесах»), of which «some have established
  translations», unnamed.
- **Work.** A reading first: the established Russian names from
  published Japanology and Sinology (dictionaries and monographs on the
  Japanese calendar, the Chinese mansions, the 節気), each term with the
  work it comes from, into a table in kyureki.md; a term with no
  attested name keeps the app's and says so. Then
  `texts_ru.properties` (`Festival.*`, the 旧暦 readings' names), the
  interface strings that name a band (`about_rekichu`), the dossier's
  glossary (`tools/pdf/`), and the store listing where it names a term.
  The expert may be asked to name the works (her offer: the terms need
  checking «в т.ч. по научным работам на русском языке»).
- **Read 2026-10-15** ([sources/kyureki.md](sources/kyureki.md), *K1*):
  the table of attested names, from БЯРС (via WaRoDai, CC BY-NC-ND: the
  fact of a name only), Вяткин's *Ши цзи* vol. IV (the one full set of the
  28 mansions), Еремеев and Агеев 2012 (the 24 terms) and a dozen articles.
  For the build: 神無月 is printed «месяц без богов», not the app's
  «месяц богов»; 閏月 is «вставной месяц» (the year alone «високосный»);
  穀雨, 小満, 処暑, 芒種 have attested names other than the app's; thirteen
  mansions have Вяткин's names where the app's are found nowhere (房, 箕,
  危, 室, 奎, 婁, 昴, 畢, 觜, 参, 鬼, 張, 翼); 人日 only as «дзиндзицу»,
  重陽 as «праздник хризантем» (the expert's «двойной девятки» not in print);
  no Russian name at all for 暦注, 下段, 中段/十二直, 選日, 雑節, 社日 and
  the named 下段 days, which keep the app's. Which of several names in use
  to take (the months «N-я луна» or «N-й месяц»; Вяткин's mansions) is the
  owner's word, with the section's five questions for the expert.
- **Built 2026-10-19** (block 51) but for D15, the owner's choices:
  where the table names a term clearly, the app takes the name.
  `KyurekiMonth.10` «месяц без богов»; `month_leap` «Вставной N-й месяц»,
  with «вставной месяц» in `about_kyureki` and the Russian store listing;
  `SolarTerm.KOKUU` «дожди для злаков» (БЯРС, Агеев), `SHOMAN` «малая
  полнота» (БЯРС, Еремеев), `SHOSHO_HEAT` «окончание жары» (БЯРС),
  `SHOSETSU` and `TAISETSU` «малые снега», «большие снега» (Еремеев,
  Агеев; the pair kept alike), with the 大雪 reading's «малым снегам»;
  `section_ennichi` «縁日 · Храмовые праздники»; `Festival.人日の節句`
  «Дзиндзицу», as 七夕 is «Танабата»; the 仏滅 reading's literal sense
  «кончина Будды». Kept: 芒種 «колошение» (Агеев's short form), 啓蟄 and
  清明 (each attested), 半夏生 (the dictionary has the transcription alone,
  for another plant), the twelve month names (none translated in print),
  暦注 and the bands (no work names them). The English «month of the
  gods» for 神無月 reads 無 as の and is left. Checked: `:core:test`,
  `:app:testDebugUnitTest`, the emulator in Russian (the term sheets of
  小満, 小雪 and 処暑, the 10th month's balloon on 25 November 2026, the
  leap 6th month on 20 August 2025, 人日 on 23 February 2026, the 縁日
  band), the website's Russian page.
- **Block.** [51](#block-51), from the table. [15](#block-15)
  (L3) waits on it for the 旧暦 page.
- **Done when.** The table in kyureki.md; `CatalogTest`; the owner's
  read-through of the Russian (L3, block 15), which waits on this for the
  旧暦 page. **Done 2026-12-02**: D15 settled as the app reads, and L3
  closed with L5's block 86.

#### <a id="k2"></a>K2 The festivals' names — built 2026-10-14

- **Her corrections.** 七夕: «Танабата» (the gloss «вечер седьмого дня»
  struck out); 重陽の節句: «праздник двойной девятки», not «двойного ян»;
  旧正月: «лунный Новый год»; 彼岸の中日: struck out, the day is simply
  called 秋分 or 春分. Marked "?" without a proposal: 人日の節句 («праздник
  дня людей»), 社日 («день божества земли»).
- **Built** (the owner's word, 2026-10-14): `Festival.七夕` «Танабата»,
  `Festival.重陽の節句` «праздник двойной девятки», `Festival.旧正月`
  «лунный Новый год» in `texts_ru.properties` («лунный» taken as the
  Russian usage, though the calendar is lunisolar); the 雑節 entry
  彼岸の中日 dropped in both languages (`Zassetsu.HIGAN_CHUNICHI` gone;
  the equinox day is now a 彼岸 day like its neighbours, and the 節気 row
  shows the equinox), so nothing repeats on the page. 人日の節句 and 社日
  keep their names until K1's table of attested terms. The dossier's
  glossary is built from the catalog, so it follows.
- **Block.** Done; [51](#block-51) is K1's alone.

#### <a id="k3"></a>K3 The old texts behind the readings — a reading, then D8; built 2026-10-31 (SPEC §7.5, §7.6, §8.1)

- **Gap.** The frame is settled (SPEC §7, her second answer of
  2026-10-14): the printed almanac's set of annotations, which the app
  already shows. What the old texts are for is the readings and the
  corrections of the modern digests (Japanese Wikipedia after 岡田・阿久根
  1993, koyomi8, Todan's こよみ博物館, the NAOJ), which are all the rules rest
  on today; the one old text read on its scan is the 簠簋内伝 (三箇の悪日).
  The Tibetan page has the White Beryl above all (SPEC §8.1); the 旧暦
  page names no such text. Her advice: the 簠簋内伝 is better not taken as
  a source, the 暦林問答集 can be relied on.
- **Work.** A reading, K3-R: the 暦林問答集, identified in the NDL catalogue
  when the reading starts (edition, author, date never from memory) and
  read on its scan: what it says of each annotation the app shows (and
  only those: an annotation the printed almanac has dropped is not
  revived from it), its three bad days against the 簠簋内伝's table, and
  whether it ranks the annotations (none expected: question 6). Then the
  owner decides the order among the texts — the 暦林問答集 first, the
  簠簋内伝 as a witness or a named other view, the modern digests where
  the old texts are silent — and SPEC §8.1 gets the 旧暦 rule beside
  WB's. Until then the 簠簋内伝 stays the 三箇の悪日's source, named as its
  own.
- **K3-R read 2026-10-15** ([sources/kyureki.md](sources/kyureki.md),
  *K3-R*): 賀茂在方's 『暦林問答集』 (preface 應永甲午, 1414; 64 questions), the
  群書類從 woodblock (NDL pid 14488380) with the manuscript ちニ-5 (pid
  2533201) as witness. What it gives for the annotations the app shows:
  the 十二直's old good-lists (wider than the app's modern ones; 破 has
  good works); 歳徳 by the year's stem, the modern directions; 天恩, 天赦,
  帰忌, 往亡, 重, 復, 母倉 agreeing with the app's tables but 母倉's autumn
  (丑未 only, the app 丑辰未戌); 歳下食 light, used where stem and branch
  are good; 天一's whole course; 日遊 in the house 癸巳–己酉 and on 戊/己
  days, **"do not sweep the house"**, against the app's reading «keep it
  clean» (`reading.Senjitsu.TENICHI_TENJO`, both languages): a correction
  for this block; 土用 "do not move earth"; 社日 the 戊 day near the
  equinox with no tie rule; the 二十八宿 only as the 宿曜経's seven classes;
  the 三箇悪日 as the 宿曜経's monthly days with **no table and no birth
  year**, binding Buddhist matters only. Its one precedence statement (§64):
  the 宿曜経's days bind only Buddhist matters, their good days count only
  where stem and branch are good. Silent on the 六曜, the day's 九星 and
  most 選日. D8 now has what it needs; the year's direction gods (§6,
  §8–14, img. 11–16) are located for K5, not read.
- **D8 settled 2026-10-30** (*Owner decisions* below): the 暦林問答集
  first, the personal 三箇の悪日 kept from the 簠簋内伝, §64's ranking
  applied, the printed almanac's days with the old text's wording. **To
  build**: SPEC §8.1 the 旧暦 rule beside WB's (the 暦林問答集 first, the
  digests where it is silent, the 簠簋内伝 for the 三箇の悪日 alone);
  §7.5 and §7.6 the §64 ranking, the 二十八宿's (and 甘露's, 金剛峯's, if
  shown) good side counting only on a day whose stem-and-branch
  annotations are good, with what counts as "stem and branch good"
  stated as a choice; `reading.Senjitsu.TENICHI_TENJO`'s 日遊 line «do not
  sweep the house» in both languages; each reading the 暦林問答集 covers
  checked against it and its source line naming it. The 十二直's lists
  and the solar terms' voice wait on D8's two open points.
- **Block.** [53](#block-53), built 2026-10-31.
- **Built 2026-10-31** (block 53). SPEC §8.1 has the 旧暦 page's order of
  texts. `Sources.RYAKURIN` is the source of every reading the 暦林問答集
  covers, the digest named after it: 天赦日, 天恩日, 母倉日 (now every
  work good, «舉百事吉»), 帰忌日 (lending money dropped), 血忌日 (hunting
  dropped), 往亡日 (journeys and an army's setting out only), 重日 and
  復日 (funerals, not weddings), 歳下食, 天一天上 (the new work «sweeping
  the house», `Activity.SWEEPING_HOUSE` in place of «an unclean house»),
  土用, 社日 and the 恵方, each reworded from the old text in both
  languages; the 三箇の悪日 take the 簠簋内伝 as their source and name every
  work to avoid, 大禍日 too. §64: `RekichuDay.goodByStemAndBranch` (a good
  lower-band or 選日 annotation other than 歳下食 and no bad one, the rule
  歳下食 already used, stated as a choice) and `DaySummary.held`, the
  二十八宿 whose good list does not count today; the breakdown's "Good side
  not counted" block, the mansion row's subtitle and detail. About names
  the 暦林問答集 and the 簠簋内伝. `KyurekiElectionTest`'s vector redone
  (8/24 and 8/30 now good, 婁宿 and 胃宿 held). Left: D8's open points,
  the 十二直's lists and the solar terms' voice (both built 2026-12-02), and the
  二十八宿's lists, by the 宿曜経's classes from the 暦林問答集 (built 2026-12-02).

#### <a id="k4"></a>K4 Claims to settle on the sources — S each

Each a reading into kyureki.md, each closing when found or written down
as a dead end (sources/PLAN.md).

- **二十七宿 in Japan.** She: never applied in Japan, the 27 are Indian.
  The NAOJ's 暦Wiki 二十八宿: the 28 were adopted as 暦注 from the Jōkyō
  calendar in place of the 27 (quoted in kyureki.md, *Weighing*), so the
  27 were in the almanac before 1685. Settle which, and whether the page
  says anything of it (question 4); with it the claim of SPEC §10.4 that
  the 具注暦's red writing marks the 二十八宿 and 七曜, which she queried.
- **天一神's course.** The sixteen days in heaven are computed (癸巳–戊申);
  his directions on the other forty-four days are not. Check the course
  against a source (question 15); whether the directions are shown is
  K5's. Found 2026-10-15: the 暦林問答集 §53 (GR img. 49–50)
  gives the whole course (己酉 north-east 6 days, 乙卯 east 5, … 戊子 north
  5, then 16 days in heaven from 癸巳), kyureki.md *K3-R*.
- **天一天上 as printed today.** She (2026-10-14): 天一 is among the
  archaic annotations no longer used. koyomi8 lists 天一天上 among the
  選日 of the present almanac; rekichu.com printed none on 2026-10-14; the
  高島暦's table of contents does not name it. Settle on a paper 高島暦
  (D12) whether its day column prints 天一天上; if not, the row leaves the
  frame (SPEC §7) and stays only as a sourced reading behind the 干支, or
  goes.
- **歳徳神 as reckoned today.** She (2026-10-14): reckoned otherwise today
  than in the fourteenth century. The 暦林問答集 (1414) gives the modern directions by
  the stem, 戊・癸 to the centre placed at 丙 (kyureki.md *K3-R*); which
  difference she meant is asked there. The app takes the 恵方 from the year's
  stem as the modern almanacs do (SPEC §7.5). Find what the old reckoning
  was (K3-R may say; else ask her for the text) and whether the 恵方 row
  should name the modern rule as modern.
- **本命星 ≠ 九星.** The 九星気学 reading says the 本命星 is the birth year's
  star (SPEC §7.5). Ask her what she separates (the 本命星 from the 月命星;
  気学's stars from the almanac's day star) and fix the reading if it
  conflates them (question 11).
- **六曜 since the 19th century**, not Shinto: once sourced, the 六曜
  reading may say so (question 13).
- **Her "needs searching"**, each a reading when a source turns up:
  day marks other than 黒日 and 万よし (question 5), 神吉日 and 凶会日
  tables (question 8), the 社日 tie (question 10), the tones of the
  間日, 重日, 復日, 庚申 and the 一粒万倍日 caveat (question 16), the year
  boundary of the year's 干支 (question 3: China counts from 旧正月, as
  the app does). Question 2 is answered since the dossier (kyureki.md,
  *The personal reading of 三箇の悪日*), subject to K3's view of the 簠簋内伝.

- **Built 2026-10-19** (block 52, the three claims a reading closed;
  kyureki.md, *K4: three claims settled*): **二十七宿**, NAOJ's 暦Wiki has
  them the almanac's day mansions from the 宿曜経 until the Jōkyō
  calendar, so the expert's "never applied in Japan" does not hold for
  the almanac; the page shows the 28 and says nothing of the 27, so
  nothing changes. **The red writing**, SPEC §10.4 now says what a
  source shows: the weekday in red in the upper band of the 具注暦 of 1210,
  密 on Sundays (作花一志), and no longer the 二十八宿. **六曜**, a family
  note `reading.Rokuyo` in both languages: the present six first found in
  1747, one annotation among many in the Edo period, weightier after the
  luck annotations were struck in 1873 (Japanese Wikipedia 六曜, an own
  summary; SPEC §7). Checked: `:core:test`, `:app:testDebugUnitTest`, the
  六曜 sheet on the emulator in English and Russian. Left: the 本命星
  (question 11, the expert's), 天一天上 and 歳徳神 (D12, the paper
  almanac), "her needs searching".
- **Block.** [52](#block-52), a claim at a time as its reading closes
  (the 本命星 reading, the 六曜 line, SPEC §10.4's red writing), as
  [31](#block-31) builds the reckonings one by one.

#### <a id="k5"></a>K5 The direction gods — the year sheet built 2026-10-31 (SPEC §7.5, §10.4); 金神 and the daily directions the owner's decision

- **Her counter-question.** Which direction gods beyond 天一神 and 歳徳神
  does the app compute or plan? None: 天一天上 and 恵方 are all it has, no
  八将神 (太歳, 大将軍, 太陰, 歳刑, 歳破, 歳殺, 黄幡, 豹尾), no 金神, no
  日遊神's course, no 方違え. She notes that the modern almanac reckons
  them by the year and puts them on its first page.
- **Work, if wanted.** A year's direction sheet from the 恵方 row: the
  year's 方位神 by the year's stem and branch, each with its direction and
  what is avoided towards it, from an old text (K3's) — usable by a
  practitioner for 方忌み, so within the rule of 2026-10-10 that nothing
  is built that cannot be used, and within the frame of 2026-10-14: the
  printed almanac opens with the year's 方位吉凶図 and explains the 八将神
  and 金神 (the 高島暦's table of contents), so the year sheet is the one
  part of the printed set the page lacks. Daily 方位 (天一神's course, 日遊神) only
  if K4 finds a source.
- **D9 settled 2026-10-30** but for 金神 and the daily directions: the
  year sheet. Three readings before the build, into kyureki.md:
  [RD92](sources/readings/rd92.md) the 暦林問答集's eight gods (§6, §8–§14), the sheet's
  text; [RD93](sources/readings/rd93.md) 金神's old source, if any; [RD94](sources/readings/rd94.md) 天一神's
  and 日遊神's daily directions as an old text and the printed almanac
  give them. The owner decides 金神 and the daily rows on their reports.
- **Block.** [54](#block-54), after [53](#block-53) (the old text's
  order) and RD92; 金神 and the daily rows join it when RD93 and RD94
  are reported and decided.
- **Built 2026-10-31** (block 54): `YearGods` (core) gives the eight by
  the year's branch from 立春, the 暦林問答集's rules where it has them and
  the printed almanac's table (Japanese Wikipedia「八将神」) where it gives
  only the range, the 歳刑 as the almanac's one branch, the 大将軍's
  quarter and the 歳破's weight; `YearGodsTest` holds the twelve years
  against the table. `Texts.YEAR_GOD`, eight readings in the shape from
  the 暦林問答集 in both languages, the star as *Also called*. The 恵方 row
  opens the year's directions: the compass of the twelve branches with
  the gods' marks, the quarter's arc and the 恵方's needle, then the
  恵方 and the eight rows (SPEC §10.4). Font subset rebuilt (the gods'
  kanji, and 78 characters missing since earlier blocks). Checked on the
  emulator in English and Russian, at font scale 2.0 and in landscape.
- **The 大将軍's outings decided and built 2026-11-06** (the owner: a
  daily row, by the 暦林問答集; block 67): `Daishogun`, §54's five-day
  outings with MS's 丙子, its own place from `YearGods` on the other days,
  under 天一神's row. The 1937 book's six days set aside. Font subset
  rebuilt for 宮. Checked: `DaishogunTest`, `CatalogTest`, the emulator in
  English and Russian on an outing, inside the house and at home.
- **D9's open points decided 2026-10-31** (the owner, on RD93 and RD94):
  "show" 金神 from the 簠簋内伝, and "add" the daily 天一 row. **Built the
  same day**: `YearGods.konjin`, §5's four directions by the year's stem,
  the sheet's last row with 金 on the compass, its reading with the
  wanderings (§7, §8) and the free days (§9) as rows, nothing reckoned by
  the day; `Tenichi`, §53's course, a row under the 恵方's with the day's
  direction and the stay's first and last day, 天上 on the sixteen days
  (SPEC §7.5, §10.4; `YearGodsTest`, `TenichiTest`; new rows *Wanders*
  and *Free days*). No 日遊神 row: no Japanese course outside the house
  (question 493). Checked on the emulator in English and Russian, at
  font scale 2.0 and in landscape; fonts rebuilt (680 characters).

#### <a id="k6"></a>K6 Every 旧暦 row opens — planned 2026-10-14, built 2026-10-18 (SPEC §10.4)

- **Gap.** The Tibetan page gives every line a reading, or at least a
  balloon of facts, on tap (SPEC §10.3); the owner (2026-10-14): the 旧暦
  page must do the same. Inventoried on the code of 2026-10-14
  (`KyurekiPage.kt`): the festival, the month line, the 六曜, the black
  and pardon days, the brief, the 中段, 二十八宿, 下段, 選日, 縁日 and 雑節
  rows, the day star, the 気学 relation, the 恵方 and the sky line all
  open. These do not:
  1. **The solar term row** (the framed box under the day's number: the
     small ring, `TermRing` at 48 dp, and «秋分 · until 8 Oct»): not
     tappable; its kanji gives the English only. No `reading.SolarTerm.*`
     exists in the catalog. The owner (2026-10-16): no reading, no
     details and no full ring, where a Tibetan row opens to all three —
     the reading, the details of how the entry was worked out
     (`Annotation.details`) and, for a cycle, the whole ring at sheet size
     (the mansion, yoga and karana rings at 280 dp).
  2. **The 干支 rows** — the day's, the year's and the solar month's:
     `FactRow`s with no `onClick` and no balloon; the glyphs give the
     element and animal, nothing says what they are.
  3. **The month star and the year star**: inside the day star's row,
     whose sheet is the day star's alone; `Texts.KYUSEI` has the readings,
     but the two stars cannot be opened.
  4. **The day number and the moon glyph**: the glyph's phase name goes
     to screen readers only; the number opens nothing. The printed
     almanac prints the moon's age (月齢) beside the 旧暦 date; the app
     computes the elongation and shows no number.
  The hours (十二時辰 with 時下食, SPEC §3) and a year sheet (K5) are
  not rows and stay where they are planned.
- **Work.** In the order of the page: (1) the whole framed box opens a
  sheet for the term, with the three parts a Tibetan sheet has.
  *The reading*: what the term marks and what hangs on it — the 節月 it
  opens with the 三箇の悪日, 土用 before each 立, 彼岸 and 社日 at the
  equinoxes — 24 texts in both languages from a sourced reading, K6-R,
  into kyureki.md (the NAOJ 暦Wiki and koyomi8 for the astronomy, the old
  texts of K3 for the readings; no 七十二候, dropped by the owner on
  2026-10-10). *The details*, computed, as label and value: 節 or 中, the
  sun's longitude, the day it began and the day it ends this year, the
  節月 it opens or falls in, the next term and its date. *The full ring*:
  `TermRing` drawn at sheet size in a `DiagramFrame`, the 24 terms named
  round it in kanji, the 節 and 中 told apart, the present term marked
  and today's place within it, the 土用 and equinox arcs as on the small
  ring; its own content description naming the term. (2) A balloon on each 干支 row: the stem's element and
  polarity, the branch's animal, the pair's place in the sixty (day and
  year); the solar month's 節 start and end and that the personal bad
  days are counted by it. Facts the catalog already names, no new
  reading. (3) The month and year stars each open their own 九星 sheet
  with the board set to that star, the subtitle saying month or year.
  (4) A balloon on the date and moon: the moon's age in days, the phase
  name, the month's length (大 or 小) and the Gregorian date; facts only.
  Nothing new is weighed and no verdict changes (SPEC §7.5).
- **K6-R read 2026-10-15** ([sources/kyureki.md](sources/kyureki.md),
  *K6-R*): each of the 24 with 節 or 中, longitude, JST dates (the app's
  engine, 2000–2099), what it marks (NAOJ, koyomi8), the gloss of the
  『こよみ便覧』 (1787, NDL pid 2536637) and of the 『暦林問答集』 (群書類從
  print, pid 14488380, with its direction and element), the 節月 it opens
  with that month's personal bad days, 往亡日 and 天赦日, and what hangs on
  it (土用, 彼岸, 社日, 八十八夜, 入梅, 半夏生, 節分, the year at 立春). The
  社日 tie (her question 10): the app's nearer-to-noon rule is the NAOJ's,
  from the 明治14 almanac on. Which old voice the readings follow (KB or
  RM) is D8's; four doubtful readings of the print wait on the manuscript
  (pid 2533201).
- **Block.** [56](#block-56), from K6-R; [53](#block-53) may
  revise the term readings' wording, not their presence.
- **Built 2026-10-18** (block 56). `Texts.SOLAR_TERM`, 24 readings in the
  shape of SPEC §8.1 in both languages, each with its month's name as
  *Also called*: what the term marks after the こよみ便覧's gloss (KB) and
  the NAOJ, the month it opens or names, what hangs on it. KB speaks, RM
  does not: its directions and elements wait on D8 with the old texts'
  order (block 53 may reword). `CatalogTest` holds the family to the
  shape as item K6, with no allowance. The sheet's details and
  `TermRingDetail` as SPEC §10.4 says; `Kyureki.moonAge` (noon JST,
  tested against the NAOJ's new moons of 2026–2027) and
  `Kyureki.Month.days` for the date's balloon; the 干支 balloons through
  `FactRow`'s rows for a kanji term; the month and year stars their own
  sheets. About & sources names the こよみ便覧, the NAOJ's 二十四節気 and
  koyomi8. Checked on the emulator in English and Russian on 18 Oct 2026
  (寒露, a 節) and 25 Oct (霜降, a 中): every new row and sheet tapped and
  dumped, at font scale 2.0 (the date balloon's labels shortened so that
  its values do not break letter by letter) and in landscape. The kanji
  shown are all in the font subset; no rebuild. The review dossier (`tools/pdf/`, kept out of git) has the 24 terms'
  readings and *Also called* rows in its glossary, 節 or 中 beside each,
  and its feature notes describe the term's sheet, the date and moon's
  balloon, the 干支 balloons and the stars' sheets; rebuilt as
  `kyureki-review-2026-10-25.ru.pdf`.
- **Done when.** Every row of the page opens on the emulator in both
  languages (a tour that taps each row and dumps the sheet or balloon),
  the term's sheet with its reading, details and full ring, legible at
  the largest font (A2); `CatalogTest` for the 24 readings in the shape of SPEC §8.1; SPEC §10.4;
  the dossier's glossary.

#### Owner decisions

- **D8 The sources' order for the 旧暦 page** (K3) — settled
  2026-10-30 but for two points (the owner, on K3-R): the frame stays the
  printed almanac's set (2026-10-14, SPEC §7), and within it:
  1. **The 暦林問答集 speaks first**; the modern digests (koyomi8, the
     NAOJ, Japanese Wikipedia) only where it is silent: the 六曜, the
     day's 九星, most 選日. One voice per reading, no *Another view*
     (2026-10-16).
  2. **The personal 三箇の悪日 stay as they are**: the 簠簋内伝's table by
     the birth-year branch and the solar month, read "everything to
     avoid", its source named as its own. The 暦林問答集's monthly days,
     binding only the Three Jewels' matters (§61, §64), are not shown.
  3. **§64's ranking applies**: the 宿曜経's annotations (the 二十八宿,
     the 七曜, 甘露, 金剛峯) stand below the stem-and-branch reckoning;
     their good days count only where stem and branch are good too.
     SPEC §7.5's "no published rule ranks one kind above another" and
     §7.6's election change with it. The 三箇の悪日, by point 2, are the
     one exception: the 簠簋内伝's reckoning, not the 宿曜経's monthly days.
  4. **Days as the printed almanac reckons them, wording from the old
     text**: 母倉 keeps 丑辰未戌 in autumn (the 暦林問答集 has 丑未); 日遊's
     reading becomes the 暦林問答集's "do not sweep the house" in place of
     «keep it clean».
  The 十二直's lists **settled and built 2026-12-02** (the owner: "the
  暦林問答集's lists"): each station's reading and good works from §22, no
  avoid lists (the old text names none), the tones kept; six acts only
  the modern lists named (sea travel, harvesting, agreements, promises,
  clearing out, throwing away) leave the works. The solar terms **settled
  and built 2026-12-02** (the owner: "the 暦林問答集 first, with
  direction"): each term glossed after RM's §17 where it explains the
  name, KB where it does not, and a *Direction* row with RM's sign and
  element.
- **D9 The direction gods** (K5) — settled 2026-10-30 but for two points
  (the owner): **a year sheet**, opened from the 恵方 row, of the year's
  八将神 by its stem and branch, each with its direction and what is
  avoided towards it, as the printed almanac's 方位吉凶図. Not settled
  until their readings report: **金神** (RD93; the 暦林問答集's contents
  do not name it) and **the daily directions**, 天一神's and 日遊神's
  (RD94). The year sheet is built (block 54, 2026-10-31); both
  readings reported the same day, their questions under K5's *Built*.
- **D10 What to ask the expert to work on first**, her question before
  pricing — settled 2026-10-14: nothing is commissioned; the remaining
  points (K1, K2, K4, K5) are investigated here, on the sources and the
  paper almanac (D12). The answers to her four questions stay drafted in
  kyureki.md, *Her questions, and the answers*, and her second answer
  narrowed the field: the rare annotations drop out unless the printed
  almanac carries them.
- **D12 The reference almanac**: a paper 神宮館高島暦 令和8年 (about
  2,420 yen; no free online edition, and the shrines' 神宮暦 carries no
  annotation) to check the page's set and its days against — the two K4
  claims of 2026-10-14 and the 選日 and 下段 rows wait on it — open, the
  owner's purchase.
- **D15 The Russian names K1 leaves to choose** (block 51) — settled 2026-12-02 (below); was open: the
  numbered months «N-я луна» (the translators of old texts) or «N-й
  месяц» (БЯРС, Садокова; the app now); Вяткин's names for the thirteen
  mansions the app names otherwise («Дом» for 房, «Корзина» for 箕,
  «Кровля» for 危, «Дом» again for 室, «Скипетр», «Оковы», «Утиное гнездо»,
  «Вилы», «Морда», «Заслуги», «Духи», «Натянутый лук», «Крыло»), his set
  being the only one read and naming 房 and 室 alike; 重陽の節句 «праздник
  двойной девятки» (the expert, K2) or «праздник хризантем» (three works
  in print). **Settled 2026-12-02** (the owner): «N-й месяц» stays, the
  app's mansion names stay, and 重陽の節句 stays «праздник двойной
  девятки»; the app already reads so, nothing changes.

## Tibetan page

### T2. The Tibetan page's gaps: work plan

The page's readings are built (SPEC §5.8–5.13, the texts in
[sources/](sources/README.md)) and all fifteen questions for
a reader are answered ([open-questions.md](sources/open-questions.md)). Reviewed on
2026-10-06, what is left are places where the page contradicts itself,
shows a factor it does not weigh, or rests on a thin or machine-read
source. Numbers are over 2000–2049 (18,263 days) on the code of that day.
How to read the sources is in [sources/PLAN.md](sources/PLAN.md); every
reading task here ends with its facts in a topic file, with edition, page
and image number.

Each item is done when its code has tests, SPEC is changed with it, both
pages and the sheets it touches are checked on the emulator in English and
Russian, and the release build is checked before the next tag (SPEC §12).

#### T2.1 The haircut row, weighed — built 2026-10-06 (SPEC §10.3)

#### T2.2 Rāhu's compass — built 2026-10-06 (SPEC §10.7)

#### T2.3 The person's own days — built 2026-10-06 (SPEC §5.12, §10.3)

The brief's "For you" block, shown and not weighed; WB pp. 337–338 and
345–346 read into [personal-mansions.md](sources/personal-mansions.md). WB
calls a person's own days "of particular importance" but ranks them
against nothing, so the weighing stays as it is. Open question 14,
answered the same evening and checked on the scans of four works: WB's
tables by element are by the clan's element, which the app does not
have, or, "applied the same way", by the birth year's life force, which
it has; the birth weekday is the weekday of birth, and the birth mansion
the mansion the moon passes through on the date of birth (Phug pa Lhun
grub rgya mtsho). All three follow from the birth date. The mansion of
conception has no definition in any source found and is not to be built.
Showing the rest in "For you" is the owner's decision.

#### <a id="t2-4"></a>T2.4 The hours above the day — S built 2026-10-07 (SPEC §10.3), then M, built 2026-10-10

- **Gap.** The texts hold the combination period above every factor of
  the day (KP rule 5, WB vol. 2, p. 376), and KP's rule 2 puts the hour
  (*dus tshod*), "a sharp weapon", above the day's animal sign. The hours
  panel shows the combination period and the nectar periods, but the
  brief, which gives the day's verdict on each work, does not say that an
  hour can overrule it. The hour of rule 2 is not built (SPEC §5.13).
- **Work, S, built 2026-10-07.** The brief gets a "By the hour" block: today's hours whose
  combination period is to be accomplished or avoided, and the nectar
  hours, each opening the hours panel, with one sentence that within its
  hour the combination period outweighs the day's weighing.
- **Work, M (reading).** What makes an hour good or bad against the *nyi
  ma* in rule 2: KP img. 13–14 with WB p. 376 ([weighing.md](sources/weighing.md)),
  then the table it refers to. Built on the hours panel if it is
  calculable.
- **Built 2026-10-10** (SPEC §5.13, §10.3; [weighing.md](sources/weighing.md),
  *The hour of rule 2*). Rule 2's "sharp weapon" closes WB's passage on
  the twelve hours of the Chinese reckoning (vol. 2, p. 359), read on the
  scan with two readers: what each hour is good for, the hour of one's
  own year, and the four rough times «ཕྱེད་གཉིས་ཟེར་གཉིས», in which only averting,
  killing and fierce work succeeds. WB does not name the four; a ritual
  manual of the *Rin chen gter mdzod* glosses the same pair as midnight,
  noon and the rays of the rising and setting sun, so the app takes them
  as the sun's moments at the user's place. On the hours panel each hour
  shows its works, a rough time falling in it, the own year's hour with a
  birth date, and the works it turns against the day animal: those the
  day animal alone decided and the hour's own readings (with the black
  hour) name the other way. `ChineseHoursTest` keeps 5 January 2026
  (consultations to avoid in the rough times and black hours of a horse
  day) and 29 November 2026 (fierce rites good in the ox and tiger hours);
  checked on the emulator in both languages. Found on the way: WB's own
  results of the twelve day animals (pp. 356–359), T2.24.

#### T2.5 The mansion's own lists — built 2026-10-07 (SPEC §5.10, §5.12)

WB's 28 mansion verses (pp. 313–328) are read: every good and avoid list
on the scan, Kṛttikā's «དྲ་གྱོན» (new clothes, where the 1996 print sets
«དྲ་གྱོད») from the Zhol print ([mansion-verses.md](sources/mansion-verses.md)).
Each day mansion's reading now joins its verse's lists, first, to
Henning's list and KP's boxes: 313 new wordings and two new activities
(Bon rites, pitching tents). Henning's "installing a deity" is *rab
gnas*, consecration: his nine mansions for it are all ones whose verse
names consecration good, none whose verse avoids it, while the verses'
temples and images go their own way (Hasta avoids them). *Bcud len*,
which no verse names, is its own act, taking elixirs, no longer the
Japanese pages' taking medicine. The *dar gud* (pp.
329–330) is read and not built: WB says that reckoning lacks a
scriptural source. Measured again on 2000–2049: the tones do not change
(the mansion has none); the days' works grow from 1,530,335 to
1,627,039 (101,811 added; 5,107 gone, silent where a verse contradicts
the mansion's other lists or moved with "installing a deity"), 11,245
change side, and the mansion decides 288,365
instead of 172,008; days against their tone 2,087 to 2,140.
`DaySummaryTest` keeps 1 November 2026 (Ārdrā: killing good) and 28
January 2026 (Kṛttikā: war and raids to avoid).

#### T2.6 WB chapter 34, the works one by one — built 2026-10-08 (SPEC §5.10)

Inventoried, compared and read on the scans
([white-beryl-ch34.md](sources/white-beryl-ch34.md)): the chapter's 65
works are KP's boxes in the same order, so the boxes are its digest. It
is joined to each box (what it names plainly good or bad is added, and
decides where the box has the other side), and five works without a box
are lists of their own (shows, hunting and theft, taming horses,
averting rites, sorcery). Its entries stand at their factors' ranks, as
the works' particular cases; the chapter says nothing of a rank of its
own. Measured on 2000–2049: no day's tone changes, 23,616 works are
added, 9,741 change side, days against their tone 2,140 to 2,085.
`ElectionalTest` keeps the decisions (the offerings' khrums, servants'
4th and 14th, war's animals, rain's mansions). Left open: three entries
whose verse reads two ways, and the name «བྱ་གཞུག» (white-beryl-ch34.md,
*Left out*).

#### T2.7 The day's tone against its lists — built 2026-10-07 (SPEC §5.12, §10.3, §10.7)

The owner chose the counts beside the In brief row ("good 61", "avoid 21",
one above the other). Measured again on the code of that day: 2,087 days
of 18,263 in 2000–2049 run against their tone, and the combination
decides the tone on 9,672; `DaySummaryTest` keeps both.

#### T2.8 Rows that repeat — built 2026-10-07 (SPEC §10.3)

The owner chose to fold the five components into the Almanac rows: the
weekday's, mansion's, karaṇa's and yoga's sheets give the Tibetan name in
script (tap for Wylie and phonetics), the section is gone, and the day
line keeps its facts.

#### <a id="t2-9"></a>T2.9 Answers that rest on unseen scans — built 2026-10-09

- **Gap.** Question 11 (the day's sme ba runs up from the first wood-mouse
  day after the winter solstice) rests on BS and MK, and the reading of
  *dmigs bsal* in part on KD; all three were read in BDRC's etext only,
  their scans being lent on archive.org (`bdrc-W25151` and others,
  [sources/README.md](sources/README.md)). Of question 1, WB's 18th bad
  yoga and its line with «རང་སྐྱེས» have no reading in any source found; the
  app does not use the ranking.
- **Work.** Borrowed with the owner's archive.org account: check the BS
  and MK passages and KD vol. 1, pp. 498–499 on the page, and record them
  as read. Question 1's remainder waits for a reader of the tradition.
- **Built 2026-10-09.** Read on the scans lent on archive.org under the
  owner's login (`tools/sources/archive_lend.py`): BS vol. 3, pp. 49–50,
  and MK vol. 10, p. 306, as quoted, BS adding the hours' sme ba and that
  the count comes from Chinese writings ([earth-lords.md](sources/earth-lords.md));
  KD vol. 1, pp. 498–499, syllable for syllable as quoted
  ([weighing.md](sources/weighing.md)). On the way, KD vol. 2, pp. 223–224
  and 315, question 15's witnesses, show the figures above their number
  words: 14 over *yid*, 6 over *dus* and *ro*, 30 over *mkha' me*. Nothing
  in the app changes.

#### WB above all: T2.10–T2.18

The owner's rule (2026-10-08): **the White Beryl counts above every other
source.** Where Rabten, FPMT, Henning's lists or a calendar disagree with
it, WB decides; where WB is silent they may stand, marked as theirs. The
items below come from comparing a Russian WB-based calendar with the app
over 2026 ([tibetastromed.md](sources/tibetastromed.md)) and from WB's
etext, searched for each thing that calendar shows; every WB passage they
name is found in the etext and **not yet read on the scan**, so each item
starts with that reading (PLAN.md). The comparison found nothing that
moves the app's arithmetic: its dates, month animals, trigram, sme ba and
mansions are WB's and Henning's, and the calendar's mansions are wrong on
38 days of 2026.

The Bon *snang srid me long* (SN in [sources/README.md](sources/README.md)),
where the calendar takes most of what WB lacks, is a **witness to WB
only** (the owner, 2026-10-08): its etext is searchable, so each item reads
it beside WB (the burning dates for T2.12, the nāgas and eight classes for
T2.13, the hair-washing results for T2.15, the people's and horses' la
places for T2.16) to confirm a reading or raise a question, but nothing
that only SN gives is built or cited, and no Bon text is a `Source`.

#### T2.10 WB's months and seasons — built 2026-10-08 (SPEC §5.13, §10.3)

WB's model almanac gives each Hor month a Kālacakra season and a Chinese
one (vol. 1, pp. 154–171, read on the scan:
[tibetastromed.md](sources/tibetastromed.md), *WB's months and
seasons*). Its chapter 31, where every season-keyed passage the app uses
or plans stands, counts by the Chinese reckoning, as two of its own
passages show (pp. 206, 228): spring is months 11, 12 and 1, autumn 5–7.
`Texts.RAHU_MONTH` moved from months 1, 2 and 7–9 to 11, 12 and 5–7
(`SeasonReckoning`, `SeasonReckoningTest`); the month balloon shows both
seasons, each labelled. T2.13 and T2.14 take their months from the same
answer.

#### <a id="t2-11"></a>T2.11 WB's almanac page — built 2026-10-09 (SPEC §5.8, §8.3)

WB's list of what an almanac writes for each day is in chapter 14 (vol. 1,
pp. 177–178, img. 187–188; the month's heading p. 176; the same list in
short at the close of chapter 13, p. 173), read on the scan into
[almanac-page.md](sources/almanac-page.md), each entry against the app.
Built already: the date, the five-fold cycle, the weekday, the mansion,
the element pair, Rāhu, the named combination, the yoga, the karaṇa, the
special days, the burning dates, the date's animal, trigram and sme ba,
the date animal's earth lords. Planned: the strikes and turnings, the sky
doors (*gnam sgo*) and *gnyan pa* (T2.13: the sky doors are dated on
p. 235, in its pages), the times within the day (T2.20), the month's own
entries (T2.21), the five planets and the *byed rtsis* (T2.23), the *dbyangs 'char*'s vowels, stages and "hundred feet"
and the twelve links (T2.22: WB writes them on the day line though it
reads them only against a name or a birth). *snag tsha* is no
entry: it is the ink the entries are written in (p. 178). The special
days' verse (p. 177) names seven kinds on every weekday as the table of
p. 341 does, Tuesday's *bdud nyi* Āśleṣā and the *sreg sbyor* the table's
*gtan spang*; the first date's trigram and sme ba (p. 178) are the app's
on every first date of 2000–2049, with the Chinese reckoning's seasons.
`AlmanacPageTest` checks both. The calendar's "lucky days" and "days of
good and evil" are not in WB's etext and are not built.

#### T2.12 The burning dates (*bsreg tshes*) — built 2026-10-08 (SPEC §5.11, §5.12)

- **Gap.** WB's burning dates, a weekday meeting one of two dates (vol. 1,
  p. 177, img. 187: Sunday the 12th and 27th, Monday the 11th and 26th …
  Saturday the 7th and 22nd), are named among the things to avoid after
  the karaṇas (vol. 2, p. 351: bloodletting, moxibustion and virtuous work
  do not succeed) and in chapter 34 (pp. 404, 414, 426). The app did not
  have them.
- **Built.** Read on the scans into [burning-dates.md](sources/burning-dates.md);
  `BurningDate` by the day's weekday and its own date, with WB's reading,
  lists and remedy, a member of the special days' voice (WB's almanac
  writes it with them, p. 177), in the special-days row and its sheet in
  English and Russian; `BurningDateTest` against WB's verse (the vector)
  and its number words. Over 2000–2049: 1,226 burning days, the day's tone
  changed on 11, days whose lists run against their tone 2,082 (2,085
  without). The calendar's 2026 days have the same pairs.
- **Left.** *rgyun sreg* (p. 351) is unidentified. WB's marked case, the
  burning date that begins before nightfall on the day before (p. 177),
  is built with T2.20 (2026-10-09), nightfall by WB's day length.

#### <a id="t2-13"></a>T2.13 The earth lords that move by date — built 2026-10-09 (SPEC §5.13)

- **Gap.** WB vol. 2, pp. 226–235 run through the earth lords that move by
  date, which WB's almanac writes on the day (vol. 1, pp. 173, 178): the
  strikes (*thebs*) and turnings (*bzlog*) of the eight classes and the
  nāgas, the sky doors (*gnam sgo*), *gnyan pa*, and the earth lords of the
  Chinese reckoning. None was built but the great black day (T2.14).
- **Built.** Read on the scan into
  [earth-lord-courses.md](sources/earth-lord-courses.md), section by
  section, with Yigdzin-1, MITRA and the etext, and checked against the day
  boxes of WB's model almanac (vol. 1, pp. 154–171: Hor months 11, 12 and 9),
  which settle «X གསུམ» as the Xth, X+10th and X+20th and show the almanac
  writing the sky doors by the general reckoning. `EarthLordCourses`: the
  small black day, *pi ling 'phar ma*, *zin phung*, *phung po zor thogs*,
  *ki kang*, *hal khyi*, *gnam khyi*, *gnam sbyor*, *gza' rgod*, *dbul po*,
  *gza' bdun*, *ngam shing*, *bar khyi*, *ka khyung ki kang*, *dra chen*,
  the eight classes' and the nāgas' strikes and turnings, the earth lords'
  turning, the *gnyan*'s moving times with their strikes and turnings, the
  classes' own times and the sky doors, each with WB's results (p. 364 and
  pp. 368–369 for the strikes and the doors) in English and Russian;
  `EarthLordCoursesTest`. One row, "The earth lords' courses", in "Also
  today" after the great black day, shown and not weighed: WB's order of
  strength (p. 376) does not rank the earth lords, and no weight is
  invented. The exception is section 27, a course of Rāhu: `RahuBySeason`,
  a third reading in the Rāhu row, weighed in Rāhu's tier (15 days of
  2000–2049 change in `DaySummaryTest`'s count, 2,082 to 2,067).
- **Other views.** The second and third courses WB reports after its own
  (*ki kang*'s, *gnam khyi*'s, *phung po zor thogs*'s by season, *gza'
  bdun*'s reversed, *dbul po*'s and *nag chung*'s variants), what "some say"
  of the eight classes' and the nāgas' strikes, and Spug ston's view of the
  earth lords (dates of success, vanishing and keeping wealth) are built too,
  each marked as another view. **Removed 2026-10-11** (the owner: the earth
  lords show one entry each and no other view at all): the other views are
  no longer built or shown, in the courses or in the readings, and stay in
  `docs/sources/earth-lord-courses.md`; an earth lord that does several
  things on a date (the *gnyan* move and strike, several classes' times) is
  one entry with one reading. Spug ston's view is a course of its own and
  stays.
- **Read again 2026-10-09:** the Zhol print settles *zin phung*'s twelve
  hours («ཉི་རྩེའི་རྡོལ་འགོ», where the 1996 edition has རྡེལ) and Spug ston's last
  summer («གསུམ་དྲུག་ཉེར་ཡལ»: the 3rd, 26th and 28th), and «བིདྡྷི» is Viṣṭi (WB's
  karaṇa table, p. 343), so the planets' and *srin po*'s times are Viṣṭi's
  eight dates; all three built.
- **Read last:** Spug ston's direction for each month (*yas lam*) is the way
  for the ransom offering, as WB uses *yas* elsewhere, and is in the
  reading; *zin phung*'s two autumn works, confirmed on the Zhol print, are
  given word for word. The black days of p. 235 are built too, by the black
  months' rule of vol. 1, p. 183 (the four-slayer), with the Paṇchen's list
  by year as another view (removed 2026-10-11, above). Nothing of pp. 226–235 is left unbuilt. The sky doors' remedies (pp. 368–369) are summarised in
  each door's reading; *zin phung*'s spring days in the middle are their own
  event ("in the middle"). The black days
  (p. 235) go with the black months (T2.21); the earth lords of the hour
  that follow (pp. 235–236) with the times within the day (T2.20).

#### <a id="t2-14"></a>T2.14 The 11th month's 6th: the nine bad — built 2026-10-09 (SPEC §5.7, §5.11)

- **Gap.** The app showed 11/6 as Sangpo Chuzom, the Ten Good Omens, after
  Rabten. WB has no ten good omens; it names «ངན་པ་དགུ་འཛོམ», the meeting of
  the nine bad, on the 7th of the first spring month (vol. 2, p. 226),
  which by T2.10's months is 11/7.
- **Decision.** The owner decided on 2026-10-09: WB's nine bad on its
  day, Rabten's festival removed (WB above all).
- **Built.** Read on the scan into [great-black-day.md](sources/great-black-day.md):
  the nine bad is the first date of the great black day (*nyi ma nag
  chen*), the first of chapter 31's earth lords that move by date, with
  one date in every month (7, 14, 21 / 8, 16, 24 / 9, 18, 27 / 10, 20, 30
  by season-month). `GreatBlackDay` with WB's results and remedies, a row
  in "Also today" (titled the meeting of the nine bad on 11/7), unlucky
  and not weighed, like the *bla mkhyen*; English and Russian;
  `GreatBlackDayTest`. Rabten's festival, its reading, glyph and strings
  removed. Checked on the emulator in both languages on 11/7 (2026-12-16), 11/6 and 12/14 (2027-01-21).
- **Left.** WB's "one person's tradition" (the 24th in three last
  months, the 9th in the first of winter) is not built; «དགེ་བཤེས་ཆེ་འདོན»
  in the list of works is not identified. The small black day, the next
  verses on p. 226, is T2.13's.

#### <a id="t2-15"></a>T2.15 Hair: cutting and washing by date — built 2026-10-09 (SPEC §5.8, §10.3)

- **Gap.** The haircut sheet showed FPMT's results by date; WB has no
  list of haircut results by date, and its chapter 34 work 34 gives
  "bathing and washing the hair, with the dates' results" (p. 404), which
  a WB-based calendar shows close to FPMT's haircut list.
- **Built.** Read on the scan ([hair-dates.md](sources/hair-dates.md)):
  WB's thirty hair dates are for washing the hair, "differing a little"
  from chapter 33's date readings. FPMT's list is of the same family (the
  same result on 17 dates, the same side on 25) but not WB's. The lunar
  date's sheet gains a "Washing the hair" detail with WB's result
  (`Texts.HAIR_DATE`, English and Russian); the haircut sheet keeps
  FPMT's day, weighed as before, marked as not WB's. KP box 37's worn bad
  line takes WB's bad dates, which leave the 27th on neither side
  (`ElectionalTest`). SN's table agrees and is witness only.

#### T2.16 The la's place: the sides and the animals — built 2026-10-08 (SPEC §5.11)

- **Gap.** WB gives the left and right of men and women for the Kālacakra
  list (p. 303), and beside each Phugpa date the place of "horses and the
  like" (pp. 303–304). The app gave the person's place only, and called
  the *bla* "the soul".
- **Built.** Read on the scans ([lunar-dates.md](sources/lunar-dates.md),
  *Where the la resides*): the sides open the Kālacakra list and the
  Phugpa list names none, so the app keeps the place without a side; the
  thirty readings give the place in horses and other livestock beside the
  person's, two of its words (dates 3 and 5) marked unidentified. *bla* is
  now "the la (bla), the life-spirit", «ла (bla), жизненный дух», after
  Berzin's glossary, in the readings, the la mansion (*bla skar*) and
  Gaṇḍa's long reading (WB's «བླ་ཚེ»). `CatalogTest` checks every date in
  both languages.

#### T2.17 Russian terms by WB's words — built 2026-10-08 (SPEC §8.2)

- **Gap.** The catalog gave one Russian word to different WB terms:
  «свершение» for the yoga Siddhi, the element pair *dngos grub* and the
  named combination *grub*, «юность» for *lang tsho* and *gzhon*; and
  several to one: *'phel* was «рост», «возрастание», «приумножение» and
  «продвижение», the burning «жжение», «сочетание жжения» and «сжигающая
  дата», *mi 'phrod* «недостаток» beside «несовместимость». The calendar
  reads *rtag myos* as a tiger (*stag*).
- **Built.** *dngos grub* достижение (yoga and pair), *grub* свершение;
  *lang tsho* юность, *gzhon* юноша; *'phel* and the pair's *'phel 'gyur*
  возрастание, приумножение left to the increasing rites (*rgyas*); *mi
  'phrod* несовместимость. WB spells the burning *sreg* and *bsreg* alike
  (p. 177 «སྲེག་སྦྱོར», ch. 34 «སྲེག་ཚེས», [burning-dates.md](sources/burning-dates.md)) and
  names both the earth–fire pair and *gtan spang* a burning combination,
  so all three are сожжение: «сожжение», «сочетание сожжения», «дата
  сожжения». «нектар», «ваджра» and «радость» each stand for one WB word
  (*bdud rtsi*, *rdo rje*, *dga' ba*) in two reckonings and stay. *rtag
  myos* is WB's on the table's heading (vol. 1, p. 149, img. 159, its ར
  beside «བརྟན»'s) and in its short reading (vol. 2, p. 333): «вечно
  ликующий» stays ([combinations.md](sources/combinations.md)).
  `CatalogTest` fails when two WB terms share a Russian name or one WB
  word loses its Russian one.
- **English, the same rule** (the owner, 2026-10-08: follow WB). English
  had the same two collisions, *'khon 'dzin* and *mi mthun* both
  "discord", and its pair names followed the Sanskrit while their
  readings named the Tibetan. Now *dngos grub* attainment, *gzhon* young
  one, *'khon 'dzin* (Vaidhṛti) enmity; *'phel* and *'phel 'gyur* growth
  ("increasing" stays the increasing rites'); *phun tshogs* perfection,
  *mi 'phrod* incompatibility, *mi mthun* discord in the reading too,
  *dga' ba* joy for the yoga Harṣaṇa as for Nandā. `CatalogTest` checks
  both languages. The Russian read-through (L3) sees the new words.

#### T2.18 Election by activity — built as E1–E3, 2026-10-09 (SPEC §5.14)

The calendar's "choice of time" lists a month's good and bad days for one
of 25 works, ranked. The app weighs every work on every day already
(SPEC §5.12); the election reads that weighing across days, so the WB
voices still to come (T2.11, T2.13) change its results without changing
it. It is item E below, built 2026-10-09.

#### T2.19 The birth weekday, the birth mansion and the element's weekdays — built 2026-10-08 (SPEC §5.8, §5.12, §10.3)

- **Gap.** WB p. 338 names the birth weekday, one's own weekday (the *bla*
  weekday, one with it: p. 346, p. 312) and the mother's, friend's and
  enemy weekdays of one's element, and the birth mansion; the app builds
  p. 330's days by the birth animal only. Open question 14 settled what
  each is: the element is the birth year's life force ("applied the same
  way", the tables pp. 345–346), the birth weekday the weekday of birth
  (p. 379), the birth mansion the mansion of the birth date (Phug pa Lhun
  grub rgya mtsho). The mansion of conception stays unbuilt (no source
  defines it).
- **Work.** Compute them from the birth date; show each in "For you" with
  p. 338's works (the birth and own weekday: contests, trade, pleading a
  case, races, archery; the mother's and friend's good; the enemy's every
  work avoided, E6; the birth mansion: offerings, serving the lama,
  giving, a new house, planting trees). Where one of them and a p. 330
  day fall on the same weekday, one row. Not weighed (T2.3; what WB says
  of a person's days against the day is under E, *The person's days and
  the hour against the day*).
- **Done when.** Vectors for the test birth date (1976-06-01);
  `CatalogTest`; SPEC §5.8, §10.3; Russian.
- **Built.** `ownDays` (core `tibetan/`): the birth weekday, the
  weekday's place among the five of the life force's element
  (`elementWeekday`, the weekdays' elements of the *nag rtsis*, vol. 1,
  p. 257) and the birth mansion; readings `Texts.OWN_DAY` with p. 338's
  works, the mother's and friend's "anything" (p. 330), the child's
  middling (no dot), the enemy's "every work" to avoid. Every weekday
  holds one of the five, so with a birth date every day has a row. The
  roles of the weekday, with the birth animal's personal day, are one
  Almanac row, "Your weekday" with each one's dot, its sheet giving each
  reading in turn, and one entry in the brief's "For you" (`sharedTone`);
  the birth mansion its own row. `OwnDayTest` checks the table of p. 346
  cell by cell, that each animal's anti day (*gshed gza'*, p. 330) is an
  enemy weekday of its life force, and the test birth date (a Tuesday,
  Fire Dragon, life force earth, birth mansion Ārdrā, 12 returns in
  2026); `DaySummaryTest`, that nothing is weighed and one weekday is one
  entry. Checked on the emulator in English (8 October 2026: "Anti day ·
  Enemy weekday") and Russian (1 November 2026: «День удачи · День недели
  матери» and the birth mansion), and with no birth date (no row).
- **Left.** The element's mansions by the life force (p. 330, tables
  p. 345: own, mother, friend, child, enemy quarters and the grave
  mansions), which would put a second row on every day: built on the
  Health screen (H1, 2026-10-15); the mansion of
  conception (no source defines it); E6's exception for the enemy weekday
  and the death mansion.

#### <a id="t2-20"></a>T2.20 The times within the day — M, built 2026-10-09

- **Gap.** WB's almanac writes what changes within a day (vol. 1, p. 177,
  [almanac-page.md](sources/almanac-page.md), entries 5, 7–9, 18): the
  second mansion when the moon enters one in daytime, the mansion's change
  "rough, in *chu tshod*"; a skipped yoga with the one before; where Viṣṭi
  begins and ends (the later half of the 4th, 11th, 18th and 25th, the
  earlier half of the 8th, 15th, 22nd and 29th); the sun's terms (*dbugs
  thob*, *khyim 'pho*, *sgang*) in the date they fall in. The app gives the
  mansion, yoga and karaṇa at daybreak only (SPEC §5.8) and shows no sun's
  term.
- **Rule (the owner, 2026-10-09).** Everything as the sources give it, WB
  first: where WB gives a rule it is built, where it gives no weight none
  is invented. So the second mansion and the skipped yoga are written
  beside the daybreak ones, not weighed (WB only says to write both), and
  the sun's terms are reckoned as WB's almanac reckons them, not by the
  astronomical sun (the day's sme ba keeps its own sourced count, SPEC
  §5.11).
- **Work.** Read WB ch. 15 (vol. 1, p. 180 ff., img. 190 ff.) on the scan
  for how *dbugs thob* and *khyim 'pho* are reckoned: its opening weighs
  the present custom against an earlier one and seems to leave both
  standing (etext, «…ད་ལྟའི་ཕྱག་རྒྱུན་དང་། །སྔོན་མ་གཉིས་པོ་གང་བདེ་ཡིན»); write what it
  settles into almanac-page.md. Then, from Janson's arithmetic (the moon,
  the true sun, the end of each lunar day): the end of the day's mansion
  and yoga, the half lunar days' bounds, and the sun's terms by WB's rule.
  Rows: a second mansion and a skipped yoga each beside the daybreak one,
  with its time; Viṣṭi's span on the karaṇa row and the hours panel; the
  sun's term in the Lunar day section.
  The earth lords of the hour (WB vol. 2, pp. 235–236: *g.yu mdzod sngon
  mo*, the hour's *bla mkhyen*, *sa bdag khang brtsegs*, *dus tshod sa
  rgyal* with *pi ling 'phar ma*'s hours, the black hours), found by T2.13
  ([earth-lord-courses.md](sources/earth-lord-courses.md)), are times within
  the day too: read and build them on the hours panel.
- **Done when.** Vectors against Henning's calendars where they give the
  times, and against WB's rule for the sun's terms; SPEC §5.8, §10.3;
  checked on the emulator in both languages.
- **Built** (SPEC §5.8, §5.13, §10.3; [almanac-page.md](sources/almanac-page.md),
  *The times within the day*; [earth-lord-courses.md](sources/earth-lord-courses.md),
  *the earth lords of the hour*). WB ch. 15 read on the scans: it leaves
  the present custom (the true sun) and the earlier (the mean sun) both
  standing; the app keeps the measures it lists, 36 terms read from number
  words, each kind stepping by 2;15. `DayTimes`: the second mansion by
  daylight, the skipped yoga, Viṣṭi's span, the sun's terms;
  `EarthLordCourses.blackHour`; readings `SUN_TERM`, `HOUR_EARTH_LORDS`,
  `BLACK_HOUR`. Checked: `DayTimesTest` against Henning's figures, now in
  henning-phugpa.tsv (moon, sun, yoga sum and the date's end to the chu
  srang on all 2,245 days; the mansion changes, skipped yogas and over 400
  Viṣṭi spans worked by WB's rules on Henning's printed figures; a *dbugs
  thob* worked by hand); on the emulator in English and Russian, 7, 9, 14
  and 27 October 2026 (the 8th month's *sgang* then at 01:44, Uttaraphalgunī
  from 16:30, Viṣṭi 08:33–21:16, the skipped Vajra 09:01–04:06) and the
  hours panel (the black hare hour of a mouse date, the earth lords, the
  Viṣṭi arc). Then the hour's *bla mkhyen* on its triad's *klung rta* and
  the hour's *sa rgyal* on the four-slayer in front, by WB vol. 1,
  pp. 254 and 235 (the triads' *klung rta* and the animals' places, the
  four-slayers counted up and down); checked in `DayTimesTest` (each
  *klung rta*'s element is the year's luck of §5.9) and on the emulator in
  both languages (the hare hour: the snake's upper south, the horse's
  lower south; the ox hour: the pig's upper north, the dragon's
  south-east). Last, the hour's hidden earth lord on its animal's place
  (vol. 2, p. 221), the hour's sky dog over the twelve places by the
  year's rule (p. 197), and the *sa rgyal* the other way, *pi ling 'phar
  ma*'s hour of each season-month (p. 236, the late summer's dog hour
  from the Zhol print), as another view (removed 2026-10-11 with every
  earth lord's other view, SPEC §5.13); and the sun's terms by WB's step,
  the excess's chu tshod times 14 (*yid*) and its chu srang divided by 6
  (*ro*), in whole chu tshod (open question 15, answered from Ngag dbang
  bzang po's two restatements of the line in the *Kun 'dus chen mo*),
  which puts the 8th month's *sgang* of 2026 at 01:00 on 8 October. Checked in
  `DayTimesTest` and on the emulator in both languages (the tiger hour of
  9 October 2026: the earth king the other way on the hare's place, the
  garuda, the sky dog's head on the tiger's place). And the burning date
  begun in daylight (entry 11), which the dates' ends now give: shown on
  the day before with its time and WB's hook (1 October 2026, the 21st
  from 12:22, checked in both languages). Daytime, for it and the second
  mansion, is WB's own day length by the true sun (ch. 15's values at
  each *sgang*, p. 182's 1;10 a sign-month), not the place's sunset.
  Built in full.

#### <a id="t2-22"></a>T2.22 The *dbyangs 'char* entries and the twelve links — built 2026-10-10 (SPEC §5.11, §10.3)

- **Gap.** WB's almanac writes on each day the vowels and consonants of
  the Kālacakra and the *dbyangs 'char* with their elements and sense
  objects, the date's stage (child, youth, adult, old, ripe), the
  "hundred feet" table over each mansion, and the twelve links counted
  from the month's *sgang* (vol. 1, pp. 177–178, entries 3, 4, 12, 17 of
  [almanac-page.md](sources/almanac-page.md)). None is built. WB attaches
  no reading of the day to them here: the stages are read against a
  person's name (vol. 2, p. 305), a link as a birth sign (vol. 2, p. 384).
- **Rule.** As T2.20: written as WB writes them, with no reading or weight
  it does not give.
- **Work.** Read their rules on the scan: the *dbyangs 'char*'s in WB's
  second preliminary chapter, to which p. 177 refers («སྔོན་འགྲོ་ལེའུ་གཉིས་པ»),
  and the *gtan le* of ch. 13; the twelve links' rule (vol. 1, p. 19,
  etext) with p. 177's table for months of 28 to 32 days from *sgang* to
  *sgang* (it needs T2.20's *sgang*). Build what is calculable as rows of
  the Lunar day section, each balloon saying what WB says of it.
- **Done when.** Vectors from WB's model almanac (vol. 1, pp. 154–171,
  whose day rows carry these entries); SPEC §5.8, §10.3; both languages.
- **Built** ([day-letters.md](sources/day-letters.md); `DayLetters`,
  `DayLettersTest`). Read on the scans: ch. 2's rules (pp. 16–19), the
  wheel of the mansions (ch. 12, p. 97), the links' table (pp. 150–153,
  with WBZ img. 171–172) and the model almanac's day boxes, which are
  WB's *gtan le*, the fixed entries of each date. The Kālacakra's vowel,
  syllable, element and sense object; the *dbyangs 'char*'s, its halves
  reversed (the long vowels and ka–da on the 16th–30th); the stage with
  the five-fold cycle; all checked against 27 boxes of the 11th month and
  the 12th's. The twelve links by the table from the day of each *sgang*,
  all twelve rows read cell by cell, three in the test, the 10th month's one odd cell kept as
  both prints have it, with 28–32 days by p. 177's rule; one stretch of
  33 days in 2000–2049 (2009) has no link. The hundred feet: the moon's
  quarter and its syllable. Four rows of the Lunar day section, each
  opening its reading. Checked on the emulator in English and Russian
  (10 October 2026: nā, o da, ripe, ignorance on day 4 of 31,
  Uttaraphalgunī's 3rd quarter pa). With the foot, the moon's mansion's
  face-on and right and left fangs across the wheel of the hundred feet,
  which WB draws and names cell by cell (vol. 1, pp. 96–97), reckoned as
  p. 98's worked fang of Kṛttikā lays them out (on 10 October 2026,
  Uttaraphalgunī: right ma, ḍa, Punarvasu; left pa, Libra, Scorpio, bha;
  Uttarāṣāḍhā face-on), and the fangs of the sun, the five planets and
  Rāhu over their mansions: WB's «ལྔ་སྒྲ་ཉི་མ», the five planets, Rāhu and the
  sun (open question 17, answered). The planets' and Rāhu's places by
  Edward Henning's software for the generalised Phugpa epoch, ported to
  `Planets` digit by digit and checked against his program on every day
  of 2000–2047 and 1,000 months of Rāhu ([day-letters.md](sources/day-letters.md)).
  Built in full.

#### <a id="t2-21"></a>T2.21 The month's own entries — built 2026-10-10 (SPEC §5.11, §5.13, §10.3)

- **Gap.** WB's month heading (vol. 1, p. 176) writes the black months
  (*zla nag*), whether the month is long or short, the weekday that rises in the month (*gza' dar gud*:
  roughly Saturday in the tiger, horse and dog months, Mars in the mouse,
  dragon and monkey, the Moon in the pig, sheep and hare, Jupiter in the
  bird, ox and snake; finely by the element of the month's first
  weekday), eclipses, and seasonal signs (the Ṛṣi's seven days, the
  poisoned waters, a comet). None is built.
- **Work.** Read on the scan: the black months (vol. 2, p. 212, *ki kang
  zla nag*, and vol. 1, pp. 183, 340, 343; the black days that follow their rule,
  vol. 2, p. 235, are built by T2.13), the weekday's rise against its
  works (vol. 2, p. 312: «ཕྱུགས་གཟའ་དར་ཡང་ཕྱུགས་མི་སྐྱེལ»), WB's eclipse
  reckoning (vol. 1, p. 62 ff.), and where the seasonal signs are dated.
  Build each that is calculable in the month balloon; the weekday's rise,
  if it changes a weekday's works, as part of the weekday's voice.
- **Done when.** Each entry built with its vector or written off with the
  reason in [almanac-page.md](sources/almanac-page.md); SPEC §5.11 and
  §10.3.
- **Built** ([month-entries.md](sources/month-entries.md); `MonthEntries`,
  `MonthEntriesTest`). Read on the scans: p. 176's heading, p. 183's and
  p. 212's black months with p. 359's results, ch. 16's signs and their
  table, the model almanac's month lines. The month's days, long or
  short, checked against every whole month of Henning's calendars. The
  weekday's rise both ways, the fine one against the model almanac's three
  month lines (the verse's friend «སྐྱོད», moves, not the etext's «གུད»);
  p. 312 lifts no avoidance for a rising planet, so it changes no
  weighing. The black months and Kikang's black months (p. 212's twelve
  year lines) as two earth lords' courses on their days, shown and not
  weighed, the month's thirds by WB's notes (the *sgang* the 11th–20th).
  The sage's and the pig's seven days by the true reckoning's mean sun at
  10;43,30 and 5;46,30, against WB's own 65-year table for 1990–2100 (the
  table's date, or the next where its part is 12, as p. 189 allows): in
  2026 the pig's from 16 July, the sage's from 21 September. The comet by
  p. 186's count, the years since 1027 as the *Kun 'dus chen mo*
  restates the line. All in the month balloon, the seven days as rows of
  "Also today" too. **Written off: the eclipses** (WB ch. 9), moved to
  T2.23: Rāhu's epoch reads 1687 by the number word and 1987 by the
  editors' bracket, and KD's later constants stand a month from WB's
  (open question 16, since answered: 1687, by Henning's reckoning); the
  solar rule needs the *byed rtsis*; and as read
  the lunar rule finds 13 of 23 real lunar eclipses of 2015–2030 with 14
  false ones. Checked on the emulator in English and Russian.

#### <a id="t2-23"></a>T2.23 The five planets and the *byed rtsis* — built 2026-10-10 (SPEC §5.11, §10.3)

- **Gap.** WB's full almanac writes, at each month's head, the five
  planets' slow and fast motion and their meetings, and the omitted and
  doubled days of both reckonings, the *byed rtsis* beside the *grub
  rtsis* (vol. 1, p. 176, [almanac-page.md](sources/almanac-page.md)); the
  middle almanac may write the *grub rtsis* alone (p. 178). The app
  reckons the sun and the moon by the *grub rtsis* only (SPEC §5).
- **Rule.** As T2.20: what WB's full almanac writes is built, with no
  weight WB does not give.
- **Work.** The planets by Janson's arithmetic (*Tibetan Calendar
  Mathematics*, the planets' chapters), checked against Henning's
  calendars; the *byed rtsis* from WB's own rules (vol. 1, the chapters
  on it, to be found and read on the scan). Then the month balloon gives
  what the full almanac's heading gives.
- **Done when.** Vectors against Henning for the planets and against WB's
  worked examples for the *byed rtsis*; SPEC §5; both languages.
- **And the eclipses** (moved from T2.21, 2026-10-10;
  [month-entries.md](sources/month-entries.md)): WB ch. 9 (vol. 1,
  pp. 56–70), on Rāhu's head and tail by p. 34, its ten sections from
  whether the moon or sun is seized to the results by month. Rāhu's
  epoch and constant are settled (open question 16, answered 2026-10-10:
  1687 and 209, Henning's reckoning, built in `Planets`); they wait on
  the *byed rtsis*, which the solar rule uses, and on the lunar rule's
  misses against the sky. Done when a worked example or almanac agrees.
- **The planets' places are built** (T2.22, `Planets`, after Henning's
  software, checked against it to the last unit): what is left here is
  the heading's slow and fast motion and the meetings, the *byed rtsis*
  and the eclipses. Rāhu's place is built, and is WB's own (question 16).
- **The owner's rule (2026-10-10).** What can neither be used nor change
  the weights or the verdict is not shown, however WB writes it: "info
  for the sake of info is useless". It holds for every block after this
  one; the entries already built under the rule above stay until the
  owner says otherwise.
- **Built** ([month-entries.md](sources/month-entries.md); `Eclipses`,
  `ByedRtsis`, `EclipsesTest`, `ByedRtsisTest`). Read on the scans: the
  heading's line (p. 176), ch. 4's *byed rtsis* (pp. 31–32) with its
  *grub rtsis* (p. 29, whose 2·M + 15 is Janson's index carried to 1687),
  ch. 5's Kar myang reckoning (p. 36), ch. 6's planets' four motions
  (p. 40), ch. 9's eclipse rules (pp. 59, 62, 64–65). **The eclipses are
  built:** ch. 9 reckons them by the abridged tantra's sun, the *byed
  rtsis*, and so built every full moon (79) and new moon (33) WB's rule
  marks in 2000–2049 has a real eclipse (Meeus, ch. 54,
  `tools/eclipse_vectors.py`); with the true reckoning's sun the rule
  found 27 of 72 umbral eclipses and marked 31 full moons with none,
  which is why T2.21 wrote them off. They are shown on their day in the
  Almanac, neutral, with WB's multiplied merit (p. 62); they name no
  works. The *byed rtsis* is built only as their reckoning. **Left out by
  the owner's rule**, each read and reckonable: the *byed rtsis*'s
  omitted and doubled dates and its five places of each date, both
  reckonings' month figures, the planets' slow and fast motion at the
  full and new moon, Rāhu's figure, the Kar myang Lord's meeting.
  **Not built:** the eclipse's time, size, length and results (ch. 9,
  sections 2–8 and 10), which name no works, and p. 64's two exceptions
  for the sun (Mercury or Venus with it; the sun in Cancer, and the
  first day of the sun's crooked motion, its entry into Capricorn),
  which WB's readers make "hard to seize" rather than "not seized" and
  the sky contradicts as read (open question 18, answered 2026-10-10
  as far as the sources go). Checked on the emulator in English and
  Russian.

#### <a id="t2-24"></a>T2.24 The day animals by WB — built 2026-10-10 (SPEC §5.10)

- **Gap.** The day animal (the *nyi ma*, the lunar date's animal) weighs
  by KP's lists only (SPEC §5.10). WB gives the twelve day animals'
  results of its own just before the hours of rule 2 (vol. 2, pp. 356–359,
  img. 364–367: from the tiger, works good and bad and remedies, then the
  opposed pairs, «སྟག་སྤྲེལ་གཉིས་ལ་འདུན་ཁྲོམ་སྤང»); they are not read.
- **Rule.** WB above all (T2.10–T2.18): where WB names a work for a day
  animal, it joins the day animal's lists first, as the mansion verses
  joined the mansion's (T2.5).
- **Work.** Read pp. 356–359 on the scan with two readers, write them into
  a sources file with the lists by eye, and join them to the day animal's
  voice; measure the change on 2000–2049 as T2.5 did.
- **Done when.** `DaySummaryTest` keeps a day each list decides; SPEC
  §5.10; both languages.
- **Built** ([day-animals.md](sources/day-animals.md); `DayAnimalVerses`).
  Read on the 1996 scans (img. 364–367) with Yigdzin-1 and MITRA and the
  etext as third witness, every list word and every disagreement by eye:
  Yigdzin-1 dropped the dragon's line beside its woodcut, MITRA the whole
  monkey verse; the pig's «དགའ་སྟོན», celebrations, read at 5×. Each verse
  names works to avoid and good, lawsuits by direction, then the earth
  lord's seat and remedy, which are ch. 31's twelve seats (already built)
  and are not built again; five of the six opposed pairs join both
  animals' avoid lists, the bird's and hare's «གཏད་སྟོན» is left in doubt
  with some twenty words of the verses. The verse's lists join the day
  animal's first; WB above all, so the activity lists lose each entry
  that names a work the other way from the verse (a hare day's marriage,
  a pig day's suppressing the *sri*; a joined entry goes whole, the
  dragon's and dog's "hunting and theft"). 32 new wordings, in both
  languages. Measured on 2000–2049: tones unchanged, the days' works from
  1,650,091 to 1,681,946 (31,983 added, 128 gone, 518 changing side), the
  day animal deciding 49,784 instead of 17,797, days against their tone
  2,067 to 2,018. `DaySummaryTest` keeps 4 October 2026 (seeking friends,
  by the horse's verse alone), 3 October (felling trees avoided on a snake
  day), 7 October (feasts on a dog day, by the lists alone) and 6 December
  2026 (suppressing the *sri*, good by the pig's verse against the lists);
  the October election's wedding order, the hare's and horse's hours and
  1 November's counts moved with it. The day animal's sheet now says its
  lists are the day's in general, not only for the dead. Checked on the
  emulator in English and Russian; store shot 1 retaken (its count).

#### <a id="t2-25"></a>T2.25 The Lunar day section by use — built 2026-10-10 (SPEC §5.11, §5.12, §10.3)

The owner asked which Lunar day rows serve a reader; by the rule that
nothing is shown that can neither be used nor change a weight or
verdict, and the owner's decisions of 2026-10-10:

- **The date's mewa** opens a reading, and the *kun phan me long*'s boxes
  that name its numbers (left out in 2026-10 as "not calculated") were
  read on KP and KP2: sixteen works. **The twelve links** likewise, 22
  works; "skye" alone (birth or the sense sources) left out, boxes 50, 53
  and 55 not settled on the scans. Both weighed with the trigram as one
  voice, last ([kp-activities.md](sources/kp-activities.md)).
- **The hundred feet** moved to Your day: the fangs on the birth mansion
  and the six holders by WB vol. 1, pp. 97–98, read on the Zhol print;
  the spear and great spear (p. 99) in Also today; shown, not weighed
  (no rank in p. 376, the owner's choice). p. 98's rule for the day's
  date, sign and letters is not built: 64% of days, and it does not say
  whose letters. The five harms of p. 97 are read and not built.
- **Out:** the Kālacakra's and *dbyangs 'char*'s letters (WB reads them
  against a name; building p. 305 with a name vowel declined by the
  owner), the moon's foot and wheel cells, and the sun's terms row.
- **Short rows** (the owner: "do not bloat the screen"): the *bla mkhyen*
  row gives the direction alone, the earth lords' row the courses' names.
- **Checked:** `ElectionalTest` pins every sme ba and link entry to the
  scan reading; `HundredFeetTest` the holders' count with Abhijit and
  2000–2049's strikes on the test birth mansion (Ārdrā) and spears;
  `DaySummaryTest`'s days against their tone 2,018 to 2,006. Emulator in
  English and Russian (10 and 19 October 2026).

#### <a id="t2-26"></a>T2.26 The year's and the month's earth lords — planned 2026-10-11, built 2026-10-26 (SPEC §5.13, §10.3)

- **Gap.** WB's almanac writes, at the head of each month, the month's
  wheel and the charts of its scattered earth lords (vol. 1, p. 176,
  img. 186; [almanac-page.md](sources/almanac-page.md), *The month's
  heading*), and the year's earth lords' charts in the year's front
  matter (p. 176). Chapter 31 counts 231 earth lords of the year and 124
  of the month (vol. 2, p. 174, img. 182): the year's from p. 175 (the
  kings and ministers, the year's *hal khyi* and *sa rgyal*, the black
  years, the nine black ones, *nag mo dgu skor*, p. 191, the sme ba's
  nine gods, p. 192, the forty-five palace gods, p. 195, the sky dog male
  and female); the month's from p. 199 (img. 207: sixty-four bad
  directions, the black months, *bum stong*, the month's *hal khyi*,
  *lto 'phye*, the month's *nag mo dgu skor*, the scattered earth lords,
  *ba dan khra bo*, *snang sel*, *'gram 'phye*, *'gog ku*, the hidden
  twelve, *lag rdum* …) to the date animal's earth lords (p. 222). Most
  stay in a direction for the year or the month, with the works to avoid
  there (a bride, funerals, building, digging) and their remedies. Built
  so far: the black months and Kikang's (T2.21) and the *bla mkhyen*'s
  yearly avoidances (vol. 2, p. 180). The list above is the etext's; none
  of it is read on the scan. **How the almanac writes them** (RD2,
  2026-10-11): the year's front matter draws a wheel of the year and
  the next with the sme ba, the directions to avoid and the clean ones,
  the nine black ones and the date's and hour's charts
  ([almanac-page.md](sources/almanac-page.md)); the month head the
  month's wheel and the scattered earth lords' charts, or fewer. All
  the charts are drawn in vol. 1, ch. 13 (pp. 116–147,
  [wb-contents.md](sources/wb-contents.md)). The model almanac draws
  none: each month head names *bum stong*, the five gods (*lha lnga*)
  and the nine (*lha dgu*) with their directions, twelve months that
  vol. 2, pp. 211–213 and vol. 1, p. 135 confirm, the vectors for this
  block, and a dated entry or two with works (the water demons' king,
  the earth lords' king), whose rule is not found
  ([month-entries.md](sources/month-entries.md)). *bum stong* by the
  month's animal and by the sun's sign part within the month; which
  the app follows is to settle in the build.
- **KP names some of them.** The *kun phan me long*'s boxes name works
  for *se byi*, *hang phan*, *zla klung*, *se shar*, the *se*, *pi ling*,
  *tsang kun*, *dbul*, *nyi nag* and *gnam stong*, left out as "not
  calculated" ([kp-activities.md](sources/kp-activities.md)); once they
  are calculated those entries join the boxes' lists.
- **D4, settled** (the owner, 2026-10-26, on the search below): the
  earth lords stay outside the weighing; each is shown with the works it
  bars in its place, direction or time and with its remedy (screening
  and mending, *sgrib bcos*), and changes neither the day's tone nor any
  work's verdict. This holds for all of them: the year's and month's,
  and the date's already built, which are shown and not weighed today
  (SPEC §5.13). A work barred only in one direction weighs for neither
  side of the day, as a work qualified by a direction does today (SPEC
  §5.10). It replaces *Counted* (the owner, 2026-10-11: the works an
  earth lord names counted in the weighing, one that names no works
  shown with a grey dot). D4 asked, before the build, since WB's order of strength (vol. 2, p. 376) places
  no earth lord: their rank (last, with the trigram, the date's mewa and
  the link, as the boxes' entries are, SPEC §5.12 and T2.25, or another);
  whether the date's earth lords already built (T2.13's courses, the
  great black day, the black months and Kikang's, shown and not weighed
  today) are counted by the same rule; and how a work avoided in one
  direction counts, as a work qualified by a direction weighs for neither
  side today (SPEC §5.10).
  **Searched for D4, 2026-10-26** ([weighing.md](sources/weighing.md),
  *What the three searches give D4*): no text ranks the earth lords, so
  each of the three is still the owner's choice. The texts searched were
  WB itself, the regent's replies, the manuals, the ground rites, the
  Men-Tsee-Khang almanac and modern works. What they agree on:
  - KP and SY close the weighing of the day's results and then send the
    earth lords to screening and remedy "as the occasion comes".
  - An earth lord bars its place, direction or time whatever the day's
    good, and a good day serves its rite without lifting the bar.
  - The date's earth lords stand among the day's results.
  - A work avoided in one direction is met by place or facing, and is
    never counted against the day.

  The inference closest to the texts is a model with no rank: the
  year's and month's lords stay out of the weighing and bar their works
  in their place with the remedy beside them. D4 takes it. Questions
  408–419 follow from the search; none of them holds the build.
- **Work.** Read ch. 31, pp. 175–221, on the scans (PLAN.md) into a topic
  file: each earth lord with its course (by the year's or month's animal,
  the season or the year's mewa), its place, works and remedy, and what
  reckons it; build what is calculable. A sheet with two tabs, **Year**
  and **Month**, opened from the year's and the month's balloon at its
  own tab, since the balloons are too small for these: each tab the
  earth lords of the shown year or month on a compass, as Rāhu's and the
  *bla mkhyen*'s, each opening its reading and works; the month balloon's
  long entries move into its tab where the owner says. The day page shows
  the year's and month's earth lords beside the works they bar, with
  their remedies, not in the works' verdicts (D4).
- **Block.** [25](#block-25); reads [RD2](sources/readings/rd2.md), [RD3](sources/readings/rd3.md), [RD4](sources/readings/rd4.md), [RD5](sources/readings/rd5.md), [RD6](sources/readings/rd6.md); waits on [42](#block-42) (built) for the shape its readings are written in ([X1](#x1)).
  [30](#block-30) (P3) waits on it.
- **Built 2026-10-26.** `YearMonthEarthLords` (core) places 44 of the
  year's lords by the year the last winter solstice opens, each on its own
  entry day (question 34), and 55 of the month's by the month's animal;
  `LordTexts` gives each a reading in the shape, written from RD3 and RD4
  by five writers in parallel (the works it bars as wordings, *Remedy*,
  *How it falls* by the engine), not weighed (D4). The app's sheet has a
  Year and a Month tab with a compass of the lords on the twelve animals'
  places and the eight directions; the year's and the month's balloons
  open it at their tab, a row in Also today opens it, and the day in
  brief lists the day's works the lords bar and where. Choices stated in
  SPEC §5.13 for the owner to overrule (the *se ba bla mkhyen*'s outer
  place only; "following" as the year behind; *bum stong* by the month's
  animal). Not built: the lords whose place the text does not fix, the
  palace gods, Gogku, the bride's sky dogs (P3) and the month's lords that
  fall on dates (SPEC §5.13, *Left out*); the KP boxes' *se byi*, *hang
  phan* and the like stay "not calculated", since D4 keeps the lords out
  of the weighing the boxes feed. Checked: `YearMonthEarthLordsTest` (the
  model almanac's twelve heads for the empty vase, the five gods and the
  nine; the move at the solstice; the black years by the year's sme ba),
  `CatalogTest` and `TextsTest` over every lord in a sixty and every
  month, `:core:test` and `:app:testDebugUnitTest` in full; the emulator
  in English and Russian (both tabs, readings, the brief's block, the
  balloon action), at font scale 2.0 and in landscape; the release build
  for raw keys.
- **Done when.** Vectors from the model almanac's month heads (vol. 1,
  pp. 154–171) where it draws them; `DaySummaryTest`'s counts updated;
  `CatalogTest`; SPEC §5.12, §5.13, §10.3; both tabs and the page checked
  on the emulator in English and Russian; the release build checked.

#### <a id="t2-27"></a>T2.27 WB's days of the twelve links — built 2026-10-15 (SPEC §5.11, §10.3)

- **Gap.** T2.22 counts the day's link by vol. 1's table, and T2.25 weighs
  it by the *kun phan me long*'s boxes. WB's own readings of the links'
  days (vol. 2, pp. 351–356, img. 359–364;
  [white-beryl-ch33.md](sources/white-beryl-ch33.md)) are not built: for
  each link's day, from ignorance, the works good and to avoid, washing
  and new clothes, the four directions for one's aims, a birth on it, a
  loss, the course of an illness and a remedy; p. 356 sets the links on
  the hours. Found in the etext on 2026-10-11 and read on the scan the
  same day (RD1, [day-letters.md](sources/day-letters.md), *WB's days of
  the twelve links*): the day is the link the almanac writes by vol. 1's
  table, so these join the link already counted; p. 356 gives only the
  hours, no works, and its last line is open question 19.
- **Work.** Join their works to the link's lists as ch. 34 joins the
  boxes (WB's plain word over the box's, T2.6), so that they weigh where
  the link weighs; the directions, the birth, the loss and the remedy in
  the link's sheet, the illness to H1. p. 356's hours carry no works, so
  they add at most the hour's link to the hours panel, and only once
  question 19 settles the last two.
- **Block.** [24](#block-24); reads [RD1](sources/readings/rd1.md), which [26](#block-26) (H1)
  reads too for the links' illness lines; builds on [42](#block-42) for
  the shape its readings are written in ([X1](#x1)).
- **Done when.** A test pins each link's lists to the scan reading;
  `CatalogTest`; `DaySummaryTest`'s counts; SPEC §5.11; both languages.
- **Built.** `LinkVerses` holds each verse's works good and to avoid,
  with washing the head, washing the body and new clothes, and
  `Texts.TWELVE_LINK` joins them ahead of KP's boxes as the day animal's
  verses are joined (one `verseFirst` for both); fourteen new wordings.
  Each link has its reading in the shape of §8.1: the ruling with the
  woodcut's figure, *Setting out*, *Remedy* and *A birth today*, in
  English and Russian; the old paragraph on the table's count is gone
  (the count stands under the sheet's title, the rule in SPEC §5.11 and
  day-letters.md), so X10's allowance fell from 180 to 174.
  `LinkVersesTest` pins each verse's washing and clothes sides and a work
  of each verse to the scan reading, and the join. Over 2000–2049 the
  days whose lists run against their tone go from 2006 to 2047; October
  2026's haircut and wedding orders move, the same days; 4 October's
  friends gain feeling beside the horse, and 28 January's war loses the
  Zon trigram, the sense sources naming taking a town good. Left out, as
  the Work says or as the shape requires: the loss (no row holds it), the
  illness (H1, built 2026-10-15 as the link's Illness row), p. 356's hours (question 19), and the unidentified words
  (day-letters.md, *What the app takes from them*). Checked on the
  emulator in both languages (contact's day, 2026-10-15).

#### <a id="t2-28">></a>T2.28 Corrections from the readings — planned 2026-10-13, built 2026-10-15 but for D11 and D13; the year of age's predictive pebble (RD18, D16) added 2026-10-20 (SPEC §5.9.1, §5.10, §5.13)

- **Gap.** Readings done since the built items they check (the *Left
  open in built work* rows) found entries that the scan reads otherwise
  than the app; each topic file says what changes, and none is built:
  - **KP's tents and awnings** ([RD443](sources/readings/rd443.md), [word-hunts.md](sources/word-hunts.md), q544) — found 2026-12-12: «ཕྱ་ཐེར» is «ཕྱར་ཐེར», a pitched awning of woven cloth, not felt; `wording.sewing_tents_and_felt` ("sewing tents and felt", Russian «шитьё шатров и войлока») becomes sewing tents and awnings, in every language. **Built 2026-12-14**: the key renamed `wording.sewing_tents_and_awnings` ("sewing tents and awnings", «шитьё шатров и навесов»), and `wording.sewing_and_pitching_tents` with it ("sewing and pitching tents and awnings", «шитьё и установка шатров и навесов»): the mansion verses it renders read «སྦྲ་ཁྱིམ་ཕྱ་ཐེར་འཚེམ་འབུབས» (p. 315) and «སྦྲ་ཕྱར་འཚེམ་དང་འབུབས» (p. 319), the same cloth, and the verse of the avoid list «སྦྲ་ཕྱར་འཚེམ»; ch33.md's English with them. The app's other "felt" render «ཕྱིང» and stay. Checked: `:core:test`, `kb.py check`.
  - **Daikoku's 子祭** ([RD442](sources/readings/rd442.md), [deity-days.md](sources/deity-days.md), q1386, q1397) — found 2026-12-12, **a decision for the owner**: the 華実年浪草, the 日次紀事 and the 日蓮上人一代図会 put the 子祭 on the eleventh month's (first) 子 day every year, a rite apart from the 甲子祭, while the app (`Kyureki.festivalOf`, the owner's rule of 2026-11-24) shows the 子祭 only in a month without a 甲子. Whether to show both days when the month has a 甲子 is the owner's choice; the 甲子祭's text may keep calling the eleventh month's 甲子 the foremost as the 日次紀事's Kyoto custom, not as today's practice. **Decided and built 2026-12-14** (the owner: every year): `Kyureki.festivalOf` gives the 子祭 on the eleventh month's first 子 day every year and the 甲子祭 on its 甲子, the 甲子祭 alone where the two fall on one day (2026: 16 December; 2027 has both, 11/2 and 11/14); the 子祭's reading says it is kept every year, the 甲子祭's calls its 甲子 the foremost "in old Kyoto"; the 華実年浪草 added to the 子祭's sources. Checked: `KyurekiTest` over its years, the CLI for 2026 and 2027, the 子祭's sheet on the emulator in English and Russian.
  - **The building rule's doors** ([RD446](sources/readings/rd446.md), [ch28.md](sources/corpus/wb/ch28.md), q330) — found 2026-12-12, **a decision for the owner**: p. 42's «མ» and «བུ» are the mother and son of the person's life-force element (Zhechen Gyaltsab, zg:p271-272), not the thunder and wind trigrams, so no thunder or wind rows are added; beside the general doors (khen the sky, khon the earth) the trigram falling as the life force's mother is a sky door and its son an earth door. Whether the house rows gain that person's layer is the owner's choice. **Decided and built 2026-12-14** (the owner: add it): `Building.lifeForceDoor`, `BuildingSign.TRIGRAM_MOTHER` (sky) and `TRIGRAM_SON` (earth) with their readings in English and Russian, the remedy p. 42's for the trigram (the Avataṃsaka); a personal row is not repeated where khen or khon already puts the trigram on the same door; ZG's executioner's door (the enemy) is not in WB's rule and is not added. Checked: `YearOfLifeTest` (the mother and son for wood and iron; sixty birth years, both sexes, ninety years each), `CatalogTest`, the year of age of a fire dragon man in 2026 on the emulator in English and Russian (the row and its sheet).
  - **Ch. 33's mansion verses** ([RD159](sources/readings/rd159.md), `corpus/wb/ch33.md`) — checked 2026-11-06: Anurādhā's good list gained rites for long life («ཚེ་སྒྲུབ», the machine's «ཚེ་སྣུབ»); Jyeṣṭhā's «ཆུ་ཀ་ལེན» stays drawing water channels, the sense RD176 gives it (q649); «རྗོན» (q630) is a dead end and the list stands.
  - **KP's activity table** ([O1](sources/readings/o1.md)): the links and sme ba of boxes
    5, 7, 20, 48, 50, 53, 55, 59 and 60 as
    [kp-activities.md](sources/kp-activities.md), *What the table should
    now carry*, lists them, box 53 split into its two halves, and box 53's
    Tiger, Dragon and Ox days and the trigram *zon* moved from the bad to
    the good of both halves.
  - **Ch. 34's works** ([O2](sources/readings/o2.md), [white-beryl-ch34.md](sources/white-beryl-ch34.md),
    *Ch. 34's entries that read two ways*): marriage has the 9th, 14th,
    18th and 22nd bad (the 9th added); learning writing and astrology has
    the 1st and 6th bad, not the 16th.
  - **The 9th hair date** ([O3](sources/readings/o3.md), [hair-dates.md](sources/hair-dates.md),
    *The 9th's «མོད་འགྱུར»*): `reading.HairDate.9`, now "Youthfulness",
    says that young women become many, in every language.
  - **Tuesday** ([O7](sources/readings/o7.md), [weekdays.md](sources/weekdays.md), *O7: what
    the reading by eye changes*): the good list gains saddling horses and
    mules, after horse racing, as the verse orders it, and with it the
    election's weekday list for saddling.
  - **The horse day's witness** ([O8](sources/readings/o8.md), [earth-lords.md](sources/earth-lords.md),
    *Change for a build*): `reading.EarthLord.HORSE`'s witness sentence
    adds that on the journey with the corpse no horse is used, and the
    funeral door and the horse's back are avoided, the Russian to match.
  - **Capricorn's combination period** ([O10](sources/readings/o10.md),
    [combination-period.md](sources/combination-period.md), *What each
    period means*): WB p. 374 gives Capricorn a good list beside
    its woodcut, which the etext dropped: ordination, sowing, ponds,
    canals and wells, taking on servants, water work, travel, freeing the
    bound, taking a maidservant, work with four-footed animals, setting
    out on the road, lawsuits, seeking lasting things, washing the hair,
    suppressing the sri, theft, planting flowers and trees, killing.
    `Texts.DUS_SBYOR`'s Capricorn gains it as its good list; its avoid
    list (from «རབ་གནས་ལྷ་ཁང») and the verdict "avoid" stay. KP's
    sign-by-hour table is BDRC file img. 81–82, not 79–80, wherever a
    source cites it.
  - **The dream images held back by «བགྲོད་མིན་ལ་ཞུགས»** (q813, 2026-11-14,
    [claims/svo-bgrod-min-la-zhugs-is-agamyagamana.md](sources/claims/svo-bgrod-min-la-zhugs-is-agamyagamana.md)):
    the Svapnohana's clause is a sixth image of its list, agamyāgamana
    (going to a forbidden woman), not a limit on the other five. The five
    image claims (`dream-struck-by-weapons`, `dream-creatures-on-body`,
    `dream-filth`, `dream-blood-flowing`, `dream-bathing`) and the
    `dream-unsettled-words` row still list the clause as unsettled, and the
    picker (`Dream.kt`) holds those images back; a block revises the claims
    and decides whether to offer them. It rests on the Agni Purāṇa's parallel
    list read on the scan, an inference, no commentary on the clause being
    known. An owner's decision: offer them now, or wait for a commentary. **Decided and built 2026-12-14** (the owner: offer them now): the Svapnohana's row, auspicious, joins struck by weapons, creatures on the body, the dirt washed away, filth and blood flowing (`DreamImage`'s specs, `DreamVerdict.<image>.SVO` in English and Russian); the five image claims and `dream-unsettled-words` say the clause is settled; the sixth image, the act itself, is not added to the picker (no image of the catalogue holds it). Checked: `:core:test` (`DreamTest`, `CatalogTest`), the dream screen on the emulator in English and Russian.
  - **The 65-year table's test comment** ([O10](sources/readings/o10.md),
    [month-entries.md](sources/month-entries.md)): the print has ༢༧ in
    column 12 and ༨ in column 15 where the step rule gives 29 and 2 (and
    ༡༣ in column 25, the desired part ༧ in column 18), like-shaped digit
    slips on both scans. `MonthEntriesTest`'s values are the rule's and
    stay; its comment, "read on the scan", says the print's slips instead.
  - **KP's boxes on the scan** ([O10](sources/readings/o10.md),
    [kp-activities.md](sources/kp-activities.md), every bullet *The scan
    (O10f) reads otherwise*): box 18 names no khrums in its bad half
    (khrums smad good, the trigram *khon* bad); box 21's good dates 1, 6,
    14, 16, 25, 26 and bad 11, 22, 24 (question 153; its «བྱི» the mouse
    road, not a Mouse day); box 22's 14th on both sides; boxes 28 (Wednesday,
    Thursday), 30 (Friday) and 54 (Sun, Moon) bracketed, neither side; box
    35's bad khrums is khrums smad; box 37's bad half adds the Dog and Tiger
    days and li and khen; box 48's good mansion sa ga, lag bad; box 55's
    mansion lists as the file gives them, KP and KP2 alike; box 56's gro
    bzhin neither and the Tiger day bad; box 33 adds the link 'du byed, box
    49 snron, box 57 sme ba 5, all good.
  - **Ch. 34 beside KP's boxes** ([O10](sources/readings/o10.md),
    [white-beryl-ch34.md](sources/white-beryl-ch34.md), *The chapter's lists
    whole (O10f)*): where a box is unread or reads otherwise, WB's work
    gives it: work 3 the Mouse day good; work 14 box 16's three month dates
    (11th month 27th, 12th 25th, 1st 23rd, bad), the bad run 16–19 and the
    good dates (question 156); work 29 box 32's «མི་གཡང་བཟང»; work 30 box
    31's khrums smad; work 31 box 33's second date the 22nd; work 32's good
    sme ba 4 for box 34's 9; work 36 box 39's dates; work 38 bra nye good
    only for taking a widow into service; work 46 box 44's dates; work 49
    KP2 box 51's dates. Which reading the app takes where WB and KP differ
    follows WB above all (SPEC §8).
  - **The eight classes' first spring month** ([O10](sources/readings/o10.md),
    [earth-lord-courses.md](sources/earth-lord-courses.md), section 28):
    p. 232 reads «སྦྲུལ་ཐེབས་བཅོ་ལྔའི་ཚེས་ལའང་ཐེབས»; `reading.EarthLord.SDE_BRGYAD`'s
    "and on the 15th too" gains "at the snake hour", the Russian to match.
    No date changes.
  - **The year of age's predictive pebble** — built 2026-10-22 ([RD18](sources/readings/rd18.md),
    [verdicts.md](sources/verdicts.md), *What is counted* and *What a tie
    lays*): `YearOfLife.predictive()` counts every pebble and lays none on
    a tie (SPEC §5.9.1, "even, none"). The notes (vol. 2, p. 490), Mipham's
    reading of p. 381, count each place once by its colour, a mother's
    three white as one white, an enemy's two black as one black, and lay a
    speckled pebble on a tie; so does every tie rule of WB and its notes.
    The predictive pebble becomes white, black or speckled by places;
    SPEC §5.9.1's "even, none" and "Gyurme Dorje's chart 6.2 lays its
    predictive pebbles otherwise" are rewritten (chart 6.2 is the notes'
    rule). A place with both colours counts as speckled; a speckled
    pebble reads WB's "white and black, two" reading with Mipham's note
    (D16, decided 2026-10-20). The catalog's Russian follows.
  - **The marriage match concluded** — built 2026-10-22 as R3o–R3q but
    for R4's part ([RD21](sources/readings/rd21.md),
    [verdicts.md](sources/verdicts.md), *The marriage match concluded*;
    block [31](#block-31) left point 7 and the bad years' whole unbuilt): point 7, the
    siblings' number (p. 359; the notes, p. 525), is now read: each
    spouse's life force, body, power, luck and birth mewa counted by
    element (wood 1, earth 2, water 3, fire 4, iron 5) and summed; the
    larger sum wins, equal is good, the man defeated takes Mañjuśrī's
    wheel; the two sums together even agree, odd disagree. The bad years
    (pp. 353–354), shown per spouse, gain the notes' one deciding pebble
    for the couple: black if both are born in them, speckled if one,
    white if neither, a woman's bad year above all (p. 524). Each aspect
    of the single match can name its kind, a spouse of karma, kin or
    enmity, the inner meetings of earth and water karma and of fire, iron
    and wood kin (p. 355; Sangye Gyatso's reply 113; the notes, p. 524);
    the whole stays "in general", no sum of kinds. For R4 (block
    [58](#block-58)): a bad birth reckoning of either spouse overrules a
    good match (p. 364; the notes, p. 526).
  - **Block 31's open points read** — the hidden and the aspects' mewas
    built 2026-10-22 as R3n; point 10's relations and `RaisingMonth`'s
    orphaning month built 2026-11-05, the moment as R2z ([O16](sources/readings/o16.md), open questions
    161–165; [marriage.md](sources/marriage.md),
    [year-of-life.md](sources/year-of-life.md),
    [reckonings.md](sources/reckonings.md), *Open questions 161–165
    (O16)*): the match's hidden (point 4, R3c) and the four aspects'
    mewas (R3) can be built: the body's mewa is the birth mewa, the life
    force's "four up" the birth mewa less three, the power's "four down"
    plus three, counted round 1–9; the luck's the mewa of the triad's
    wind-horse year in the same sixty, by WB p. 255 its birth mewa (the
    *Moonbeams* its life-force mewa; question 234); the body-cut wheel
    holds li–khon, zon–dwa, gin–zin, kham–khen (the notes, p. 524). Point
    10's relations (R3c): four-executioner three places either way
    (p. 235), grave the tomb of the life-force element (p. 258), taken
    between the spouses' months, days and hours, and with them the
    enemy, «དགྲ་དུར» being enemy and grave (question 235, answered by
    [RD42](sources/readings/rd42.md), 2026-10-23: the notes' gloss of the same compound, p. 478). Raising the child (R2k): «དྭ་ཟླ» is the orphaning month, so
    `RaisingMonth`'s "heavy for the father / mother / the child" may read
    as the month that orphans the child of the father, the mother, and
    the child's own (question 236 on the notes' line); the mansion stays
    unbuilt, Revatī named both very bad and accomplishing (question
    237). The moment (ch. 30, not built): the date's trigram starts by
    the month's triad (li, zin, dwa, kham) and runs forward, its mewa
    1, 4, 7 by the month's place in its season and up one a date; the
    day's and night's lengths divided by eight and nine from dawn
    (questions 238, 239).
  - **The moment's fighting mewa and earth's own place** ([RD145](sources/readings/rd145.md), 2026-11-03,
    [reckonings.md](sources/reckonings.md), *The moment's examinations*): the
    mewa that fights the nine squares (p. 165) is the power-mewa, which Mipham's
    notes put four down from the moment's mewa («དུས་ཀྱི་དབང་སྨེ», 5 yellow
    gives 8 white), not the year's mewa itself, where `Moment.squares` takes the
    year's; and the own-place lines name earth only among the results, so the
    built centre has no line behind it. **Decided and built 2026-12-02** (the
    owner: Mipham's power-mewa): `MomentPlaces.power`, the year's mewa four
    down, fights the nine squares; a role of one's own place that falls on
    earth is not shown (SPEC §5.9.5).
- **D16, decided 2026-10-20 (the owner: Mipham's word above every source but WB, SPEC §8; the speckled pebble's reading after [O17](sources/readings/o17.md)–[O19](sources/readings/o19.md))** ([RD18](sources/readings/rd18.md), open questions 170–172,
  [verdicts.md](sources/verdicts.md)): what a place with both colours
  counts as (a son's meeting, one white and one black; the breath-taking
  and womb stages) no text read says. Gyurme Dorje's chart 6.2 counts a
  son's meeting black; the notes on the dead (p. 502) put a mixed year
  with the speckled. And a speckled predictive pebble has no reading of
  its own in pp. 384–385; the decisive pebbles' "white and black, two"
  (pp. 381–384) may be the one meant. Whether the app counts a mixed place
  as Dorje does, leaves it out of the count, or waits for a reader of the
  tradition, and whether a speckled pebble shows the "white and black,
  two" reading or none, is the owner's; until then the count stays as
  built.
  O17 (2026-10-20, [verdicts.md](sources/verdicts.md), *D16: the worked
  examples*): the notes' own table (vol. 2, p. 489) rules out a son
  meeting counted black, which Gyurme Dorje's chart 6.2 needs; no single
  count fits both (question 186).
  O18 (2026-10-20, *D16: the Moonbeams*): the *Moonbeams* lays a son's
  meeting, and the breath-taking and womb stages, as a half (ཕྱེད་མ), one
  pebble apart from both colours, which fits the notes' table counted as
  left out or as one of each, not Dorje's chart; how a half counts and
  what a half verdict foretells it does not say (questions 188–190).
  **Decided** (the owner, 2026-10-20): Mipham's notes decide where WB is
  terse, so Gyurme Dorje's count (a son's meeting black) is not followed.
  A place with both colours, a son's meeting and the breath-taking and
  womb stages, counts as speckled: Mipham puts a mixed year "with the
  speckled" (vol. 2, p. 502, read on the scan by RD18) and counts each
  place by its colour (p. 490), and a speckled place adds to neither side;
  his own table (p. 489) comes out so in every row (O17), and the
  *Moonbeams*' half agrees. The build counts white and black places only
  and lays a speckled pebble on a tie. **Open**: what a speckled
  predictive pebble foretells (questions 172, 190); until a reading is
  found, how the app shows it is the owner's, once O19 reports.
  O19 (2026-10-20, *D16: WB, the notes and the manuals*): Mipham (vol. 2,
  p. 495) lays a son meeting as one speckled pebble counted for neither
  colour, which the decision above already follows. For the reading: WB's
  pp. 381–384 "white and black, two" readings, which WB calls the ordinary
  verdict, are the speckled verdict's in the *Good Vase* and the Drukpa
  *Mirror*; WB's illness chapter reads a speckled verdict as undecided,
  with rites; Mipham calls the speckled "somewhat weak", leaning to the
  bad (questions 172, 190, 191).
  **Decided** (the owner, 2026-10-20): a speckled predictive pebble reads
  WB's "white and black, two" reading for that aspect (vol. 1, pp. 381–384,
  the ordinary verdict, with its rites), and beside it Mipham's note that
  a speckled pebble, counted for neither colour, is "somewhat weak" if it
  comes, roughly with the bad (vol. 2, p. 495, said of the illness
  reckoning's pebbles; named so). Questions 172, 190 and 191 stay open
  for a reader of the tradition; the build does not wait on them.
- **D17, decided 2026-10-25 (the owner: by Mipham, as D16): the year of age's obstacles read through the aspect they meet** ([RD20](sources/readings/rd20.md),
  [verdicts.md](sources/verdicts.md), *The year of age gathered*; R4, block
  [58](#block-58)): Mipham's notes (vol. 2, pp. 492–495) read each obstacle
  of the year through the person's aspects: a harsh year is harsh or not
  "by fighting that year against one's own year's vitality and the rest";
  a tomb year met as the own tomb itself or the slayer's tomb as enemy is
  a great danger, as mother, friend or son a small one; the undertakers are
  bad when they meet an aspect as enemy; the *dza zor* without cutting the
  vitality seems to be no fault; the nine-multiples' tomb years bad as
  oneself or enemy, mild otherwise. The app shows every obstacle WB lists
  for the year, each with its reading. Whether the year of age's Together
  grades or leaves out an obstacle by the notes' meeting, and for the harsh
  years which meeting makes one harsh (the notes name the fight but not
  its count), is the owner's; the household round waits besides on open
  question 258 (its zigzag and fold for a household other than five).
  **Decided** (the owner, 2026-10-25): the notes decide, as in D16. The
  year of age's Together grades each obstacle by the meeting the notes
  give it, the vitality first: a tomb year met as itself or as enemy a
  great danger, as mother, friend or son a small one (p. 493); the
  nine-multiples' tomb years bad as itself or enemy, mild otherwise
  (p. 494); the undertakers bad where they meet an aspect as enemy, and
  the *dza zor* a fault only where it cuts the vitality (p. 494). The
  harsh years are graded by the same fight: the notes gloss the triad's
  "in decline" as "meeting the enemy" and have the thirteenth examined
  for whether the current year cuts the body and the power (p. 492), so
  a harsh year is harsh where the current year meets the aspect as enemy,
  not otherwise. An obstacle the notes clear (no fault, no enemy meeting)
  is left out of the Together, as outweighed factors are left out of the
  brief; the sections below still show every obstacle WB lists, each
  with its reading. No count the notes do not make: the obstacles are
  graded, not summed. The household round still waits on question 258.
- **D18, decided 2026-10-25 (the owner): the dead's trigram and mewa are the descended ones at death** (open questions 260, 272;
  [claims/dead-trigram-fallen-to.md](sources/claims/dead-trigram-fallen-to.md)):
  where ch. 29 says "died on li" or "the trigram and mewa of death" without
  saying whose, the build takes the dead's trigram and mewa of the year of
  age at the year of death, as the regent's reply 152 reads the tenth
  examination and as the first examination's roots already do (the notes,
  p. 500). The questions stay open for a reader of the tradition.
- **D19, decided 2026-10-25 (the owner): the circles count the years inclusively** (open question 301;
  [claims/circles-zg-worked.md](sources/claims/circles-zg-worked.md)):
  "as many years as lived" from a circle's starting year is the app's age,
  the starting year itself the first, so the year reached is the start
  plus the age less one, as Zhechen Gyaltsab's worked example and UT's
  count of years fit.
- **D20, decided 2026-10-25 (the owner): the circles are built without their mewa pebble** (open question 368):
  the four settled pebbles of each circle, life force, body, power and
  luck, are built with their readings; the mewa pebble waits until how
  its two mewas are joined is read.
- **D21–D23, decided 2026-10-25 (the owner): the thirty starting points as the circles** (open questions 259, 301, 306;
  [claims/thirty-circles-whose-element.md](sources/claims/thirty-circles-whose-element.md),
  [claims/thirty-count-years.md](sources/claims/thirty-count-years.md),
  [claims/thirty-board-groups.md](sources/claims/thirty-board-groups.md)):
  D21, each point's pair of years is taken in the element related to the
  person's power, the birth year's own element, as the notes gloss the
  same phrase for the circles; D22, the count from the pair's year runs
  inclusively, the pair's year the first, down from its male year for a
  male birth year and up from its female year for a female one; D23, each
  point's check n is the eight fighting pebbles' pebble n of p. 453, as
  the notes' grouping of the checks (1, 3, 5; 2, 4, 6; 7, 8) fits.
- **D24, decided 2026-10-25 (the owner): the moment's element is the present hour's power** ([claims/moment-asker-year.md](sources/claims/moment-asker-year.md),
  [claims/moment-eight-places.md](sources/claims/moment-eight-places.md)):
  the *bya ra* of ch. 30's later reckonings (pp. 166–170), which the notes
  gloss as the moment's power, is the element of the present two-hour
  sign, the one the hour's element readings already reckon.
- **D13, the owner's word first** ([O10](sources/readings/o10.md), open question 150,
  [month-entries.md](sources/month-entries.md), *Kikang's black month*):
  `reading.EarthLord.KI_KANG_ZLA_NAG.RABBIT` and `.BIRD` say "at sunrise"
  on «ཉི་ཤར»; the etext, Yigdzin-1 and the Gser thang reprint at 4–7× read
  «ཉི་མྱུར», whose time of day is not settled. Whether the two readings
  drop the time until a reader of the tradition answers, or keep "at
  sunrise", is the owner's; until then they stay as built. **Settled and
  built 2026-12-02**: question 150 had been answered on 2026-10-18 (the
  Zhol print carves «ཉི་སྨྱུར», the late afternoon), and the owner chose
  "the late afternoon": both readings, the month balloon and
  `MonthEntries.DayTime.LATE_AFTERNOON`.
- **D11, the owner's word first** ([O10](sources/readings/o10.md), open questions 141–143,
  [lunar-dates.md](sources/lunar-dates.md)): three lunar dates as built
  rest on readings the scan does not bear out. Date 6's "No more children
  follow one born today" rests on a «མེད» the scan does not print
  («སྐྱེས་བསྟུད», read on dates 1, 11 and 21 as "children follow one
  another"); date 3's "Whoever is born today" is «གང་བསྟུད», "whichever
  boy or girl follows"; date 1 reads «ལམ་ཞུགས་རྟེན», where «རྟེན» may be
  a work of its own, making supports. Whether the app follows the scan
  now, in the plain sense of its words, or keeps the line out until a
  reader of the tradition answers, is the owner's; until then the three
  stay as built. **Settled and built 2026-12-02** (the owner: "follow the
  scan"): date 6's birth row reads "children follow afterwards" (ch. 34's
  sixes, q142), date 1's good list names making images beside setting out
  (q141, as date 18's «རྟེན»); date 3 stays, ch. 34's threes reading
  «གང་བསྟུད» as the child born (q143).
- **Work.** The lists in `Texts` and the table's boxes; the two readings
  in the catalog with their Russian; D11's three dates once it is
  settled. No reading is needed: all of them are done.
  - **Ch. 27's words** ([RD75](sources/readings/rd75.md), [RD67](sources/readings/rd67.md); `corpus/wb/ch27.md`): «ན་ཟླ་སྟོན་མོ» is the age-mates' feast and «འུར་ཞོགས» an alarm (not a raid, if the letter is འ; q366), «ཚད་ཟླ» is «ཚང་ཟླ» in ZG; the «བརྗེ» set is the spiritual friend's in ZG (q365); wherever the app renders these, the wording changes. Waits on the owner for q366's letters. Checked 2026-12-02: no reading, wording or row of the app renders ch. 27's «ན་ཟླ་སྟོན་མོ», «འུར་ཞོགས», «ཚད་ཟླ» or the «བརྗེ» set, so nothing changes; q366's two letters stay open in their question.
  - **Ch. 34's mtho** ([RD73](sources/readings/rd73.md); `corpus/wb/ch34.md`): ch. 32 and ch. 34 agree on four mtho to the navel at twelve finger-breadths each, so a build needs no plot length; work 24 reads «སྐྱས» (gifts); q438's «རང་མཐོ» stays open.
  - **Ch. 33 p. 313's planets** ([RD79](sources/readings/rd79.md); `corpus/wb/ch33.md`, wb.2:p313): a direction rule for war and journey (the eight planets round the directions from the east) and the weekday's rising dates by animal triad (tiger, horse, dog Saturn's; mouse, dragon, monkey Mars's; bird, ox, snake «ཕུང»'s; pig, sheep, hare the Moon's), new to the app; machine state only, so a build waits on a reading by eye and on q449–q453 (the owner decides whether the app takes them). Read by eye since (RD85, RD159) and q449–q453 answered; **the owner (2026-12-14): both.** **The rising date built 2026-12-14** (the rough way only, the owner's choice: the fine count is not settled, q376): `MonthEntries.risingDate`, the date's animal in the weekday's planet's triad, a lucky row in "Also today", not weighed (SPEC §5.11), its reading and *How it falls* row in both languages; checked by `:core:test` (`MonthEntriesTest`), `:app:testDebugUnitTest`, `ru_check` and on the emulator in English and Russian on 17 December 2026 (Jupiter on a bird date). **The direction rule** (the eight planets round the directions from the east, the weekday's planet's own direction good and the one facing it bad, for war, a road and aims) is not built: by it the weekday's planet's own direction is good on Tuesday (south), Wednesday (north) and Saturday (west), where the weekday readings (SPEC §5.11) name those directions bad for setting out, so the owner left it out on 2026-12-14; it stays in the pool (claim *wb-planets-directions-for-war-and-journey*).
- **Rule from here on.** A reading that finds a change for a build adds
  it to this item's list, with its row and topic file, and the item
  keeps a block until every entry is built; the readings' launcher does
  it while bookkeeping (sources/PROTOCOL.md).
- **Block.** [50](#block-50); reads [O1](sources/readings/o1.md), [O2](sources/readings/o2.md), [O3](sources/readings/o3.md),
  [O7](sources/readings/o7.md), [O8](sources/readings/o8.md), [O10](sources/readings/o10.md); D11 for the three lunar dates, D13
  for Kikang's time. [43](#block-43)
  (X3, X4) and [46](#block-46) (X7) reword these readings and build on
  it.
- **Done when.** A test pins each changed list to its topic file;
  `DaySummaryTest`'s and the election's counts updated; `CatalogTest`;
  SPEC §5.10 where it describes the boxes; Tuesday, the 9th hair date and
  a horse day on the emulator in both languages.
- **Built** 2026-11-05 (block 50): point 10's relations and the
  orphaning month. The two births' month and day animals read for enemy,
  grave, small grave, seventh and four-slayer, all mutual, with the rite
  against parting and the Ratnakūṭa (`MatchReckoning.timeMeetings`, family
  `MatchTime`, SPEC §5.9.3); the hours wait, the app not asking a person's
  birth hour. 46 of the 144 ordered pairs of animals agree. `RaisingMonth`
  names the father's, the mother's and the child's own orphaning month: the
  father's by which the mother dies, the mother's bad for the father, the
  child's by which both die (the notes, pp. 488–489; the mother's on
  p. 489 is stated, the other two the reading of
  claims/orphaning-month-kills-the-other-parent.md, question 236).
  Checked: `BirthTest` (the four-slayers, the notes' mouse and dragon, the
  small grave, a free pair, every relation mutual), `CatalogTest`,
  `:app:testDebugUnitTest`, the emulator in English and Russian (a couple
  of 1976 and 1978, agreeing months and days on a small grave, both
  sheets; a man of 1984 in the mother's orphaning month), the release build
  in both.
- **Built** 2026-10-22 (block 50): the year of age's predictive pebble
  by places (`YearReckoning.places`, `predictive` now white, black or
  speckled), a speckled pebble reading WB's one white and one black of its
  aspect with its rites and the notes' "somewhat weak" (four new readings,
  English and Russian); the grid's count and each predictive row now by
  places. Checked: `YearOfLifeTest` (chart 6.2 recounted: vitality
  speckled 3:3, body and destiny white, luck black), `CatalogTest`,
  `:app:testDebugUnitTest`, the emulator in English and Russian (a fire
  dragon man, 2026 and 2030, the speckled destiny's sheet). No release
  build: no enum key added.
- **Built** 2026-10-15 (block 50), every entry above but D11's and D13's:
  - The print's boxes (`Electional.PRINT`) as O1's table and O10f's
    bullets read them: the links of boxes 5, 7, 20, 50, 53 and 59, the
    sme ba of boxes 48, 50, 55 and 57, box 53's good column, and the
    scan's readings of boxes 18, 21, 22, 28, 30, 33, 35, 37, 48, 49, 54,
    55 and 56. Box 5's bracketed craving is middling by WB's work 4
    (question 103 answered); box 21's 11th, 22nd and 24th are bad for
    breaking in oxen only, which WB's work 9 qualifies too, so they count
    for neither side whichever way question 153 is answered.
  - Chapter 34 beside the boxes (`WhiteBerylWorks`): marriage's 9th,
    learning's 1st and 6th and the link formation, work 3's Mouse day,
    work 9's dates (the 19th for the box's 14th; its 29th, built as plain
    bad, is qualified and goes), work 14's 19th for the box's 20th and its
    three dates of one month (Hor 11/27, 12/25, 1/23, `Factors.monthDates`,
    joined to the date's lists in that month by `Texts.electionalDate`),
    work 32's sme ba four for the box's nine, work 38's bra nye
    qualified. What the chapter reads otherwise or calls middling is
    taken from both sides (`WhiteBerylWorks.NEITHER`). The chapter's
    notes add, plainly named: the link feeling for servants (work 38),
    ageing and death for bathing (34), contact for fire offerings (45,
    where the box qualifies it), the trigram li for bloodletting (33),
    the 14th bad for sowing (23). Works 30, 31, 36, 46 and 49 were
    already joined (T2.6); work 29's «མི་གཡང་བཟང» qualifies lag and
    gro bzhin, which box 32 had on neither side already. Work 14's good
    run is the 21st to the 25th since 2026-10-18 (question 156: WB's own
    usage reads the run, KP the 21st and 25th alone; the owner chose the
    run), and a month's own date outweighs the plain date on the other
    side (the 12th month's 25th, the 1st month's 23rd, bad).
  - Tuesday's good list has saddling after horse racing; the 9th hair
    date reads "Young women become many"; the horse day's witness has
    the journey with the corpse, in its *A death today* row (X7); the
    eight classes strike on the 15th "at the snake hour"; Capricorn's
    period has its good list, with three new wordings (freeing the bound,
    taking a maidservant, work with four-footed animals); KP's
    sign-by-hour table is cited as img. 81–82; `MonthEntriesTest` names
    the print's four slips. All in English and Russian.
  - Tests: `ElectionalTest` (the boxes read again; the chapter where the
    boxes are unread or read otherwise; a date of one month), the counts
    (days against the tone 1946 → 1945, after the clothes split; 28 lists name a link), the
    Kṛttikā day of 2026-01-28 (the Zon trigram and the sense sources now
    name war good, outweighed); `TextsTest` checks the combination
    periods' and the month dates' wordings too. `CatalogTest`'s
    allowances unchanged.
  - **Found by the readings of 2026-11-17, for a block to build once the
    app is checked against them (none built):** the Crab's own srang
    measure on WB p. 53 is 360, not 340 (q768: the six measures sum to
    the page's 1800 only so; `wb-ch08-crab-srang-measure-is-360`; the
    p. 53 rough-division cell 7740 would then be 7760, an inference not
    seen on the scan); the black times of WB vol. 2 p. 236 are number 16,
    not 11, and Rāhu's bracketed numbers there are 6, 10, 13 where the
    machine read 66, 100, 12 (`ch31-gaps.md` wb.2:p236d); on pp. 381–382
    the mansion numbers are Khra 11, Byama 12, Byeu 13, Lagsor 16, Shes
    26 (`ch34.md`, thirteenth pass); ch. 19's divisors are 65 (p. 213)
    and 804, 3528 (p. 214) (`ch17.md`, ninth look). Which of them the app
    uses is for the block to check; a change to a reading waits on the
    owner where it touches a number the app shows.

#### Order

1. T2.1, T2.2 and T2.3 are built.
2. T2.4, the display half: built 2026-10-07.
3. T2.7 and T2.8 built 2026-10-07.
4. T2.5 built 2026-10-07; T2.6 built 2026-10-08.
5. The reading half of T2.4 built 2026-10-10; T2.9 built 2026-10-09.
6. WB above all: T2.10 built 2026-10-08; then
   T2.11 (built 2026-10-09; it added T2.20 and T2.21), then the small ones T2.16 (built 2026-10-08), T2.17 (built 2026-10-08) and T2.15 (built 2026-10-09),
   then T2.12 (built 2026-10-08), T2.14 (built 2026-10-09) and T2.13 (built 2026-10-09);
   then T2.20 (built 2026-10-09), T2.21 (built 2026-10-10) and T2.22 (built 2026-10-10), T2.24 (found and built 2026-10-10); T2.23 built 2026-10-10; T2.25 built 2026-10-10.
7. T2.19 built 2026-10-08; with it E6's "For you" half has its enemy weekday.
8. Found 2026-10-11, checking the page against WB's own almanac and
   chapters: T2.27 (built 2026-10-15), then T2.26 (D4 settled and built 2026-10-26).
9. Found 2026-10-12 and 2026-10-13 by the O readings: T2.28, before the
   X blocks that reword the same readings; built 2026-10-15 but for D11 and D13.

#### Not planned

- The day by the clan's element (*rus chen*, WB ch. 31, p. 225): it needs
  a Tibetan patrilineal clan, which the app's readers do not have, and WB
  confines it to reckoning for the dead.
- Whatever needs a clan, of anyone (the owner, 2026-11-06: only Tibetans
  have one, and 2026-10-15): the death's eye's thirteen root pebbles and
  verdict, the years counted together on the same pages (cut-off, power,
  mother, friend), the clans' strikes of p. 114, and the special pebble
  and what cuts the father (R2b, R2aa), built and taken out in block
  [72](#block-72). No decision waits here; a reckoning that asks the clan
  goes without it, and the app asks no one's clan.
- KP box 47 (averting rites, every entry a kind of rite) and KP's charts
  (SPEC §5.10).
- Rāhu's course by the hour on the hours panel: the text names times of
  day, not clock hours (SPEC §5.13).
- WB's yoga ranking verse (question 1): the yoga's dot comes from its
  other verses (SPEC §5.11).
- From the calendar compared in [tibetastromed.md](sources/tibetastromed.md),
  what WB does not support: its "old style" (the month animals from the
  tiger; WB's model almanac gives the 1st month the dragon), its
  "protectors of the teaching" (no such course in WB), the house god's
  10-day cycle (WB's *khyim lha* moves by season, p. 204), the sky
  medicine by the day's trigram (WB's *gnam sman* is by one's own year,
  vol. 1, p. 401: T4 material), its weekday groups by birth year, and one
  column only of the special days' table (WB gives both).
- Anything resting on Bon texts alone (the owner, 2026-10-08): SN's six-day
  cycle for setting out, its eight classes by date, its six gods and six
  black days (*gdags kyi lha drug dang nag drug*), Bon festivals, and
  Khyung sprul's *dpyad gsum dag rtsis*, a reformed calendar arithmetic of
  its own (the calendar's «Че сум так ци»).

### <a id="t3"></a>T3. Element colours — built 2026-10-09 (SPEC §10.3)

The sme ba shows in the colour of its box (SPEC §10.3), the four aspects
with the pebbles of the year, month, day and hours are built (SPEC §5.9),
and so are the personal mansions (SPEC §5.8). What is left waits on design:

- **Element colours:** wood green, fire red, earth yellow, iron white, water
  black or blue (Berzin 4; first cited here as Berzin 3). The day's element appears only inside the day
  line, so it first needs a place of its own on the page.
- Whole days stay uncoloured, as on the 旧暦 page (SPEC §10.4). The element
  pair already marks four of its ten pairs as inauspicious.
- **Built.** The day's element is weighed nowhere: the element pair is
  the weekday's and the mansion's, vitality and body count the lunar
  date's element. The owner chose (2026-10-09) to move the whole day line
  down: weekday and planet were already the Almanac's weekday row, and
  the day sign ("Earth Bird") is now the first row of the Lunar day
  section, its element glyph in colour, its balloon giving element,
  animal and gender. The colours are not Berzin 3's, which names none,
  but Berzin 4's: the sme ba numbers' colours with their elements (iron
  white, water black, "black is equivalent to blue", wood green, earth
  yellow, fire red). Water is drawn blue, and wood and fire lighter than
  the printed boxes, so that a thin glyph reads on the dark page. Only
  the day sign's glyph is coloured; the year line and the combination's
  element glyphs stay muted.

### <a id="t4"></a>T4. Divination — built 2026-10-09 (SPEC §5.9.1, §10.3)

- **Built: the element calculation (*'byung rtsis*) of the year of age**,
  from WB vol. 1, chapter 21 (pp. 255–258) and chapter 24 (pp. 380–416),
  read with Yigdzin-1 and MITRA and the rules on the scan, with the
  *Moonbeams* (KD vol. 3) where WB is silent
  ([sources/year-of-life.md](sources/year-of-life.md)): age in the Tibetan
  count; the natal mewa (the 九星 year count, confirmed by WB's 1687 and
  Gyurme Dorje's 180-year captions); the mewa of the year of age (WB's
  circuit by the birth year's gender, every cell of Dorje's Table 2.11);
  the trigram of the year of age and the progressed sign by the person's
  gender; the 24 decisive pebbles of the six basic signs, the hour of
  reckoning being the present one, with the predictive pebble of each
  aspect by WB's count (chart 6.2's 24 cells as the vector); the twelve
  sectors of growth and decline with their pebble ranks; the harsh years,
  the nine-multiples and the mewa's four small obstacles; every result
  with WB's reading, in English and Russian. Shown in a year sheet from
  the year's balloon. Checked on the emulator in both languages (a man of
  1976, a woman of 1990 in her own-animal 37th year, a person without a
  gender) and in a release build.
- **Left, with why** (each in the sources file; the owner accepted these as outside block 13 on 2026-10-09, and chose not to ask for the mother's birth year):
  - the natal trigram (*skyes spar*): the mother's trigram in the year of
    the birth, which needs the mother's birth year, a further personal
    datum for the owner to decide on; with it the secret obstacle (*gsang
    keg*) and the natal trigram readings (WB ff. 180b–182a) would follow;
  - the obstacles of spouses (*bza' shug*), of the parents' and ancestors'
    deaths (*dur keg*), and the household readings: they need the other
    people's signs;
  - planned since 2026-10-11, the two above on relatives added to each
    saved person (P1, P2), and the year of age moved to the Reckonings
    section (R1);
  - the progressed sign's four counted signs (lifeline, peg, sky and earth
    extension, p. 387): WB does not say which aspect of the counted sign
    meets the subject's, and Dorje's chart 6.3 reads otherwise;
  - built since (2026-10-09, the owner's word): the rest of chapter 24's
    obstacle years, pp. 409–416: the combined nine-multiple, the
    nine-multiple meeting the tomb, the trigram's and the mewa's
    nine-multiples, the four tomb years and the black undertakers, the
    progressed sign on a tomb, the tomb sign, the mewa's doors and the
    aspects in decline, each with its reading; checked on the emulator
    (a woman of 1990 in 2021, her own great tomb and a black undertaker; a
    man of 1976 in 2020, his 45th, the fourth combined nine-multiple);
  - not built, with why: the clan's nine-multiple (no clan); the mewa's
    nine-multiple readings by kind of person, which WB gives as what
    "some hold"; the month's tomb days, which are days with no reading;
    the coloured and household pebbles (pp. 385–387, 408); the Chinese
    pebble divination after p. 416, a casting, not a reckoning.
- **Mo** (Mipham's dice: two throws of the ARAPACANA die, 36 outcomes; other
  systems use three dice or a mala) has no calculation beyond a random draw.
  Every reading is a text, and the English ones are copyrighted
  translations (Goldberg, *Mo*, Snow Lion 1990). Berzin notes it is done in
  a meditational context after a retreat. Not planned.

### <a id="t5"></a>T5. Personal settings — built 2026-10-09 (SPEC §10.5)

The gender (not set, male or female) belongs to each saved person, asked
for in the person's dialog under the birth date and stored with them on
the device; a person saved before reads as not set, and while it is not
set the readings that need it are hidden, with a note that says so. Only
the year of age reads it (its trigram and progressed sign).

### <a id="t6"></a>T6. The practice days, ornamented — built 2026-11-17 (SPEC §5.8, §8.1, §10.3)

The owner's request of 2026-11-17: "beautiful ornate decorations and a
practice recommendation balloon on the 8, 10, 15, 25, 29 and 30 lunar days,
and the 9 and 24 as small days of the Dharma protectors", after the
practice-days investigation of 2026-11-16 (festivals.md, the claims
`month-days-buddhas-and-deities`, `six-times-of-the-month-in-the-larung-note`,
`monthly-days-in-the-rigpa-calendar-against-rabten` and the rest of its
list). Edition Rabten's five monthly observances became eight practice
days: the Larung note's six times, with the 29th, and the owner's two small
days, which are the Palden Lhamo days of Karma chags med's verse (its note
also names the 11th and 26th, not taken; q1263 stays open on the note).

- **Built.** `SpecialDay` with NINTH, TWENTY_FOURTH (minor) and
  TWENTY_NINTH; a skipped date's day kept on the day it ends in and a
  doubled date's on its first, as the festivals (`PracticeDayTest`, 2020–2040:
  every major day once a month but the 29th when the new moon is skipped
  into its day). The readings rewritten from the pool: who comes or roams,
  the hundred thousandfold, a new *Practice* row and *Strong when* for the
  tenths, English and Russian. The page: the day number in an aureole on a
  lotus seat with a crown (`PracticeDay.kt`), the day's name under it
  opening a balloon with the reading and its rows; the Almanac's
  observance row dropped, as the headline holds it.
- **Left open.** Whether the 11th and 26th join the small days; the order
  of Amitābha and Śākyamuni on the 15th and the new moon (q1261, RCZ's
  kept); the practice on the small days rests on the verse's frame (an
  offering while the deity roams), no text names one for them.
- **Redone.** The frames drawn in code were replaced by paintings in the
  Tibetan manner: [T6.1](#t6-1), built 2026-11-22.
- **Festivals.** Frames of their own for the eleven festivals, painted in
  the same hand: [T6.2](#t6-2), planned 2026-11-22. The 旧暦 page's nine
  festivals in the manner of ukiyo-e: [T6.3](#t6-3), planned the same day.
- **Lineage.** Kālacakra and Gaden Ngamchö dropped, the days of the
  Nyingma and Kagyu schools and of the owner's lineages to be read and
  added: [T6.4](#t6-4), planned 2026-11-24.

### <a id="t6-1"></a>T6.1. The practice-day frames painted in the Tibetan manner — built 2026-11-22 (SPEC §10.3)

The owner, 2026-11-21, on the frames of [T6](#t6) drawn in code
(`PracticeDay.kt`) and on a vector redraw by Gemini 4 Neon the same day:
"these are barely different from yours. tell him to draw it in real
tibetan iconographic style, not this vector nonsense." The vector pass was
thrown away: rounded rectangles of fine lines, a flat strip of petals. The
frames are to be **painted**, as a thangka painter paints the aureole and
the seat of a figure, by agy's Gemini 4 Neon with its image tool
(`generate_image`), and shipped as pictures. Release 3.5 waits for it.

**The brief for Gemini** (given whole, in its own working folder):

- *Style.* Real Tibetan iconographic painting, as in a Central Tibetan
  (Menri, New Menri) thangka: mineral-pigment colours (gold, malachite
  green, azurite and lapis blue, cinnabar and vermilion, shell white, a
  pink for the lotus), gold contour lines, soft shading by graded washes,
  the forms of the painting manuals (the aureole, *'od skor*; the lotus
  seat, *padma'i gdan*; the moon and sun discs; the wish-fulfilling jewel,
  *nor bu*; the wisdom fire, *ye shes kyi me dpung*). Painted, not drawn:
  no vector look, no line art, no clip-art, no flat graphic design, no
  copy of a particular existing painting.
- *What each day bears.* The colours follow the day's figure:
  - 8th, Medicine Buddha: a body aureole of lapis blue with gold rays, a
    flaming triple jewel at the crown, a lotus with a moon disc.
  - 10th, Guru Rinpoche: an aureole of rainbow light, concentric bands of
    the five colours, a flaming jewel, a lotus with a moon disc.
  - 15th, Amitābha: a red-gold aureole of radiant gold rays, the full moon,
    a white disc, at the crown, a lotus with a moon disc.
  - 25th, the ḍākinīs: rainbow light leaning to red, a flaming jewel, a
    lotus with a moon disc.
  - 29th, the Dharma protectors: a wreath of wisdom fire, curling tongues
    of red, orange and gold with dark contours, a flaming jewel, a lotus
    with a sun disc.
  - 30th, Śākyamuni, the new moon: a gold aureole with fine rays, a dark
    disc with a thin bright rim at the crown, a lotus with a moon disc.
  - 9th and 24th, the small days: a lighter, narrower wreath of fire only,
    with no crown and no seat.
  The seven are one family, the same hand and the same seat.
- *Shape.* The large frames are 240 × 210 dp, painted at 3× (720 × 630
  px). The numeral window, x 44–196, y 54–176 dp (the 8th: x 78–162), stays
  empty: the day's number, a heavy Mincho numeral, stands there in the
  page's own text colour and is the hero. A soft glow inside the window is
  allowed, nothing that crosses it. The crown stands above y 50, the seat
  below the window, which it may overlap by 6 dp. The small frame is
  170 × 180 dp (510 × 540 px), its window x 25–145, y 30–148.
- *Background.* Transparent, or a flat key colour that cuts cleanly. Each
  picture must sit on the dark pages (Ink `#111311`, Night, Maroon
  `#521C24`) and the light one (Paper `#F5F1E8`) without a halo at its
  edges. If one set cannot serve both, a second set for Paper.
- *What comes back.* The PNGs, a contact sheet of the seven on Ink and on
  Paper with a sample numeral in each window, and a few lines per picture
  on what is painted.

**How it is run.**
`agy --model "Gemini 4 Neon (XHigh)" --mode accept-edits --sandbox -p "…"`
from the working folder, in the background. The run of 2026-11-21 took 40
minutes, and its files appeared only at the end.
`--dangerously-skip-permissions` is refused by the session's auto mode, so
Gemini cannot run a renderer itself: the session renders the contact
sheets and gives them back for a second pass with `agy -c`. Each pass is
shown to the owner before anything goes into the app.

**Into the app,** once the owner accepts the pictures:

1. A script in `tools/` (Python, Pillow) cuts each picture to its size,
   clears the numeral window, and writes
   `app/src/main/res/drawable-nodpi/practice_<day>.webp`.
2. `PracticeOrnament` paints the picture behind the numeral in place of
   `drawOrnament`, with the same padding. The code-drawn aureole, seat and
   crowns are deleted.
3. Check on the emulator: every practice day, the four themes, font scale
   2.0 and landscape, in English and Russian. Check the APK's size growth.
4. Update the docs: SPEC §10.3, T6 here, README, both listings, and the
   Tibetan page's store shot retaken.
5. Then the release goes on (block 87).

**Done when** the owner has accepted the pictures and the page shows them on
every practice day, in every theme.

- **Built.** Gemini 4 Neon (XHigh) painted the six large frames in one
  Menri hand on a flat magenta key, one geometry for all (1024 × 896); the
  owner accepted them on 2026-11-22 and made it a standing rule for the
  machine that pictures are painted by Gemini, never drawn. The small
  frame of the 9th and 24th was painted after the image quota's reset (a
  spent quota, 429, after six pictures): the 29th's fire as a closed,
  lighter wreath, its window a smaller part of the picture than the large
  frames', so it stands below them round a numeral of the same size. The paintings are kept whole in
  `art/practice/` as lossless WebP; `tools/practice_frames.py cut` keys
  them, takes the shared part and clears the painted disc to a glow of
  14 %, since the disc came opaque and a light numeral on it vanished on the
  dark themes; `sheet` renders them on four page colours. The page
  (`PracticeDay.kt`): the picture scaled so its window holds the numeral,
  set at 156 sp on practice days; made smaller when the row is short, with
  "from dawn" kept at the width of its longest word. Checked on the
  emulator on every practice day in all five themes, at font scale 2.0 and
  in landscape. Store shot 12 shows a practice day, 13 and 14 a common
  day of each calendar (the owner: the shots show both kinds of day).
  Two emblems were repainted the same evening on the owner's word, from
  thangkas he sent, the rest of each painting kept to the pixel: the 8th's
  triple jewel became the Medicine Buddha's medicine jar with healing
  fruits and arura leaves ("begging bowl is kinda inaccurate. he holds the
  jar of medicine"), and the 29th lost its crown and gained, before the
  seat, the offering of the five senses in a skull cup ("29th crown should
  be empty, but in the lower part must be the offering of 5 senses in
  kapala").

### <a id="t6-2"></a>T6.2. The festival frames painted in the Tibetan manner — built 2026-11-24 (SPEC §10.3)

The owner, 2026-11-22, accepting the frames of [T6.1](#t6-1): "Also plan
the frames for all festival days according to festival context, same
style."
Today a festival's headline is a line glyph drawn in code
(`FestivalGlyph`, 72 dp), its name at 40 sp and the date small beside
"from dawn"; on a festival the practice day's frame is not shown. The
glyph goes, as every picture drawn in code goes (machine rule 15), and
the date stands in a frame painted for the festival.

**The page.** On a festival the headline becomes the practice day's: the
date at 156 sp in the festival's frame, "from dawn" beside it
(`PracticeHeadline`); under it the festival's name at 40 sp, opening its
sheet as now, its Tibetan and its English; then, on a festival that falls
on a practice day, the practice day's name and balloon (`PracticeLine`)
as now. The festival's frame replaces the practice day's: the full moon's
festivals do not also show Amitābha's aureole. A festival moved from a
skipped date keeps its "moved from day N". `frameOf` takes the day and
returns the festival's frame first.

**The pictures.** Eleven, in the hand of T6.1 (Central Tibetan Menri,
mineral pigments, gold contour, graded washes), on the same geometry as
the six large frames (1024 × 896, the plain disc where the numeral stands
at x 251–772, y 221–664, cleared in the cut), so that `LARGE` and
`frameOf`'s `large()` serve them unchanged. Each keeps the aureole, the
lotus seat and an emblem at the crown, and carries the festival's own
event in the aureole's band and at its crown. No figure of a buddha or
deity, no letters or mantra syllables (the generator mangles script), no
copy of a particular painting. The proposed motifs, each to be confirmed
by [RD408](sources/readings/rd408.md) before the brief:

| Date | Festival | Aureole | Crown | Seat |
| --- | --- | --- | --- | --- |
| 1/1 | Losar | the eight auspicious symbols (བཀྲ་ཤིས་རྟགས་བརྒྱད, bkra shis rtags brgyad) set round a gold band, five-coloured silk streamers | the vase of treasure (གཏེར་གྱི་བུམ་པ, gter gyi bum pa) | lotus, moon disc |
| 1/15 | Chötrul Düchen, the miracles | the twin miracle: tongues of fire rising on the upper half, streams of water falling on the lower | the full moon | lotus, moon disc |
| 3/15 | Kālacakra | concentric rings in the colours of the Kālacakra mandala's elements (earth yellow, water white, fire red, wind blue-black, space green) | the full moon on a flaming jewel | lotus, moon disc |
| 4/7 | Birth of the Buddha | flowering branches of the tree of Lumbinī | a lotus bud opening | seven small lotuses along the seat, for the seven steps |
| 4/15 | Saga Dawa Düchen | an aureole in the shape of a leaf of the bodhi tree, its foliage in the band | the full moon | the vajra seat (རྡོ་རྗེ་གདན, rdo rje gdan) under the lotus |
| 5/15 | Zamling Chisang | clouds of juniper smoke (བསང, bsang) rising in blue-white scrolls, plain five-coloured flags without letters | the full moon over a smoke offering burner | lotus, moon disc |
| 6/4 | Chökhor Düchen | gold rays | the wheel of Dharma (ཆོས་ཀྱི་འཁོར་ལོ, chos kyi 'khor lo) flanked by two deer | lotus, moon disc |
| 6/15 | Entry into the womb | pale moonlit clouds | the white elephant with six tusks of Māyādevī's dream, on a cloud | lotus, moon disc |
| 9/22 | Lhabab Düchen | the triple stair of gold, silver and crystal coming down through clouds on both sides | a parasol (གདུགས, gdugs) | lotus, moon disc |
| 10/25 | Gaden Ngamchö | rows of butter lamps (མཆོད་མེ, mchod me) | Tsongkhapa's emblems, the flaming sword and the book on two lotuses | lotus, moon disc |
| 12/29 | Thanksgiving to the Protectors (Gutor) | a dark wreath of wisdom fire, deeper than the 29th's | the year-end torma (གཏོར་མ, gtor ma) | lotus, sun disc |

**How it is run.**

1. [RD408](sources/readings/rd408.md) confirms or replaces each motif from a published
   source; the table above is corrected to what it finds.
   **RD408 found (2026-11-24, web pages only, no page says how a
   festival is painted):** supported as emblems are the eight auspicious
   symbols, the twin miracle, the Dharma wheel with deer, the white
   elephant with a lotus, the triple ladder with rainbows, Tsongkhapa's
   sword and book on flower blossoms (no flame named) and the red
   triangular torma. No source for the Kālacakra element rings, the
   birth's Lumbinī branches and lotuses, Saga Dawa's bodhi leaf and
   vajra seat, or Zamling Chisang's smoke: those frames take a plain
   aureole in the day's colours unless q1352–q1356 are answered first.
   The six tusks and the stair's three materials are in no page read.
2. The brief (the `paint` skill): the eleven in one hand with
   `art/practice/practice_10.webp` as the reference picture, the
   geometry above, the flat `#FF00FF` key, the files
   `festival_<name>.png` (the enum's name in lower case).
3. `gemini-paint run <folder> --wait`: the image quota gave six pictures
   on 2026-11-22, so the eleven take two quota windows.
4. `tools/practice_frames.py` learns the festivals (their names in
   `FRAMES`, all on `LARGE`); `cut` and `sheet` as for T6.1. The contact
   sheet goes to the owner by letter; repaint what he rejects.
5. Into the app: `res/drawable-nodpi/festival_*.webp`, `frameOf` and the
   festival headline as above; the line glyph stays on the 旧暦 page's
   festivals until [T6.3](#t6-3). SPEC §10.3, README, both listings, store shot 1 (Saga Dawa
   Düchen) retaken in its frame.

- **Painted and built (2026-11-24), waiting for the owner's word.** The
  owner chose the event's own content for the four frames RD408 left
  without a source (Kālacakra: rings of the elements in a wreath of
  flames; the Birth: Lumbinī's flowering branches, an opening lotus,
  seven small lotuses on the seat; Saga Dawa: bodhi leaves and a double
  vajra on the seat; Zamling Chisang: juniper smoke, plain flags and a
  censer), and the sources' details for the rest: six tusks and a jewel on
  the elephant's saddle cloth (q1353), a flaming sword and a red-covered
  book (q1356), the stair of gold, silver and gems. Eleven queued through
  `paint-queue` with the 15th's and 10th's frames as references; they came
  1200 × 896 with the disc a little off the set's, so
  `practice_frames.py` gained a step that scales and moves a festival
  painting until its disc lies on the practice frames' (`register`,
  shrinking a painting that would reach past the crop) and evens out a
  background painted on another magenta (`rekey`); the practice frames
  cut unchanged. Saga Dawa's first painting spread its leaves outside the
  aureole and stood on a slab that ran off the picture: repainted. The
  page as above, checked on all eleven dates of 2027–2028 in Lhasa in the
  five themes, at font scale 2.0, in landscape and in Russian. The ten
  sent to the owner by letter on 2026-11-24.
- **Accepted and merged (2026-11-24).** The owner: "88 is fine". Merged
  after Kālacakra and Gaden Ngamchö were dropped (T6.4): their two frames
  went with them, nine are in the app. The frame of Saga Dawa Düchen in
  the app is the first painting (leaves outside the aureole, a slab under
  the seat), which the owner accepted with the rest; its repaint,
  `zanshin-festival-saga-dawa` in `paint-queue`, may take its place if he
  prefers it. The Nyingma days of T6.4 take the frames queued for them.

**Not in it.** The 旧暦 page's festivals: painted in the manner of
ukiyo-e, [T6.3](#t6-3).

**Done when** the owner has accepted the eleven pictures and the page shows
each festival in its frame, in every theme, with the practice day's line
under it where the festival falls on one.

### <a id="t6-3"></a>T6.3. The 旧暦 festival frames painted in the manner of ukiyo-e — planned 2026-11-22, built 2026-11-27 (SPEC §10.4)

The owner, 2026-11-22, on [T6.2](#t6-2): "The plan sounds good, the
Japanese ones better be painted in ukiyoe style." Today a 旧暦 festival
heads the page as a line glyph drawn in code (`FestivalGlyph`, 56 dp)
beside its kanji at 30 sp, above the date. With T6.2 and this the glyph
and `Glyphs.kt`'s festival drawings go (machine rule 15).

**The page.** On a festival the date, at its 120 sp, stands in the
festival's painted frame, scaled by its window as `PracticeOrnament` does
(the composable made general: a frame and a numeral); the festival's
kanji, romaji and English under it, opening its sheet as now. When the
kyūreki festival and the Gregorian お盆 (月遅れ) fall on one day, the
kyūreki festival's frame is shown and both names stand under it.

**The pictures.** Nine, in one hand: Edo woodblock colour prints
(nishiki-e) of the landscape and flower-and-bird kind, Hiroshige's and
Hokusai's era: flat areas of colour, key-block outlines, bokashi
gradations, Prussian blue and vermilion. The frame is the print's own
convention for an inset picture, the cartouche (コマ絵, koma-e): a round
window (丸窓) whose border carries the festival's things, on the same
geometry as the Tibetan frames (1024 × 896, the plain window at x 251–772,
y 221–664, cleared in the cut), so that `LARGE` serves them. No figures,
no letters or seals (the generator mangles script), no copy of a
particular print. The proposed motifs, each to be confirmed by
[RD409](sources/readings/rd409.md) before the brief:

| Kyūreki date | Festival | Round the window |
| --- | --- | --- |
| 1/1 | 旧正月 | pine, bamboo and plum (松竹梅), the first sunrise (初日の出) at the crown |
| 1/7 | 人日の節句 | the seven herbs of spring (春の七草) in a basket, snow on the ground |
| 3/3 | 上巳の節句 | peach blossom (桃の花) over a stream, paper dolls floating on it (流し雛) |
| 5/5 | 端午の節句 | irises (菖蒲) in water, carp streamers (鯉のぼり) against the sky |
| 7/7 | 七夕 | bamboo with five-coloured paper strips left blank (短冊), the Milky Way (天の川) |
| 8/15 | 十五夜 | the full moon at the crown, pampas grass (薄) and moon-viewing dumplings (月見団子) |
| 9/9 | 重陽の節句 | chrysanthemums (菊) |
| 9/13 | 十三夜 | the moon just short of full, chestnuts and soybeans (栗名月, 豆名月) |
| 7/15, and 8/15 Gregorian | お盆 | the welcoming fire (迎え火) and paper lanterns (盆提灯), the cucumber horse and aubergine ox (精霊馬) |

**RD409 found (2026-11-24, NAOJ 暦Wiki through a Japanese exit, Japanese
Wikipedia, the British Museum):** every motif above is confirmed except
three. The 7/7 sky is a first-quarter half moon low in the west with the
Milky Way after it sets (on the kyūreki 7th the moon is always half), not
a full moon; the 5/5 plant is 菖蒲 (shōbu), which the pages do not tell
as sweet flag or iris (q1357); the basket and the snow of 1/7 are in no
source (q1359), and the strips' five colours belong to the Chinese thread
custom, the strips being "many colours" (q1358). The reference nishiki-e
is Hiroshige's *Suidōbashi Surugadai* (Meisho Edo hyakkei no. 63, 1857,
British Museum 1906,1220,0.723): carp streamers over Surugadai with Mt
Fuji, to be described in words. No catalogue describes a round window in a
nishiki-e; the window stays the brief's own.

**How it is run.** As T6.2: [RD409](sources/readings/rd409.md), the brief (the `paint`
skill; the reference a nishiki-e named by RD409 described in words, not
attached, since no print may be copied), `gemini-paint run <folder>
--wait` across two quota windows, `tools/practice_frames.py` taught the
festivals (`kyureki_<romaji>`), the contact sheet by letter, then into the
app: `res/drawable-nodpi/kyureki_*.webp`, the 旧暦 headline as above,
SPEC §10.4, README, both listings and store shot 2 (十三夜) retaken in its
frame.

**Done when** the owner has accepted the nine pictures and the 旧暦 page
shows each festival in its frame, in every theme.

- **Built (2026-11-25 to 2026-11-27, block 89).** The nine paintings cut by
  `tools/practice_frames.py` into `res/drawable-nodpi/kyureki_*.webp`, the
  drawn `FestivalGlyph` gone, the 旧暦 headline as above (SPEC §10.4); the
  owner accepted the frames on 2026-11-26 ("Tibetan are good and Japanese
  are just gorgeous!"); store shots retaken; released in 3.6 (versionCode 21).

### <a id="t6-4"></a>T6.4. The days of the Nyingma and Kagyu schools — days built 2026-11-24, frames 2026-11-27 (SPEC §5.7, §10.3)

The owner, 2026-11-24, on the festival list: "why so much attention to
Kalachakra and Tsongkapa? I asked Nyingma/Kagyu accent, and we ended up
with Gelukpa", and then "drop both, and plan a reading for Nyingma/Kagyu
days, also look for info on dates around Tsasum Lingpa, Machig Labdron
and Phadampa Sangye". The list of SPEC §5.7 came with 1.0 from Henning's
Phugpa archive (Kālacakra, 3/15) and Rabten's calendars (Gaden Ngamchö,
10/25), and was never weighed against the accent the practice days took
in T6.

- **Done the same day.** Kālacakra (3/15) and Gaden Ngamchö (10/25)
  dropped: `TibetanFestival`, their readings in both languages, their line
  glyphs, SPEC §5.7. Block 88's frames for the two (`festival_kalacakra`,
  `festival_gaden_ngamcho`, painted on 2026-11-24) go with them when that
  block is rebased.
- **To read.** [RD410](sources/readings/rd410.md), the days the Nyingma and Kagyu schools
  keep; [RD411](sources/readings/rd411.md), the dates of Rtsa gsum gling pa (TSL), Machig
  Labdrön and Phadampa Sangye, the lineages the owner holds (Chöd of the
  Shijé lineage).
- **Then (block 90).** The owner chooses from what the readings confirm;
  each chosen day joins `TibetanFestival` with its Tibetan date, its name
  with its Tibetan (SPEC §8.1) and a reading from the pool, and a frame
  painted in T6.2's hand. A master's passing day falls on the date as the
  Phugpa calendar counts it; a day the sources date differently is not
  kept until the owner decides.

- **Built (2026-11-24, the days).** The owner chose from RD410 and RD411:
  "add Longchenpa, Jigme Lingpa, Mipham, Dudjom and Guru's 5/10", the five
  days every source read agrees on. `TibetanFestival` gained MIPHAM (4/29),
  GURU_BIRTH (5/10), JIGME_LINGPA (9/3), DUDJOM (11/18) and LONGCHENPA
  (12/18), each named with its Tibetan and with a reading in English and
  Russian from school-days.md and its claims; their readings stand alone,
  not under the note of the almanac's great occasions. SPEC §5.7 and both
  listings name them. Checked on the emulator in Lhasa on all five dates of
  2026–2027 (2026-06-14, 06-24, 10-13, 12-26, 2027-01-25, the last Mindrolling's
  own date for Longchenpa), the headline and the sheet, in English and
  Russian; Mipham's 29th and the Guru's 10th keep the practice day's line
  under the festival's name. No source names a day kept for Rtsa gsum gling
  pa, Machig Labdrön or Phadampa Sangye (RD411): none is added.
- **Then: the frames.** Five paintings in T6.2's hand queued on 2026-11-24
  (`zanshin-festival-{guru-birth,mipham,jigme-lingpa,dudjom,longchenpa}`,
  into `art/festivals/`): the Guru's birth with a lotus bud opening from a
  pool at the crown, after 'Jigs med gling pa's "birth in a lotus bud"; the
  four masters, whose emblems no source read gives, a plain aureole each in
  its own colours with the flaming jewel of the practice frames. They are
  cut and shown once block 88 is merged; until then a festival without a
  frame keeps the ring the page draws for a festival with no glyph.
  Wired on 2026-11-25 (`frameOf`, no festival without a frame any more) on
  placeholder copies of practice_10, checked on the emulator on the Guru's
  birth, 2026-06-24; the Saga Dawa repaint queued into
  `art/festivals/festival_saga_dawa_duchen.png` too. Left: cut the six
  paintings over the placeholders, the sheet by letter, the owner's word.
- **Built (2026-11-26 to 2026-11-27, block 90).** The five frames cut over
  their placeholders and checked on the emulator in Lhasa; Saga Dawa
  repainted without the blue plinth, which moved the festivals' shared
  disc, so all fourteen festival frames were recut; the owner accepted the
  Tibetan frames on 2026-11-26; released in 3.6 (versionCode 21).
- **Recut (2026-12-17).** The owner, on the frame of the 18th: "just
  dark background laid over the picture, not even well-centered". The
  paintings were sound, the cut was not: one off-key pixel in the corner of
  each of the five counted as painting, so they were shrunk to about two
  thirds, and the disc's mask, the median of all fourteen, erased half the
  aureole and the seat. `practice_frames.py` now leaves stray pixels out,
  finds each disc by a fitted circle and clears it by the painting's own rim
  and seat; all festival frames recut, the ragged seat edge of the older nine
  gone too. The 旧暦 frames are placed by the same circle, so the numeral
  stands at the cartouche's centre.

**Done when** the chosen days stand on the Tibetan page with their readings
and frames, in both languages.

### <a id="t6-5"></a>T6.5. Frames for the 旧暦 page's other great days — planned 2026-11-24, built 2026-11-27 (SPEC §7.5, §10.4)

The owner, 2026-11-24, on the nine 旧暦 festival frames of T6.3: "I don't
want a frame for EVERY festival, because we easily can end up with 365
frames that way. But I want all the significant ones covered", and on the
choices offered: "節分 and 彼岸, I would cover O-Bon if not yet and specific
Shinto dates, if present. Inari and Daikoku are first to look for. As for
Buddhist days, look for some Fudo-myoo days, also Jizo". お盆 has its frame
in T6.3.

- **節分 and 彼岸.** Already on the page among the 雑節 (§7.5): a frame each
  for 節分 and for the spring and the autumn 彼岸, in T6.3's ukiyo-e hand,
  their motifs checked in [RD412](sources/readings/rd412.md) first.
- **Inari, Daikoku, Fudō, Jizō and the Shinto days.** [RD412](sources/readings/rd412.md) reads
  which of their days are kept and how widely: Inari's 初午 (the first 午 day
  of the second month) and its 二の午, Daikoku's 甲子 (already a 縁日 row)
  and 初甲子, Fudō's 28th with 初不動 and 終い不動, Jizō's 24th and 地蔵盆,
  and the Shinto days kept across the country (夏越の祓 and 年越の祓, others
  the sources weigh so); for each, whether by the old calendar or the new,
  and a motif for its frame.
- **Not every day.** A deity's monthly day recurs twelve times or more a
  year; the owner chooses, from RD412, which days get a frame (the yearly
  one only, such as 初午 and 初不動, or every 縁日 of that deity), one
  painting per deity reused on its days. A day new to the page joins it
  with its reading from the pool (SPEC §8).
- **Decided (the owner, 2026-11-24, the same day).** "Only the yearly days,
  one frame per deity. Take the main day of the year, Amida, Prajnaparamita
  and Avalokiteshvara too": each deity gets its main day of the year and one
  painting, the monthly 縁日 none; Amida, Prajñāpāramita (般若) and Kannon
  (観音) join Inari, Daikoku, Fudō and Jizō; RD412 reads which day is each
  one's main day.
- **The days chosen (the owner, 2026-11-24, on RD412).** "Take the
  11th-month 甲子, keep Jizō, take some high mountain Shingon temple for
  Prajnaparamita": Daikoku's day is the 甲子 of the eleventh month (KB-S);
  a sexagenary day falls in a given month only about one year in two, so in
  a year whose eleventh month has none Daikoku has no framed day. Jizō's
  地蔵盆 is kept though its following is in the Kinki. Prajñāpāramita's day
  is the yearly great reading of a Shingon mountain temple, read in
  [RD413](sources/readings/rd413.md). RD412's proposals stand for the rest, none questioned:
  Inari's 初午, Fudō's 初不動 (1/28), Kannon's 四万六千日 (7/10), Amida's
  十夜 (10/6–15), 夏越の祓 (the last day of the sixth month), 節分, and
  the spring and autumn 彼岸.
- **After RD413 (the owner, 2026-11-24).** "Take Daigo-ji, and the 子 day
  for Daikoku": the Prajñāpāramita's day is 醍醐寺's 五大力尊仁王会, 23
  February (new calendar, as the temple keeps it); Daikoku's day is the 甲子
  of the eleventh month and, in a year whose eleventh month has none, that
  month's first 子 day (the 子祭 of 日次紀事), so Daikoku has a framed day
  every year.
- **Then (block 91).** The chosen days built and their frames painted (machine
  rule 15, the `paint` skill), shown to the owner.
- **Built so far (2026-11-25, `work/block-91` on block 89).** The days, their
  calendars (SPEC §7.3) and their readings in English and Russian; the page
  names them under the plain numeral. Eleven paintings queued
  (`zanshin-kyureki-{hatsuuma,kinoene,hatsufudo,godairiki,shiman,jizobon,juya,nagoshi,setsubun,higan-haru,higan-aki}`,
  out to `art/kyureki/`, the T6.3 prints of 七夕 and 重陽 as references): one
  per deity (Daikoku's 甲子祭 and 子祭 share one), 夏越の祓, 節分 and each
  彼岸, whose frames stand on 節分 and on the 彼岸's middle day. Wired in
  `KyurekiPage.kt` on placeholder copies of practice_10 and the README and listing
  written (2026-11-25). Then: cut the paintings over the placeholders, the sheet by
  letter, the screenshots, the owner's word.
- **Built (2026-11-26 to 2026-11-27, block 91).** The eleven paintings cut
  over the placeholders, 四万六千日 repainted with a deckled edge (the first
  filled its rectangle); checked on the emulator in Kyoto on each day in
  2027; store shots retaken; released in 3.6 (versionCode 21).

### <a id="m1"></a>M1. Meditation timer and periodic bell — built 2026-10-09 (SPEC §10.5, §10.9)

Mind Bell's functions on a screen of its own, opened from the menu's new
Practice group, written for this app rather than forked: Mind Bell is
Java of the Google Code era, and its one sound file names no source.

- **Timer:** a foreground service (`specialUse`) with a partial wake
  lock rings a sitting's bells by the elapsed-realtime clock, with the
  screen off; its notification counts down and carries Stop.
- **Mindfulness bell:** fixed or random intervals within active hours on
  chosen weekdays (`BellPlan`, `BellTest`), one exact alarm at a time set
  again after each ring, a reboot, an update and a clock or zone change;
  quiet during a sitting and, by default, a call, another app's playback
  (2026-10-11, owner's request: its own switch, checked on the emulator
  with YouTube Music playing and a call ringing and answered) and a
  silenced phone.
- **Bell notice** (2026-10-11, owner's request): each bell rings in a
  short foreground service, as Android 17's AudioHardening muted the
  alarm-fired bell in the background; its heads-up notification shows
  the bell's message (by default ཨོཾ་མ་ཎི་པདྨེ་ཧཱུྃ, the owner's choice)
  and goes with the strike. Checked on the emulator by the real exact
  alarm: playback no longer muted, the notice up over the home screen
  and removed 8.3 s later; the message cleared and set again by Default.
- **Sound:** three bells synthesised on the device (`BellSound`), no
  sound file to licence; alarm stream, other sound ducked.
- **Sessions and presets** (2026-10-09, owner's request): a warm-up and
  periods of any length, minutes and seconds, the wood block (also
  synthesised) between periods, in place of the fixed choices and the
  bell within a sitting; plans saved as named presets. On the emulator a
  7 s warm-up and periods of 20 s and 15 s rang the bowl at 7 s, the
  wood block twice at 27 s and the bowl three times at 42 s, the
  notification following the periods; a preset replaced by name and
  set again by a tap.
- Checked on the emulator in English and Russian: a one-minute sitting
  rang on time with the screen off and stopped its service; the bell rang
  at 14:15:00 exact and set 14:30, rang from a cold process, stayed
  quiet on silent, and switching it off cleared the alarm.
- **Keep the screen on** (2026-10-11, owner's request): a switch under
  the session's settings; from Begin the screen stays on, past the last
  bell and Stop, until the meditation screen is left. Checked on the
  emulator by the window's `KEEP_SCREEN_ON` flag in `dumpsys window`:
  off at rest, on through an 8 s sitting and after its last bell, on
  after Stop, off once the back arrow left the screen and when it was
  opened again; never on with the switch off; the switch stored on tap,
  shown in English and Russian.

### <a id="m2"></a>M2. The prayer wheel — built 2026-11-04 (SPEC §10.5, §10.12)

The owner's request of 2026-11-04, after an old live wallpaper no longer
offered on current Android: a screen in the Practice group and a live
wallpaper, one painter for both. Its forms and colours (the owner's
answers the same day): both a drum and a ring, the colours to choose;
several mantras, not one; a slow turn by itself. The owner first chose
that a finger against it should only brake it, and reversed that the same
day, once it stood on the phone: a tap on the home screen or a page swipe
stopped the wheel, "ideologically and logically wrong". With that, a mode
with only the wheel on the screen, and the option of keeping the screen on.
Then, tried on the phone again, the final shape: tap and hold holds the
wheel, release lets it rotate slowly, the home button and a tap accelerate
it a bit, a swipe left or right a lot.

- **Checked on the emulator** (Android 17): both forms and every mantra
  in English and Russian, an own line, font scale 2.0 and landscape in both,
  a turn of the phone keeping the screen; the wallpaper set through
  Android's page, its speed logged at rest (no speed-up), under a flick
  (3.6 rad/s) and a page swipe (the most, 12.5 rad/s), no frames while an
  app covers it, a change of colours reaching it at once. `WheelTest`
  holds the turning, the layout and the colours' contrast.
- **Tap, swipe, hold and only the wheel (built 2026-11-04), checked on
  the emulator:** the speed logged on the screen and the wallpaper alike:
  a tap to 0.3 turns a second, swipes left and right to over 1.1, a hold of
  2 s at 0 for its length, also from a fast turn, and the slow turn (0.033)
  on release; the home button to 0.3, from an app and on the home screen.
  Only the wheel: no bars and no words on the
  screen, upright and on its side, back returning to the settings; the
  screen's flag set only with the option on, and gone after back, also
  after a turn of the phone and a trip to the home screen. That last case
  is why the window's flag is used: `view.keepScreenOn` stayed set after it.
- **Direction:** read 2026-11-05 ([RD160](sources/readings/rd160.md), `sources/prayer-wheel.md`).
  Glag bla Sönam Chödrup: a wheel turned with the way its text is laid out
  reads it forward; turned against it, it reads from the tail, a fault and
  no benefit. Milarepa's songs do the Dharma circuit from the right.
  Counter-clockwise belongs to named rites and classes (the mother tantras,
  Cakrasaṃvara and fierce works) and no passage gives one rule for all
  mantras, which fits block 65's caution; the app's text is unchanged.
  Ladner's *The Wheel of Great Compassion* (Wisdom, 2000) could not be
  reached.
- **Left open:** an ornate wheel, a drum with its rim and body drawn, as
  a third form (the owner: "maybe in future").
- **Counter-clockwise for a line of one's own (the owner, 2026-11-04),
  built 2026-11-05 (block [65](#block-65)):** a few special mantras must rotate counter-clockwise. They
  are usually restricted to practitioners who have received the proper
  teachings and the empowerment (དབང, dbang), so none is offered in the
  list: the seven all turn clockwise (the owner), and the option stands
  only with "Your own", off by default. Beside it a comment, in the owner's
  words: reversing the rotation is "an act that the practitioner must
  clearly understand, it is not deliberate". The direction of a mantra
  circle is usually given orally during the empowerment, when the lama
  (བླ་མ, bla ma) describes the sadhana's visualization, and the wheel must
  match that strictly: so the app never proposes a direction for a line,
  and the comment sends the practitioner to what was given. That comment is the owner's
  caution, the only text on the screen about what the turning means (§10.12
  otherwise keeps it free of any, §8). Its English, settled by the owner:
  "The direction of a mantra is the one given by your lama with the
  practice. Reverse it only if that is what you received." The Russian,
  shown to the owner at the build: «Направление мантры — то, которое дал
  ваш лама вместе с практикой. Меняйте его, только если получили именно
  такое.» Checked: `WheelTest` (a reversed look draws the angle the other
  way, a plain one the same), the emulator in English and Russian (the
  switch and caution only under "Your own"; the drum's front moving about
  25 px right to left with it off and 32 px left to right with it on,
  measured between two frames). The wallpaper draws through the same painter
  and was not run with it on.

### <a id="m3"></a>M3. The wheel's colours as pairs — planned 2026-12-08, built 2026-12-14 (SPEC §10.12)

The owner's request of 2026-12-08: the wheel and its wallpaper change the
colour of the ground and of the script from presets, never a free picker.
Six script colours and six grounds were already built in M2, chosen
apart; the owner then chose all three changes offered: ready-made pairs
in place of the two rows, light grounds beside the dark ones, and a
traditional set. His answers the same day: the traditional set is **the
five elements**, from the colours the Tibetan page already shows (T3,
Berzin 4: wood green, fire red, earth yellow, iron white, water blue), not
the prayer flags, which no Buddhist passage in the pool gives and whose
colours are often given to Bon; each choice is a circle of the ground with
ཨོཾ in the script's colour; the list below as proposed.

- **The pairs** (`WheelColours`, one enum in place of `WheelScript` and
  `WheelGround`), in three groups shown under one heading "Colours",
  each pair standing 4.5:1 or better:

  | Group | Script on ground | Script | Ground | Contrast |
  | --- | --- | --- | --- | --- |
  | Dark | Gold on black (default) | `E3A94F` | `000000` | 10.1 |
  | | Gold on maroon | `E3A94F` | `3A1117` | 7.9 |
  | | White on maroon | `F2EEE4` | `3A1117` | 14.2 |
  | | White on indigo | `F2EEE4` | `101B3A` | 14.6 |
  | | Turquoise on indigo | `5FC9BC` | `101B3A` | 8.5 |
  | | Green on forest | `9CCB98` | `0F2A1E` | 8.3 |
  | | Red on ink | `EC8468` | `111311` | 7.2 |
  | | Gold on umber | `E3A94F` | `2A1A0E` | 8.0 |
  | Light | Maroon on paper | `6B1A24` | `F3EBDD` | 9.9 |
  | | Red on paper | `8E2418` | `F3EBDD` | 7.3 |
  | | Indigo on white | `1E2C5E` | `FAF8F2` | 12.5 |
  | | Ink on saffron | `1A1410` | `E8A33D` | 8.5 |
  | Five elements | Wood: white on green | `F2EEE4` | `2E6B3A` | 5.5 |
  | | Fire: white on red | `F2EEE4` | `A3271F` | 6.3 |
  | | Earth: maroon on yellow | `5A1018` | `E7B93C` | 7.5 |
  | | Iron: blue on white | `1F3A7A` | `F4F1EA` | 9.6 |
  | | Water: white on blue | `F2EEE4` | `1F4E9A` | 6.9 |

  The elements in their generating order, as the Tibetan page gives them, named by the element alone on the swatch
  row ("Wood", …) and in full for TalkBack ("Wood: white on green"). The
  dark pairs keep M2's colours, so nothing set before looks different.
- **Choosing:** a `FlowRow` per group under its small title, each swatch
  48 dp, a circle of the ground with ཨོཾ (the bundled Noto Serif Tibetan)
  in the script's colour, the chosen one ringed in saffron as now; a
  radio role and the pair's name as its description.
- **Carried over:** one key `wheel_colours` replaces `wheel_script` and
  `wheel_ground`. On first read, a stored script and ground become the
  pair with both colours if there is one, else the first dark pair on the
  same ground (every M2 ground has one), else gold on black; the old keys are
  then removed. `isWheelKey` still covers the new key, so the wallpaper
  redraws at once.
- **The painter:** unchanged in its drawing: the drum's fading edges
  already blend into `look.ground` and so work on a light ground.
  `WheelLook` keeps its two colours.
- **The wallpaper on a light ground:** `WheelWallpaper.Engine` overrides
  `onComputeColors` to give Android the pair's ground as primary colour,
  with `HINT_SUPPORTS_DARK_TEXT` and `HINT_SUPPORTS_DARK_THEME` set from
  its luminance, and calls `notifyColorsChanged` when the pair changes,
  so the launcher's labels and the status bar's icons turn dark on paper,
  white or saffron and stay light on the rest.
- **Texts:** "Colours" in place of "Script" and "Ground"; the seventeen
  pair names and the five element names; the old `wheel_color_*` strings
  that no pair uses go. Russian by `docs/translation-style.md`, checked
  with `tools/ru_check.py`; element names as on the Tibetan page.
- **Tests (`WheelTest`):** every listed pair at 4.5:1 (replacing every
  script on every ground); every one of M2's 36 script-and-ground
  combinations carried over to a listed pair, the eight exact ones to
  themselves; the dark-text hint set for the light grounds and the
  elements' white and yellow grounds, and only for those.
- **Checked on the emulator** (EN and RU): every group chosen on the
  screen, drum and ring; a light pair and an element pair as wallpaper,
  the launcher's labels dark on them and light on a dark pair; the change
  reaching the wallpaper at once; only the wheel on a light ground; font
  scale 2.0 and landscape; an emulator with M2's prefs set to a
  combination no pair holds (gold on forest) opening on green on forest.
- **Docs:** SPEC §10.12 *Colours* rewritten; README's prayer-wheel lines
  and the listing's (EN, RU) name the light and the elements' pairs;
  store shot 10 kept unless the swatch rows show in it (then retaken in
  both languages).
- **Built 2026-12-14** (block 92) as above: `WheelColours` and
  `WheelColourGroup` in `WheelPlan.kt`, the carry-over in
  `WheelSettings.colours`, `onComputeColors` in `WheelWallpaper` (the hints
  from Android 10, the colour alone on 8.1 and 9; whether a ground takes
  dark text is whether black stands more against it than white, which
  picks exactly the light pairs, earth and iron). The swatch's ཨོཾ is sized
  in dp, so it stays inside its circle at every font scale; the elements'
  names stand under theirs. Russian: «Цвета», «Тёмные», «Светлые», «Пять
  стихий», the pairs as «Золотой на чёрном», «Дерево: белый на зелёном»
  and so on, the element names as the catalog's; `ru_check` 0 faults.
  Checked: `WheelTest` (every pair ≥ 4.5:1; the 36 earlier combinations,
  8 to themselves and the rest to the dark pair on their ground; dark text
  for the six light grounds only), `:app:testDebugUnitTest`; the emulator
  (Android 17): M2's gold on forest opening on green on forest with the
  old keys gone; indigo on white set as wallpaper, the status bar's icons
  and the launcher's date dark on it; water then earth chosen from the
  screen with the wallpaper live, the bar light on water and dark on earth
  (the launcher's date followed a few seconds later); the swatch rows in
  Russian at font scale 2.0 and in landscape; the ring alone on maroon on
  paper. Store shot 10 shows the wheel and the mantras, not the swatches:
  kept.

### <a id="m4"></a>M4. The wheel follows the day — planned and built 2026-12-24 (SPEC §10.12)

- **Asked.** The owner, 2026-12-24: the wheel set as a wallpaper changes
  its colours "according to the colors of a lunar day, especially the
  marked one", which "may also lead to adding more color presets and
  mantras": "On Medicine Buddha day the wheel turns into Sangye Menla
  mantra, dark blue background, azure script".
- **D45, decided 2026-12-24** (by AskUserQuestion). (1) *Days:* the
  practice days of §5.8 and the festivals with a plain figure, the
  recommended option; every other day shows the wheel as chosen. Not
  chosen: the practice days alone; every day, an ordinary one in its
  element's pair. (2) *Where:* "It must be under separate settings - the
  whole switch first, and which screens to switch next": one switch for
  the whole, then one for the wallpaper and one for the screen. (3)
  *Mantras:* "The most Dharmapala mantras are secret, so only colors may
  change. For Dakini day let in be BAM HA RI NI SA in Tibetan script";
  the readings for it ordered the same day ("Make readings on Dakinis and
  bam ha ri ni sa source"). (4) *Colours:* "Defaults as proposed, with
  ability to set each color and mantra by hand".
- **The days and what they turn by default**, a festival standing before
  the practice day it falls on, as its frame does (§10.3):

  | Figure | Days | Mantra | Script on ground | Contrast |
  | --- | --- | --- | --- | --- |
  | The Medicine Buddha | the 8th | the Medicine Buddha's | azure `6FB7F0` on lapis `0B1E4F` | 7.4 |
  | Guru Rinpoche | the 10th; the Guru's birth | Padmasambhava's | gold `E3A94F` on maroon `3A1117` (M3's pair) | 7.9 |
  | Amitābha | the 15th | Amitābha's, ཨོཾ་ཨ་མི་དྷེ་ཝ་ཧྲཱིཿ (RD450) | gold `F4CF7A` on red `8E1B1B` | 6.1 |
  | The ḍākinīs | the 25th | བཾ་ཧ་རི་ནི་ས, as a source prints it (RD449) | rose `F6C9C0` on crimson `5A0F2E` | 9.1 |
  | The protectors | the 29th, the 9th and 24th; the thanksgiving to the protectors | none: the chosen mantra stays | flame `F0803C` on black `0A0605` | 7.5 |
  | Śākyamuni | the new moon; Chötrul Düchen, the Birth, Saga Dawa Düchen, Chökhor Düchen, the entry into the womb, Lhabab Düchen | Śākyamuni's | gold `E3A94F` on black `000000` (M3's default) | 10.1 |

  The colours follow the frames painted for the same days (§10.3: the
  lapis aureole, the red-gold rays, the rainbow leaning to red, the wreath
  of fire, the gold aureole on the dark moon). Losar, Zamling Chisang and
  the masters' days have no one figure: they leave the practice day's
  where they fall on one, and change nothing otherwise.
- **Work.** `WheelDay`, the six figures, found for a calendar day from
  `TibetanDay.specialDay` and its festival, on the Tibetan page's own day
  boundary; `WheelSettings`: `wheel_follow` (off by default),
  `wheel_follow_wallpaper` and `wheel_follow_screen` (both on once the
  whole is), and per figure a mantra and a pair, each either the default,
  another of the list, or "as chosen". The four new pairs join
  `WheelColours` as a fourth group, "Practice days", to choose on any
  day; the new mantras join the list. The wallpaper looks at the day when
  it comes into sight and at the day's turn, and tells Android its
  colours again. On the screen, under "Set as wallpaper": the switch, the
  two under it, and the six days as rows, each opening its mantra and its
  pair.
- **Readings.** RD449: how a ranked source prints the ḍākinīs' five
  syllables and whose they are (q1816, q1817; in the pool they stand in
  Machig's life from the 25th on, pgz:p9, in Karma chags med's dream
  rite, kcm:p679-682, and in Mipham's quotation of Nyang's Khros nag,
  mph.128:i189-192, none of them with བཾ). RD450: Amitābha's mantra as
  printed (q1818). Both done 2026-12-24: Amitābha's six syllables are
  Karma chags med's, printed alike in three places; the ḍākinīs' five
  stand in the prints of the second rank (Mipham, the treasures of Rtsa
  gsum gling pa) only inside longer mantras, the four syllables those of
  the ḍākinīs of the four families after the central lady's བཾ, and
  Mipham's own mantra of all the ḍākinīs is ཨ་ཧ་རི་ནི་ས་ཧཱུྃ. The five
  stay, the owner's choice, listed as "The ḍākinīs".
- **Built 2026-12-24.** As planned, the section "The day" last on the
  wheel's screen. Checked: `WheelTest` (the figure of every practice day
  and festival, a festival before its practice day, a year's days, each
  figure's mantra and pair, every pair at 4.5:1 or better); on the
  emulator in Kyoto, each figure's wheel on its day of January 2027 and a
  common day unchanged, the wallpaper and the screen turning from the
  7th's wheel to the Medicine Buddha's as the clock passed 05:00 of the
  place, a figure changed by hand and kept over a restart, "As on other
  days" for the mantra and for the colours, the two switches, both
  languages, font scale 2.0 and landscape; no `INTERNET` permission.
- **A tenth mantra, 2026-12-24.** The owner, after RD451 on the Zhi byed
  collection of Ding ri (q1841, q1842): "Add the thirteen syllables as
  Machig's mantra, keep my five". The thirteen syllables of Karma chags
  med's sādhana, ཨཱོཾ་ཨཱཿཧཱུྃ་བཾ་གུ་རུ་ཧ་རི་ནི་ས་སིདྡྷི་ཧཱུྃ
  (zbc.11:i229-236), join the list as "Machig Labdrön", to choose on any
  day or for any figure by hand; no day turns them by itself and the
  25th keeps the five. On "Does that Machig mantra rotate
  counterclockwise?" the direction was put to RD452 (q1854: no text
  read gives the thirteen a direction; their author turns Machig's
  garland to the left), and the owner decided the same day: "Make the reverse switch available for
  Machig's mantra too". The switch of the user's own line, with its
  caution, stands under Machig's mantra as well, off by default and kept
  apart from the own line's.

## UX

### U. The Tibetan day page: weight made visible

A review of the page against SPEC §5.12 (2026-10-08; the emulator, Kyoto,
8 October 2026, the test birth date). The weighed readings stand in the
Phugpa order of strength, as §5.12 sets it, but the page does not show
what weighs what: rows that are not weighed stand inside the weighed run,
an unweighed personal row opens the list, one voice is two rows with
opposite dots, and nothing names the factor that decided the day. The
brief's lists run long and say the same voices on line after line. No
item changes a side or a tone; each changes SPEC §5.12 (*Order on the
page*) and §10.3 with the code. U2 is built, U1 and U3 built together (block 1), U4 and U5 (block 3).

#### <a id="u1"></a>U1 One row for the combination — built 2026-10-09 (SPEC §5.12, §10.3)

- **Gap.** The named combination (*'phrod chen*) and the element pair are
  one voice (§5.12), yet two rows with their own dots: on 8 October 2026
  *Pestle* is red and Wind–Fire green, so the combination has no tone, and
  the page did not say so. Rāhu's courses and the special days, each one
  voice, were already one row each.
- **Built.** One "Combination" row («Сочетание»): both parts' dots side by
  side, the two elements' glyphs, the subtitle naming both and whether
  they agree ("Pestle · Wind–Fire: the parts disagree, no tone", "Friend ·
  Earth–Earth: both lucky", "Raven · Fire–Water: both unlucky"), the
  "decides" mark once, on this row. Its sheet says it is one voice and
  when it decides (WB vol. 2, p. 333), then gives each reading in turn
  with the combination table and the element grid, as the special days'
  sheet does.

#### U2 The deciding factor named — built 2026-10-08 (SPEC §5.12, §10.3)

- **Gap.** The brief's tone said "the strongest factor that takes a side
  decides" without naming it (Thursday on 8 October 2026), while the
  haircut row named its own ("avoid · by Thursday"). Nothing in the
  Almanac linked a row to the brief's verdict.
- **Built.** The weighing keeps its deciding voice (`DayVerdict.factor`,
  `.deciding`). The In brief row says "a lucky day · by Thursday" («решает:
  Четверг»), or "by the combination"; the brief's sheet names it with its
  kind ("Thursday (weekday)"); that row in the Almanac, both rows where
  the combination decides, carries a "decides" mark outlined in its tone,
  and its sheet says so under the gloss. Over 2000–2049: the combination
  9,672 days, the weekday 7,708, the special days 568, the date 292, the
  karaṇa 23, the yoga none (`DaySummaryTest`). Checked on the emulator
  in English and Russian on a day of each kind, lucky and unlucky, with
  and without a birth date. U1 will put the mark on its one combination
  row.

#### <a id="u3"></a>U3 Three sections: weighed, yours, also today — built 2026-10-09 (SPEC §5.12, §10.3)

- **Gap.** The *bla mkhyen* and the nectar periods stood between Rāhu and
  the weekday, inside the run of weighed voices, though neither is
  weighed. The personal day and personal mansions opened the Almanac, so
  an unweighed row was the first verdict on the page (8 October 2026:
  "Hostile day" in red above a lucky day), while vitality and body sat
  apart in "Your day". The nectar periods were shown three times: a row,
  the brief's "By the hour" and the dots on the hours dial.
- **Built.** **Almanac**: the monthly observance, the weighed voices in
  rank (the combination, Rāhu, weekday, mansion, special days, date,
  karaṇa, yoga), the haircut. **Your day** (with a birth date): "Your
  weekday" (T2.19's roles), the personal and birth mansions, then
  vitality and body; E6's every-work days will join it. **Also today**
  («Также сегодня»): the *bla mkhyen*. The nectar row is gone, and with
  it the small nectar dial; the brief and the hours dial keep the
  periods, and the hours panel's nectar row now gives the Tibetan term
  (*bdud rtsi thun mtshams*) the Almanac row held. "Lunar day" is as it
  was.

U1 and U3 were checked on the emulator (Kyoto) in English and Russian:
lucky by the combination (2 October 2026), lucky with the parts
disagreeing (8 October), unlucky by the combination (1 November), the
monthly observance first (10 and 18 October), personal mansions in Your
day (4, 6, 7 October), each with and without a birth date.

#### <a id="u4"></a>U4 The brief grouped by the voices that carry each work — built 2026-10-09 (SPEC §5.12, §10.3)

- **Gap.** On 8 October 2026 the brief lists 65 good works, one per line,
  and from the 25th on the same "Thursday" or "Thursday · Maghā" repeats
  on each.
- **Work.** Works grouped by the set of voices standing on their side,
  each group headed by that set, its works as one wrapped run of glyphs
  and names; groups in the order of their weight (§5.12), as the works
  are now. Nothing outweighed is shown, as now; a work still opens its
  workings.
- **Built.** `byVoices` groups the good and the avoid list by their
  standing entries, in the works' order, so groups stand by weight and
  each work keeps its place (`DaySummaryTest`, every day of 2026). The
  sheet heads each group with its voices, each tapped for its kind, and
  runs its works as glyph and name; a work's balloon gives its side and
  each voice with its kind. On 2 October 2026 "Friday · Rohiṇī" carries
  fourteen of the 79 good works as one run. The 旧暦
  brief keeps one row per work, with both sides.

#### <a id="u5"></a>U5 The hours on the In brief row — built 2026-10-09 (SPEC §10.3)

- **Gap.** The combination period is the one factor a text puts above the
  day (WB p. 376, T2.4; under E, *The person's days and the hour against
  the day*), but the In brief row gives only the day's tone; its hours
  are one tap away, in the sheet's "By the hour". On an unlucky day the
  hours to be accomplished are what a reader can use.
- **Work.** The row carries the hours that run against the day's tone:
  on an unlucky day those to be accomplished ("unlucky day ·
  09:00–13:00 good"), on a lucky day those to be avoided; a tap on them
  opens the hours panel at that hour. Nothing is weighed anew.
- **Built.** `DaySummary.hoursAgainst`: the runs of `DayHours` against
  the verdict, none on the person's enemy weekday or death mansion (WB
  places no hour above it; E, *The person's days and the hour against
  the day*). The row's second line: "good hours" («благоприятные часы»)
  or "hours to avoid" («неблагоприятные часы») in the side's colour, then
  the times, each opening the hours panel at its hour; screen readers
  get the times in the row's text and an action for each.

U4 and U5 were checked on the emulator (Kyoto) in English and Russian:
lucky by the combination (2 October 2026: hours to avoid 07:00–11:00,
13:00–15:00, 19:00–21:00, 01:00–03:00), unlucky by the combination
(1 November: good hours 09:00–11:00, 13:00–17:00, 19:00–23:00,
01:00–05:00), each with and without a birth date; the enemy weekday
(8 October, with the test birth date) shows no hours. A time on the row
opened the panel at its hour (07:00 the Dragon hour, 13:00 the Sheep
hour).

#### <a id="u6"></a>U6 The page in the order of strength — built 2026-10-09 (SPEC §5.12, §10.3)

- **Gap** (the owner, 2026-10-09: neither the page nor the sheets gave a
  determined impression of what is allowed and what is prohibited, and
  the reading felt "adaptive and soft", guided by the line of dots). On
  3 October 2026 the Almanac read as a scoreboard: nine rows, nine
  coloured dots, two red, red, grey, red, yellow, green, green, red, with
  a "decides" chip on the first and nothing to say the other eight did
  not count for the day's tone. The haircut, the one row whose dot is a
  verdict on a work, stood last among rows whose dots are the voices'
  tones. The hour, which outranks everything (WB vol. 2, p. 376), was a
  clock icon on the Almanac's heading and a line of times under In brief,
  and the brief's "By the hour" came after 93 works. The brief's headline
  explained the mechanism ("its named combination and its element pair
  agree, and outweigh every other factor") and then listed 42 good works
  on an unlucky day without a word that this is genuine.
- **Built.** The page in the order of strength: a **Hours** row above the
  brief, a strip of the twelve periods coloured by their verdict with the
  present moment marked, the present hour with its sign and verdict, and
  U5's hours against the tone, each opening the panel (`HoursRow`,
  `rememberCurrentHour` shared with the panel); the In brief row keeps
  the tone, glyphs and counts; a **Works** section with the haircut row
  between the brief and the Almanac; the Almanac's heading names what
  decides ("by the combination"), and only that voice's dot is solid,
  the others' outlines, "not deciding today" to a screen reader, with a
  note in their sheets that their lists still decide the works they name
  that no stronger factor names (`Annotation.outline`, `ToneDot`); the
  brief's headline adds the rule in a sentence ("Each work goes to the
  strongest factor that names it, so 42 works are still good today.
  Within its hour the combination period outweighs the day.", plurals in
  both languages, nothing on the person's enemy weekday or death
  mansion), and "By the hour" moves before the works. The clock icon on
  the Almanac's heading is gone. No side or tone changes. Pinned works in
  the Works section, each with its deciding factor, are a later item: a
  chooser and a preference (U19, built 2026-10-21).

U6 was checked on the emulator (Kyoto, clock set so the Bird hour is the
present one) in English and Russian: unlucky by the combination
(3 October 2026, with the yoga's and the haircut's sheets), lucky by
Friday on the death mansion with the test birth date (9 October: no hours
against the tone, no rule sentence), lucky by Monday with the monthly
observance (5 October, Russian).

Each is done when SPEC has it, `TranslationsTest` passes, and screenshots
on the emulator of a lucky and an unlucky day, with and without a birth
date, in English and Russian, show it.

### U7. Readings without their sources — built 2026-10-09 (SPEC §8.1, §10.5, §11)

- **Gap** (the owner, 2026-10-09): every reading sheet, on both pages,
  ended in its sources' titles, publishers, URLs and licence, four to
  ten lines on a phone, and the readings themselves were full of them:
  "Of the ten, the White Beryl (…) counts it among the three good", "an
  earth lord of the White Beryl", "vol. 2, p. 338", a detail row "In the
  White Beryl" on some twenty sheets. The reader of the day needs its
  readings; whoever needs the attributions finds them in the repository.
- **Built.** The sheets end with the reading, its lists and its
  workings. No reading, note, wording or interface string names a
  source, a page or what "the text" says (about 130 catalog entries and
  20 interface strings rewritten in English and Russian): the reading
  states the fact, and a view other than the main one is "another
  view", named only where the view is the row itself (Pukton, the Vajra
  Treatise, the Paṇchen Mön'drowa). The detail row gives the term's
  Tibetan name as "Tibetan", and the White Beryl's own name for a yoga or
  karaṇa as "Also called" where it differs from the almanacs'; the
  haircut sheet's "not in the White Beryl" row is gone; Catuṣpada's
  edition note is dropped. The sources stay in the catalog (`Texts.kt`,
  its comments, `TextsTest`) and in About & sources, which gains a
  Documentation section pointing to the repository, with a link.
  `CatalogTest` and `TranslationsTest` fail on a citation outside About.
  Store shot 3 retaken in both languages, its caption no longer about
  sources.

Checked on the emulator in English and Russian: the Saga Dawa Düchen
sheet (store shot 3), the karaṇa and yoga sheets, an earth lord's, the
hours sheet and About & sources.

### U8–U18. The second review — planned 2026-10-11

A review of the app against SPEC §10 on the emulator (the build of
c90cd5c, 11 October 2026, Kyoto, the test person born 1976-06-01, English,
font scale 1.0 and 1.3): both pages, the brief, the hours panel, the
combination sheet, the year sheet, the date picker, the menu, the people
dialog, the election with and without a work, the meditation screen with
the bell on, Location and About. The order of strength U1–U6 built holds,
the glyphs, dots and sheets read as one language, every drawn thing has
its description, and the page reflows at 1.3 without clipping. What is
left is chrome and form: eleven items, each a sitting, none changing a
side, a tone or a reading. **No reading:** nothing below touches a
source, so no item of this section stands in the Readings table; a
first-run line and a notice are interface text (SPEC §8 does not apply).
The blocks are [34](#block-34) to [37](#block-37), by screen; A2, N1 and
W1 build on them (below).

#### <a id="u8"></a>U8 The sky line as one line — built 2026-10-11 (SPEC §10.2, §10.5)

- **Gap.** The sky line is pinned under both pages at every scroll
  position: three times with their icons on one line, the place on a
  second, about 110 dp with its padding, a tenth of the screen, for facts
  read once a day (SPEC §10.2, §10.5).
- **Work.** One line of 44 dp: sunrise, noon with its altitude, sunset,
  each with its icon; the place leaves the line for a balloon on a tap of
  the line, with "Change location" as the balloon's action; the "set a
  location" prompt keeps the line while no place is set. SPEC §10.2 and
  §10.5.
- **Block.** [34](#block-34); no reading; waits on no build. Every store
  shot shows the line, so [33](#block-33) (A1) waits on this block and
  retakes them once.
- **Done when.** Both pages on the emulator in English and Russian at
  font scale 1.0 and 1.3 show one line; the balloon's action opens the
  location screen; SPEC §10.2 and §10.5; store shots 1, 2 and 4 retaken
  in both languages.
- **Built** 2026-10-11 as planned, the line 44 dp; its balloon gives the
  place alone, with "Change location →", which opens the location screen.
  Checked on the emulator in English and Russian at font scale 1.0 and
  1.3 (11 October 2026, Kyoto); store shots retaken.

#### <a id="u9"></a>U9 The date picker's jump — built 2026-10-11 (SPEC §10.2)

- **Gap.** The picker moves one month per tap of a chevron; 2030 from
  2026 is 48 taps, and the range runs 1900–2100 (SPEC §10.2).
- **Work.** A tap on the month title opens the years as a scrolling grid,
  this year marked, then the twelve months of the chosen year, then the
  days; the chevrons stay. The Material date picker's pattern, drawn in
  the app's style with its accent. SPEC §10.2.
- **Block.** [35](#block-35); no reading; waits on no build.
- **Done when.** 1900 and 2100 reached in three taps each on the
  emulator; the small figures (Tibetan day, 旧暦 day) and the day marks
  right after a jump; both languages; SPEC §10.2.
- **Built** 2026-10-11 as planned: the title carries a small chevron; the
  years run in four columns, opened with the year shown in the third row,
  the shown year filled in the calendar's accent and this year outlined;
  the months three to a row, marked the same way; in the months the
  chevrons move a year, in the years they are hidden and the title goes
  back to the days. Checked on the emulator in English and Russian, on
  both pages: January 1900, December 2100, March 2030 and August 1955
  each reached in three taps (title, year, month) with a scroll of the
  years between, and every day's small figure and 受死日/天赦日 mark of
  those four months equal to the engines' (`TibetanCalendar`, `Kyureki`,
  `Rekichu`) for the same dates, 496 cells in all.

#### <a id="u10"></a>U10 The brief's work rows in the 旧暦 brief's form — built 2026-10-11 (SPEC §10.3)

- **Gap.** In the Tibetan brief sheet each work stands under its voices,
  the voices in 16 sp semi-bold white and the work in regular: the eye
  lands on "Sunday · Hasta · Kham", not on "making things". The 旧暦
  brief lists the work first, its annotations right-aligned and muted,
  and reads at a glance. The two differ for no reason in the sources.
- **Work.** The Tibetan brief takes the 旧暦 brief's row: the family
  glyph, the work in the row's weight, its voices after it right-aligned
  in muted 13 sp, each voice still a tap-term with its kind; the work's
  balloon and "Choose a day for it" unchanged; the "For you" and "By the
  hour" blocks unchanged. Nothing weighed anew (`DaySummary` untouched).
  SPEC §10.3.
- **Block.** [36](#block-36); no reading; waits on no build.
- **Done when.** The brief sheet on a lucky and an unlucky day, with and
  without a birth date, in English and Russian; the enemy-weekday sheet
  unchanged; SPEC §10.3.
- **Built** 2026-10-11 as planned: both briefs draw their works with one
  row (`WorkBlock`), the 旧暦's as before, the Tibetan's with every work
  opening its balloon. Checked on the emulator (Kyoto) on 11 October 2026,
  lucky, and 28 March 2026, unlucky, with and without the test person
  born 1976-06-01, in English and Russian: the rows, a work's balloon
  with its voices' kinds and "Choose a day for it", a voice's kind on a
  tap, "By the hour" and "For you" as they were; on 8 October 2026, the
  person's enemy weekday, the sheet keeps its line, no good list and
  WB's words. No store shot shows the brief sheet.

#### <a id="u11"></a>U11 The hours in short form — built 2026-10-11 (SPEC §10.3)

- **Gap.** The hours row paints the hours to avoid on the strip and lists
  them again as text under the present hour, "05:00–09:00 11:00–13:00
  17:00–19:00 23:00–01:00", two or three lines, four at font scale 1.3.
- **Work.** One line in short form, "avoid 05–09 · 11–13 · 17–19 · 23–01"
  ("good …" on an unlucky day; the label the In brief line's word, under
  the row's "Hours" heading), the full times kept in the brief sheet's "By the hour"; the
  runs stay taps that open the panel at their hour; screen readers keep
  the full times. The same short form serves the morning notice
  ([N1](#n1)) and the widget ([W1](#w1)). SPEC §10.3.
- **Block.** [36](#block-36); no reading; waits on no build.
- **Done when.** The row on a day with four runs (11 October 2026,
  Kyoto) at font scale 1.0 and 1.3 is one line in English and Russian;
  a tap on a run opens the panel at its hour; `HoursRow`'s description
  gives the full times; SPEC §10.3.
- **Built** 2026-10-11, the label the In brief line's word ("avoid
  05–09 · 11–13 · 17–19 · 23–01", "good …" on an unlucky day): "hours to
  avoid", and the Russian «неблагоприятные часы» still more, did not fit
  at 1.3 beside four runs, and the row already stands under "Hours". The
  formatter is `HoursShortForm` in `core/texts`, tested with runs across
  midnight and the two days of the review (`HoursShortFormTest`); the
  "hours to avoid" and "good hours" strings stay for N1's notice, which
  has no heading over it. A day with five runs (2026–2027 have them, e.g.
  28 March 2026) is set smaller to keep one line. Checked on the emulator
  on 11 October 2026 in Kyoto at font scale 1.0 and 1.3, English and
  Russian, one line each, and 28 March 2026 at 1.3 (five runs, one
  line); a tap on 11–13 opened the panel at the Horse hour; the row's
  description keeps every run's full times. Store shot 1, the Tibetan
  day, shows the row.
- **The wording settled** (the owner, 2026-10-11: "avoid" stays, and the
  Work above says it): the first wording, "hours to avoid" / "good hours" (Russian
  «неблагоприятные часы» / «благоприятные часы») cannot keep the "Done
  when"'s one line at a readable size, so the row keeps "avoid" / "good".
  With the literal labels and the row's shrink-to-fit, measured on the
  emulator (1080 px wide, 859 px for the line): 11 October 2026 in Kyoto
  (a lucky day, "hours to avoid", four runs) fits at full size at font
  scale 1.0 in English (692 px) and Russian (852 px), but at 1.3 the
  English needs 917 px (set at 0.92, the label 11.9 sp) and the Russian
  1129 px (0.75, 9.7 sp); 28 March 2026 (an unlucky day, "good hours",
  five runs) fits in English at 1.0 (794 px), but the Russian at 1.0
  needs 960 px (0.88, the label 11.4 sp, under the 12 sp floor at scale
  1.0), and at 1.3 the English 1055 px (0.80, 10.4 sp) and the Russian
  1275 px (0.66, 8.6 sp). The first case to fail is 28 March 2026 in
  Russian at font scale 1.0.

#### <a id="u12"></a>U12 Dots that read — built 2026-10-11 (SPEC §10.3)

- **Gap.** The Almanac's outline dots (U6) are 8 dp with a 1.5 dp ring;
  on the ink page the mixed outline beside "Sunday" hardly shows, so the
  distinction U6 built, the deciding voice alone solid, is lost at a
  glance.
- **Work.** Dots of 10 dp with a 2 dp ring, or the outline dots filled
  at low alpha inside the ring; the same `ToneDot` everywhere it is drawn
  (the Almanac, Your day, the hours panel, the election's cells, the
  year sheet); `PaletteTest` holds the ring to 3:1 on ink, surface and
  raised, and on every theme once A1 is built. SPEC §10.3.
- **Block.** [34](#block-34); no reading; waits on no build.
- **Done when.** The Almanac on 11 October 2026 and the election's grid
  on the emulator in English and Russian, the ring told from the solid
  dot at a glance; the Russian labels still fit beside the wider dots;
  SPEC §10.3.
- **Built** 2026-10-11: `ToneDot` 10 dp, its ring a fifth of its size,
  drawn wherever a tone is: the Almanac, Your day, the brief's sheet, the
  hours panel's rows, the election's list and grid (8 dp in the grid's
  cells, the person's days to avoid as rings) and the lunar dates' grid.
  `PaletteTest` holds every tone 3:1 on ink, surface and raised (the
  neutral faint, the weakest, 3.98:1 on raised). Checked on 11 October
  2026 and the election for marriage talks, English and Russian.

#### <a id="u13"></a>U13 Second lines that state the fact — built 2026-10-11 (SPEC §10.3)

- **Gap.** Some rows' second lines describe their sheet rather than state
  the fact: Rāhu's course says "date 1: where Rāhu moves, and what the
  day is good for" (two lines at font scale 1.3) while its description
  already carries "south-west → north-east"; the accomplishment
  combination says "special day of weekday and mansion: Sunday + Hasta".
  Against the short-rows rule (the owner, 2026-10-10; SPEC §10.3).
- **Work.** Rāhu's row's second line the course itself, "south-west →
  north-east", on the 14th "from the sky into the lake" and on the 30th
  "every direction", as its compass draws them; the special days' row
  "Sunday + Hasta" alone; then a pass over every row's second line on
  both pages for a line that names its sheet instead of its fact. The
  kind-and-gloss lines ("lunar mansion: the hand", "karaṇa: unpleasant")
  stay: the gloss is the fact. SPEC §10.3.
- **Block.** [34](#block-34); no reading; waits on no build.
- **Done when.** The rows of both pages listed with their second lines
  before and after, in the commit; SPEC §10.3's wording; `CatalogTest`
  and `TranslationsTest`; both languages on the emulator.
- **Built** 2026-10-11. The pass found four rows that named their sheet,
  all on the Tibetan page: Rāhu's course by date (detailed and general),
  the special day, the Vajra Treatise's special day and the burning date;
  the commit lists them before and after. Every other row's second line,
  on both pages, is a kind and gloss or a fact and stays.

#### <a id="u14"></a>U14 The election's civil dates and voices line — built 2026-10-11 (SPEC §10.8)

- **Gap.** The election's grid shows the lunar date in each cell and the
  civil date only on a tap, while a day is chosen in civil terms; the
  best-days list says "by Friday" and under it "Friday" on consecutive
  lines when the deciding voice is the only one (SPEC §10.8).
- **Work.** The civil day small under the lunar date in every cell, the
  date picker's figures reversed (a doubled lunar date's two cells each
  with their own civil day); the month heading carries the civil span
  ("9th month · 11 Oct – 9 Nov"); in the best-days list the voices line
  only when a voice stands beside the deciding one. The 旧暦 election's
  grid the same. SPEC §10.8.
- **Block.** [37](#block-37); no reading; waits on no build.
- **Done when.** The election for marriage talks from 11 October 2026,
  this month and twelve months, and the 旧暦 election, on the emulator in
  English and Russian; a doubled and a skipped date checked in the grid;
  SPEC §10.8.
- **Built** 2026-10-11. `WorkCell.civil` puts the civil day under the
  lunar date in the election's grids only (the haircut sheet's keeps its
  own); the heading's span is `civilSpan`, the year at the end only where
  the span leaves the shown day's ("12th month · 8 Jan – 6 Feb 2027");
  the voices line is `ElectionDay.beside`, what stands beside the deciding
  voice, the combination's entries left out where it decided. Checked:
  `ElectionTest` (the 16th by Friday alone, the 28th with two special days
  beside, a year of every work never repeating the decider) and
  `CivilSpanTest` (both languages' patterns); on the emulator, marriage
  talks from 11 October 2026 over this month and twelve months, Tibetan
  and 旧暦, in English and Russian: the 9th month's doubled 9 on the 19th
  and 20th, its skipped 17 between the 27th and the 28th, each cell's tap
  naming its own civil date; the twelfth month's doubled 24 (31 Jan,
  1 Feb 2027) and skipped 21; "by Friday" with nothing under it, the 28th
  with "Day of harmony · Day of union"; the grid at font scale 1.3.

#### <a id="u15"></a>U15 The calendar toggle in the header — built 2026-10-11 (SPEC §10.2)

- **Gap.** The header's pill names the calendar shown, "Tibetan", with a
  swap icon; read as a button it says either "this is Tibetan" or "go to
  Tibetan" (SPEC §10.2 settled a tap on the name switching directly).
- **Work.** A two-segment toggle in the pill's place, "Tibetan | 旧暦",
  the current segment filled in its accent, the other outlined; a tap on
  the other switches; the same width as the pill in English and Russian;
  screen readers get the two as tabs with the selected state. The menu's
  two calendar rows stay. SPEC §10.2.
- **Block.** [34](#block-34); no reading; waits on no build.
- **Done when.** Both languages on the emulator; store shots 1–7 retaken
  in both languages (every one shows the header); SPEC §10.2.
- **Built** 2026-10-11, each segment 44 dp high to the touch and drawn
  36 dp, its padding cut to 7 dp so that the toggle is the pill's width,
  117 dp in Russian at font scale 1.0. In Russian with "Сегодня" and the
  person ring shown the date beside it wraps to two lines at 1.0 and
  clips at 1.3, as it all but did beside the pill: A2's short date
  pattern is for that.

#### <a id="u16"></a>U16 The two briefs alike — built 2026-10-11 (SPEC §10.4, §10.7)

- **Gap.** The 旧暦's In brief row writes "good" and "avoid" beside its
  glyphs and shows every family, up to three lines on a busy day; the
  Tibetan row shows eight glyphs at most, a rule between the sides and
  the counts at the right, with no word: colour and position alone
  separate its sides, where the 旧暦 row names them (SPEC §10.4, §10.7).
- **Work.** The same labels on both rows, "good" and "avoid" in their
  tones before each side's glyphs, and the same cap on the 旧暦 row: four
  families a side at most in the order the row now uses, a side with
  fewer leaving its places to the other, the counts at the right as the
  Tibetan row gives them; the breakdown keeps every family. No weight
  enters the 旧暦: the cap is a count, not a rank. SPEC §10.4, §10.7.
- **Block.** [34](#block-34); no reading; waits on no build.
- **Done when.** Both rows on the emulator in English and Russian at font
  scale 1.0 and 1.3, the labels and eight glyphs within 411 dp; store
  shots 1 and 2 retaken; SPEC §10.4 and §10.7.
- **Built** 2026-10-11 with one change to the plan: the word and count
  stand over each side's glyphs ("good 62" over the good side, "avoid 35"
  over the other) rather than before the glyphs with the counts at the
  row's end, since words before the glyphs and counts after them leave
  fewer than eight places at font scale 1.3 in Russian ("избегать 35");
  the rule between the sides went, the words parting them. The 旧暦's
  cap is `DaySummary.familyRow`, tested over 2026. Checked on both pages
  in English and Russian at 1.0 and 1.3.

#### <a id="u17"></a>U17 The bell's time picker — built 2026-10-11 (SPEC §10.9)

- **Gap.** The bell's From and Until move by half hours on − and +; from
  09:00 to 05:00 is eight taps (SPEC §10.9).
- **Work.** A tap on the time opens the system's time picker (Material
  `TimePicker`) in the app's colours, the result rounded to the half
  hour; the steppers stay for small moves. SPEC §10.9.
- **Block.** [35](#block-35); no reading; waits on no build.
- **Done when.** The two pickers on the emulator in English and Russian;
  a time set by the picker rounds to the half hour and the switch's
  subtitle names the next bell from it; `BellTest`; SPEC §10.9.
- **Built** 2026-10-11: the time between − and + is an outlined button
  that opens the Material clock in a dialog ("The bell rings from",
  "The bell rings until"), 24-hour as the app's clock, with the line "Set
  to the nearest half hour"; a quarter past or to rounds up, from 23:45
  it stays 23:30, and an end set past the other moves that one half an
  hour away (`app/.../bell/BellHours.kt`). `BellTest` covers the rounding,
  the pushed ends (every pair still a valid `BellPlan`) and the subtitle
  from a picked From, today's and another day's wording. Checked on the
  emulator in English and Russian: From 05:10 → 05:00, Until 23:50 →
  23:30, From 23:55 → 23:00 with Until 23:30, Until 00:05 → 00:00–00:30
  and the subtitle "Next bell at 23:00", "Следующий удар: понедельник,
  00:00" as each set it.

#### <a id="u18"></a>U18 A first-run line — built 2026-10-11 (SPEC §10.2)

- **Gap.** Nothing introduces the page: a first-run reader meets
  "Kiṃstughna", outline dots and "decides" without a word; the dots and
  the chip are explained only inside the brief sheet.
- **Work.** One dismissable line under the In brief row on the first
  three opens of each page: on the Tibetan page "Tap any row for its
  reading; the solid dot decides the day", on the 旧暦 page "Tap any row
  for its reading; every kanji shows its English on tap"; gone after a
  tap on it or the third open, a counter per page in `Settings.kt`.
  Interface text in `strings.xml`, no reading. SPEC §10.2.
- **Block.** [34](#block-34); no reading; waits on no build.
- **Done when.** A fresh install on the emulator shows the line three
  times on each page and not a fourth, and not after a tap on it; both
  languages; `TranslationsTest`; SPEC §10.2.
- **Built** 2026-10-11: an open is counted once a launch when the page is
  first shown, kept across turning the phone; `first_run_tibetan` and
  `first_run_kyureki` in the preferences, and `tools/emulator/emu.py`
  writes them as 3 so that tours and store shots do not show the line.
  Checked from a fresh counter: three opens of each page show it, the
  fourth not, a tap puts it away; English and Russian.

#### <a id="u19"></a>U19 Pinned works — planned 2026-10-13, built 2026-10-21 (SPEC §10.3)

- **Gap.** U6 left it as a later item (2026-10-09): the works a reader
  cares about are found by scrolling the Works section, each time.
- **Work.** A chooser from the Works section's heading to pin works; the
  pinned ones first in the section, each with its verdict and deciding
  factor, as now; a preference, kept across days, none pinned on a fresh
  install, so the store shots stay as they are. The design is the
  owner's to confirm before the build.
- **Block.** [55](#block-55); no reading.
- **Done when.** Pinning, unpinning and the order on the emulator in
  both languages; a fresh install with none pinned; SPEC §10.3.
- **Built 2026-10-21** (block 55). The owner's design of that day: each
  pinned work in the brief's own row, not the haircut's (glyph in the
  side's colour, the work, the deciding voices; a balloon with "Choose a
  day for it"); a work no reading names stays, grey, "Not named today";
  good first, then to avoid, then the unnamed, re-sorted every day, each
  in the families' order; the chooser from a pin on the heading, the
  election's works by family and search, the haircut not offered.
  `DaySummary.pinned` gives the rows, on the person's day of every work to
  avoid every work to avoid; the brief's work row is `WorkLine`, shared;
  the preference `pinned_works`. Checked: `DaySummaryTest` (every day of
  2026, the sides' order and the families' within each, the notes the
  brief's own; the enemy weekday of 8 October 2026), `:core:test`,
  `:app:testDebugUnitTest`; the emulator in English and Russian (a fresh
  install with the pin and no rows; ticking by family and by search,
  "hair" finding only washing the hair; good, to avoid by the hour and
  unnamed in that order; the pins kept over a restart; a row's balloon
  and its election; unpinning; Thursday 22 October 2026, the test birth
  date's enemy weekday, every pinned work to avoid by it; font scale 2.0
  and landscape), the release build (the pins read, both languages, no
  raw keys). Store shots 1 and 8 retaken for the heading's pin, and 3 with
  them, whose reading had grown since; the rest unchanged.

#### <a id="u20"></a>U20 The haircut in the hour — built 2026-10-15 (SPEC §10.3)

- **Gap.** The Works section's haircut row gave the day's weighing, the
  weekday's side (KP box 52a), though within its hour the combination
  period outweighs every factor of the day (WB vol. 2, p. 376), and ten of
  the twelve signs name haircuts (WB ch. 34, p. 420, as the periods'
  own readings): on any day the row held for two hours at most. The owner
  (2026-10-15): the row must hold in the moment, not in the day.
- **Built.** `DaySummary.inHours(work, month)`: each hour's side, the
  period's where it names the work one way (`Election.hours`, the work's
  own hours first), the day's elsewhere and on the person's day of every
  work to avoid. On today's page the row's dot is the hour's side and its
  subtitle says until when and what decides ("good until 23:00 · by
  Pisces rising"), and it moves on with the clock; the sheet's note says
  which sign rises and whether its period names haircuts, its rows give the
  good hours and the hours to avoid, and FPMT's day for the date is
  measured against the hour's decider. Another day's row is the day's, its
  sheet with the hours. `DaySummaryTest` holds every hour of 2026 against
  ch. 34's signs, 15 October 2026 hour by hour, and the test birth date's
  enemy weekday with no hour above it. A sheet with parts now shows its
  own rows too (`ReadingSheet`); no other such sheet has any. Checked on
  the emulator in Kyoto on 15 October 2026 at 06:00 ("avoid until 15:00 ·
  by Libra rising"), 10:00 (Sagittarius: "avoid until 15:00 · by
  Thursday") and 16:00 ("good until 23:00 · by Pisces rising"), in English
  and Russian, on the 16th (the day's row, "good · by Friday") and with
  the test birth date (the day's row, no hours). The store shots keep the
  row below the fold; unchanged.

#### <a id="u21"></a>U21 The day's works in the hour — built 2026-10-16 (SPEC §10.3, §5.13)

- **Gap.** U20 gave the haircut row its side in the present hour, but
  the day in brief still listed every other work by the day's weighing,
  though the same rule holds for each: 75 of the 139 works are named by
  the combination period of some sign (setting out, building and the
  sacred supports by all twelve, ten more beside haircuts by ten), so in
  most hours the brief's lists said "good" of works the hour forbids.
  The owner (2026-10-16): the works change their side right in today's
  list, marked "by the hour", with a word on it at the top.
- **Built.** `DaySummary.atHour(month, hour)`: every work the period of
  the sign rising names one way (`Election.periodSide`, which
  `Election.hours` and so the haircut row now read too) takes its side,
  the period its one voice and first on its side, a work the day names
  nowhere added; the rest and the day's tone as the day weighed them,
  and nothing on the person's day of every work to avoid. On today's
  page the In brief row and its sheet take these lists and move on with
  the clock (the owner's choices of 2026-10-16: both the row and the
  sheet; the hour replacing the outweighed voices; the sentence with
  the sign and the counts): each such work reads "by the hour · Pisces",
  its balloon "Pisces rising, until 17:00", and the rule's sentence under
  the tone says "Now, until 17:00, Pisces rises, and its combination
  period outweighs the day: it decides 46 works, 37 good and 9 to avoid,
  marked “by the hour” below". Another day's brief is the day's.
  `DaySummaryTest` holds every hour of 2026: each work's side and mark in
  the hour's lists equal `inHours`'s, the period's works first, the
  counts, the day's tone unchanged, and the test birth date's enemy
  weekday unchanged in every hour. Checked on the emulator in Kyoto on
  16 October 2026 at 16:58 (Pisces, 37 good and 9 to avoid by the hour)
  and as the clock passed 17:00 (the lists moved to Aries by
  themselves), in English and Russian, and on 17 October (the day's
  lists, the old sentence). The morning notice keeps the day's counts.

### <a id="u22-26"></a>U22–U26. The third review: the common day's first screen — planned 2026-12-12, built 2026-12-13

A review of how the two day pages look at a glance, on the owner's
question of 2026-12-12 (the interface "informative but already a bit
bloated", how to make it "look less like a Binance app"). Looked at:
store shots 1–7 and 13 (Ink, English, 1080 × 2400), SPEC §10.1–§10.7 and
the code. The pages were not walked on the emulator; each block below
begins with that walk. The festival day (shot 1, 18 June 2027) is calm:
the painted frame and the festival's name fill the first screen. The
common day (shot 13, 21 December 2026) is where the page reads as a
trading screen. One screen holds a strip of twelve green and red blocks,
two counters in green and red ("good 81", "avoid 20"), eight glyphs in
the same two colours, a dot in one of them before every row and an
outlined pill, on a near-black page with a gold accent. The amount of
information is not the cause: the same readings stand on the festival
day, below the fold.

**No reading:** nothing below touches a source, a side, a tone or a
reading's text, so no item stands in the Readings table (SPEC §8 does
not apply). The blocks are [93](#block-93) to [95](#block-95).

#### What the studies say

Read from the papers' abstracts and the publishers' summaries, not the
full texts; all but the last two tested websites, so their use for an
almanac page is an inference.

| Study | Finding | On these pages |
| --- | --- | --- |
| [Tuch et al. 2012](https://research.google/pubs/pub38315/), *Int. J. Human-Computer Studies* | Low visual complexity and high prototypicality (a page that looks like its own kind) decide the first impression within 17–50 ms | The common day's first screen has the marks of another kind of app: a red and green bar, counters, a gold accent on black |
| [Reinecke et al. 2013](https://kgajos.seas.harvard.edu/papers/reinecke13aesthetics.pdf), CHI | Complexity and colourfulness explain about half the variance of appeal at 500 ms; complexity far more than colourfulness | Fewer separate things on the first screen does more than new colours |
| [NN/g 2018](https://www.nngroup.com/articles/scrolling-and-attention/), eyetracking | 57 % of viewing time above the fold, over 65 % of that in its top half | On a common day the top half is the numeral, the month and the year; the day's tone stands below the middle |
| [WCAG 2.2, 1.4.1](https://w3.org/WAI/WCAG22/Understanding/use-of-color.html) | Colour is not the only means of telling two things apart; a pair of colours counts as a second cue only at 3:1 between them. About 8 % of men have a colour vision deficiency ([arXiv 2401.10357](https://arxiv.org/pdf/2401.10357v2)) | The tones are told apart by hue alone (measured below) |
| [Jiang, Zhang and Lu](https://behavioraleconomics.com/when-red-means-go); [PLoS ONE 2014](https://www.ncbi.nlm.nih.gov/pmc/articles/PMC3933460/) | What red and green mean is learned: red marks a gain on mainland China's exchanges, and stockbrokers reverse the usual red effect | Green for good and red for bad is the Western exchanges' convention, which is what the page is taken for |
| [Blascheck et al. 2019](https://hal.archives-ouvertes.fr/hal-01851306), *IEEE TVCG* | Twelve values are compared on a bar chart in under 300 ms, on a radial bar chart in about 1.5–1.8 s | The hour strip is the fast form and stays; the dial stays in the panel |
| [NN/g, glanceable fonts](https://www.nngroup.com/articles/glanceable-fonts/) | Short labels are read faster in capitals; lowercase took 26 % longer | The section headings in capitals stay |
| [NN/g 2017](https://nngroup.com/articles/flat-ui-less-attention-cause-uncertainty), eyetracking | Weak signs of what can be tapped cost 22 % more viewing time | A pill that is not a button looks like one; the header's toggle must not get weaker than a tab |
| Piepenbrock et al., Dobres et al., in [NN/g, dark mode](https://www.nngroup.com/articles/dark-mode/) | Dark text on a light page reads better, the more so the smaller the text | Ink stays the default (D5); the small grey text was measured (below) |

#### Measured in the code

- **The tones against each other** (`ui/Theme.kt`, WCAG contrast): good
  to bad 1.45:1 on Ink and Night, 1.47 on Paper, 1.33 on Maroon, 1.34 on
  Sepia; good to mixed 1.07–1.21; bad to mixed 1.20–1.35. SPEC §10.1's
  "apart in lightness as well as hue" holds as an order and not as an
  amount: no pair reaches the 3:1 that makes lightness a second cue, so a
  dot, a block of the strip and a glyph say their side by hue alone.
- **The faint text on the page:** 4.90:1 on Ink, 5.51 on Night, 6.27 on
  Maroon, 4.71 on Paper, 5.07 on Sepia, each above 4.5:1. The small grey
  lines need no change.
- **The "decides" mark** (`ui/Almanac.kt`, `DecidesMark`) is set at
  11 sp, under §10.1's floor of 12 sp.

#### What stays

- **The hour strip** (U6): the fastest form for twelve values. A dial on
  the page would be slower to read and is not planned.
- **The hours' short line** (U5, U11): it is not the strip said again
  but the runs against the day's tone, each a tap on its hour, in the
  wording the owner settled on 2026-10-11, and the morning notice and the
  widget share its form.
- **Solid for the voice that decides, outline for the rest** (U6, U12):
  whatever tells the tones apart leaves the fill free for this.
- **The section headings in capitals:** read faster as they are.
- **The dotted underline, the chevron and the plain row,** each with its
  role in SPEC §10.1 and §10.2's first-run line. Every row opens
  something (the owner, 2026-10-14), so a row has nothing untappable to
  be confused with; a chevron on each would add thirty marks to a page
  that is being quieted.
- **Ink as the default theme** (D5), and the five themes.

#### Owner decisions

- **D25, decided 2026-12-13: (a). How a tone is told without its colour.** (a) *One
  accent, recommended:* each tone has a shape of its own (U22), and
  `good` becomes the theme's text colour, so that green leaves the app:
  a light mark on the dark themes, an ink mark on the light ones, as
  the white and black pebbles of the reckonings already are; bad keeps
  vermilion, mixed its gold. The palette is then the page, its text,
  saffron and vermilion, the red and black of a printed almanac. (b)
  *Shapes only:* the shapes of U22, the three tone colours as they
  are; it closes the gap of 1.4.1 and leaves the look. (c) As it is.
- **D26, decided 2026-12-13: (a), and (b) on the 旧暦 page. The counts on the In brief row**, put there by the
  owner's decision of 2026-10-07, "since the row cannot show the
  proportion and on 11 % of days the lists run against the tone"
  (SPEC §5.12, §10.3). (a) *Only when they say that, recommended:* on
  the days §5.12 counts as running against their tone (more than twice
  as many works on the other side) the tone's line says it in words,
  as the sheet does ("an unlucky day · by the combination · 81 works
  still good"); on the other days no number. The words "good" and
  "avoid" stay over the two groups of glyphs, the numbers stay in the
  sheet and for screen readers. (b) Both counts every day, in muted
  text and not in the tones. (c) As it is. The 旧暦 page has no tone
  and its counts are its summary (SPEC §10.4, U16), so there the
  choice is (b) or (c) only; the pages need not match (the owner,
  2026-10-15).
- **D27, decided 2026-12-13: (a). The day's tone beside the numeral.** (a) *Recommended:*
  the tone's mark and words with what decided it ("an unlucky day",
  "by the combination") stand in the free space to the right of the
  numeral, under "from dawn", as on the Day widget (SPEC §10.6), and
  open the brief's sheet; the In brief row keeps its glyphs and D26's
  words. The Hours row still stands above the works, as U6 set it:
  the combination period outweighs the works of the day, not the
  naming of its tone. (b) As it is, under the Hours.
- **D28, decided 2026-12-13: (a). The header's toggle** (U15, built 2026-10-11: the shown
  calendar filled in its accent). (a) *Recommended:* the shown
  calendar's name in its accent over a line of 2 dp in it, the other in
  muted text, no fill and no outline; two segments of 44 dp to the
  touch and the tab roles as now. The filled pill is the brightest
  thing on every screen; the day's number should be. The eyetracking
  study speaks against going further than a tab's usual form. (b) As
  it is.

#### <a id="u22"></a>U22 Tones told apart without colour — planned 2026-12-12, built 2026-12-13 (SPEC §10.1, §10.3, §10.7)

- **Gap.** A dot, a block of the hour strip and a glyph of the brief
  say good, bad or mixed by hue alone (*Measured in the code*), and the
  two hues are the exchanges' pair.
- **Work.** `ToneDot` (`ui/Almanac.kt`, drawn at 22 places in eight
  files) takes a shape by tone: a circle for good, a diamond for bad, a
  circle half filled for mixed, a circle of 6 dp for neutral; the
  outline form of each is its contour at a fifth of its size, as U12
  set it. The shapes are looked at first on a sheet in the debug build,
  at 10 dp and at the election grid's 8 dp, solid and outline, on the
  five themes, and the owner picks from it. The hour strip
  (`HourStrip` in `ui/HoursRow.kt`, the hours panel's dial and the wide
  widget's strip) gets a second cue of its own, a period to avoid drawn
  at half the height of one to be accomplished; a hatched block is the
  other candidate, a hollow one is not, since hollow means "does not
  decide". The widget's dot (`widget_dot`) follows the page's. With
  D25 (a), `good` in each theme of `ui/Theme.kt` becomes its text
  colour, which reaches every place that reads the role (`Palette.good`
  and `toneColor`, 37 in eleven files); where "good" then stands as a word in the colour of
  the text beside it ("good 05–07", "to be accomplished"), it is set
  semi-bold. `PaletteTest` holds what is true afterwards: every mark
  3:1 on the page, the sheets and the raised cells, as now, and bad and
  mixed apart from good by 3:1 where D25 (a) is taken.
- **Block.** [93](#block-93); waits on D25.
- **Built.** `toneShape` and `drawToneMark` in `ui/Almanac.kt`: `ToneDot` and
  the dials' tone dots draw a circle, a diamond (its half-diagonal 1.18 of
  the circle's radius, so that the two weigh alike), a half-filled circle
  or a circle of 6 dp, the contour of each for a voice that does not decide
  (the half circle's with its diameter); the widget sets drawables of the
  same (`widget_dot_bad`, `_mixed`, `_small`). The hour strip, the hours
  panel's rings (half the band's width, on its inner edge) and the wide
  widget's strip (`widget_cell_low`) draw a period to avoid at half
  height. `good` defaults to `text` in `ZanshinColors`, so no theme writes
  it; "good" as a word in the text colour is semi-bold (the hours' short
  line, the widget's). The sheet of shapes was made after the build, from
  the app's own screens (the almanac rows solid and outlined, the Tibetan
  and 旧暦 election grids, on the five themes), and the owner kept the shapes
  as built on 2026-12-13. The brief's sheet, the hours panel, a reading's
  sheet, the election and both widgets were walked on each of the five
  themes. Screen readers: the tone line, "not deciding today", the brief's
  counts ("good for 81 · avoid 20"), the two tabs with the shown one
  selected and the widgets' descriptions are spoken as planned; the
  election grids' descriptions still named green and red and now name the
  shapes. **The plan's last check does not
  hold:** bad and mixed cannot stand 3:1 from good once good is the text
  colour, since bad would need 3:1 from the text and 4.5:1 as text on the
  raised cells, 13.5:1 between text and cell, where the themes have 9.3 to
  12.4; the shapes are the second cue 1.4.1 asks for, and `PaletteTest`
  holds that good is the text colour and that the four shapes differ.
- **Done when.** On the emulator in Kyoto, English and Russian: the
  Tibetan page on 21 December 2026 and 18 June 2027, the 旧暦 page on
  23 October 2026, the brief's sheet, the hours panel, the election for
  a work and both widgets, on each of the five themes; a greyscale copy
  of each screenshot still tells every good mark from every bad one;
  the Russian labels fit beside the marks; screen readers hear what
  they heard (`dot_not_deciding` and the tones' labels unchanged); SPEC
  §10.1, §10.3 and §10.7 say it; the store shots that show a mark
  (1–4, 7–9, 12–14) retaken in both languages.

#### <a id="u23"></a>U23 The day's tone beside the numeral — planned 2026-12-12, built 2026-12-13 (SPEC §10.3)

- **Gap.** On a common day the first screen's top half holds the
  numeral, the month and the year, with the space to the right of the
  numeral empty but for "from dawn"; the day's tone, the one line that
  answers "what kind of day is it", stands below the middle, after the
  hours. On a festival the first screen does not reach it at all.
- **Work.** With D27 (a): the tone's mark, its words and what decided
  it to the right of the numeral, under "from dawn", two short lines,
  the whole a tap that opens the brief's sheet; on the person's enemy
  weekday or death mansion "every work to avoid, for you" under them.
  Where the words do not fit beside the numeral (a festival's frame, a
  large font, Russian), they go on one line under the numeral and above
  the month, found by measuring as `ui/Fit.kt` does. The In brief row
  keeps its heading, the glyphs and D26's words. In two columns (from
  600 dp) the same, in the left column. The 旧暦 page has no tone and
  keeps the moon there.
- **Built.** `DayHeadline` (`ui/PracticeDay.kt`, in place of
  `PracticeHeadline`) measures the numeral or its frame, "from dawn" and
  `ToneLines` (`ui/DaySummarySheet.kt`): the tone's lines stand beside the
  numeral where each fits whole in the free width and all of them in the
  numeral's height, else as one line under it. In English at 1.0 they
  stand beside a bare numeral and a practice day's frame, under a
  festival's frame and under the numeral at 1.3, in Russian, and on the
  person's enemy weekday, whose "every work to avoid, for you" is wider
  than the free width.
- **Block.** [94](#block-94); waits on D27, and on [93](#block-93) for
  the mark.
- **Done when.** 21 December 2026 (unlucky by the combination),
  18 June 2027 (a festival), a practice day, the test person's enemy
  weekday (8 October 2026) and a day past 05:00 and before it, at font
  scale 1.0, 1.3 and 2.0, in landscape, English and Russian: the tone
  is on the first screen's top half on each, nothing clips, and a tap
  opens the sheet; SPEC §10.3; store shots 1, 8, 12 and 13.

#### <a id="u24"></a>U24 The counts where they say something — planned 2026-12-12, built 2026-12-13 (SPEC §5.12, §10.3, §10.4)

- **Gap.** "good 81" and "avoid 20" stand over the glyphs every day in
  the tones' colours, and read as a score. They were put there for the
  11 % of days whose lists run against their tone (the owner,
  2026-10-07); on the other days they say what the tone says.
- **Work.** As D26 decides. With (a): the rule of the days that run
  against their tone, which only `DaySummaryTest` computes today, moves
  into `DaySummary` as a property the test reads; on those days the
  tone's line carries the count of the other side in the sheet's own
  words, on today's page for the present hour as U21 has the row; the two groups of glyphs keep "good" and "avoid"
  over them without a number. On the 旧暦 page the counts stay, in
  muted text with (b). The widget's 旧暦 counts follow the page.
- **Block.** [94](#block-94); waits on D26.
- **Built.** `DaySummary.againstTone`, which `DaySummaryTest` reads over
  2000–2049 (1,892 days, as before). **A correction to the plan's
  example:** 21 December 2026 does not run against its tone by its own
  lists (62 good, 33 to avoid); store shot 13's 81 and 20 are the lists of
  its afternoon hour, so on today's page in that hour the line says "81
  works still good" and on another day's page nothing. 18 December 2026
  (84 good, 10 to avoid) stands as the test's day that runs against its
  tone. The 旧暦 line's counts and the widget's are muted text.
- **Done when.** A day that runs against its tone and one that does not
  (21 December 2026 and 2 October 2026), today and another day, with
  and without a birth date, English and Russian at 1.0 and 1.3, one
  line each; screen readers still hear both counts; SPEC §5.12's last
  sentence, §10.3 and §10.4.

#### <a id="u25"></a>U25 Marks that are not buttons — planned 2026-12-12, built 2026-12-13 (SPEC §10.3, §10.4)

- **Gap.** The "decides" mark is an outlined pill at 11 sp inside a row
  that is itself the tap; "begins today" on the solar term's box is a
  filled pill inside a box that is itself the tap. Each looks like a
  button of its own and is none.
- **Work.** "decides" as plain text in the row's tone at 12 sp, no
  outline (`DecidesMark`); "begins today" as plain semi-bold text in the
  page's accent, no fill (`ui/KyurekiPage.kt`). Nothing else on the two
  pages is drawn as a pill without being one; the block's walk checks
  the sheets and the screens of the menu for more.
- **Block.** [95](#block-95); waits on no decision.
- **Built.** "decides" semi-bold at 12 sp in the row's tone; "begins today"
  semi-bold at 14 sp in the accent. The walk found one more pill that
  opens nothing: the repeated day's "first of two" / "second of two"
  (`Chip`), now `DateNote`, muted text. The first-run line keeps its
  raised box: it is a button, a tap puts it away.
- **Done when.** The Almanac on a day the combination decides and one a
  weekday decides, 23 October 2026 on the 旧暦 page, English and
  Russian, at 1.0 and 2.0; SPEC §10.3 and §10.4; store shots 2 and 13.

#### <a id="u26"></a>U26 The header and the sky line, quieter — planned 2026-12-12, built 2026-12-13 (SPEC §10.1, §10.2, §10.5)

- **Gap.** The filled segment of the calendar toggle is the brightest
  thing on every screen. The sky line, "facts only, read once a day"
  (SPEC §10.5), carries five figures, the fifth the sun's altitude at
  noon, which A2 already moves into the line's balloon where the font
  is large.
- **Work.** The toggle as D28 decides. The noon's altitude always in
  the balloon ("Sun at noon"), the line the three times; the fitting
  code that chose between the two goes.
- **Block.** [95](#block-95); the toggle waits on D28.
- **Built.** `CalendarToggle`: the shown name in its accent over a 2 dp
  line drawn 4 dp under it, the other muted, each tab the header's full
  44 dp with `Role.Tab`; `SkyLine` the three times, the balloon the place
  and "Sun at noon", the measuring code and `sky_altitude` gone.
- **Done when.** Both pages in English and Russian at 1.0 and 1.3, with
  and without the person ring and "Today" in the header, the five
  themes; screen readers get two tabs with the shown one selected; the
  balloon gives the altitude; SPEC §10.1 (A2's sentence on the sky
  line), §10.2 and §10.5; every store shot that shows the header
  retaken in both languages.

#### Order

Block 93 first: every later screenshot shows its marks. Blocks 94 and 95
in either order. Each block ends as every feature merge does (AGENTS.md,
*Docs on every feature merge*): the SPEC sections it names, README and
`website/data/screenshots.toml` where an alt text names what changed, the
store shots in both languages, the website built and looked at, and the
changelog left for the release. The listing's texts name none of this and
stay.

### <a id="u27-29"></a>U27–U29. The fourth review: the day as a leaf — planned and built 2026-12-13

The owner on the third review's result, 2026-12-13: "the complexity is
not gone", and the task: "wrap it all in one laconic today sheet and
tease the details slightly to be in reach, but not bloating". The third
review ([U22–U26](#u22-26)) took the trading screen's colours off the
common day; its first screen still holds about forty separate marks (the
numeral and tone, the month, the year with two glyphs, the strip with
its two lines, eight glyphs under two words, the works, seven almanac
rows). Reinecke et al. (the table of U22–U26) put complexity far above
colourfulness in what decides a page's appeal, so this review takes
marks off the first screen and changes no reading, side or weight
(**no reading**: SPEC §8 does not apply). Blocks [96](#block-96) to
[98](#block-98).

Five front pages were built as a prototype (branch `work/today-concepts`,
never merged) and shown as screens of 21 December 2026: four lines (each
section one line with its present value), the sentence (the day in
words), the leaf and the drawer, now first (the present hour above the
day), your works (the pinned works and the hour's word on each).

#### Owner decisions

- **D29, decided 2026-12-13: the leaf and the drawer.** The first screen
  is a calendar leaf: the date's numeral in the middle, the month and
  the year on one line, the day's statement, the hour strip. Everything
  else stands in a drawer over the foot of the page, whose visible edge
  names its sections.
- **D30, decided 2026-12-13: both pages.** The 旧暦 page takes the same
  form in the same build, so that the calendar toggle keeps one layout;
  its statement is the 六曜, since it has no tone (SPEC §10.4).
- **D31, decided 2026-12-13: into the drawer.** The In brief row (the
  glyphs of the strongest works, the owner's decision of 2026-10-06) is
  the drawer's first row, and the hours that run against the day's tone
  (U5, U11) are read in the hours panel, which the strip opens; the leaf
  carries neither.

#### What follows from the decisions, and what stays

- **A reading moves only when it changes more slowly than the day** (the
  owner's rule of the day page): the month's Sanskrit name with its
  Tibetan goes into the month's balloon, the year's two glyphs leave the
  page, the 旧暦's solar term goes into the drawer and comes onto the
  leaf only on the day it begins.
- **The hour still stands above the works** (U6): the strip and the
  present hour are on the leaf, the works in the drawer.
- **Every row still opens something,** and each sheet, balloon and panel
  opens from where its line now stands. The widget, the morning notice
  and the sky line are not touched.
- **From 600 dp of width the page keeps its two columns** (SPEC §10.1):
  the leaf on the left, the sections beside it, no drawer.
- **A weak sign of what can be pulled** is the risk the eyetracking
  study names (NN/g 2017, in U22–U26): so the edge carries the sections'
  names, each a tap that opens the drawer at its section, and a handle.

#### <a id="u27"></a>U27 The leaf and the drawer: the page's frame — built 2026-12-13 (SPEC §10.1, §10.2)

- **Gap.** `PageColumns` sets a page's headline and its sections one
  under the other in one scroll; the sections' start is wherever the
  headline ends.
- **Work.** In one column the headline is the leaf, set in the middle of
  the space above the drawer's edge and scrolling by itself where it is
  taller (a festival, font scale 2.0). The sections stand in a drawer:
  its edge (a handle, the sections' names in a row that scrolls
  sideways where they do not fit) always in sight, pulled up it covers
  the leaf and scrolls. A name opens the drawer at its section; Back
  closes an open drawer; the drawer stays as it is from day to day, so
  that a row is compared across days without pulling it up again.
  Screen readers get the edge with "expand" and "collapse" and each
  name as a button.
- **Block.** [96](#block-96).
- **Built.** `PageColumns` (`ui/Fit.kt`): under 600 dp `LeafAndDrawer`, a
  Material `BottomSheetScaffold` whose sheet is the drawer, let down to
  its edge and never hidden; `DrawerEdge` the handle and the names, which
  `SectionTitle` reports with their places (`DrawerSections`), so that a
  page lists nothing twice. `DayDrawer`, one for the pager's days: the
  page a finger last touched says where its drawer came to rest and the
  neighbouring days follow; the handle, a name and Back are for all
  alike. The first form, each page writing its own state to a shared
  flag, left a neighbour's drawer up after Back; found on the walk. The
  page is clipped, since the drawer let down reaches under the sky line.
  `LocalLeafScale`: the numeral by the leaf's height, 1 at 640 dp, so
  that a phone on its side keeps the statement on its first screen
  (there the leaf's parts also stand 6 dp apart: at the first floor of
  0.45 the 旧暦 page's 六曜 was cut at the foot);
  `ShrinkToWidth` for the numeral at a large font. The first-run line
  now says where the readings are (SPEC §10.2). A long row title gives
  way to "decides", which a large font broke in the middle. The tools:
  `emu.drawer()`, and `store_shots.py`, `scales.py`, `tour.py` and
  `russian_tour.py` pull the drawer up where a row stands in it;
  `scales.py` finds the mansion's row by its second line and presses
  Back only where a tap opened something (it had left the app on any day
  whose mansion was not the one it was written on, and hung).
- **Checked** on the emulator, 2026-12-13. A common day, a festival, a
  practice day and an enemy weekday with a birth date; English and
  Russian; the five themes between them; font 1.3 and 2.0. `scales.py`
  at font 2.0, in landscape and at the tablet's 800 dp in both
  languages, every shot looked at: two columns and no drawer from
  600 dp, the sheets, the date picker, the election, the timer and the
  health screen sound. The drawer across days by drag, by a name, by
  the handle and by Back; uiautomator finds the tone line and the hours
  as buttons and the handle by its name. The fifteen store shots in
  both languages (shot 15 new, the drawer open on a common day) and the
  website wide and at phone width. `:core:test` and
  `:app:testDebugUnitTest` pass; `ru_check.py` has no fault in the new
  strings, the listing or the captions.
- **Done when.** Both pages in English and Russian at font scales 1.0,
  1.3 and 2.0, in landscape and at a tablet's 800 dp (two columns, no
  drawer), the five themes; the drawer by drag, by a name and by Back;
  the sheets, balloons and panels open from the leaf and from the
  drawer; SPEC §10.1 and §10.2.

#### <a id="u28"></a>U28 The Tibetan leaf — built 2026-12-13 (SPEC §10.3)

- **Work.** "from dawn", the numeral (in its painted frame on a festival
  or a practice day, the festival's name and the practice under it), the
  month and the year on one line, each with its balloon, the tone with
  what decided it and the count against it (U23, U24), the hour strip
  and, today, one line: the present period's side and the hour it lasts
  to ("now good, until 19:00"). The tone opens the brief, the strip and
  its line the hours panel. In the drawer: the In brief row, then Works,
  Almanac, Your day, Also today and Lunar day as they are.
- **Block.** [97](#block-97).
- **Built.** As planned. The month's balloon begins with the rows
  "Sanskrit" and "Tibetan", the name that stood on the page; the year's
  two glyphs are gone from the page. `ToneLines` centred, what decided
  the day and the count against it on one line; `HoursRow` the strip and
  the one line (`leaf_now_good`, `leaf_now_avoid`), `ShortHours` and
  `DayHeadline` gone. On a festival the leaf is taller than the room and
  scrolls: the frame, the name and the practice fill the first screen,
  as before, and the tone and the strip follow under them.
- **Done when.** A common day, a festival, a practice day, a doubled
  date, the person's enemy weekday and a day other than today, in both
  languages; the store shots and their captions; SPEC §10.3.

#### <a id="u29"></a>U29 The 旧暦 leaf — built 2026-12-13 (SPEC §10.4)

- **Work.** The numeral with the moon beside it (one balloon, as now), a
  festival's name, the month with its balloon, the 六曜 as the day's
  statement (its kanji, its reading and its sense, the arc of its hours
  where it names them), the black or pardon day's mark, and the solar
  term on the day it begins. In the drawer: the In brief row with its
  counts (D26), the solar term's box, then the sections as they are.
- **Block.** [98](#block-98).
- **Built.** As planned; the moon stands by the month, not by the
  numeral, so that the numeral is in the middle. The 六曜's kanji at
  48 sp with its reading beside it. The counts of the In brief row
  (D26 b) went into the drawer with it: the leaf says the 六曜 alone.
- **Done when.** A common day, a festival, a day a term begins and a
  marked day, in both languages; the store shots and their captions;
  SPEC §10.4.

### <a id="u30-35"></a>U30–U35. The fifth review: the reckonings and Health — planned 2026-12-17

The owner, 2026-12-17: the reckonings section "has bad UX. It is merely a
list of all possible variations", and the task: a plan to redesign it,
Health included, backed by what is known of how people use screens. Every
reckoning and Health tab was walked on the emulator (English, font scale
1.0, 411 × 914 dp) with a test person of 1976, his parents, a wife, her
son and a grandmother who has died, and the list and the match with a
birth date alone; the proposed screens were built as a prototype (never merged) and
photographed. **No reading:** no source, side, tone or reading's text
changes, so SPEC §8 does not apply; the names are D42's, and any
other new interface words are shown to the owner with the block's screens.

#### What was measured

| Screen | Screens to scroll | Rows that open | Words | Sections |
| --- | --- | --- | --- | --- |
| The birth | 5.0 | 55 | 677 | 9 |
| The moment | 4.9 | 43 | 492 | 9 |
| The illness reckoning | 4.7 | 68 | 591 | 7 |
| The marriage match | 3.7 | 40 | 525 | 12 |
| The dead | 3.4 | 41 | 407 | 1 for each relative, 7 parts under it |
| The thirty starting points | 2.8 | 26 | 403 | 0 |
| Year of age | 2.2 | 24 | 320 | 5 |
| The small reckonings | 1.9 | 6 | 380 | 4 |
| The household round | 1.7 | 11 | 161 | 7 |
| The thirteen circles | 1.4 | 14 | 249 | 0 |
| Read a dream, before an image is chosen | 1.0 | 4 | 118 | 2 |
| Health: Today, You, Treatment | 1.0 each | 2, 4, 1 | 41, 58, 40 | 2, 2, 1 |
| Health: Medicine | 1.3 | 15 | 172 | 3 |

About 330 rows open from the eleven reckonings.

#### What is wrong

1. **The list is in the book's order, not the reader's.** Eleven rows of
   one weight follow the chapters of the White Beryl (`Reckoning`'s
   order), ten under one icon. Four of them (the year of age, the
   circles, the starting points, the small reckonings) speak of the same
   year, and nothing says which to open first.
2. **The names are the book's.** "The thirty starting points", "The
   small reckonings" and "The moment" do not say what they answer.
3. **The second line gives the working, not the result:** "Natal trigram
   lake · the children's glory", "87 white, 121 black". No text gives a
   verdict by those counts (SPEC §5.9.8 says so of the nineteen), so the
   figure invites a conclusion the source does not draw.
4. **The answer is there and does not stand out.** "Together" (R4, R5)
   comes first in seven of the eleven, as rows of the same size and
   weight as the fifty after it.
5. **Nothing says what to do.** The remedies are gathered in the sheet
   of one row, or in a row with no line under it.
6. **Words and marks pull apart.** "Life force · life taken" and
   "Life force · enemy · black" carry the good mark, since it is the
   father's element that is overcome and a black enemy is a weak one. "Luck · a
   demon that cannot be survived" is read in passing, with no context.
7. **With a birth date alone four of the eleven rows stop at "Needs …".** "The
   marriage match" opens a page with one sentence and a way to People,
   where the reader has to find the person, the relatives and the
   relation.
8. **The illness is reckoned unasked.** Opened by someone well, the
   Illness tab says "Fell ill at 00:06" for the present minute, then
   names illnesses of wood, fire, iron and water, a spirit and two
   blocked doors. The same view stands in two places under two names.
9. **Only the chosen person can be the sick one,** though the reckoning
   needs a birth and a gender, which the relatives have.
10. **Health's five tabs cut by five principles:** a time (Today), a
    person (You), an event (Illness), an act (Treatment) and a book
    (Medicine). Three hold one to four rows. Whether today is good for a
    treatment is in two tabs: the works under Treatment, the place to
    leave alone under Today. The first thing read on Health is what
    falling ill today means.

11. **The year's verdict changes with the hour it is opened at,** and only
    a grey line at the foot of the pebbles says so. One of the six basic
    signs is the hour of reckoning, the present one (SPEC §5.9.1). Reckoned
    for both genders of the birth years 1940–2005 over the twelve hours of
    17 December 2026, the pebble of the aspect that matters most changes
    within the day for 56 of 132, and for 23 of them goes from white to
    black; some aspect changes for 120. The household round takes the same
    hour.

#### What the studies say

Read on the publishers' pages on 2026-12-17: the papers by their
abstracts, the review of Barnes et al. and the Nielsen Norman Group's
(NN/g) articles by the passages used. The NN/g articles are guidance from a
consultancy's own tests, not controlled studies. None looked at an almanac;
their use here is an inference.

| Study | Finding | Here |
| --- | --- | --- |
| [Larson and Czerwinski 1998](https://www.microsoft.com/en-us/research/publication/web-page-design-implications-memory-structure-scent-information-retrieval/), CHI | Depth harms search, but a medium depth and breadth did better than the broadest, shallowest structure | Groups on one page (U30), not a flat list and not a menu of menus |
| [Chernev et al. 2015](https://www.kellogg.northwestern.edu/academics-research/research/detail/2015/when-product-assortment-leads-to-choice-overload-a-conceptual/), *J. Consumer Psychology*, 99 observations, N = 7202 | More options harm when the set is complex, the task hard, the preference unsure and the aim is to spend little effort. An earlier meta-analysis (Scheibehenne et al. 2010) found a mean effect near zero | Eleven is not the fault by itself: eleven unexplained names are. So the rows are named and ordered rather than only made fewer |
| [NN/g, information scent](https://www.nngroup.com/articles/information-scent/) and [category names](https://www.nngroup.com/articles/category-names-suck/) | People choose the link whose words best promise the answer and skip a vague name even where it leads to what they want | Plain names (D42), the result in the second line |
| [NN/g, progressive disclosure](https://www.nngroup.com/articles/progressive-disclosure/) | The few important things first, the rest on request, helps learning, speed and errors; past two levels people get lost | Answer, then sections folded on the same page; the sheet stays the last level (U32) |
| [Peters et al. 2007](https://pubmed.ncbi.nlm.nih.gov/17406019/), *Medical Care Research and Review*, three studies | Less information, with the meaning of the important part made plain, was understood better and led to better choices, most of all for readers weaker with numbers | A verdict in words over the pebbles' counts |
| [NN/g, layer-cake scanning](https://www.nngroup.com/articles/layer-cake-pattern-scanning/), eyetracking, and [accordions on mobile](https://www.nngroup.com/articles/mobile-accordions/) | Short of reading all, going from heading to heading is the most effective way to scan; folded headings serve as a table of contents, if the page does not jump when one opens | Sections named and folded, opened in place (U32) |
| [NN/g, empty states](https://www.nngroup.com/articles/empty-state-interface-design/) | Say what is missing and link straight to the step that fills it | U31 |
| [NN/g, tabs](https://www.nngroup.com/articles/tabs-used-right/) | Tabs suit content that need not be seen together; switching between them taxes memory | Health on one page (U35) |
| [White and Horvitz 2009](https://www.microsoft.com/en-us/research/publication/cyberchondria-studies-of-the-escalation-of-medical-concerns-in-web-search/), *ACM TOIS*, search logs and a survey of 515 | Worry about common symptoms grows with the amount of medical content seen and with alarming words, and lasts after the session | No illness named until one is told of; the hardest words on a tap (U34, D41) |
| [Barnes et al. 2019](https://www.frontiersin.org/journals/pharmacology/articles/10.3389/fphar.2019.00167/full), *Frontiers in Pharmacology*, a review | Warnings can bring on the side effects they name; in all but one of six studies the framing changed at least one measure | The same: a caution, since side effects of drugs are not readings |

#### Owner decisions

All seven decided by the owner on 2026-12-17, the recommended option of
each; blocks 106–109 wait on no further decision.

- **D37, decided 2026-12-17: (b), this year first. The front page.** (a)
  *The same list in groups,* with plain names and verdicts: the smallest
  change, and eleven rows stay. (b) *This year first, recommended:* the
  year's verdict as a card, then "You and your family", then "When something
  happens": eight things on one screen. The year leads because it is the one
  reckoning that changes for everyone, needs a birth date and a gender only,
  and has a verdict of WB's own. (c) *Four questions,* each opening its own
  list: the calmest screen, one tap more to every answer and no verdict in
  sight.
- **D38, decided 2026-12-17: yes. The circles, the starting points and the
  small reckonings inside the year.** *Recommended:* yes, under "Other
  counts for this year", as they count the same year of age. The other way:
  rows of their own under "This year".
- **D39, decided 2026-12-17: yes. The sections folded.** *Recommended:* yes,
  each with its name, how many readings it holds and their marks; nothing is
  taken out, and what was opened stays open while the screen is. The other
  way: all open under the answer.
- **D40, decided 2026-12-17: yes. The illness asked first.** *Recommended:*
  yes: who and when, then the reading, for the person or any relative with a
  birth year; and "Falling ill today" leaves the front of Health for the
  illness reckoning of that day. This changes H1's first tab and H2's
  present time as the start.
- **D41, decided 2026-12-17: yes. The hardest words on a tap.**
  *Recommended:* a row names the aspect and what it means in plain words
  ("Luck · needs the most care"), and WB's own term ("a demon that cannot be
  survived") opens the sheet. No fact is dropped (D35). The other way: the
  term stays in the row.
- **D42, decided 2026-12-17: the names of the right column.** The book's
  name kept as the line under the title of the opened screen:

| Now | Decided |
| --- | --- |
| Element reckoning | Reckonings |
| Year of age | Your 51st year |
| The birth | Your birth |
| The marriage match | You and Dolma |
| The household round | Your household |
| The dead | A death |
| The illness reckoning | Someone fell ill |
| Read a dream | A dream |
| The moment | A question or a sign |
| The small reckonings | Checks by age |
| The thirty starting points, the thirteen circles | as they are, inside the year |

- **D43, decided 2026-12-17: (a), kept. The hour of the year's reckoning.**
  A verdict on the front page cannot turn from lucky to unlucky between two
  looks. (a) *Kept, recommended:* the hour at which a person's year is first
  opened is kept with it, the card says so ("Reckoned on 17 December, in the
  Bird hour"), and "Reckon again" takes the present one; it is still an hour
  of reckoning, as WB asks (p. 380). (b) The present hour each time, as now,
  named on the card. (c) No hour: five signs of WB's six, which no text
  allows.

#### What stays

- **Every reading, row and source.** Rows move or fold; none goes.
- **The moment whole** (the owner, 2026-10-27): no question picker and no
  examination filtered out. Its sections fold like the others' and all
  stand named on the page.
- **No verdict of the app's own.** A row has a tone only where a text gives
  one: the birth (the twenty deciding pebbles), the match, the year, the
  household (p. 415). The circles and the starting points show their count
  with the neutral mark.
- **The year's balloon** opens the year directly, Back returning to the page.
- **No measuring from afar:** the app has no `INTERNET` permission, so
  whether this works is learnt by watching people (below).

#### <a id="u30"></a>U30 The front page — block [106](#block-106), built 2026-12-19

- **Gap.** 1, 2 and 3 above.
- **Build.** By D37 (b): the header with the person and "Change", which
  opens People; the card (the year's line, the verdict in a sentence, the
  four aspects with their marks, whose matters most, the hour it was reckoned at by D43, "What to do this
  year"), a tap on it opening the year; "You and your family": the birth,
  the match, the household, each with its verdict and mark; "When something
  happens": an illness, a dream, a death, a question or a sign, each with an icon
  of its own. The paragraph on the pebbles moves into the workings (U32).
  The menu's group holds Reckonings and Health together. With no one
  chosen: the card asks for a birth date, and the dream and the illness
  still open.
- **Done when** all of it stands on one screen at scale 1.0, reads whole
  at 2.0 and in landscape (A2), and the year's verdict is seen without a tap
  on the page.
- **Built** 2026-12-19 (SPEC §10.5, §10.11): `FrontPage`, `YearCard` and
  `FrontRow` in `ui/ReckoningsScreen.kt`; the year together's row made
  `yearTogetherAnnotation` so that the card and the year share it;
  `Reckonings.birthWhole` and `matchWhole` for the rows' verdicts; icons
  `Moon`, `Lamp` and `Question`; Health moved into the Reckonings group of
  the menu; the opened views titled by D42 with the book's name under
  them. D43: `ReckoningHours`, kept in `reckoning_hours` by person (birth
  date and name) and Tibetan year, at most 200, read by the year, its card
  and the household round; "Reckon again" on the card and under the
  year's pebbles (`ReckoningsTest`). The paragraph on the pebbles stands
  at the head of the year's pebbles until U32 moves it into the workings.
  Until block 107 the circles, the thirty starting points and the checks
  by age stand on the front page under "Other counts for this year", so
  that nothing is lost on the way to U33. **Checked** on the emulator
  with `tools/emulator/scales.py OUT s10,s20,land,land20 en,ru
  reckonings` (the walk added for this block, in three states: no one
  chosen, a birth date alone, the test family): at 1.0 upright the test
  family's front page shows the card, the three family rows and the four
  of "When something happens" on one screen, with the year's other counts
  below until 107. At 2.0 "Reckon again" broke a letter to a line beside
  "What to do this year" and a mark stood between the two lines of a
  wrapped verdict: the buttons now wrap one under the other and each mark
  stands on its text's first line, and the walk was run again on that
  build; the eight cases of *Large text, landscape and Russian* below
  were all looked at.

#### <a id="u31"></a>U31 What is missing, asked for where it is missing — block [106](#block-106), built 2026-12-19

- **Gap.** 7.
- **Build.** A row without its data keeps its place and says the one
  thing to add, in the accent ("Add your mother's birth year"); a tap
  opens the relative's dialog at that relation, and saving returns to the
  reckoning, now reckoned. The same inside a reckoning, in place of the
  grey notes. Without a gender the card asks for it: the year's pebbles
  are not complete without one, nor is it known which aspect matters most.
- **Done when** from a birth date alone each of the four rows is filled
  without passing through People.
- **Built** 2026-12-19 (SPEC §10.11): `Ask` and `AskRow` in
  `ui/ReckoningsScreen.kt`, the person's dialog for the gender and
  `RelativeDialog` (now internal, opened at a relation, as having died or
  of the household) for a relative, the one already entered without the
  date where there is one; saved through `onSavePerson`, which replaces
  the chosen person. The same rows inside the birth, the match, the
  household round, the dead and the year, in place of the way to People.
  **Checked** on the emulator from a birth date alone, each row filled by
  its own ask and none through People: the gender turned the card to its
  verdict; the mother's year then asked for the father's, since a son's
  hundred pebbles need it (the row had asked for the gender again: fixed,
  "Add your father's birth year"); the father's gave the birth "Weighs
  good", the spouse's the match "A wife of karma", and three members of
  the household the round "No more black pebbles than white"; the death's
  ask opened the relative's dialog as having died.

#### <a id="u32"></a>U32 One form for every reckoning — blocks [107](#block-107), [108](#block-108)

- **Gap.** 4, 5 and 6.
- **Build.** The same five parts in the same order on each: **the answer**
  (a card: the verdict in a sentence and the figure it rests on), **what to
  do** (the gathered remedies, from the card), **what to watch** (the rows
  that weigh most, by the Together as built; the black and the obstacles
  before the white), **read further** (the sections folded, each a line
  with its count and marks), **how it is reckoned** (the boards, the grids
  and the note). Where WB gives no verdict the card says what was counted
  and no more. A row's words say what its mark says: the result first
  ("The enemy is weak"), the pebble's colour in the second line.
- **Done when** the answer and what to do are on the first screen of each,
  no screen is longer than 1.5 with its sections folded, and a count of the
  rows before and after is the same.
- **Built on the year** 2026-12-19, block 107 (SPEC §10.11): the shared
  parts in `ui/ReckoningForm.kt`, `AnswerCard` (the mark on the verdict's
  first line, the figure under it, the marks of a row of names), `WhatToDo`
  (the remedies of the catalog keys a reading gathers, each in its
  reading's words), `Fold` (a heading with its count of readings and the
  marks of its rows, opened in place and kept open across a turn of the
  screen) and `FirstLine`; `YearOfAge` rebuilt on them. The answer is the
  year together's verdict with the chief aspect's pebble and its places;
  what to watch is the graded obstacles, which stood under "Together";
  "Signs of the year", "The pebbles", "Building a house this year",
  "Obstacles", the year's other counts (U33) and "How it is reckoned"
  (the paragraph on the element reckoning, the grid, the kept hour and
  "Reckon again") fold. Rows before and after: every row of the year
  stands in it still, the year together's row now the card. The year
  together gathers up to seven remedies, which put the folded year near
  two screens: what to do shows three and "4 more", opened in place.
  **Checked** with `scales.py OUT s10,s20,land,land20 en,ru reckonings`,
  the walk now opening a fold, the year's other counts, the thirteen
  circles and Back: at 1.0 upright the answer and the first remedies
  stand on the first screen and the folded year on about one and a half;
  a fold opens in place without the page jumping; in the eight cases
  nothing is clipped, the card's mark stays on the verdict's first line,
  and "Белых мест 3 · чёрных мест 0" no longer leaves its 0 alone on a
  line. The birth, the match, the household, the dead and the moment wait
  for block 108.

#### <a id="u33"></a>U33 The year gathers its counts — block [107](#block-107), built 2026-12-19

- **Gap.** 1: four rows for one year.
- **Build.** By D38: "Other counts for this year" in the year, with the
  thirteen circles, the thirty starting points and the checks by age, all
  stepped with the year (the circles and the points know only the present
  one now).
- **Done when** the three open from the year and on the year shown.
- **Built** 2026-12-19, block 107 (SPEC §5.9.6–§5.9.8, §10.11): "Other
  counts for this year" a folded section of the year with the three rows
  and their counts for the year shown; the circles and the thirty starting
  points take the year (`CirclesScreen`, `ThirtyScreen`), the small
  reckonings open on it; Back from any of them returns to the year. The
  front page no longer lists them.

#### <a id="u34"></a>U34 The illness asked before it is read — block [109](#block-109)

- **Gap.** 8 and 9.
- **Build.** By D40: "Who" (the person, the living relatives with a birth
  year, someone else by a birth date), "When it began" (just now, this morning,
  a time of one's own), then "Read the illness"; nothing is named before
  it. The result takes U32's form: where it comes from, what to do, the doors to open,
  who can help, the rest folded. "Falling ill today"'s four readings join
  it as the day's part. One screen, one name, from Health and from the
  Reckonings. Under both steps: the tradition's reading is not a
  diagnosis, and for an illness that worries you see a doctor first. To
  settle in the block: the household's nurse, physician and messenger when
  the sick one is a relative, and a relative known by year alone.
- **Done when** no illness, spirit or blocked door is on the screen before
  the button, and WB's worked examples reckon as before (`IllnessTest`).
- **Built** 2026-12-19, block 109 (SPEC §10.10, §10.11): `IllnessPage`
  in `ui/Illness.kt`, the one page Health and the Reckonings open: who
  (the person, each living relative with a birth year, someone else by a
  birth date) and when (just now, this morning at 07:00, another day and
  time), then "Read the illness"; `Sick` carries what the reckoning needs
  of the one who fell ill, so a relative is read from their own year
  (a year alone as the Tibetan year that begins in it) and gender, and
  the household's helpers from their own life force. `IllnessReading`
  in U32's form: where it comes from (the element most), what to do,
  the doors to open, who can help, then "Falling ill on this date" (the
  four day readings, until now Health's first row) and the sections
  folded. The line that the reading is not a diagnosis stands under both
  steps. `IllnessTest` and `HealthTest` pass unchanged.

#### <a id="u35"></a>U35 Health on one page — block [109](#block-109)

- **Gap.** 10.
- **Build.** No tabs. A card, "Treatment today": the day's medical works
  in a sentence with their reason, and "Find a day for a treatment", which
  opens the election (§10.8) at the medical works; "Your body today": the
  place to leave alone (the la), the life force and body of the date, the
  mansion, the seven-red year where it holds; "When something happens":
  someone fell ill; "To read": the humours, the seasons and the elements'
  illnesses behind one row, grey as before (D14's dot).
- **Done when** it stands on one screen at scale 1.0 and everything of the
  five tabs is reached from it.
- **Built** 2026-12-19, block 109 (SPEC §10.10): `HealthScreen` without
  `SegmentTabs`; "Treatment today" an `AnswerCard` whose sentence names
  the works with their voices, its sheet the works one by one, and "Find
  a day for a treatment" opening the election at medical treatment from
  the shown day (Back returns to Health, `electionBack` in
  `ZanshinApp`); "Your body today" the la and the old You tab; "When
  something happens" the illness page; "To read" one grey row opening
  the old Medicine tab on a page of Health's own. Every row of the five
  tabs is reached: Today's "Falling ill today" in the illness page as
  "Falling ill on this date", the la here, Illness behind "Someone fell
  ill", Treatment in the card, Medicine behind "To read".

#### Where the code is

Under `app/src/main/kotlin/zanshin/app/` unless said otherwise, as of
2026-12-17. The prototype is gone and its values were typed in by hand:
each block is built from this text, with nothing to recover.

- **U30.** `ui/ReckoningsScreen.kt`: `ReckoningsScreen` (which reckoning is
  open), `ReckoningList` (the list to replace); `Reckoning` and
  `Reckonings.built` in `Reckonings.kt`, held by `ReckoningsTest`; the menu
  and the year's balloon in `ui/ZanshinApp.kt`; new icons in `ui/Icons.kt`.
- **D43.** `hourOfReckoning` in `ui/YearOfAge.kt`, called three times from
  `ui/ReckoningsScreen.kt` (the list, the household, the year). A kept hour
  needs a place of its own, by person and year, beside the people in
  `Settings.kt`; the household takes the same one.
- **U31.** `NoPerson` in `ui/ReckoningsScreen.kt`, `PersonDialog` in
  `ui/PeopleDialog.kt`, `RelativeDialog` in `ui/RelativesDialog.kt` (private
  to that file, to be opened at a relation), `Relatives.kt`, stored by
  `Settings.kt` (`RelativesTest`, `PeopleTest`: what is stored today must
  still be read).
- **U32.** The "Together" rows and `gatheredRemedies` (`ui/YearOfAge.kt`),
  used by `ui/Birth.kt`, `Match.kt`, `Household.kt`, `Dead.kt`, `Moment.kt`
  and `Illness.kt`. The card and the folded section are new, shared by all;
  count each screen's rows before the first change.
- **U33.** `ui/Circles.kt`, `ui/Thirty.kt` and `ui/SmallReckonings.kt`. The
  first two already take an age, which their callers draw from
  `Reckonings.presentYear()`.
- **U34, U35.** `ui/Illness.kt`, `IllnessView` in `ui/ReckoningsScreen.kt`
  and the tabs of `ui/HealthScreen.kt`; `IllnessTest` and `HealthTest` in
  `core/`.
- **Specification.** SPEC §5.9.1–§5.9.11 (the reckonings), §10.10 (Health)
  and §10.11 (the Reckonings) change with the blocks.

#### <a id="u30-35-looks"></a>Large text, landscape and Russian: required of every block

**Block 109 looked at all eight** (2026-12-19), with `scales.py OUT
s10,s20,land,land20 en,ru health`: Health with no one chosen and with
the test family, its "To read" page, the illness asked, Dolma chosen,
read, and its moment fold opened. At 1.0 upright Health with a person
ran a line past the screen: the three headings inside "Your body today"
and the "To read" row's second line went, and it stands on one screen
in both languages; four tied chiefs read as one name, "The illness ·
wood, fire, earth, water"; "в" before the time kept on its line. At 2.0
in landscape the page and the illness scroll and read whole.
**Block 107 looked at all eight** (2026-12-19) on the year, its folds
and the counts opened from it. **Block 106 looked at all eight**
(2026-12-19), with `scales.py OUT
s10,s20,land,land20 en,ru reckonings`: the front page in the three
states, the year, the birth and the match. At 2.0 upright "Reckon again"
broke a letter to a line and a mark stood between two lines of a verdict,
both fixed; at 2.0 in landscape the header's book line wraps to three
lines and the page stands in its left column, readable. The plan's
screens before it were seen in English, upright, at font scale 1.0 only,
so "stands on one screen" is shown for that case alone. The cards, the folded headings with their
counts and marks, and the longer names of D42 are where a line can be
clipped, wrapped badly or pushed off the screen. A block is **not done and
not merged** until every screen it changes has been opened on the emulator
in each row below and its screenshot looked at:

| | Language | Font scale | Held |
| --- | --- | --- | --- |
| 1 | English | 1.0 | upright |
| 2 | English | 2.0 | upright |
| 3 | English | 1.0 | landscape |
| 4 | English | 2.0 | landscape |
| 5 | Russian | 1.0 | upright |
| 6 | Russian | 2.0 | upright |
| 7 | Russian | 1.0 | landscape |
| 8 | Russian | 2.0 | landscape |

- **What must hold.** No text clipped, overlapping or cut short, every row
  and button reachable by scrolling; the verdict and the mark still read
  together; a section opened does not make the page jump. One screen
  without scrolling is asked of row 1 only.
- **Each state.** No one chosen, a birth date alone, the whole test
  family; the sections folded and one open.
- **The tool.** `tools/emulator/scales.py` sets the scales and landscape
  but walks Health and not the Reckonings, and in the app's present
  language: block 106 adds the Reckonings and a choice of language to it,
  and the later blocks their screens. It finds nothing by itself.
- **The Russian** is written with the block, not after it, by
  `docs/translation-style.md` and `tools/ru_check.py`.
- **The report** of each block says which of the eight were looked at and
  what was found; one not looked at is named as open.

#### The check with people

Before block 108, on blocks 106 and 107: five people who have not seen the
screens, the old build and the new in turn, each given the same five
tasks: how is your year and what would you do about it; your wife fell ill
last night; is today good for bloodletting; your mother's birth year is
missing, add it; you dreamt of a fire at dawn. Noted for each: the first
tap, whether the answer was found, and what they say it means. The plan goes on when
four of five make the right first tap on each task; five people show
where a screen fails, not by how much.

### <a id="x"></a>X1–X10. The readings' wording — planned 2026-10-11

An analysis of every reading the Tibetan page's sheets open (the build of
25ec842: 459 readings of the catalog's Tibetan families, the year sheet's
beside them). Sound in substance, weak in shape. Each reading is one
paragraph in its source's order, so the sentence the reader opened the
sheet for comes in the middle or at the end: a lunar date gives three
names before any meaning, a weekday opens with caste, colour and element,
the astrologer spirit's reading explains its mechanism twice around its
"Today". Facts the day cannot use stand in the main text at full length:
the la's seat in the body and in livestock closes all 30 lunar dates in
the same 30 words, the hearth god's sentence stands in all 12 earth-lord
days, the mansions end in "Planet: Sun. Foods: meat and honey", and the
earth lords' date tables are written out as prose, the eight classes' in
529 words, the sky dog's in 435, the nāgas' in 391. The weight is upside
down: the combination, the strongest voice, gets fourteen words of verse
tag ("Fear of illness."), the unweighed earth lords the longest texts.
Yoga readings open with the verse's headword as if it were the ruling
("Death in prison.", "Meeting a woman friend."). The ruling words vary
(good, auspicious, succeed, turn out well, virtuous; bad, avoided,
shunned, given up at once). The app's own mechanics sit inside the
source's text ("so with a birth date set the day in brief gives you no
list of good works on it", "the works below"). Prose and lists disagree
without a word of explanation (date 1 says "good for pacifying rites,
crafts, games and all white work", its Good-for list says setting out,
lawsuits, breaking ground, war not east). Editor's notes stand as text
("not identified", "the two rendered word for word", "which the print
spells 'yellow rope'"). And lists of named spirits with their brackets
cannot be scanned in a sentence, though the same words read well in a
row. Counts: 54 readings over 100 words, 9 over 200; "spring counted
from the 11th month" 23 times; the la's sentence 30 times.

**The shape** every reading takes, set as a rule once ([X1](#x1)),
carried by the catalog and the sheet ([X2](#x2)), then applied family by
family ([X3](#x3)–[X10](#x10)), the heaviest voices and the longest
texts first:

1. **The ruling first.** The paragraph says what this is today and which
   way it cuts, in one to three sentences of 20 to 60 words, and never
   repeats a list the sheet shows under it.
2. **Facts as rows.** Everything else is a labelled row in one fixed
   order, so a reader who wants the ruling stops after the paragraph and
   a reader who wants the rest finds each thing in its place.
3. **How it falls, today only.** The row gives the line that applies to
   the shown day; the full table stays in `docs/sources/`, which About
   points to.
4. **Boilerplate once.** A sentence that is the same in every reading of
   a family is a row's label or the family's note, not a sentence in
   each.
5. **One vocabulary.** The lists' words in prose too; a verse's headword
   marked as an image, never as the opening ruling.
6. **Effort by weight.** The combination's readings grow to the shape,
   the earth lords' shrink to it.

**Decisions (the owner, 2026-10-11):**

- **D6 — the omens stay.** Births, deaths, livestock, the planet's caste
  and colour, the mansion's foods: the source's content, kept, as the
  last rows of the sheet and never in the paragraph.
- **D7 — the title does not count.** SPEC §8.1's bracket rule stays:
  a word is bracketed at its first mention in each text, and the
  reading, each row and the sheet's title are each a text of their own,
  so "earth lord (ས་བདག, sa bdag)" stays in a reading whose title carries
  it. Uniform where possible: the same word is bracketed the same way
  everywhere, one English name and one Wylie per word across the catalog
  and the interface, the few words the texts themselves name two ways
  (the la weekday, *bla gza'*, which is both the birth animal's luck day
  and the element's own weekday) listed as the exceptions.

**No reading:** nothing below reads a source anew; every fact stays the
fact the catalog has, moved and reworded, so no item stands in the
Readings table. A sentence a rewrite cannot place (an editor's note, an
unidentified word) goes to its topic file in `docs/sources/`, and to the
*Left open* table if it is a question.

**Russian follows each item:** the catalog's keys are the same in both
languages (SPEC §8.2), so each family's rewrite carries its Russian,
checked against the source as the project's read-through did, and
[L3](#l3)'s read-through on the phone ([15](#block-15)) waits on all of
X, so that the owner reads the wording once. The blocks are
[42](#block-42) to [49](#block-49); [24](#block-24), [25](#block-25) and
[26](#block-26) write their new readings in the shape from the start;
[33](#block-33) and [40](#block-40) build on the sheet's new rows.

#### <a id="x1"></a>X1 The shape rule — built 2026-10-11, the examples read by the owner the same day (SPEC §8.1, §10.3)

- **Gap.** SPEC §8.1 says what a reading may not contain, a source or an
  unnamed Tibetan word, and nothing about its order, its length or its
  words; 459 readings in as many shapes.
- **Work.** SPEC §8.1 gains *The shape of a reading*, the six points
  above in full: the paragraph's content and bounds; the rows and their
  order, with these labels: *Also called* · *Strong when* · *Setting out*
  · *Rank* · *Remedy* · *Spirits that harm* · *Illness* · *Rites* · *La today* ·
  *A birth today* · *A death today* · *Livestock* · *How it falls* ·
  *Another view*, the Good-for and Avoid lists between the paragraph and
  the rows as now, the engine's workings rows (how it was counted) last;
  the vocabulary, "goes well" and "goes badly" for a work in prose,
  "Good for" and "Avoid" the lists, "Remedy:" in the imperative, "its
  image is …" for a verse's headword; nothing about the app in a
  reading, the app's rules being notes in `strings.xml`
  (`brief_outweighed_note`, `brief_avoid_all_note`) under the gloss;
  boilerplate once, as a family note (`reading.<Family>` filled with
  {0}) or a row's label. D6 and D7 above as the rule's words. SPEC §10.3
  describes the sheet in the new order. Three readings rewritten to the
  rule stand in the spec as its examples: lunar date 1, Sunday and the
  lesser black day.
- **Block.** [42](#block-42); no reading; waits on no build.
- **Written 2026-10-11:** SPEC §8.1, *The shape of a reading*, thirteen
  rules with the three examples, and the interim form for new readings
  until X2 (each row a sentence after the paragraph, opening with its
  label); AGENTS.md's bullet and the catalog's header point to it. Left
  for block 42: SPEC §10.3's sheet in the new order, with X2.
- **Built** 2026-10-11 with X2: SPEC §10.3's *The sheet* gives the new
  order; the interim form gave way to real rows. Lunar date 1 and Sunday
  stand in the catalog in the examples' shape, English and Russian, the
  facts moved and no reading added; the lesser black day followed the same
  day, with the engine's matched date ([X7](#x7), *Started*).
  The la row names the la in its value, "the la, the life-spirit (བླ,
  bla), sits in the big toe; in horses and other livestock, …", as rule 11
  asks of each row, and keeps the source's horses; the example in SPEC
  §8.1 says so. **Read and accepted by the owner 2026-10-11**, the
  lesser black day's Remedy row put in the imperative ("set dough figures
  …; or burn white butter …", the Russian in the infinitive); the points
  shown for that reading (a third, the lunar date's paragraph of 17 words under rule 2's 20,
  mended the same day: "The 1st of the month is a virtuous day, …", 23
  words, the Russian 20): the row labels are short names with no bracket, as the Lunar day
  section's are ("La today"); and [X6](#x6) names rows (*Planet*,
  *Foods*, *Avoid its start*) that X1's fourteen do not have.
- **Done when.** SPEC §10.3 says it, with X2 (done), and the owner has
  read the examples (done 2026-10-11).

#### <a id="x2"></a>X2 Rows in the catalog and on the sheet — built 2026-10-11 (SPEC §8.1, §8.2, §10.3)

- **Gap.** `Reading` holds one summary key and two lists; the sheet's
  rows (`Annotation.details`, `DetailsBlock`) are built in the UI from
  engine values and carry no text from the catalog, so every fact of a
  reading has to be a sentence of its paragraph.
- **Work.** `Reading` gains rows: `reading.<key>.<row>` in the catalog,
  `<row>` one of X1's labels' keys (`also_called`, `strong`,
  `setting_out`, `rank`, `remedy`, `spirits`, `illness`, `rites`, `la`, `birth`,
  `death`, `livestock`, `falls`, `other_view`), the label a catalog term
  of its own so that it translates; a row takes {0} as the summary does,
  for the today-line of *How it falls*. `ReadingBody` shows them after
  the lists in X1's order, the workings rows last, each row's label in
  the details block's column. `CatalogTest` holds the shape: every row
  key one of the list; the Russian has every row the English has; no
  paragraph over 60 words; no reading containing "the lists", "below",
  "the day in brief", "not identified", "word for word" or "the print";
  and D7's uniformity, one script-and-Wylie bracket per English name
  and one English name per Wylie across the catalog, the interface and
  the listing, with the listed exceptions. SPEC §8.2.
- **Block.** [42](#block-42) with X1; no reading; waits on no build.
- **Done when.** A reading with rows on the emulator in both languages
  at font scale 1.0 and 1.3, the label column holding the longest label
  in each; the tests above, which fail on the catalog as it stands and
  pass family by family as X3–X10 are built, so each item's "Done when"
  is its family removed from the test's allowance.
- **Built** 2026-10-11: `ReadingRow`, the fourteen rows in X1's order,
  each label the catalog term `ReadingRow.<NAME>` in English and Russian;
  `Reading.rows`, read from `<reading>.<row>` beside the entry's own text
  (`Reading.rowKey`: under a family's note, the entry its {0} takes) and
  filled as the summary is. `ReadingBody` shows them after the lists and
  before the workings in one label column, measured to hold the longest
  of the fourteen labels on one line in the shown language and font scale
  (at least 112 dp, at most half the sheet). `CatalogTest`: *a
  reading's rows are the shape's rows*, *the Russian has every row the
  English has*, and *readings keep the shape* (no paragraph over 60
  words, rule 8's and 9's words in English and Russian, D7's uniformity
  across the catalog, the interface and the listing, *bla gza'* the
  exception); the 旧暦 page's readings, not in this review, stay outside
  it. The allowance, by item, counted in both languages together on the
  catalog of 2026-10-11: [X3](#x3) 36, [X4](#x4) 28, [X5](#x5) 4,
  [X6](#x6) 6, [X7](#x7) 109, [X8](#x8) 15, [X9](#x9) 25, [X10](#x10)
  120; each block deletes its item's line, and a count can only fall.
  Later the same day (block 42's review) the test gained rule 2's floor,
  no paragraph under 20 words, measured as the sheet shows it (a family's
  note filled with the entry's text), and the paragraphs already under it
  joined their items' counts, the one time the counts rose: [X3](#x3) 96
  (the 30 hair dates' one-line results, both languages), [X5](#x5) 95 (the
  named combinations, four combination days, the special days and the
  festivals), [X6](#x6) 40 (16 yogas and Viṣṭi), [X8](#x8) 27, [X10](#x10)
  180 (the 30 haircuts); [X4](#x4) and [X9](#x9) have none under 20. The
  lesser black day in the shape took [X7](#x7) from 109 to 107.
  Four list wordings mended for D7 on the way, no reading touched: the
  thread-cross's and the ransom's brackets moved before "rites", the
  *hom* named fire offerings as the weekdays name it, and the Russian
  flood dikes one word (заслоны от паводков). Checked: the tests, which
  fail with every line at 0; lunar date 1 and Sunday on 11 October 2026
  (a Sunday and the 1st) on the emulator in English and Russian at font
  scale 1.0 and 1.3; the release build for raw keys.

#### <a id="x3"></a>X3 The lunar dates — built 2026-10-18

- **Gap.** Thirty readings of 60 to 90 words: the class's three names
  first, the ruling after the colon, then births, deaths, livestock,
  and the la's 30-word sentence; the empty days' remedy inside the
  ruling; "Also to avoid: flood dikes" repeating the Avoid list; the
  29th's print note.
- **Work.** Paragraph: the date and its class with the ruling ("The 1st
  of the month is a virtuous day, the day of joy (དགའ་བ, dga' ba):
  pacifying rites, crafts, games and all white work go well", 20 words at
  least), the perilous-day sentence kept in it since it
  changes the ruling. Rows: *Also called* (Nandā), *Remedy* (the empty
  and full days'), *La today* (the seat in the body and in livestock,
  with the treatment line), *A birth today*, *A death today*,
  *Livestock*; the flood dikes left to the list; the print note to
  [lunar-dates.md](sources/lunar-dates.md). The hair date and the
  washing result stay the details they are.
- **Block.** [43](#block-43); no reading; builds on [42](#block-42) and
  [50](#block-50) (the 9th hair date; dates 1, 3 and 6 once D11 is settled).
- **Done when.** The 30 readings and their Russian; dates 1, 4, 8 and
  15 on the emulator in both languages; `CatalogTest` without the
  family's allowance.
- **Built** 2026-10-18 (block 43). Each date's paragraph is its class's
  ruling, as date 1's example: joy and victorious as the five-fold verse
  words them, the excellent day "above all, seeking friends and sowing
  seed go well" (the verse's «ཁྱད་པར»), the empty and the full day "not a
  virtuous one: in general …" (its «སྤྱིར་ན»); the four perilous dates add
  "It is a perilous day, when …" and the illness sentence. Rows: *Also
  called* (the class's Sanskrit name), *Remedy* (the empty and full
  days'), *La today*, *A birth today*, *A death today*, *Livestock*, the
  H1 *Illness* row as it was. Moved out of the paragraphs: the flood
  dikes (dates 22 and 27, already in their Avoid lists), the 29th's
  lightning and hail (under fierce rites, its print note in
  [lunar-dates.md](sources/lunar-dates.md)), "not identified" (dates 3
  and 5, in the topic file's la table); the 15th's six rites (དྲུག་ལས,
  drug las) joined its Good-for list as a wording that weighs no work
  (`Activities`: "six_rites" to none). Dates 1, 3 and 6 keep their birth
  lines as built until D11. The hair dates' results are no longer
  readings: their family note "Washing the hair today: {0}." was shown
  nowhere, the result being the lunar date sheet's *Washing the hair*
  detail, so the results are `HairDate.<n>` texts read by
  `Texts.hairDate` and their 60 short paragraphs left the count.

#### <a id="x4"></a>X4 The weekdays and the goddesses' days — built 2026-10-18

- **Gap.** A weekday's 100 words open with the planet's caste, colour
  and element and end with births and deaths; the one prohibition that
  rules the day ("hold no funeral on it: it is the door of heaven")
  stands sixth. A trigram's day packs the spirits and their brackets,
  the illness and the rites into one sentence each.
- **Work.** Weekday: paragraph the planet, setting out, the planet's own
  prohibition with its reason, and the closing verse's days of no
  virtuous work; rows *Strong when*, the planet's line as *Also called*
  ("the la weekday (བླ་གཟའ, bla gza') of kings; royal caste; peaceful;
  pale red; fire"), *A birth today*, *A death today*. Goddess's day:
  paragraph the goddess and what an illness that comes on it is traced
  to; rows *Spirits that harm*, *Illness*, *Rites*.
- **Block.** [43](#block-43) with X3; builds on [42](#block-42) and
  [50](#block-50) (Tuesday's saddling).
- **Done when.** The 7 and the 8 with their Russian; Sunday and the
  fire trigram's day on the emulator in both languages; `CatalogTest`
  without the family's allowance.
- **Built** 2026-10-18 (block 43). Weekdays as Sunday's example: "<the
  planet>'s day", setting out, the planet's own "even when strong"
  prohibition with its reason (none for Mars, whose «གྲི་མི་འདུལ» is not
  settled), and on Tuesday and Saturday the closing verse's days without
  virtuous work; Tuesday's name Auspicious moved into *Also called* with
  caste, colour and element; what goes well when the planet is strong
  (Wednesday's increasing rites, Friday's rites of power, Saturday's
  killing) closes *Strong when*; Thursday's funeral feast stands in *A
  death today*. Wednesday's "some forbid burial" and Friday's "some
  forbid fire offerings" left the readings, as views the verse gives as
  some people's (rules 6 and 9; [weekdays.md](sources/weekdays.md)). The
  goddesses' days: "The day of the <element> trigram is the day of
  <goddess>, … of the eight goddesses counted through the month", and
  what an illness is traced to; rows *Spirits that harm*, *Illness*,
  *Rites*. The sky trigram's honorific «ཆབ་གཏོར» is named as the water
  torma (ཆུ་གཏོར, chu gtor), D7's one name per Wylie
  ([lunar-day-signs.md](sources/lunar-day-signs.md)). `CatalogTest`'s
  allowance is empty: every reading holds the shape.
- **Checked** (X3 and X4). `:core:test` and `:app:testDebugUnitTest`; on
  the emulator in English and Russian, Kyoto: 14 October 2026 (the 4th),
  18 October (the 8th, a Sunday), 26 October (the 15th, the six rites in
  its Good-for list), 10 November (the 1st) and 24 October (the fire
  trigram's day), each sheet read to its last row. No store shot shows
  these sheets; no release build (no enum key changed).

#### <a id="x5"></a>X5 The combination and the special days — built 2026-10-16

- **Gap.** The strongest voice has the thinnest text: the 28 named
  combinations are verse tags of 10 to 20 words ("Fear of illness.",
  "Understand it as pounding: … heads are broken"), the element pairs
  close with "Of the ten, it is among the three that sustain (གསོ་ཐུབ, gso
  thub), which come after the three good" nine times over, the paired
  and the avoid-entirely combinations each describe the other in a
  sentence that cannot be followed, the burning date's reading is the
  table of all seven weekdays' dates, and the Vajra Treatise's days
  repeat their preamble five times.
- **Work.** Named combination: the paragraph says what the day brings
  and which way it cuts, the tag's image marked as an image where it is
  one. Element pair: the rank as a row ("*Rank* · one of the three
  good"). Special days: the cross-reference between the paired and the
  avoid-entirely combinations said once, plainly, in each; the demon
  days' seven works as a row. Burning date: the paragraph the ruling,
  *How it falls* today's pair ("Sunday and the 12th") and *Remedy* its
  own. Vajra Treatise: the preamble as the family note. The five special
  dates and the eleven festivals checked for the shape, their length
  already right.
- **Block.** [44](#block-44); no reading; builds on [42](#block-42).
- **Done when.** The 28, 10, 15, 5 and 11 and the burning date with
  their Russian; the combination sheet on a day where the parts agree
  and one where they disagree, on the emulator in both languages;
  `CatalogTest` without the families' allowance.
- **Built** (2026-10-16). *Named combinations*: each opens on its
  ruling, "A lucky combination: wealth is found", and grows from its
  verse (pp. 331–332, combinations.md) to 25–45 words, an image marked
  as one ("its image is the pestle that pounds, the demon's son");
  phrases whose meaning the verse does not give stay in the topic file;
  the lord of death's "enemies and thieves" rested on Yigdzin-1's «རྐུན»,
  which the scan reads «ཀུན», and is gone. The combination is not named
  in its own paragraph: the title carries it, and "growth" in a bracket
  would name both *'phel ba* and the fire pair's *'phel 'gyur*.
  *Element pairs*: the verse's close (p. 333), that the pair makes every
  work good or bad over the weekday and the mansion, is the family's
  note; the grade is a *Rank* row; the works the lists give are gone
  from the paragraph. *Special days*: WB p. 337's "the planet's and the
  mansion's own results are the main thing" is the note; the paired
  combination and the day to avoid entirely each say once that on every
  weekday but Thursday the other falls with it; the demon days' seven
  names are an *Also called* row; the accomplishment combination's
  nectar name and the day to avoid entirely's burning name are rows.
  *Vajra Treatise*: the note says it is that text's reckoning; the main
  table's reading of the kind comes first, then its own line where it
  has one (approach and accomplishment, an ill omen), its rows the main
  table's. *Burning date*: the ruling, *Remedy* and *How it falls* with
  the shown day's pair ("today Saturday and the 7th", `Texts.burningDate`;
  `Weekday.<DAY>.inText` for the Russian «суббота»), the seven weekdays'
  table left to burning-dates.md. *Observances*: Rabten's front matter
  (special for any wholesome action with the full and new moon and the
  eclipse days, the eight precepts, the tantra's feast offerings on the
  10th and 25th, Sojong); the 10th's line naming its prayer is gone,
  as readings name no source (U7). *Festivals* (festivals.md): WB's month heading
  (vol. 1, p. 176), the great occasions (དུས་ཆེན, dus chen) the almanac
  writes at the head of their month, is the note, WB added as a source;
  Rabten's Dharma festivals say that every action on them is strongly
  multiplied, as his calendar does of them; Henning's three (Kālacakra,
  the birth, the entry into the womb) give their date. X5's allowance
  line is deleted; the Russian catalog header no longer lists the
  retired *Another view*.
- **Checked.** `:core:test`, `:app:testDebugUnitTest`; every paragraph
  20–60 words as the sheet shows it, the note filled, in both languages;
  on the emulator in English and Russian, the combination sheet on
  2026-10-16 (movement and earth–earth, agreeing) and 2026-10-17 (pestle
  and earth–earth, disagreeing), the special days' sheets on 2026-10-17
  (day of union and the burning date, Saturday and the 7th), 2026-10-19
  (day of growth and the Vajra Treatise's demon day) and 2026-10-22 (day
  of union and the day to avoid entirely). No store shot shows these
  sheets.

#### <a id="x6"></a>X6 The yogas, the karaṇa and the mansions — built 2026-10-17

- **Gap.** A yoga opens with its verse's headword as the ruling ("Death
  in prison.", "Middling: leprosy breaks out.") and ends with the hours
  to avoid at its start in a sentence; a mansion's paragraph lists the
  verse's works the lists repeat, then its nature, planet and foods, and
  three mansions carry a note on the list of classes.
- **Work.** Yoga: the ruling first ("Avoid it for its whole length: …"),
  the headword as "its image is death in prison" after; the avoided
  start as a row (*Avoid its start* · "the first three chutsö (ཆུ་ཚོད, chu
  tshod), 1 h 12 min"). Mansion: the paragraph its nature and what it
  suits; rows *Planet*, *Foods*, and the class note as *Another view*;
  the family's note on verse and lists kept as the one place that
  explains the two lists. The karaṇa's one reading checked.
- **Block.** [45](#block-45); no reading; builds on [42](#block-42).
- **Done when.** The 27, 28 and 1 with their Russian; Parigha and Hasta
  on the emulator in both languages; `CatalogTest` without the
  families' allowance.
- **Built** (2026-10-17). *Yogas*: each opens on its tone, "A lucky
  yoga: …", "A mixed yoga: …", the three of the avoidance verse's whole
  length "An unlucky yoga, avoided for its whole length: …", and grows
  from the long reading (yogas.md, *The readings in the shape*) to 20–40
  words, a headword that is an image marked as one ("its image is death
  in prison", rdo rje's "thunderbolt of the sky"); the six avoided at
  their start have it as an *Avoid its start* row ("the first nine
  chutsö (ཆུ་ཚོད, chu tshod), 3 h 36 min"). Sel ba's "naming, harmony and
  glory" left the reading: in the long reading they stand in the lines
  that close on «ངན» (question 159); las bzang's «སྨོན་འཇུག» is aspiration
  and engagement, no longer setting out. *Mansions*: no family note; the
  paragraph is the mansion's place among WB's seven classes with
  Henning's nature and kind of work ("Hasta is one of the four unstable
  and changing mansions, light and swift in nature: trade, love, the
  fine arts and the like go well"), WB's class alone for Śatabhiṣaj,
  Uttarabhādrapadā and Revatī (no other view, SPEC §8.1 rule 6; Henning's
  lines in mansions.md), Bharaṇī with Henning's line alone; *Planet* and
  *Foods* rows. How the lists are joined, which the note told in the app's
  words, is the sheet's note under the gloss (`tib_mansion_lists_note`,
  a new `Annotation.note`). *Karaṇa*: Viṣṭi's ruling, with its common
  remedy (karanas.md) as a *Remedy* row; the halves' figures wait on
  question 145. *Electional*: the family note and its four texts, which
  no sheet showed and which said the app does not count the rising sign
  (untrue since E4), are gone; the lists keep a key with no text, as the
  karaṇas' lists-only readings do. `ReadingRow` gains AVOID_START, PLANET
  and FOODS (SPEC §8.1 rule 3, §10.3); X6's allowance line is deleted.
- **Checked.** `:core:test`, `:app:testDebugUnitTest`; on the emulator in
  English and Russian, Viṣṭi and Śūla on 2026-10-22, Vyāghāta and Revatī
  on 2026-10-26, Parigha on 2026-10-31, Hasta and Vaidhṛti on
  2026-11-07, the rows in their place and the label column holding
  "Avoid its start" and «Избегать начала». No store shot shows these
  sheets.

#### <a id="x7"></a>X7 The earth lords, Rāhu and the month's entries — built 2026-10-18

- **Gap.** The longest texts of the page, unweighed: 98 earth-lord
  readings of up to 529 words, each a calendar in prose ("in spring the
  8th, 7th and 4th of the three months in turn, in summer the 7th, 7th
  and 26th …"), "spring counted from the 11th month" 23 times, the
  hearth god's sentence in all 12 animal days; Rāhu's hourly course in
  two readings; the great black day's table before its ruling; the
  black month's 263 words; the eclipses' arithmetic inside the reading.
- **Work.** Paragraph: the earth lord and its ruling on the shown day
  ("Avoid works for the dead, a bride, consecration, feasts and funeral
  rites, and above all sending wealth out of the house"). Rows: *How it
  falls* with today's line only ("the 8th, 18th and 28th of the spring
  months; today the 8th of the first month of spring"), which needs the
  engine to hand each course the date and season it matched
  (`EarthLordCourse`, `MonthEntries`; most readings take {0} already);
  *Remedy*; no *Another view* (the other courses are not shown since
  2026-10-11, SPEC §5.13); the
  tables to [earth-lords.md](sources/earth-lords.md); the animal days'
  hearth god and Serdzö Serpo as one row; Rāhu's hourly course once, in
  the family note; the eclipses' limits as a row. The great black day,
  the black month, Kikang's, the sage's and the pig's days and the comet
  the same.
- **Block.** [46](#block-46); no reading; builds on [42](#block-42) and [50](#block-50) (the horse day's witness).
  Block 50 put the horse day's witness, which O8 lengthened past the
  paragraph's 60 words, into its *A death today* row
  (`reading.EarthLord.HORSE.death`); the other eleven animal days still
  carry their witness in the paragraph and move to the same row here.
- **Started** 2026-10-11 (block 42's review): the lesser black day, SPEC
  §8.1's third example, stands in the shape in English and Russian, its
  ruling paragraph, *Remedy* and *How it falls* (its *Another view* row
  and the other view's reading `.other` removed the same day with every
  earth lord's other view, SPEC §5.13). The engine names the line: `CourseDay.date`, the date that fell,
  and `EarthLordCourses.fall`, a `CourseFall` (the season-month, the date,
  the season's three dates in turn), which `Reading.today` carries into
  the rows' {0}, written from the catalog's `CourseFall.*` and
  `DateOrdinal.*`; the other courses that give a date to each
  season-month can take it as they are brought to the shape.
  `CourseFallTest`: each season, the winter's 4th, 18th and 16th, no
  other view's 9th, 19th or 29th, the reading's rows, and
  2000–2049 day by day (a skipped date has no course, a doubled one the
  same line on both days). Allowance 109 → 107, then 92 with the other views' texts
  removed. Checked on the emulator on
  28 October 2026 (the 18th of Hor month 9, the course's) and 29 October
  (the 19th, the other view's) in English and Russian at font scale 1.0
  and 1.3, and in the release build for raw keys.
- **Done when.** The 98, 61 and the month's entries with their Russian;
  no reading over 60 words; the lesser black day (done), the eight classes and
  the sky door on the emulator in both languages, each *How it falls*
  row naming the shown day's line; `EarthLordCoursesTest` unchanged;
  `CatalogTest` without the families' allowance.
- **Built** (2026-10-18). *The engine names every line*: `EarthLordCourses.fall`
  gives each course a `Fall`, the line of its table that holds the shown
  day, in four forms (SPEC §8.2): `CourseFall`, the season's three dates
  (the lesser black day's, Piling Parma's, Pungpo Zortok's, Halkyi
  Nakpo's, Namjor's, Zadün's and Barkyi's, the nyen's moving); `MonthFall`,
  the month's own dates, one ("…, which is today"), several, ranges ("the
  10th, 17th to 22nd and 24th to 30th") or all but a few ("every date of
  the last month of winter but the 27th"); `AnimalFall`, the day animals
  of the month or the season (Zinpung, the sky dog, the black day); and
  `EveryMonthFall`, the sky doors'. Each carries the hour, time of day or
  way the source gives for its month (`CourseAt.*`), and `CourseDay`
  carries the date's animal. `Reading.today` gave way to `Reading.falls`:
  the *How it falls* row needs no catalog entry, and a course doing two
  things on a date (the nyen moving and turning back) has a line for each,
  under what it does. The great black day, Rāhu among the earth lords
  (`Texts.rahuSeason`, which the page now calls) and Rāhu's course by
  month take the same lines; the black months' lines are rows of their
  third's or year's key (`Reading.alsoRows`), the eclipses', the seasonal
  signs' and the comet's the rule that marks them. Only the planets' and
  ogres' times name no line: their paragraph names Viṣṭi's dates.
  *Readings*: every course's paragraph is its ruling for the day, 20–60
  words as the sheet shows it in both languages, every day with several
  entries included (the classes' times reworded to fit three at once);
  the remedies are *Remedy* rows in the imperative, each sky door's its
  own (`alsoRows`); births, deaths and illnesses are rows; the tables, the
  hours and directions of the eight classes, the nāgas' deeds, the ransom
  ways, the other courses and "some say" are left to
  earth-lord-courses.md, which lists them. The twelve animal days: the
  paragraph where the earth lord sits and whom it harms, then *Remedy*,
  *Spirits that harm* (Serdzö Serpo and the hearth god, one row as the
  item asked) and *A death today* (the witness, as the horse day's since
  block 50); the family note says the reckoning is for the dead, without
  the app's "the lists". The great black day: the event inside the
  ruling, "the mute one bursts" dropped (SPEC §8.1, rule 7;
  great-black-day.md). Rāhu: the course through the day once, as a new
  row, *Through the day* (`ReadingRow.THROUGH_DAY`, SPEC §8.1 rule 3), of
  Rāhu's family note, which the general course now shares
  (`reading.RahuGeneral` deleted); in the note itself, as the item put
  it, the 70-word course would have broken the 60-word paragraph. The
  detailed course's paragraph names only works its lists do not. Rāhu's
  course by month and among the earth lords: the month in the line, the
  paragraph the form or the ruling (`reading.RahuSeason.<0–10>` deleted).
  The eclipses' limits, the seasonal signs' mean-sun points and the
  comet's count are *How it falls* rows; the eclipses' "weighs nothing in
  the day's verdict" left the reading (rule 8). Named one way, as D7
  asks: the black sky dog, the ogre for *srin po*, the rabjung, the
  Collected Dhāraṇīs as *gzungs bsdus*, and in Russian «демон» and «белое
  подношение дыма»; that settled one break each of X4's and X9's counts
  (24 → 23, 22 → 21). X7's allowance line is deleted.
- **Checked.** `:core:test` (`CourseFallTest`: every course but the black
  months and Viṣṭi's classes names its line on every month, date, day
  animal and year, the day always on it; each form in English and
  Russian; the nyen's two lines; the rows of the animal days, the black
  months, the sky door, Rāhu and the great black day;
  `EarthLordCoursesTest` unchanged), `:app:testDebugUnitTest`; every
  rendered X7 sheet 20–60 words in both languages. On the emulator in
  English and Russian, the earth lords' sheet on 2026-10-30 (the eight
  classes turning back, Pukton, the nāgas, the general sky door, the black
  day) with the great black day, and on 2026-11-12 (Halkyi Nakpo at the
  hare hour, the eight classes striking "every date … but the 27th", the
  nyen's two lines, the sky door, the sky dog), Rāhu's *Through the day*
  and the dog day's earth lord. No store shot shows these sheets.

#### <a id="x8"></a>X8 Your day — built 2026-10-18

- **Gap.** "One of your six personal mansions, by the animal of your
  birth year" opens all six; two readings end in the app's mechanics
  ("so with a birth date set the day in brief gives you no list of good
  works on it"); the hundred feet's 229 words explain the wheel before
  the day's result; the kinship note describes the app's screens.
- **Work.** The family sentence as the family note; the app's
  mechanics left to `brief_avoid_all_note`; the hundred feet's paragraph
  the day's result, the wheel and the six places as rows; the own days'
  and the kinship's app sentences out. The personal days, the own days,
  the personal mansions, the kinship, the hundred feet, the spear and
  the great spear.
- **Block.** [47](#block-47); no reading; builds on [42](#block-42).
- **Done when.** The 29 with their Russian; Your day on the enemy
  weekday and on a hundred-feet day on the emulator in both languages;
  `CatalogTest` without the families' allowance.
- **Built** (2026-10-18). Every reading opens on the shown day ("Today is
  your …", "Today the moon is in your …") and says which way it cuts in
  rule 6's words, 20–60 words as the sheet shows it in both languages.
  *Personal days*: Rabten's 15-word sentences grown from WB vol. 2,
  p. 330, whose la, life-force and slayer weekdays (*bla*, *srog*, *gshed
  gza'*) are Rabten's luck, life and anti days cell for cell
  (personal-mansions.md): the la weekday's activities at its strong time,
  the life-force weekday virtuous, the slayer weekday avoided, and
  forceful rites quick when one's slayer weekday is strong and an
  enemy's la weekday weak; WB is now each one's `also` source. *Personal
  mansions*: the family sentence is the note (`reading.PersonalMansion`,
  "It is one of the six personal mansions of your birth year's animal");
  the la, power and slayer mansions' births are *A birth today* rows,
  worded for the child whose own mansion it is; "the Sakya manual calls
  it" left the reading (U7); the death mansion bracketed *'chi ba'i skar
  ma* as the brief's note brackets it (D7). *Own days*: each weekday named
  with its bracket (*skyes*, *rang*, *ma*, *grogs*, *bu*, *dgra gza'*), "those
  listed here" and the brief's mechanics out (left to
  `brief_avoid_all_note`), the own weekday's other names an *Also called*
  row; the birth mansion's "which the app does not make" became the
  sheet's note `tib_birth_mansion_note`. *Kinship*: the 118-word note,
  which described the app's screens, became the pebble sheets' note
  `pebble_note` (strings.xml) and a family note of eight words ("The
  other aspects read as the vitality does"); best, second and worst are
  *Rank* rows. *Hundred feet*: the day's result first, the note naming the
  malefics and benefics, the wheel as the note's *How it falls* row (the
  rule that marks it, as X7's eclipses), the six places' results on the
  sheet's holder rows ("Mars: epidemics and grave illness",
  `Holder.<NAME>.struck`); the benefics' result says "one or two", as the
  engine counts it. *Spear and great spear*: the note gives the ruling and
  the day's omens, then each body's line for a bride
  (`reading.Spear.<BODY>`, `reading.GreatSpear.<BODY>`, joined by
  `Texts.spear`); *Setting out* and *A birth today* rows. No side, tone or
  list changed. X8's allowance line is deleted.
- **Checked.** `:core:test` and `:app:testDebugUnitTest`; at most three
  bodies make a spear on any day of 1950–2100 (all four malefics would be
  63 words, three at most 56). On the emulator, English and Russian, the
  test person (1976-06-01): 18 Oct 2026 (Your weekday: luck day and mother
  weekday; hundred feet, aims fail; spear of Venus), 5 Nov (anti day and
  enemy weekday; slayer mansion), 7 Nov (hundred feet with Conception
  struck by Mars), 14 Nov (spear of Mercury and Venus), 1 Nov (birth
  mansion with its note; great spear of Saturn), 12 Nov (power mansion),
  and the Health screen's vitality pebbles with `pebble_note`. No store
  shot shows these sheets.
- **Release build** (2026-10-18), signed with the debug key: no INTERNET
  permission; it showed the hundred feet's holders raw
  ("HundredFeet$Holder.ADHANA", and the new ".struck" after it). R8 drops
  the InnerClasses attribute, so a nested enum's `simpleName` is
  `Outer$Inner`; `glossKey` now takes the name after the last `$`, which
  mends the eleven nested enums (the holders, the month entries' rise,
  parts, times and seasonal signs, the rough times, the sun's terms, the
  eclipses' bodies and ends), raw in every release since they were built.
  Checked on the emulator: the hundred feet, spear and Your day sheets and
  the whole Tibetan page on 18 October and 14 November 2026 and 15 January
  2027, English and Russian, without a raw key.

#### <a id="x9"></a>X9 The hours panel — built 2026-10-18

- **Gap.** The sky dog of the hour is 435 words, its twelve places and
  what each forbids; the earth lords of the hour 221; the astrologer
  spirit's five texts in both its day's and its hour's reading; the
  earth king's other way a reading of its own (removed 2026-10-11); the combination period's
  thirteen readings already in shape.
- **Work.** The sky dog: the paragraph this hour's place and its ruling,
  the twelve places a row each or the table in
  [earth-lords.md](sources/earth-lords.md); the earth lords of the hour
  the same; the five texts once, in the day's reading, the hour's
  pointing to it in a sentence; the black hour, the rough times, the own
  year's hour, the hidden earth lords and the nectar periods to the
  shape.
- **Block.** [48](#block-48); no reading; builds on [42](#block-42).
- **Done when.** The panel's readings with their Russian; an hour with
  the sky dog, the black hour and a nectar period on the emulator in
  both languages; `CatalogTest` without the families' allowance.
- **Built** (2026-10-18). Every reading of the panel is 20–60 words as
  the sheet shows it, in both languages, and opens on what it is in the
  shown hour and which way it cuts; rule 6's words throughout (the
  combination periods "to be avoided" and "to be accomplished", "all keep
  away from it", "thrive"; the hours' works "go well" for "auspicious",
  "succeed", "turns out"). *How it falls* rows are the shown hour's line,
  built by a new `HourFall` (rule 4): the earth lords and the hidden lord
  on the hour's own place, the astrologer spirit and the earth king on
  theirs ("in the hare hour, on the place of the snake, the upper south"),
  the sky dog's head and tail, the date's two black hours, the rough
  time's four with this one and its clock time, the own year's hour, and
  the nectar periods' rule with the weekday's clock hours. The earth
  lords' 195 words: who sits on the place, what goes badly, whom they
  take offence at; Yudzö Ngönmo's form an *Also called* row, the two
  remedies one *Remedy* row. The astrologer spirit's 151: on the luck of
  the hour's three animals, its offence; the triads' table left to
  earth-lord-courses.md and the five texts to the day's reading, which the
  hour's *Remedy* points to. The earth king's 117: on the four-slayer
  three animals on, what harming it does; the mouse hour's example left to
  the topic file, the empowerment and the feast offering a *Remedy* row
  (*tshogs* named as the special days name it, D7). The hidden lords'
  106: the hour's lord named with its bracket in the note, which no longer
  lists all twelve; the general remedies a row of the family. The sky
  dog's 407: lying round the places, the head's and the tail's works,
  above all a bride, its offence; the thread-cross a *Remedy* row; the
  other ten parts and the old reckoning to earth-lord-courses.md, as a
  table with the etext's Tibetan. The black hour's 103: what it is and
  that fierce work strikes home, the swastika a *Remedy* row. The nectar
  periods' 96: what this clock hour is, the rule the line, "the works
  below" and the clock gone. The rough time's clock and the hour's reach
  over the day's other factors left the readings for two notes,
  `hours_rough_note` and `hours_over_day_note` (rule 8). *phyed yol* named
  one way, "past the half", in the sheep and the ox hours (D7). X9's
  allowance line is deleted; X3 and X4 keep theirs.
- **Checked.** `:core:test` (`HourFallTest`: each line in English and
  Russian, the remedies as rows, the five texts only in the day's
  astrologer spirit) and `:app:testDebugUnitTest`. On the emulator in
  English and Russian, Kyoto, 18 October 2026 (a bird date, a Sunday), the
  test person (1976-06-01): the horse hour with the black hour, the noon
  rough time, the hour against the day's animal sign, what the hour is
  for, the earth lords, the astrologer spirit, the earth king, the hidden
  lord Jilam and the sky dog; the bird hour's nectar period and sunset;
  the dragon hour as the own year's. The release build, signed with the
  debug key: no INTERNET permission, the same sheets word for word as the
  debug build in both languages, no raw key. No store shot shows these
  sheets.

#### <a id="x10"></a>X10 The rest — built 2026-10-16 (the year sheet went with Y1)

- **Gap.** The astrologer spirit's day reading (190 words) explains its
  count before and after its "Today"; the date's mewa gives the table's
  rule before the day's number (the twelve links' 175-word rule went with
  T2.27, block 24, 2026-10-15, each link now in the shape). The year
  sheet was brought to the shape by [Y1](#y1) (block 57, 2026-10-16).
- **Work.** The astrologer spirit and the mewa to the shape,
  the count as *How it falls*, uniform where possible with the hours'
  and the day's readings. The festivals and
  the special dates were checked in X5.
- **Block.** [49](#block-49); no reading; builds on [42](#block-42). It
  was to come last, as the lightest; the owner had it built on
  2026-10-16 with Y1, ahead of 43–48.
- **Built** (2026-10-16). The astrologer spirit's 161-word reading is a
  45-word paragraph (where it dwells today, works towards it go badly,
  whom it takes offence at) with *Also called* (Sewa Lakhyen) and
  *Remedy* (the torma and the five texts) as rows; the day's mewa count
  from a wood-mouse day is left to earth-lords.md, the direction and the
  square stay in the sheet's diagrams. The date's mewa reading drops
  "the works below" and the month's count (almanac-page.md). The thirty
  haircut results stay short, as the page's rows show them, under two
  notes, a good date's and one to avoid (`reading.Haircut.GOOD`,
  `.AVOID`), which open on the result and whether the cut goes well or
  badly. The links were in the shape since block 24. X10's allowance
  line is deleted; X3–X9 keep theirs.
- **Checked.** `:core:test`, `:app:testDebugUnitTest`; on the emulator,
  2026-10-16 (the 6th, "A lawsuit"), the haircut, astrologer spirit and
  date's mewa sheets in English and Russian; the store shots retaken
  and compared with the committed ones, none changed (shot 3 shows none
  of these sheets); the listing's line on the readings read against the
  sheets, now naming the remedy too.
- **Done when.** The readings with their Russian; the astrologer spirit's
  row and the link's on the emulator in both languages;
  `CatalogTest` with no allowance left; store shot 3 retaken in both
  languages, since it shows a reading opened; the listing's "every
  reading explained" line read against a sheet.

### <a id="x11-18"></a>X11–X18. The readings for a beginner — planned and built 2026-12-16

The owner, 2026-12-16: the texts are a direct translation in which "a lot
of repeating fragments" bloat the notes and "short translated fragments"
do not explain enough; good for a specialist, "both brief and vague for
the beginner". X1–X10 gave every reading one shape, the ruling first and
the facts as rows. They moved and reworded the facts and added none, so
the shape is right and the words in it are still the verse's.

**What was found** (the English catalog of 3.8: 6,052 entries and 148,600
words of readings, counted whole; the main families of the two day pages
read, the others and the reckonings by sample, with the sheet's code and
a store shot; the app itself was not walked, since the emulator was in
use).

1. **Nothing says what a thing is.** A sheet opens on "A mixed yoga", "An
   unlucky karaṇa", "one of the four unstable and changing mansions", and
   neither the sheet nor any note says what a yoga, a karaṇa or a lunar
   mansion is. The rites and spirits are named and never explained: the
   thread-cross in 182 readings, the ransom in 153, the torma in 105,
   burnt and smoke offerings in 35, the nāgas in 206, the gyalpo in 146,
   the tsen in 126, the mamo and the theurang in 48 each. Of 1,174 Remedy
   rows 427 name such a rite, so the row that says what to do cannot be
   acted on.
2. **Fragments without a meaning.** "Repeated nine or seven times" (a
   death on Sunday), "it is the door of heaven", "bind the wealth
   pledge", "Its nature is linked with enemies" (all 27 mansions),
   "screen the day with a butcher's skull with a makara riding on it",
   "Rāhu moves like a messenger turning its head; today it is in its
   eye", "the fourth station before the handle … it settles every guest".
   317 entries are four words or fewer. Many are names and foods and
   need no more; the dates' "bad" and "good" under *A death today* do not
   say for whom.
3. **Images in place of a ruling.** The 28 combinations and the 27 yogas
   answer "what does this mean today" with a string of nouns ("Life,
   lustre and splendour grow, and glory, riches and merit blaze"). The
   combination is the strongest voice of the day.
4. **The same words every few days.** Share of a family's words that
   stand in a run of six or more words found in at least three of its
   entries, brackets taken out:

   | Family | Repeated | What repeats |
   | --- | --- | --- |
   | Lunar dates | 88% | five classes' paragraphs written six times each; the la's rule 30 times (836 of the family's 3,798 words) |
   | 28 lodges | 87% | seven classes' sentence |
   | Grave entered | 83% | one paragraph with the aspect changed |
   | Starting points' cuts | 78% | |
   | Mansions | 71% | seven classes' sentence |
   | Birth aspects | 64% | five results written for each aspect |
   | Abroad | 53% | |
   | The bride's going | 46% | 4,600 words, the largest by count |
   | Thirty starting points | 35% | 4,200 words |

   Within one sheet the same bracket returns in the paragraph and in each
   row; brackets are 12,700 words, 9% of all readings.
5. **The app's own rule is the hardest text.** `brief_note_tibetan`, which
   explains the day's tone, is 164 words in one paragraph;
   `illness_note` 203, `moment_note` 195, `small_note` 170.
6. **The 旧暦 page is nearer the mark.** The 六曜 read plainly ("Act early:
   the morning is lucky, the afternoon unlucky") and are the model for
   the rest. The twelve stations and the 28 lodges are not: "One of the
   four gentle lodges (和善宿) of the 宿曜経" explains nothing, though the
   pool holds what each class is for (sources/kyureki.md, §59), and it
   names its source, against SPEC §8.1.

**The form.** Each text has one of three jobs, and says it once:

- **What it means today:** the paragraph, readable with no other
  knowledge. First the verdict and what it touches in life, then what to
  do or leave, then the image if it helps. The 六曜's tone.
- **What this is:** a card per term, opened from the sheet's gloss line or
  from the word in a text ("What is a yoga?"). Two to four sentences,
  written once in the catalog (`about.<TERM>`), never repeated in a
  reading.
- **What the almanac adds:** the rows. A row is a whole phrase that says
  who or what it is about.

**Samples** (for the owner's judgement; every fact is in the pool):

| Stands | Would read |
| --- | --- |
| The 4th of the month is an empty day (སྟོང་པ, stong pa), not a virtuous one: in general, any work goes badly on it. | An empty day (སྟོང་པ, stong pa): whatever work is done on it goes badly. Leave what can wait for another day; for what cannot, there is the remedy below. |
| *La today:* the la, the life-spirit (བླ, bla), sits in the waist; in horses and other livestock, in the hock (སྲེ་ལོང, sre long); no bloodletting, moxibustion or other treatment there | *La today:* in the waist: no bloodletting, moxibustion or other treatment there. In livestock, the hock (སྲེ་ལོང, sre long). (*la* opens its card) |
| An unlucky yoga, avoided for its whole length: its image is death in prison. Dealings with māras, fear of enemies, stolen glory, illness and unforeseen ruin come under it. | An unlucky yoga: start nothing while it lasts. Enemies, illness, the loss of a good name and sudden ruin are feared under it, and dealings with māras. Its image is death in prison. |
| One of the four gentle lodges (和善宿) of the 宿曜経. | A gentle lodge (和善宿), one of four: a day for learning, for asking and for setting out, from the first lesson in an art to a talk of marriage or a visit to someone of rank. |

#### Owner decisions

Taken by the owner on 2026-12-16:

- **D32** The reader is "a beginner or intermediate practitioner. The
  professional astrologer won't even read the explanation - he knows what
  he needs from the title."
- **D33** "One line always": a line under the title on every sheet, no
  card on a tap.
- **D34** Yes: a bracket once to a sheet.
- **D35** Yes: the omens folded, nothing removed.
- **D36** The two day pages first; the owner reads them, and "if it will be
  good, we will do the rest alike".

As they were put:

- **D32 The reader.** On 2026-10-16 the readings were set for a ngakpa;
  this request sets them for a beginner. *Recommended:* the paragraph
  and the cards for a beginner, the rows and remedies as full as now for
  the practitioner. *Or* everything for the beginner, the rites reduced.
- **D33 The card opens on a tap.** *Recommended:* on a tap, by the rule
  that nothing repeats which does not change with the day. *Or* one line
  always under the title.
- **D34 One bracket per sheet.** D7 brackets a word in every text of a
  sheet. *Recommended:* the catalog stays as D7 has it, and the sheet
  leaves out a bracket it has already shown above. *Or* D7 as it is.
- **D35 The omens folded.** D6 keeps births, deaths, livestock, caste and
  foods as last rows. *Recommended:* kept in full under one line, "More
  from the almanac", closed until tapped. *Or* open as now.
- **D36 How far.** *Recommended:* the two day pages first (23,100 words,
  X11–X16), then the reckonings (125,400 words, X17) once those have been
  read on the phone. *Or* everything in one run.

#### <a id="x11"></a>X11 The measure and the rule — S — built 2026-12-16

- **Built.** `tools/text_audit.py` (a family's repeated share, its
  paragraphs over 60 words and its rows under five, its most repeated runs,
  beside a git revision), SPEC §8.1's reader and rules 1, 2, 3, 5 and 11,
  and `CatalogTest`'s ceiling for the families of the two day pages.

- **Work.** `tools/text_audit.py`: the repeated share per family as above,
  the entries of four words or fewer, terms used without a card, notes
  over 60 words. SPEC §8.1 takes the form above, with D32–D35; its rule 2
  now forbids the paragraph to name works the lists hold, and will let it
  name what they have in common. `CatalogTest` gets a repetition ceiling
  per family that may only fall, as X2's allowance did.
- **Block.** [99](#block-99); no reading; D32–D35.

#### <a id="x12"></a>X12 The cards — M — built 2026-12-16 as one line (D33)

- **Built.** 25 families' lines (`about.*`) under the title, once to a
  sheet, and 34 rites and spirits (`word.*`) explained in "Words on this
  sheet" at its foot, in both languages; their senses from the dictionaries
  ([tmz:box424](sources/corpus/tmz/tmz.md#tmz-box424), the claim
  *rites-and-spirits-in-one-line*). The families whose readings say what
  they are have none (SPEC §8.1, rule 5). The person's terms (vitality,
  destiny, luck, the progressed sign) belong to the reckonings, X17.

- **Work.** About forty: the day's factors (combination, element pair,
  weekday's planet, mansion, lunar date and its five classes, karaṇa,
  yoga, Rāhu, special day, date's animal, trigram, mewa, twelve links,
  combination period); the person (la, vitality, body, destiny, luck,
  pebble, progressed sign); the rites (thread-cross, ransom, torma, zor,
  burnt and smoke offering, summoning the fortune, screening); the
  spirits (nāga, tsen, gyalpo, mamo, theurang, nyen, demon, earth lord,
  sri); the 旧暦's stations, lodges, stars and bands. The calendar's own
  terms rest on sources already used (Janson, the 暦林問答集); the rites
  and spirits wait on the readings below. Each card has its `Source`.
- **Block.** [100](#block-100); the rites' and spirits' cards wait on
  readings A and B, the others on none.

#### <a id="x13"></a>X13 Written once — M — built 2026-12-16

- **Built.** Class texts for the dates (5), the mansions (7) and the lodges
  (8), and Rāhu's spring dates one text with the part of the body it stands
  in, an entry adding only its own (`Reading.then`, `alsoRows`); the
  illness of the dates written for its round of eight; one bracket to a
  sheet (`SheetText`), the omens folded (`Reading.folds`). The lunar dates
  went from 3,261 words to about 1,400 with their classes and illnesses, the
  lodges from 322 to 192. What the measure still counts in the dates (38%)
  and the mansions (34%) is rows of one form, the la's two seats, of which a
  sheet shows one; the 25% set below was for paragraphs and is met by them.

- **Work.** The lunar dates, mansions, lodges and Rāhu's months composed
  from a class text and the day's own part, so that a class is written
  and translated once; the la's rule short, its meaning on the card; D34
  and D35 in the sheet. No fact dropped.
- **Done when.** Each of these families is under 25% on X11's measure.
- **Block.** [101](#block-101); no reading.

#### <a id="x14"></a>X14 The strongest voices in plain words — M — built 2026-12-16

- **Built.** The 28 combinations, ten pairs, 27 yogas, seven weekdays, the
  mansions, the special days of weekday and mansion, the trigrams and the
  combination periods, from the Tibetan in the pool. The twelve links got
  their line and keep their text, already plain.

- **Work.** The 28 combinations, the ten element pairs, the 27 yogas, the
  weekdays, the mansions, the special days, the combination periods and
  the twelve links: verdict, what it touches, what to do or leave, one
  image at most. The wording goes back to the Tibetan in the pool, not
  to the present English.
- **Block.** [102](#block-102); readings C and D for the rows they name.

#### <a id="x15"></a>X15 Fragments and notes — M — built 2026-12-16 for the day pages

- **Built.** The weekdays' and the dates' rows as whole phrases, Henning's
  bare keywords dropped to [mansions.md](sources/mansions.md), and eleven
  notes cut: the day's rule from 164 words to 71, the hours', the
  combination's, the special days', the mansion's lists', the choice of a
  day's. `illness_note`, `moment_note` and `small_note` go with X17.

- **Work.** Every row of finding 2 made a whole phrase, or taken to its
  topic file where the source itself does not explain it (rule 7). The
  day's rule in three sentences, the order of strength as a list under
  it; every note over 60 words cut the same way.
- **Block.** [103](#block-103); readings A, C and D.

#### <a id="x16"></a>X16 The 旧暦 page — S — built 2026-12-16

- **Built.** The stations, the lodges by their class, the stars, the
  relation of the stars, the selected days and the markers; no source named.

- **Work.** The twelve stations, the lodges, the stars, the seasonal
  markers and the selected days in the 六曜's manner; source names out of
  the lodges' readings.
- **Block.** [104](#block-104); no reading: the pool holds §22 and §59.

#### <a id="x17"></a>X17 The reckonings — L — built 2026-12-16

- **Built.** The owner read the day pages and asked for the reckonings the
  same way (D36). The sentence each family carried in every entry stands
  once under the title; 36 words of the reckonings (the aspects of a birth
  year, the rites, the spirits) have their line at the foot of the sheet,
  from the dictionaries ([tmz:box425](sources/corpus/tmz/tmz.md#tmz-box425)).
  Readings crossed from two values are composed from the two. The
  families' text fell from 112,400 words to 88,600, the worst share of
  repeated words from 87 % to 19 %. "Vitality" and "life force", "power"
  and "destiny" were two names for one aspect each, and are one; "cuts
  inward" is "overcomes" wherever a reader would meet it unexplained. The
  eleven notes of the screens, up to 204 words, are 27 to 47.
- **Left as the source leaves them.** Names and images whose sense no
  dictionary and no passage of the pool settles stand as plainly as they
  can be said: the *rnga zor*, *mdun bsdebs* and *gru khyer* years, the
  market wood of one bride, the beer's mouth, the dagger-mouth, the foot
  pebble, the corpse's load and the bone sent into the ground of the
  burning, the red hill and the water tips among the reasons of a death.

- **Work.** By repeated words, most first: the bride's going, the thirty
  starting points, the signs of the moment, the year's and the month's
  earth lords, the birth, the match, the illness, the dead. Repeated
  paragraphs composed as in X13, each section opened by its card.
- **Block.** [105](#block-105), split by section when D36 is settled.

#### <a id="x18"></a>X18 The check — S, after each block

- **Work.** Two people who do not know the calendar read ten sheets and
  say what each tells them to do; a sheet that one of them cannot answer
  for is rewritten. The Russian goes with each block
  (translation-style.md); both languages on the emulator; listing, store
  shots and website by release.md.
- **Block.** Part of each of [100](#block-100)–[105](#block-105).

#### Readings needed

Four, each small. All four were answered on 2026-12-16 from what the pool
and the dictionaries hold, with no new reading: A and B by
[tmz:box424](sources/corpus/tmz/tmz.md#tmz-box424), C in
[weekdays.md](sources/weekdays.md) (a death that "repeats" counts the
deaths that follow; the doors are the reasons of the two bans), D in
[mansions.md](sources/mansions.md) (Henning's keywords, not the White
Beryl's: dropped). How a day is screened with a skull and its rider stays
open ([q1815](sources/questions/q1815.md), parked). As they were put:

| | What must be settled | What the answer changes |
| --- | --- | --- |
| A | What each rite is and what a person does in it: thread-cross, ransom, torma, zor, burnt and smoke offering, summoning the fortune, binding the wealth pledge; and how a day is "screened" with a skull and a rider (made, painted or pictured) | eight cards; the 427 Remedy rows that name a rite |
| B | What each class of spirits is, where it lives and what offends it: nāga, tsen, gyalpo, mamo, theurang, nyen, demon (the sri are read: sources/sri.md) | seven cards; *Spirits that harm* and *Illness* rows |
| C | What "repeated" counts in the weekdays' deaths (WB vol. 2, from p. 308), and why Sunday is the door of heaven and Monday the nāgas' | the seven weekdays' *A death today*, two paragraphs |
| D | What Henning's "linked with" (enemies, pollution, repetition, the traveller) means for a mansion, and whether WB has it | one sentence in all 27 mansions: explained or dropped |


## Election

### E. The best day for a work

The user picks a work and a span; the app lists the days the weighing
makes good for it, best first, each with the factor that decides it, and
the hours within them. E1–E6 are built (2026-10-09): the design, the
order of the good days and what in it is sourced are SPEC §5.14, the
screen §10.8. Each day is weighed exactly as its page weighs it (§5.12),
so every voice built later (T2.13, T2.20–T2.23) reaches the election by
itself. The 旧暦 page has its own, unranked (E5, SPEC §7.6).

#### The person's days and the hour against the day

What WB says on whether a person's own days or an hour outweigh the day
(asked by the owner 2026-10-08; [personal-mansions.md](sources/personal-mansions.md),
*Works on one's own days*; [weighing.md](sources/weighing.md)):

- **A person's bad days are absolute.** On the enemy weekday of one's
  element "every work is to be avoided" (*las kun spang*); on the death
  mansion, the *gshed skar* (p. 330), "anything is bad" (p. 338). The
  line before them: where weekday, date and mansion are good, "something
  else can arise: from white bronze and good iron fly hot, burning
  sparks"; by its place, a good day can still go wrong for one person
  (the verse does not draw the link).
- **A person's good days only name works.** The birth and own weekday are
  good for contests, trade, pleading a case, races; the birth mansion for
  offerings, giving, a new house. Nothing says one lifts a bad day.
- **WB ranks a person's days against nothing**, neither the combination
  nor any single factor (open question 14). Tshul khrims rgyal mtshan's
  gloss, that they lead as the *dmigs bsal* over the general ("over a
  treatise's general rule the particular is strong"), is not WB's and is
  not built.
- **The hour:** only the combination period is placed above the day: the
  powers of all the factors are complete in it, "held highest of all"
  (p. 376). KP's rule 2, the hour above the *nyi ma*, sets the hour
  against the weakest of the seven only, not the day. D1 keeps both out
  of the day's place.

So a person's bad day takes the day away from that person (E6, D3); a
person's good day and a good hour add nothing to a day's place.

#### <a id="e1"></a>E1 The engine — built 2026-10-09 (SPEC §5.14)

`Election`, `ElectionSpan` and `ElectionDay` in `core/.../texts/Election.kt`;
`ActivityNote.decider` names the voice that decided each work, and
`DaySummary.combinationTone` the combination's tone where it decides the
day. `ElectionTest` holds the sides against `sideOf` on 2000–2049 for all
137 works and the order of the good days, and keeps October 2026 ranked
for haircuts, weddings and setting out. The witness, the tibetastromed.ru
election of October 2026, read again on 2026-10-09: haircuts 7 of 7,
weddings 11 of 12, setting out 11 of 14, each difference a WB reading
([tibetastromed.md](sources/tibetastromed.md), *The election, October
2026*). The CLI prints one (`--elect WORK [date] --months N --all`).

#### <a id="e2"></a>E2 The screen — built 2026-10-09 (SPEC §10.8)

"Choose a day" in the menu, "Choose a day for it" in a work's balloon in
the brief, and a reading's wordings opening their works; the families or
a search; the three spans; a grid per Tibetan month (`WorkGrid`, which
the haircut sheet now uses too) and the best days, each opening its
workings and its day page.

#### <a id="e3"></a>E3 The hours of the chosen days — built 2026-10-09 (SPEC §5.14)

The combination periods good for the work and those to avoid it, once
per Tibetan month (`Election.hours`), and on each good day its nectar
periods where their reading names the work. Hours do not move a day's
place (D1).

#### <a id="e4"></a>E4 The works' own rising signs — built 2026-10-09 (SPEC §5.10, §5.13, §5.14, §10.3)

- **Gap.** WB's chapter 34 gives most works their rising signs (naming,
  clothes, the new home, the hearth, shows, sewing, storehouses,
  banners …: [white-beryl-ch34.md](sources/white-beryl-ch34.md),
  *Inventory*), and KP's boxes carry them; [kp-activities.md](sources/kp-activities.md)
  lists them as not calculated. Since the combination period was built
  the app has the sign rising in each hour, so they are calculable.
- **Work.** Read each work's rising signs on the scans (I1KG12907, img.
  386–436), KP's boxes as witness, into white-beryl-ch34.md; build them as
  the work's own hours, which stand above the sign's general reading for
  that work as its particular case (WB p. 376: «དམིགས་བསལ་བྱུང་ན་དེ་ཉིད་གཙོ»).
  E3 and the hours panel show them.
- **Done when.** A vector from the text; SPEC §5.13. The same lists'
  twelve links (not calculated) and *sme ba* (calculated, §5.11, but
  given no rank by the texts) stay out.
- **Built 2026-10-09.** All the
  chapter's lists read on the scans (white-beryl-ch34.md, *Rising
  signs*: 55 works; Yigdzin-1 as witness, KP's boxes not read box by box);
  `WhiteBerylWorks.SIGNS` into `Factors.signs`; `Texts.WORKS_SIGN` (the
  works of each sign) and `Texts.period` (the period's reading without
  what the works' own hours decide the other way); the hours panel's
  row "The works' own hours"; `WorksSignTest`; SPEC §5.10, §5.13, §10.3.
  E3's hours (`Election.hours`) take the work's own signs first, then
  `Texts.period`; `ElectionTest` checks journeys against p. 393.

#### <a id="e5"></a>E5 The 旧暦 page — built 2026-10-09 (SPEC §7.6, §10.8)

- **Gap.** No source ranks one kind of 暦注 above another (SPEC §7.5,
  [kyureki.md](sources/kyureki.md)); the page lists both sides unweighed,
  only the lower band's own rules setting some aside.
- **Work.** The same screen on the 旧暦 page: the days on which some
  annotation names the work good and none, after the lower band's rules,
  names it to avoid, and the disputed days apart, in date order, with no
  "best" and a sentence that the almanac gives no order. The Qing
  協紀辨方書's six grades (kyureki.md) stay out: nothing ties them to the
  Japanese almanac.
- **Built 2026-10-09.** `KyurekiElection`, `KyurekiSpan` and
  `KyurekiElectionDay` in `core/.../texts/KyurekiElection.kt`, reading each
  day's `DaySummary` of the 旧暦 page; an annotation naming everything names
  the work. The election screen takes the calendar shown, and the 旧暦
  page's breakdown and readings open it. `KyurekiElectionTest`: October
  2026's weddings as the vector, 2020–2039 against each day's breakdown,
  the 三箇の悪日 for 1 June 1976. The CLI prints one
  (`--elect WORK [date] --kyureki`). Checked on the emulator in English and
  Russian.

#### Owner decisions — settled 2026-10-08

- **D1 An hour against the day: no.** KP rule 5 holds the combination
  period above everything, so by the letter a day to avoid becomes good
  in an hour whose sign names the work good. But every day of a month
  has every sign (E3), so offering such days would offer every day the
  combination's verdict forbids. The owner decided: the day's place is
  the day's weighing, and the hours say when within it; a day to avoid
  is not offered, not even "only at these hours".
- **D2 The 旧暦 election: yes.** E5 goes ahead, unranked, as the page
  itself is.

#### The election's order

E1, E2 and E3 built together (2026-10-09); E4 after its reading, the
same day; E5, on E2's screen, the same day. Each is done when its code has tests, SPEC has it (§5.14,
§10.8), it is checked on the emulator in English and Russian, and the
release build is checked before the tag (R8: the picker names works
through the catalog by their enum's class name). The store listing and
the website name the election only once it is released.

#### <a id="e6"></a>E6 The days WB avoids every work on, for you — built 2026-10-09 (SPEC §5.12, §5.14, §10.3, §10.8)

- **Gap.** "For you" lists the person's days with their dots and weighs
  none (T2.3), so the enemy weekday and the death mansion read as one
  unlucky row among others, though WB avoids every work on them (p. 338;
  *The person's days and the hour against the day*, above). The death
  mansion is already among the six personal mansions; the enemy weekday
  by element is T2.19's (built 2026-10-08, `OwnDay.ENEMY_WEEKDAY`).
- **D3 — settled 2026-10-08: it needs a birth date and follows WB.** With
  no birth date set, nothing changes: the day's tone and lists are the
  weighing's (§5.12), the same for every reader. With a birth date set,
  on the person's enemy weekday and death mansion WB's words hold for
  that person: every work is to be avoided (p. 338).
- **Work.** On those days, with a birth date: "For you" says so in WB's
  words, naming the day (enemy weekday of one's element, death mansion);
  the In brief row says "every work to avoid, for you" beside the day's
  tone; the brief shows no good list, which has no power for the person
  (as outweighed voices are not shown, §5.12), and its avoid list stays;
  the election (E1–E2) does not offer the day for any work and says why
  on tap. The combination period is not placed against a person's days
  by any text, so "By the hour" stays as it is (the good list hidden and
  the hours kept: both agreed by the owner, 2026-10-08). SPEC §5.12
  states the exception: the person's days stay unweighed except these
  two, which WB makes absolute.
- **Done when.** A vector of such days for the test birth date
  (1976-06-01); `DaySummaryTest` unchanged with no birth date; the reading
  cites p. 338; SPEC §5.12, §10.3, §5.14; Russian. The "For you" and brief
  half needs no election; the election half ships with E1–E2.
- **Built, the "For you" half (2026-10-09).** `DaySummary.avoidAll` holds
  the enemy weekday and the slayer mansion (the death mansion) as entries;
  `good` is empty on them, `sideOf` and the activities stay the weighing's,
  so the Almanac's haircut row and the hours do not change. The In brief
  row says "every work to avoid, for you" and gives only the avoid count;
  the sheet names the day under the tone and quotes p. 338 in "For you";
  both readings cite p. 338 (EN, RU). Vector: October 2026 for 1 June 1976
  = Thursdays 1, 8, 15, 22, 29 and Pūrvaphalgunī on the 9th (gre in
  Henning's list too).
- **Built, the election half (2026-10-09).** With a birth date set the
  election does not offer those days for any work (`ElectionDay.offered`);
  the grid draws them as a red ring and a tap says "every work to avoid,
  for you", naming the day; their side stays the weighing's. Vector: the
  same six October days (`ElectionTest`).

## Health

Health gets a screen of its own, opened from the menu, since it may draw
on Tibetan medicine (*gso ba rig pa*) beside WB (the owner, 2026-10-11).
It is the first of several screens that lengthen the menu (Reckonings,
R1, and the people's relatives, P1, follow), so its block also makes the
menu's groups collapsible (H3).

- **Sources.** The owner trusts Dr. Nida Chenagtsang's teaching strongly
  (2026-10-11), and his works are the guide to the sources, not the
  source (the owner, 2026-10-11): they are identified from a catalogue
  when the block starts (titles, editions, his name as the books print it
  in Tibetan), never from memory, and read for the classical texts they
  rest on and cite (the *rgyud bzhi* and its commentaries, the
  calendar-and-medicine texts). Those texts are read on their scans, as
  WB is (sources/PLAN.md), and the app's readings and `Source`s are
  theirs: public domain, so the app's texts stay free of any licence
  (SPEC §8.1). Where a text he names cannot be found or read, the gap is
  written into the sources file, not filled from his wording. Where he
  and WB differ on one point, both go into the sources file and the owner
  decides.
- **Asking him.** If the reading goes deep and a question stays open, the
  owner may write to Dr. Chenagtsang personally to ask for help (he is
  open to such requests, the owner, 2026-10-11): such questions are
  collected in the sources file, each with what was read and where it
  stops, ready for that letter. Nothing is sent without the owner.
- **The grey dot** (the owner, 2026-10-11): what a source gives and WB
  does not reckon, no works or no weight, is shown on its tab with a
  grey dot: it has some influence, and WB's weighing does not count it.

### <a id="h1"></a>H1. The health screen — built 2026-10-15 (SPEC §5.8, §8.3, §10.3, §10.5, §10.10)

The Health screen from the menu and from Your day, on the shown day, in
four tabs: Today (falling ill today, by the date's round of eight with
the perilous days, the weekday, the link and the goddess of the day; the
la's place by the date and its course within the day), You (the day's
mansion as a quarter of the life force's element, the grave mansions,
the la's element, the vitality and body moved from Your day, the year
of age on the seven-red), Treatment (the medical works as the person's
day page gives them) and Medicine (the Four Tantras' humours and
seasons with the grey dot), and a line that the readings are the
tradition's, not medical advice. The illness lines are Illness rows of
the date's, weekday's and link's readings, so the day page's sheets
show them too. What WB has and what the readings found is in
[sources/health.md](sources/health.md) (RD7–RD10, RD12).

- **Settled from the text.** The enemy and grave mansions are not
  absolute as the enemy weekday is (E6): p. 338 names the weekday only,
  and neither mansion has a reading for the living's day (RD10); the
  enemy quarter is shown with no dot, the grave mansions as reckoned for
  the dead. The tables' 21 among earth's four is Abhijit (vol. 1,
  p. 232), so earth's fourth and three grave mansions fall on no day.
- **Checked.** `HealthTest` (the five tables of pp. 345–346 cell by
  cell, the la's element, the round of eight, the test birth date
  1976-06-01, life force earth, la fire, over 15–24 October 2026: child
  mansions Anurādhā to Śravaṇa, friend Dhaniṣṭhā to Pūrvabhādrapadā);
  `CatalogTest` with the new families held to the shape, no allowance
  (H1), X4's allowance down to 24 with the dremo named one way;
  `TranslationsTest`. On the emulator in English and Russian
  (15 October 2026: Anurādhā a child mansion, the 5th's illness and the
  hollow of the knee, the enemy weekday's day with no good work under
  Treatment; 18 October, the 8th, a perilous day; 15 June 2027 with a
  person born 1977-06-01, the seven-red and Citrā an own mansion).
- **Left.** The six moxa dates and the syllables of Dr. Chenagtsang's
  tables, which are not WB's (RD8, RD9); the la pulse, read at the pulse
  and not by date; which Tibetan months the Four Tantras' seasons are,
  which no source read gives, so the Medicine tab names no season as
  today's; WB's illness reckoning (H2).
- **D14, decided 2026-10-15** (RD8, RD9, open questions 58 and 84,
  [sources/health.md](sources/health.md), *KL's tables in WB* and *The
  classical texts he cites*): the la's place by date follows WB's Phugpa
  list (p. 303) alone. Dr. Chenagtsang's course differs on four dates
  (the 4th the knee, WB the waist; the 10th the shoulder blade, WB the
  top of the shoulder; the 15th the crown and whole body, WB the shoulder
  blade; the 29th the instep, WB the shin). His course cites no source:
  it is the Tsuglag Rigje column of Deumar's *Precious Garland*, thirty
  of thirty dates, with the crown and sole of Mipham's *Treatise on
  Passion* on the 15th and 30th. The Four Tantras, which he cites for
  the humours, conduct by season and the la channel, give no course by
  date. The owner's word: had the difference come from the Four
  Tantras it would be followed; since it does not, WB counts higher.

### <a id="h2"></a>H2. The illness reckoning — planned 2026-10-11, built 2026-10-26 (SPEC §5.9.8, §10.10, §10.11)

- **Gap.** WB's illness reckoning (*nad rtsis*, vol. 1, ch. 25,
  pp. 417–452, img. 427–462): its fifteen starting points, and the
  elements' illnesses, where each enters the body and its signs
  (pp. 438–439). A pebble reckoning for the sick, unread.
- **Work.** Read it on the scans with R1's inventory; build its pebbles
  with R's, on a tab of the Health screen, listed in the Reckonings
  section too; Dr. Chenagtsang's works read beside it.
- **Block.** [32](#block-32); reads [RD12](sources/readings/rd12.md), [RD8](sources/readings/rd8.md) beside; waits on
  [26](#block-26) (the screen) and [28](#block-28) (R1's pebbles).
- **Done when.** Vectors where Dorje or WB give a worked example;
  `CatalogTest`; SPEC; both languages.
- **H2a The elements' illnesses — built 2026-10-22** (block 32, SPEC
  §10.10): pp. 435 and 438–439, read on the scan (RD12, RD22): each
  element's humour, outer field, organ, door and signs of entry, the
  ground its sick avoid, and the signs of its time of onset as an
  Illness row, five rows on the Health screen's Medicine tab with the
  grey dot; family `ElementIllness` (item H2), English and Russian.
  Checked: `CatalogTest`, `:app:testDebugUnitTest`, the emulator in
  English and Russian (the section, the wood and iron sheets). No
  release build: no enum key added. Not built, and why: the board of the
  fifteen starting points counts from "the sky-year's earth" (གནམ་ལོའི་ས),
  which ch. 25 does not define, and pp. 421–452 are read in outline only;
  the illness identified by five pebbles waits on open questions 226–228
  (the fifth pebble's trigram, the notes' seven, the shares) and has no
  worked example; the time of onset's element on open question 48.

- **H2b–H2g The illness reckoning — built 2026-10-26** (block 32,
  SPEC §5.9.8, §10.10, §10.11): the Health screen's fifth tab, Illness,
  and the same view in the Reckonings, for an illness that came on at a
  time set on a clock (the present time to begin with) on the shown day;
  `IllnessReckoning`, core `tibetan/Illness.kt`. H2b, the moment of
  falling ill: its trigram (illness, spirits and house, what it repays,
  its ransom and the rite of fleeing; pp. 427–428, 443–448), the day
  animal (pp. 428–429), the mewa (pp. 431–433), the planet of the
  weekday (p. 447), and the kind of spirit by the birth mewa against the
  moment's (pp. 433–435). H2c, the five pebbles (pp. 435–436): the life
  force of the year, month, day and hour of falling ill and the element
  most among their trigrams; the element most opens its H2a illness, and
  seventeen splits of two elements open their own. H2d, the sixteen
  fought pebbles of the nineteen (pp. 445–447). H2e, the progressed
  sign's reach, the power by the sky year's pair (thirty readings) and
  the ransom of the birth year (pp. 426–431). H2f, the nurse, physician
  and messenger (p. 445) and the hearth-keeper's stage at the hour of
  asking (pp. 440–442). H2g, the board of the fifteen starting points:
  sixty pebbles, the four plank-trees and their verdicts, the spirit by
  the body's black, the pebble door (pp. 417–425). Families
  `IllnessTrigram`, `IllnessTrigramCause`, `IllnessTrigramRansom`,
  `IllnessFlee`, `IllnessDay`, `IllnessMewa`, `IllnessSpirit`,
  `IllnessPlanet`, `IllnessSplit`, `IllnessPebble`, `IllnessReach`,
  `IllnessYear`, `IllnessRansom`, `IllnessStage`, `IllnessHelper`,
  `IllnessPoint`, `IllnessDoor`, `IllnessTree`, `IllnessBlack` (item
  H2), English and Russian, written from the corpus passages; words
  printed doubtful or not identified are left out of them.
- **Stated choices** (SPEC §5.9.8, for the owner to overrule): the
  trigram and mewa of falling ill are the moment's, as R2o finds them;
  the year's trigram for the fifth pebble by the month's triads on the
  year's animal (question 390), the month's the one its first date
  begins with; four pebbles only where the four trigrams give no single
  most element; the sky year is the year of falling ill (question 361);
  the twelve stages are the chosen person's power at the present hour;
  on the board, "the reckoned's element" is the power (as D21), "the
  sky-year's earth" the sky year's place (the *Moonbeams*' heads count
  from the sky year's thirteenth and fifth), "down" forward through the
  sixty (point 1 counted backward would land on the birth year every
  time), the count inclusive (D19), the son a speckled pebble, point 9
  from the mother's hare, and the five verdicts graded all white, mostly
  white, even, mostly black, all black.
- **Checked.** `IllnessTest`: WB's worked example of the twelve stages
  (p. 442: a wood rat woman at sunrise on decline); a day worked by hand
  (15 October 2026, 06:45: the four times' signs, the trigrams li, kham,
  li, khon, the pebbles fire, water, fire, wood, fire); the sixteen
  pebbles and the board for a fire dragon born 1976 in 2026 (points 1,
  2 and 10, the door); the spirit's kind, the helpers, the progressed
  sign. `CatalogTest` (no allowance), `:app:testDebugUnitTest`
  (`ReckoningsTest` with the new entry), `kb.py check`. On the emulator in
  English and Russian (26 October 2026, a man born 1976-06-01): every row
  of the tab, the sheets of the trigram, the spirit's kind, the illness
  by five pebbles, a fought pebble, the hearth-keeper, a point, a
  plank-tree, the spirit by the body's black and a blocked door; the
  Reckonings' row and view; the clock, 04:14 falling in the 14th, the
  Tibetan day before. No release build: the new enums are top-level,
  kept by `-keepnames enum zanshin.core.**`.
- **Left out, and why.** The nine classes of the fifteen (question 229;
  built with R5, block 60, 2026-10-31, but for the differences of
  question 428);
  the masters' reckonings read off the board (pp. 423–425: the golden
  bridges, the turquoise juniper, the wish-tree, the houses of glory and
  misfortune, the death- and life-eye, the boundary), whose rules name
  rows and pairs the text does not fix; the verdict on death (p. 445),
  whose conditions name no time or count; the pillow-guard (question
  359); the rites for the aspects in decline and in enemy rise
  (pp. 444, 448–449), which no pebble says are met; the mansion of
  falling ill (p. 447), its mansions' names read by machine only; the
  time of onset's element (question 48).

### <a id="h3"></a>H3. The menu's groups collapsible — built 2026-10-15 (SPEC §10.5)

Each group's label is a header row with a turning chevron that opens and
closes its rows; every group closed on a fresh install, each keeping its
own last state in the preferences; About & sources outside the groups.
Checked on the emulator: a fresh install opens the menu with the three
groups closed and About & sources shown; the Calendar group opened stays
open after the app is stopped and started, the other two closed; both
languages; `TranslationsTest`. Each header is a button with its state
("open", "closed") for screen readers; that TalkBack speaks it was not
heard on the emulator, where injected taps and keys did not move
TalkBack's focus into the drawer. Store shot 5 (the menu) opens the
groups it shows (`tools/emulator/store_shots.py`).

## People

### <a id="p1"></a>P1. Relatives of a saved person — planned 2026-10-11, built 2026-10-15 (SPEC §10.5)

- **Gap.** Several of WB's readings need other people's dates: the natal
  trigram the mother's year, the spouses' and the dead's obstacles their
  signs (T4, left), the bride's departure both partners' years (P3), the
  marriage and the dead's reckonings (R). People (SPEC §10.5) holds up to
  ten unrelated persons, each a name, a birth date and a gender.
- **Work.** For each saved person, the relatives the reckonings ask for
  (the owner, 2026-10-11): mother and father, spouse, and the dead whose
  obstacles WB reckons (parents, ancestors), each one of the saved people
  or added for this person alone, with what the readings need, settled
  from P2's, P3's and R's reading (a birth year at least, a birth date and
  gender where asked, the year of death for the dead). Stored on the
  device only; the `people` preference grows a relatives field, an older
  line reading as none. Whether relatives count toward the ten is the
  owner's choice.
- **Block.** [27](#block-27); reads [RD13](sources/readings/rd13.md), [RD14](sources/readings/rd14.md), [RD15](sources/readings/rd15.md), [RD16](sources/readings/rd16.md) for what each
  asks of the relatives; waits on no build. [29](#block-29) (P2),
  [30](#block-30) (P3) and [31](#block-31) (R2…) wait on it.
- **Done when.** A test of the stored format, older lines included; the
  dialogs checked on the emulator in both languages; SPEC §10.5.
- **What the readings ask of the relatives** (RD13–RD16, gathered for the
  build): the **mother**'s birth year and whether she is living (the
  natal trigram, WB vol. 1 p. 261; the secret obstacle, p. 390; the births
  on the trigrams, pp. 286–288); the **father**'s birth year, and his
  year of death (the father's luck pebble, for a son; the progressed sign
  on another's year, p. 388; the tomb obstacle, p. 390); **both
  parents**' birth years and clans (the nine-multiples of birth luck,
  pp. 412–413); a **spouse**'s birth year and gender, and for the
  marriage reckonings the whole birth (the shared trigram, p. 390; the
  departure, ch. 23, which also asks the bride's mother's marriage year
  and the year the groom's father set up house); **the dead**: the year
  of death for the tomb obstacle, the birth with its hour and the death
  with its hour for the reckoning for the dead (ch. 29, notes p. 509);
  **the household**: each member's birth year, gender, order of birth
  and station (the household's pebbles, trigrams and mewa, pp. 385–387,
  396–400, 407–409, and the reckoning for the dead's living rows).
- **Decided by the owner** (2026-10-15): each of the ten saved people is
  a user of the app and holds their own tree of relatives, which does not
  count toward the ten; every field the readings ask for is kept but the
  clan, since only some families have one.
- **Built 2026-10-15** (block 27, SPEC §10.5): `Relatives` in the app, a
  tree on each `Person` (mother, father, spouse, child, sibling, of the
  person or of any relative, and non-kin members of the household under
  the person), each with a name, a gender, a birth and a death as a year,
  a day or a day and hour, and the household; the `relatives` preference
  beside `people`; the person's dialog's Relatives row, the tree dialog
  and the relative's dialog. The two marriage years of ch. 23 are not
  asked yet: P3 adds them with the departure, the format taking new
  fields at the end of a line. Order of birth and station are not asked:
  P2 is to read them from the dates and the relations. No reading uses the relatives yet, so the
  README and the store listing name them with P2, when the first does.
  Checked: `RelativesTest` (11 tests: every field's round trip person by
  person, older lists, malformed lines and lost branches, the walk, the
  branch deleted, the relations open, the labels in English and Russian
  order, a day before the new year in the year before, a person removed);
  the emulator in English and Russian (a mother with her years, her
  father under her, a household member, the save, a restart, the mother
  deleted with her father; a day and hour from the pickers); the release
  build (a tree entered, read back after a restart, no raw keys). Found
  and fixed in the build: the keyboard came back over the person's
  dialog when the relatives closed, covering Save.

### <a id="p2"></a>P2. The natal trigram and the spouses' and the dead's obstacles — planned 2026-10-11, built 2026-10-15 (SPEC §5.9.1)

- **Gap.** Left by T4 (block 13) for want of other people's signs
  ([year-of-life.md](sources/year-of-life.md)): the natal trigram (*skyes
  spar*), the mother's trigram in the year of the birth (Dorje p. 108,
  from the *Moonbeams* f. 12a; WB's ch. 22, vol. 1, pp. 259–350, unread),
  with the secret obstacle (*gsang keg*) and the natal trigram's readings;
  the spouses' shared trigram and their obstacles (*bza' shug*); the
  ancestors' tombs and the parents' and ancestors' deaths (*dur keg*);
  the household readings (p. 408) and pebbles (pp. 385–387).
- **Work.** Read ch. 22's natal trigram and ch. 24's passages on the
  scans; build each in the year of age (R1's section), from P1's
  relatives.
- **Block.** [29](#block-29); reads [RD13](sources/readings/rd13.md), [RD14](sources/readings/rd14.md); waits on [27](#block-27)
  (P1) and [28](#block-28) (R1).
- **Done when.** Vectors from Dorje's charts where they give them;
  `CatalogTest`; SPEC §5.9.1; both languages.
- **Built 2026-10-15** (block 29, SPEC §5.9.1): `Kin.kt` in the core
  (`Kin`, `KinReckoning`, `KinObstacle`) and `Reckonings.kin` from the
  person's tree. The natal trigram, a row among the year's signs reading
  WB's births on the eight trigrams (pp. 286–288), or a note asking for the
  mother's birth year; the obstacles with a relative, among the year's: the
  progressed sign on the wife's, husband's, father's or son's birth year
  and on a parent's death year (p. 388), the spouses' obstacle and the
  bridge's end (p. 390, the notes p. 492), the secret obstacle's first
  clause (p. 390), both spouses on the two-black (p. 409), each row naming
  the relative. Two families in the shape with no allowance (`NatalTrigram`,
  `KinObstacle`, item P2 in `CatalogTest`); the harsh years' note lost its
  sentence about the app (X10 173). Dorje gives no worked natal trigram
  (his mother's 34th year at li fits neither count, year-of-life.md), so
  the vectors are the Moonbeams' count and WB's circuits worked by hand,
  anchored on chart 6.2's man (`KinTest`, 5 tests; `ReckoningsTest`, the
  tree read as kin). Left out, each on its open question: the tomb
  obstacle (90), the secret obstacle's li and kham (91), the white year
  (92), the household's pebbles, piled trigrams and gathered mewa (96,
  158); the dead's obstacle, which WB rejects; the births by the natal
  trigram against the life force and the parents' trigrams at the birth
  (pp. 294, 326) go with the birth reckoning (R2…). Checked on the emulator
  in English and Russian (a man of 1976 with a mother of 1950, a wife of
  1988, a father dead in 1988 and a brother in the house: the lake trigram
  natal, four obstacles, their sheets; no relatives: the note); the
  sheets' gloss line no longer reads " · unlucky" for an entry without a
  gloss of its own; store shot 7 retaken in both languages with a mother
  entered; the release build checked.

### <a id="p3"></a>P3. The bride's departure — planned 2026-10-11, built 2026-10-26 (SPEC §5.9.3)

- **Gap.** WB's chapter 23 (vol. 1, pp. 351–379, img. 361–389, the
  marriage and road reckonings) has three parts: whether two people
  match, the reckoning for setting out on the road (*lam du 'jug pa'i
  rtsis*, from p. 365, img. 375), and the remedies. The second has
  seventeen parts by the etext: *kham yu* (counted for the man from
  Kṛttikā down, for the woman from Pūrvaphalgunī up, each by their own
  years), *byur thog*, the trigram, the sme ba, *'dom sbrags*, the year,
  the month, the date's animal, the hour, the weekday, the mansion, the
  earth lords, the direction, the sky dog's own reckoning and receiving
  the bride (*sna len*), among others. Not read on the scan. The app's
  election for a wedding (E1) weighs the day alone.
- **Work.** Read the second part on the scans, with the first, which
  frames it, into a topic file; with a spouse set (P1), the departure's
  verdict for the couple on the day page and in the election for the
  bride's works ("Choose a day", E2), its earth lords outside the
  weighing with their remedies, as D4 settled (T2.26). The first part, the match, is a reckoning
  for R.
- **Block.** [30](#block-30); reads [RD15](sources/readings/rd15.md), with [RD3](sources/readings/rd3.md)'s sky dog of
  brides; waits on [27](#block-27) (P1) and [25](#block-25) (T2.26, for
  its earth lords and the sky dog).
- **Built 2026-10-26.** `Departure` (core) reckons every check the couple's
  births make calculable (SPEC §5.9.3), by an engine and four writers of its
  readings in parallel; a row in Your day and a grid on the election for a
  wedding. Stated choices for the owner: the verdict by the month's and the
  day's findings, any bad one making the day bad; the sky dog not weighed, as
  D4 keeps the earth lords out (ch. 31 counts it among them). Checked:
  `DepartureTest` (Mipham's worked *kham yu*, the bad ages, the coupling dates,
  the notes' hours, the directions, a month of a couple's days worked by hand),
  `CatalogTest` over every case for 42 couples over twelve years,
  `:core:test` and `:app:testDebugUnitTest`; the row and its sheet on the
  emulator in English and Russian, and the election's grid for a wedding
  (a test couple whose bride's birth month makes the whole 9th month bad, as
  the month's check gives it). Doubts
  for a reader (the engine's report): Kṛttikā in p. 377's no-remedy meeting,
  the coupling year, the sky dog's food days in ch. 23 against ch. 31, «ར་བ་བཞི»,
  the ages 17–32, «ཕྱྭ་ལོན» among the directions.
- **Done when.** A vector of a couple's good and bad days for the
  departure; `ElectionTest`; SPEC §5.14, §10.8; both languages.

## Reckonings

### <a id="r"></a>R. The pebble divinations, a section of their own — planned 2026-10-11, R1 built 2026-10-15 (SPEC §10.11)

- **Why.** The owner (2026-10-11): WB's element reckoning (*'byung
  rtsis*) is a large body of its own and gets its own group in the menu,
  as Meditation has (SPEC §10.5, §10.9).
- **What WB holds** (chapters by the 1996 contents, printed pages): vol. 1,
  ch. 20, the framework of the element reckoning (pp. 218–251); ch. 21,
  the opening of the Chinese reckoning (pp. 252–258); ch. 22, the
  reckoning of lives, the birth (*tshe rabs las rtsis*, pp. 259–350);
  ch. 23, marriage and the road (pp. 351–379; the road is P3); ch. 24,
  obstacles (*keg rtsis*) and the Chinese pebbles (pp. 380–416; the year
  of age built, T4); ch. 25, illness (pp. 417–452; H2); ch. 26, the thirty
  starting points with their pebbles (from p. 453 to the volume's end);
  vol. 2, ch. 27, the thirteen Chinese *dpyad lding* and small reckonings
  (pp. 3–25); ch. 28, minor signs (pp. 26–43); ch. 29, *zangs kyam*, the
  reckoning for the dead (*gshin rtsis*, pp. 44–143, with the notes'
  section 4, pp. 499–522; not ch. 31, RD11); ch. 30, the reckoning of the
  moment, from dreams and the caller's signs, with small earth and pebble
  examinations (pp. 144–173). The notes (vol. 2, pp. 474–541) explain them
  in eight sections, mapped to the chapters in
  [reckonings.md](sources/reckonings.md) (RD11).
- **R1 The section and the inventory.** Read each chapter's outline on the
  scans (each opens with its starting points and its count of pebbles)
  into `docs/sources/reckonings.md`: what each reckons, from whose dates
  (the person's, a relative's, the moment's), what is a casting (a throw
  of chance, not built, as Mo is not, T4), and its size; the items after
  R1 are cut from it. A "Reckonings" group in the menu with one screen
  listing, for the person chosen, the reckonings built; the year of age
  moves into it from the year's balloon, which keeps a link to it (T2.26's
  Year tab holds the year's earth lords). Pebbles drawn as the charts
  draw them (○ ×). **Built 2026-10-15** (block 28, SPEC §10.5, §10.11):
  the inventory is RD11's and RD17's, read before the build; the menu's
  Reckonings group (closed on a fresh install, `menu_reckonings`) with
  the Element reckoning row; its list with the year of age, the only
  reckoning built; the year of age a view of its own, stepped by year
  from the birth year, no longer a sheet over the page, and the year's
  balloon opening it directly, Back returning to the page; the pebbles
  already ○ ×. With it, the people dialogs open over Health and the
  Reckonings (Health's way to People did nothing before). Checked:
  `ReckoningsTest` (the year stepped to reckons as the balloon's day
  does, 2025–2028), the emulator in English and Russian (menu, list,
  year before and after, Back both ways, the balloon, no one chosen and
  the dialog over both screens), the release build on both pages and in
  the sheets; store shots 5 and 7 retaken in both languages.
- **R2… One item per reckoning**, in R1's order, likely: the birth
  (ch. 22, with P2), the marriage match (ch. 23's first part, with P1),
  the reckoning for the dead (with P1), the thirty starting points
  (ch. 26), the *dpyad lding* (ch. 27), the moment (ch. 30, from the clock
  time of the question, if R1 finds it calculable). The illness reckoning
  (ch. 25) is built with H2 and listed here too.
- **R2a The birth, its first part — built 2026-10-19** (block 31, SPEC
  §5.9.2, §10.11): a "The birth" reckoning in the list, first, from the
  mother's birth year: the natal trigram; the five children by its
  element against the life force (p. 294), WB's worked count of the horse
  and snake years and of the five demons as `BirthTest`'s vectors; the
  readings of the parents' trigrams at the birth (p. 326) that the years,
  the child's sex and the father's trigram decide, nine of them. The
  readings in the shape (families `BirthChild`, `BirthOmen`, item R2 in
  `CatalogTest`), English and Russian. Left for the next part: the
  pebbles of the birth (pp. 259–262: the colours of p. 260 are checked on
  the scan only in part, and the readings past p. 262 not at all), the
  sixty years, the mewa of the birth, the line of births; the clan,
  asked once, for the special pebble. Checked: `:core:test`
  (`BirthTest`, `CatalogTest`), `:app:testDebugUnitTest`
  (`ReckoningsTest`: the birth from the parents' years), the emulator in
  English and Russian (the list, the view for a son with both parents, a
  daughter, no mother, no gender and no father; both sheets), the release
  build (the list, the view and both sheets, no raw keys). The store
  shots do not show the list: unchanged.
- **R2b The birth's special pebble — built 2026-10-19, taken out 2026-11-06** (block 31, then block [72](#block-72); the owner: only Tibetans have a clan): the clan, asked by its element in the person
  dialog and stored with the person; p. 261's table of the seven years
  for each clan; the end reckoning's seven readings (pp. 284–286, read
  that day on the Gser thang reprint at 2048 px, year-of-life.md) in the
  shape, English and Russian, family `ClanYear` (item R2). The four
  precious pebbles wait on open question 160 (the colour rule of p. 260).
  Checked: `BirthTest` (the table against the tomb rule and the elements'
  kinship), `PeopleTest` (the clan stored with and without a gender),
  `ReckoningsTest`, `CatalogTest`; the emulator in English and Russian
  (the dialog's chooser saving `JI`; the clan's row for keg, kungs and
  shang, with and without the mother's year; no clan), the release build.
- **R2c The year's own destiny — built 2026-10-19** (block 31, SPEC
  §5.9.2, §10.11): the birth year's kind by destiny against life force
  (pp. 261, 275–280, the five defining lines read on the scan), with the
  five general readings in the shape (family `PowerYear`, item R2),
  English and Russian, shown under "The birth year" whether or not the
  mother's year is known; with them the twenty-five particular readings,
  by the year's element, whose side of the family the kind falls on
  (`PowerYearOf`), the same day, and the four readings of the luck
  triads that follow them (pp. 280–281, `LuckTriad`), and the condensed
  readings of the first, middle and last years (p. 283, `YearPlace`).
  The cutting and tearing among one's own four aspects followed the same
  day (pp. 281–282, ten pairs, `BirthCut`), with its group cuts (p. 282,
  `GroupCut`), and the full readings of the first, middle and last
  (pp. 283–284, `YearPlaceFull`, its lines compared with the scan). The sixty years followed as R2d. Left besides: the pebble of the time; the four precious
  pebbles (open question 160). Checked: `BirthTest` (WB's particular years, twelve
  of each kind), `CatalogTest`, the emulator in English (a fire dragon,
  *khong nong*) and Russian (a wood tiger, *kha yan*, no mother), the
  release build.
- **R2d The birth year's nature — built 2026-10-19** (block 31, SPEC
  §5.9.2, §10.11): the twelve years in brief and the sixty in full
  (pp. 263–271), read on the 1996 print against the Gser thang reprint
  (both through Yigdzin-1, every difference read on the scan;
  year-of-life.md): "The year animal's nature" and "The sixty years'
  reading" first under "The birth year", families `YearNature` and
  `SixtyYear` (item R2) in the shape, English and Russian; the span of
  life, the obstacles and the children in the paragraph, the illnesses
  and spirits as rows. Left out as the topic file lists: the line's
  past, unidentified words, the deaths by one's own blade. Checked:
  `:core:test` (`CatalogTest` over all 72), `:app:testDebugUnitTest`,
  the emulator in English (a fire dragon, 1976) and Russian (a water
  snake, 2013): both rows and both sheets. No release build: no enum
  and no key by class name was added. The five bodies followed as
  R2e; left besides: the pebble of the time, the four precious
  pebbles (open question 160).
- **R2e The body — built 2026-10-19** (block 31, SPEC §5.9.2, §10.11):
  the five bodies in brief and the thirty paired-year elements
  (pp. 271–275), read as R2d (a line of the water horse the 1996 machine
  reading drops, restored from the reprint): "The year's body" and "Its
  pair among the thirty" after the sixty years, families `BodyNature`
  and `KhaSrog` (item R2), English and Russian; the mother's trigram at
  the birth in the paragraph where WB names one. Checked: `BirthTest`
  (the thirty bodies as WB names them are `Forces`' body elements of all
  sixty years), `CatalogTest`, `:app:testDebugUnitTest`, the emulator in
  English (1976, earth body, fire dragon and snake) and Russian (2013,
  water body, water dragon and snake). The births on each mewa followed
  as R2f.
- **R2f The natal mewa — built 2026-10-19** (block 31, SPEC §5.9.2,
  §10.11): the births under each of the nine mewa (pp. 288–294), read as
  R2d (the 1996 machine reading drops the five-yellow's «ལྔ»): "The natal
  mewa" after the thirty, family `BirthMewa` (item R2), English and
  Russian; the image to make for a better rebirth as the remedy. The
  trigrams' births before them (pp. 286–288) were already the natal
  trigram's readings. Checked: `CatalogTest`, `:app:testDebugUnitTest`,
  the emulator in English (1976, six-white) and Russian (2013,
  five-yellow). The five by the other aspects followed as R2g.
- **R2g The five by the other aspects — built 2026-10-19** (block 31,
  SPEC §5.9.2, §10.11): p. 294–295's same five for the body, destiny and
  the luck against the natal trigram, and for the mewa against the life
  force, read as R2d; family `BirthAspect` (item R2), English and
  Russian, a demon's reading by its element. Checked: `BirthTest`
  (p. 294's examples), `CatalogTest`, `:app:testDebugUnitTest`, the
  emulator in English and Russian (a fire dragon of 1976 with a mother
  of 1950: lake trigram, the body the children's glory, destiny a spirit,
  the luck a demon of iron; the mewa the children's glory). Glory and
  misfortune followed as R2h.
- **R2h Glory and misfortune — built 2026-10-19** (block 31, SPEC
  §5.9.2, §10.11): *dpal byur* (pp. 295–297) by the notes' rule (vol. 2,
  p. 476), read as R2d; family `DpalByur` (item R2), English and Russian,
  in a section of its own after the natal trigram, the father's two with
  his year. Checked: `BirthTest` (the notes' rule), `CatalogTest`,
  `:app:testDebugUnitTest`, the emulator in English and Russian (a fire
  dragon of 1976, mother 1950, father 1948: life taken, misfortune, life
  taken, own foot). The line of births followed as R2i.
- **R2i The line of births — built 2026-10-19** (block 31, SPEC §5.9.2,
  §10.11): the life force's downward count (pp. 297–299, the notes'
  rule), read as R2d, with the section's summary the 1996 machine reading
  drops; family `BirthLine` (item R2), English and Russian, in a section
  of its own for the father and the grandfather. Checked: `BirthTest`
  (WB's list, eight groups), `CatalogTest`, `:app:testDebugUnitTest`,
  the emulator in English (1976, father 1948 torn, grandfather 1918
  staying) and Russian (1986, father 1960 crowded). Left: the upward and
  across counts and the other aspects (24 pebbles), the instructions on
  crowding and staying from p. 299 on, the gods born with one (p. 305).
- **R2j The four of rise and decline — built 2026-10-19** (block 31,
  SPEC §5.9.2, §10.11): the 48 readings of the twelve stages for each
  aspect (pp. 331–333, read as R2d), counted onto the birth's year,
  month and day by the notes (vol. 2, p. 475, found by the parallel
  open-questions run); family `RiseDecline` (item R2), English and
  Russian. Checked: `CatalogTest`, `:app:testDebugUnitTest`, the
  emulator in English and Russian (a fire dragon of 1 June 1976: tomb,
  body complete, illness). Left: the luck's, which needs the hour of
  birth; the hundred pebbles' own readings (pp. 328–331).
- **R2k Raising the child — built 2026-10-19** (block 31, SPEC §5.9.2,
  §10.11): the birth month and the birth day (pp. 347–348, Yigdzin-1,
  each rule checked by WB's own example), families `RaisingMonth` and
  `RaisingDay` (item R2), English and Russian. Checked: `BirthTest`,
  `CatalogTest`, `:app:testDebugUnitTest`, the emulator in English (a
  wood mouse born 10 May 1984: the mother's month, a hard day) and
  Russian. Left: the year, the planet and the mansion (the passage's
  four accomplishing mansions disagree with Revatī's own verse), the
  hour.
- **R2l The four precious pebbles — built 2026-10-19** (block 31, SPEC
  §5.9.2, §10.11): with open question 160 answered the same day (WB's
  rule for an even count, vol. 2, p. 46: a speckled half), the king's,
  minister's and soldier's pebbles of the birth's year, month and day
  (p. 262, read on the reprint), family `PreciousPebble` (item R2),
  English and Russian. Checked: `BirthTest` (the key-pebble table),
  `CatalogTest`, `:app:testDebugUnitTest`, the emulator in English and
  Russian (a fire dragon: black, white, white) and a dog year's speckled
  line. Left: the weapon's, which needs the hour.
- **R2m The hundred pebbles — built 2026-10-22** (block 31, SPEC §5.9.2,
  §10.11): open question 184 answered first, the board found in Kun dga'
  rig 'dzin's worked sheet (KD vol. 3, pp. 716–718, read on the lent
  scan; [sources/claims/birth-hundred-board.md](sources/claims/birth-hundred-board.md)):
  the five unchanging lucks (p. 261) against the four aspects' own,
  mother, son, friend and enemy, each cell by the notes' colour rule
  (vol. 2, p. 475), the twenty deciding pebbles with WB's forty readings
  (pp. 329–331) and its four remedies; `Hundred`, family `HundredPebble`
  (item R2), English and Russian; the board drawn ○ × as the sheet lays
  it. Checked: `BirthTest` (the sheet's hundred cells and twenty deciding
  pebbles, every one), `CatalogTest`, `:app:testDebugUnitTest`, the
  emulator in English and Russian (a son of the wood mouse year 1984 born
  in the water monkey month, mother of 1958, father of 1955: the sheet's
  own birth, the board and the rows as drawn; a reading sheet). Not
  built: the general verdict by the board's pattern (p. 331), which R4
  takes up; the pebble of the time.
- **The release build** was checked over R2d–R3c on 2026-10-19 (the
  enums they add key the catalog): the birth and match views in English
  with a mother, father, grandfather and spouse entered, no raw keys;
  and again over R3d–R3l the same day: the whole match view in English
  and Russian with both spouses' mothers and the man's father entered,
  53 rows, no raw keys, three rows opened.
- **R3a The marriage match, its first points — built 2026-10-19**
  (block 31, SPEC §5.9.3, §10.11): "The marriage match" in the
  Reckonings list, from the person's gender and a spouse's birth year;
  the single match of the four aspects with the wife of karma, the two
  destinies together and *ni sha* (pp. 355–357, 359, read on the scan
  in RD15/O10, marriage.md), families `MatchAspect`, `MatchDestiny`,
  `MatchNiSha` (item R3), English and Russian. The naming check now
  takes a Wylie that begins with a capital retroflex as written (ཎི་ཤ,
  Ni sha). Checked: `BirthTest` (the single's meetings, *ni sha*),
  `CatalogTest`, `ReckoningsTest` (the man and the woman told apart
  whichever the person is), the emulator in English (a fire dragon man
  and an earth sheep woman: all four agree, not reversed) and Russian (a
  woman of 1979 and a man of 1983: reversed). The years followed as R3b.
- **R3b The marriage match's years — built 2026-10-19** (block 31,
  SPEC §5.9.3, §10.11): point 1's kinds not joined and point 2's named
  bad years (pp. 351–354, read on the scan in RD15/O10), families
  `BadYear` and `MatchSameKind` (item R3), English and Russian, under
  "The years" in the match. Checked: `BirthTest` (the lists, a fire
  horse's three, two fire dragon and dog spouses of one kind),
  `CatalogTest`, `:app:testDebugUnitTest`, the emulator in English (a
  fire dragon and an earth sheep: four bad years) and Russian (a fire
  horse and a fire snake: both *kha yan*). Left: the year animals'
  pairs (several lists that disagree), the
  hidden and the deeper hidden.
- **R3c The same planet of birth — built 2026-10-19** (block 31, SPEC
  §5.9.3, §10.11): point 10's spouses born on one weekday (p. 360),
  family `MatchPlanet` (item R3), English and Russian, from both birth
  dates (the spouse's date entered, not only the year). Checked:
  `CatalogTest`, `:app:testDebugUnitTest`, the emulator in English and
  Russian (both born on a Tuesday). Not built from point 4 (the hidden):
  its wheels are read, but which mewa stands for each aspect
  («ཡར་བཞི་སྲོག་ལ་མར་བཞི་དབང་། །གང་སྐྱེས་ལུས་སྨེ་མཐུན་གསུམ་ཀླུང་») is not settled, and the body-cut wheel
  names body parts rather than pairs (marriage.md).
- **R3d The same animal and the same element — built 2026-10-19** (block
  31, SPEC §5.9.3, §10.11): point 1's spouses who meet within one year
  animal and within one element by the sexes of their years (p. 353),
  families `MatchSameAnimal` and `MatchSameElement` (item R3), English and
  Russian. Checked: `BirthTest`, `CatalogTest`, `:app:testDebugUnitTest`,
  the emulator in English (fire dragon and fire snake) and Russian (fire
  and earth dragon). Not built: the monkey's line and water female's and
  wood male's (their words not settled), and the pairs of different
  animals (several lists that disagree, marriage.md).
- **R3e The pairs of year animals — built 2026-10-19** (block 31, SPEC
  §5.9.3, §10.11): point 1's pairs of different year animals (pp.
  352–353), nine named lists (`PairList`) and forty-four pairs read one
  by one (`PairLine`), families `MatchPairList` and `MatchPairLine` (item
  R3), English and Russian; pp. 351–353 read in the Gser thang reprint
  (I3CN5028 img. 346–348) beside the 1996 print. Checked: `BirthTest`,
  `CatalogTest`, `:app:testDebugUnitTest`, the emulator in English (fire
  dragon and iron monkey) and Russian (fire dragon and earth sheep). Not
  built (marriage.md): the first line's triads beyond the mouse, dragon
  and monkey, the "line ends" list and the list before the parting
  pairs, whose pairing or words are not settled, the seven-corners and
  the four executioners of the mouse and pig.
- **R3f The birth mewas — built 2026-10-19** (block 31, SPEC §5.9.3,
  §10.11): point 12's meetings of the two birth mewas (p. 363), family
  `MatchMewa` (item R3), English and Russian, in a section of its own.
  Checked: `BirthTest`, `CatalogTest`, `:app:testDebugUnitTest`, the
  emulator in English (mewas 6 and 2, mother and son) and Russian (6 and
  5); the Russian mewa subtitles, here and in the birth reckoning, now
  read «6-я мева, белый цвет». Not built: the four aspects' mewas (open
  question 161) and the white and black shares, which need them.
- **R3g The natal trigrams — built 2026-10-19** (block 31, SPEC §5.9.3,
  §10.11): point 11's meetings of the two natal trigrams (pp. 361–362),
  each from the mother's birth year (the spouse's mother entered under
  the spouse), `MatchTrigramKind`, family `MatchTrigram` (item R3),
  English and Russian. Checked: `BirthTest` (every pair in one kind but
  ཁམ་ཟོན), `CatalogTest`, `:app:testDebugUnitTest`, the emulator in English
  (lake and sky, sustaining life) and Russian (lake and wind, the body
  cut) and without the spouse's mother. Not built: the bad pairs' rites,
  the graves, the four born on their own trigram, the eight
  hand-wavers, the woman's lines and the children by trigram pair.
- **R3h The children by trigram and the hand-wavers — built 2026-10-19**
  (block 31, SPEC §5.9.3, §10.11): point 11's children for eleven pairs
  of natal trigrams (p. 363) and the eight hand-wavers (p. 362), families
  `MatchTrigramChildren` and `MatchHandWaver` (item R3), English and
  Russian. Checked: `BirthTest`, `CatalogTest`, `:app:testDebugUnitTest`,
  the emulator in English and Russian (lake and earth: eight or nine
  children; an iron-monkey woman on earth, a hand-waver). Not built: the
  bad pairs' rites, the graves, the four born on their own trigram, the
  woman's lines.
- **R3i Rise and decline — built 2026-10-19** (block 31, SPEC §5.9.3,
  §10.11): point 13's root rise and decline, each life force on the
  other's year (p. 364), with the twelve stages' results and grades
  (p. 363), family `MatchRiseDecline` (item R3), English and Russian.
  Checked: `BirthTest`, `CatalogTest`, `:app:testDebugUnitTest`, the
  emulator in English and Russian (fire dragon and iron monkey: birth
  stage and the body complete). Not built: the aspects' rise and decline,
  the other way, the throne doors.
- **R3j The bad trigram pairs' rites — built 2026-10-19** (block 31, SPEC
  §5.9.3): the sixteen bad pairs' rites (pp. 361–362) as Remedy rows of
  `MatchTrigram`, English and Russian. Checked: `CatalogTest`, the
  emulator in English and Russian (lake and wind). Left out of the rites,
  the words not settled: marriage.md.
- **R3k From the parents' years — built 2026-10-19** (block 31, SPEC
  §5.9.3, §10.11): points 8–9's outer and secret rise and decline from
  each spouse's father and mother (pp. 359–360, the notes p. 524), family
  `MatchParentStage` (item R3), English and Russian. Checked: `BirthTest`
  (the notes' tiger and hare), `CatalogTest`, `:app:testDebugUnitTest`,
  the emulator in English and Russian (an iron-tiger father and mother on
  a fire dragon). Not built: the clans, the inner way, the grandfathers
  and the uncles.
- **R3l The bad years by mewa path — built 2026-10-19** (block 31, SPEC
  §5.9.3): point 2's years of five and of two elements in each mewa path
  (p. 354), family `MewaPathYear` (item R3), English and Russian; the
  five-element list matches the five forces' count in all three paths.
  Checked: `BirthTest`, `CatalogTest`, `:app:testDebugUnitTest`, the
  emulator in English and Russian (a water-sheep woman of the lower
  path).
- **R3m Three births on a trigram — built 2026-10-19** (block 31, SPEC
  §5.9.3): p. 362's wood tiger or hare woman on earth, iron bird or
  monkey husband on mountain, and sky woman with wind man, family
  `MatchTrigramLine` with their rites (item R3), English and Russian;
  p. 362 read again in the Gser thang reprint (I3CN5028 img. 357).
  Checked: `BirthTest`, `CatalogTest`, `:app:testDebugUnitTest`, the
  emulator in English and Russian (sky and wind). Not built: the four on
  their own trigram (both prints «མོ་རྟ»), the other three lines, the graves.
- **R3n The hidden and the deeper hidden — built 2026-10-22** (block 31,
  SPEC §5.9.3, §10.11): points 4 and 5 (pp. 357–359) with O16's answer to
  open question 161: each aspect's mewa by ch. 21's rule (p. 255, the
  luck's by WB's own fire hare, open question 234 for the *Moonbeams*'
  other way), set on the nine wheels as the notes draw them (p. 524;
  `HiddenWheel`, sustaining life with its water–wind pair the natal
  trigrams' list leaves out), the woman's mewas drawn for the deeper
  hidden; families `MatchHidden` and `MatchDeepHidden` (item R3), English
  and Russian, the bad wheels' rites as Remedy rows where WB's words are
  read (the five demons', the demon's cut's and the body cut's obscure
  rite names left out, marriage.md). Checked: `BirthTest` (WB's fire hare
  and the *Moonbeams*' wood rat, every pair of trigrams on one wheel, a
  worked couple), `CatalogTest`, `:app:testDebugUnitTest`, the emulator in
  English (a fire dragon man and an earth sheep woman) and Russian (a
  water pig man and an earth sheep woman, the person a woman), the
  release build. Not built: the hidden's progressed signs fighting.
- **R3o The siblings' number — built 2026-10-22** (block 31, SPEC
  §5.9.3): point 7 (p. 359; the notes, p. 525; RD21, open question 166),
  each spouse's five counts summed, the larger wins and equal is good,
  the sums together even agree; family `MatchSiblings` (item R3), English
  and Russian. Checked as R3n (14 against 15, disagreeing; 18 against 15).
- **R3p The couple's bad-year pebble — built 2026-10-22** (block 31, SPEC
  §5.9.3): the notes' one deciding pebble over the bad years (pp.
  523–524; RD21), from the bad-year and mewa-path rows each spouse has;
  family `BadYearPebble` (item R3). Checked as R3n (both: black).
- **R3q The kinds of wife — built 2026-10-22** (block 31, SPEC §5.9.3):
  each aspect's kind, of karma, kin or enmity (p. 355; *Removing the
  Tarnish*, reply 113; the notes, p. 524; RD21), one row per kind with
  its aspects where the wife of karma does not hold; family `SpouseKind`
  (item R3). Checked as R3n. The whole "in general" and the karma
  reckoning over the match are R4's ([58](#block-58)).
- **R2n The dead's time of death — built 2026-10-22** (SPEC §5.9.4,
  §10.11): the first of ch. 29's fifteen examinations, its four deciding
  pebbles read on the scan (vol. 2, pp. 55–57, the Gser thang reprint;
  [sources/corpus/wb/ch29.md](sources/corpus/wb/ch29.md)), counted from
  eight of WB's ten roots (pp. 45–46; the notes, p. 500: the planet and
  mansion, fought by element, left out, WB's weekday elements being the
  Indian four), for each relative entered as dead with a birth year, a
  gender and a whole date of death, the hour of death where its time is
  known; the whole of pp. 56–57 on the four. `DeadReckoning`, families
  `DeadPebble` and `DeadWhole` (item R2), English and Russian; a "The
  dead" view in the Reckonings list. Checked: `DeadTest` (KD vol. 3,
  p. 729's dead man: his four drawn deciding pebbles from the sheet's
  four places; on WB's eight, destiny speckled), `ReckoningsTest` (the
  relative's dates, the 04:30 death on the day before), `CatalogTest`,
  the emulator in English and Russian (the sheet's dead man as a father,
  a sister without a full date of death), the release build. Parts 6
  and 7 (the mewa's small obstacles and the course of the years, p. 56)
  added the same day, families `DeadMewa` and `DeadCourse`. Not built:
  the element's pebble and funeral share, part 5 (the trigram's test),
  the other fourteen examinations, the living household.
- **R2p The reason the death met — built 2026-10-25** (SPEC §5.9.4,
  §10.11): ch. 29's second examination (vol. 2, pp. 57–58, read on the
  scan; [sources/corpus/wb/ch29.md](sources/corpus/wb/ch29.md)) as far as
  it is settled: the outer reason by each aspect's deciding pebble white
  or black (the notes, p. 503; the regent's reply 148), the elements' cut
  met most often among the roots' fights where a pebble is black, and the
  demon's cut of the la in the seventh month of the year's, month's,
  day's and hour's animal. `DeadReckoning.cuts`, `times`, `cutMonth`,
  `DeadCut`, `DeadTime`, families `DeadCause`, `DeadCut`, `DeadCauseTime`
  (item R2), English and Russian. Checked: `DeadTest` (the seventh months;
  KD's dead man of the fire horse: the year pig, the hour sheep, three
  times without the hour; the cuts the most-met fights), `CatalogTest`,
  `:app:testDebugUnitTest`, the emulator in English and Russian (a father
  of 1906 dead on 1995-10-27 at 14:00: three reasons, fire cut by water,
  the four times), the release build. Not built: the reasons by the trigram and the
  mewa (open questions 260, 272), two waters within («ཁང་ནག་བཤུས» not
  settled).
- **R2q Which spirit carried the dead off — built 2026-10-25** (SPEC
  §5.9.4, §10.11): ch. 29's third examination (vol. 2, pp. 58–68, read on
  the scan; [sources/corpus/wb/ch29-demons.md](sources/corpus/wb/ch29-demons.md))
  by the dead's year animal, the day's animal (the six p. 63 names), the
  weekday's general entry and the hour of death, each rite a Remedy row;
  `DeadReckoning.weekday`, `demonDay`, families `DeadDemonYear`,
  `DeadDemonDay`, `DeadDemonWeekday`, `DeadDemonHour` (item R2), English
  and Russian. Checked: `DeadTest` (the weekday and the named day on KD's
  dead man), `CatalogTest`, `:app:testDebugUnitTest`, the emulator in
  English and Russian (the same father: born in the horse year, a Friday,
  Anurādhā, the sheep hour), the release build. Not built: by the
  trigram and the mewa (open question 260), by the weekday's planet's
  state (how it is found not said). **R2r, the mansion of death, built the
  same day**: the 27 mansions' entries (pp. 65–66; Abhijit's not reached,
  the calendar counting 27), `DeadReckoning.mansion`, family
  `DeadDemonMansion`, English and Russian; checked as R2q.
- **R2s Where the dead is reborn, and help by virtue — built 2026-10-25**
  (SPEC §5.9.4): the fifth examination by the day's animal and the hour
  of death, the sixth by the year of death (vol. 2, pp. 70–72, read on
  the scan; [sources/corpus/wb/ch29-funeral.md](sources/corpus/wb/ch29-funeral.md)),
  `DeadReckoning.rebirthByHour`, `DeadRebirth`, families
  `DeadRebirthDay`, `DeadRebirthHour`, `DeadVirtue` (item R2), English and
  Russian. Checked: `DeadTest` (two hours to each realm), `CatalogTest`,
  `:app:testDebugUnitTest`, the emulator in English and Russian (the sheep
  hour, a hungry ghost; the pig year's texts), the release build. Not built: the rebirth's deciding pebble (the
  element's pebble, also the fourth examination's funeral share, is not
  yet reckoned), by the mewa (open question 272), by the aspects and the
  stage (whose not said).
- **R2t The dead's trigram and mewa — built 2026-10-25** (SPEC §5.9.4,
  D18): the second examination's inner reason by the trigram and middle
  reason by the mewa (p. 58), the third's spirit by the trigram and by the
  mewa (pp. 60–63), the fifth's rebirth by the mewa with the image that
  turns it (p. 71), each on the dead's trigram and mewa of the year of age
  at the year of death; `DeadReckoning.trigram`, `mewa`, families
  `DeadCauseTrigram`, `DeadCauseMewa`, `DeadDemonTrigram`,
  `DeadDemonMewa`, `DeadRebirthMewa` (item R2), English and Russian; the
  words the text leaves unread («སྐྱུར», «ལྷོག», the bracketed ones) left in
  the topic files. Checked: `DeadTest`, `CatalogTest`,
  `:app:testDebugUnitTest`, the emulator in English and Russian (the 1906
  father: earth trigram, three blue). No release build: no enum added.
- **R3c Building a house this year — built 2026-10-25** (SPEC §5.9.1):
  ch. 28's doors of sky and earth (vol. 2, p. 42) for the year and the
  owner's progressed sign, mewa and trigram, a section of the year of
  age; `Building`, family `Building` (item R2), English and Russian.
  Checked: `YearOfLifeTest`, `CatalogTest`, `:app:testDebugUnitTest`, the
  emulator in English and Russian (2024, a wood dragon year: the year on
  the sky door, the mewa on the earth door). Ch. 28's other
  parts read observed signs (weather, sneezes, birds, the moon on the
  hand) or wait on readings (the 360 starting points' starts).
- **R2y The golden turtle — built 2026-10-25** (SPEC §5.9.6): ch. 27's
  classes of years (pp. 20–22), the birth year's class with its pebbles,
  reading and rites atop the circles; `TurtleClass`, family `TurtleClass`
  (item R2), English and Russian. Checked: `CirclesTest` (the fourteen
  classes' counts over the sixty years equal the text's, god 2 … ogre 9,
  the four earth executioners' years the turtle's four), `CatalogTest`,
  `:app:testDebugUnitTest`, the emulator in English and Russian (a fire
  dragon: an asura year), the release build (no raw keys). The household's
  agreement followed the same day: a parent or child of the same class
  among the five and the executioner pairs, with each living relative
  (families `TurtleKin`, `TurtleEnemy`); not built: the relatives'
  agreement among themselves.
- **R2aa The old dead's kinds and what cuts the father by the clan —
  built 2026-11-06, the clan's cut taken out the same day (block [72](#block-72))** (block 66; SPEC §5.9.4): `DeadOldKind`, the
  kinds of pp. 77–79 by sex and year of age; `DeadReckoning.oldRound` the
  ages they leave, read by p. 79's other round (q309), its three cases
  listed since neither companion nor son is recorded; `ClanCut`, a birth
  in a month or year of the element that overcomes the clan's (p. 349,
  Mipham p. 489, p. 300; q566). Families `DeadOldKind`, `DeadOldRound`,
  `ClanCut`, English and Russian. Stated choices for the owner: a woman of
  70–90 but 72 keeps the general unguarded old one where q309 gives the
  other round; the kinds' English names are literal renderings of the
  Wylie; month and year read apart, each cutting the father. Checked:
  `DeadTest`, `BirthTest`, `CatalogTest`, the emulator in English and
  Russian, the release build (no raw keys). Not built: the clans' strikes
  of p. 114 (relatives carry no clan, the owner, 2026-10-15), the kinds tied to a condition (*srid sman*,
  *mche ser ma*). The departure's gold and turquoise treasuries and the
  bride's *ko long* stay out: q605 and q643 name them, but no text gives a
  day or seat they fall on (claim departure-singled-out-lords-by-time).
- **R2ae Who does not handle the corpse — built 2026-11-06** (block 71):
  p. 93, families `DeadHandlerMewa`, `DeadHandlerTrigram`. Which "black
  pebble" the trigram's lines mean is not said, so their condition stands in
  the reading. Not built: the rounds of rise and decline (WB: names only; the
  true count is the commentary's), the birth trigram's test (the mother's
  age).
- **R2ad The death's eye, in part — built 2026-11-06** (block 70): p. 94's
  eight places, `eyeLooks`, `Reckonings.deathEye`, families `DeadEye`,
  `DeadEyeLooks`. Not built: its thirteen root pebbles and verdict (the
  clan), the four executioners upward and five in accord downward and the
  same trigram seat (the verse fixes no count or year), the joined hands,
  the venomous year roots.
- **R2ac The mewa's copper vessel — built 2026-11-06** (block 69; SPEC
  §5.9.10): `HouseholdRound.vesselReads`, family `MewaVessel`, in the
  household round, its remedies in the Together's. Stated choices: "many" is
  half of the members or more, and the household stands for WB's paternal
  kin. Words unsettled on the scan are left out (the corpse's kind in the
  yellow line, the blue's ox rites and *lhog pa*). Not built: the same pages'
  years counted together (cut-off, power, mother, friend), which need the
  clan.
- **R2ab Who is not made an old one — built 2026-11-06** (block 68): p. 82's
  two-black born and dead, `notMadeOld`, family `DeadOldNotMade`. A two-black
  birth year falls on the four named animals only, so the verse's animals
  add nothing to the mewa. Not built: the line's *kham* and *gin* (the birth
  trigram goes by the mother's age), the way of dying (not recorded).
- **R2x The dead's provisions, strikes and rites — built 2026-10-25**
  (SPEC §5.9.4, D18): the ninth and fifteenth examinations' provisions by
  the trigram of death, the tenth's nine-eye and grave-day strikes, the
  thirteenth's rites by trigram, mewa, planet and lunar date;
  `DeadReckoning.lunarDate`, `monthNumber`, `nineEye`, `graveDay`, eight
  families (item R2), English and Russian, the texts written by a
  subagent from the claims. Checked: `DeadTest` (the grave day by the
  Chinese seasons, no nine-eye at 90), `CatalogTest`,
  `:app:testDebugUnitTest`, the emulator in English and Russian (the 1906
  father: earth trigram, mewa 3, Venus's day, the 4th). No release build:
  no enum added. Not built: the mansions' portents (gaps in their
  table; the old dead's kinds built 2026-11-06, block 66), the strikes that need the
  household, the funeral share and feast, the remains'
  roads and earth lords.
- **R2w The moment's later reckonings — built 2026-10-25** (SPEC §5.9.5,
  D24): wealth, illness and harming spirit by the moment's element, the
  hour's (pp. 168–170), and the moment's mewa as a spirit claiming its
  share (pp. 164–165); families `MomentWealth`, `MomentSpirit` (item R2),
  English and Russian. Checked: `CatalogTest`, `:app:testDebugUnitTest`,
  the emulator in English and Russian with the clock set to day (water
  hour, nine red). No release build: no enum added. The house, field and
  grave, the three mewa joined and the mewa's places followed as R2z.
- **R2z The moment, built whole — 2026-10-27** (SPEC §5.9.5): every part
  of ch. 30 that can be reckoned from the moment and the person chosen as
  the asker (vol. 2, pp. 162–172, read on the scan, with Mipham's notes,
  pp. 535–536, whose worked examples are `MomentTest`'s vectors: the iron
  snake moment's aspects and own place, the three mewa with the day's 4
  green and the year's 8 white, 5 yellow's 7 red at the forefathers' and 2
  black at the father's, the third gate's start from a wood rat and a wood
  ox; and WB's wood moment's houses and sick bed). Built in two passes the
  same day (6c1a8f7, then this): the moment's mewa as a place, a shape and
  food; the kin's places on the figure; the moment's sign, the hour's
  animal with the hour's power, fighting the asker like with like for the
  house, the field and the grave, with whether there is a field, the
  grave's luck and its back; kin and enemy at one's own place and the six
  people's directions; the small examinations (wealth there, the demon,
  beer there, given, drunk and its taste, the neighbouring houses, the
  sick one's life, where the illness came from, bed, food eaten and how
  often, the organs where it sits, hair, trade, disputes); the three mewa
  joined with each square's kin, gods or demons and eye at the door; the
  thirteen gates and the thirty-three counts after them. `MomentPlaces`,
  `MomentSigns`, `MomentGates`; 30 families (`MomentMewaPlace` …
  `MomentDispute`, item R2), English and Russian, written by eight writers
  in parallel. Stated choices for the owner to overrule (questions 420,
  421, 422, 423): the year's mewa fights the squares around the day's of
  the sixty-day count; earth in the centre of one's own place; the gates'
  «ལྔ་ནས» read as no count, inclusive counts and the birth year's sex as
  D22; the small examinations' combinations. Corrected in the corpus: p.
  166's third house reading is the life force generating the moment, as
  the scan reads. Checked: `MomentTest`
  (14, the notes' and WB's examples), `CatalogTest` and all core tests
  (345), `:app:testDebugUnitTest` (72), the emulator in English and
  Russian (Lhasa in the monkey and bird hours against a fire dragon man:
  every section, every new family's sheet opened, by night the line
  instead of the asker's parts), the release build in both languages (no
  raw keys). Not on the phone (not connected). A third pass the same day added the
  parts of life on the figure for the person and the relatives entered
  (the notes' fire father and grandfather as `MomentTest`'s vector), the
  forefathers' year, the casting's grain and the marks for iron and water
  (`MomentKin`; families `MomentLifePart`, `MomentForefathersYear`,
  `MomentGrain`, `MomentGrainVessel`, `MomentMarks`), checked in core and
  app tests and on the emulator with a father, grandfather, mother,
  maternal uncle and daughter entered; the corpus's "freckle" on p. 170
  corrected to harelip («ཤོ་རེ», the dictionaries and WB ch. 23). Then, the
  owner's word the same day ("read and build them"): RD59–RD61 read pp.
  144–151 and p. 170's posture on the scan, and the observed signs were
  built as "Signs to watch", 242 signs in fifteen groups written by six
  writers in parallel (`ObservedSigns`, family `MomentSign`), with the
  fighting enemies of p. 172 from RD58 (`MomentGates.fight`, `MomentFight`;
  stated choices on questions 424, 425); checked in core and app tests and
  on the emulator in both languages. **Closed by the owner, 2026-10-27**:
  the moment is complete as built; the words and signs the print leaves
  unsettled (the marks for wood and fire, q346; «འཇག», «གྱེར་པོ», «སྐེས» and
  the words the readers marked not understood) stay in the passages' notes
  and questions until a reader of the tradition settles them, and are not
  part of R2z; the stated choices of questions 420–425 kept as built.
- **R2v The thirty starting points — built 2026-10-25** (SPEC §5.9.7,
  D21–D23): ch. 26 (vol. 1, pp. 453–473, RD37 on the scan; RD44, RD47),
  each point from its pair in the element related to the power, counted
  down from the male year or up from the female by the birth year's sex,
  inclusively, eight pebbles as the point's eight checks, the board read
  whole; `Thirty`, `ThirtyPoint`, `ThirtyPebble`, `ThirtyBoard`,
  families `ThirtyCheck` and `ThirtyBoard` (item R2), English and Russian;
  "The thirty starting points" in the Reckonings list. Points 21 and
  23–25 (a dead person's year) not shown in the person's view. Checked:
  `ThirtyTest` (the pairs of p. 453, the count by the birth year's sex
  both ways, the eight places, the board's groups and patterns),
  `CatalogTest` (480 check readings, 170 remedies, the board's twelve,
  written by a subagent from the claims, the unsettled words left out),
  `:app:testDebugUnitTest`, the emulator in English and Russian (a fire
  dragon in his 51st year: the lords' point from the fire mouse to the
  fire dog, upper ○×○, lower ×××, middle ××), the release build (no raw
  keys, the board's titles included). The four points for the dead
  followed the same day in the dead's view (`Thirty.forTheDead`, the
  dead's year and age at death), checked on the emulator in English and
  Russian (the 1906 father: the great deer, the red corpse, the pale
  wooden box, the nine stacked skulls).
- **R2u The thirteen circles — built 2026-10-25** (SPEC §5.9.6, D19,
  D20): ch. 27's circles (vol. 2, pp. 3–21, RD38 on the scan; RD44, RD47
  for whose element, the count and the servant's start), from the birth
  year's power, counted upward inclusively, four pebbles each by p. 3's
  colours; `Circles`, `Circle`, `CircleReading`, family `CirclePebble`
  (item R2), English and Russian; "The thirteen circles" in the
  Reckonings list. Checked: `CirclesTest` (Zhechen Gyaltsab's wood-monkey
  king from the iron bird, life force meeting itself, body the son, power
  the enemy; the four nails equal to reply 140's fixed years seen from
  wood), `CatalogTest`, `:app:testDebugUnitTest`, the emulator in English
  and Russian (a fire dragon in his 51st year: 29 white and 23 black pebbles, the
  king's from the water bird to the water pig; the sheet with each
  pebble's reading and remedy), the release build (no raw keys). The
  readings leave out what the claims mark unsettled or leave unnamed (the
  nine-eye condition, «…» quoted words, Wylie-only titles without their
  script), and name the sri spirits and other terms anew where the
  catalog had none (the grave spirits, the spirits of the prime, of
  enmity, of losses, of small children, the mother's, the horse spirits).
  Not built: the mewa pebble (D20), the small reckonings, the meadow's
  ornament, Sprugtön's.
- **R2o The moment's trigram and mewa — built 2026-10-22** (SPEC §5.9.5,
  §10.11): ch. 30's clock part, the date's trigram and mewa by the notes'
  months (O16, question 164), run through day and night by WB's rough
  spans (p. 162), with the readings by the moment's trigram and its mewa
  as person, wealth and spirit read on the scan (vol. 2, pp. 161–162,
  [sources/corpus/wb/ch30.md](sources/corpus/wb/ch30.md));
  `MomentReckoning`, families `MomentTrigram` and `MomentMewa` (item R2),
  English and Russian; a "The moment" view in the Reckonings list.
  Checked: `MomentTest` (the months' starts follow from one a date; the
  day's spans), `ReckoningsTest` (the day turning at dawn),
  `CatalogTest`, the emulator in English and Russian (22:30 at Kyoto on
  the 11th of the 9th month: khon and 9, by hand), the release build. The readings by the
  time of day (pp. 156–157, read on the scan) added the same day, family
  `MomentPeriod`. The readings by the
  hour's element (pp. 157–161) added the same day, family
  `MomentElement`. Not built: the asker's year, the small reckonings.
- **R4 Combining the readings — planned 2026-10-20** (block
  [58](#block-58); [sources/verdicts.md](sources/verdicts.md)). The
  owner (2026-10-20): the reckonings show each section with its pebbles
  and reading, one by one; they must also be combined and general
  conclusions drawn, for the birth, the marriage match and the others.
  WB gives no single score for a reckoning, but a ladder every reckoning
  climbs part of: the colour of a pebble; the verdict (ཁ་དམར, kha dmar)
  of an aspect, counted, the more winning, a tie speckled; the verdicts
  read as a set (all four alike; the birth's four mothers, sons and
  friends; the dead's thirteenth point over the twelve); the set placed
  in a life (whose aspect matters most, which part of life a sign rules,
  each aspect's domain); and the whole: the birth by "the good results
  greater and more" (vol. 1, p. 349) and its twenty-one kinds of child
  (pp. 338–342), the match by the spouse of karma, kin or enmity and the
  notes' "good and bad in general" (vol. 2, p. 524), the illness by the
  element that is most (p. 435), each with its remedies. Most of it is
  found in the etext only: RD18–RD28 read it on the scan. **To build**,
  cut to what the readings confirm: a *Together* part atop each
  reckoning, with each aspect's verdict, the set readings that hold,
  whose aspect and which part of life, WB's rule for the whole with its
  reasons named, and the remedies gathered as one *Remedy* row (Y1); no
  number WB does not count; the sections below unchanged. First the
  birth (RD19) and the match (RD21), then the year of age (RD20), the
  others as they are built (H2 takes the illness's, RD22). **Done when**
  as R2… above. **The match's Together built 2026-10-22**
  (block 58, SPEC §5.9.3): a "Together" section atop the match, its kinds
  of wife read whole (all four of karma, kin or enmity, or mixed, weighed
  in general, no count), the bad karma reckoning's overruling stated, and
  the Remedy rows of every bad or mixed point below gathered into one;
  family `MatchTogether` (item R3), English and Russian. Checked:
  `BirthTest`, `CatalogTest`, `:app:testDebugUnitTest`, the emulator in
  English (a fire dragon man and an earth sheep woman, all of karma, the
  gathered remedies) and Russian (a water pig man and an earth sheep
  woman, mixed), the release build (no raw keys). **The birth's Together built
  2026-10-22** (block 58, SPEC §5.9.2), after open questions 184 and 185
  ([claims/birth-hundred-board.md](sources/claims/birth-hundred-board.md),
  [claims/birth-children-no-count.md](sources/claims/birth-children-no-count.md))
  and R2m: a "Together" section atop the birth, the hundred's twenty
  deciding pebbles weighed by p. 349's rule (good, bad or even by the
  good pebbles' number) with the bad pebbles' and bad sets' remedies
  gathered, the sets of p. 338 that hold (the four mothers, many white
  or black, the four sons and friends, own against enemy for the life
  force, destiny and luck; rising read as the pebble white by the notes'
  gloss of the five doors, p. 484, and Lha mo tshul khrims's
  restatement), and how the board is read whole (p. 331) as a reading
  beside the drawn board; families `BirthTogether`, `BirthSet`,
  `BirthBoard` (item R2), English and Russian. Checked: `BirthTest` (the
  sheet's birth: mothers two and two, many black, sons mixed, friends
  black, 8 good of 20, weighs bad), `CatalogTest`, `:app:testDebugUnitTest`,
  the emulator in English and Russian (the sheet's birth: the section,
  the gathered remedies, the board's reading). Not built: the twenty-one
  children (each by conditions together, several the mother's obstacle
  reckoning at the birth or observations; no text names one on part of
  them), the board's patterns counted,
  the karma reckoning reckoned over the match (open question 210).
  **The year of age's Together built 2026-10-25** (block 58, SPEC
  §5.9.1, D17): a "Together" section atop the year, the four classes'
  verdicts gathered (p. 385) and read by the aspect that matters most,
  with the Remedy rows of every black or speckled pebble, bad stage and
  standing obstacle gathered into one; then each obstacle graded by the
  notes' meeting with the four aspects (vol. 2, pp. 492–494): the harsh
  years and the undertaker where the year meets an aspect as enemy, the
  tombs a great or small danger by the vitality's meeting, the
  nine-multiples' tomb years bad or mild against the year's destiny; the
  cleared ones and WB's two glories left out. `YearReckoning.graded`,
  `together`, `standing`, families `YearTogether` and `YearGrade` (item
  R2), English and Russian. Checked: `YearOfLifeTest` (a fire dragon of
  1976: the water dog's seventh harsh by the destiny's enemy, the fire
  dog's own great tomb a great danger, the iron mouse's combined
  nine-multiple once and mild; across 1977–2070 a harsh year cleared
  exactly where no aspect meets an enemy), `CatalogTest`,
  `:app:testDebugUnitTest`, the emulator in English and Russian (a fire
  dragon man in 2020: white together, the progressed sign's seventh harsh,
  its tomb a great danger, the combined nine-multiple mild; the gathered
  remedies; 2026 with none graded), the release build (no raw keys). Not
  built: the *dza zor*, the la's own six.
- **R5 The Together everywhere WB sums up — planned 2026-10-27** (block
  [60](#block-60); [sources/verdicts.md](sources/verdicts.md)). The owner
  (2026-10-27): wherever WB gives a summary, the reckoning shows it at
  the top, as the birth, the match and the year of age already do (R4).
  WB sums no whole reckoning (RD23); what it does give, reckoning by
  reckoning, beyond the three built:
  - **The moment** (SPEC §5.9.5; built whole in R2z, with no summary).
    The chapter closes on one count, the moment's own: "the fighting
    enemies are reckoned taking the time of reckoning as the year of the
    one reckoned: the life force, body, power and luck fight; count white
    and black and lay the verdict" (vol. 2, p. 172, on the scan); the
    notes (p. 537) lay it as ch. 26's and 27's like reckonings, the
    moment in the place of the asker's year. And each of the eight
    places has three, the cutting, the rise and decline and the verdict
    (p. 166), "the verdict laid by the two together" (p. 168; question
    423). **To build**: the fighting enemies, a section of their own
    with their pebbles, as RD58 reads them; a *Together* atop the moment
    with their verdict, white, black or a pair by the count (p. 50's
    rule, RD18), read by the aspects' domains (vol. 2, p. 22) and, if
    RD58 finds ch. 26's board in it, by its groups and parts of life
    (vol. 1, p. 471); each place's verdict where both its cutting and its
    rise and decline are reckoned; the Remedy rows below gathered (the
    time of day's, the hour's element's, the trigram's). Ch. 30 turns no
    verdict into a rite (RD23): none is added to the verdicts.
  - **The dead** (SPEC §5.9.4). The whole (pp. 56–57) stands among each
    dead's rows: it moves into a *Together* atop each dead, with the
    time of death's one general verdict over its twenty roots (the
    notes, p. 503), counted white and black, where RD58 finds the twenty
    reckoned, and the rites and provisions below gathered into one
    Remedy row. Each of the others joins it when its roots are built: the
    thirteenth point's verdict over its eleven roots, which sizes the
    rites (p. 50; question 212), needs the element's pebble and the
    trigram's test; the rebirth over twelve (the notes, p. 501) and the
    funeral share (p. 500) the element's pebble.
  - **The illness** (SPEC §5.9.8, §10.10). WB names the illness by the
    element that is most (p. 435), the spirit by the body's black
    pebbles (p. 425), each plank-tree's verdict (pp. 422–423) and the
    class by the white against the black of the fifteen (p. 425).
    **To build**: a *Together* under "Fell ill at": the illness named,
    the harmful spirit, the four plank-trees' verdicts and the blocked
    doors in one place, the remedies below gathered; the nine classes
    when RD58 settles question 229.
  - **None**: the thirty starting points and the thirteen circles, which
    WB never sums over all thirty or all thirteen (RD23): each point and
    circle keeps its own board and pebbles. The meadow's ornament and
    Sprugtön's reckoning bring their five verdicts by aspect (p. 22) when
    they are built. Left with R4: the birth's twenty-one children.
  - **Done when** as R2… above, with each *Together*'s rule cited in the
    SPEC section of its reckoning, no number WB does not count, the
    sections below unchanged.
  - **Built 2026-10-31** (block 60, SPEC §5.9.4, §5.9.5, §5.9.8, §10.10).
    *The moment*: a Together under the subtitle with, for the person
    chosen by day, the fighting enemies' verdict (p. 172) and the wealth's
    (p. 168), the same rows as below, and one Remedy row gathering the time
    of day's, the hour's element's and the trigram's (family
    `MomentTogether`); no other place's verdict, WB laying none by count
    (question 427), and no rite added. *The dead*: the whole (pp. 56–57)
    moved into a Together atop each dead, a line where neither colour has
    three of the four, and one Remedy row gathering every reading's rites
    and provisions shown for that dead (family `DeadTogether`). *The
    illness*: a Together under "Fell ill at" with the illness named
    (p. 435), the spirit by the body's black (p. 425), the four
    plank-trees in one row (pp. 422–423), the blocked doors (p. 419) and
    the nine classes (p. 425; the notes, p. 496), counted on the body's
    fifteen (a stated choice) by the difference of white and black, a
    speckled pebble in neither, each class with its rites; one Remedy row
    gathering the view's (a starting point mostly white left out)
    (families `IllnessClass`, `IllnessTogether`; `IllnessClass.of`,
    `IllnessBoard.bodyClass`). Checked: `IllnessTest` (the nine classes
    by the notes' examples and the even and unread differences),
    `CatalogTest` (the four families in the shape, item R5),
    `:app:testDebugUnitTest`, the emulator in English and Russian (a fire
    dragon man of 1976 at 18:43 on 2026-10-31: 18 white and 6 black, the
    wealth not there, the trigram's rite gathered; a father who died
    2001-07-10, an untimely death, and one of 2001-05-10 and a mother of
    2019-11-02 on neither whole, their rites gathered; the illness at
    that hour with its four plank-trees, two blocked doors and a fourth
    more white of the body's eight white and four black; a birth of 1965
    with six and four, no class; no one chosen, the line asking for the
    sick person). **Left**: the dead's general verdict over its twenty
    roots (the notes, p. 503), most of which the view does not reckon
    (the nine-eyes, the five grave-eyes by aspect, the clan element), and
    with it the thirteenth point's and the rebirth's verdicts; a class for
    a difference of one, two, or seven and more (question 428), which
    about half the birth years reckoned in 2026 fall on; the meadow's
    ornament and Sprugtön's reckoning, not built.
  - **The rites listed 2026-10-31** (the owner, on the illness's long
    Remedy row: "keep it, list the rites, sort them from most popular and
    general to more peculiar and specific"). Every Together's Remedy row,
    R4's and R5's, lists its rites one to a line, each once, ranked by how
    many remedy rows of the catalog name what they name (`Rites`, SPEC
    §5.9.1's *Together*; `RitesTest`, every remedy row of both languages
    split into whole rites). One Russian row mended to carry its
    pronouns as the English does («уложите её в постель и отошлите её»).
    Checked on the emulator: the illness of a 1976 fire dragon man, 74
    rites in English and 73 in Russian, thread-crosses and tormas first,
    the belt for a fisherman last.
- <a id="r6"></a>**R6 Ch. 27's small reckonings by the year — planned and built 2026-10-31** (block
  [61](#block-61), SPEC §5.9.9; [sources/corpus/wb/ch27.md](sources/corpus/wb/ch27.md)).
  The goal of 2026-10-31 ("implement 3 upgrade blocks, one at a time,
  with investigation and reading if needed") found no block left that
  waits on nothing; ch. 27's small reckonings are read on the scan (RD38,
  RD51, RD89, RD90) and named in the colophon, and SPEC §5.9.6 listed
  them as not calculated. Built: `SmallReckonings` (core), the four
  starting points of p. 17 (`StartingPoint`, `StartingCheck`), the la's
  wandering and decline (`LaWander`, `LaDecline`), the grave entered
  with its gentle or rough by sex, the end of the womb (`WombEnd`), the
  birth by the year's power; six families (`StartingCut`, `LaWander`,
  `LaDecline`, `GraveEntered`, `WombEnd`, `BirthPower`, item R6) in
  English and Russian; "The small reckonings" in the Reckonings list,
  stepped by year. Stated choices: the count down inclusive as the
  circles' up (D19); the checks counted inclusively and fought like with
  like; the bare «ཁམས» the power's (question 479). Left out: the black
  nine-eye (question 506), the household's trigrams (pp. 14–15, 17), the
  bones' reckoning (a casting), the rounds of pp. 17–19 (R7).
  Checked: `SmallReckoningsTest` (the starts of a wood person, the count
  down, the four checks from the wood rat and their cuts, the la's
  triads, the grave and its sex, the womb's end), `CatalogTest` (six
  families, item R6), `:app:testDebugUnitTest`, the emulator in English
  and Russian (a man of 1990, an iron horse, in 2026: the la wanders
  north, six checks cut, the support peg's sheet; in 2027 none), at font
  scale 2.0 and in landscape.
- <a id="r7"></a>**R7 The rounds by age of pp. 18–19 — planned and built 2026-10-31** (block
  [62](#block-62), SPEC §5.9.9). The wheel's full depth, the gods' and
  demons' trade and the peacock with crossed necks by their cuts; the
  yungdrung, the yellow lord, the cock's black trail and the
  rhinoceros, outer, inner and the woman's, by the signs printed;
  `Round`, `Rounds` (core), families `RoundCut`, `RoundSign` (item R7),
  English and Russian; a section "The rounds by age" in the small
  reckonings. Stated choices: the man's or the woman's round by the
  person's sex; the woman's peacock counted down "as above". Left out:
  the Chinese lord's banner and the ogre's round (their terms unread),
  the element enemies left "to intelligence".
  Checked: `SmallReckoningsTest` (the wheel's starts, the woman's count
  up, every check's cut over sixty years, the swastika's sign only for a
  water life force and destiny, the black trail's), `CatalogTest` (two
  families, item R7), `:app:testDebugUnitTest`, the emulator in English
  (a man of 1990: the black trail on the wood ox, its sheet) and Russian
  (women of 1985–1994: the wheel's life force cut by the earth mouse,
  its sheet; the peacock, the black trail, the rhinoceros).
- <a id="r8"></a>**R8 The reckonings of the time of asking — planned and built 2026-10-31** (block
  [63](#block-63), SPEC §5.9.9). Brahmā's month for one gone abroad
  (pp. 13–14, read on the scan by RD38), each aspect against the month
  of asking with the month's element, and the signs of p. 19 (the
  demons' door, the linked letters, the yellow light of li, the hour's
  rhinoceros, the goat horn) on the moment's view, for the person
  chosen; `Asking` (core), families `Abroad`, `AskingSign` (item R8),
  English and Russian. Stated choice: «སྟོངས», empty, is the son. Left
  out: the red and black star, the inner goat horn, the casting's hour.
  It replaces the meadow's ornament, first planned as R8: KD's sheet
  does not settle it (claims/kd-meadow-sheet-not-reproduced.md).
  Checked: `SmallReckoningsTest` (the wood monkey's aspects against a
  fire and a wood month, the fire meeting within by aspect; the demons'
  door, the hour's rhinoceros and both goat horns, the linked letters,
  the yellow light), `CatalogTest` (two families and the signs' names,
  item R8), `:app:testDebugUnitTest`, the emulator in English (a man of
  1990 by night: the earth mouse month, his life force empty, only the
  demons' door reckoned) and Russian (women of 1958 and 1970 at 17:30 in
  Kyoto: the hour's rhinoceros on the wood bird hour). The release
  build, signed with the debug key, over blocks 61–63 in both
  languages: the small reckonings, the rounds and the moment's new
  section, no raw catalog keys.
- <a id="r9"></a>**R9 The household round — planned and built 2026-11-05** (block
  [58](#block-58), SPEC §5.9.10). RD43, RD54 and the claims *household-round-…*
  left of question 258 only the speckled pebble: the zigzag runs for any
  count, the fold by the notes' way, four rows and their leftovers. A view
  of its own after the year of age, stepped by year: `HouseholdRound`
  (core), `Reckonings.household`, `HouseholdRoundView`, seven families of
  places and `HouseholdTogether` (item R9), English and Russian. Stated
  choices: a speckled pebble stays speckled with no line (question 318);
  the enemy's place read by its first three. Left out: the wealth's places
  (question 319), the verdicts when many share a mewa (pp. 407–408, how
  many is many: question 158), the household's trigrams, the three
  unsettled words of the rites. Checked: `HouseholdTest` (the notes' zigzag
  and fold of five, the seven of the claim, four and six, the order, a
  member's column), `CatalogTest`, `ReckoningsTest`, the emulator in
  English and Russian (six of a test house, its Together and rows; seven
  with both leftovers; three with the needed line and two not counted),
  font scale 2.0 and landscape in Russian, the release build in both, no
  raw keys.
- **Blocks.** R1 is [28](#block-28), reading [RD11](sources/readings/rd11.md) and waiting on no
  build; R2… is [31](#block-31), each reckoning reading its own
  ([RD12](sources/readings/rd12.md), [RD13](sources/readings/rd13.md), [RD15](sources/readings/rd15.md), [RD16](sources/readings/rd16.md), [RD17](sources/readings/rd17.md)) and waiting on 28 and, for what needs
  relatives, on [27](#block-27) (P1). [29](#block-29) (P2) and [32](#block-32) (H2) wait
  on R1. R4 is [58](#block-58), reading [RD18](sources/readings/rd18.md)–[RD28](sources/readings/rd28.md) and
  waiting on [31](#block-31). R5 is [60](#block-60), reading
  [RD58](sources/readings/rd58.md) and waiting on 58.
- **Done when** (each item): its readings in the catalog with WB as their
  source; vectors from Dorje's charts where they exist; `CatalogTest`;
  SPEC; both languages on the emulator; the release build checked.

### <a id="y1"></a>Y1. The year of age read for action — built 2026-10-16 (SPEC §5.9.1, §8.1, §10.11)

- **Gap** (the owner, 2026-10-16). The year sheet's readings gave the
  verdict and little else: "Vitality · Death" opened on "Death:
  prosperity lost. The worst: two black pebbles", the nine-multiples and
  the progressed sign's meetings named no remedy, and where WB gives one
  it stood last, after a long omen. A Western reader takes "death" as a
  verdict on the person. The owner's ask: the points to weigh and the
  practices that counterbalance, faithful to the sources.
- **Decided** (the owner, 2026-10-16). No "another view" anywhere, in
  any reading: to a Western reader an alternative is uncertainty, not a
  call to act (SPEC §8.1, the row removed from `ReadingRow`). One
  *Remedy* row for what the person does and the rites alike: the reader
  is a ngakpa, practitioner and ritualist at once. The stages are named
  as the energy's, "energy: death stage", never a bare "death". WB's own
  framing goes in (pp. 415–416, "treat the black pebbles in earnest"),
  and the screen runs as WB weighs it, the predictive pebble first.
- **Built.** What matters most for the person (ch. 20, p. 242; pp.
  415–416; `Care`), first under the pebbles; each aspect's predictive
  pebble with its stage under it, then the grid. The ten year families
  rewritten in the shape (ruling first, images after, remedies,
  spirits and illnesses as rows), in English and Russian, and taken out
  of X10's allowance as Y1 with none. Shared remedies once for their
  group (`Reading.alsoRows`): the own year's and the seventh's general
  rites, the tombs', and the nine-multiples' cure, which p. 414 gives for
  every kind, so the single nine-multiples now have it. A bad stage's
  remedy: the aspect's decline (p. 409), then the stage's own rite from
  the illness reckoning's twelve stages, where p. 409 sends it (ch. 25,
  pp. 440–442, read in this block: Yigdzin-1, every rite line and the
  bad stages' spirits on the scan; health.md). WB's Bonpo rites there are
  left out of the rows.
- **Checked.** `:core:test`, `:app:testDebugUnitTest`; on the emulator a
  man born in a wood tiger year in 2026, whose vitality and destiny stand
  in wood's death stage: the order, the marker and the death stage's
  sheet; store shot 7 retaken in both languages (only it changed).
- **Not built.** Where WB names no remedy (one white and one black on
  the destiny, the progressed sign on one's own sign, its seventh or the
  enemy of the vitality, the black undertakers, the progressed sign on
  a tomb), none is written; the relatives' obstacles (P2) are in the
  shape already and name none either.

## Dreams

### <a id="s"></a>S. Dreams and their reading — asked 2026-11-09 (question q784)

- **Why.** The owner asked (2026-11-09) whether written sources on
  reading dreams exist and whether any ties them to the calendar.
  [q784](sources/questions/q0784.md) answers: they exist on both sides,
  and the one time rule found is the watch of the night the dream came
  in; no source found reads a dream by the lunar day, the weekday, the
  month or the year. In Japan a dream meets the calendar once, in the
  first dream of the year (初夢). The texts found are registered in
  [sources.yaml](sources/sources.yaml) (SVO, SVI, LGD, KCM, RST, RRT,
  DTD, RBG, SKP, KDL, MDP, KBS, TDR, SRM, GNC, SCH, EB9), all rank 3,
  below WB's own dream omens (ch. 30) and the Four Tantras (ST).
- **What the pool holds** (q784): WB's dream omens before the asking or
  the reckoning (ch. 30, p. 144; built, the family `MomentSign.DREAM`),
  dreams as symptoms of the sick by birth animal and sme ba (ch. 25),
  in the sixty years (ch. 18), the turtle classes (ch. 27) and the
  years of life, before the grave ground (ch. 32), and the clan's token
  animal found from dreams (the digest, p. 474); the Four Tantras'
  Explanatory Tantra ch. 7, dreams the distant and uncertain signs of
  death, and its dreams of nāga illness, fever, pregnancy and poison
  (ST, etext); the Svapnohana whole in the etext.

#### <a id="s1"></a>S1 The dream manuals read — planned 2026-11-09

- **Work.** RD207–RD212 and RD214 read the registered texts: the
  Svapnohana and Advayavajra's examination on the Derge scan, the Lama
  Gongdü's signs, the short manuals, the deity rites, the Four Tantras'
  passages on the scan, Klong rdol bla ma's methods and the folk
  collection, and Scheuermann's study for its facts. Each passage in
  Tibetan with the English beside it; each method's rule on *when* a
  dream counts (the watch of the night, dawn, the lunar day of the rite)
  as a claim; a table at the end of which text gives which time rule.
  Then, for S2, [RD215](sources/readings/rd215.md) settles the watches of the night in clock
  terms and [RD216](sources/readings/rd216.md) gathers every read image into one catalogue
  with each text's verdict.
- **What to settle.** Whether any manual names a date, weekday, mansion
  or month (none did in q784's searches); the variants of the
  watch-of-the-night spans; what a bad dream's remedy is in each
  tradition; and where the manuals and WB's ch. 30 overlap, WB stands
  (`.agents/rules/sources.md`).
- **Check.** Every topic file holds its reading; `kb.py check` and
  `SourcesTest` clean; the readings marked done in the table.
- **Read 2026-11-09** (RD207–RD278; most in part, see their rows):
  - **Time.** No text read ties a dream or its fruit to a lunar day,
    weekday or month; the only calendar ties are the Ebara dream book's
    table of days a dream is not told (the same as the 万代大雑書's ゆ六),
    one autumn rule, and the Aṅgavijjā's dating of the dream by fortnight
    and season. The watch of the night is the one time rule. The
    Svapnohana's series (a year, eight months, three months, half a
    month, ten days at dawn) is the Brahmavaivartapurāṇa's whole (the
    Atharva-Veda appendix has the same five spans; Matsya and Agni have
    six months for the second watch; the Kālaprakāśikā a year, half a
    year, three months, a month, twelve days); the Four Tantras' own
    rule (Explanatory Tantra ch. 7: the first part of the night
    forgotten, no fruit; only the dawn dream counts) is two-way and gives
    no spans; the Lama Gongdü, Klong rdol's text (RST, KBS, one witness)
    and SVI cut the night in three; DTD examines the last of four
    watches. No Tibetan source bounds the watches by the clock
    (`claims/night-watches.md`); the table of the rules by text is in
    `claims/dream-catalogue.md`.
  - **Images.** `claims/dream-catalogue.md`: 98 images, the Four Tantras'
    ch. 7 list of bad dreams of the sick (Drathang, Chag-po-ri prints)
    above WB ch. 25; five words still unsettled
    (`dream-unsettled-words`).
  - **Prints.** The Svapnohana is read whole on the Peking print and
    placed in the Co ne (vol. 28, 133b–135a, through the rKTs
    catalogue; the fourth-watch line is in the Co ne, Narthang and
    gser bris ma, only Peking omits it); «རྟ་བླ་མོ» is a centipede and a
    snake; Advayavajra's examination is in Peking vol. 46 and the Co ne
    vol. 49.
- **Further readings needed** (2026-11-09, after RD278):

  | What | Blocked by | State |
  | --- | --- | --- |
  | Scheuermann's chapter on the Svapnohana (RD214, RD257) | Brill's human check; needs the owner's PDF or a library copy | Abstract and Stearns, Wayman read |
  | The Ebara reprint's own 大雑書 (q786) | Not online | The 夢占吉凶秘傳書 read on the 国文研 copy (RD261) |
  | The Four Tantras ch. 7 verse on the Serthang print | Printed pp. 31–32 absent from the pool's scan | Drathang, Chag-po-ri prints read (RD268, RD270, RD275) |
  | The Co ne Svapnohana letter by letter | Worn bitonal scan, no sharper copy | By vote of runs (RD276) |
  | Single Peking stacks (about nine places) | Blur at 40 px | Doubts listed in svo:p271d |
  | Negelein's i (Leipzig 1178, "three fortnights") and Oxford d. 215 | No open images | Penn, Srinagar, Ramtek read: a month for the fourth watch (RD277) |
  | The Four Tantras ch. 7 line 17 («བཟང་བ»/«བཟད་པ») on the Drathang I1KG116089, I3CN1705, I4CZ327147 | Not yet read | Four prints each way (RD275, RD279) |
  | TDR's scan (W1PD2 I1PD407) and GNC's headless manuscript | Restricted scan; unresolved hand | Etext and machine only (RD240, RD241) |
  | RBG vol. 3 pp. 203–205 | Only the archive.org loan | Not read |
  | Older Indian source of the five-span series; the Brahmavaivarta's date | Hazra, Rocher unread | Unsettled (RD272) |
  | The goods of gossip (རམ་རུག, the plant) | No headword in the dictionaries | Rite substances, plant unknown (RD271) |

#### <a id="s2"></a>S2 A dream reading in the app — planned 2026-11-09, built 2026-11-11 (block 73)

- **Gap.** The app shows WB's dream omens as observed signs of the
  moment's reckoning (SPEC §5.9.5) and nothing else on dreams. No text
  ties a dream to the day (q784), so the reading is not an election,
  which searches days for a work, and no row of the day page follows
  from the sources: it is a reckoning with inputs, like the illness
  reckoning (H2), whose input is what was dreamt and when, and whose
  output is each image's verdict. Free text is not an option: the app
  is offline and has no language model, and the catalogue is finite.
- **Design** (the owner, 2026-11-09, after the sources of q784):
  - **The screen.** "Read a dream" in the Reckonings list (§10.11) and
    a link from the moment screen's "Dreams before the reckoning"
    sheet; a full screen with a back arrow. **The Tibetan and the
    Japanese readings are two pages of the screen, never mixed** (the
    owner, 2026-11-10): the header carries the calendar's pill, which
    names the page shown and swaps it. The Tibetan page is this item
    and block 73, **built and released first**; the Japanese page is
    [S4](#s4), and until it is built the pill is not shown (a stated
    choice).
  - **When.** The night: by default the night before the shown day,
    since the Tibetan day turns at 05:00 and last night belongs to
    today (SPEC §3). Then the part of the night, the one time rule any
    source gives. **Only the dawn dream counts** (the owner,
    2026-11-10, after the readings RD353–RD385): the Mañjuśrī root
    tantra's fourth watch alone «comes true» (mmk.1:p397-399), Marpa's
    saying in the third Karmapa's verses makes the dusk dream habit,
    the midnight dream the power of spirits and the dawn dream true
    (rrd.5:p57-59), the Sakya manuals call the first watch mixed with
    the day and the middle ones deep sleep (rsk:p459-461), and the
    Four Tantras let the early night's dream bear no fruit; the
    Svapnohana alone gives every watch a span. So: a chip row, dusk
    (སྲོད, srod), the middle of the night (ནམ་ཕྱེད, nam phyed) and dawn
    (ཐོ་རངས, tho rangs); or a clock time, mapped on the night from
    sunset to sunrise in four equal parts (`SunTimes`; Shes rab 'od
    zer cuts the night «in four equal parts», snz:p428-429; no source
    bounds a watch by the clock, [RD215](sources/readings/rd215.md)): the first quarter
    dusk, the second and third the middle, the last dawn.
    - **Dawn.** The dream is read: the image rows below. **No fruit
      date and no span** (the owner, 2026-11-10): the Svapnohana, the
      one text that gives spans, is not a first-rank source, and
      practitioners reckon the time differently, so the screen names
      none.
    - **Dusk.** One line and no image rows: a dream of the day's
      habits, not read.
    - **The middle of the night.** One line and no image rows, **in
      Marpa's words first: the power of spirits** (གདོན་དབང, gdon
      dbang). The owner (2026-11-10) wants Marpa's view of the
      spirits' part in the middle watch looked at more closely before
      the line is worded: [RD387](sources/readings/rd387.md) reads the saying's source,
      what the spirits' dream is and what is done about it (Rngog's
      «midnight, Māra», Klong rdol's «demons' play», the midnight
      dream of the death signs in Marpa's four sheets, the Lama
      Gongdü's «afflictions» beside it).
    - **Neither asleep nor awake.** The owner (2026-11-10):
      practitioners of tantra and meditation may have states of
      consciousness before falling asleep or before waking that are
      neither sleep nor waking; such a state is usually well aware of
      itself and may bring feelings and visions of every kind. It is
      not a dream and not an input of the screen yet: **every reading
      first notes whether a source names that state and what it says
      of the visions in it**, and [RD388](sources/readings/rd388.md) gathers what the
      pool and the texts hold (the signs «in the states of slept and
      not slept», svo:i533; the deity «seen directly, in a dream or in
      a meditation experience», svo:p499-500; Mipham's mantras for
      dream and experience, mph.128:i189-192; clear light (འོད་གསལ,
      'od gsal) at gung in the third Karmapa's six sessions,
      rrd.5:p111-112; vision, experience and dream as three ranks in
      Rtsa gsum gling pa's cycle, RD363). What the screen does with it
      is the owner's to decide after that reading.
  - **The dreamer is ill.** A checkbox among the inputs, not a section
    (the owner, 2026-11-09). Set, **the Four Tantras' own rule of the
    night takes the place of the line above** (the owner, 2026-11-10;
    the Four Tantras stand above the other texts on medicine): the
    early night's dream is forgotten and bears no fruit, the dawn
    dream seen clearly bears fruit, and a dream of the morning after
    which one does not sleep again bears fruit that same day (ch. 7
    with Byang pa's commentary, dds.20:p213-220, dds.21:p234-235).
    Also, when set, the Four Tantras' dream readings
    (ST, RD211) join the images' rows in their place in the catalogue,
    each saying what the dream marks for a sick person ("marks an
    illness sent by the nāgas", "a distant and uncertain sign of
    death, turned back by merit, recitation and the yidam") with its
    remedy; unset, the medical images are not offered. The Four
    Tantras stand above WB on medicine (SPEC §8.1), so where WB ch. 25
    and ST both read a sick person's dream, ST's row is the one shown.
  - **What.** The dream images as a grouped, searchable multi-select,
    the election's work picker generalised (§10.8): groups by source
    text in rank order, WB's good and bad dreams (ch. 30, the
    `MomentSign.DREAM` rows reused, never copied), the Svapnohana's
    catalogue, the Lama Gongdü's signs and the short manuals as S1
    reads them, the Four Tantras' when the dreamer is ill; each image a
    toggle, several per dream the normal case; a search over the
    images' names in the app's language. An image two texts both read
    is one entry, with each text's verdict as a row, WB first
    ([RD216](sources/readings/rd216.md)'s catalogue).
  - **The reading.** The line of the part of the night first; then,
    for a dawn dream, one row per chosen image, its verdict and tone dot, under its text's heading, in the
    shape of SPEC §8.1 (English and Russian, `CatalogTest`); one Remedy
    row for a bad dream (WB: incense smoke and washing, then striving
    for good omens again; SVO: a fire offering of red sandalwood and
    reading the text in the morning), each once. **No net verdict**: no
    source sums images, so the screen never calls the dream good or bad
    as a whole; each image speaks for itself (the rule of the brief,
    which never shows outweighed factors, applied the other way: nothing
    is weighed).
  - **Core.** `DreamReading` in `core/tibetan/Dream.kt`: the watch from
    a clock time and the night's sun times, the catalogue as a family per text (`DreamImage` entries
    keyed by text and image, verdict tone, medical flag) with their
    catalog entries; the CLI prints a dream read for a date, a watch and
    a list of images.
- **Stated choices**, for the owner to overrule: the clock time mapped
  on equal quarters of the night from sunset to sunrise (Shes rab 'od
  zer's «four equal parts»; no source bounds them by the clock, so the
  screen says so); the image picker offered for a dawn dream only; the
  pill hidden until S4 is built; an image whose verdict rests on an
  unsettled word is not offered (as the moment's signs, §5.9.5); the
  deity rites' asked-for dreams (TDR, SRM, GNC, RD210) and Mipham's
  methods of asking for a dream (RD362) are not an input until the
  owner wants them, then as a "Dreamt after a rite" chip.
- **Block.** [73](#block-73); reads [RD207](sources/readings/rd207.md)–[RD212](sources/readings/rd212.md),
  [RD215](sources/readings/rd215.md), [RD216](sources/readings/rd216.md) and the readings of 2026-11-10
  ([RD370](sources/readings/rd370.md), [RD372](sources/readings/rd372.md), [RD374](sources/readings/rd374.md), [RD377](sources/readings/rd377.md),
  [RD384](sources/readings/rd384.md)); [RD387](sources/readings/rd387.md) before the middle watch's line is
  worded, [RD388](sources/readings/rd388.md) for the state neither asleep nor awake ([RD214](sources/readings/rd214.md) beside, access permitting); waits on no block (the moment screen and the work picker
  are built).
- **Done when.** `DreamTest`: the watches of a night in Lhasa in
  summer and winter from `SunTimes`, a clock time at the night's
  quarters, no fruit date or span on any reading, the Four Tantras'
  rule with the dreamer ill; a catalogue entry per read
  image; `CatalogTest` with no allowance; `:app:testDebugUnitTest`
  (`ReckoningsTest` with the new entry); `kb.py check`; on the emulator
  in English and Russian: the picker, the search, a dream of three
  images at dawn, the same with "The dreamer is ill" set, a dream of
  the middle of the night (its line, no rows); the release-build check (new enums);
  SPEC §5.9.11 (new), §10.11 and §8.2, this item, the README, both
  listings, a screenshot of the reading, the website and the GitHub
  description (*Docs on every feature merge*).

- **Built 2026-11-11** (block 73; SPEC §5.9.11, §10.11, §8.2): `DreamReading`,
  `DreamNight`, `DreamImage` and `DreamRemedy` in `core/tibetan/Dream.kt`,
  the screen in `app/ui/Dream.kt`, `zanshin --dream` in the CLI. 94 images
  and 219 rows written from the image claims, in English and Russian. The
  middle of the night's line follows Marpa's song in his Lives (the
  demons' display, not to be trusted; RD390) with Karma chags med's gods
  and spirits (RD405), not the third Karmapa's paraphrase. Choices made
  in the build, for the owner to overrule: the text headings name each
  text by its tradition, not by title or author, since §8.1 and
  `TranslationsTest` bar a source's name from the interface ("Omens of the
  astrologers" for WB ch. 30, "Medicine, for the sick" for the Four
  Tantras, "A treasure teaching" for the Lama Gongdü, and on); Klong rdol's
  own text and the article quoting it are one row; the images are grouped
  by the catalogue's themes, not by text, since an image several texts read
  is one entry; WB's row of an image is its moment sign's whole reading,
  reused, so it names the sign's other images too; an inner quarter's bound
  is taken up to the whole minute; the pregnant woman's dream, the goods of
  gossip (its one row unsettled), the Four Tantras' "any dream a distant
  sign of death" (now their Remedy line) and WB ch. 25's skull rite are not
  images. The state neither asleep nor awake (RD388, RD389) is not on the
  screen: the owner's to decide.
- **Checked.** `DreamTest` (Lhasa's nights in June and December, the
  quarters, a clock time, no span in any text, the ill rule and rows, the
  remedies, every key in both languages), `CatalogTest` with no allowance,
  `:app:testDebugUnitTest` (`ReckoningsTest` with the new entry), on the
  emulator in English and Russian (the picker, the search, a dawn dream of
  three images, the same with the dreamer ill, the middle of the night's
  line with no rows, a clock time), the release build (no raw keys), the
  store shot 11 in both languages and the website wide and at phone width.

#### <a id="s3"></a>S3 The first dream of the year on the 旧暦 page — built 2026-12-14

- **Gap.** 初夢, the first dream of the year, is a dated observance: the
  dream of the night of 2 January today, earlier of the night of 節分
  before 立春 and then of New Year's night, with the 宝船 picture under
  the pillow (q784). SPEC §7.3 lists the sekku, 十五夜, 十三夜, 旧正月
  and O-Bon, and nothing of this kind.
- **Work.** RD213 reads the sources (EB9 and the texts 日本大百科全書
  names) for the night's history and any rule the dream book ties to a
  date. Then, on the owner's word, a festival line on 2 January
  ("初夢の夜", labelled Gregorian as O-Bon is), its reading the history
  in a paragraph and the 宝船 custom as a row, in both languages;
  SPEC §7.3 and the listing updated with it (*Docs on every feature
  merge*).
- **Check.** The line on 2 January of two years in `KyurekiElectionTest`'s
  neighbour or a festival test; the reading in the shape of SPEC §8.1.

- **Read 2026-11-10** (RD358, RD364; the owner: to be narrowed in
  further readings): the 歳時記栞草 (1851) defines the 初夢 as the dream
  from the night of New Year's Eve to the dawn of the first day, citing
  a 紀事 not identified (mdz:i7333115); the 東都歳事記 (1838) names no
  初夢 in its entry for the second day; no Edo source for the night of
  2 January has been found, which rests on the encyclopedia alone
  (q917, q1001, q1002, q1016 open). The reading says so; the line's
  date waits on those questions.
- **Built 2026-12-14.** The owner chose both days (2026-12-14): 初夢 on
  1/2 of the kyūreki, the night of late Edo, and on 2 January, labelled
  Gregorian («…, kept by the Gregorian date»), the night of today;
  q917 and q1002 answered on 2026-12-12. The reading is the history in a
  paragraph (日本大百科全書), the 宝船 under the pillow as the practice row,
  sold in Edo on the evenings of the 1st and 2nd (the 守貞謾稿), and the
  picture floated down a river after a bad dream as the remedy, in both
  languages; the fonts' subset gained 夢, 宝 and 船. Checked by
  `:core:test` (`KyurekiTest`: 1/2 of each year and 2 January),
  `:app:testDebugUnitTest`, `ru_check` and on the emulator in English and
  Russian on 2 January 2027 (kyūreki 11/25) and 8 February 2027 (1/2, with
  the Gregorian 初午).

#### <a id="s4"></a>S4 The Japanese dream page — planned 2026-11-10

- **Why.** The owner (2026-11-10): the Japanese dream readings are kept
  completely apart from the Tibetan ones, as a page of their own behind
  the calendar's pill on the dream screen, after the Tibetan page
  ([S2](#s2), block 73) is built and released.
- **What the pool holds.** The table of the days on which a dream is not
  told (夢を見て語らざる日), twelve months each with two groups of day
  branches, in four prints with the same cells (mdz:p11, mdz:i234427b,
  mdz:i183121, eb9:i9), one closing «右の日ミる夢ハ善悪とも語らず»; no
  legend for the two groups in any print (q785, q1028) and no Chinese
  source (RD375, RD380). A reading of the dream by the day in one book
  of 1857, the 夢合長寿鑑絵抄: sixty cells for the days of the cycle
  (六甲の夢うらなひ) and twelve for the day officers (十二直夢占),
  27 of the sixty read in part, its source unknown (mdz:i426556b,
  q1051). A charm for a bad dream (夢合早占大成, 清明秘鈔夢判事).
- **Work, before any design.** The cells left in part read; another
  print or the source of the sixty cells sought; then the owner decides
  what the page shows: the not-told days are reckoned from the month
  and the day's branch, which the 旧暦 engine has.
- **Block.** None yet: it follows the release of block 73.

## Appearance

### <a id="a1"></a>A1. Light theme and colour themes — planned 2026-10-11, built 2026-10-15: System, Ink, Paper and Night (block 33), Maroon and Sepia (block 38) (SPEC §10.1, §10.3, §10.5, §10.7)

- **Gap.** The app is dark only (SPEC §10.1, "in 1.0"): `Palette` in
  `ui/Theme.kt` is one object of fixed colours, read directly about 510
  times in 20 files, 29 of them inside Canvas drawing (`Diagrams.kt`,
  `CueGlyphs.kt`, `HoursRow.kt`, …); `themes.xml` paints the window ink
  before Compose and sets light status-bar icons off. In daylight, and
  for readers who find light text on black hard to read, there is no
  other choice.
- **Work.**
  - **The palette as a theme.** `Palette`'s roles stay (ink, surface,
    raised, selected, line, lineStrong, text, muted, faint, off,
    saffron, vermilion, scrim; the tones good, bad, mixed) and become a
    `ZanshinColors` value per theme, given through a CompositionLocal,
    so the call sites keep their names; the Canvas code reads its
    colours before it draws. `ZanshinTheme` builds the Material scheme
    from it, `lightColorScheme` for the light ones.
  - **Colours that are not roles.** The sme ba's printed colours and
    the nine stars' (`smeBaColour`, `starColour`) keep their hues on
    every theme, the white box and the black box outlined where they
    meet a page of their own lightness; the element colours of T3, now
    lightened for the dark page, get a darker set for the light themes,
    each element told apart from the others and from the tones.
  - **The themes** (D5, settled): **System**, Ink or Paper by the phone's
    dark setting; **Ink**, today's palette; **Paper**, the light theme,
    a warm off-white page with dark ink; and the pre-built
    alternatives, two dark and one light: **Night**, black for OLED
    screens; **Maroon**, the robe's maroon with saffron; **Sepia**, a
    low-blue parchment page for the evening.
  - **The setting.** Settings (§10.5) gains **Theme**, a dialog with
    each theme as a small swatch of its page, text and the three tone
    dots; a tap applies it at once. Stored in `Settings.kt` with the
    other preferences; the language dialog's pattern.
  - **Everything follows the theme.** The window before Compose draws
    (the stored theme set in `onCreate`, so the start shows no flash
    of the other theme), the status and navigation bar icons, sheets,
    balloons, dialogs, the date picker, the election and meditation
    screens and the hours panel. The bell's notification stays the
    system's. The widget, when built (§10.6), takes the app's theme.
  - **Not planned:** Material You's colours taken from the wallpaper:
    the tones and printed colours are chosen against a known page, and
    a wallpaper's page can undo their contrast.
- **Checks of the review of 2026-10-11**, each part of the work above:
  - **Tones that colour text need 4.5:1.** The tones colour not only
    dots, strips and rings but text at 13–14 sp: "good 62", "hours to
    avoid", "Good for", "Avoid", "Decides the day's tone in the brief
    today". 3:1 is the floor for marks; text needs 4.5:1. Either every
    tone meets 4.5:1 on each page of its theme, or each theme carries a
    mark tone and a text tone and `toneColor` takes which; `PaletteTest`
    checks both.
  - **Maroon needs its own accents.** Vermilion and saffron sit beside
    maroon in hue; on a maroon page the 旧暦 accent and the bad tone lose
    their separation from the page. Maroon carries an accent pair and a
    tone set of its own, checked like the rest. Night is Ink with the
    page black, a variant. So the themes come in two blocks:
    [33](#block-33) builds System, Ink, Paper and Night; [38](#block-38)
    builds Maroon and Sepia on it, since each theme multiplies the
    two-language, every-screen check.
  - **Every colour a token first.** The hour dial draws its segment gaps
    and its centre in `ink`, which on Paper is a dark line on a light
    page; the switches, the picker's selected cell, the sheets' tone band
    and the chips name palette members directly. The inventory is every
    `Palette.` use outside `Theme.kt`; each is given a role before any
    theme is drawn, a mechanical pass, not a design one.
  - **The window chrome.** Beside `themes.xml` and the status bar icons:
    the navigation bar's colour, `windowLightStatusBar` toggled at run
    time through `WindowCompat.getInsetsController`, the launcher's
    splash background, and a Paper variant of `themes.xml` chosen in
    `onCreate`, so that the first frame does not flash dark.
  - **A light screen first.** The sme ba boxes, the nine-star board, the
    hour dial and the combination table were tuned to the dark page. The
    first step is Paper on the emulator across every diagram, before the
    dialog is built: the glyphs' 1.4-unit strokes may be too thin on
    white before the contrast test says so.
  - **Dots.** [U12](#u12)'s dots and rings hold their contrast on every
    theme; block 33 builds on [34](#block-34) for that and so that the
    store shots are retaken once, with U8's sky line and U15's toggle.
- **D5 — settled 2026-10-11 (the owner):** the six themes above, by
  those names, and Ink the default for every install, so that no one's
  app changes colour on the update. The review's alternative, recorded
  and not taken: System for new installs, an install told apart by a
  stored calendar preference, Ink for updates.
- **Block.** [33](#block-33) for System, Ink, Paper and Night, building
  on [34](#block-34) and on [42](#block-42) (the sheet's rows, [X2](#x2),
  which store shot 3 shows); [38](#block-38) for Maroon and Sepia,
  building on 33; no reading.
- **Done when** (each block, for its themes). `PaletteTest` holds every
  theme to its contrast: text and muted at 4.5:1 at least on ink,
  surface and raised, faint and the mark tones at 3:1, the tones
  wherever they colour text at 4.5:1, U12's rings at 3:1, and good, bad
  and mixed apart in lightness as well as hue (as the dark palette's
  comment requires, for colour-blind readers); no `Palette.` use left
  outside the theme; the strings in both languages (`TranslationsTest`);
  every theme on the emulator, in English and Russian, across both
  pages, a sheet, the date picker, the election, meditation and About
  screens, with no colour left from another theme and no flash at the
  start; a release build checked on one light theme; SPEC §10.1, §10.3
  (T3's colours, the sme ba), §10.5 and §10.7; the listing in both
  languages names the themes, and `store_shots.py` takes one Paper shot
  in each language beside the seven in Ink.

- **Built 2026-10-15** (block 33: System, Ink, Paper and Night). `ZanshinColors`
  holds the roles, with `light` and a new `onAccent` (text and switch thumbs on
  a saffron or vermilion fill, the page's colour on all four, since each
  accent stands 4.5:1 against its page); `InkColors` is today's palette
  unchanged, `NightColors` Ink on black, `PaperColors` the light page.
  **Deviation from the plan:** `Palette` holds the theme drawn now as a
  snapshot state, not a CompositionLocal: a theme is one for the whole app,
  and the 510 reads include draw lambdas and plain functions (`toneColor`,
  `elementColour`), which a snapshot read tracks and a CompositionLocal
  cannot reach, so every call site kept its name and nothing was hoisted;
  the frozen top-level `body` style became a getter. The inventory found
  ten foreground uses of `ink` (text on an accent chip, the date picker's
  selected cell, the Health tabs, the location Save, the switches' thumbs,
  the time picker's dial), now `onAccent`; the dial's gaps and centre in
  `ink` are the page's colour by role, right on every theme. Each theme
  carries one tone set, not a mark set and a text set: Paper's tones
  (good #1A4F23, mixed #6A4C00, bad #AD3019) stand 4.8:1 or more as text
  on the raised cells and 5 L* apart. The printed colours keep their hues;
  `needsRim` rims the box of the page's own lightness (the black sme ba
  box on a dark page, the white ones and the white stars' dots on a light
  one); the elements take a darker set on a light page. The window: a
  style per theme in `themes.xml` (System's by `values-night`), set before
  `super.onCreate` with the bars' icons and the window background
  (`ThemeWindow.kt`), and the next launch's splash through
  `setSplashScreenTheme` on Android 13 and later; Android 12's splash stays
  the manifest's Ink. Settings gains **Theme**, a dialog of swatches that
  applies on a tap and stays open until Done (so the themes can be
  compared), stored as `theme`. `PaletteTest` holds all three palettes to
  the list under *Done when*, the tones' lightness floor at 2 L* (Ink's
  own closest pair, good and mixed, is 2.4 apart), and fails on any colour
  value written outside the theme and the printed colours. Checked: the
  app's unit tests; every theme on the emulator (API 37) in English and
  Russian across both pages, the hours panel, the combination, haircut,
  astrologer-spirit and mewa sheets, the year balloon, the menu, the theme
  dialog, the date picker, the election and a work's list, Health, the
  Reckonings, meditation and About; System with the phone set dark and
  light, and switched while open; a cold start on Paper recorded frame by
  frame with no dark frame; the release build on Paper. Store shot 8 is
  new, shot 1's day on Paper, in both languages; shots 1–7 are unchanged
  in Ink and were not retaken. The listing and README name the themes.
- **Built 2026-10-15** (block 38: Maroon and Sepia). `MaroonColors` is a
  dark page of the robe's maroon (#3A1117) with cream text and an accent
  pair and tone set of its own, as the review asked: saffron a brighter
  gold (#F4BA4A), vermilion turned towards orange and lightened (#FFAC80),
  the bad tone likewise (#FFA07C), good #B0E0A6 and mixed #EAC66A, each
  4.5:1 as text on the raised cells. `SepiaColors` is a parchment page
  (#EFE3C8, its blue channel 200 against Paper's 232) with brown ink and
  Paper's tones darkened to hold 4.5:1 on its deeper sheets. Both pass
  every check of *Done when*, and `PaletteTest` adds one for Maroon: the 旧暦
  accent, the bad tone and saffron at least 25° of CIELAB hue from the
  page (they are 37°, 30° and 64°; Ink's bad tone would be 19°). The rims
  became a rule: `needsRim` rims a printed box or star dot that stands
  under 1.5:1 against the sheet, which gives exactly block 33's rims on
  Ink, Night and Paper and on Sepia rims the yellow box (5) and the yellow
  star's dot as well, which a list keyed on light or dark would have
  missed (1.33:1 and 1.36:1). The element colours' two sets hold 3:1 on
  both new themes unchanged. Each theme has its window style (Maroon's
  on Ink's, Sepia's on Paper's) and its name and line in the dialog in
  both languages. Checked: the app's unit tests; both themes on the
  emulator in English and Russian across both pages, the combination and
  rokuyō sheets, the date picker, the theme dialog, the election, Health,
  the element reckoning, meditation and About (the year balloon in
  English), with no colour left from another theme; the nine-star
  board's and the sme ba square's rims on Sepia; a cold start on each,
  recorded frame by frame, the splash and first frame in the theme's own
  page; the release build on Sepia, both pages and the rokuyō and
  twelve-station sheets, no raw keys. No store shot was retaken:
  Ink and Paper draw as before. The listing and README name the six
  themes.

### <a id="a4"></a>A4. Multicolour marks — asked and built 2026-12-21 (SPEC §10.1, §10.5, §10.6)

- **Asked.** The owner, 2026-12-21: "New design and color scheme is good,
  but not for all. Make the color theme switch and optional switch
  between multicolor and current interface." The theme switch was there
  (A1); what was missing was a way back to the green of before U22.
- **D44, decided 2026-12-21: colours only, in the Theme dialog** (the
  recommended option of each). (a) *Colours only:* good green again, the
  tones' shapes and the half-height periods kept, the leaf and the drawer
  kept. (b) The colours and the old page without the drawer: two layouts
  to keep and look at in every case. (c) The colours without the shapes.
  Placement: (a) a switch under the themes, for every theme; (b) its own
  menu row.
- **Work.** `ZanshinColors.green` holds each theme's green of before D25
  (Ink and Night `9CCB98`, Paper `1A4F23`, Maroon `B0E0A6`, Sepia
  `2A4A14`); `tones(multicolour)` puts it in good's place and changes
  nothing else; `AppTheme.colors` takes the switch. `Settings.multicolour`
  (`multicolour`, off when unset), read before the first frame with the
  theme (`ThemeWindow.prepare`); the switch applies it at once and redraws
  the widget, which takes it for both of System's sets. The dialog's
  swatches follow it, and the dialog scrolls, since in landscape six
  themes and the switch are taller than it.
- **Checked.** `PaletteTest` runs every contrast and lightness check on
  the ten palettes, both settings of the five themes, and holds that
  multicolour changes good alone, to a green. On the emulator: the switch
  on Ink and Paper, the leaf, the drawer and the hour strip green, the
  setting kept over a restart, off again back to the text's colour;
  Russian, portrait and landscape. Off by default, so no store shot
  changes.

### <a id="a2"></a>A2. Large font and landscape — planned 2026-10-11, built 2026-10-16 (SPEC §10.1)

- **Gap.** The page was laid out at font scale 1.0 on a 411 dp portrait
  phone. At 1.3 it holds (the review of 2026-10-11): the month heading
  and the hours list wrap, nothing clips. But the strip's hour labels
  are 10 sp, the Lunar day label column is a fixed 120 dp, the header's
  date meets the calendar toggle at larger scales (in Russian with
  "Сегодня" and the person ring it clips at 1.3, found building U15), and nothing has been
  looked at at 1.5 or 2.0, in landscape or on a tablet, where the pager's
  page is 800 dp wide and the sheets' diagrams stay 280 dp.
- **Work.** Labels at 12 sp at least; label columns by the widest label
  measured, not fixed; the header's date in a short pattern where the
  long one does not fit; in landscape and above 600 dp the page in two
  columns, the headline and hours left and the sections right, or a
  capped width centred; diagrams that scale with the sheet's width up to
  360 dp; the dial and the boards keep their tap targets. SPEC §10.1
  gains a line on scale and width.
- **Block.** [40](#block-40); no reading; builds on [34](#block-34),
  [36](#block-36) and [42](#block-42) (the sheets' label column,
  [X2](#x2)), so that the rows it measures are final.
- **Done when.** The emulator at font scale 1.0, 1.3, 1.5 and 2.0 and in
  landscape, and a tablet AVD at 800 dp: both pages, the brief, the hours
  panel, the election and meditation screens, no clipping or overlap, in
  English and Russian; SPEC §10.1.
- **Built** 2026-10-16 (`app/.../ui/Fit.kt`). The day pages stand in two
  columns from 600 dp (`PageColumns`): headline, hours and brief left,
  the sections right, each column scrolling on its own, at most 1040 dp
  together; the screens of their own are capped at 640 dp and centred
  (`ReadingWidth`). The header lays out its controls first and gives the
  date what is left, the whole date, then without its year
  (`pattern_header_date_no_year`, new string), then `d MMM`; where even
  that has no room (Russian at 2.0 with the person ring) the date takes
  a line of its own under the menu, whole. The sky line moves the noon's
  altitude into its balloon ("Sun at noon", new string) when the three
  times would not fit with it, and its "Set a location" wraps under a
  dotted line per line. The Lunar day and 干支 label columns are measured
  (`FactColumn`: the widest label, 120 dp to 40 % of the row, never under
  the longest word; at 45 % "Вода-Свинья" broke inside its last word at
  1.5), and a fact's value breaks by the language's hyphenation, never at
  a bare letter. The hours strip's labels are 12 sp, its height their
  measured height; the short form fits by measuring again, as Android
  scales small text more than large (at 2.0 it was cut at "23–C"). The
  rings and compasses of the sheets (the mansion, karaṇa and yoga rings,
  Rāhu's and the bla mkhyen's compasses, the 十二直 dial, the 宿 ring, the
  nine-star board, the 恵方 compass, the rokuyō arc) are framed
  (`DiagramFrame`): they grow by the font scale, or by the room on a
  tablet, to 360 dp or the sheet's width, strokes and labels together,
  their labels never past the font scale and their captions at it; at
  2.0 the mansion ring's name had run over its numbers. The hours' dial
  is drawn up to 360 dp with its names at its own scale (`DrawnFor`), at
  2.0 its animal names had overlapped the rings. The combination table
  keeps its figures' size on a phone (`rememberDrawingMeasurer`). Text
  under 12 sp raised to 12 (the pair grid, the axes, the haircut grid's
  civil days, the date picker's small figures); grid cells grow taller
  rather than clip (`atLeastAspect`, least heights); title rows of 64 dp
  grow; the Health tabs scroll sideways at their names' width where four
  equal segments do not fit ("Сего…" at 2.0); the date picker's Today
  keeps its word whole ("С е г о д н я" down the side at 2.0); the 旧暦
  term card puts "until 22 Oct" under the term where the line is short
  ("Kanr/o" at 2.0). Checked with `tools/emulator/scales.py` (new) at
  1.0, 1.3, 1.5 and 2.0, in landscape and at 800 dp upright (wm size
  1600x2560, density 320, on `zanshin-test`: no second AVD), in English
  and Russian: both pages top to bottom, the hours panel, the brief, a
  mansion's sheet, the date picker, the election for weddings, the
  meditation timer, Health and the 旧暦's mansion ring; at 1.0 nothing
  moves but the strip's labels and the dial's 20 dp. The release build
  checked at 2.0 and in landscape (names, no raw keys). Store shots 1–5
  and 8 retaken in both languages (the strip's labels).

### <a id="a3"></a>A3. Glyphs of their own for the works — built 2026-10-25 (SPEC §10.7)

- **Gap.** Every work was drawn by its family's glyph, 180 works on 38
  glyphs: the breakdown showed the throne-less roof frame before
  "climbing high" and "pitching tents", the feast cup before "games" and
  "horse racing", the horseshoe before "raising dogs" and "dairy work",
  the meditating figure before "haste" and "careless words", the book
  before "astrology and divination" and "learning music or dance", the
  gourd before "surgery" and "visiting the sick", the mala before
  "mantras" and "prostrations".
- **Work.** A glyph per work where its family's fits badly, drawn in the
  same style; the families stay what the In brief row counts and shows.
- **Block.** [59](#block-59); no reading.
- **Built** 2026-10-25 (`CueGlyphs.WORK`, `CueGlyphs.of(Activity)`): 53
  works with 47 drawings, listed in SPEC §10.7; the dog's and the ox's
  heads, the wind and the smoke offering reused from the animals, the
  elements and the festivals. The breakdown, the election's work list
  (the search results and the rows outside a family) and the election's
  heading draw a work by its own glyph. `CueGlyphsTest` holds that each
  parses and differs from its family's; `tools/glyph_sheet.py` (new)
  renders every work glyph beside its family's, large and at 22 px.
  Checked on the emulator: a Tibetan day's breakdown and the election's
  picker and result.

## Widget and notices

Two surfaces outside the app's screens, both reading the day as the page
does (`DaySummary`, `DayInfo`), nothing weighed anew, no reading. SPEC §3
lists notifications under Later and §10.6 deferred the widget; each item
changed that when built.

### <a id="n1"></a>N1. The morning notice — built 2026-10-16 (SPEC §3, §10.5, §10.9)

- **Gap.** A calendar read once a morning is opened for its tone, reason
  and hours. The bell built exact alarms, a foreground ring service, the
  boot, update and clock receivers and the notification permission (SPEC
  §10.9); a daily notice reuses all of it. The brief's wording is the
  notice's text.
- **Work.** A switch in Settings, "Morning notice", off by default, with
  a time (06:00 at first; the bell's From pattern, or [U17](#u17)'s
  picker once built); at the time one silent notification for the
  calendar last viewed: on the Tibetan page the day's tone and reason
  ("a lucky day · by the combination"), the counts and the hours against
  the tone in [U11](#u11)'s short form, or "every work to avoid, for
  you" on the person's enemy weekday or death mansion; on the 旧暦 page
  the rokuyō and the day mark. A tap opens the day. One exact alarm set
  again after each notice, a reboot, an update and a clock change
  (`BellPlan`'s pattern), the ring service not used: a notice makes no
  sound. SPEC §3 moves the notice into scope, §10.5 gains the switch,
  §10.9 says the alarms are shared.
- **Block.** [39](#block-39); no reading; builds on [36](#block-36) for
  the hours' short form.
- **Done when.** On the emulator with the clock set, the notice at its
  time in English and Russian, after a reboot, on a day with no hours
  against the tone, on the enemy weekday with the test person, and on
  the 旧暦; the switch's subtitle names the next notice; `BellTest` for
  the alarm's plan; the listing in both languages; SPEC §3, §10.5 and
  §10.9.
- **Built** 2026-10-16: "Morning notice" in the menu's Settings group,
  its subtitle "Next notice on Saturday at 06:00", and while on a "Time
  of the notice" row opening the bell's time picker without its
  half-hour rounding (`BellTimeDialog` with no note); switching it on
  asks for the notification permission on Android 13 and later. The
  notice (`app/.../bell/MorningNotice.kt`) is on a channel of low
  importance, silent and without heads-up, with the civil date as its
  subtext: on the Tibetan page the title "A lucky day · by the
  combination", then "good 79 · avoid 14" and "hours to avoid 05–09 ·
  11–13 · 17–19 · 23–01" (the strings U11 kept for it), or on the
  person's enemy weekday or death mansion "Every work to avoid, for
  you" and "avoid 20" with no hours; on the 旧暦 page the title "大安
  Taian — great peace", the day mark ("受死日 black day — the worst of
  all") and the counts. A tap opens today's page of that calendar from
  any screen. `NoticePlan` gives the time (`BellTest`: today or
  tomorrow, a time the clock skips, an hour that repeats); the bell's
  `RescheduleReceiver` sets both alarms again, and a launch sets the
  notice's again, since a force stop clears an app's alarms. A notice
  whose day is past, after a clock change, is dropped. Every month's
  combination periods hold both tones (checked for months 1–12), so a
  day with no hours against the tone is only the person's avoid-all
  day; the enemy weekday stood for both checks. Checked on the emulator
  with the clock set: 2026-10-16 (English, by the combination),
  2026-10-22 (the test person's enemy weekday), 2026-10-17 in Russian
  («Неблагоприятный день · решает: Суббота», good hours), 2026-10-19
  on the 旧暦 in Russian and English (black day), the tap from the
  Meditation screen with the Tibetan page chosen opening the 旧暦's
  today, the notice after a reboot, and the release build's notice
  (names, no raw keys). No store shot changes: shot 5 leaves the
  Settings group closed.

### <a id="w2"></a>W2. The wide widget's free space — asked and built 2026-10-25 (SPEC §10.6)

- **Why.** The owner (2026-10-25): the wide widget leaves free space above
  and below on an upright home screen; asked what goes there, the owner
  chose the sun's times above and the person's own day below.
- **Built 2026-10-25**: a tall variant of the wide size from 195 dp of
  height (`DayWidget.TALL_HEIGHT`), with `widget_sun` and
  `widget_yours_row` in `widget_wide.xml`, the padding cut to 4 dp. Checked:
  `:app:testDebugUnitTest`; on the emulator in English and Russian, the
  Tibetan page and the 旧暦 (sun line only), at font scale 1.0 and 1.15
  (the first try cut the Your day line at 1.15; the padding and margins
  were cut until it fit); store shots retaken in both languages (9 shows
  the tall widget, 7 the year of age's Together).

### <a id="w1"></a>W1. The widget — planned 2026-10-11, built 2026-10-16 (SPEC §10.6)

- **Gap.** SPEC §10.6 defers the widget's sizes and content. For a
  calendar read once a morning the home screen is the main surface, and
  the day's tone, reason and hours are the facts read.
- **Work.** A Glance widget in two sizes, for the calendar last viewed:
  small, the civil date, the calendar's day and the tone with its reason;
  wide, with [U11](#u11)'s hours strip and the present hour, and on the
  旧暦 the rokuyō and the day mark. A tap opens the app on today, as SPEC
  §4 has it: the Tibetan day turns at 05:00, the 旧暦's at midnight. Updated
  at midnight and at each two-hour period's boundary by an alarm (the
  bell's pattern), and on a change of calendar, person or place. The
  app's theme ([A1](#a1)), as A1 says. SPEC §10.6 written, §3's scope
  line, the listing and a store shot of its own in `store_shots.py`.
- **Block.** [41](#block-41); no reading; builds on [33](#block-33) (the
  theme), [34](#block-34) (the header and dots as they will stay) and
  [36](#block-36) (the hours' short form).
- **Done when.** Both sizes on the emulator's launcher in English and
  Russian, in Ink and Paper; the change at a period's boundary and at
  midnight seen with the clock set; the widget after a reboot; the
  listing names it in both languages; SPEC §3 and §10.6; README's feature
  list.
- **Built 2026-10-16** (block 41, SPEC §10.6): `app/.../widget/DayWidget.kt`
  (`WidgetPlan`, `DayWidget`, the providers `Small` and `Wide`, the
  alarm's `TickReceiver`), `widget_small.xml` and `widget_wide.xml`, each
  its own preview in the launcher's list (16 October 2026 in Kyoto at
  13:00). **Not Glance**: Glance 1.2.0 brings WorkManager, DataStore and
  protobuf, and WorkManager's manifest adds permissions (network state, a
  boot receiver of its own) for updates the app's exact alarms already
  keep; plain `RemoteViews` need no library and no permission more.
  Leaving the app draws it anew, the bell's receiver after a reboot, an
  update and a change of clock or zone. Found in the build: the launcher
  applies an update to the views it holds, so every row's visibility is
  set on each update (a row hidden for the 旧暦 stayed hidden on the
  Tibetan page); a tint with alpha shows the white shape under it, so the
  strip's 80 % tones are laid over the page in code; the text follows the
  font scale up to 1.15 only, and a compact variant of each size serves a
  landscape home screen's cells (193 × 87 dp and 193 × 180 dp on the
  emulator, against about 178 × 202 and 375 × 201 dp upright). The hours
  against the day take the hours row's short words ("avoid", not "hours
  to avoid"), which fit the wide size in Russian. Checked: `WidgetTest`
  (the next change by the place's odd hours and the phone's midnight, a
  skipped and a repeated hour, the present period); on the emulator both
  sizes in English and Russian, Ink, Paper and System (switching with the
  phone's dark setting without an update), the change at 23:00 Kyoto and
  at midnight with the clock set and at 05:00 on the Tibetan page, the
  widget redrawn after a reboot with its alarm set again, no alarm left
  once both were removed, a tap opening today's page, a 旧暦 black day,
  the person's avoid-all day, font scale 1.5 and 2.0 and a landscape home
  screen; the merged manifest's permissions unchanged; store shot 9 in
  both languages (`emu.widgets()` places both from the launcher's list);
  the release build.

## Localisation

English stays the source language. The order: Russian, translated by the
project; then Japanese; then German, French, Spanish, Portuguese and
Chinese (Simplified and Traditional, served separately), all through Hosted
Weblate.

The text is out of the code: interface text in `strings.xml`, the engines'
and readings' text in the catalog, dates and ordinals by the app's language
(SPEC §8.2, §10.1). A language is added as files, not code.

### <a id="l3"></a>L3. Russian, by the project — closed 2026-12-02

Built: the interface strings, the catalog and the ru-RU store listing, with
the language switch in the menu (SPEC §8.2, §10.5).

- Done when the owner has read the app in Russian on the phone and the
  fixes that brings are in, at the end of [L5](#l5) (block [86](#block-86)); after [X1](#x1)–[X10](#x10) ([42](#block-42)–[49](#block-49)),
  which reword every reading, so that the wording is read once.
- **The project's read-through, built 2026-10-10** (the owner asked for
  it ahead of their own): every string of `values-ru/strings.xml` and
  `texts_ru.properties` read against the English, and every row and sheet
  of both pages, the hours, the year of life, the menu's screens and the
  date picker walked in Russian on the emulator. Fixed: the Sanskrit names
  of the months, mansions, yogas, karaṇas and lunar-date classes showed in
  IAST on Russian screens (SPEC §8.1 wants a Russian transcription): they
  now come from the catalog (`.sanskrit`, SPEC §8.2), Бхадрапада,
  Уттарапхалгуни, Чатушпада, Шукла; one Russian word per term (лунное
  созвездие on the Tibetan side, владыки земли, Вишти, «семь красных»,
  мытьё головы); the plural "так что 1 дела … стоит избегать"; "Ваше
  «жизненная сила»" in the year's pebbles; accusatives after a nominative
  in the black hour's list; infinitives in noun lists; capitals after
  semicolons; «то же стихия»; Всходы пинеллии for 半夏生; the 旧暦 election note's «Пометка, называющая всё, хорошим…». In both
  languages "setting up a sel" named Wylie alone: now "a clearing rite
  (སེལ, sel)". What is left is the owner's own read on the phone.
- **Closed 2026-12-02** with L5's block 86: the owner's "very good,
  accepted" to the letter that asked for his read of the app in Russian
  on the phone. A fix found on the phone later goes in as any other.

### <a id="l5"></a>L5. The Russian rewritten by the translation rules — planned 2026-11-21, blocks 74–85 built by 2026-11-25, 86 on 2026-12-02: built

The owner asked on 2026-11-21 to bring the translation engine of the Riding
the Boar site here, adapt it, and plan the Russian of the whole app with it.
The engine is in the repository: [translation-style.md](translation-style.md)
(the owner's rules for good Russian, from his corrections to the essays, and
the method), `tools/ru_rules/` (the Russian rule files) and
`tools/ru_check.py`, which reads the site, the interface strings and the
catalog against their English unit by unit. The store listing and the
website were rewritten by it the same day.

**Why.** L3 made the Russian right in its terms and grammar, and the
mechanical check finds almost nothing (8 faults in 10,569 units, below).
What is wrong is what no script sees: English in Russian words. From a
sample of the catalog and the interface:

| Stands | The fault (translation-style.md) |
| --- | --- |
| «Его природа связана с удачей» (Mansion) | the English shape, «its nature is linked with» (rule 15) |
| «и победа пылает силой» (Yoga) | an image that does not form in Russian (rules 5, 15) |
| «Помимо него роды не взвешиваются» (brief_note) | «beyond it the kinds are not weighed», word for word |
| «Взвешено одним правилом…», «перевешено» (brief_note_tibetan) | a participle doing the English passive's work (rule 1) |
| «Выход в путь идёт плохо» (Weekday and hundreds more) | «goes badly» carried over; the catalog fixes it as vocabulary, so it is D1 below |

**Scope.** `python3 tools/ru_check.py --plan`: 10,569 units, about 140,000
Russian words — the interface 2,433 units and 11,300 words, the catalog
9,227 units and 128,000 words — in thirteen blocks
([74](#block-74)–[86](#block-86)); `tools/ru_plan.toml` assigns every
family of keys to one block and `--plan` refuses a family that falls in
none. Blocks follow the app's sections, so that one block's Russian can be
read on its own screens.

**Decisions** (the owner, 2026-11-21: "keep vocabulary, no detectors,
letters"):

- **L5.D1 The vocabulary stays.** The catalog's header fixes «идёт хорошо /
  идёт плохо» for "goes well / badly", the row labels («Выход в путь»,
  «Избегать начала», «В силе») and the tone words (SPEC §8.1, rules 6 and
  13); a rewrite keeps them.
- **L5.D2 No detector gate.** As for the listing and the website, the app's
  strings and readings are no longer put through `ai-check` (the rule of
  2026-11-11 is lifted for the Russian); a detector is for information only.
- **L5.D3 A letter per block.** One letter to the owner per block, every
  changed unit before and after; the phone once, in block 86.

**How a block is built.** One session, in its own worktree:

1. `python3 tools/ru_check.py --block <n> --summary` for the families and
   their size; for each family `--family <prefix> --pairs`, the English and
   the Russian side by side. Every reading of a family is read before any is
   changed: the family shares its words.
2. Rewrite by [translation-style.md](translation-style.md), only where a
   rule there asks (rule 10, "don't be overzealous"). The English is the
   original and states the facts: nothing added, dropped or reworded in
   sense, no source named (SPEC §8.1), every Tibetan word in its bracket
   (`TibetanNaming`), keys, placeholders and the plural forms untouched,
   the vocabulary kept (D1), the app's own term for each thing (rule
   S1), the owner's single choices of translation-style.md S3. A row's
   subtitle stays a few words. Small changes are easiest written as
   substring edits (`python3 tools/ru_rewrite.py edit EDITS --out
   CHANGES`, then `apply CHANGES`).
3. `python3 tools/ru_check.py --block <n>` clean, `./gradlew :core:test
   :app:testDebugUnitTest` green (CatalogTest, TranslationsTest).
4. The block's screens in Russian on the emulator (`tools/emulator/
   russian_tour.py`, and `scales.py s20,land` where a string grew): no row
   wraps that did not, nothing cut off.
5. The hand-over: one letter to the owner with every changed unit, before
   and after, grouped by family (`python3 tools/ru_rewrite.py letter
   --block <n>`; `ru_rewrite.py apply` writes the rewrites), and what was left as it stood and why.
   His corrections are applied the same day and entered in
   translation-style.md as rules (a token in `tools/ru_rules/
   Translationese.yml` where a script can see the fault); then a new letter
   for what changed. His approval is his word on that letter.
6. Commit (`app:` / `core:` / `docs:`), merge; `done` set in
   `tools/ru_plan.toml` to the date of his approval.

A large block may be split between subagents by family, each in its own
worktree, with one letter for the block; the pilot (74) is written by one
hand, since its corrections set the rules for the rest.

Blocks rewritten side by side each change a shared name in every block's
units, since CatalogTest's naming check holds one Cyrillic form per Wylie
across the catalog; their branches then clash on those lines. `python3
tools/ru_rewrite.py compose 75=work/block-75 76=work/block-76 …`, run in a
tree on `main`, gives each unit its owner's text, and a unit its owner left
alone the other blocks' change: the catalog the merged blocks will have,
to test before any of them merges.

**What the check flags today** (`python3 tools/ru_check.py app catalog`): a
unit much shorter than its English, `year_hour_note`; three compact
strings where the Russian drops the English words around its placeholders
(`moment_gate_counted` «%1$s → %2$s», `circles_turtle_with`,
`LordPlace.along`), to be decided in their blocks; 94 notes, mostly dates
the readings spell out as words («двадцать четвёртого числа»), which is
right in a reading.

**Weblate.** From 2026-12-28 ([L4](#l4)) Weblate imports the Russian once
for review. Blocks done by then are imported as approved; the rest keep
going in the repository, and a Weblate suggestion on a family still open is
taken into its block.

- **Block 86 (2026-12-02).** Its 11 units: the hidden wheel's nine names
  stay as the trigram match's, approved with block 81 (one form per name;
  «разрез тела» waits on the S3 letter's lus chad question); License.OWN
  loses its genitive chain (rule 9); License.CC_BY_SA keeps «Адаптировано»,
  the licence's own term. The letter «Zanshin L5 block 86: the last 11
  units, and the phone read» sent the same day; the owner's answer the same
  day, "very good, accepted", to the letter that asked for his word and
  for his read on the phone; `done` set.
- Done when every block of `tools/ru_plan.toml` has its `done` date, and the
  owner has read the app in Russian on the phone (block 86).

### <a id="l4"></a>L4. Hosted Weblate

For Japanese first, then German, French, Spanish, Portuguese, Simplified
Chinese and Traditional Chinese.

The repository is ready: partial translations fall back to English string
by string, tests guard keys, placeholders, `locale_tag` and the
completeness of offered languages, and [weblate.md](weblate.md) gives every
setting of the project and its three components. What is left is on
Weblate and GitHub, with the owner's accounts:

- Push `main`; create the project on Hosted Weblate (Libre plan) and its
  components as in weblate.md; approve the imported Russian strings; add
  the GitHub webhook.
- Not before 2026-12-28: the Libre plan wants three months of active
  development, and development began on 2026-09-28 (weblate.md,
  *Eligibility*). The README then names Weblate.
- Split the catalog: the Wikipedia-adapted readings into a CC BY-SA
  component of their own (weblate.md, *The catalog's licence*).
- Fill the glossary with the kanji and Tibetan terms and their English.
- Japanese goes right after Russian, as the first Weblate language,
  translated there by the owner together with invited friends; the owner
  and those of them who read Japanese well are its reviewers. Its
  readings of the 旧暦 page can be written from the Japanese sources
  directly, but Todan's copyrighted wording still may not be copied;
  Wikipedia's CC BY-SA wording may, with attribution.
- The app itself gains no network access: translations arrive in the source
  and ship with a release.

## The knowledge pool

#### <a id="c1"></a>C1 The knowledge pool in layers — planned 2026-10-22, the questions and the test built 2026-12-02

- **Gap.** `docs/sources/` is 42 topic files and 450 000 words that mix
  the corpus (the Tibetan with its page and image) with what is drawn from
  it; a claim cites a file, not a passage; the questions are one numbered
  file; a source's coverage is prose in README's *State* column. The pool
  will grow to several medicine and tantra sources and thousands of pages
  (the owner, 2026-10-22), and that shape does not bear it.
- **Work.** The layers of [docs/sources/STRUCTURE.md](sources/STRUCTURE.md):
  the registry `sources.yaml`, a corpus file per source chapter with
  passage ids and reading states, claims citing passage ids, a file per
  question, and the index `tools/sources/kb.py` that reads both the old
  and the new shape (built 2026-10-22: the registry, the note, the index
  with `check`, `coverage`, `passage`, `cites`, `questions`, `next`,
  `search`, `orphans`, `graph`; `schedule.py stubs` and `SourcesTest`
  accept a topic file in a subdirectory; the same evening `pool.py`, the
  write side — `stub`, `passage`, `claim`, `question`, `answer`, `anchor`,
  `split`, `index` — and the `sources` skill as the method, the `readings`
  skill planning with `kb.py next` and numbering questions as files).
  Built 2026-12-02: `open-questions.md` emptied into `questions/`
  (q1–q257 a file each, the two answers filed under the wrong number
  on 2026-11-14 returned to q174 and q178; the file keeps a list that
  leads to them; `kb.py` reads questions from files only), and
  `SourcesTest` covering the layers (every corpus, claim and question
  file in README's generated index, each with its layer's `kind:`, a
  question's id, state and answer date). Built 2026-12-12, on the
  owner's finding that readings were run for their own sake (889 commits
  named a reading in a month, 17 finished one, no block waited on any
  open reading): the readings a file each in `sources/readings/` with
  their questions and a pass log (`tools/sources/readings.py`), the
  roadmap's table generated from them; a question read for only when it
  names what waits on its answer and what the answer changes (`waits:`,
  `effect:`), every other parked; a reading spent after two passes that
  close nothing; three readers a ceiling, not a floor; `kb.py serve`,
  the index in Datasette (sources/PROTOCOL.md, *Why a reading runs* and
  *When a reading stops*). What remains: every new reading
  written in the layers; each old topic file split when next touched
  (first step allowed: anchor its passages with ids); then README's Files
  table and *State* column generated from the frontmatter, which waits
  on the splits.
- **Check.** `kb.py check` clean with no warnings; `kb.py coverage wb`
  agrees with `wb-contents.md`; a claim's `cites:` resolve to passages
  with a state; `SourcesTest` passes.

## Later

- **Fortune-telling page** (九星気学 in full): 本命星, 月命星, the year, month
  and day boards, lucky directions and the 五黄殺, 暗剣殺, 本命殺 and 的殺
  directions. All of these can be calculated from the boards; the readings need
  sources. Only calculated positions, never free interpretation.
- Kyūreki: 神吉日, 凶会日, 五墓日, 時下食 (SPEC §3).
- Tibetan: Tsurphu version (SPEC §3).
- Notifications beyond the morning notice ([N1](#n1)).

None of these can be built from the pool as it stands (checked 2026-12-02):
the 九星気学 page's readings have no source read; 神吉日, 凶会日, 五墓日 and
時下食 were left out of SPEC §7.5 because their full rules could not be
recovered, and the expert's review asks for them to be searched
(kyureki.md, item 8); the Tsurphu reckoning's arithmetic is not in the
pool, only its festival days; no further notification is specified. Each
needs a reading row before a block.

**Dropped (the owner, 2026-10-10)**: what can neither be used nor change a
weight or a verdict is not planned (T2.23). So 七十二候, seasonal names
naming no works, and the moon's rise and set, which nothing weighs; the
Rishi-star bathing week was a stale entry, built as the sage's seven days
(T2.21).
