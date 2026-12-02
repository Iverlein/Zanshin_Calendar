# The kyūreki gaps

The three 旧暦 questions set on 2026-10-03 (the 2033 leap month, the
personal 三箇の悪日, the Gregorian-dated festivals), with what was found on
2026-10-03. Facts only, in our own words (SPEC §8); the Japanese is quoted
where the finding rests on its wording.

**In the app since 2026-10-03:** `Kyureki.kt` cites the 2033 statement (SPEC
§7.1); the three personal bad days cite the 簠簋内伝 scan and koyomi8
(`Rekichu.personalDays`, SPEC §7.5, and their readings); O-Bon shows on
15 August, labelled by the Gregorian date, from Japanese Wikipedia お盆
(SPEC §7.3).

## The 2033 leap month (SPEC §7.1 rule 5)

**Settled.** The 一般社団法人日本カレンダー暦文化振興協会 (暦文協) published
its position on 28 August 2015 (平成27年8月28日), at its fifth general
meeting: https://www.rekibunkyo.or.jp/year2033problem.html, with the
slides `files/pdf/20150828_2033mondaikenkailight_t.pdf` and seven
supporting tables (`files/pdf/year2033problem/01.pdf` … `07.pdf`: overview,
the perpetual calendars already published, the classes of solution, a
matrix of thirteen rules).

- Its conclusion (1): of the candidate leap months it **recommends 閏11月**
  («複数ある閏月候補の内、閏11月を推奨する»), for three reasons: the
  traditional calendar puts weight on the winter solstice, so the month
  holding it should be the 11th; nearly every perpetual calendar already
  in print has 閏11月, so none needs correcting; every serious
  intercalation rule it examined gives 閏11月, so the recommendation does
  not depend on choosing one.
- Its conclusion (2): the general intercalation rule stays open
  («置閏ルールについては検討を継続する»). Choosing 閏11月 in 2033 does not
  fix the rule; the next cases where the rules part are 2147 and 2223.
- Its table of new moons puts the leap month at the lunation that begins on
  22 December 2033: 11月 from 11.22 (holding 小雪 and 冬至), 閏11月 from
  12.22, 12月 from 1.20.

The app agrees: `./gradlew :cli:run --args="--sui 2033"` prints 11月 from
2033-11-22, **閏11月 from 2033-12-22**, 12月 from 2034-01-20. The constant
`RESOLUTION_2033_SUI` in `Kyureki.kt` cites this source, as do SPEC §7.1
and §8.3.

The 国立天文台 takes no side: it explains the problem and the three
proposals on its 暦Wiki
(https://eco.mtk.nao.ac.jp/koyomi/wiki/C2C0B1A2C2C0CDDBCEF12F2033C7AFCCE4C2EA.html)
and, as a 2024 interview in 週刊BCN with a member of its joint research
reports, says that no public body will decide which proposal is adopted
(«公的機関がどの案を採用するか決定することはない»). The 2015 statement
also says public bodies do not touch the question
(«公的機関（国立天文台など）は問題解決にノータッチ»).

## The personal reading of 三箇の悪日 (SPEC §7.5)

**Sourced**, to the 簠簋内伝 and to こよみのページ (koyomi8.com, the site the app
already uses for its 暦注 vectors), *暦注の説明（その３）・下段について*,
https://koyomi8.com/sub/rekicyuu_doc03.html, says the three bad days were
originally meant to be watched only by those born in the matching year,
though today they are mostly treated as bad for everyone:
«本来は生まれ年に該当する三箇の悪日だけ注意すれば良いということだったらしいが、現在は生まれ年とは無関係の悪日とされることが多い。»
Its table pairs each birth-year branch with one solar month (寅年 → 正月 …
丑年 → 十二月, i.e. the 節月 whose branch is the birth year's) and gives the
three day branches:

| 生年 | 寅 | 卯 | 辰 | 巳 | 午 | 未 | 申 | 酉 | 戌 | 亥 | 子 | 丑 |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| 節月 | 正 | 二 | 三 | 四 | 五 | 六 | 七 | 八 | 九 | 十 | 十一 | 十二 |
| 大禍日 | 亥 | 午 | 丑 | 申 | 卯 | 戌 | 巳 | 子 | 未 | 寅 | 酉 | 辰 |
| 狼藉日 | 子 | 卯 | 午 | 酉 | 子 | 卯 | 午 | 酉 | 子 | 卯 | 午 | 酉 |
| 滅門日 | 巳 | 子 | 未 | 寅 | 酉 | 辰 | 亥 | 午 | 丑 | 申 | 卯 | 戌 |

All twelve rows match `Rekichu.personalDays` (its strings run from 子: 酉午卯,
丑: 辰酉戌, 寅: 亥子巳 …), and the rule "only in the 節月 of the birth-year
branch" is the code's. Its companion page on 狼藉日
(https://koyomi8.com/doc/mlwa/200803280.html) says the same: originally fixed
per person by birth year and 節月 («寅年生まれの人は正月（節月）の子の日が狼藉日»),
later simplified to apply to everyone.

**The classical source, checked 2026-10-03.** The 簠簋内伝
(『三國相傳陰陽輨轄簠簋内傳金烏玉兎集』), 巻上, §十七 三箇悪日, in the
printing of 田中太右衛門 (1919), NDL Digital Collections pid 1911335,
image 20 (https://dl.ndl.go.jp/pid/1911335/1/20), read on the scan: a
table headed 正節切 ("by the solar months"), one column for each month,
each column labelled with the birth year it applies to (寅人, 卯人, 辰人 …,
"a person of the 寅 year …"), and the three rows 大禍日 亥午丑申卯戌巳子未寅酉辰,
狼藉日 子卯午酉子卯午酉子卯午酉, 滅門日 巳子未寅酉辰亥午丑申卯戌. That is
koyomi8's table and the app's, and the birth-year reading is printed in
the text, not koyomi8's guess, so the app's reading states it without
koyomi8's hedge «らしい». Two older printings, read on the NDL's scans on 2026-10-04:
the printing the NDL catalogue dates «[18--]» (pid 1901824, img. 20; once given here as 寛政12, 1800, which the catalogue does not say: RD93),
https://dl.ndl.go.jp/pid/1901824/1/20) has the same table, headed 正節切,
with the small labels 寅人 … 丑人 over the columns and the same three rows;
the 寛永9 (1632) edition (pid 2533009, img. 26,
https://dl.ndl.go.jp/pid/2533009/1/26) has the same three rows, marked 正
for the solar months, but no birth-year labels on the columns. Its top
margin carries a handwritten note giving 狼藉日 by groups of birth years
(寅午戌年人 …), a reader's addition, not the print. So the birth-year
reading is printed at least from the nineteenth century; the oldest printing seen gives the
table by solar month alone.

The text adds that the three days stand for the three gods of poverty,
hunger and obstruction and the three poisons, and so are used for nothing
(«右今三箇日取貧窮飢渇障导三神貪欲瞋恚愚癡三毒故萬事不用»).

## Gregorian-dated festivals (SPEC §7.3)

**Facts found; the list is a design choice.** The SPEC promises festivals
"that most of Japan now keeps by the Gregorian calendar (for example O-Bon
on August 15)"; the code has only the kyūreki-dated ones.

- **O-Bon** splits three ways since the 1873 calendar reform: 新暦 7月15日
  (Tokyo and parts of Kantō, Tōhoku, Hokuriku), 月遅れ 8月15日 (nearly the
  whole country, and the national holiday period), and 旧暦 7月15日
  (Okinawa, Amami). Sources: Wikipedia ja *お盆* (on 月遅れ: «ほぼ全国的に多くの地域»);
  imidas 「お盆」 (谷村鯛夢, 集英社, 2007-08-10); All About and others repeat it.
  So "most of Japan" is 8月13–16日, centred on 15.
- **七夕** has the same three forms: 7月7日, 月遅れ 8月7日 (e.g. 仙台七夕まつり),
  and the 国立天文台's 伝統的七夕 (the 7th day counted from the new moon on
  or just before 処暑), which the app's kyūreki 7/7 already approximates.
- The other kyūreki festivals the app shows (sekku, 十五夜, 十三夜, 旧正月)
  are kept today on the Gregorian date of the same number (3月3日, 5月5日 …)
  or, for 十五夜 and 十三夜, still by the lunar date. For the sekku the
  国立天文台's 暦Wiki 「節句」 says so (read 2026-10-04 in a browser): the
  old seasons follow the lunisolar date, «現在のように太陽暦の同じ日付に
  もとづく季節とは平均1か月ほどのズレがあります», hence the 月遅れ and the
  伝統的七夕 (https://eco.mtk.nao.ac.jp/koyomi/wiki/C0E1B6E7.html, the page
  the app already cites for the sekku). The app shows only the kyūreki
  forms, so no Gregorian-day form needs a further source.

What the SPEC needs is a decision on which of these the page shows (only
月遅れ O-Bon, as its example says, or every 月遅れ and 新暦 form); the
facts above support O-Bon on 8月15日 labelled 月遅れ.

## 歳下食, a second witness (SPEC §7.5)

**Checked 2026-10-04.** 歳下食 is the one 暦注 the koyomi8 vectors do not
cover: koyomi8 does not compute it, and its 下段 page does not mention it
(`Koyomi8Test`). The app's table (one sexagenary day for each year branch,
`Rekichu.SAIGEJIKI`) came from Japanese Wikipedia 暦注下段 alone. A second
source, found through the NDL catalogue's full text: 開運館 編『独占易学全書』
(又間精華堂, 大阪 1901), 「歳下食日」, p. 54, NDL pid 760758, img. 29
(https://dl.ndl.go.jp/pid/760758/1/29), public domain, read on the scan.
It gives the day of each year in kana: 子年 丁丑, 丑年 庚寅, 寅年 丁卯, 卯年
壬辰, 辰年 丁巳, 巳年 丙午, 午年 丁未, 未年 庚申, 申年 丁酉, 酉年 丙戌, 戌年 辛亥,
亥年 庚子. All twelve agree with Wikipedia and the code. It explains the day
as the one in sixty on which the evil star 天狗星 comes down to the human
world to eat, an old tale kept by custom, and adds a condition Wikipedia
lacks: «此内十干十二支相生して余の悪日にあたらざる日は障なし», a day whose
stem and branch generate one another and which falls on no other bad day
does no harm. The reading now says so.

Neither source says where the year begins for this annotation; the app
takes 立春, as for every other year-keyed 暦注 (SPEC §7.5).

## Weighing the annotations (SPEC §7.5, §10.4)

**Checked 2026-10-04**, by analogy with the Tibetan page's weighing
([weighing.md](weighing.md)): do the 暦注 rank, weigh or cancel one another?
No source ranks one kind above another. A few rules act inside the lower
band, and the app follows those.

**Used.** Japanese Wikipedia 暦注下段 (after 岡田・阿久根 1993):

- Its opening: «下段の暦注は本来、受死日（●）と十死日（十し）は他のものと重複して
  記載されず». The two days stood alone in the lower band; modern almanacs
  often print others beside them. The app sets the day's other 下段
  annotations aside on either day. 受死日 and 十死日 never share a day: in
  every solar month their branches differ (koyomi8 その３ gives both tables).
- 受死日: «この日には他の暦注は一切見る必要がない», already in its reading.
- 十死日: «受死日（黒日）の次に凶日とされ、全てのことに凶とされる。ただし、
  受死日と違い、葬式も差し支えありとしている»; koyomi8 その３: «葬式にも凶».
  Funerals are affected too. The reading had this backwards ("funerals are
  not affected") and now says "funerals included".
- 歳下食: «歳下食は軽い凶日とされ、他の暦注に吉日があれば、歳下食は忌む必要が
  ない。ただし、他の凶日と重なると、より重くなる». Which days count as 吉日 and
  凶日 is not said. The app takes the good and bad days of the lower band
  and the 選日, not the 十二直's stations (nine of twelve are good, so the
  rule would lift almost every 歳下食) and not the 縁日. Where a good and a
  bad day both fall on it, the bad one decides: the 1901 table's condition
  (above) also requires no other bad day.
- 重日, 復日: they double what is done, «吉事には吉で、凶事には凶». Their tone
  was already mixed.

In 2026–2027, 歳下食 falls on a 大明日 every time (both are fixed by the
sexagenary day), so it is set aside unless a bad day joins it: 2026-06-02 is
lifted by 大明日, while on 2026-04-03 血忌日 makes it heavier. 2026-02-05 is
a black day carrying 大明日, 天恩日 and 復日 (`RekichuTest`).

**Found, not used:**

- koyomi8 その２ on 一粒万倍日: «他の吉日と重なれば効果は倍増、凶日と重なると
  効果半減と云われる». It is given as hearsay («と云われる»), and Wikipedia
  一粒万倍日 calls the day itself without a source text.
- Japanese Wikipedia 十二直: «昭和初期までは十二直が暦注中で最重視されていた».
  This describes what people watched, not a ranking; its source is a personal
  homepage.
- The 宿曜経's days of weekday and mansion, 甘露日, 金剛峯日 and 羅刹日, are
  the Japanese kin of the Tibetan combinations of weekday and mansion. They
  count the 27 mansions by the lunar date. In the 28-mansion cycle that the
  almanac uses from the Jōkyō calendar (NAOJ 暦Wiki 二十八宿: «暦注としては
  貞享暦以降二十七宿に代わって採用»), every mansion falls on a fixed weekday
  (角 Thursday, 鬼 Friday …), as NAOJ notes («曜日は7日なので二十八宿では
  組み合わせが限られます»). The tables would make every 畢 and 尾 day a 甘露日
  and every 翼, 参 and 柳 day a 羅刹日: a property of the mansion, not a
  combination. The tables are known only from modern 宿曜 sites; whether the
  具注暦 printed these days is not checked.
- 欽定協紀辨方書 (1739), 卷10 (Wikisource, 四庫全書本), sets out a full
  weighing in six grades, from «上吉足勝凶，從宜不從忌» to «最下凶叠大凶，遇德仍
  諸事皆忌». It turns on the 建除 stations and the virtue spirits (天德, 月德),
  and it rejects the older rule that any baleful spirit overrides a good one
  («舊本凡吉神遇凶煞皆從忌而不從宜»). It is the Qing system; nothing found
  says the Japanese almanac used it, and the 仮名暦 prints few of its spirits.

## The expert's review of the page (2026-10-12)

The Russian dossier of 2026-09-30 (the 旧暦 page as built, planned and
questioned, with its seventeen questions and the whole glossary; built by
`tools/pdf/`, gitignored) went to a Japanologist, a historian of Japan and
of onmyōdō. Her annotated copy came back on 2026-10-12, red handwriting in
the margins, written from memory («на коленке») with the caveat that
nearly every point still needs checking against the sources, and the
Russian terms against the scholarly literature. What she wrote, question
by question in the dossier's numbering; the facts are hers and not yet
checked here. What follows from it is ROADMAP K1–K5.

### The seventeen questions

1. **The 2033 leap month.** Follow the NAOJ; where it has published
   nothing, the calendar society. Check. — The NAOJ takes no side
   (above), so the app's 閏11月 is the society's recommendation, as she asks.
2. **三箇の悪日, personal or general.** "Needs searching." — Found since
   the dossier (above): the birth-year reading is printed in the 簠簋内伝
   from the nineteenth century at least, by solar month alone in the 1632 edition. But see
   6: she would not take the 簠簋内伝 as a source.
3. **The year boundary of the year's 干支.** Needs checking; in China it
   is usually given from 旧正月.
4. **二十八宿, 二十七宿 and the red writing.** The question was not
   clear to her; «朱書き» has a "?" beside it. The 二十七宿 were never
   applied in Japan: the twenty-seven mansions are Indian. — This
   contradicts the NAOJ's 暦Wiki 二十八宿, quoted under *Weighing the
   annotations* above («暦注としては貞享暦以降二十七宿に代わって採用»: the
   28 were adopted as 暦注 from the Jōkyō calendar in place of the 27),
   which has the 27 in the almanac before 1685, as the 宿曜道's. To be
   settled on the sources (ROADMAP K4).
5. **Day marks.** Needs searching.
6. **Precedence among the annotations.** As far as she knows, no such
   rule existed. The 簠簋内伝 (*Hoki naiden*) is better not taken as a
   source; the 暦林問答集 (*Rekirin mondōshū*) can be relied on.
   Needs checking. — The app ranks nothing (SPEC §7.5), as she says; the
   choice of texts is ROADMAP K3.
7. **The bands' composition.** To be checked against the sources.
8. **The omitted annotations** (神吉日, 凶会日, 五墓日, 時下食). Definitely
   needs searching.
9. **The day's 九星.** The question was not clear to her.
10. **社日 at an equal distance.** Needs searching.
11. **九星気学 and onmyōdō.** «本命星 ≠ 九星! These are somewhat different
    things.» Needs checking. — The app's reading says the 本命星 is the
    birth year's star (SPEC §7.5, after Japanese Wikipedia 九星); what she
    separates is to be asked (ROADMAP K4).
12. **The month names.** «одной этимологии» underlined: which one?
    Translations of the month names, the established ones included, are
    to be found in the scholarly works. To check.
13. **六曜.** "Not Shinto" marked correct. The six-day cycle has been
    popular since the 19th century. (A line under it is struck out.)
14. **The Russian terms.** Some of the terms have established
    translations. — Which, she did not say; ROADMAP K1.
15. **天一天上 and the direction gods.** The wording on 日遊神 keeping the
    house and on 恵方 as 歳徳神's direction marked «верно»; the directions
    of 天一神 are to be checked. Counter-question: which other direction
    gods does the app compute? — Answered below.
16. **The tones** (八専間日, 犯土間日 neutral; 重日, 復日, 庚申 mixed;
    一粒万倍日 with its caveat). Needs searching.
17. **庚申待 and kaidan.** The 庚申 reading is correct, but it is not
    kaidan.

### Marginal notes on the rest

- 節気 (§II): "solar or lunar nodes?" — Solar: the 15° points of solar
  longitude (SPEC §7.1); the dossier said so, the page should too.
- 暦注 (§II's heading «Пометки альманаха»): «календарные примечания».
- 仏滅 («ничего не выйдет»): «смерть Будды».
- 二十八宿: there are established translations among the sinologists.
- 暦注下段, and the same for 選日 and 縁日: these terms are not found in
  Russian; a check is needed («нужна сверка»).
- 彼岸の中日 struck out: it is usually called simply 秋分 or 春分
  (*shūbun*, *shunbun*). 社日: "?". (Applied 2026-10-14 with the owner's
  word: 彼岸の中日 dropped from the page, the three names below changed,
  人日 and 社日 kept until K1; ROADMAP K2.)
- 旧正月: «лунный Новый год». 人日の節句: "?". 七夕: «Танабата», the gloss
  «вечер седьмого дня» struck out. 重陽の節句: «двойной девятки», not
  «двойного ян».
- The month names and the 二十四節気: to be corrected later («исправить
  потом», the second word read with some doubt), by the literature.
- Ticks of agreement: no whole-day colouring by luck, no weighing and no
  verdict (§III, *Not done on purpose*); the 九星気学 page «without free
  readings»; «ого» beside the Japanese interface as a first Weblate
  language.

### Her questions, and the answers

1. **Which other direction gods are computed or planned?** None: the app
   computes 天一神's sixteen days in heaven (天一天上) and 歳徳神's direction
   (恵方), nothing else — no 八将神, no 金神, no 日遊神's course, no
   方違え. The modern almanac's first page carries the year's 方位神; whether
   they belong on this page is the owner's (ROADMAP K5).
2. **Are the 中気 in the rules, since some annotations are counted by
   them?** Yes: the month takes its number from the 中気 it holds (SPEC
   §7.1), and the 二十四節気 shown are all 24 points, 節 and 中 alike. No
   annotation is computed from a 中気 other than through the month
   number (不成就日 by month and day) or the longitude (入梅, 半夏生, 土用);
   which annotations she means is to be asked.
3. **Does the app reproduce the almanac as printed in Japan today, or
   reconstruct an older one?** The owner (2026-10-12): as with the Tibetan
   page, not a reproduction of the modern almanac; an almanac on the old
   rules and readings, useful to a present-day practitioner of onmyōdō,
   Shinto or Shingon, ideally to all three (SPEC §7). The rules today come
   from modern digests (Japanese Wikipedia after 岡田・阿久根 1993, koyomi8,
   Todan), and the one old text read is the 簠簋内伝; which old texts set
   the standard is ROADMAP K3.
4. **What to work on first, before pricing?** The owner's choice (ROADMAP
   K, *Owner decisions*): the dossier mixes term translations, calendar
   rules, rare annotations and direction gods, and she asks for the
   emphasis.

### Her second answer (2026-10-14): the frame is the printed almanac

Told that the page is an almanac on the old rules for a present-day
practitioner, she answered that she had assumed the app would rest on the
traditional almanacs still printed in Japan, and that a reconstruction
has no bound: the calendar annotations that ever existed are «неприлично
много», many archaic ones (she names 天一, the 天一天上) are not used
today, and some are reckoned otherwise today than in the fourteenth
century (she names 歳徳神). A present-day Shinto practitioner takes the
calendar handed out at the shrines; an onmyōdō practitioner the same,
the tradition having reached today «в полуживом состоянии»; of Shingon
she does not know («там вообще отдельная песня»). The owner (2026-10-14):
the Shingon reader's reckoning is much nearer the Tibetan page's than an
onmyōji's or a Shinto priest's, so the Tibetan page serves that reader at
least; the remaining points are investigated here, not commissioned
(ROADMAP D10).

**What the shrines hand out, checked the same day.** Two unrelated
things carry the name.

- **神宮暦**, issued by the 神宮司庁 of Ise and distributed by the 神社本庁
  through every shrine with the 神宮大麻, is the heir of the official
  本暦 of 1883–1945. It holds the day list, the weekdays, the national and
  shrine festivals, the 二十四節気 and 雑節, the 干支, the moon's age, the
  旧暦 date, sun, moon and tide times and farming notes, in a 大暦 and a
  小暦; the 六曜 come as a separate sheet. Every luck annotation is left
  out on purpose since 1883 — Ise calls it the only «正暦» that
  «迷信的記述を排除し、科学的情報のみを記述», and Japanese Wikipedia says
  the 暦注 of luck and the 六曜 are «本暦からは現在も一切排除». Paper only,
  from the local shrine; no online edition.
  (https://www.isejingu.or.jp/about/jingutaima/,
  https://ja.wikipedia.org/wiki/神宮暦,
  https://fukushima-jinjacho.or.jp/monoshiri/pc/section14.html.)
- **The commercial almanacs** sold at shrines and shops, above all the
  神宮館高島暦 (神宮館 with the 高島易断所本部; unrelated to Ise, as
  Wikipedia notes) and its 家庭暦 and 運勢暦 siblings, are what "the
  traditional almanac printed today" means. The 令和8年 edition's day
  column carries 干支, 九星, 六輝, 中段 (the 十二直), 二十八宿 and 下段, and
  its front matter the 方位吉凶図, the 八将神 and 金神, a 二十八宿吉凶表
  and the 下段's explanation (the publisher's and Kinokuniya's listings:
  https://jingukan.co.jp/fortune-home/,
  https://www.kinokuniya.co.jp/f/dsg-01-9784867711965). Paper and a paid
  e-book, about 2,420 yen; not freely readable online. Its table of
  contents does not name 天一天上 or 歳徳神; whether its day column prints
  them is K4's.

**Online.** No shrine publishes its calendar as a page or a PDF. The
calendar sites reproduce the commercial almanacs' set: こよみのページ
(koyomi8.com, the app's vector source), rekichu.com, and
takao-hospital.net/koyomi, which says it is «高島暦にもとづく». On
2026-10-14 the three agreed (赤口; 閉; 軫; 九紫; 神吉日 and 大明日;
一粒万倍日 and 八専), so koyomi8 stands for the printed almanac well
enough for the rules; rekichu.com shows no 天一天上 that day. The NDL's
digital collections hold the pre-war 略本暦 (e.g. 明治13年, pid 2535376,
open on the internet) and the 大小暦 albums
(https://www.ndl.go.jp/koyomi/collection/index.html): the official line,
not the luck annotations. shrineheritager.com, which the owner asked
about, is a shrine-pilgrimage blog (実践和學 Cultural Japan heritage:
延喜式内社 by prefecture, explainers on 新嘗祭, 祈年祭, 例祭, 紙垂, 狛犬),
with nothing on calendars; its festival pages may help K2's names.

**What follows** (the owner, 2026-10-14: adjust the plan): the frame of
the 旧暦 page is the set of annotations the almanac printed today carries
— what the app already shows — and the old texts are read for the
readings and the corrections, not for annotations the almanac has
dropped (SPEC §7; ROADMAP K3, D8). Her two examples become K4 claims: whether
天一天上 is printed today, and how today's 歳徳神 differs from the old
reckoning. A paper 高島暦 is the reference to check the page against
(ROADMAP D12).

## K3-R: the 暦林問答集 (ROADMAP K3)

What the 暦林問答集 says of each annotation the app shows on the 旧暦 page,
and only those: an annotation the printed almanac of today has dropped is
not revived from it. With it, its three bad days against the 簠簋内伝's
table (*The personal reading of 三箇の悪日* above), whether it ranks the
annotations (question 6), and what it says of 歳徳神's reckoning (K4).
The edition, author and date come from the NDL catalogue, never from
memory; every passage with its pid and image number.

### The work, its author and the scans (read 2026-10-15)

**The text read.** 『暦林問答集』, two books (上・下), in the woodblock
『群書類従』, 巻第五百六, 雑部六十二, «撿校保己一集» (the compiler 塙保己一,
1746–1821, by the catalogue): NDL Digital Collections **pid 14488380**
(https://dl.ndl.go.jp/pid/14488380), 58 images, catalogued as 「暦林問答集
2巻」, 賀茂在方, «[18--]», series 「群書類從 ; 卷506. 雜部 ; 62」, call number
特2-131, 新城文庫, public domain (PDM), open on the internet. Cited below
as **GR**, with its image numbers (the printed folio numbers in the
margin run from 一 on img. 3 to 五十五 on img. 56). Every passage quoted
below is read on this scan.

**The witnesses.**

- A manuscript, 『暦林問答集』, 賀茂在方, «写», one fascicle, call number
  ちニ-5 (cover label 「暦林問答 全」, a 東京図書館 label): **pid 2533201**
  (https://dl.ndl.go.jp/pid/2533201), 53 colour images, PDM, open. Cited
  as **MS**. It has the preface (img. 3), the afterword dated in the same
  甲午 year and signed 在方 (img. 50), and a copyist's note after it:
  «正本書云 今考暦林之新書斷知累家之餘慶貴賤之謹慎子孫之鄭重者乎»,
  signed by a 大外史清原真人 (the signature line not read with certainty).
- A second copy of the same 群書類従 blocks: 群書類従 第636-637冊（巻505-506）,
  **pid 2559255** (https://dl.ndl.go.jp/pid/2559255), 114 images, PDM,
  open (the 暦林問答集 in its second half; not read).
- Typeset printings, for searching only: 『新校群書類従』 第22巻 (内外書籍,
  昭和7 = 1932), pid 1181028, its table of contents «曆林問答集 上/257»
  (送信サービス, for registered users only); 『羣書類従』 第28輯 (続群書類従完成会,
  1933, «曆林問答集…賀茂在方/688»; 1954, pid 2980902; 1959, pid
  2934516), NDL premises only. None was used.
- Not on the internet at the NDL: the separate woodblock printing of 文化8
  (1811), 2 vols, «奥付の出版者: 京都 林伊兵衛, 大坂 淺井吉兵衛, 江戸
  前川六左衛門», whose 見返し reads «賀茂保憲先師撰» (catalogue record
  000007481577, call number VF7-N74, from 渡辺敏夫's books; no pid), and a
  manuscript catalogued 「暦林或問集 2巻」, 賀茂在方, «写», 新城文庫 (no
  pid). Other libraries' records (国書データベース, CiNii) list more copies;
  not searched.
- Modern studies found in the catalogue, not read (copyrighted, and not
  needed for the text): 中村璋八「暦林問答集本文とその校訂」 and his
  『日本陰陽道書の研究』 (汲古書院 1985, ch. 6 「暦林問答集について」);
  馬場真理子「暦の「正理」—『暦林問答集』における暦注の解説を中心に—」
  (2017); 細井浩志 on the 古谷本 manuscript (2021, 2024) and 『古谷本『暦林問答集』
  : 写真と翻刻』 (活水女子大学, 2025).

**Author and date, from the text itself.** The preface (GR img. 2–3)
ends:

> 貞觀之初大春日真野麻呂又天德之末吾祖司暦博士賀茂保憲博考大成而所獻之暦天数不違所傳莫不規模然歳〻時〻愚師野巫之僻説多起正理錯乱矣故今剪截煩浮之辞採機要之説號曰暦林問答廣来喆補其闕焉
> 應永甲午孟春日　正儀大夫司暦博士賀茂在方書

"At the beginning of Jōgan, Ōkasuga no Manomaro, and at the end of
Tentoku my ancestor the calendar doctor Kamo no Yasunori, studied widely
and completed [the calendar]; the calendars they presented did not stray
from the heavens' numbers, and what they handed down was a model to all.
But year after year, season after season, the twisted teachings of
foolish masters and country shamans have multiplied, and the true
principle has fallen into disorder. So now I cut away the verbose and
idle words, gather the essential teachings, and call it 'Questions and
Answers from the Forest of the Calendar', and ask later sages to fill
its gaps. Written on a day of the first month of spring of the 甲午 year
of Ōei, by the calendar doctor Kamo no Arikata, 正儀大夫."

So the work is 賀茂在方's (the catalogue: 賀茂, 在方, −1444), written
against the "twisted teachings" of unlicensed diviners; its 甲午 year of
應永 is 1414 by the sexagenary count (a reader's pencil note in GR's
margin, img. 56, writes «応永二十一甲午 1414»; the print gives only the
cyclic year). The 1811 printing's «賀茂保憲先師撰» names the ancestor the
preface names, not the writer. The afterword (GR img. 56, MS img. 50, signed «在方誌»,
dated «竜集甲午孟春日») gives the plan: «分上下巻象乎二儀上二十四段者節氣之定法下四十段者五行之成數»
— two books after the two powers, the first of 24 sections after the
fixed number of the solar terms, the second of 40 after the
"completed number" of the five agents; and its range: «始自天地之根元終至宿曜之吉凶粗舉八八問»,
from the root of heaven and earth to the luck of the mansions and
planets, 64 questions in all. A closing note (img. 57) says a grandson
copied «祖父在方卿» 's book at the request of the 持明院殿, and the 群書類従
editors add in small print «右暦林問答以印本及五行大義校合了»: collated
with a printed edition and the 五行大義.

**What it is.** Each section is one question, «或問…何也», and an answer,
«答曰», that quotes the older Chinese and Japanese authorities
(『暦例』, 『新撰陰陽書』, 『五行書』, 『尚書暦』, 『郝震堪餘八會經』, 『金匱經』 …)
and adds the writer's view («今按»).

**Its sections** (tables of contents, GR img. 3–4 for 上, img. 36–37 for 下;
the section headings in the text agree):

| 上 | | 下 | |
| --- | --- | --- | --- |
| 1 天地 | img. 4 | 25 土用事 | img. 38 |
| 2 五行 | img. 7 | 26 弦望 | img. 39 |
| 3 日 | img. 8 | 27 社日 | img. 40 |
| 4 月 | img. 8 | 28 三伏 | img. 40 |
| 5 星 | img. 9 | 29 臘 | img. 41 |
| 6 大歳 | img. 11 | 30 沒滅 | img. 41 |
| 7 歳徳 | img. 12 | 31 大歳位前對後 | img. 41–42 |
| 8 大將軍 | img. 13 | 32 天恩 | img. 42 |
| 9 大陰 | img. 13 | 33 天赦 | img. 42–43 |
| 10 歳刑 | img. 14 | 34 母倉 | img. 43 |
| 11 歳破 | img. 15 | 35 歸忌 | img. 43 |
| 12 歳殺 | img. 16 | 36 血忌 | img. 43 |
| 13 黄旛 | img. 16 | 37 厭對 | img. 43–44 |
| 14 豹尾 | img. 16 | 38 無翹 | img. 44 |
| 15 歳名 | img. 16 | 39 九坎 | img. 44 |
| 16 歳次 | img. 17 | 40 重 | img. 44–45 |
| 17 二十四氣七十二候 | img. 18–27 | 41 復 | img. 45 |
| 18 六十四卦 | img. 27–28 | 42 往亡 | img. 45–46 |
| 19 閏月 | img. 29 | 43 日遊 | img. 46 |
| 20 日月蝕 | img. 30 | 44 凶會 | img. 46–47 |
| 21 納音 | img. 31 | 45 八竜七鳥九虎六蛇 | img. 47 |
| 22 十二直 | img. 32–34 | 46 五墓 | img. 47–48 |
| 23 十干十二支 | img. 34 | 47 伐 | img. 48 |
| 24 月建 | img. 34–35 | 48 遠行 | img. 48 |
| | | 49 忌夜行 | img. 48 |
| | | 50 天間 | img. 48 |
| | | 51 歳下食 | img. 48–49 |
| | | 52 下食時 | img. 49 |
| | | 53 天一天上 | img. 49–50 |
| | | 54 大將軍行 | img. 50 |
| | | 55 土公土府 | img. 50–51 |
| | | 56 伏竜 | img. 51 |
| | | 57 十干吉凶 | img. 51–52 |
| | | 58 十二支吉凶 | img. 52–53 |
| | | 59 二十八宿吉凶 | img. 53–54 |
| | | 60 七曜吉凶 | img. 54 |
| | | 61 滅門太禍狼籍 | img. 54–55 |
| | | 62 羅刹 | img. 55 |
| | | 63 甘露 | img. 55 |
| | | 64 金剛峯 | img. 55–56 |

(The 下 list numbers both 沒滅 and 大歳位前對後 «第三十»; the text's
own headings run 沒滅 30, «歳位歳前歳對歳後» 31. The headings in the
text differ from the list in places: «天一» 53, «大將軍遊行» 54, «土公遊行土府所在»
55, «十干» 57, «十二支» 58, «滅門大過狼籍» 61. The 上 book ends on img. 35,
«暦林問答集上終», and 下 begins on img. 38, «暦林問答集下».)

**Coverage at a glance.** Of the annotation families the app shows, the
work has sections on the 十二直, 歳徳 (the 恵方), 土用, 社日, 天恩日, 天赦日,
母倉日, 帰忌日, 血忌日, 重日, 復日, 往亡日, 歳下食, 天一天上, the
二十八宿's luck and the three bad days (滅門・太禍・狼籍), and the year's
direction gods of the modern almanac's first page (大歳, 大將軍, 大陰, 歳刑,
歳破, 歳殺, 黄旛, 豹尾: ROADMAP K5). It has no section on the 六曜 (the
expert: popular only since the 19th century), the day's 九星, 大明日,
節徳日, 鬼宿日 as a 下段 day, 受死日, 十死日, 天火日, 地火日, the 選日 of
the modern almanac (一粒万倍日, 不成就日, 三隣亡, 十方暮, 八専, 犯土), the
縁日, or the 雑節 other than 土用 and 社日; whether any of these is
named inside another section is said under each group below.

### The 中段: the 十二直 (§22, GR img. 32–34)

> 釋十二直第二十二
> 或問十二直何也　答曰新撰陰陽書又郝震堪餘八會經等兩説皆以同而上配于星辰下主万物以配於人事故吉凶尤大不可不用捨也
> 建者斗柄所指之名也能建生万物故曰建尚書暦曰安社稷冠帶立柱納財及奴婢出行吉也
> 除者斗柄前辰也又名戸曹折衝万物除去百凶故曰除書云療病祠祀合薬針刺吉
> 滿者天之倉曹財貨所也奄覆凶咎滿益万物故曰滿書云造屋舎移徙嫁娶内財及奴婢裁衣出行造車塗竈吉也
> 平者天上會曹平分万物也又名帝路故曰平書云造屋舎移徙嫁娶内財及奴婢裁衣吉
> 定者斗柄前之四辰也又名大忌能定諸客故曰定書云造屋舎移徙嫁娶安宅内財及奴婢裁衣買馬牛起土祠祀吉
> 執者斗柄前五辰也能執斷万物故曰執昏云張設羅網射獵收捕盜賊吉
> 破者斗柄之相衝破所也又名天之游激故曰破昏云收鬼捕邪治病舉軍攻擊所向吉也
> 危者斗魁之前險也不可昇高故曰危昏云張設羅網魚捕射獵伐樹木吉
> 成者斗柄當相對又名天之主記為事必成故曰成書云祠祀入宮造屋舎移徙嫁娶出行裁衣吉
> 收者謂收斂万物又名天倉故曰收昏云造屋舎入室入宮移徙嫁娶治壁垣張設羅網捕縛田獵下種種樹吉
> 開者斗柄居前也天之使者開險通後故曰開昏曰造屋舎起土移徙嫁娶内財及奴婢立門戸祠祀出行入學加冠拜官治病吉
> 閉者名嘆星閉塞不通故曰閉尤禁邪悪之日也修隄防塞穴吉
> 郝震堪餘八會經云建者主足除者主尻滿者主腹平者主背定者主胸執者主手破者主口危者主鼻成者主眉收者主髪開者主耳閉者主目十二直釋大槩如此

(GR img. 32, left page, to img. 34, right page; the line breaks are
ours, one station to a line. «昏» is printed for the citations after 執;
it reads as a short form of 暦, the 尚書暦 cited at 建 — a doubt. «内財»
is 納財, as the 建 line writes it.)

"The 新撰陰陽書 and the 郝震堪餘八會經 agree: above they are matched to the
stars, below they govern the ten thousand things and are matched to
human affairs, so their good and bad fortune is especially great and
they must be heeded in choosing what to do and what to leave."

| Station | What it is | Good for (暦林問答集) | The app's lists (Todan) |
| --- | --- | --- | --- |
| 建 | where the Dipper's handle points; it establishes and gives life | state rites (安社稷), capping (冠帶), raising pillars, taking in wealth and servants, setting out | good: everything; avoid: moving earth, boarding ships |
| 除 | the station before the handle; clears away a hundred evils | treating illness, rites, compounding medicine, acupuncture | clearing out, throwing away |
| 滿 | heaven's granary; covers misfortune and fills all things | building, moving house, marriage, taking in wealth and servants, cutting clothes, setting out, building carts, plastering the hearth | shrine rites, building, moving, weddings, opening a shop, sowing, moving earth |
| 平 | heaven's assembly that shares out evenly; the emperor's road | building, moving house, marriage, wealth and servants, cutting clothes | consultations, negotiations |
| 定 | the fourth station before the handle; "great taboo", settles all guests | building, moving house, marriage, settling a dwelling, wealth and servants, cutting clothes, buying horses and oxen, moving earth, rites | sowing, weddings, digging wells, fixing decisions |
| 執 | the fifth before the handle; seizes and cuts off | spreading nets, hunting, arresting thieves | harvesting, buying, acquiring |
| 破 | the station opposite the handle, where it breaks; heaven's 游激 | catching demons and the possessing spirit, treating illness, raising armies to attack | avoid: promises, consultations, agreements |
| 危 | the danger before the Dipper's bowl; "do not climb high" | spreading nets, fishing, hunting, felling trees | avoid: journeys, sea travel |
| 成 | heaven's recorder; "what is done is completed" | rites, entering the palace, building, moving house, marriage, setting out, cutting clothes | money talks, opening a shop, announcements, raising pillars |
| 收 | gathers in all things; heaven's granary | building, entering a house or the palace, moving house, marriage, mending walls, nets, arrests, hunting, sowing, planting trees | storing, collecting |
| 開 | heaven's messenger opens the dangerous way | building, moving earth, moving house, marriage, wealth and servants, setting up gates, rites, setting out, starting school, capping, taking office, treating illness | starting school, opening a business, beginnings |
| 閉 | "the sighing star", blocked; the day that forbids evil | repairing dykes, stopping holes | avoid: opening a shop, beginnings |

It names nothing to avoid except on 危 ("do not climb high") and, by its
name, 閉; every station has its good works, 破 among them. The body
parts (建 the feet, 除 the buttocks, 滿 the belly, 平 the back, 定 the
chest, 執 the hands, 破 the mouth, 危 the nose, 成 the eyebrows, 收 the
hair, 開 the ears, 閉 the eyes) are the 八會經's.

**What the app needs.** The stations' rule (建 on the day whose branch is
the month's, the month by the Dipper's handle) agrees with §24 月建
(img. 34–35): «月建者北斗之所指柄之辰也觀斗柄之指於寅方定歳首故以寅月今為正月»,
the month is named by the branch the Dipper's handle points to, and the
寅 month is the first, «自尓至今無改». The good lists differ from the
app's modern lists for most stations: the old text gives 滿, 平, 定, 成,
收 and 開 all as good for building, moving house and marriage, and gives
破 good works (exorcism, healing, war) where the app lists only what to
avoid. 建's "good for everything" and "avoid moving earth" are not in
it. The 十二直 are called "especially great in good and bad fortune",
a statement of weight, not a rule of precedence (below, *Ranking*).
**Built 2026-12-02** (ROADMAP D8, the owner: "the 暦林問答集's lists"):
each station's reading says what the text says it is, and its good list
is the text's; no avoid lists, the tones kept as the page's; «收» is the
app's 納.

### 歳徳神 and the 恵方 (§7, GR img. 12–13; MS img. 12)

> 釋歳徳第七
> 或問歳徳者何也　答曰五行書云凡陰陽用事遇徳為善故歳徳方一年間有徳方也皆十干徳也但五為陽徳〔甲丙戊庚壬〕五為陰徳〔乙丁巳辛癸〕其甲歳徳者在東宮甲方丙歳徳者在南宮丙方戊歳徳者在中宮戊方〔中宮者在丙方〕庚歳徳者在西宮庚方壬歳徳者在北宮壬方此五干歳徳各為陽徳故在其方次乙歳徳者在西宮庚方丁歳徳者在北宮壬方巳歳徳者在東宮甲方辛歳徳者在南宮丙方癸歳徳者在中宮戊方其乙丁巳辛癸者為陰干故自無徳配合陽干而成徳是以乙[巳]為甲妻相合故巳歳徳在甲辛為丙妻相合故辛歳徳在丙乙為庚妻相合故乙歳徳在庚癸為戊妻相合故癸歳徳在戊孔子曰禀氣於陽定形於陰〔云云〕其戊巳者火生土之故戊属丙方巳属丁方又号中宮戊巳土也五行木也言宮者舎也故称之五行皆畏於相尅故以木妹庚庚金以火妹妻於壬水以土妹妻於甲木以金妹妻於丙火以水妹妻於戊土是五行皆畏於相尅故各配合而以生万物也

(GR img. 12, left half of the right page, to img. 13, right page;
〔〕 small double-line notes; GR prints 巳 throughout for the stem 己;
at «是以乙為甲妻» a reader has circled 乙 and written 巳 beside it,
which the sense needs: 己 is 甲's wife. MS img. 12 has the same text
with 己 written correctly, «五行本也» for GR's «五行木也», and
«故以木妹妻庚金» where GR drops 妻.)

"The 五行書 says: whenever yin and yang are put to use, meeting virtue
is good; so the 歳徳 direction is the direction that holds virtue for
the year. All are the virtues of the ten stems. Five are yang virtues
(甲丙戊庚壬), five yin (乙丁己辛癸). A 甲 year's 歳徳 is in the eastern
palace, the 甲 direction; 丙's in the southern palace, the 丙 direction;
戊's in the central palace, the 戊 direction [note: the central palace
is in the 丙 direction]; 庚's in the western palace, the 庚 direction;
壬's in the northern palace, the 壬 direction. These five stems' 歳徳
are yang virtues and so sit in their own directions. Next: 乙's 歳徳 is
in the western palace, the 庚 direction; 丁's in the northern palace,
the 壬 direction; 己's in the eastern palace, the 甲 direction; 辛's in
the southern palace, the 丙 direction; 癸's in the central palace, the
戊 direction. 乙丁己辛癸 are yin stems and have no virtue of their own;
they take it by marriage to a yang stem. 己 is 甲's wife, so 己's 歳徳 is
at 甲; 辛 is 丙's wife, so at 丙; 乙 is 庚's wife, so at 庚; 癸 is 戊's
wife, so at 戊. … 戊 and 己 [belong to the centre] because fire
generates earth: 戊 belongs to the 丙 direction, 己 to the 丁 direction,
and they are called the central palace, earth. … The five agents all
fear the one that overcomes them, so each gives its younger sister in
marriage to it [wood's to 庚 metal, fire's to 壬 water, earth's to 甲
wood, metal's to 丙 fire, water's to 戊 earth], and by these matches the
ten thousand things are born."

**What the app needs.**

- The 歳徳 by the year's stem, in the 暦林問答集: 甲・己 → 甲 (east),
  乙・庚 → 庚 (west), 丙・辛 → 丙 (south), 丁・壬 → 壬 (north), 戊・癸 →
  戊, "the central palace", which its note places in the 丙 direction.
  The app's rule (`Rekichu.ehouOf`: 甲己 east-northeast 75°, 乙庚
  west-southwest 255°, 丙辛 and 戊癸 south-southeast 165°, 丁壬
  north-northwest 345°) gives the same direction for every stem, 戊 and
  癸 included, by way of the note. What the old text adds: the 戊・癸
  direction is the centre, reckoned to 丙 by a note, not a fifth
  compass point of its own; and the 歳徳 is the yang stem's virtue, the
  yin stem borrowing its husband's.
- The year is the stem's year; the section does not say where the year
  begins (立春 or the new year), so the app's 立春 stays the modern
  digests' (SPEC §7.5).
- Its reading: what is done facing the 歳徳 meets virtue and is good
  («凡陰陽用事遇徳為善»). The section names no works and no "facing"
  custom (the 恵方参り, the 恵方巻) and no image of a goddess; the app's
  reading ("whatever is done facing this direction is lucky") states
  no more than the old text.
- **K4, "reckoned otherwise today than in the fourteenth century".**
  For the direction itself the 暦林問答集 (1414) and the app's modern rule
  agree stem by stem; the only difference found is that 戊・癸 is the
  centre, put at 丙 by a note. What she meant (another rule for 戊・癸,
  the goddess, the year's beginning, the 恵方's customs) is not
  settled by this text; it is a question for her (*Open*).
- Beside 歳徳, §6 大歳 (img. 11–12) calls the 大歳's direction «一年之君有福最吉方也»,
  the lord of the year, the luckiest direction, against which nothing
  bad may be done; it and §8–§14 (大將軍, 大陰, 歳刑, 歳破, 歳殺, 黄旛,
  豹尾, img. 13–16) are the year's direction gods of K5, not read here.

### The 下段 days (§32–§42, §51; GR img. 42–46, 48–49; MS img. 35–36)

Each passage as printed in GR; 巳 is GR's form of the stem 己 throughout,
〔〕 a small double-line note, line breaks ours.

**天恩 (§32, GR img. 42, MS img. 35).**

> 或問天恩者何也　答曰暦例云天恩者天之位有四禁之道常開一也其自甲子至癸亥六十日也四分一是十五日也其甲配于子巳配于卯酉甲在十干之始子在十二支之始故自甲子至戊辰五日之間為天恩之日又巳為十干之主卯酉為天地之緯故自巳卯至癸未五日之間為天恩日又自巳酉至癸丑五日之間為天恩日合十五日皆為天恩日如此支干偶助而成育万物故名天恩日尤好日也

"Heaven's grace: of heaven's four forbidden ways, one is always open.
Of the sixty days, a quarter, fifteen. 甲 heads the stems and 子 the
branches, so 甲子 to 戊辰; 己 is the stems' lord and 卯 and 酉 heaven's
and earth's weft, so 己卯 to 癸未 and 己酉 to 癸丑: fifteen days in all.
Stem and branch help one another and rear the ten thousand things; a
very good day." The fifteen are the app's (`TENON`: 1–5, 16–20, 46–50).
It names no works; the app's "not to be used for sad occasions" is not
in it.

**天赦 (§33, GR img. 42–43, MS img. 36).**

> 或問天赦日者何也　答曰通鑑云天赦者天之生養万物宥其罪日也故曰天赦百神上天之日也無所禁忌春戊寅夏甲午秋戊申冬甲子此皆天赦日也夫甲戊者為陽干之位子午者為天地經寅申者為陰陽之主是以戊寅甲午戊申甲子者於四時而名天赦日舉百事吉也

"The day heaven, which bears and rears all things, pardons their
wrongs; the day the hundred gods rise to heaven; nothing is forbidden.
Spring 戊寅, summer 甲午, autumn 戊申, winter 甲子 … every undertaking
is lucky." The app's four days and its reading (the gods rise, the
wrongs forgiven, good for everything) agree. (MS img. 36 writes «春戊刀»
for 戊寅: see *For K6-R's questions* on 刀.)

**母倉 (§34, GR img. 43, MS img. 36).**

> 或問母倉者何也　答曰暦例云母倉者五行所生之母辰也春之木王之時亥子母倉日水生木故也夏者火王之時寅卯母倉日火生土故也秋金王之時丑未母倉日土生金故也冬者水王之時申酉母倉日金生水故也五行皆以母之位為母倉日也是舉百事吉也

GR as printed; MS img. 36 reads at the summer clause
«夏火王之時刀卯母倉日木生火故也四季土王之時巳午母倉日火生土故也», so GR
has dropped a line by eye-skip (from the first «…生» to the second) and
lost the earth months. "The 母倉 is the branch of the agent that bears
the ruling one: spring (wood) 亥子, water bearing wood; summer (fire)
寅卯; the four earth seasons 巳午 (MS); autumn (metal) 丑未; winter
(water) 申酉. Every undertaking is lucky." Against the app (`BOSO`:
寅卯 months 子亥, 巳午 寅卯, 辰未戌丑 巳午, 申酉 丑辰未戌, 亥子 申酉): the
same but autumn, where the old text has 丑未 only and the app adds 辰戌.
Its reading has nothing of "as a mother her child" or of marriage
especially; only "good for every undertaking".

**帰忌 (§35, GR img. 43, MS img. 36).**

> 或問歸忌者何也　答曰暦例云歸忌者天棓星之精也此星上衛紫宮下防門闕凡有四名一曰歸忌二曰皈化三曰天小女四曰皈来主丑寅子日自天降地而来居人家門防禦皈家来故遠行皈家移徙嫁娶加冠入國皆不吉也

"The spirit of the star 天棓, which guards the Purple Palace above and
the gate-towers below; four names. It rules the 丑, 寅 and 子 days, comes
down and stays at people's gates and keeps the homecomer out: long
journeys, coming home, moving house, marriage, capping and entering a
province are all unlucky." The three branches are the app's (`KIKO`),
which the text does not tie to months; the app's avoid list
(journeys, coming home, moving, bringing in a bride) is the old one,
with capping and entering a province besides; lending money is not in it.

**血忌 (§36, GR img. 43, MS img. 36).**

> 或問血忌者何也　答曰郝震堪輿經云血忌者天精也云梗河之精也有三名一曰殺忌二曰日忌三曰血忌從丑始至于子終来往十二辰運而復始主斂伐故刑戮及針灸出血等犯用之凶也

"The spirit of 梗河; three names; it starts from 丑 and ends at 子,
running the twelve branches round; it rules gathering in and cutting
down, so executions, acupuncture and moxa, letting blood are unlucky."
The app's table starts at 丑 in the 寅 month; the text gives the start
only. The app's avoid list (acupuncture, bloodshed, hunting) has
hunting for which the text has executions.

**往亡 (§42, GR img. 45–46).**

> 或問徃亡者何也　答曰新撰陰陽書云徃亡者天之斂鬼也暦例云徃者去也亡者無也有三名一曰徃亡二曰天門三曰天從行十二節而一歳有十有二日今按自立春七日自驚蟄十四日自清明二十一日合四十二日春徃亡也自立夏八日自芒種十六日自小暑二十四日合四十八日夏徃亡也自立秋九日自白露十八日自寒露二十七日合五十四日秋徃亡也自立冬十日自大雪二十日自小寒三十日合六十日冬徃亡也四時合二百有四日也是丁歳之数不足故失陰陽之数仍云窮日其日不可遠行又出軍憂死不還尤凶也

"Heaven's gatherer of ghosts … it goes with the twelve 節, twelve days a
year. By my count: the 7th day from 立春, the 14th from 驚蟄, the 21st
from 清明 … the 30th from 小寒 … so it is called the exhausted day: no
long journey; an army that sets out fears death and does not return;
very bad." The twelve counts are the app's (`OMO_DAY`), counted from
the 節 itself as day 1 or day 0 the text does not say (a question). The
app's "the day armies did not march" is the old text's; its avoid list
(journeys, taking office, moving, weddings) goes beyond it (journeys
and war only). «丁歳» is printed; the sense is unclear (a doubt).

**重 (§40, GR img. 44–45).**

> 或問重者何也　答曰暦例云檢巳當純乾檢亥當純坤陰陽是重也又云巳亥天地之木也今按巳四月建主乾卦重陽也亥十月建主坤卦重陰也以重陽重陰故為重日舉百事必重疊也更不可為凶事又雖吉事随事可用之矣

"巳 is pure 乾 and 亥 pure 坤 … so 巳 and 亥 days are 重日: whatever is
done is doubled; never do an ill deed on it; even a good one, use it
according to the matter." (Here 巳 is the branch; «天地之木» is printed,
perhaps for 本, a doubt.) The app's rule (巳 and 亥 days) and its "good
for good things, bad for bad" agree; weddings are not named.

**復 (§41, GR img. 45–46).**

> 或問復日者何也　答曰暦例云復者寅卯月者木王故正月甲日復日又相對庚日復日也二月乙日復日又相對辛日復日也三月土王故戊巳日復日土者依無相對之位連日復日也巳午月者火王故四月丙日復日也又相對壬日復日也五月丁日復日也又相對癸日復日也六月土王故戊巳日連日復日也申酉月者金王故七月庚日復日又相對甲日復日也八月辛日復日又相對乙日復日也九月土王故戊巳日連日復日也亥子月者水王故十月壬日復日又相對丙日復日也十一月癸日復日又相対丁日復日也十二月土王故戊巳日連日復日也吉凶皆同重日也

The months' stems and their opposites, earth months 戊己: the app's
`FUKU_STEMS` cell by cell; "good and bad alike as on 重日".

**歳下食 (§51, GR img. 48–49).**

> 或問歳下食者何也　答曰尚書暦云歳下食者有天狗星其精也是以云天狗出食日又号深悪神日六十日一出食一歳六食也但輕凶也支干吉并者用之無咎也

"The spirit of the star 天狗: the day it comes out to eat, also called
the day of the deep-evil god; once in sixty days, six times a year. But
it is a light bad day: where stem and branch are both lucky, use it
without blame." This is the 1901 guide's condition (above, *歳下食, a
second witness*) in a text of 1414, and the app's "light bad day",
from a classical source. It gives no table of the days.

**Not in the work.** No section, and no mention found in the sections
read, of 大明日, 節徳日, 鬼宿日, 受死日, 十死日, 天火日, 地火日 (§47 伐 and
§45 八竜七鳥九虎六蛇 are other days). §44 凶會 and §46 五墓 exist (img.
46–48) but the app leaves both out (SPEC §7.5) and nothing is revived.

### The 選日 and the 縁日 (§53 天一, §43 日遊, §58 十二支; GR img. 46, 49–50, 52–53)

**天一天上 (§53, GR img. 49–50).**

> 或問天一者何也　答曰春秋命暦云天一者地星之灵也太一者人星之灵也尤為尊星倶在天上紫微宮門外左曰天一右曰太一天一主戰鬪知吉凶太一主風雨水旱兵革飢疫灾害而遊行九宮陰陽書云天一者巳酉日從天来居東北維六日化人頭蛇身乙卯日移居正東五日化人頭魚身庚申日移居東南維六日化人頭鷹身丙寅日移居正南五日化人頭鶏身辛未日移居西南維六日化人頭半身丁丑日移居正西五日化人頭馬身壬午日移居西北維六日化人頭竜身戊子日移居正北五日化人頭亀身從癸巳日上天十六日間招搖大微星大紫房等宮遊行而從巳酉日降地運行八方而角六日方五都四十四日運終焉其天一遊行方角百事犯向之大凶戰鬪向之弩弓折産乳向之死傷尤大凶東北維艮方正東卯方也餘倣之

(«人頭半身» at 辛未 and «人頭竜身» at 壬午 are read with doubt: the
character before 身 in each is small and unclear on the scan.)
(Both are clear in the second copy of the blocks, pid 2559255 img. 104;
MS writes «羊» at 辛未 and a beast's character, not 竜, at 壬午: *Open*
below.)

"天一 is the spirit of the earth star … 天一 rules battle and knows good
and bad fortune. The 陰陽書: on 己酉 天一 comes down from heaven to the
north-east corner for six days, in the shape of a man's head and a
snake's body; on 乙卯 it moves to due east for five days; 庚申 south-east,
six; 丙寅 due south, five; 辛未 south-west, six; 丁丑 due west, five; 壬午
north-west, six; 戊子 due north, five; from 癸巳 it goes up to heaven for
sixteen days and wanders the palaces of 招搖, 大微, 大紫 and the 房; from
己酉 it comes down again and goes round the eight directions, six days
in a corner and five in a cardinal point, 44 days in all. Whatever is
done facing the direction where 天一 wanders is very bad: in battle the
crossbow breaks, in childbirth there is death and harm."

- The sixteen days in heaven, 癸巳 to 戊申, are the app's (sexagenary
  30–45). The 44-day course on earth is K4's "天一神's course": 己酉 NE 6,
  乙卯 E 5, 庚申 SE 6, 丙寅 S 5, 辛未 SW 6, 丁丑 W 5, 壬午 NW 6, 戊子 N 5.
  (6 + 5) × 4 = 44 and 44 + 16 = 60.
- The app's reading ("no direction is blocked and any journey is fine")
  is the consequence the old text implies but does not state: it names
  only the harm of facing 天一's direction on the 44 days.

**日遊 (§43, GR img. 46).**

> 或問日遊者何也　答曰訪諸文日遊之説多矣日遊所在尤有忌諱夫日遊者天一火神也日之精氣下主宮舎内外而遊八方主日精之故名日遊也自癸巳日至巳酉日十七日在屋内又戊巳日居屋舎内餘日皆運轉八方今暦所載者只在屋舎内耳八方遊行者皆略之此日勿掃屋舎内又婦人産期之時避母屋移庇間無咎也

"日遊 is 天一's fire god … From 癸巳 to 己酉, seventeen days, it is
inside the house, and on 戊 and 己 days too; on the other days it goes
round the eight directions. The almanac of today prints only its days
in the house and leaves out its wanderings. On these days do not sweep
inside the house; a woman near childbirth moves from the main house to
the side room, and no harm follows."

- So the old text puts 日遊 in the house 癸巳–己酉, the 天一天上 days and
  one more, and also on every 戊 and 己 day. The app's reading says
  "Nichiyū-jin stays in the house instead: keep it clean"; the old text
  says the opposite of the second half: **do not sweep the house** on
  these days. A correction for the reading (K3/D8).
- «今暦所載者只在屋舎内耳»: already in 1414 the almanac printed only the
  house days, not the course.

**The 縁日 days in §58 十二支吉凶 (GR img. 52–53).** The section lists,
branch by branch, what is not done on each day, with small notes from
the 尚書暦, 群忌 and 八會經. Read in outline only (the small notes not
all read with certainty): 寅日 «不鮮祭 … 不解除» (no sacrifices, no
purification) — no word of weddings, which the app's 寅の日 reading
avoids; 巳日 «不造屋舎 … 不出行 … 不吊人» (no building, no journeys, no
condolence visits). The app's 縁日 readings (Bishamonten, Benzaiten,
Daikokuten, 庚申待) have no counterpart in it; §57 十干吉凶 has 庚日 «不出金錢»
and nothing of 庚申 or 甲子 as festival days.

**The modern 選日** — 一粒万倍日, 不成就日, 三隣亡, 十方暮, 八専, 大犯土
and 小犯土 — have no section and are not named in the sections read.
(§55 土公土府, img. 50–51, is the earth god's course, not the 犯土.)

### The 雑節: 土用 and 社日 (§25, §27; GR img. 38–40, MS img. 32–34)

**土用 (§25, GR img. 38–39; MS img. 32–33).**

> 或問土用事何也　答曰暦例云土用事暦筭定之不可起土其五行皆配於四方故主十干十二支以成四時春木用事刁十八日甲十八日乙十八日卯十八日合七十二日也木一氣之数木王時也辰十八日土用事土王時也夏火用事巳十八日丙十八日丁十八日午十八日合七十二日火一氣之数火王時也未十八日土用事土王時也秋金用事申十八日庚十八日辛十八日酉十八日合七十二日金一氣之数金王時也戌十八日土用事土王之時也冬水用事亥十八日壬十八日子十八日癸十八日合七十二日水一氣之数也水王時也丑十八日土用事土王之時也土為五行之王故為王於四季四時土用数合七十二日為土王之位是五行之数合三百六十日一歳之数也但春秋冬之三土用者皆為散王之位未能相生春土畏木故春土用者不専秋土用者土羨老故無威冬土用者居水與木間而不専故為王之位夏獨正為土王之位戊属於丙巳属於丁其土見生於火故以夏土用正為土王之時是以生金於西也春木用事無伐木夏火用時無縱火秋金用時無禁金石冬水用時無澤池堰四季時無犯土是五行妙用大槩如此

(«刁» stands where the count needs 寅; MS has «土羨老», read with doubt
in both; MS reads «不專故為散王之位» where GR drops 散; for «禁» and
«澤» see *For K6-R's questions*.)

"The 土用 is fixed by the calendar's reckoning: **do not move earth**.
… Each agent has four eighteen-day spans, 72 days; the eighteen days of
辰, 未, 戌 and 丑 are 土用, earth's rule, 72 days in all, and the five
agents' 72 days make the year's 360. But the 土用 of spring, autumn and
winter are earth's scattered rule …; only summer's is earth's true
rule, since fire bears earth. In wood's season do not fell trees, in
fire's do not set fires, in metal's do not burn metal and stone, in
water's do not breach ponds and weirs, in the four 土用 do not
disturb the earth."

- The app's rule (18 or so days before each 立) and reading (the days
  "five-element theory gives to earth") agree; the old text adds the one
  avoidance the app's reading lacks, **no earthworks during 土用**
  («不可起土», «四季時無犯土»), and that the summer 土用 is earth's true one.
- It says nothing of the Ox days (土用の丑).

**社日 (§27, GR img. 40–41; MS img. 33–34).**

> 或問社者何也　答曰尚書暦云社者歳之春秋可祀之社事土地之主也稷五穀之長也二月八月之中氣也二月為春社八月為秋社百穀實而稼穡成報德而祀之故春社者近於春分戊日秋社近於秋分戊日也各命民祭於土地將攘悪氣其戊土也故取其日祭之也

"The 社 is the lord of the land, 稷 the chief of the five grains;
spring and autumn are when they are worshipped, at the 中氣 of the
second and eighth months … so the spring 社 is the 戊 day near 春分, the
autumn 社 the 戊 day near 秋分; the people are made to sacrifice to the
earth to drive off bad 氣. 戊 is earth, so its day is taken." The app's
rule (the 戊 day nearest the equinox) is this; the old text gives no
rule for a tie (question 10 stays open), and its reading supplies what
the app's lacks: an offering to the god of the land for the harvest,
with 戊 chosen because it is earth.

### The 二十八宿 (§59, GR img. 53–54)

> 或問二十八宿有吉凶乎　答曰二十八宿〔并七曜〕者天之元氣万物之精也故吉凶甚明矣今大槩釋之宿曜經云牛宿為吉祥宿每日午時直事是以午時為吉祥又云畢翼斗壁為安重宿此等宿直日造宮殿伽藍館宇寺舎種蒔婚姻造家具入道場入壇受灌頂等宜觜角房奎為和善宿此宿直日學伎藝習真言受灌頂求婚姻舉錢對君王參將相冠帶出行服藥等吉參柳心尾為悪害之宿此宿直日圍城斫營徵兵略賊交陳破敵宜鬼軫胃婁為急速之宿此宿直日進路出行入學受業服藥入道場受灌頂吉星張箕室為猛悪之宿此宿直日射獵祭天祈神求兵威吉井亢女虛危五宿為輕躁之宿此宿直日學乘象馬種蒔服藥吉昴氐為剛柔之宿此宿直日造家具送葬鑽火入宅王者盟會吉也

The 宿曜經's seven classes, with 牛 apart as the auspicious mansion that
rules every day at the horse hour:

| Class | Mansions | Good for |
| --- | --- | --- |
| 安重 (steady) | 畢 翼 斗 壁 | building palaces, temples and houses, sowing, marriage, household goods, entering the practice hall or the altar, receiving 灌頂 |
| 和善 (gentle) | 觜 角 房 奎 | learning arts, mantras, 灌頂, seeking marriage, lending, audiences, capping, setting out, medicine |
| 悪害 (harmful) | 參 柳 心 尾 | sieges, camps, levies, raids, battle |
| 急速 (swift) | 鬼 軫 胃 婁 | the road, setting out, school, medicine, the practice hall, 灌頂 |
| 猛悪 (fierce) | 星 張 箕 室 | hunting, sacrifice to heaven, prayers, military power |
| 輕躁 (light) | 井 亢 女 虛 危 | learning to ride, sowing, medicine |
| 剛柔 (mixed) | 昴 氐 | household goods, funerals, kindling fire, moving in, covenants |

**What the app needs.** These are the 宿曜経's classes, not the lists the
app shows (Todan's, after the modern almanac): 參 柳 心 尾 are harmful
here (the app: 心 good for shrine rites, 尾 for medicine and weddings),
氐 good for funerals, 室 fierce (the app: 室 good for weddings). The
writer himself holds the 宿曜経's days in low esteem (below, *Ranking*),
so the old text gives no reading of the 二十八宿 to put first; the
app's lists are the later almanac's. Its 28 count 牛, which the 27 of the
宿曜経 lack, as a class of its own (on K4's 27/28 question: the 1414 text
speaks of twenty-eight, with 牛 apart). Of the 七曜 (§60) the app shows
nothing on this page. **Built 2026-12-02** (the owner: "the 暦林問答集's
classes"): each lodge's reading names its class and its good list is the
class's works; the later almanac's lists are gone.

### The three bad days, and ranking (§61–§64, GR img. 54–56; MS img. 46)

**§61 滅門大過狼籍 (GR img. 54–55; MS img. 46, the same words).**

> 或問滅門大禍狼藉者何也　答曰宿曜經云一月之内三箇之凶日一切不可舉行慎而能慎若犯滅門日者家門亡若犯大禍日口舌發不休息若犯狼藉日所作不宜万事散失凶也

"The 宿曜經 says: three bad days in each month; nothing at all is to be
undertaken; be as careful as can be. Who offends the 滅門 day, his house
perishes; the 大禍 day, quarrels break out without rest; the 狼藉 day,
nothing done is fitting and everything scatters and is lost."

**§64 金剛峯, with the writer's judgement (GR img. 55–56; MS img. 46).**

> 或問金剛峯者何也　答曰宿曜經云宜作一切降伏法此名金剛峯日誦真言作護摩猛利事吉今按二十八宿七曜滅門大禍狼藉甘露金剛峰吉凶皆一經之説也是弃於四時生殺之理不取五行日辰之妙也於是玄女云不知五行之相尅日辰之吉凶者如盲馳於曠野云云所詮滅門大禍狼藉羅刹等四箇日灌頂受戒習經出家修道入寺供佛立寺受真言護摩此三寶類皆以可忌之餘無咎又甘露金剛峰等兩箇日雖有吉文不并支干之吉者勿用之

"… By my judgement: the good and bad of the 二十八宿 and 七曜, of 滅門,
大禍, 狼藉, 甘露 and 金剛峯, are all the teaching of one sutra. It casts
away the principle of the four seasons' birth and killing and does not
take the subtlety of the five agents' days. So 玄女 says: who does not
know how the five agents overcome one another, and the good and bad of
days, is like a blind man galloping across a wilderness. In sum: on
the four days 滅門, 大禍, 狼藉 and 羅刹, 灌頂, taking the precepts,
studying sutras, leaving home, the path, entering a temple, offerings
to the Buddha, founding a temple, receiving mantras and the 護摩 — all
matters of the Three Jewels — are to be avoided; **for the rest there is
no blame**. And the two days 甘露 and 金剛峯, though written as good, are
not to be used unless stem and branch are lucky as well."

**Against the 簠簋内伝's table** (*The personal reading of 三箇の悪日*
above):

- The 暦林問答集 gives **no table**: no branches, no solar months, and no
  birth year. It knows the three days only as the 宿曜經's "three bad
  days in each month", with the harm each brings.
- Its writer limits them to Buddhist matters and calls them harmless for
  everything else. The 簠簋内伝 (1632, [18--] and 1919 printings) says they are
  used for nothing («萬事不用») and, from the [18--] printing, binds each column to a
  birth year.
- So the 1414 text cannot confirm the personal reading; it is a third
  view of the same days: a monthly sutra rule, of weight only for the
  Three Jewels. D8 (the owner, 2026-10-30): the 簠簋内伝's table and its
  "everything to avoid" stay; the 1414 days are not shown.

**Ranking (question 6).** The work has no rule of precedence between the
almanac's annotations of the kind asked for (which band overrides
which). It has two weighing statements:

1. §64: the 宿曜經's days (the 二十八宿 and 七曜, 滅門・大禍・狼藉, 羅刹,
   甘露, 金剛峯) stand below the reckoning by stems, branches and the five
   agents: their bad days bind only Buddhist matters, and their good
   days count only where stem and branch are good too.
2. §51: 歳下食 is a light bad day, set aside where stem and branch are
   lucky together.

And one of weight without precedence: the 十二直 "especially great in
good and bad fortune" (§22). The expert's "no such rule existed" holds
for the almanac's bands; the 1414 writer does subordinate one school,
the 宿曜道's, to the 陰陽道's five-agent reckoning.

### For K6-R

The 暦林問答集's passages on the 節気, not read here (K6-R's):

- §17 二十四氣七十二候, the twenty-four terms with their months, stems
  and branches and the seventy-two pentads: GR img. 18–27 (from img. 18
  left to img. 27); MS img. 17–25.
- §24 月建, the month named by the Dipper's handle, the 寅 month first
  (the 節月's basis): GR img. 34–35 (quoted above under the 十二直).
- §25 土用 and §27 社日 (above), §28 三伏 (GR img. 40–41, the 庚 days after
  夏至 and 立秋), §42 往亡 (above: its days counted from the twelve 節).

### For K6-R's questions

Read on the manuscript (MS, pid 2533201) for the doubtful places K6-R
found in GR:

1. 小寒 «配于亥» (GR img. 26): MS img. 24, left page, reads
   «小寒十二月節配于癸», and its gloss «故癸主十一月以配於水»: **癸** in both
   places. (MS writes 十一月 in the gloss, as read; whether that is
   the copyist's slip was not settled.)
2. 秋分's «故酉主地分» (GR img. 24): MS img. 22, left page,
   «故酉主秋分以配于金»: **秋分**. MS also has «雷潜入地下伏» where GR has
   «地中伏».
3. «又小暑者極熱之物也» (GR img. 22): MS img. 20, left page,
   «又小暑者極熱之初也»: **初**, "the beginning of the great heat".
4. «又大大暑月半極熱之中為大» (GR img. 23): MS img. 21, right page,
   «又大暑者月半極熱之中為大»: **one 大**, and 者 after 暑.
5. The glyph like 刀 in the 土用 passage (GR img. 38): MS img. 32, left
   page, writes the same glyph, «春木用事刀十八日甲十八日»; and MS img. 36
   writes it again where the sense must be 寅, in 天赦 «春戊刀» (戊寅) and
   母倉 «刀卯» (寅卯). So it is this tradition's short form of **寅**, not a
   slip of the print.
6. «秋金用時無禁金石» / «冬水用時無澤池堰» (GR img. 39): MS img. 33, right
   page, «秋金用時无焚金石», «冬水用時无決池堰»: **焚** (do not burn metal
   and stone) and **決** (do not breach ponds and weirs).

### Open

- Question: the expert (2026-10-14) said 歳徳神 is reckoned otherwise
  today than in the fourteenth century. In the 暦林問答集 (1414) the 歳徳's
  direction by the year's stem is the modern one, 戊・癸 going to the
  centre, which a note places at 丙. Which difference did she mean: the
  centre for 戊・癸, the year's beginning, the goddess 歳徳神 herself, or
  the customs of the 恵方?
- Question: the 暦林問答集 gives the three bad days (滅門・大禍・狼藉) as
  the 宿曜經's monthly days, with no table and no birth year, and its
  writer limits them to Buddhist matters. Is the 簠簋内伝's table by
  solar month and birth year the 宿曜道's own reckoning, or the 簠簋内伝's?
  And is a reading that says "bad for everything" or one that says "bad
  for the Three Jewels' matters" the one an onmyōdō practitioner would
  follow?
- Question: §59's twenty-eight mansions are the 宿曜經's seven classes,
  with 牛 apart. Did the 具注暦 of the 15th century print the 二十八宿 with
  these classes, and from where do the modern almanac's lists (the
  app's) come?
  *Answered for the mansions themselves, 2026-10-19:* not the 二十八宿. By
  NAOJ's 暦Wiki (*K4: three claims settled*, question 4, below) the
  almanac's 宿 before the 貞享暦 (1685) were the 宿曜經's 二十七宿, without 牛,
  from a fixed first day each month; the 二十八宿 as an 暦注, assigned
  continuously as the app does (`Rekichu.kt`), begin with the 貞享暦. So a
  15th-century 具注暦 counted the 27, which §59's classes, 牛 apart, fit;
  whether it printed the classes beside them is not said.
- Question: 往亡 (§42) counts "the 7th day from 立春" and so on: is the
  節's own day the first day (the app's count) or day zero?
  *Answered 2026-10-19: the first day, as the app counts.* A present-day
  list of 2026's 往亡日 (kongetsu-koyomi.net, 「2026年｜令和8年「往亡日」一覧」,
  read in the browser) gives 2/3, 2/10, 3/18, 4/25, 5/12, 6/21, 7/30, 8/15,
  9/24, 11/3, 11/16 and 12/26: with that year's 節 (小寒 1/5, 立春 2/4, 啓蟄
  3/5, 清明 4/5, 立夏 5/5, 芒種 6/6, 小暑 7/7, 立秋 8/7, 白露 9/7, 寒露 10/8,
  立冬 11/7, 大雪 12/7) every one is the 30th, 7th, 14th, 21st, 8th, 16th,
  24th, 9th, 18th, 27th, 10th and 20th day with the 節's own day as the 1st,
  `Rekichu.kt`'s `OMO_DAY`. The NDL's 日本の暦 (chapter 3, 下段) and other
  explanations give only "the 7th day from 立春" without the count.
- Question: §43 says that on 日遊's days in the house one must not sweep
  it; the modern readings say to keep the house clean. Which do the
  present-day almanacs print?
  *Narrowed 2026-10-19:* present-day readings turn the old rule round.
  マイナビニュース's 天一天上 article (2024-03-05, read in the browser)
  says 日遊神 dislikes impurity, so one should not let the house get dirty,
  and that a thorough cleaning in these days, the kitchen, bath and toilet
  above all, even brings luck; All About's articles say the same. The
  printed almanacs' own wording (神宮館, 高島暦) was not seen.
- Question: in §53 the shapes of 天一 at 辛未 and 壬午 («人頭半身»,
  «人頭竜身» as read) are unclear on GR; what are they?
  *Narrowed 2026-10-19:* the second copy of the same 群書類従 blocks
  (pid 2559255, img. 104, left page, read at full size) carves both
  clearly as «人頭半身» and «人頭竜身», so GR's doubt is the impression's.
  The manuscript (MS, img. 41, left page) writes the south-west shape
  «人頭羊身», a sheep's body, the vertical running through three
  horizontals; the blocks' «半» is most likely 羊 with a stroke lost. MS's
  north-west shape is a beast's character in a running hand, not «竜»
  (豺 or 豕, not read with certainty). So the printed text and the
  manuscript part at the north-west; which the 陰陽書 had is not settled.
- Question: «土羨老» in §25 (GR and MS alike) and «丁歳之数» in §42: what is
  meant?
  *Answered 2026-10-19: both are misreadings of a worn impression.* The
  second copy of the same blocks (pid 2559255, img. 94, right page, read
  at full size) carves «秋土用者土衰老故無威» plainly, 亠 over 衣, not 羨's 羊
  over 次: "in the autumn's 土用 earth is declining and old, so it has no
  authority". The five phases of a season in 淮南子 墬形訓 are 壯・老・生・
  囚・死, autumn's «金壯土老水生火囚木死» (卷四, Project Gutenberg ebook 24059,
  checked 2026-10-19): the phase that bore the ruling one is "old".
  In §42 the manuscript (MS img. 38, left page, the last two columns)
  writes «四時合二百有四日也是一歳之數不足故失陰陽之數仍云窮日»: the 往亡
  days of the four seasons make 204, which falls short of one year's
  number, so they lose the number of yin and yang and are called 窮日.
  GR's «丁» is «一» with a stray hook.

### Searched and not found

- A section on the 六曜, the day's 九星, 大明日, 節徳日, 鬼宿日, 受死日, 十死日,
  天火日, 地火日, 一粒万倍日, 不成就日, 三隣亡, 十方暮, 八専, 犯土 or the 縁日's
  festivals: none in either table of contents (GR img. 3–4, 36–37), and
  none of these words was met in the sections read for this reading
  (§6–§7, §22, §24, §25, §27, §32–§36, §40–§43, §51, §53, §58–§59,
  §61–§64, the preface and afterword). The other sections (§1–§5, §8–§21,
  §23, §26, §28–§31, §37–§39, §44–§50, §52, §54–§57, §60) were looked at,
  not read word by word.
- A table of the three bad days, or any tie of them to the birth year:
  none in §61 or §64 (GR img. 54–56, MS img. 46).
- The separate 文化8 (1811) woodblock printing on the internet: not
  digitized by the NDL (record 000007481577, no pid); 国書データベース,
  CiNii and other libraries' copies not searched.
- A full-text API for the NDL scans: the NDL Lab's fulltext API answers
  "This PID is not allowed" for pid 14488380 (2026-10-15); the
  Digital Collections' own full-text search was used only to list the
  copies.

## K6-R: the twenty-four solar terms (ROADMAP K6)

A reading for each of the 二十四節気 the page's term row will open: what
the term marks, whether it is a 節 or a 中, its solar longitude, the 節月
it opens and what hangs on that (the 三箇の悪日, 土用 before each 立,
彼岸 and 社日 at the equinoxes), from the NAOJ's 暦Wiki and koyomi8 for
the astronomy and from the old texts for the readings; no 七十二候 (the
owner, 2026-10-10). The facts in our own words, the Japanese quoted where
a fact rests on its wording.

**Read 2026-10-15.** What was read, and where:

| Siglum | Work | Edition | Access |
| --- | --- | --- | --- |
| **NAOJ-24** | 国立天文台 暦計算室, こよみ用語解説「二十四節気」 | web page, read in the browser 2026-10-15 | https://eco.mtk.nao.ac.jp/koyomi/faq/24sekki.html (the table of the 24 with month, longitude and a one-line gloss; the 雑節 table) |
| **NAOJ-W** | 国立天文台 暦計算室, 暦Wiki: 「季節/二十四節気とは？」, 「節月」, 「季節/二十四節気の定め方」, 「二十四節気/歴史」, 「季節/雑節とは？」 | web pages, read in the browser 2026-10-15 | https://eco.mtk.nao.ac.jp/koyomi/wiki/B5A8C0E12FC6F3BDBDBBCDC0E1B5A4A4C8A4CFA1A9.html, …/C0E1B7EE.html, …/B5A8C0E12FC6F3BDBDBBCDC0E1B5A4A4CEC4EAA4E1CAFD.html, …/C6F3BDBDBBCDC0E1B5A42FCEF2BBCB.html, …/B5A8C0E12FBBA8C0E1A4C8A4CFA1A9.html |
| **K8** | こよみのページ (koyomi8.com), 「二十四節気・解説」 | web page, read in the browser 2026-10-15 | https://koyomi8.com/24doc.html (each term with month, longitude, "頃" date, the 暦便覧 line and a modern note; the articles under 解説記事 on the same page) |
| **KB** | 『こよみ便覧』, 太玄斎 校訂 (the catalogue's creator line) | 江戸, 蔦屋重三郎[ほか1名], 天明7 [1787]; NDL 特1-2401, public domain (PDM) | NDL Digital Collections pid 2536637, 15 images; the 24 terms on image 7 (both pages), the 雑節 on images 9 and 10; https://dl.ndl.go.jp/pid/2536637/1/7 |
| **RM** | 『暦林問答集』 2巻, 賀茂在方 (preface signed «正儀大夫司暦博士賀茂在方書», dated «應永甲午孟春日», 應永21 = 1414; image 3) | 『群書類從』 卷506, 雜部62, printed [18--]; NDL 特2-131, public domain (PDM) | NDL Digital Collections pid 14488380, 58 images; 釋二十四氣七十二候第十七 on images 18–27, 釋月建第二十四 on image 34, 釋土用事第二十五 on images 38–39, 釋社第二十七 on image 40; contents 上 on images 3–4, 下 on images 36–37. A manuscript copy, pid 2533201 (写, 53 images), was not read |

K3-R (the 暦林問答集 for the annotations) had nothing on its branch when
this was read, so RM's 節気 passages were found here, in its contents,
and read on the scan. The app's own rules are cited from
`core/.../kyureki/` (`Kyureki.kt`, `Rekichu.kt`) as they stood at
0baf42d, and the dates below were computed with the app's engine
(`Kyureki.termsIn`, JST) for 2000–2099, the NAOJ's own dates being the
engine's test vectors.

### What every term shares

- **What a term is.** A mark of the season fixed by the Sun's apparent
  ecliptic longitude: each term is the moment the Sun reaches a multiple
  of 15°, 春分 at 0°, 秋分 at 180° (NAOJ-24). The name stands both for that
  moment, and its day, and for the fifteen-odd days that follow it up to
  the next term (NAOJ-W 二十四節気とは？; K8, *二十四節気の期間*). The year
  is split into four seasons of six terms, 節 and 中 alternating
  (NAOJ-24). Not lunar: the expert's marginal "solar or lunar nodes?"
  (above) is answered by every source.
- **節 and 中.** Counting from 立春, the odd terms (立春, 啓蟄, 清明 …,
  among them the four 立) are the 節 or 節気; the even ones (雨水, 春分 …,
  among them the solstices and equinoxes) the 中 or 中気. The 節 serve the
  solar months (節月), the 中 the intercalation (NAOJ-W 二十四節気とは？).
  Each is named by its month: 立春 is 正月節, 雨水 正月中, and so on to 大寒,
  十二月中 (NAOJ-24; RM writes the same, «立春正月節», image 18).
- **The 中 names the lunar month.** A lunar month takes the number of the
  中 it holds: the month holding 二月中 (春分) is the 2nd month (K8,
  *二十四節気と旧暦の関係*; SPEC §7.1). The 2033 problem turns on this
  (above, *The 2033 leap month*).
- **The 節 opens the solar month.** A 節月 runs from the day holding a 節
  to the day before the next: 立春 opens 正月, 啓蟄 二月, and so on; the
  day of entry is 節入り; a 節月 has 29 to 32 days under 定気 and never a
  leap month (NAOJ-W 節月). Many 暦注 are counted by the 節月 (節切り)
  rather than by the lunar month (月切り) (NAOJ-W 節月). RM gives the
  month's branch the same root: the Dipper's handle «隨二十四氣運轉、而指柄
  於十二辰», turning with the twenty-four 氣 it points to the twelve
  branches, and the month it points to 寅 is the first (image 34, left
  page, «釋月建第二十四»).
- **How they are reckoned.** By angle (定気法: the Sun's apparent
  longitude in steps of 15°) since the 天保暦, the reckoning of the
  modern 旧暦 and of the government's 暦要項; before it, to the 寛政暦,
  by time (平気法 or 恒気法: the year cut into 24 equal parts, about
  15.22 days each). Under 定気 a term lasts 14 to 16 days, shorter near
  perihelion in early January; the two reckonings part by about two days
  at the equinoxes (NAOJ-W 二十四節気の定め方; K8, *二十四節気の求め方*).
  KB (1787, under 平気) closes its list: five days to a 候, three 候,
  fifteen days, to one 氣 (image 7, left page, last column, below).
- **Names.** The names and order go back to the 淮南子 and are fixed
  from the 後漢四分暦; Japan and China differ only in the 2nd month's 節,
  啓蟄 in Japan and 驚蟄 in China, 啓 having been avoided as the
  Han emperor 景帝's personal name. Japan's 具注暦 of the 宣明暦 era wrote
  驚蟄 too; the 貞享暦 has 啓蟄, and the 仮名暦 prints the names from the
  享保14 (1729) almanac on, before which it wrote only "○月せつ" and
  "○月中" (NAOJ-W 二十四節気/歴史). RM (1414) writes 驚蟄 (image 19).
- **The four 立 and the two 至 and 分.** 立春, 立夏, 立秋, 立冬 (四立) each
  open a season, midway between a solstice and an equinox; 冬至, 夏至,
  春分, 秋分 are the 二至二分; the eight together are the 八節 (NAOJ-W
  二十四節気とは？; K8, *二至二分・四立・八節*). The almanac's seasons begin
  at the 立, so 立春 and 立秋 fall just after the cold and heat of 小寒・大寒
  and 小暑・大暑; the names come from northern China and need not fit
  Japan's climate (NAOJ-W 二十四節気とは？).
- **The directions (RM).** RM ties each term to one of the twenty-four
  directions («配于艮», «配于寅» …): the four 立 to the corner trigrams
  艮 (立春, north-east), 巽 (立夏), 坤 (立秋), 乾 (立冬); the four 至・分
  and the other 中 to the twelve branches (雨水 寅, 春分 卯, 穀雨 辰 … 大寒
  丑); the other 節 to the stems (啓蟄 甲, 清明 乙, 芒種 丙, 小暑 丁, 白露
  庚, 寒露 辛, 大雪 壬, 小寒 癸), and most to an element («以配於土» …).
  Its glosses of the stems and branches it takes from 鄭玄 and the 三礼義宗,
  of the 候 from the 月令正義; its own closing words say so and ask a
  later reader to correct its errors (image 27, left page, below).

### What the app hangs on the terms (code at 0baf42d)

- **Every 節** starts a 節月 (`Rekichu.setsuOf`): the 十二直 restart (建
  on the day whose branch is the month's; on the 節入り day the
  previous day's station repeats, `chokuOf`), the month star (月の九星)
  changes (`monthStar`), and every 節切り 選日 and 下段 day takes the new
  month's row: 天赦日 (by the 節月's season), 一粒万倍日, 母倉日, 月徳日,
  受死日, 十死日, 帰忌日, 血忌日, 天火日, 地火日, 三隣亡, 復日, and 往亡日,
  which falls on a fixed day counted from the 節入り (the 7th of 寅月,
  14th of 卯月, 21st of 辰月, 8th of 巳月, 16th of 午月, 24th of 未月, 9th
  of 申月, 18th of 酉月, 27th of 戌月, 10th of 亥月, 20th of 子月, 30th of
  丑月: `OMO_DAY`). The personal 三箇の悪日 fall only in the 節月 whose
  branch is the birth year's (above, *The personal reading of 三箇の悪日*;
  `personalDays`).
- **立春** also starts the year for every year-keyed annotation: the
  year's 干支, the year star, the 恵方, 歳下食, and the birth year of the
  personal days (`setsuYearOf`; SPEC §7.5).
- **The 中** set the lunar month's number and so the 不成就日 (by lunar
  month and day) and the festivals (SPEC §7.1, §7.3).
- **The solstices** turn the day star: 陽遁 from the 甲子 nearest 冬至, 陰遁
  from the 甲子 nearest 夏至 (`dayStar`).
- **The 雑節** (`Rekichu.zassetsu`, all from NAOJ-W 雑節とは？): 節分 the
  day before 立春; 八十八夜, 二百十日 and 二百二十日 the 88th, 210th and
  220th day counting 立春 as the first; 彼岸 the equinox and three days
  either side; 社日 the 戊 day nearest each equinox; 入梅 at 80°, 半夏生
  at 100°; 土用 from 297°, 27°, 117° and 207° to the day before 立春,
  立夏, 立秋 and 立冬.

### The old texts' passages

#### こよみ便覧 (KB), image 7: «年中廿四氣»

Read on the scan, image 7 (right page: the heading and 立春 to 清明; left
page: 穀雨 to 大寒 and the closing line), crops at full size. The text is
a woodblock in running hand with kana: the term and its month in large
kanji, the gloss in cursive kana with small furigana (not given here).
The kana are written below in modern form, as K8 transcribes the same
1787 print (K8, *暦便覧について*: «天明七年（1787）に出版», readable at the
NDL); each line was set against the scan, and where the scan does not
bear K8's reading out, or was not resolved, a bracket says so.

Heading (right page): «年中廿四氣 十二節 十二中 晝夜の刻數ハ暦面にて見べし»,
"the twenty-four 氣 of the year, twelve 節 and twelve 中; the hours of
day and night are to be seen on the almanac's face".

| Term | As printed (month) | The gloss, read on the scan | English |
| --- | --- | --- | --- |
| 立春 | 正月節 | はるの氣たつをもつてなり | spring's 氣 rises |
| 雨水 | 正月中 | 陽氣地上にはつし、雪氷とけて雨水となればなり | the yang 氣 comes out above ground; snow and ice melt and become rain-water |
| 啓蟄 | 二月節 | 陽氣地中にうごき、ちゞまる虫、あなをひらき出ればなり | the yang 氣 stirs in the earth; the curled-up insects open their holes and come out |
| 春分 | 二月中 | 日天の中を行て、晝夜とうぶんの時なり | the Sun goes through the middle of the sky: day and night are equal |
| 清明 | 三月節 | 万物発して清浄明潔なれば、此芽は何の草としるゝなり | all things come forth pure and bright, so that each bud shows which plant it is |
| 穀雨 | 三月中 | 春雨ふりて百穀を生化すればなり | spring rain falls and the hundred grains are brought to life |
| 立夏 | 四月節 | なつのたつがゆへなり | summer rises |
| 小満 | 四月中 | 万物盈満すれば草木枝葉しげる (盈満 with the furigana えいまん; 満 in a cursive form) | all things fill out, and plants grow thick in branch and leaf |
| 芒種 | 五月節 | 芒ある穀るい稼種する時なり (K8: 穀類) | the time to sow the awned grains |
| 夏至 | 五月中 | 陽熱至極し、又日の長きのいたりなるをもつてなり | the yang heat reaches its peak, and the day is at its longest |
| 小暑 | 六月節 | 大暑来れるまへなれ[…] (the ending not resolved; K8: 大暑来れる前なれば也) | it comes before the great heat |
| 大暑 | 六月中 | 暑氣いたりつまり[…]時節なれ[…] (the middle and ending not resolved; the print shows 時節, which K8's 暑気いたりつまりたるゆえんなれば也 lacks) | the heat comes to its extreme |
| 立秋 | 七月節 | はじめて秋の氣立つがゆへなれ[ば]なり | autumn's 氣 rises for the first time |
| 処暑 | 七月中 | 陽氣とゞまりて、はじめて退きやまんとすればなり | the yang 氣 stops and begins to withdraw |
| 白露 | 八月節 | 陰氣やうやく重りて、露こゞりて白色となればなり | the yin 氣 gathers; dew congeals and turns white |
| 秋分 | 八月中 | 陰陽の中分なれ[ば]なり (K8: 中分となれば也; no と seen) | yin and yang are halved |
| 寒露 | 九月節 | 陰寒の氣に合つて、露むすびこらんとすればなり | meeting the cold yin 氣, dew forms and is about to freeze |
| 霜降 | 九月中 | つゆが陰氣にむすばれて、霜となりてふるゆへなり | dew, bound by the yin 氣, becomes frost and falls |
| 立冬 | 十月節 | 冬の氣立そめて、いよいよ冷ゆれ[ば]なり | winter's 氣 begins to rise and it grows ever colder |
| 小雪 | 十月中 | ひゆるがゆへに、雨も雪となりてくだるがゆへなり | it is cold, so rain too falls as snow |
| 大雪 | 十一月節 | 雪いよいよふりかさねる折からなれ[ば]なり | snow now falls on snow |
| 冬至 | 十一月中 | 日南のかぎりを行て、日みじかきのいたりなれ[ば]なり | the Sun goes at its southern limit, and the day is at its shortest |
| 小寒 | 十二月節 | 冬至より一陽起るがゆへに、陰氣にさからふゆへ益冷る也 | since one yang rose at the winter solstice and goes against the yin 氣, it grows colder still |
| 大寒 | 十二月中 | ひゆることのいたりてはなはだしきときなればなり | the cold is at its extreme |

Closing line (left page, last column): «又[五]日を一候とし、三候十五日を以
一氣といふなり», "five days make one 候; three 候, fifteen days, make
one 氣" (the first numeral is written small and in a cursive form; 五 by
the sense).

#### 暦林問答集 (RM), 釋二十四氣七十二候第十七, images 18–27

**Built 2026-12-02** (ROADMAP D8, the owner: the 暦林問答集 first, with direction): the terms' readings take RM's gloss of the name where it gives one (all but 処暑, 寒露 and 霜降, which keep KB's) and a *Direction* row with RM's sign and element; 小寒's row reads 癸, which its own gloss names, where the print has «配于亥».

The section runs term by term: the term with its month and direction,
then its three 候, each with a gloss; the gloss of the term itself (why
the name, why the direction) sits between them, mostly after the first
候, introduced by «又». Only the terms' own sentences are given here, and
the 候 only where a 雑節 the app shows is one of them (半夏生) or where a
候's gloss explains a term's name (白露); the 候 are not used (no
七十二候, the owner, 2026-10-10). Read on the scan at full size, kanbun
as printed with our punctuation.

- **立春** (image 18, left page, to image 19, right page): «立春正月節、
  配于艮。東風解氷。…又立春陽氣已發、雖在上陰氣猶厚在下、而陽氣尚微。故艮主
  立春、在東北之維、以配於土也。» "立春, the 節 of the 1st month, is
  set at 艮. … The yang 氣 has come out at 立春, but though it is above,
  the yin 氣 is still thick below and the yang still weak; so 艮, in the
  north-east corner, governs 立春, and it is set with earth."
- **雨水** (image 19, right page): «雨水正月中、配于寅。獺祭魚。…又雨水
  者、雪散為雨水也。又寅木、故主正月中也。» "雨水, the 中 of the 1st
  month, at 寅. … 雨水: snow breaks up and becomes rain-water. 寅 is
  wood, so it governs the 1st month's 中."
- **驚蟄** (啓蟄; image 19, right page, to left page): «驚蟄二月節、配
  于甲。桃始華。…又驚蟄者、伏蟄之虫大驚而走出也。甲者万物咸解孚甲自出。故
  主二月節、以配於木也。» "驚蟄, the 2nd month's 節, at 甲. … 驚蟄: the
  insects lying hidden are startled and run out. 甲: all things split
  their husks and come out; so it governs the 2nd month's 節, set with
  wood."
- **春分** (image 19, left page): «春分二月中、配于卯。玄鳥至。…又春分
  是為陰陽之交會、而此節之大者。故卯主正東、以配於二月中。» "春分, the
  2nd month's 中, at 卯. … 春分 is the meeting of yin and yang, the great
  one of this season; so 卯, due east, is set with the 2nd month's 中."
  Its 候 «玄鳥至» adds that the swallow's coming was the time to worship
  the god of matchmaking and pray for children («此鳥至之時祀媒神而祈子孫
  也»).
- **清明** (image 20, right page): «清明三月節、配于乙。桐始華。…又清明
  者、謂生物天氣清浄明潔、万物盛大而可觀、故云清明。又乙軋也、万物奮軋而出
  也。故乙主三月節、以配于木也。» "清明, the 3rd month's 節, at 乙. …
  清明: the 氣 of heaven over living things is pure and bright, and all
  things are grown and fair to see; hence the name. 乙 is 軋, to push
  through: all things force their way out. So 乙 governs the 3rd month's
  節, set with wood."
- **穀雨** (image 20, left page): «穀雨三月中、配于辰。萍始生。…穀雨者、
  是時日在昴宿、昴西方之宿金也。金生水之、故甘雨降、生万物、故云穀雨。三礼
  義宗云、辰物盡震動而長、故主三月中、以配于土。» "穀雨, the 3rd month's
  中, at 辰. … 穀雨: at this time the Sun is in the lodge 昴, a western
  lodge, metal; metal gives birth to water, so sweet rain falls and
  brings all things to life; hence the name. The 三礼義宗: at 辰 all
  things shake and grow, so it governs the 3rd month's 中, set with
  earth."
- **立夏** (image 20, left page, to image 21, right page): «立夏四月節、
  配于巽。螻蟈鳴。…是時陽氣已盛在上、陰氣微弱在下、宜顯。故巽主立夏、在東南
  維、以配于木。» "立夏, the 4th month's 節, at 巽. … Now the yang 氣 is
  strong above and the yin weak below: it is time to show forth. So 巽,
  the south-east corner, governs 立夏, set with wood."
- **小満** (image 21, right page): «小滿四月中、配于巳。苦菜秀。此時候物
  咸秀生也。又小得盈滿、故云小滿。三礼義宗曰、巳起也、物至此時皆畢起、故巳
  主四月、以配于火也。» "小満, the 4th month's 中, at 巳. … At this
  time things all flower. They are filled a little, hence 小満. The 三礼
  義宗: 巳 is to rise; by now all things have risen, so 巳 governs the
  4th month, set with fire."
- **芒種** (image 21, left page): «芒種五月節、配于丙。螳蜋生。…丙者炳
  也。物之生長各執其柄、万物強大而炳然著見也。故丙主五月節、以配於火。又芒
  種者、有芒之穀可稼種者也。» "芒種, the 5th month's 節, at 丙. … 丙 is
  炳, bright: all things grow strong and stand out clearly. So 丙 governs
  the 5th month's 節, set with fire. 芒種: the awned grains may be
  sown."
- **夏至** (image 22, right page): «夏至五月中、配于午。鹿角解。…此時候應
  陰解角也。大陽始屈、陰氣始升、陰陽相向之候也。…此時陰氣動於黄泉之下。又
  午盛陽之位、而居南方、故主夏至、以配于火。» "夏至, the 5th month's 中,
  at 午. … The deer sheds its antlers in answer to the yin: the great
  yang begins to bend and the yin 氣 to rise; yin and yang face each
  other. … The yin 氣 stirs below the Yellow Springs. 午 is the seat of
  full yang and lies south, so it governs 夏至, set with fire." Its
  third 候, «次半夏生。此時候無文。蓋半夏是藥草也» (image 22, left page),
  "next, the 半夏 grows; no text for this 候; the 半夏 is a medicinal
  herb", is the 半夏生 the app shows as a 雑節.
- **小暑** (image 22, left page): «小暑六月節、配于丁。温風始至。此亦無
  文。今按、南方名暑門、生景風、盛熱之時也、故温風至矣。又小暑者、極熱之物
  也。鄭玄云、丁亭也、物生長時應而止也。故丁主小暑、以配于火。» "小暑, the
  6th month's 節, at 丁. … The south is called the gate of heat; it
  sends the 景 wind; it is the time of great heat, so the warm wind
  comes. 小暑 is 'the thing of extreme heat' (so printed: «極熱之物也»).
  鄭玄: 丁 is 亭, to halt: growing things halt at their season. So 丁
  governs 小暑, set with fire."
- **大暑** (image 22, left page, to image 23, right page): «大暑六月中、
  配于未。腐草化為螢。…又大、大暑月半極熱之中為大。又未、未者味也、物向成皆
  有氣味。故未主六月中、以配于土。» (printed «又大大暑…», the second 大
  read as the start of the next phrase) "大暑, the 6th month's 中, at 未.
  … 'Great': in the month of heat, its middle, the height of the heat,
  is the great one. 未 is 味, taste: things nearing ripeness all have
  their flavour. So 未 governs the 6th month's 中, set with earth."
- **立秋** (image 23, right page, to left page): «立秋七月節、配于坤。
  涼風至。此時候無文。今按之、涼風者秋風也、陰氣淒涼、收成万物。鄭玄云、坤
  純陰之象、能養万物、莫過於地。陰動于午、至未始著。故坤主立秋、在西南之維、
  以配于土。次白露者、陰氣漸重、露濃色白之謂。» "立秋, the 7th month's 節,
  at 坤. The cool wind comes: … the cool wind is the autumn wind; the
  yin 氣 is chill and gathers in all things. 鄭玄: 坤 is the image of pure
  yin; nothing nourishes all things more than the earth. The yin stirs
  at 午 and shows at 未. So 坤, the south-west corner, governs 立秋, set
  with earth. Next, the white dew: the yin 氣 grows heavy, the dew thick
  and white." (The last sentence is the 候 白露降, and glosses the name of
  the next term.)
- **処暑** (image 23, left page): «處暑七月中、配于申。鷹乃祭鳥。…» "処暑,
  the 7th month's 中, at 申." Its 候 follow; no gloss of the name or of
  申.
- **白露** (image 24, right page): «白露八月節、配于庚。鴻雁来。…鄭玄云、
  庚更也、万物代改。故庚主八月節、在西方、以配於金也。» "白露, the 8th
  month's 節, at 庚. … 鄭玄: 庚 is 更, change: all things take their
  turn. So 庚 governs the 8th month's 節, in the west, set with metal."
- **秋分** (image 24, right page, to left page): «秋分八月中、配于酉。雷
  乃收聲。雷是陽氣、主於動、今地中潛伏焉。今按之、雷生於震、震木也。中秋金王
  之時也、木畏金、故雷潛入地中伏乎。三礼義宗云、酉老也、万物老極成熟。故酉
  主地分、以配于金。» (so printed: «地分») "秋分, the 8th month's 中, at
  酉. Thunder withdraws its voice: thunder is yang and moves; now it
  lies hidden in the earth. Thunder is born of 震, which is wood; mid-
  autumn is when metal reigns, and wood fears metal, so thunder hides in
  the earth. The 三礼義宗: 酉 is old: all things are old and fully ripe.
  So 酉 governs [the 秋分?], set with metal."
- **寒露** (image 24, left page, to image 25, right page): «寒露九月節、
  配于辛。鴻雁来賓。…鄭玄云、辛新也、万物皆秀實新成。故辛主九月節、以配於
  金。» "寒露, the 9th month's 節, at 辛. … 鄭玄: 辛 is 新, new: all
  things flower, fruit and are newly made. So 辛 governs the 9th month's
  節, set with metal." No gloss of the name.
- **霜降** (image 25, right page): «霜降九月中、配于戌。豺乃祭獸。…三礼義
  宗云、戌滅也、殺也、此時物衰滅。故戌主九月中、以配於土。» "霜降, the
  9th month's 中, at 戌. … The 三礼義宗: 戌 is to perish, to kill: now
  things wane and perish. So 戌 governs the 9th month's 中, set with
  earth." No gloss of the name.
- **立冬** (image 25, right page, to left page): «立冬十月節、配于乾。水
  始氷。此時候無文。按之、陽氣漸沈、陰氣已乗乎。鄭玄云、乾純陽之象、生物之
  首也、陽氣之本也、故先子之位、以堅剛也。故乾主立冬、在西北之維、以配于
  金。» "立冬, the 10th month's 節, at 乾. Water begins to freeze: … the
  yang 氣 sinks and the yin already rides over it. 鄭玄: 乾 is the image
  of pure yang, the head of living things, the root of the yang 氣; it
  stands before 子 and is firm. So 乾, the north-west corner, governs
  立冬, set with metal."
- **小雪** (image 25, left page): «小雪十月中、配于亥。虹藏不見。…小雪者、
  霜露凝結而為雪、十月猶小、故云小雪。三礼義宗云、亥閡也、言陰氣劾殺万物。故
  亥主十月中、以配於水也。» "小雪, the 10th month's 中, at 亥. … 小雪:
  frost and dew congeal into snow; in the 10th month it is still little,
  hence 'small snow'. The 三礼義宗: 亥 is to bar: the yin 氣 bears down
  on all things. So 亥 governs the 10th month's 中, set with water."
- **大雪** (image 26, right page): «大雪十一月節、以配于壬。鶡旦不鳴。…大
  雪者、小雪之相對也。鄭玄云、壬任也、閉藏万物懷任於下。故壬主十一月節、以
  配於水。» "大雪, the 11th month's 節, at 壬. … 大雪 is the counterpart
  of 小雪. 鄭玄: 壬 is 任, to bear: all things shut away are carried in
  the womb below. So 壬 governs the 11th month's 節, set with water."
- **冬至** (image 26, right page, to left page): «冬至十一月中、配于子。
  蚯蚓結。…易通卦驗云、冬至陽氣動於黄泉之下。子雖大陰之位、陽氣在内而動其
  下、故居水之位。假令水外陰内明、象懷陽也。故子主冬至、以配于水。» "冬至,
  the 11th month's 中, at 子. … The 易通卦驗: at 冬至 the yang 氣 stirs
  below the Yellow Springs. Though 子 is the seat of great yin, yang is
  within and moves beneath it, so it holds the place of water: water,
  dark outside and bright within, is the image of yin carrying yang. So
  子 governs 冬至, set with water."
- **小寒** (image 26, left page, to image 27, right page): «小寒十二月節、
  配于亥。雁北鄕。…小寒者、極寒之時、月初為小、月半為大寒。鄭玄云、癸揆也、
  陰任於陽而萌芽於物也。故癸主十二月、以配於水。» (so printed: «配于亥»;
  its own gloss names 癸, the 12th month's stem, and the series of
  directions asks 癸) "小寒, the 12th month's 節, at 亥 [癸]. … 小寒:
  the time of extreme cold; the month's beginning is the small, its
  middle the great cold. 鄭玄: 癸 is 揆, to measure: the yin bears the
  yang, and things put out shoots. So 癸 governs the 12th month, set
  with water."
- **大寒** (image 27, right page): «大寒十二月中、配于丑。雞始乳。此時候
  無文。大寒者、相對小寒、月半寒為大。三礼義宗云、丑紐也、結也、繫也、言居
  于十二支終始之際、以紐結為名。故主十二月中、以配于土也。» "大寒, the 12th
  month's 中, at 丑. … 大寒 is the counterpart of 小寒: in the middle
  of the month the cold is great. The 三礼義宗: 丑 is a knot, a tie, a
  bond: it sits where the twelve branches end and begin, and is named
  for the knot. So it governs the 12th month's 中, set with earth."
- **Closing** (image 27, left page): «右七十二候者、五日一候、十五日三候一
  氣也。一月三十日六候二氣、一歳十二月二十四氣七十二候也。皆知草木萌芽鳥獸
  變化耳。以月令正義之説載之、十干十二支以尓雅淮南子等之説註之。定可多誤乎、
  後見之人可改之。» "The seventy-two 候 above: five days to a 候,
  fifteen days, three 候, to a 氣; a month of thirty days has six 候 and
  two 氣; a year of twelve months, twenty-four 氣 and seventy-two 候. All
  are for knowing the sprouting of plants and the changes of birds and
  beasts. They are set down after the 月令正義; the stems and branches are
  glossed after the 爾雅, the 淮南子 and the like. There must be many
  errors; let later readers correct them."

#### The 雑節 the terms carry: RM and KB

- **RM, 釋土用事第二十五** (image 38, left page, to image 39, left
  page; the first section of 下, «暦林問答集下»): «或問土用事何也。答曰、
  暦例云、土用事筭定之、不可起土。其五行皆配於四方、故主十干十二支、以成四
  時。春木用事、[寅]十八日、甲十八日、乙十八日、卯十八日、合七十二日也、木一
  氣之数、木王時也。辰十八日、土用事、土王時也。夏火用事、巳十八日、丙十八日、
  午十八日、丁十八日、合七十二日、火一氣之数、火王時也。未十八日、土用事、土
  王時也。秋金用事、申十八日、庚十八日、酉十八日、辛十八日、合七十二日、金一
  氣之数、金王時也。戌十八日、土用事、土王之時也。冬水用事、亥十八日、壬十
  八日、子十八日、癸十八日、合七十二日、水一氣之数也、水王時也。丑十八日、土
  用事、土王之時也。土為五行之王、故為王於四季四時。土用数合七十二日、為土王
  之位。是五行之数合三百六十日、一歳之数也。…春木用事無伐木、夏火用時無縦
  火、秋金用時無禁金石、冬水用時無澤池堰、四季時無犯土。是五行妙用大槩如
  此。» ([寅]: printed with a glyph like 刀, image 38; «禁» so read; the
  passage between, on why the four 土用 are weak but summer's, image 39,
  right page, is left out) "What is 土用? The 暦例 says: once 土用 is
  reckoned, the earth must not be dug. The five phases are set at the
  four quarters, govern the stems and branches, and make the four
  seasons. Spring is wood's reign: eighteen days each of 寅, 甲, 乙 and 卯,
  seventy-two days, wood's share; then eighteen days of 辰, earth's
  reign, 土用. Summer, fire: 巳, 丙, 午, 丁, seventy-two days; then 未,
  土用. Autumn, metal: 申, 庚, 酉, 辛; then 戌, 土用. Winter, water: 亥,
  壬, 子, 癸; then 丑, 土用. Earth is king of the five and reigns in the
  last month of each season; its four spans make seventy-two days; the
  five shares make 360 days, a year. … In wood's reign fell no trees; in
  fire's set no fires; in metal's [work no metal or stone]; in water's
  [dam no ponds]; in the four seasons' ends do not disturb the earth."
- **RM, 釋社第二十七** (image 40, right page, to left page; the
  contents call it «釋社日»): «或問社者何也。答曰、尚書暦云、社者歳之春秋
  可祀之。社事土地之主也、稷五穀之長也。二月八月之中氣也。二月為春社、八月為
  秋社。百穀實而稼穡成、報德而祀之。故春社者近於春分戊日、秋社近於秋分戊日
  也。各命民祭於土地、將攘惡氣。其戊土也、故取其日祭之也。» "What is 社?
  The 尚書暦: 社 is worshipped in the spring and autumn of the year. 社
  serves the lord of the land; 稷 is the chief of the five grains. It
  belongs to the 中氣 of the 2nd and 8th months: the 2nd month's is the
  spring 社, the 8th's the autumn 社, when the grains have ripened and
  the harvest is in, and their virtue is repaid with worship. So the
  spring 社 is on the 戊 day near 春分 and the autumn 社 on the 戊 day near
  秋分. The people are bidden to worship the land and drive off bad 氣. 戊
  is earth, so that day is taken for the rite." (RM says "near", not
  which of two equidistant 戊 days.)
- **RM, 釋月建第二十四** (image 34, left page): «或問月建者何也。答曰、
  月建者、北斗之所指柄之辰也。觀斗柄之指於寅方、定歳首、故以寅月今為正月。…
  北斗居天中、隨二十四氣運轉、而指柄於十二辰。» "The month's 'establish-
  ment' is the branch the Dipper's handle points to. Seeing the handle
  point to 寅, the head of the year was fixed, so the 寅 month is now the
  first. … The Dipper sits in the middle of heaven and, turning with the
  twenty-four 氣, points its handle to the twelve branches." It goes on
  to the 夏, 殷 and 周 calendars' first months (寅, 丑, 子) and the 秦's
  (亥).
- **KB, image 9** (right page, last columns; left page): the 雑節 under
  the 選日, in running hand, read in part:
  - 社日: «此日ハ土地の神をまつり、春ハ二月、秋ハ八月の中氣より[…]春の
    社日ハ春分にちかきつちのえの日[…]秋の社日ハ秋分にちかきつちのえの日な
    り» "on this day the god of the land is worshipped, in spring in the
    2nd month and in autumn in the 8th …: the spring 社日 is the 戊 day
    nearest 春分, the autumn one the 戊 day nearest 秋分". The rest of the
    entry not resolved.
  - ひがん: «ひがんといふハ仏家に用ゆる日なり» "彼岸 is a day the Buddhists
    use"; it goes on with a legend of the heavens and the underworld's
    officials gathering on «二月八月七日の間» (the seven days in the 2nd
    and 8th months), not resolved further.
  - 八十八や: «八十八やハ正月の節立春の初日より八十八日にあたる[…]» "the
    88th night falls on the 88th day from the first day of 立春, the 1st
    month's 節"; then, partly read, it is the farmers' time to sow.
  - 入梅: «入梅ハ五月の節の後はじめての壬の日也» "入梅 is the first 壬 day
    after the 5th month's 節 (芒種)"; the rest (on mould and the rainy
    season) not resolved.
- **KB, image 10** (right page): 土用, after a passage on the four
  phases' 72 days each («二百八十八日») and earth's 72 making 360: «三
  月六月九月十二月の節に入て十三日目より土用なり» "土用 begins on the 13th
  day after the entry into the 節 of the 3rd, 6th, 9th and 12th months",
  that is after 清明, 小暑, 寒露 and 小寒. Under 平気 that is the 節 plus
  a thirtieth of the year, about 12 days; the NAOJ notes that the 天保暦
  counted 土用 the same way, adding a thirtieth of the year to its 定気
  小寒, 清明, 小暑 and 寒露, until the 明治2 almanac set 土用 by the Sun's longitude
  (NAOJ-W 雑節とは？, *土用*). 二百十日 follows on the same page, not
  read.

### The terms, one by one

Each entry: the term, 節 or 中 with its month, the longitude (NAOJ-24),
the JST dates in 2000–2099 (the app's engine; the commonest first, with
its count of the hundred years), what it marks (NAOJ-24 and K8 in our
words), the two old glosses (KB, RM, above), the month it opens or names,
and what hangs on it in the app's frame. The three personal bad days are
given for the 節月 a 節 opens, from the table above (*The personal reading
of 三箇の悪日*), for a person born in a year of that month's branch;
往亡日 and 天赦日 from `Rekichu.kt` (*What the app hangs on the terms*).

1. **立春 (risshun)**, 正月節, 315°; 4 Feb (66), 3 Feb (34).
   - Marks: the start of spring. The cold is past its peak and the first
     signs of spring show (NAOJ-24); spring runs from this day to the day
     before 立夏 (K8). It lies midway between 冬至 and 春分 (NAOJ-W).
   - KB: spring's 氣 rises. RM: set at 艮, the north-east corner, with
     earth; the yang 氣 has come out but is still weak under the thick
     yin.
   - Opens 寅月, the 1st solar month (正月).
   - Hangs on it: the year's turn for every year-keyed annotation (the
     year's 干支, the year star, the 恵方, 歳下食, the birth year); 節分 is
     the day before; winter 土用 (from 297°, about 17 Jan) ends the day
     before; 八十八夜, 二百十日 and 二百二十日 count it as day 1. The
     season's 寒 ends with 節分 (K8, under 小寒), and the greeting changes
     from 寒中見舞い to 余寒見舞い (NAOJ-W 二十四節気とは？). When 立春 falls
     within the 12th lunar month it is 年内立春, a theme of poetry (NAOJ-W
     節月). In 寅月: for a person of a 寅 year 大禍日 亥, 狼藉日 子, 滅門日
     巳; 往亡日 the 7th day; 天赦日 on 戊寅.
2. **雨水 (usui)**, 正月中, 330°; 18 Feb (52), 19 Feb (48).
   - Marks: the weather warms; snow and ice melt into water, and snow
     turns to rain (NAOJ-24); the first spring storm (春一番) blows
     (K8).
   - KB: the yang 氣 comes out above ground; snow and ice melt into
     rain-water. RM: set at 寅, wood; snow breaks up into rain-water.
   - Names the 1st lunar month: the month that holds 雨水 is 正月.
   - Hangs on it: the month's number, and with it 旧正月 (1/1) and
     人日の節句 (1/7).
3. **啓蟄 (keichitsu)**, 二月節, 345°; 5 Mar (79), 6 Mar (18), 4 Mar
   (3).
   - Marks: insects that wintered underground crawl out (NAOJ-24); China
     calls it 驚蟄 (NAOJ-24, NAOJ-W 二十四節気/歴史).
   - KB: the yang 氣 stirs in the earth and the curled-up insects open
     their holes. RM (as 驚蟄): set at 甲, wood; the hidden insects are
     startled and run out; 甲, all things split their husks.
   - Opens 卯月, the 2nd solar month.
   - Hangs on it: in 卯月, for a person of a 卯 year 大禍日 午, 狼藉日 卯,
     滅門日 子; 往亡日 the 14th day; 天赦日 on 戊寅.
4. **春分 (shunbun)**, 二月中, 0°; 20 Mar (78), 21 Mar (20), 19 Mar
   (2).
   - Marks: the Sun rises due east and sets due west, and day and night
     are about equal (NAOJ-24). The national holiday 春分の日 is the
     equinox day (NAOJ-W 二十四節気とは？).
   - KB: the Sun goes through the middle of the sky; day and night are
     equal. RM: set at 卯, due east; the meeting of yin and yang, the
     great one of its season.
   - Names the 2nd lunar month.
   - Hangs on it: spring 彼岸, the equinox day and three days either
     side, the first day 彼岸の入り, the last 彼岸明け (NAOJ-W 雑節とは？);
     the spring 社日, the 戊 day nearest the equinox (NAOJ-W; the tie
     below). The middle day of 彼岸 has been the equinox only since the
     天保暦's angle reckoning: to the 貞享暦 彼岸 began two days after
     the (平気) equinox; the 宝暦暦 put its middle day two days before
     春分 and two days after 秋分, so that it fell on equal day and night
     (NAOJ-W 雑節とは？, *彼岸*). Since 2026-10-14 the page shows
     the equinox in this row and no 彼岸の中日 (K2, above).
5. **清明 (seimei)**, 三月節, 15°; 4 Apr (66), 5 Apr (34).
   - Marks: everything is lively and looks pure and clear (NAOJ-24); the
     word is short for 清浄明潔 (K8).
   - KB: all things come forth pure and bright, so that each bud shows
     which plant it is. RM: set at 乙, wood; the 氣 of heaven is pure and
     bright and all things are grown and fair to see; 乙 is to push
     through.
   - Opens 辰月, the 3rd solar month.
   - Hangs on it: in 辰月, for a person of a 辰 year 大禍日 丑, 狼藉日 午,
     滅門日 未; 往亡日 the 21st day; 天赦日 on 戊寅. Under the 天保暦 the
     spring 土用 was counted from 清明 (below, *土用*).
6. **穀雨 (kokuu)**, 三月中, 30°; 20 Apr (63), 19 Apr (37).
   - Marks: spring rain falls and moistens the grain (NAOJ-24).
   - KB: spring rain falls and brings the hundred grains to life. RM:
     set at 辰, earth; the Sun is in 昴, a western lodge, metal; metal
     gives birth to water, so sweet rain falls.
   - Names the 3rd lunar month, and with it 上巳の節句 (3/3).
   - Hangs on it: the spring 土用 begins at 27°, about three days before
     穀雨 (about 17 Apr), and runs to the day before 立夏; 八十八夜 (about
     2 May) falls in 穀雨's span (NAOJ-W 雑節とは？).
7. **立夏 (rikka)**, 四月節, 45°; 5 May (81), 6 May (12), 4 May (7).
   - Marks: the start of summer; summer runs to the day before 立秋 (K8).
   - KB: summer rises. RM: set at 巽, the south-east corner, wood; the
     yang is strong above and the yin weak below.
   - Opens 巳月, the 4th solar month.
   - Hangs on it: the spring 土用 ends the day before. In 巳月, for a
     person of a 巳 year 大禍日 申, 狼藉日 酉, 滅門日 寅; 往亡日 the 8th
     day; 天赦日 on 甲午.
8. **小満 (shōman)**, 四月中, 60°; 21 May (59), 20 May (41).
   - Marks: all things grow and begin to fill heaven and earth (NAOJ-24).
   - KB: all things fill out, and plants grow thick. RM: set at 巳,
     fire; things are filled a little, hence 'small fullness'.
   - Names the 4th lunar month.
   - Hangs on it: nothing but the month's number.
9. **芒種 (bōshu)**, 五月節, 75°; 5 Jun (76), 6 Jun (22), 4 Jun (2).
   - Marks: the time to plant the awned grains such as rice (NAOJ-24);
     sowing now comes much earlier (K8).
   - KB: the time to sow the awned grains. RM: set at 丙, fire; the
     awned grains may be sown; 丙 is bright, all things stand out.
   - Opens 午月, the 5th solar month.
   - Hangs on it: 入梅 (80°, about 11 Jun) falls in its span; until the
     明治9 (1876) almanac 入梅 was the first 壬 day after 芒種 (from the
     元文5 almanac 芒種 itself when it fell on a 壬 day), as KB has it too
     (NAOJ-W 雑節とは？, *入梅*; KB, below). In 午月, for a person of a 午
     year 大禍日 卯, 狼藉日 子, 滅門日 酉; 往亡日 the 16th day; 天赦日 on
     甲午.
10. **夏至 (geshi)**, 五月中, 90°; 21 Jun (80), 20 Jun (15), 22 Jun (5).
    - Marks: the longest day of the year (NAOJ-24); in most of Japan it
      falls in the rainy season (K8).
    - KB: the yang heat is at its peak and the day at its longest. RM:
      set at 午, fire; the great yang begins to bend and the yin to
      rise; yin and yang face each other.
    - Names the 5th lunar month, and with it 端午の節句 (5/5).
    - Hangs on it: the day star turns to 陰遁 at the 甲子 nearest 夏至
      (`dayStar`); 半夏生 (100°, about 2 Jul) is its third 候 (RM: the 半夏
      is a medicinal herb), the one 候 the 仮名暦 printed, and marks the
      end of rice planting (NAOJ-W 雑節とは？; NAOJ-24).
11. **小暑 (shōsho)**, 六月節, 105°; 7 Jul (64), 6 Jul (36).
    - Marks: the heat sets in, and the rainy season ends about now
      (NAOJ-24).
    - KB: it comes before the great heat. RM: set at 丁, fire; the warm
      wind comes from the south, the gate of heat; 丁 is to halt.
    - Opens 未月, the 6th solar month.
    - Hangs on it: in 未月, for a person of a 未 year 大禍日 戌, 狼藉日 卯,
      滅門日 辰; 往亡日 the 24th day; 天赦日 on 甲午. 暑中見舞い are sent
      from here to the day before 立秋 (NAOJ-W 二十四節気とは？, by its
      contrast of 暑中 and 残暑). Under the 天保暦 the summer 土用 was
      counted from 小暑 (below, *土用*).
12. **大暑 (taisho)**, 六月中, 120°; 22 Jul (64), 23 Jul (36).
    - Marks: the summer heat at its height (NAOJ-24); the summer 土用
      (K8).
    - KB: the heat comes to its extreme. RM: set at 未, earth; in the
      month of heat its middle is the great one; 未 is taste, things near
      ripeness.
    - Names the 6th lunar month.
    - Hangs on it: the summer 土用 begins at 117°, about three days
      before 大暑 (about 19 Jul), and runs to the day before 立秋; its 丑
      days are 土用の丑の日 (`Rekichu.zassetsu`; NAOJ-W 雑節とは？).
13. **立秋 (risshū)**, 七月節, 135°; 7 Aug (81), 8 Aug (12), 6 Aug (7).
    - Marks: the start of autumn; autumn runs to the day before 立冬
      (K8). It falls in the hottest weeks, but from here the heat only
      wanes; the greeting changes from 暑中見舞い to 残暑見舞い (K8; NAOJ-W
      二十四節気とは？).
    - KB: autumn's 氣 rises for the first time. RM: set at 坤, the
      south-west corner, earth; the cool wind is the autumn wind; the
      yin stirs at 午 and shows at 未.
    - Opens 申月, the 7th solar month.
    - Hangs on it: the summer 土用 ends the day before. In 申月, for a
      person of a 申 year 大禍日 巳, 狼藉日 午, 滅門日 亥; 往亡日 the 9th
      day; 天赦日 on 戊申.
14. **処暑 (shosho)**, 七月中, 150°; 23 Aug (66), 22 Aug (34).
    - Marks: the heat abates (NAOJ-24); the name means the heat stops
      (K8); the typhoon season (K8).
    - KB: the yang 氣 stops and begins to withdraw. RM: set at 申; no
      gloss of the name.
    - Names the 7th lunar month, and with it 七夕 (7/7); the NAOJ's
      伝統的七夕 is counted from the new moon on or before 処暑 (above,
      *Gregorian-dated festivals*).
    - Hangs on it: 二百十日 (about 1 Sep) falls in its span; the 210th
      to 220th days are the rice's flowering and the storms' season
      (NAOJ-W 雑節とは？).
15. **白露 (hakuro)**, 八月節, 165°; 7 Sep (77), 8 Sep (20), 6 Sep (3).
    - Marks: white dew settles on the grass (NAOJ-24).
    - KB: the yin 氣 gathers; dew congeals and turns white. RM: set at
      庚, metal; 庚 is change, all things take their turn; the name is
      glossed under 立秋's 候: the yin grows heavy, the dew thick and
      white.
    - Opens 酉月, the 8th solar month.
    - Hangs on it: 二百二十日 (about 11 Sep) falls in its span. In 酉月,
      for a person of a 酉 year 大禍日 子, 狼藉日 酉, 滅門日 午; 往亡日 the
      18th day; 天赦日 on 戊申.
16. **秋分 (shūbun)**, 八月中, 180°; 23 Sep (58), 22 Sep (42).
    - Marks: the middle day of the autumn 彼岸; day and night about equal
      (NAOJ-24); the national holiday 秋分の日 (NAOJ-W 二十四節気とは？).
    - KB: yin and yang are halved. RM: set at 酉, metal; thunder hides in
      the earth, for wood fears metal; 酉 is old, all things fully ripe.
    - Names the 8th lunar month, and with it 十五夜 (8/15).
    - Hangs on it: the autumn 彼岸 (the equinox and three days either
      side) and the autumn 社日 (the 戊 day nearest; the tie below).
17. **寒露 (kanro)**, 九月節, 195°; 8 Oct (79), 7 Oct (18), 9 Oct (3).
    - Marks: autumn deepens and cold dew forms on the wild grasses
      (NAOJ-24).
    - KB: meeting the cold yin 氣, dew forms and is about to freeze. RM:
      set at 辛, metal; 辛 is new; no gloss of the name.
    - Opens 戌月, the 9th solar month.
    - Hangs on it: in 戌月, for a person of a 戌 year 大禍日 未, 狼藉日 子,
      滅門日 丑; 往亡日 the 27th day; 天赦日 on 戊申. Under the 天保暦 the
      autumn 土用 was counted from 寒露 (above, KB image 10).
18. **霜降 (sōkō)**, 九月中, 210°; 23 Oct (83), 22 Oct (10), 24 Oct (7).
    - Marks: frost begins to fall (NAOJ-24).
    - KB: dew, bound by the yin 氣, becomes frost and falls. RM: set at
      戌, earth; 戌 is to perish; no gloss of the name.
    - Names the 9th lunar month, and with it 重陽の節句 (9/9) and 十三夜
      (9/13).
    - Hangs on it: the autumn 土用 begins at 207°, about three days
      before 霜降 (about 20 Oct), and runs to the day before 立冬.
19. **立冬 (rittō)**, 十月節, 225°; 7 Nov (84), 6 Nov (8), 8 Nov (8).
    - Marks: the start of winter; winter runs to the day before 立春
      (K8).
    - KB: winter's 氣 begins to rise, and it grows ever colder. RM: set
      at 乾, the north-west corner, metal; the yang sinks and the yin
      rides over it.
    - Opens 亥月, the 10th solar month.
    - Hangs on it: the autumn 土用 ends the day before. In 亥月, for a
      person of a 亥 year 大禍日 寅, 狼藉日 卯, 滅門日 申; 往亡日 the 10th
      day; 天赦日 on 甲子.
20. **小雪 (shōsetsu)**, 十月中, 240°; 22 Nov (80), 21 Nov (16), 23 Nov
    (4).
    - Marks: it grows cold and rain turns to snow (NAOJ-24).
    - KB: it is cold, so rain falls as snow. RM: set at 亥, water; frost
      and dew congeal into snow, still little in the 10th month, hence
      'small snow'.
    - Names the 10th lunar month.
    - Hangs on it: nothing but the month's number. (In 2033 the month
      from 22 Nov holds both 小雪 and 冬至, which is how the leap month
      question arises: above, *The 2033 leap month*.)
21. **大雪 (taisetsu)**, 十一月節, 255°; 7 Dec (71), 6 Dec (29).
    - Marks: snow piles up (NAOJ-24).
    - KB: snow now falls on snow. RM: set at 壬, water; the counterpart
      of 小雪; 壬 is to bear, all things held in the womb below.
    - Opens 子月, the 11th solar month.
    - Hangs on it: in 子月, for a person of a 子 year 大禍日 酉, 狼藉日 午,
      滅門日 卯; 往亡日 the 20th day; 天赦日 on 甲子.
22. **冬至 (tōji)**, 十一月中, 270°; 21 Dec (54), 22 Dec (46).
    - Marks: the shortest day of the year (NAOJ-24); once taken as the
      year's starting point, as the days lengthen from it; the customs
      of 冬至南瓜 and 柚湯 (K8). It is the base point of the 24, and the
      calendar was set right by observing it (NAOJ-W 二十四節気とは？).
    - KB: the Sun goes at its southern limit and the day is at its
      shortest. RM: set at 子, water; the yang stirs below the Yellow
      Springs; 子, though great yin, holds the yang within.
    - Names the 11th lunar month: the month holding 冬至 is the 11th,
      the weight the 暦文協 gave the solstice in 2033 (above).
    - Hangs on it: the day star turns to 陽遁 at the 甲子 nearest 冬至
      (`dayStar`).
23. **小寒 (shōkan)**, 十二月節, 285°; 5 Jan (77), 6 Jan (21), 4 Jan (2).
    - Marks: 寒の入り, the entry into the cold, which grows sharper
      (NAOJ-24); 寒 runs from this day to 節分 (K8); the greeting is
      寒中見舞い (NAOJ-W 二十四節気とは？).
    - KB: one yang rose at 冬至, and going against the yin 氣 it grows
      colder still. RM: set at 癸 (printed 亥), water; the month's
      beginning is the small cold, its middle the great.
    - Opens 丑月, the 12th solar month.
    - Hangs on it: in 丑月, for a person of an 丑 year 大禍日 辰, 狼藉日 酉,
      滅門日 戌; 往亡日 the 30th day; 天赦日 on 甲子. Under the 天保暦 the
      winter 土用 was counted from 小寒 (above, KB image 10).
24. **大寒 (daikan)**, 十二月中, 300°; 20 Jan (80), 19 Jan (15), 21 Jan
    (5).
    - Marks: the cold at its extreme (NAOJ-24); from here it warms, and
      spring is near (K8).
    - KB: the cold is at its extreme. RM: set at 丑, earth; the
      counterpart of 小寒, the great cold of mid-month; 丑 is the knot
      where the branches end and begin.
    - Names the 12th lunar month.
    - Hangs on it: the winter 土用 begins at 297°, about three days
      before 大寒 (about 17 Jan), and runs to 節分, the day before 立春.

**社日's tie.** When both 戊 days lie five days from the equinox, the
NAOJ records that the 宣明暦 era was confused, that the 貞享暦 to the
明治7 almanac took the earlier one, and that from the 明治14 almanac the
earlier is taken when the equinox falls before noon and the later when
after (NAOJ-W 雑節とは？, *社日*, citing a 国立公文書館 document). The app
takes the 戊 day whose noon is nearer the equinox instant (`shanichi`),
which gives the 明治14 rule. RM says only "near" (above). This answers
the expert's question 10 as far as the sources go.

**For the readings.** Every term has a printed gloss in KB and a
direction in RM. RM glosses the names of 雨水, 驚蟄, 清明, 穀雨, 小満, 芒種,
小暑, 大暑, 白露 (under 立秋's 候), 小雪, 大雪, 小寒 and 大寒; the four 立,
the solstices and the equinoxes only by the state of yin and yang; 処暑,
寒露 and 霜降 not at all. Both are public
domain and may be quoted whole; NAOJ and koyomi8 give the facts. Which
of the two old voices speaks first is the owner's (D8), and so is
whether RM's directions and elements belong in a reading at all within
the printed almanac's frame (SPEC §7).

### Open

The five questions on RM's print (小寒, 秋分, 小暑, 大暑, the 土用 passage)
are answered from the manuscript, pid 2533201, in K3-R's *For K6-R's
questions* (2026-10-15).

- *Answered 2026-10-15 (For K6-R's questions, above).* Question: RM's 群書類從 print sets 小寒 «配于亥» (image 26, left page)
  while its own gloss says «故癸主十二月» and the series of directions
  asks 癸: is 亥 a misprint, and what does the manuscript (pid 2533201)
  read?
- *Answered 2026-10-15 (For K6-R's questions, above).* Question: RM prints «故酉主地分» in 秋分's gloss (image 24, left page):
  is 地分 an error for 秋分?
- *Answered 2026-10-15 (For K6-R's questions, above).* Question: RM prints «又小暑者、極熱之物也» (image 22, left page): is 物 an
  error, for 初 or the like ("the beginning of the great heat")?
- *Answered 2026-10-15 (For K6-R's questions, above).* Question: RM prints «又大大暑月半極熱之中為大» (image 23, right page):
  is the doubled 大 a dittography, or «大» glossed and then «大暑» named?
- *Answered 2026-10-15 (For K6-R's questions, above).* Question: RM's 土用 passage prints spring's first eighteen days with a
  glyph like 刀 where 寅 is expected (image 38, left page), and reads
  «秋金用時無禁金石» and «冬水用時無澤池堰»: what are the right readings of
  the two prohibitions?
- Question: KB's cursive endings, read by koyomi8 as «なれば也», were not
  resolved on the scan in 小暑, 大暑, 立秋, 秋分, 立冬, 大雪 and 冬至; and
  大暑's line shows «時節», which koyomi8's «暑気いたりつまりたるゆえんなれば
  也» lacks. What does the print read?
- Question: KB's 社日 and ひがん entries (image 9, right page) and its
  八十八夜, 入梅 and 二百十日 entries (images 9–10) beyond their first
  sentences: what do they say?
- Question: for the terms' readings, is KB (1787, the Edo almanac's own
  kana glosses, still quoted by koyomi8) or RM (1414, the 賀茂 house's
  kanbun) the voice to follow, the other as *Another view* (D8)?
- Question: RM's direction for each term (艮 for 立春, 寅 for 雨水 …): is
  it read by anyone today, in the printed almanac's 方位 or in 方違え, or
  is it a learned gloss only?

### Searched and not found

- K3-R's list of the 暦林問答集's 節気 passages: work/k3r had no commits
  on 2026-10-15 when this was read; the passages were found here.
- The NAOJ 暦Wiki page 「二十四節気」 at …/C6F3BDBDBBCDC0E1B5A4.html
  answers 404 (2026-10-15, browser); the page is 「季節/二十四節気とは？」.
- koyomi8.com/sub/24sekki.html answers 404 (2026-10-15, browser); the
  page is koyomi8.com/24doc.html.
- RM has no section on 節分, 彼岸, 八十八夜, 入梅, 半夏生 or 二百十日: its
  contents 上 (images 3–4) and 下 (images 36–37) list none; 土用 is its
  第二十五, 社日 its 第二十七, and 半夏生 occurs only as a 候 of 夏至.
- A classical Chinese gloss of each term's name on a scan: the NDL
  catalogue (`ndl.py`, 2026-10-15) has 月令七十二候集解 (元, 呉澄) only in
  modern reprints (叢書集成初編 and others) with no digitised copy among
  the hits; RM's glosses, which quote 鄭玄, the 三礼義宗 and the 易通卦驗,
  stand in for it.

## K4: three claims settled, 2026-10-19 (ROADMAP K4)

Read in the headed browser (the Playwright MCP) and, for the PDF, its
text layer; each quoted as printed.

**二十七宿 in Japan (question 4).** NAOJ 暦Wiki 二十八宿
(https://eco.mtk.nao.ac.jp/koyomi/wiki/C6F3BDBDC8ACBDC9.html, last
modified 2017-08-30), its section 二十七宿: «二十七宿はインドの占星術(とくにナクシャトラ)から宿曜経すくようきょうに組み込まれたもので、日の吉凶を占うものとして唐の時代に伝わってきました。二十八宿と比較すると、牛宿がありません。» and «朔日の宿はあらかじめ下表のように配当されており、朔日の後は (牛宿を除いて) 毎日順番に配当されます。» … «貞享暦以降は二十八宿が用いられています。»
The twenty-seven came from India through the 宿曜経 in the Tang, to
tell the luck of days; they lack 牛; each month's 1st has a fixed mansion
(正月 室, 二月 奎 … 十二月 虚) and the days run on from it; from the Jōkyō
calendar the twenty-eight are used. So the 27 were the almanac's day
mansions before 1685, against the expert's "never applied in Japan"; the
暦林問答集 of 1414 (K3-R, *What the app needs*) speaks of twenty-eight
with 牛 apart, the class the 宿曜経 lacks. The app shows the 28 of the
modern almanac and says nothing of the 27: nothing to change.

**The red writing of the 具注暦 (SPEC §10.4).** The spec's claim that the
red writing marks the 二十八宿 and the 七曜 had no source. 作花一志 (京都情報大学院大学), «曜日の起源と具注暦» (PDF, 2009,
https://www.kcg.ac.jp/kcg/sakka/kagakushi/youbi.pdf, linked from Japanese
Wikipedia 曜日), fig. 1: «承元四年八月（1210年9月）の具注暦の一部。上段に曜日が朱書されている。（京都大学宇宙物理学教室保管）» and the text: «日曜日に「密」という字が書かれているのはソグド語のミールに由来するものといわれる。»
In the 具注暦 of 1210 the weekday is written in red in the upper band,
密 on Sundays. Nothing read says the 二十八宿 were written in red: the
spec now says the weekday only. Japanese Wikipedia 具注暦 (read the same
day) says nothing of red writing.

**六曜 since the 19th century (question 13).** Japanese Wikipedia 六曜
(https://ja.wikipedia.org/wiki/六曜, read 2026-10-19), *歴史*: «現在と同じ六曜の初見は、神田茂の研究によれば延享4年（1747年）編と思われる『万暦両面鑑』である» ; «江戸時代末期の『安政雑書万暦大成』で現在と同様の六曜の吉凶解釈が出揃うが、江戸時代には六曜は数ある暦注の一つにすぎなかった。» ; *近代以降*: the 1872 notice that from 1873 the
略暦 carry no 中下段 annotations, and «政府が発行する官暦となった神宮暦も…吉凶の暦注は一切排除されるはずであったが、六曜と旧暦を略本暦に附すという形で存続した。…暦注追放を経て六曜はかえって重視されるようになったともいわれている»
The present six are first found in an almanac of 1747 (by 神田茂's
study); their present readings are complete only in the late Edo
安政雑書万暦大成; in the Edo period they were one annotation among many;
after the luck annotations were struck in 1873 they stayed beside the
official almanac and came to weigh more. This bears out the expert's
"popular since the 19th century"; the six's family note
(`reading.Rokuyo`) says it, with Wikipedia beside Todan as its source.
The page has no 六曜 entry in NAOJ's 暦Wiki (the 暦注 page lists none).

## K1: the Russian terms in the scholarly literature (ROADMAP K1)

**Built 2026-10-19** (block 51): the clear names below are in the app
(ROADMAP K1, *Built*); the numbered months, Вяткин's thirteen mansions
and 重陽の節句 wait on the owner (D15).

The established Russian names, from published Japanology and Sinology,
for the terms the expert marked (the month names, the 二十四節気, the
二十八宿, 暦注 and its bands, 下段, 選日, 縁日 and their days, 仏滅, the
dossier's band names of question 14, 人日の節句 and 社日 of K2): each
term with the work, page and year it comes from, in a table; a term with
no attested name keeps the app's and says so.

**Read 2026-10-15**, each work on its own page (the browser) or in its
PDF; only the words a name rests on are quoted. "App" is the Russian in
`texts_ru.properties` and `values-ru/strings.xml` on main 0baf42d.

### The works read

| Siglum | Work | Where read |
| --- | --- | --- |
| **БЯРС** | *Большой японско-русский словарь*, ed. Н. И. Конрад, «Советская энциклопедия», 1970, as digitized and revised by the WaRoDai project (its *О проекте*: the БЯРС word list digitized 2006–2008, revised since, about 96 000 entries) | https://warodai.ru/lookup/, each entry with its card number 〔…〕; licence CC BY-NC-ND 3.0, so its wording is never copied into the app, only the fact of a name |
| **Вяткин** | Сыма Цянь, *Исторические записки (Ши цзи)*, т. IV, transl., introduction and commentary Р. В. Вяткин, М., 1986 (Памятники письменности Востока, XXXII, 4) | the electronic copy at coollib.com (book 523632), which keeps the printed page numbers as [nn]; ch. 25 pp. 100–103, ch. 27 pp. 116–123, the introduction pp. 32–36, the *Аннотированный указатель астрономических терминов, названий звезд и созвездий* (no page marks in the copy) |
| **Еремеев** | В. Е. Еремеев, «Календарь», in *Духовная культура Китая*, т. 5, М.: Вост. лит., 2009, pp. 147–153 | synologia.ru, article *Календарь* (its printed source line names the volume and pages) |
| **Агеев 2012** | Н. Ю. Агеев, «О шести древних китайских календарях», *Общество и государство в Китае*, т. 42, вып. 3, 2012, pp. 225–237 | cyberleninka.ru, PDF; table 5 on pp. 232–233 |
| **Агеев 2003** | Н. Ю. Агеев, «24 сезона китайского календаря и их осмысление в ханьской традиции», IX Всероссийская конференция «Философии Восточно-Азиатского региона и современная цивилизация», М.: ИДВ РАН, 2003 | synologia.ru (no page numbers) |
| **Бреславец** | Т. И. Бреславец, «Адъективные формы старописьменного японского языка в поэтической речи», *Известия Восточного института*, 2002 | cyberleninka.ru, PDF p. 112 |
| **Степанова** | А. С. Степанова, «Гравюры „Ниппон“ и их прототипы в творчестве Кавахара Кэйга: праздники, обряды», *Вестник СПбГУ*, сер. 13, 2014, вып. 2 | cyberleninka.ru, PDF pp. 124, 128 |
| **Васютин** | С. А. Васютин, А. М. Мкртчян, «Повседневная жизнь городской семьи в эпоху сегуната Токугава…», *Вестник КемГУ*, 2008, № 2 | cyberleninka.ru, PDF p. 37 |
| **Садокова** | А. Р. Садокова, «Жанры японской народной календарно-обрядовой поэзии», 1989, № 3, from p. 109 | the archive of *Этнографическое обозрение*, eo.iea.ras.ru, PDF p. 111 |

### The month names (睦月 … 師走) and the numbered months

No Russian work found translates the twelve old names as a set. The
dictionary gives each as "the Nth month by the lunar calendar" and leaves
the name in transcription; one name has a translation in print.

| Term | App now | Attested | Note |
| --- | --- | --- | --- |
| 睦月 | месяц привязанности | БЯРС 〔006-12-65〕 «первый месяц по лунному календарю» | no translation of the name found |
| 如月 | месяц многослойных одежд | БЯРС 〔000-05-68〕 «второй месяц [по лунному календарю]» | none found |
| 弥生 | месяц роста | БЯРС 〔003-58-03〕 «третий месяц по лунному календарю» | none found |
| 卯月 | месяц цветов дейции | БЯРС 〔004-42-60〕 «четвёртый месяц …» | none found |
| 皐月 | месяц посадки риса | БЯРС 〔007-29-96〕 «пятый месяц …»; its synonym 早苗月 〔006-05-45〕 is only cross-referred | none found |
| 水無月 | месяц воды | БЯРС 〔008-96-79〕 «шестой месяц …» | none found |
| 文月 | месяц писем | БЯРС 〔005-13-29〕 «седьмой месяц …» | none found |
| 葉月 | месяц листьев | БЯРС 〔001-76-87〕 «восьмой месяц …» | none found |
| 長月 | месяц долгих ночей | БЯРС 〔007-19-66〕 «„долгая луна“ (название 9-го месяца …)» | the one name the dictionary translates |
| 神無月 | месяц богов | БЯРС 〔004-47-27〕 «десятый месяц …»; Бреславец p. 112, in a translation of 古今集 314: «Каннадзуки — В „месяц без богов“» | the printed reading is "without gods"; the app's «месяц богов» drops the 無 |
| 霜月 | месяц инея | БЯРС 〔003-49-95〕 «кн. одиннадцатый месяц …» | none found |
| 師走 | месяц, когда убегают учителя | БЯРС 〔006-62-31〕 «двенадцатый месяц …; поэт. последний месяц года» | none found |
| the numbered month (正月, 二月 …) | «N-й месяц» (`month`) | «N-я луна»: Вяткин ch. 25, pp. 100–103 («связано с десятой луной», «с первой луной»); Степанова p. 128 («в пятый день пятой луны»); Васютин p. 37 («третий день третьей луны»). «N-й месяц»: Садокова p. 111 («1-й месяц», «5-й или 6-й месяц»); БЯРС «N-й месяц по лунному календарю» | both in use; «луна» is the usage of the translators of old texts, «месяц» of the dictionary and the ethnographer |
| 閏月 | «Високосный N-й месяц» (`month_leap`) | Еремеев: «вставной месяц» (жунь юэ), the thirteen-month year «високосный (жунь суй)»; Агеев 2012 p. 225: «вставные месяцы (жуньюэ)» | the sinologists call the month «вставной» and only the year «високосный» |

The expert's question 12 («одной этимологии», which one?) is not
answered by any of these: none gives an etymology but 長月 and 神無月's
literal sense.

### The twenty-four solar terms (二十四節気)

The set name: «двадцать четыре сезона сельскохозяйственного года (по
старому яп. и кит. календарю)» (БЯРС 〔005-13-50〕, under 二十四気; 節気
alone «сезон», 〔007-52-80〕); «24 „сезона“, называемых цзе ци» (Еремеев,
table 2); «двадцать четыре сезона (эршисы ци)» (Агеев 2003); «24
солнечных сезона» (Агеев 2012, p. 226). The 節 and 中: «12
разделителей-цзеци и 12 середин-чжунци» (Агеев 2012, p. 227), «чжун ци
(„средние пневмы“)» (Еремеев). The app's «сезон» agrees with all of them.

| Term | App now | БЯРС (card) | Еремеев (table 2) | Агеев 2012 (table 5, pp. 232–233) | Note |
| --- | --- | --- | --- | --- | --- |
| 立春 | начало весны | «начало весны» 〔005-01-22〕 | Начало весны | Становление весны | app attested |
| 雨水 | дождевая вода | дождевая вода, "name of the second season of spring" 〔003-86-64〕 | Дождевая вода | Дождевая вода | app attested |
| 啓蟄 | пробуждение насекомых | «пробуждение личинок» 〔006-23-39〕 | Пробуждение личинок | Пробуждение насекомых | both in use; app = Агеев |
| 春分 | весеннее равноденствие | «весеннее равноденствие» 〔003-50-22〕 | Весеннее равноденствие | Весеннее равноденствие | app attested |
| 清明 | чистый свет | «ясный свет» 〔008-67-64〕 | Чистый свет | Чистота и ясность | app = Еремеев |
| 穀雨 | хлебный дождь | «дожди [для] злаков» 〔002-42-37〕 | Хлебные дожди | Дожди для злаков | app's singular not attested; «хлебные дожди» or «дожди для злаков» |
| 立夏 | начало лета | «начало лета» 〔006-27-89〕 | Начало лета | Становление лета | app attested |
| 小満 | малое наполнение зерна | «малая полнота» 〔006-47-04〕 | Малая полнота | Малое насыщение | app's not attested; «малая полнота» in two works |
| 芒種 | колошение | «полный колос» 〔003-35-67〕 | Колосящиеся всходы | Колошение хлебов | three names; app's is the short form of Агеев's |
| 夏至 | летнее солнцестояние | летнее солнцестояние 〔000-88-82〕 | Летнее солнцестояние | Летнее солнцестояние | app attested |
| 小暑 | малая жара | «малая жара» 〔001-41-26〕 | Малая жара | Малая жара | app attested |
| 大暑 | большая жара | большая (сильная) жара 〔001-01-64〕 | Большая жара | Большая жара | app attested |
| 立秋 | начало осени | «начало осени» 〔009-52-25〕 | Начало осени | Становление осени | app attested |
| 処暑 | конец жары | «окончание жары» 〔009-53-56〕 | Последняя жара | Прекращение жары | three names, the app's a fourth |
| 白露 | белые росы | поэт. белая роса 〔008-79-06〕 | Белые росы | Белые росы | app attested |
| 秋分 | осеннее равноденствие | «осеннее равноденствие» 〔001-34-57〕 | Осеннее равноденствие | Осеннее равноденствие | app attested |
| 寒露 | холодные росы | «холодная роса» 〔001-84-34〕 | Холодные росы | Холодные росы | app attested |
| 霜降 | выпадение инея | «выпадение инея» 〔008-98-88〕 | Появление инея | Выпадение инея | app attested |
| 立冬 | начало зимы | «начало зимы» 〔009-01-71〕 | Начало зимы | Становление зимы | app attested |
| 小雪 | малый снег | «малый снег» 〔006-87-22〕 | Малые снега | Малые снега | both in use |
| 大雪 | большой снег | кн. большой снегопад 〔004-68-76〕 | Большие снега | Большие снега | «большие снега» in two works |
| 冬至 | зимнее солнцестояние | зимнее солнцестояние 〔005-58-91〕 | Зимнее солнцестояние | Зимнее солнцестояние | app attested |
| 小寒 | малые холода | «малые холода» 〔004-68-60〕 | Малые холода | Малые холода | app attested |
| 大寒 | большие холода | сильные холода 〔007-65-80〕 | Большие холода | Большие холода | app attested |

Агеев 2012 calls the four 立 «становление», БЯРС and Еремеев «начало»;
Агеев 2012 p. 231 and Еремеев both begin the series at 立春. The
dictionary's dates are Gregorian approximations and are not used.

### The twenty-eight lunar mansions (二十八宿)

The expert: "there are established translations among the sinologists".
The one full set read is Вяткин's, in three places of the same volume:
the introduction (pp. 34–36, the mansions of the four palaces), the
translation of ch. 27 (pp. 116–123) and the annotated index of
astronomical terms. The set name there is «28 сю», «зодиакальные
созвездия» and, quoting Pannekoek, «лунные станции» (introduction,
pp. 32–33); elsewhere «28 созвездий (или „28 стоянок“, эрши басю)» (П. С.
Чирич, «Изображение планет в ранней китайской живописной традиции…»,
*Вестник культурологии*, 2025, № 2 (113), p. 10, after Кобзев 2009,
p. 97), «семи „стоянок Луны“ (созвездий на эклиптике)» (Н. А. Сомкина,
«Сышэнь — духи-стражи сторон света», *Вестник СПбГУ. Востоковедение и
африканистика*, 2025, т. 17, вып. 2, p. 344), and «двадцать восемь
частей небесной сферы вдоль эклиптики» (БЯРС 〔003-52-85〕). The app's
«лунная стоянка» / «28 стоянок» is attested.

| Term | App now | Вяткин: introduction | Вяткин: ch. 27 | Вяткин: index | Note |
| --- | --- | --- | --- | --- | --- |
| 角 | Рог | Цзюэ «Рог» | «Рог», p. 117 | «Рог», или «Угол» | app attested |
| 亢 | Шея | Ган «Шея» | «Шея», p. 117 | — | app attested |
| 氐 | Основание | Ди «Основа» | «Основа», p. 117 | — | Вяткин «Основа» |
| 房 | Горница | Фан (untranslated) | «Дом», p. 116 | «Дом» | Вяткин «Дом»; «Горница» not found |
| 心 | Сердце | Синь (untranslated) | «Сердце», p. 116; «Душа» in ch. 25, p. 102 | «Сердце», или «Душа» | app attested |
| 尾 | Хвост | Вэй «Хвост» | «Хвост», p. 117 | — | app attested |
| 箕 | Веялка | Цзи «Корзина» | «Корзина», p. 117 | «Корзина» | Вяткин «Корзина» |
| 斗 | Ковш | Доу «Ковш» | «Ковш», p. 122 | «Ковш» | app attested |
| 牛 | Бык | Ню «Бык» | Цянь-ню «Воловод», p. 122 | — | app attested |
| 女 | Дева | Нюй «Дева» | Унюй «Служанка», p. 121 | Унюй-сю «Служанка» (also Сюйнюй, Нюй) | app attested; the full name is «Служанка» |
| 虚 | Пустота | Сюй «Пустота» | «Пустота», p. 120 | «Пустота» | app attested |
| 危 | Крыша | Вэй «Кровля» | «Кровля», p. 120 | — | Вяткин «Кровля» |
| 室 | Стан | Ши «Дом» | Ин-ши «Построенный дом», p. 121 | Ин-ши-сю «Построенный дом» | Вяткин «Дом»; «Стан» not found |
| 壁 | Стена | Би «Стена» | Дун-би «Восточная стена», p. 122 | «Восточная стена», или «Стена» | app attested |
| 奎 | Ноги | Куй «Скипетр» | «Скипетр», p. 119 | «Скипетр» | Вяткин «Скипетр»; «Ноги» not found |
| 婁 | Узы | Лоу «Оковы» | «Оковы», p. 119 | — | Вяткин «Оковы» |
| 胃 | Желудок | Вэй «Желудок» | «Желудок», p. 119 | — | app attested |
| 昴 | Волосатая голова | Мао «Утиное гнездо» | «Утиное гнездо», p. 123 | «Утиное гнездо» (also Лю-сю «Накопление») | Вяткин «Утиное гнездо» |
| 畢 | Сеть | Би «Вилы» | «Вилы», p. 119 | — | Вяткин «Вилы» |
| 觜 | Клюв черепахи | Цзуй «Морда» | Цзуй-хуэй «Морда», p. 119 | Цзуйхуэй-сю «Морда» | Вяткин «Морда» |
| 参 | Три звезды | Шэнь «Звезда заслуг» | «Заслуги», p. 119 | Шэнь-сю «Заслуги» | Вяткин «Заслуги» |
| 井 | Колодец | Цзин «Колодец» | «Колодец», p. 118 | «Колодец» (also «Восточный колодец») | app attested |
| 鬼 | Дух | Гуй «Духи» | Юй-гуй «Духи людей», p. 118 | — | Вяткин «Духи» |
| 柳 | Ива | Лю «Ива» | «Изгиб», p. 118 | «Изгиб», или «Ива» | app attested |
| 星 | Звезда | Цисин «Семизвездие» | Ци-син «Семизвездие», p. 118 | «Звезда», или «Семизвездие» | app attested; «Семизвездие» the fuller |
| 張 | Растянутая сеть | Чжан «Лук» | «Натянутый лук», p. 118 | «Лук», или «Натянутый лук» | Вяткин «Натянутый лук» |
| 翼 | Крылья | И «Крыло» | «Крыло», p. 118 | — | Вяткин singular «Крыло» |
| 軫 | Колесница | Чжэнь «Повозка» | «Колесница», p. 118 | «Повозка», или «Колесница» | app attested |

Of the 28, fifteen of the app's names stand in Вяткин (角 亢 心 尾 斗 牛 女
虚 壁 胃 井 柳 星 軫, and 氐 as «Основа» beside the app's «Основание»);
房, 箕, 危, 室, 奎, 婁, 昴, 畢, 觜, 参, 鬼, 張, 翼 have other names there.
The app's «Горница», «Веялка», «Стан», «Ноги», «Узы», «Волосатая голова»,
«Сеть», «Клюв черепахи», «Три звезды», «Растянутая сеть» were found in
no Russian work read. Only one sinologist's full set was read; whether
the expert means his or another (Кобзев's, Еремеев's in *Духовная
культура Китая*) is a question below. No Russian Japanology was found
that names the mansions as the Japanese almanac prints them.

### 暦注 and its bands

No Russian work read names 暦注, 暦注下段, 中段, 十二直, 選日 or 雑節 as
calendar terms; БЯРС has no entry for 暦注, 十二直, 選日 or 雑節, and gives
中段 and 下段 only in their everyday senses (〔000-23-30〕 «площадка
лестницы», 〔002-73-04〕 «нижняя ступенька; нижняя полка»). 縁日 is the
exception.

| Term | App now | Attested | Note |
| --- | --- | --- | --- |
| 暦注 | «Пометки альманаха» (`about_rekichu`) | none found | the expert's «календарные примечания» is her proposal, not found in print |
| 暦注下段 / 下段 | «нижняя полоса» (`section_kagedan`) | none found as a calendar term | keeps the app's |
| 中段 / 十二直 | «Двенадцать станций» (`section_choku`, `desc_choku_dial`) | none found; the twelve (建 … 閉) as day names found only on fortune-telling sites, not read | keeps the app's |
| 選日 | «Избранные дни» (`section_senjitsu`) | none found | keeps the app's |
| 縁日 | «Дни божеств» (`section_ennichi`) | БЯРС 〔005-63-42〕 «буд. [храмовый] праздник»; А. Ю. Синицын, А. И. Габитова, «О традиционном японском календарном празднике „День Косин“…», *Этнография*, 2023, № 4 (22), p. 237: «календарных храмовых праздников» | the dictionary's word is «храмовый праздник» |
| 雑節 | «Сезонные вехи» (`section_zassetsu`) | none found | keeps the app's |
| 吉日 / 凶日 (the tones) | хороший / плохой день | БЯРС 〔001-65-21〕 «счастливый (благоприятный) день», 〔007-40-18〕 «чёрный (несчастливый) день» | in passing |

The 雑節 one by one, where the dictionary has them (none is in any other
work read but 節分 and 彼岸):

| Term | App now | Attested | Note |
| --- | --- | --- | --- |
| 節分 | Разделение сезонов | БЯРС 〔005-50-51〕 «смена времён года; канун весны»; Степанова p. 124: «дословно переводится как „разделение сезонов“» | app attested |
| 彼岸 | Хиган, неделя равноденствия | БЯРС 〔007-37-14〕 «неделя равноденствия; буд. хига́н» | app attested |
| 彼岸入り / 彼岸明け | Начало хиган / Конец хиган | БЯРС 〔008-09-21〕 «начало недели равноденствия», 〔006-77-49〕 «конец недели равноденствия» | close |
| 社日 | День божества земли | none found (no БЯРС entry; nothing in sinology read) | keeps the app's (K2) |
| 八十八夜 | Восемьдесят восьмая ночь | БЯРС 〔009-03-81〕 «восемьдесят восьмой день (букв. ночь) с начала весны» | the dictionary counts it a day |
| 入梅 | Начало сезона дождей | БЯРС 〔007-77-09〕 «день начала сезона дождей» | app attested |
| 半夏生 | Всходы пинеллии | БЯРС 〔008-36-03〕 «хангэсё (название народного праздника …)»; its sense 2 is the plant «(тж. 三白花) заурурус, Saururus chinensis» | transcription only; the dictionary's plant is not the app's pinellia (半夏) |
| 土用 | Доё, сезон земли | БЯРС 〔008-90-41〕 «доё: последние 18–20 дней каждого времени года» | the transcription is the dictionary's |
| 二百十日 | Двести десятый день | БЯРС 〔008-53-00〕 «двести десятый день от начала весны» | app attested |

### 六曜

| Term | App now | Attested | Note |
| --- | --- | --- | --- |
| 六曜 (the cycle) | рокуё | БЯРС, in each day's entry: «название дня шестидневки по лунному календарю»; М. Н. Корнилов, abstract of F. Coulmas, *Japanische Zeiten* (2000), *Афро-азиатский мир: проблемы цивилизационного анализа*, 2004, p. 127: «шестидневные циклы (рокуё)» | «шестидневка» is the dictionary's word |
| 先勝 | выигрывает первый | БЯРС 〔000-15-26〕 сэнсё: «день, благоприятный для дел»; Корнилов p. 127 «сэнкати» | transcription; no translation of the name in scholarship |
| 友引 | ничья между друзьями | БЯРС 〔004-49-73〕 томобики: «злосчастный день …» | as above |
| 先負 | проигрывает первый | БЯРС 〔005-93-51〕 сэмбу: «день, неблагоприятный для дел» | as above |
| 仏滅 | ничего не выйдет | БЯРС 〔006-80-22〕 буцумэцу: «1) кончина Будды; 2) см. ぶつめつにち», 〔002-29-93〕 «буд. несчастливый день»; Корнилов p. 127 «буцумэцу» | the literal sense in print is «кончина Будды»; the expert's «смерть Будды» only in the popular source below |
| 大安 | великий покой | БЯРС 〔001-97-95〕 тайан: «уст. счастливый (удачный) день»; Корнилов p. 127 «тайан» | as above |
| 赤口 | красный рот | БЯРС 〔004-91-69〕 сякку (赤口日): «несчастливый день» | as above |

A popular witness, not scholarship: Nippon.com, «Рокуё: счастливые и
несчастливые дни японского календаря» (27.10.2025,
https://www.nippon.com/ru/guide-to-japan/cs00041/), glosses the six as
«победа первому», «привлечь друзей», «поражение первому», «смерть
Будды», «Великий мир», «красный рот». Its companion page *Японский
календарь* (25.02.2026, https://www.nippon.com/ru/japan-glances/jg00122/)
glosses the month names in sentences («Месяц цветения дейции», «Месяц
воды», «„Месяц без богов“», «„Учителя бегают“») and the 節気 much as the
table above; it is the only Russian text found that glosses every month.

### 人日の節句 and the other festivals

| Term | App now | Attested | Note |
| --- | --- | --- | --- |
| 人日の節句 | праздник дня людей | БЯРС 〔004-88-77〕 «дзи́ндзицу (один из пяти традиционных праздников госэ́кку, проводится в седьмой день первого месяца …)»; Э. В. Молодякова, «Ритуал в синтоистской традиции», *Ежегодник Япония*, 2008 (read in the HTML text, the PDF's font not extractable): «пяти сезонных праздников госэкку — дзиндзицу, хинамацури, танго-но сэкку, танабата, теесики» | attested only in transcription, «дзиндзицу»; no translation found |
| 五節句 | — | БЯРС 〔006-69-67〕 «пять традиционных праздников»; Молодякова «пяти сезонных праздников госэкку» | for the set |
| 社日 | день божества земли | none found | keeps the app's |
| 重陽の節句 | праздник двойной девятки | БЯРС 〔008-53-71〕 «праздник хризантем»; Васютин p. 37 «девятый день девятой луны (праздник хризантем)»; Н. Н. Изотова, «Напиток богов…», *Вестник ТГУ. Культурология и искусствоведение*, 2020, № 39, p. 27 «праздник, посвященный хризантемам» | the expert's «двойной девятки» (K2) not found in print; «праздник хризантем» in three |
| 七夕 | Танабата | БЯРС 〔007-09-76〕 «„праздник Ткачихи“»; Васютин p. 37 «праздник влюблённых» | the transcription is the expert's (K2) |
| 端午 / 上巳 | праздник первого дня Лошади / Змеи | БЯРС 〔007-35-26〕 «„праздник мальчиков“», 〔006-84-82〕 «праздник девочек»; Степанова p. 128 «Танго-но-сэкку»; Васютин p. 37 «праздник мальчиков», «праздник кукол или праздник девочек» | in passing: the app's literal names not found |
| 十三夜 | тринадцатая ночь, поздняя луна | БЯРС 〔001-69-98〕 «„тринадцатая ночь“» | app attested |
| 旧暦 | Кюрэки | БЯРС 〔000-53-93〕 «старый (лунный) календарь» | in passing |
| 庚申 | Обезьяна Металла ян (косин) | Синицын, Габитова pp. 237, 242: «День Косин», «Год Косин»; БЯРС 〔002-02-30〕 «„год обезьяны“ (по 60-летнему циклу)» | in passing |

### The dossier's band names of question 14

| Name in the dossier | For | Attested | Note |
| --- | --- | --- | --- |
| «двенадцать станций» | 十二直 | none found | keeps the app's |
| «лунная стоянка» | 二十八宿 | «28 стоянок» (Чирич p. 10), «стоянок Луны» (Сомкина p. 344); «лунные станции» (Вяткин pp. 32–33, after Pannekoek); «28 сю», «зодиакальные созвездия» (Вяткин) | attested |
| «нижняя полоса» | 下段 | none found | keeps the app's |
| «избранные дни» | 選日 | none found | keeps the app's |
| «дни божеств» | 縁日 | «храмовый праздник» (БЯРС), «календарные храмовые праздники» (Синицын, Габитова p. 237) | another name in print |
| «сезонные вехи» | 雑節 | none found | keeps the app's |
| «принятие смерти» | 受死日 | none found (no БЯРС entry) | keeps the app's |
| «нисходящий пожиратель года» | 歳下食 | none found (no БЯРС entry) | keeps the app's |
| «Тэнъити на небесах» | 天一天上 | none found (no БЯРС entry for 天一天上 or 天一) | keeps the app's |

So of the expert's "some have established translations", the read works
bear out «стоянка» for the mansions, «сезон» for the 節気, «кончина
Будды» for 仏滅's literal sense, «месяц без богов» for 神無月 and
«храмовый праздник» for 縁日; for the bands of the lower almanac (下段,
中段, 選日, 雑節) and its named days she was right that nothing is found in
Russian.

### Open

- Question: the expert wrote that the twenty-eight mansions have
  established translations among the sinologists. Вяткин's set (Ши цзи,
  vol. IV, 1986) is the one read; is it the one she means, or another
  (Кобзев's tables, Еремеев's or another article of *Духовная культура
  Китая*)?
- Question: is «календарные примечания» for 暦注 attested in a
  published work she can name, or her own proposal?
- Question: for the numbered months, does Japanology prefer «N-я луна»
  (the translators of the chronicles and of Хэйан prose) or «N-й месяц»
  (БЯРС, Садокова) for the 旧暦 page?
- Question: the twelve old month names are translated as a set in no
  work found; does a Russian Japanologist's commentary (to 古今集, 枕草子
  or 日本書紀) translate them, and which etymology did «одной
  этимологии» mean?
- Question: Н. И. Фельдман, «Японский календарь» (*Народы Азии и
  Африки*, 1970, № 4) and В. В. Цыбульский, *Лунно-солнечный календарь
  стран Восточной Азии* (М., 1987), cited in Еремеев's bibliography, may
  name the 暦注 and the 六曜 in Russian; where can they be read?

### Searched and not found

- cyberleninka.ru (its search API, 2026-10-15): «гутюрэки» (0),
  «кюрэки» (0), «дзюнитёку» (0), «28 сю» (0), «шэ жи» (0), «сюкуё»
  (only Трубникова 2023, a sūtra's title), «буцумэцу» (only Корнилов
  2004), «оммёдо календарь», «календарные приметы Японии», «коёми»,
  «сэкку», «госэкку», «дзиндзицу», «муцуки», «каннадзуки», «цзянь чу»,
  «жи шу», «тун шу альманах», «хуанли»: no Russian name for 暦注, its
  bands, 十二直, 選日, 雑節, 社日 or the named days of 下段.
- synologia.ru: the articles «Эр ши ба сю», «Сю», «Цзе ци», «Эр ши сы
  ци», «Шэ», «Шэ цзи», «Цзянь чу», «Жэнь жи», «Тянь и», «Тай и», «Тай
  суй», «Шэнь ша», «Тун шу», «Хуан ли», «Двадцать восемь созвездий»
  are "not yet written"; «Календарь» (Еремеев) and «Гань чжи» (Кравцова)
  exist.
- warodai.ru (БЯРС): no entry for 暦注, 六曜, 十二直, 選日, 雑節, 社日,
  受死日, 歳下食, 天一天上, 八専, 三隣亡, 一粒万倍日, 不成就日, 天赦日,
  母倉, 大明, 往亡, 帰忌, 血忌, 大禍日, 狼藉日, 滅門日, 三箇の悪日, 角宿,
  鬼宿, 亢宿; 中段, 下段, 十死 («смертельная опасность») and 十方暮 («небо,
  со всех сторон обложенное тучами») only in senses outside the
  calendar.
- abirus.ru's copy of Вяткин's index did not load (timeout,
  2026-10-15); the same volume was read at coollib.com.
- The 1989 volume *Календарные обычаи и обряды народов Восточной Азии.
  Годовой цикл* (М., 1989), Фельдман 1970 and Цыбульский 1987: no full
  text found online (WebSearch, 2026-10-15).
- Воркина, Кодама, Саркисова, «Японские календарные системы и их
  влияние на приметы и традиции народа» (*Современная наука… Серия:
  Познание*, 2019, № 12, pp. 5–8; on the 六曜): only the RUDN
  repository's record, no text.
- WebSearch in Russian for the 十二直 (建除), 社日 and 暦注 terms: only
  fortune-telling and travel sites, not read.


## The 暦林問答集's year direction gods: the 八将神 for the year sheet (RD92)

What the 暦林問答集 (RM below; GR the 群書類從 print, MS the manuscript,
as in *K3-R* above) says of the year's eight direction gods, the 八将神 of
the printed almanac's 方位吉凶図: for each, its direction by the year's
branch, what is avoided towards it, what is allowed, and any time limit;
then each against the modern digests. Read 2026-10-31, by eye on the NDL
scans, no model: GR (pid 14488380) img. 11–17 (§6–§15), with img. 41–42
(§31, the four year positions), 47–48 (§46, the five graves) and 50
(§54, the 大將軍's 遊行) beside them; MS (pid 2533201) img. 11–15 (§6–§15)
and 42 (§54) as witness, every passage compared character by character
where GR's reading was doubtful. Each IIIF image fetched at full size
(`https://dl.ndl.go.jp/api/iiif/<pid>/R<7-digit image>/full/full/0/default.jpg`,
with `curl -L`) and read in page crops at about 80 pixels a character.
GR prints 巳 for the stem 己 and 尒 for 爾 throughout; 〔〕 marks a small
double-line note; «云〻» is 云云.

### The passages

#### §6 大歳 (GR img. 11 left page – img. 12 right page; MS img. 11–12)

> 釋大歳第六
> 或問大歳者何也　答曰暦例云大歳者歳星之精降天地之間觀察万物臨見八方故名歳之君慎之者保逆之者亡巡行於十二支也子歳在正北丑歳在丑餘方皆尒十有二年運終而後始其方主歳故為一年之君有福最吉方也更不可犯作凶事殊出軍討敵向之大凶若向此方舉凶事疫病起也

MS: «終而復始» for «終而後始», and «更不可犯向凶事» where GR has «犯作凶事»
(GR's 作 is clear on the scan; both give the same sense).

"The 暦例 says: the 大歳 is the essence of the year star (Jupiter). It
comes down between heaven and earth, surveys the ten thousand things and
looks over the eight directions; so it is called the lord of the year.
Who respects it is kept safe; who goes against it perishes. It goes round
the twelve branches: in a 子 year it is due north, in a 丑 year at 丑,
and the other directions likewise; in twelve years the round ends and
begins again. Its direction rules the year, so it is the lord of one
year, holds blessing and is the luckiest direction. Moreover nothing bad
may be done offending it; above all, to lead out an army and attack an
enemy facing it is greatly bad. If one does bad things facing this
direction, epidemics arise."

#### §8 大將軍 (GR img. 13 right page – left page; MS img. 12 left page – img. 13 right page)

> 釋大將軍第八
> 或問大將軍者何也　答曰新撰陰陽書云大將軍者太白之精天之上客太一紫微宮方伯之神也不居四孟常行四仲以正四方三歳一移百事不可犯〔云云〕其太白西方星金精也降地而三歳之間為方伯之神十有二年運四方終而後始矣金者禁也主裁斷故犯之者必受殃其居礎立柱上棟修造移徙嫁娶塗竈掘井築垣出軍葬埋起土百事犯用之太凶於是大將軍常行四仲以正四方三歳一移〔云云〕以此文在東方者只卯方可忌之寅甲乙辰之四神者無忌之昔者雖有其說先喆之所不用也紫微宮方伯之神也伯長也正也礼云千里之外設方伯〔云云〕在卯者寅甲乙辰四神相兼可忌之餘之方皆尒也今為決後生之疑引舊勘聊記之耳非愚所謂也

The character after «終而後始» (GR img. 13, last column of the right
page) is the same form as the «矣» that closes §11 (img. 15); MS has
«終而復始矣». MS writes «堀井» for «掘井», abbreviates 寅 to a form like
«刀», and reads «寅甲乙辰四神者无忌之旨昔者», with a «旨» GR lacks
("…the purport that the four are not avoided; formerly…").

"The 新撰陰陽書 says: the 大將軍 is the essence of Venus (太白), the high
guest of heaven, the 方伯 (governor of a quarter) god of the purple
palace of Taiyi. It does not stay in the four 孟 [寅巳申亥] but always
goes in the four 仲 [子卯午酉], to set the four quarters right; it moves
once in three years; nothing may be done offending it. Venus is the star
of the west, the essence of metal; it comes down to earth and for three
years is the 方伯 god; in twelve years it goes round the four quarters
and begins again. Metal means prohibition and rules over judgement, so
whoever offends it is sure to meet disaster: laying the foundation stones,
setting up pillars, raising the ridgepole, building and repairing, moving
house, marrying, plastering a hearth, digging a well, building a wall,
leading out an army, burial, breaking ground — any of these done
offending it is greatly bad. Now, since the 大將軍 always goes in the four
仲 to set the four quarters right and moves once in three years, [some
have read] this text [to mean] that when it is in the east only the 卯
direction is to be avoided, and the four 寅, 甲, 乙 and 辰 not. Though
there was such a teaching formerly, earlier sages did not use it. It is
the 方伯 god of the purple palace; 伯 means chief and means to set right;
the Rites say 'beyond a thousand li a 方伯 is set up'. When it is in 卯,
the four 寅, 甲, 乙 and 辰 are to be avoided together with it; the other
directions likewise. I have now cited the old reports briefly to settle
later students' doubts; this is not my own saying."

#### §9 大陰 (GR img. 13 left page – img. 14 right page; MS img. 13 left page)

> 釋大陰第九
> 或問大陰者何也　答曰暦例云大陰鎮星之精歳之皇后也常居歳後之二辰故子歳者大陰在戌丑歳者在亥餘例皆尒大歳皇后移居之方也故悪婦人事也妊者移其方産期犯向凶

MS agrees.

"The 暦例 says: the 大陰 is the essence of Saturn (鎮星), the empress of
the year. It always stays two branches behind the year: so in a 子 year
the 大陰 is at 戌, in a 丑 year at 亥, and the other years likewise. It is
the direction the empress of the 大歳 moves to and lives in; so it
abhors women's affairs. For a pregnant woman to move to that direction,
or to face it offending it at the time of birth, is bad."

#### §10 歳刑 (GR img. 14 right page – img. 15 right page; MS img. 13 left page – img. 14 left page)

> 釋歳刑第十
> 或問歳刑者何也　答曰金匱經云刑凡有三第一衰謝之刑有五謂金木水火土之刑第二制御之刑有十謂十干之刑第三不遜之刑有三謂十二支之刑也今之暦所載之歳刑者謂衰謝之刑制御不遜之兩刑者不載故略之第一云衰謝刑者金對也刑自在西方火猛也刑自在南方木落歸根刑在北方水流皈末而不皈刑在東方土王於四季故天能刑之今按巳酉丑金之位也金以對強之故陽氣入而挫之故巳酉丑之刑自在西方申酉戌之位也寅午戌火之位也火以強猛故陰氣来而挫之故寅午戌之歳刑自在南方巳午未之位也亥卯未木之位也木雖恃榮觀陰氣来而殺之故亥卯未歳刑在北方亥子丑之位也申子辰水之位也水雖恃陰浮之智陽氣往而刑之故申子辰之歳刑在東方寅卯辰之位也土五行之王也天能刑之未丑辰戌土之位也各相刑之未刑丑也戌刑未也辰之刑辰也丑之刑戌也於是金雖對火挫之火雖猛水挫之木雖榮觀陰氣殺之水雖恃智陽刑之金木水火各雖有對猛榮智之德莫不刑之也土五行之王天刑之尚書暦云歳刑者天之陰精水曜精也一名法曹司馬以殺罰為名是五行各一方刑之也夫寒暑推移應時而動不失其節者獨雖無受刑治不可不刑也呂氏春秋云刑罰不可伏於國鞭笞不可廢於家其歳刑者一歳之中受刑殺方也故多禍少福百事不可觸犯之大公兵書云舉事善則天應之以德悪則天應之以刑也

GR prints «對» four times where the sense wants "hard"; MS has «剛» at
each («金剛也», «金以剛強之», «金雖剛», «剛猛榮智»), which is followed in
the English. MS also: «今暦所載之歳刑謂» (no 之, no 者), «西方大猛也» (大
for 火), «辰刑辰也丑刑戌也» (no 之), «獨雖无受刑者治».

"The 金匱經 says: punishments are of three kinds. First, the punishment
of decline, of five: those of metal, wood, water, fire and earth. Second,
the punishment of control, of ten: those of the ten stems. Third, the
punishment of insolence, of three: those of the twelve branches. The 歳刑
that today's calendar prints is the punishment of decline; the other two
are not printed and are left out here. The first says: metal is hard,
its punishment is in the west; fire is fierce, its punishment is in the
south; wood falls and returns to the root, its punishment is in the
north; water flows to its end and does not return, its punishment is in
the east; earth rules the four 季, so heaven can punish it. My view: 巳酉丑
is the place of metal. Because metal is hard and strong, yang breath
enters and breaks it; so the punishment of 巳酉丑 is in the west, the
place of 申酉戌. 寅午戌 is the place of fire. Because fire is strong and
fierce, yin breath comes and breaks it; so the 歳刑 of 寅午戌 is in the
south, the place of 巳午未. 亥卯未 is the place of wood. Though wood
trusts in its flourishing, yin breath comes and kills it; so the 歳刑 of
亥卯未 is in the north, the place of 亥子丑. 申子辰 is the place of water.
Though water trusts in the wisdom of yin floating, yang breath goes and
punishes it; so the 歳刑 of 申子辰 is in the east, the place of 寅卯辰.
Earth is king of the five agents, and heaven can punish it. 未丑辰戌 are
the places of earth, and they punish one another: 未 punishes 丑, 戌
punishes 未, 辰's punishment is 辰, 丑's punishment is 戌. … Of the five
agents none escapes punishment; earth, their king, heaven punishes. The
尚書暦 says: the 歳刑 is heaven's yin essence, the essence of Mercury;
another name is 法曹司馬, named for killing and penalty. So each of the
five agents is punished in one direction. … The 呂氏春秋 says: penalties
may not lie hidden in a state, nor the whip be laid aside in a house. The
歳刑 is the direction that receives punishment and killing within the
year: so it has much misfortune and little blessing, and nothing at all
may be done offending it. The 太公兵書 says: when an undertaking is good,
heaven answers it with virtue; when bad, with punishment."

#### §11 歳破 (GR img. 15 left page; MS img. 14 left page – img. 15 right page)

> 釋歳破第十一
> 或問歳破者何也　答曰暦例云歳破土曜之精大歳所對衝方也一歳之中為大歳見衝破故云破子歳破者在午丑歳破者在未餘例皆尒於是破有輕重故寅申巳亥方破者四孟為五行生也子午卯酉方破者四仲為五行盛壯也丑未辰戌方破者四季為五行衰老也故歳破在寅申巳亥者無咎在子午卯酉者輕凶在丑未辰戌者在衰老無生盛重凶也起土移徙不可犯向之又馬牛之類不可於其方求矣

MS: «子歳者破在午丑歳者破在未», «在丑未辰戌者有衰老无生盛» (有 for GR's
second 在), and «不可於其方来矣» (来, "be brought", for GR's 求, "be
sought"; on MS img. 15 the form is 来).

"The 暦例 says: the 歳破 is the essence of Saturn (土曜), the direction
facing the 大歳 across; within the year it is struck and broken by the
大歳, so it is called 破. In a 子 year the 歳破 is at 午, in a 丑 year at
未, and the other years likewise. Its breaking is light or heavy: the
breaking in 寅申巳亥 is in the four 孟, where the agents are born; in
子午卯酉, the four 仲, where they are at their full strength; in 丑未辰戌,
the four 季, where they decline and age. So a 歳破 in 寅申巳亥 is without
blame; in 子午卯酉 it is lightly bad; in 丑未辰戌, being in decline and
age, without birth or strength, it is heavily bad. Breaking ground and
moving house may not be done offending it by facing it; and horses,
cattle and the like may not be sought (MS: brought) from that direction."

#### §12 歳殺 (GR img. 16 right page; MS img. 15 right page)

> 釋歳殺第十二
> 或問歳殺者何也　答曰暦例云歳殺陰氣尤毒害方謂之殺金曜之精專主斂氣万物滅方也故丑未辰戌方運轉而不居於餘方不吉方也

MS: «歳煞», «謂之煞», and «專主殺无万物滅方也» where GR has «專主斂氣»
(the MS character after 殺 is not certain).

"The 暦例 says: the 歳殺 is the direction where yin breath is most
poisonous and harmful; it is called 殺. It is the essence of Venus (金曜),
rules over the gathering-in of breath, the direction where the ten
thousand things perish. So it goes round the directions 丑未辰戌 and does
not stay in the others; it is an unlucky direction."

#### §13 黄旛 (GR img. 16 right page – left page; MS img. 15)

> 釋黄幡第十三
> 或問黄幡何也　答曰暦例云黄幡羅睺星之精大歳之墓也万物皆有生死故有墓其物皆皈於土常運轉於丑未辰戌方不行餘方主於土色故名黄又幡者旗也其形如樹幡故云幡又五行墓皆以丑未辰戌日為五墓日是主土之故也向其方立門取土不吉餘無咎也

MS: «皆皈於土故常運轉», «立门», «余无咎».

"The 暦例 says: the 黄幡 is the essence of Rāhu (羅睺星), the grave of the
大歳. All things have birth and death, so they have a grave, and all
return to the earth: so it always goes round the directions 丑未辰戌 and
does not go to the others. It rules the colour of earth, so it is called
yellow; and 幡 is a banner, its shape like a banner set up. The graves of
the five agents all fall on 丑未辰戌 days, the five grave days, because
these rule earth. Setting up a gate or taking earth facing that direction
is unlucky; the rest is without blame."

#### §14 豹尾 (GR img. 16 left page; MS img. 15 left page)

> 釋豹尾第十四
> 或問豹尾者何也　答曰暦例云豹尾計都星之精黄幡對向之方也故幡在辰方尾在戌方相對餘歳亦尒其幡尾之指靡形変動而速疾似豹尾之動又豹以有君子之喩故象之馬牛犬之有尾類不可於其方来也餘無妨

MS: «不可於其於来也余无妨» (於 for 方, a copyist's slip).

"The 暦例 says: the 豹尾 is the essence of Ketu (計都星), the direction
facing the 黄幡 across: when the banner is at 辰, the tail is at 戌,
opposite; the other years likewise. The banner's and the tail's
fluttering shapes move and change quickly, like the movement of a
leopard's tail; and the leopard stands as a figure of the noble man, so
it is taken as the image. Horses, cattle, dogs and other tailed beasts
may not be brought from that direction; nothing else is harmed."

#### §15 歳名 (GR img. 16 left page – img. 17 left page; MS img. 15 left page)

> 釋歳名第十五
> 或問歳名何也　答曰尒雅云寅名攝提格之歳格起也万物蒸陽起也卯名單閼之歳閼止也言陽氣推万物而起陰氣盡止也辰名執徐之歳執蟄也徐舒也言伏蟄之物皆散舒而出也巳名大荒洛之歳荒大也言万物熾盛而大落而布散也午名敦牂之歳言万物盛壯也未名協洽之歳協叶和也洽合也申名涒灘之歳涒灘大脩也言万物皆脩其精氣酉名作噩之歳噩落也言万物脩其隨落〔若〕也戌名閹茂之歳閹大也言万物皆大冒也亥名大淵獻之歳淵藏也言万物終亥也大小深窟伏以迎陽也子名困敦之歳困混也敦沌也言陽氣混沌万物垂孽也丑名赤奮若之歳奮起也言陽氣奮迅而起赤陽之色也自攝提格至赤奮若皆十二支名也故曰歳名

Uncertain: «蒸» (艹 over a form ending in 灬; MS «承陽起»), «垂孽»; the
〔若〕 is boxed in GR, an editor's mark.

"The 爾雅 says: 寅 is called the year 攝提格, … 丑 the year 赤奮若; from
攝提格 to 赤奮若 are the names of the twelve branches, hence 'year
names'." (Each name is glossed as a stage of yang breath and the growth
of things.) The section names no direction and no god: it is not a
direction god and gives no direction.

#### Beside them: §31, §46, §54

§31 (GR img. 41 left page – img. 42 right page):

> 釋歳位歳前歳對歳後第三十一
> 或問歳位歳前對後四種何也　答曰陰陽書云四種者皆主五行大歳之位同之子歳者大歳位子也前丑對午也後亥也餘例皆尒也歳位者王者之位歳前公侯之位歳對卿大夫位歳後庶人之位但無吉凶故皆通無妨也

"The 陰陽書 says: the four all rule the five agents and share the
大歳's place: in a 子 year the year's position is 子, the one before 丑,
the one facing 午, the one behind 亥, and the other years likewise. The
year's position is the king's, the one before the lords', the one facing
the ministers', the one behind the commoners'; but they carry no luck or
ill, so all may be passed through without harm." The 歳對, so reckoned,
is the 歳破's place (§11), which §11 calls bad.

§46 (GR img. 47 left page – img. 48 right page), the graves the 黄幡's
"grave of the 大歳" refers to:

> 或問五墓者何也　答曰五行大義云五墓者木生於亥死於午墓於未火生於寅死於酉墓於戌金生於巳死於子墓於丑水生於申死於卯墓於辰土生於卯死於戌墓於辰…

"The 五行大義 says: wood is born at 亥, dies at 午, has its grave at 未;
fire is born at 寅, dies at 酉, grave at 戌; metal born at 巳, dies at 子,
grave at 丑; water born at 申, dies at 卯, grave at 辰; earth born at 卯,
dies at 戌, grave at 辰. …"

§54 大將軍遊行 (GR img. 50 right page – left page; MS img. 42 right page):

> 釋大將軍遊行第五十四
> 或問大將軍遊行者何也　答曰大將軍從甲子日至戊辰日五日遊卯方從戊子日至壬辰日五日入来中宮〔中宮屋内〕從中子日至庚辰日五日出遊午方從庚子日至甲辰日五日出遊酉方從壬子日至丙辰日五日出遊子方每巳日還本所者大將軍云在卯方三歳間云東方也餘方皆尒於是遊行五日之間雖大塞方致修造無咎但遊行方五日之間犯之大凶

GR's «從中子日» is a misprint: MS has «從丙子日», and 丙子 to 庚辰 is the
five days the others have. MS also: «五日出遊卯方», «還本所〻〻者大將軍在卯方者三歳之間云東方也»
("returns to its own place. Its own place: when the 大將軍 is in the 卯
direction, for those three years it is called the east"), «无咎».

"The 大將軍 goes out from 甲子 to 戊辰, five days, to the 卯 direction;
from 戊子 to 壬辰, five days, it comes into the centre (the centre is
inside the house); from 丙子 to 庚辰, five days, it goes out to 午; from
庚子 to 甲辰, five days, to 酉; from 壬子 to 丙辰, five days, to 子. On
each 巳 day it returns to its own place: when the 大將軍 is said to be in
卯 for three years, that is the east; the other directions likewise. So
during the five days of its going out, building and repairing towards
even the direction it blocks is without blame; but offending the
direction it has gone to, during those five days, is greatly bad."

### Each god: its direction, what is avoided, its time

The year's branch decides every god; RM names no stem for any of the
eight (the stem gives only §7's 歳徳). RM does not say where the year
begins for them.

| God | Its star (RM) | Direction by the year's branch (RM) | Section, GR img. |
| --- | --- | --- | --- |
| 大歳 | Jupiter (歳星) | The year's own branch: 子→子 (due north), 丑→丑, … | §6, img. 11–12 |
| 大將軍 | Venus (太白) | One of the four 仲 (子, 卯, 午, 酉), three years in each, round the four in twelve; which years put it where is **not given** | §8, img. 13; §54, img. 50 |
| 大陰 | Saturn (鎮星) | Two branches behind the year: 子→戌, 丑→亥, … | §9, img. 13–14 |
| 歳刑 | Mercury (水曜) | A quarter by the year's triad: 申子辰 → east (寅卯辰); 寅午戌 → south (巳午未); 巳酉丑 → west (申酉戌); 亥卯未 → north (亥子丑) | §10, img. 14–15 |
| 歳破 | Saturn (土曜) | Opposite the year: 子→午, 丑→未, … | §11, img. 15 |
| 歳殺 | Venus (金曜) | Only 丑, 未, 辰 or 戌; which in which year is **not given** | §12, img. 16 |
| 黄幡 | Rāhu (羅睺星) | The 大歳's grave, only 丑, 未, 辰 or 戌; no table (see below) | §13, img. 16; §46, img. 47–48 |
| 豹尾 | Ketu (計都星) | Opposite the 黄幡 (幡 at 辰 → 尾 at 戌) | §14, img. 16 |

As a table for the twelve branches, from RM's own rules where it states
one ("—" where it gives none):

| Year | 大歳 | 大將軍 | 大陰 | 歳刑 (quarter) | 歳破 | 歳殺 | 黄幡 | 豹尾 |
| --- | --- | --- | --- | --- | --- | --- | --- | --- |
| 子 | 子 | — | 戌 | 寅卯辰 (E) | 午 | — | — | — |
| 丑 | 丑 | — | 亥 | 申酉戌 (W) | 未 | — | — | — |
| 寅 | 寅 | — | 子 | 巳午未 (S) | 申 | — | — | — |
| 卯 | 卯 | — | 丑 | 亥子丑 (N) | 酉 | — | — | — |
| 辰 | 辰 | — | 寅 | 寅卯辰 (E) | 戌 | — | — | — |
| 巳 | 巳 | — | 卯 | 申酉戌 (W) | 亥 | — | — | — |
| 午 | 午 | — | 辰 | 巳午未 (S) | 子 | — | — | — |
| 未 | 未 | — | 巳 | 亥子丑 (N) | 丑 | — | — | — |
| 申 | 申 | — | 午 | 寅卯辰 (E) | 寅 | — | — | — |
| 酉 | 酉 | — | 未 | 申酉戌 (W) | 卯 | — | — | — |
| 戌 | 戌 | — | 申 | 巳午未 (S) | 辰 | — | — | — |
| 亥 | 亥 | — | 酉 | 亥子丑 (N) | 巳 | — | — | — |

What RM gives besides, towards a full table:

- **歳刑 in the earth years.** §10's line on the earth branches, «未刑丑也
  戌刑未也辰之刑辰也丑之刑戌也» (未 punishes 丑, 戌 punishes 未, 辰 itself,
  丑 punishes 戌), names one branch for each of 丑, 辰, 未, 戌, each inside
  the quarter its triad gives; RM offers it as the reason earth is
  punished, not as the 歳刑's place.
- **黄幡.** RM calls it the 大歳's grave and §46 gives the graves by agent
  (wood 未, fire 戌, metal 丑, water 辰, earth 辰); §10 gives the agents of
  the triads (巳酉丑 metal, 寅午戌 fire, 亥卯未 wood, 申子辰 water). Read
  together they give 申子辰 → 辰, 巳酉丑 → 丑, 寅午戌 → 戌, 亥卯未 → 未, and
  §14's example (幡 at 辰, 尾 at 戌) fits a 申子辰 year. RM itself never
  joins the two; by the single branch's own agent (寅 wood → 未, 丑 earth →
  辰) the grave would fall elsewhere.
- **The 大將軍's anchor.** §54's "when it is in 卯 for three years, that is
  the east" names the east as one of its stays and no year.

**What is avoided towards each, and what is allowed** (RM's own lists):

| God | Avoided | Allowed, or its grade | Where |
| --- | --- | --- | --- |
| 大歳 | Doing anything bad offending it; above all leading an army against an enemy facing it (greatly bad); bad deeds facing it raise epidemics | The luckiest direction, "lord of the year", holding blessing; who respects it is kept safe | §6 |
| 大將軍 | Everything: laying foundation stones, setting up pillars, raising the ridgepole, building and repairing, moving house, marrying, plastering a hearth, digging a well, building a wall, leading out an army, burial, breaking ground — greatly bad. The avoided arc is the whole quarter: in 卯, the 寅, 甲, 乙 and 辰 directions with it (RM's ruling from the old reports, against a reading that spared them) | During its five-day outings (§54) building towards its own blocked direction is without blame; the direction it has gone to is greatly bad for those five days | §8, §54 |
| 大陰 | Women's affairs: a pregnant woman moving to it, or facing it at birth | — | §9 |
| 歳刑 | Everything ("nothing may be done offending it"); much misfortune, little blessing | — | §10 |
| 歳破 | Breaking ground and moving house facing it; seeking (MS: bringing) horses, cattle and the like from it | Graded: in 寅申巳亥 without blame; in 子午卯酉 lightly bad; in 丑未辰戌 heavily bad | §11 |
| 歳殺 | An unlucky direction, where things perish; no work named | — | §12 |
| 黄幡 | Setting up a gate, taking earth, facing it | "The rest is without blame" | §13 |
| 豹尾 | Bringing horses, cattle, dogs or other tailed beasts from it | "Nothing else is harmed" | §14 |

**Time limits.** Only the 大將軍 has one: three years in each 仲, twelve
for the round (§8); within that, five-day outings fixed by the day's
cycle (甲子 卯, 丙子 午, 戊子 the centre inside the house, 庚子 酉, 壬子 子),
returning on each 巳 day, during which its own direction is free and the
one it visits is greatly bad (§54). The 大歳, 大陰, 歳刑 and 歳破 move with
the year; the 歳殺 and 黄幡 "go round" 丑未辰戌 and stay nowhere else (§12,
§13). No 遊行 is given for the other seven.

### Against the modern digests

The modern side, read 2026-10-31 in the browser:

- the NDL's online exhibition 『日本の暦』, chapter 3, 「干支②方位神」
  (https://www.ndl.go.jp/koyomi/chapter3/s2.html): the 八将神 head the
  almanac and are placed by the year's branch; for each, a notation as an
  old 仮名暦 printed it and a gloss;
- Japanese Wikipedia, 「八将神」 (https://ja.wikipedia.org/wiki/八将神,
  CC BY-SA; facts only), whose table of the twelve years cites 『陰陽道の本』
  (学習研究社, 1994).

koyomi8 and the NAOJ have no page on the 八将神 (*Searched and not
found*); the 高島暦's own text is not online, only its contents, which
list «方位吉凶図・目次», «方位吉凶の説明», «八将神・金神の説明» and «方位の見方と調べ方»
(Kinokuniya's listing of the 令和8年 edition). So the printed almanac's
reckoning is not seen; what follows compares RM with the two digests,
differences stated, not settled.

| God | Wikipedia's table (years 子 … 亥) | Against RM |
| --- | --- | --- |
| 大歳 | the year's branch | Same. |
| 大將軍 | 酉 酉 子 子 子 卯 卯 卯 午 午 午 酉 (亥子丑 → 酉, 寅卯辰 → 子, 巳午未 → 卯, 申酉戌 → 午) | Within RM's rule (the four 仲, three years each); RM gives no anchor year, so the assignment is the digest's only. |
| 大陰 | 戌 亥 子 丑 寅 卯 辰 巳 午 未 申 酉 | Same (two behind). |
| 歳刑 | 卯 戌 巳 子 辰 申 午 丑 寅 酉 未 亥 | Each branch lies inside RM's quarter; RM places the 歳刑 in the quarter, the digest in one branch. For 丑, 辰, 未, 戌 the digest's branch is the one RM's earth line names. |
| 歳破 | 午 未 申 酉 戌 亥 子 丑 寅 卯 辰 巳 | Same (opposite). RM's grading by 孟, 仲, 季 is in neither digest. |
| 歳殺 | 未 辰 丑 戌 未 辰 丑 戌 未 辰 丑 戌 (申子辰 → 未, 巳酉丑 → 辰, 寅午戌 → 丑, 亥卯未 → 戌) | RM: only 丑未辰戌, no rule; the assignment is the digest's only. |
| 黄幡 | 辰 丑 戌 未 辰 丑 戌 未 辰 丑 戌 未 | The triad's grave, as §10 and §46 give when read together; RM does not join them. |
| 豹尾 | 戌 未 辰 丑 戌 未 辰 丑 戌 未 辰 丑 | Opposite the 黄幡, as RM. |

On what is avoided and allowed (NDL's glosses, with the 仮名暦 notation it
quotes; Wikipedia's notes):

- **大歳**: NDL «此方ニむかひて万よし 但木をきらす», all good facing it but
  felling trees; Wikipedia: moving and building good, lawsuits and felling
  bad. RM: the luckiest direction, and nothing bad to be done facing it;
  trees, lawsuits and moving are not named.
- **大將軍**: NDL «ことしまて三年ふさかり», "three years blocked", its
  direction bad; Wikipedia: everything greatly bad. As RM; neither names
  the quarter's width or the 遊行.
- **大陰**: NDL «此方ニむかひてさんをせす», marriage and birth facing it
  bad; Wikipedia: marriage talks and birth. RM: women's affairs,
  pregnancy and birth; marriage is not named.
- **歳刑**: NDL «むかひてたねまかす», bad for everything, ploughing and
  sowing above all; Wikipedia: ploughing. RM: everything; sowing not
  named.
- **歳破**: NDL «むかひてわたましせす ふねのりはしめす», moving house,
  travel and boarding a ship bad, **acquiring livestock good**; Wikipedia:
  moving and travel bad. RM: breaking ground and moving house bad, and
  horses and cattle **not** to be sought (MS: brought) from it — the
  opposite of NDL's gloss on livestock. RM's own §31 calls the facing
  position (the 歳對) harmless.
- **歳殺**: NDL «此方よりよめとらす», no bride taken from this direction,
  marriage and birth bad; Wikipedia: marriage bad, Buddhist rites good.
  RM: unlucky, no work named.
- **黄幡**: NDL «むかひて弓はしめよし», moving earth bad, the first archery
  good; Wikipedia: martial arts good, moving and building bad. RM: a gate
  or taking earth bad, the rest without blame; archery not named.
- **豹尾**: NDL «むかひて大小へんせす くるいもとめす», no urinating or
  defecating facing it, no acquiring livestock; Wikipedia: livestock,
  urinating and defecating. RM: tailed beasts not brought from it;
  urinating and defecating not named.

### Open

- Question 484 ([q0484](questions/q0484.md)): Which years put the 大將軍 in which 仲? The 暦林問答集 (§8,
  §54) gives four 仲 and three years in each, with no anchor; the modern
  table (亥子丑 west, 寅卯辰 north, 巳午未 east, 申酉戌 south) is the
  digests'. Which old text gives the assignment?
- Question 485 ([q0485](questions/q0485.md)): Which old text gives the 歳殺's branch by the year (the modern
  申子辰 → 未, 巳酉丑 → 辰, 寅午戌 → 丑, 亥卯未 → 戌)? The 暦林問答集 §12 gives
  only that it moves among 丑未辰戌.
- Question 486 ([q0486](questions/q0486.md)): Is the 黄幡, "the grave of the 大歳" (§13), the grave of the
  year's triad (as the modern table has it) or of the year branch's own
  agent? The 暦林問答集 states neither; §10 and §46 read together give the
  triad's.
- Question 487 ([q0487](questions/q0487.md)): The 暦林問答集 places the 歳刑 in a whole quarter by the triad
  (§10); the modern table in one branch of it. Does an old text give the
  single branch for the 子, 寅, 卯, 巳, 午, 申, 酉, 亥 years (RM's earth line
  gives it for 丑, 辰, 未, 戌 only, and as an explanation), and does the
  printed 方位吉凶図 shade the quarter or the branch?
- Question 488 ([q0488](questions/q0488.md)): How wide is each god's direction on the printed 方位吉凶図?
  The 暦林問答集 rules for the 大將軍 that 寅, 甲, 卯, 乙 and 辰 are avoided
  together (§8); is that kept today, and for the other gods?
- Question 489 ([q0489](questions/q0489.md)): The 歳破 and livestock: the 暦林問答集 (§11) forbids seeking
  (MS: bringing) horses and cattle from its direction; the NDL's
  exhibition says acquiring livestock there is good. Which does the
  printed almanac say (the paper 高島暦, D12)? And the 暦林問答集's own §31
  calls the 歳對, the same place, harmless; does any text reconcile them?
- Question 490 ([q0490](questions/q0490.md)): Does the printed almanac keep the 大將軍's five-day outings
  (§54) and the freeing of its own direction during them? And when an
  outing goes to the direction it already holds (甲子–戊辰 to 卯 in its
  eastern years), what does the old rule mean?
- Question 491 ([q0491](questions/q0491.md)): Where does the year of the 八将神 begin, 立春 or the new
  year? None of §6, §8–§14 says.
  *Answered 2026-11-14 (inv-c, [q0491](questions/q0491.md)): 立春; the 協紀辨方書 卷34 fixes the year's and month's baleful places once 立春 has passed (歲官交承).*

Doubts in the text, not settled by the two witnesses: §12 GR «專主斂氣»
against MS «專主殺无» (the MS character after 殺 uncertain); §11 GR «求»
against MS «来»; §15 GR «蒸陽起» (the character uncertain) against MS
«承陽起», and «垂孽».

### Searched and not found

- **The NAOJ** (2026-10-31, in the browser): the 暦Wiki's page list
  (https://eco.mtk.nao.ac.jp/koyomi/wiki/list.html) has no page on the
  八将神, the 方位神 or any year direction; its 「暦注」 page names only the
  three bands; the こよみ用語解説 index has nothing on directions. The
  wiki's own search returns the front page.
- **koyomi8.com** (2026-10-31): the 暦注計算 page and its three 「暦注の説明」
  pages, the 「暦と天文の雑学」 index and the 恵方 article (doc_0430) have
  nothing on the 八将神; its only 方位神 articles, 「暦と方位神1・金神」 and
  「暦と方位神2・金神の間日」 (日刊☆こよみのページ, 2009-05-28 and -29), name
  the 八将神 but give no directions (the series stops at two).
- **The other calendar sites** (2026-10-31): rekichu.com's 「暦注とは」 pages,
  takao-hospital.net/koyomi and 神宮館's 「運勢のページ」 have nothing on the
  八将神; the 高島暦 令和8年's text is not online (Kinokuniya's listing
  gives its contents only).
- **The 暦林問答集** §6, §8–§15: no stem rule for any of the eight, no
  anchor year for the 大將軍, no branch rule for the 歳殺, no start of the
  year, no 遊行 but the 大將軍's (§54).


## 金神: which old text gives it, and how the printed almanac reckons it (RD93)

Read 2026-10-31, by eye on the NDL scans, no model. Which old text gives
金神 (konjin, the metal god), its directions by the year's stem, its
遊行 (yugyō, its excursions, when it leaves its seat for a few days) and
what is avoided towards it; whether the 暦林問答集 names it; and the
modern reckoning against it.

**Answer in short.** The 簠簋内伝 is the only old text found that gives
the reckoning: 巻一, §5–§9, read in the 寛永9 (1632) printing and in a
later impression of the 文榮堂 blocks (1919). The 暦林問答集 does not name
金神 anywhere. The 古事類苑 (1909) gathers what the court diaries say of
it from 1093 on, and one of them (玉海, 1173) records the 陰陽道's own
answer: the 金神 taboo is not in the 新撰陰陽書, the office's model, and
the 陰陽道 does not use it. The modern digests give the 簠簋内伝's
遊行 and 間日 unchanged, and a year table that is neither of its two
year tables but a blend of them (below).

### The texts and the scans

- **簠簋内伝, 1632.** 『三國相傳陰陽輨轄簠簋内傳金烏玉兎集』 5巻, catalogued
  «安部博士晴明朝臣 撰», 中野市右衛門, 寛永9 [1632], call number ろ-14,
  NDL **pid 2533009** (https://dl.ndl.go.jp/pid/2533009), 79 images,
  PDM. Cited as **HK1632**. The 金神 sections: img. 15 (§5, §6, §7, the
  start of §8) and img. 16 (the end of §8, §9). The oldest printing found
  in the NDL.
- **簠簋内伝, 1919.** The same title, catalogued «安倍晴明 撰», 田中太右衛門,
  1919.8, call number 特2-1726, **pid 1911335**, 24 images, PDM: 巻上 only,
  its title page «天文博士安部晴明朝臣撰 / 簠簋内傳 / 大阪 前川文榮堂藏»,
  its blocks marked 改正 and 新板 in the margins. Cited as **HK1919**.
  巻第一's table of contents (img. 2) lists: 一 天道神方, 二 歳徳神方,
  三 八将神方, 四 天德神方, **五 金神七殺方, 六 金神七殺之異説事, 七 金神毎月遊行,
  八 金神四季遊行, 九 金神四季間日事**, 十 月塞之方事, 十一 日塞之方事, 十二 時塞之方事,
  十三 三鏡之方事. The 金神 sections: img. 11 (§5–§7) and img. 12 (§7's
  last line, §8, §9).
- **簠簋内伝, «[18--]».** The 文榮堂 impression, pid 1901824 (call number
  VF7-W38): its img. 11 and 12 are the same blocks as HK1919's img. 11
  and 12, line for line; not read separately. Its catalogue date is
  «[18--]» (nineteenth century); the «1800» the search returns is only
  the machine form of that date.
- The catalogue gives no date of composition for the 簠簋内伝; only the
  attribution to 安倍晴明, which is the books' own.
- **古事類苑**, 方技部三, 陰陽道下, 方位吉凶, the article 金神方, pp. 181–185:
  『古事類苑. 方技部２』 (the NDL's volume 2 of the 方技部, which holds 方技部三
  and 四), 神宮司庁, 1909, **pid 897743**, PDM; p. 181 is img. 13 (left
  page), pp. 182–183 img. 14, pp. 184–185 img. 15. Cited as **KJ**. A
  typeset compilation quoting its sources; the quotations below are read
  on KJ's page, not on the diaries' own manuscripts.
- **暦林問答集**, GR (pid 14488380) as in *K3-R* above, and the second
  copy of the same 群書類従 blocks (pid 2559255) and the manuscript MS
  (pid 2533201), for the search.

### 簠簋内伝 巻一 §5: 金神七殺方 (HK1919 img. 11; HK1632 img. 15)

> 五　金神七殺之方
> 甲己歳午未申酉方　　乙庚歳辰巳戌亥方
> 戊癸歳子丑申酉方　　丙辛歳子丑寅卯方
> 丁壬歳寅卯戌亥方
> 右此金神者巨旦大王精魂也七魂遊行而殺戮南閻浮提諸衆生故尤可厭者也

(HK1919, right page of img. 11 to the left page; a small note beside
七魂 reads «金ハ七ツナル故也». HK1632 img. 15, right page: the same
directions, the stems written 庚乙 and 壬丁, and «七魄» with the kana
ハク where HK1919 has «七魂»; no note. HK1632 carries handwritten notes:
beside 丙辛 «午未加テ六方», beside 庚乙 «寅卯加テ六方» (adding 午未, and 寅卯:
six directions), and in the top margin «金神土用ノ遊行 / 四金神土ハ丑未辰戌»,
the second line not read with certainty. They are a reader's, not the
print.)

"The 金神's seven-killing directions. In a 甲 or 己 year, the 午 未 申 酉
directions; in an 乙 or 庚 year, 辰 巳 戌 亥; in a 丙 or 辛 year, 子 丑 寅 卯;
in a 丁 or 壬 year, 寅 卯 戌 亥; in a 戊 or 癸 year, 子 丑 申 酉. This 金神 is
the spirit of King Kotan (巨旦大王); its seven spirits wander about and
slaughter the beings of Jambudvīpa (南閻浮提), and so it is above all to
be shunned." [The note: "because metal is seven."]

### §6: 金神七殺之異説事, the other view (HK1919 img. 11; HK1632 img. 15)

> 六　金神七殺之異説事　此説暦出
> 甲己歳午未申酉　　乙庚歳寅卯辰巳
> 丙辛歳子丑午未　　丁壬歳寅卯戌亥
> 戊癸歳申酉子丑

(HK1632 the same, headed «金神七殺異説之事 六», «此ノ説暦ニ出».)

"The other view of the 金神's seven killings — this view appears in the
calendar(s): 甲己 years 午未申酉; 乙庚 寅卯辰巳; 丙辛 子丑午未; 丁壬 寅卯戌亥;
戊癸 申酉子丑."

The two tables agree for 甲己, 丁壬 and 戊癸 and differ for 乙庚 (§5
辰巳戌亥, §6 寅卯辰巳) and 丙辛 (§5 子丑寅卯, §6 子丑午未). §6's «暦» does not
say which calendars.

### §7: 金神毎月遊行, the excursions by the day (HK1919 img. 11–12; HK1632 img. 15)

> 七　金神毎月遊行
> 甲寅　五日間在南方〔巳午〕
> 丙寅　五日間在西方〔申酉〕
> 戊寅　五日間在中央〔丑未辰戌〕○世間傳云十方塞非也
> 庚寅　五日間在北方〔亥子〕
> 壬寅　五日間在東方〔寅卯〕

(〔〕 small characters under the direction. HK1632 heads it «金神遊行事 七»,
without «毎月», without the small branches and without the note on 十方塞;
a reader has written beside each the last of the five days: 戊午, 庚午,
壬午, 甲午, 丙午.)

"The 金神's monthly excursions. From the 甲寅 day, five days in the south
(巳午); from 丙寅, five days in the west (申酉); from 戊寅, five days in
the centre (丑未辰戌) — what the world hands down, that [then] all ten
directions are blocked (十方塞), is wrong; from 庚寅, five days in the
north (亥子); from 壬寅, five days in the east (寅卯)."

The five starting days are the five 寅 days of the sixty-day cycle, twelve
days apart. The 暦林問答集's 大將軍遊行 (§54, GR img. 50, read for this
comparison) has the same shape on the five 子 days: 甲子 five days east,
戊子 the centre, 丙子 south, 庚子 west, 壬子 north.

### §8: 金神四季遊行, the excursions by the season (HK1919 img. 12; HK1632 img. 15–16)

> 八　金神四季遊行
> 春乙卯〔ヨリ〕五日在東方〔卯〕　夏丙午　五日在南方〔午〕
> 秋辛酉　五日在西方〔酉〕　冬壬子　五日在北方〔子〕

"In spring, from the 乙卯 day, five days in the east (卯); in summer, from
丙午, five days in the south (午); in autumn, from 辛酉, five days in the
west (酉); in winter, from 壬子, five days in the north (子)." HK1632 the
same, without the small branches.

### §9: 金神四季間日事, the free days (HK1919 img. 12; HK1632 img. 16)

> 九　金神四季間日事　又云月金神
> 春丑日　夏申日　秋未日　冬酉日

"The 金神's free days (間日, mabi) by the season — also called the month's
金神: in spring the 丑 days, in summer the 申 days, in autumn the 未 days,
in winter the 酉 days." HK1632 has the heading without «又云月金神».

The section gives the days only; it does not say what may be done on
them. What is avoided towards the 金神 is said only in §5, and only as
"to be shunned above all" (尤可厭).

### What is avoided: the later texts in KJ (pp. 181–182, img. 13–14)

KJ quotes, before the 簠簋内伝, a 「假名暦略註」:

> 金神　正説なし、或説に、庚申の神是を金神といふ、七殺とは、西方純金の氣を主どる方位也、金は殺伐を事とす、其數は七つ也、故に七殺といふ、此方より土を取或造作し、又は土藏を作る等に大に惡し、尤愼ずんばあるべからず、凡金神に、天金神有、地金神有、天金神は陽なるがゆへに其禍輕し、地金神は陰なるが故に其災大に重しといへり、但輕き造作修理等のことは、遊行の内にして苦しからず、雜書に間日を書は誤なり、

"金神: there is no orthodox account. One view calls the god of 庚申 the
金神. 七殺 is the direction ruled by the pure metal breath of the west;
metal's business is killing, its number is seven, hence 'seven killings'.
Taking earth from this direction, building towards it, or building a
storehouse (土藏) is very bad and must be avoided above all. There is a
heaven 金神 and an earth 金神: the heaven one, being yang, brings light
harm; the earth one, being yin, very heavy harm. Light building and
repairs are no trouble during the 遊行. The miscellanies (雜書) that print
free days are wrong."

The NDL catalogue has 『假名暦本名頒暦畧註』 (subtitle «寳暦甲戌元暦»), 塙保己一,
1806 (pid 14487066, 13589337); that this is KJ's «假名暦略註» is likely
from the title, not checked on its scan.

KJ then quotes the 「寛永板大雜書」 (a 大雑書 of the 寛永 era; not identified
in the catalogue):

> 金神七せつの方大にわろき事
> きのえつちのとの年は　むま、ひつじ、さる、とりの方也
> きのとかのえの年は　たつ、いぬの方なり、
> ひのえかのとの年は　とら、う、むま、ひつじの方也、
> ひのとみづのえの年は　とら、う、いぬ、ゐの方なり、
> つちのえみづのとの年は　さる、とり、子、丑の方也、
> 右、此方へこえて在所をたて、家を作り、又は堂作り候へば、七人ころすべし、此方をよく〳〵つゝしむべし、

"The 金神's seven-killing directions are very bad. 甲己 years: 午 未 申 酉;
乙庚: 辰 戌; 丙辛: 寅 卯 午 未; 丁壬: 寅 卯 戌 亥; 戊癸: 申 酉 子 丑. Whoever
crosses into these directions and sets up a dwelling, builds a house or
builds a hall will have seven killed; be very careful of these
directions." Its 乙庚 (辰戌) and 丙辛 (寅卯午未) are neither of the 簠簋内伝's
tables; whether that is the 大雑書's own or KJ's setting is not seen on
KJ's page.

### The court diaries in KJ (pp. 182–184, img. 14–15)

Read on KJ's typeset page; the era dates as KJ prints them, the
Gregorian year added.

- 「後二條關白記」 (the catalogue: 藤原師通著), 寛治七年 [1093] 四月五日:
  «金神七殺方、北方當否相論事、不付兩說、被付左大辨說造作候之由所聞也者、今年者北方吉也»
  — a dispute whether the north was the 金神 七殺 direction that year,
  settled by one official's view so that the building went ahead. The
  oldest dated mention KJ gives.
- 「中右記」, 永久二年 [1114] 四月十二日: «今年金神方在南» — this year the
  金神 is in the south — and the courtier's 方違 (katatagae, the
  detour that breaks a direction taboo) for 45 days at a time: «金神已准大將軍方、有四十五日方違也».
  The same, 八月五日: «於金神忌者、陰陽道雖不知、近代依被忌所申也» —
  "the 金神 taboo: although the 陰陽道 does not know it, it is avoided
  these days, so [the diviner] reported it."
- 「台記別記」, 久安四年 [1148] 十月廿九日: «今明兩年金神在酉、於壞壁定有其忌»
  — this year and next the 金神 is at 酉, and breaking a wall falls under
  its taboo; but if 酉 is a 三白 or 九紫 [direction], that cancels the
  harm, so the 直講 信憲 is to be asked whether it is; a small note after
  his name reads «陰陽道不知之», its sense not settled here.
- 「百練抄」, 保元二年 [1157] 十二月二十三日: «諸卿定申諸道勘申金神方忌可被棄哉否事、件方角、永長定俊眞人依申出、三四代所忌來也»
  — the lords debate whether the 金神 taboo can be dropped; it was raised
  by 定俊眞人 in 永長 [1096–1097] and kept for three or four reigns.
- 「玉海」, 承安三年 [1173] 正月十三日:
  > 余問曰、金神七殺方可憚哉否、如何、申云、更不可忌避、但百忌暦文云、犯一神殺七人云々、因茲賴隆眞人已下、彼家之輩、申可有忌之由、然而陰陽道所不用也、當道之習、以新撰陰陽書爲規模、而金神方忌事、不載彼書、又想如此之諸忌、不可勝計、悉忌避者、何方可造作哉、度々雖有沙汰、遂以被弃了、就中上古、保憲晴明之時、全無此沙汰云々、

  "I asked: is the 金神 七殺 direction to be feared or not? He said: it
  need not be avoided at all. The 百忌暦 does say 'offend the one god and
  seven people are killed', and so 賴隆眞人 and those of his house say
  there is a taboo; but the 陰陽道 does not use it. Our office's custom
  takes the 新撰陰陽書 as its model, and the 金神 direction taboo is not in
  that book. Taboos of this kind are past counting; if every one were
  avoided, in what direction could one build? It has been debated again
  and again and in the end set aside. Above all, in the old days of
  保憲 and 晴明 there was no such talk at all."

KJ's 金神方 article quotes no passage of the 暦林問答集, while its 歳徳方,
八将神方 and 土公方 articles on the same pages quote it.

### The 暦林問答集

Not named anywhere in it. The NDL's own machine text of two copies,
the 群書類従 blocks (pid 2559255, the work on img. 58–112) and the
manuscript (pid 2533201), was searched for 金神, 七殺 and 七煞: no hit; 金
occurs 69 and 67 times, never before 神. That text is the NDL's OCR,
used only to search; the places where 金神 would be expected were read on
GR by eye: §12 歳殺 (GR img. 16), a section that ties a year god to
metal — «歳殺陰氣尤毒害方謂之殺金曜之精專主致氣万物滅方也故丑未辰戌方運轉而不居於餘方不吉方也»,
"the 歳殺 is the direction where the yin breath is most poisonous, called
'killing'; it is the essence of the metal star [Venus] … it turns among
the 丑未辰戌 directions" — a god of the 丑未辰戌 corners, not the 金神's
stem table; and §54 大將軍遊行 and §55 土公 (GR img. 50), the
excursion sections, with no 金神.

### The modern reckoning against it (read 2026-10-31)

- **こよみのページ** (koyomi8.com), «暦と方位神１・金神» and «暦と方位神２・金神の間日»
  (https://koyomi8.com/doc/mlwa/200905280.html, …/200905290.html, the
  issues of 2009-05-28 and -29): the 金神 is the essence of Venus (太白),
  ruling slaughter and war, its direction very bad. By the year's stem:
  甲己 午未申酉; 乙庚 辰巳; 丙辛 子丑寅卯午未; 丁壬 寅卯戌亥; 戊癸 午未申酉.
  The free arrangements: (A) 甲寅–戊午 south, 丙寅–庚午 west, 戊寅–壬午
  the centre ("inside the house"), 庚寅–甲午 north, 壬寅–丙午 east; (B)
  spring 乙卯–己未 east, summer 丙午–庚戌 south, autumn 辛酉–乙丑 west,
  winter 壬子–丙辰 north, spring from 立春 to the day before 立夏 and so
  on; (C) the free days
  spring 丑, summer 申, autumn 未, winter 酉 — "金神の間日" in the narrow
  sense; (D) a lucky god in the same direction overcoming it, by school.
  It notes that A and B contradict each other on such a day as 丙午.
- **Japanese Wikipedia**, «金神» (read the same day): the same stem table
  but 戊癸 子丑申酉; the same A, B and C, B's seasons «立春から春の土用まで»;
  what is avoided: everything, above all moving earth, building,
  repairs, moving house and travel, and «七殺»: seven of the household
  die. It adds 大金神 and 姫金神 by the year's branch, "set up later".
- **古文書ネット** (komonjyo.net/konjin.html, after 伊東和彦『暦を知る事典』,
  2006): the same table as Wikipedia (戊癸 子丑申酉), the same A and B, and
  that the 伊勢暦 and 引札暦 almost always print it; avoided: building
  and earthworks, moving, travel, marriage.
- The NAOJ's 暦Wiki has no page on 金神 (searched).

**Against the 簠簋内伝:**

| Year stem | 簠簋内伝 §5 | §6 «此説暦出» | Today (Wikipedia, 古文書ネット) |
| --- | --- | --- | --- |
| 甲己 | 午未申酉 | 午未申酉 | 午未申酉 |
| 乙庚 | 辰巳戌亥 | 寅卯辰巳 | 辰巳 |
| 丙辛 | 子丑寅卯 | 子丑午未 | 子丑寅卯午未 |
| 丁壬 | 寅卯戌亥 | 寅卯戌亥 | 寅卯戌亥 |
| 戊癸 | 子丑申酉 | 申酉子丑 | 子丑申酉 |

Where §5 and §6 agree, today's row is theirs. Where they differ, today
takes for 丙辛 both (six directions) and for 乙庚 only the two they share
(辰巳): neither text's row. HK1632's reader added 午未 to 丙辛 and 寅卯 to
乙庚 by hand, six directions each, so the 丙辛 union is at least that old
in one reader's hand; the 乙庚 intersection was not found in any old text.
koyomi8's 戊癸 午未申酉 repeats its 甲己 row and stands against the
簠簋内伝, Wikipedia and 古文書ネット; it is stated, not settled. Today's A, B
and C are the 簠簋内伝's §7, §8 and §9 unchanged, with the five days
spelt out. The 大金神 and 姫金神 are not in 巻一's 金神 sections.

**So:** the 簠簋内伝 is the only old text found that gives 金神's
directions, its 遊行 and its free days. The 暦林問答集 does not have it;
the 陰陽道 of 1173 said it was not in its model book and was not used;
the diaries show the courts observing it from 1093. What is to be avoided
towards it is said in the 簠簋内伝 only as "above all to be shunned"; the
later texts name taking earth, building, storehouses and halls.

### Open

- Question 497 ([q0497](questions/q0497.md)): Which of the 簠簋内伝's two year tables (§5, or §6, "which
  appears in the calendars") did the printed almanac of the Edo period
  follow, and where does today's 乙庚 = 辰巳 alone come from, a row
  neither table has?
- Question 498 ([q0498](questions/q0498.md)): Is koyomi8's 戊癸 = 午未申酉 a slip for 子丑申酉, or does some
  printed almanac give it?
- Question 499 ([q0499](questions/q0499.md)): §7 (by the 寅 days) and §8 (by the seasons) can put the 金神
  in two places on the same day (koyomi8's example, a 丙午 day in
  summer). Does the 簠簋内伝 or any old almanac say which wins?
- Question 500 ([q0500](questions/q0500.md)): The 1919 printing says of the 戊寅 days in the centre that
  the world's "all ten directions blocked" is wrong (absent in 1632).
  Does that mean every outer direction is free on those five days?
- Question 501 ([q0501](questions/q0501.md)): What is the 「假名暦略註」 KJ quotes, and is it 塙保己一's
  『假名暦本名頒暦畧註』 (1806)?
- Question 502 ([q0502](questions/q0502.md)): Does the paper 高島暦 (D12) print the 金神's year directions
  with §5's, §6's or the blended table, and does it print the 遊行 and the
  間日?

### Searched and not found

- The NDL catalogue (`ndl.py`, 2026-10-31) for 金神, 金神七殺, 金神遊行,
  大金神, 金神方, «金神 方位 暦», and 金神 with 簠簋, 拾芥抄, 陰陽雑書, 二中暦, 暦林,
  群書類従, 古事類苑, 方忌, 尅: no digitised work older than the 簠簋内伝 of
  1632; 『安部懐中伝暦』 (1642, record R100000094-I212793) has no pid, not
  read; 『大将軍則覧并修法篇金神七殺則覧並修法篇』 (峰本天籟, manuscript, no date,
  no pid), 『文政新刻金神方位重寶記』 (松樹菴, 1824, no pid), 『歳々明方金神八將神方位早繰』
  (no date, no pid) not read; the rest are Meiji almanacs and 方鑑 books.
- The 暦林問答集: 金神, 七殺, 七煞 in the NDL's machine text of pid
  2559255 and 2533201 (pid 14488380 is refused by the NDL Lab API); none.
- The NAOJ 暦Wiki: no page on 金神 (DuckDuckGo, site eco.mtk.nao.ac.jp).
- The rest of the 簠簋内伝 (巻一 after §9, 巻二–五) was not searched for
  further mentions of 金神.


## The daily directions: 天一神's and 日遊神's (RD94)

Read 2026-10-31, by eye on the NDL scans (IIIF images, no model); the
NDL Digital Collections' machine full text used only to find pages.
天一天上 itself (whether today's almanac prints it) stays K4's; this section is the direction of each day and what is avoided
towards it.

**The texts read.**

- **GR**, the 暦林問答集 in the 群書類從 woodblock (pid 14488380; *K3-R*
  above): §43 日遊, img. 46, left page; §53 天一, img. 49 left page to
  img. 50 right page, read again against K3-R's transcription.
- **MS**, the manuscript ちニ-5 (pid 2533201): searched in the NDL's
  machine full text for 違, 方違, 違方, 方忌 and 避 (below), not read.
- **KK**, 『欽定協紀辨方書』 36 卷, «清允祿等奉敕撰», «内府刊朱墨套印», 乾隆6
  (1741) by the catalogue, call number さ-88, NDL pid 2574120 (the
  catalogue's volume [2]), 卷三 義例一, the article 日遊神 with its figure
  (img. 59, left page) and text (img. 60–62); and the 附鶴神圖 heading
  that follows (img. 62). A Qing imperial work.
- **KR**, 『古事類苑』 方技部 (神宮司庁古事類苑出版事務所 編, 神宮司庁,
  [明42] = 1909 by the catalogue), a compendium that quotes older texts
  under their titles: vol. 方技部１, pid 897742, 陰陽道中, the entry
  日遊, pp. 115–116 (img. 62–63); vol. 方技部２, pid 897743, 陰陽道下, the
  entries 天一方 (pp. 177–178, img. 11–12), 方忌 (p. 188, img. 17) and
  方違 (pp. 190–191, img. 18). The quoted works (簾中抄, 拾芥抄, 倭名類聚抄,
  江次第抄, 台記, 頭書長暦, 貞丈雜記) are read only as KR prints them;
  their own editions were not opened, and no date is given for them here
  because none was taken from a catalogue.
- Three popular almanac-books of the Meiji years, for what later
  books made of the two gods: 『独占易学全書』 3冊 (開運館 編, 又間精華堂,
  明34 = 1901), pid 760755, img. 19–20 (pp. 32–34, 家相鑑定法); 『永代万暦大雑書』
  (手塚貞彦 編, 松田文書堂, 明16 = 1883), pid 759984, img. 48 (p. 28);
  『万暦大雑書三世相大全 : 明治新刻』 (塚田為徳 編, 文江堂, 明17 = 1884), pid
  760747, img. 19 (p. 10).
- The digests, in the headed browser: koyomi8.com, 「暦注の説明（その２）」
  (https://koyomi8.com/sub/rekicyuu_doc02.html), 「方塞がり（かたふたがり）と方違え（かたたがえ）」
  (日刊☆こよみのページ 2011/12/18, https://koyomi8.com/doc/mlwa/201112180.html)
  and 「天一天上と塞がり」 (2011/12/19, https://koyomi8.com/doc/mlwa/201112190.html);
  NAOJ 暦Wiki 「暦注」 (https://eco.mtk.nao.ac.jp/koyomi/wiki/CEF1C3ED.html,
  last modified 2022-07-25).

### 天一神: what is avoided towards it

**GR §53, img. 50, right page, the last four columns** (read again on the
scan; it agrees with K3-R's text):

> 其天一遊行方角百事犯向之大凶戰鬪向之弩弓折産乳向之死傷尤大凶東北維艮方正東卯方也餘倣之

"In the direction where 天一 wanders, anything done facing it is very
bad: in battle facing it the crossbow breaks; in childbirth facing it
there is death and harm, worst of all. The north-east corner is the 艮
direction, due east the 卯 direction; the rest after this pattern."

The section ends there. **The 暦林問答集 has no word on a 方違え, the
changing of direction**: §53 names the harm of facing 天一's direction
and no remedy; the machine full text of MS has 違 four times (the
preface, «天数不違»; §17; and twice in a passage on day and night), none
of them on directions, and no 方違, 違方 or 方忌; 避 (seven times) is
used for the birth room in §43, the 下食 hour in §52 and the earth god's
place in §55, never for 天一. (The machine text was not checked against
the scan beyond these hits' snippets: a reading of the whole manuscript
might still find a word it missed.)

**The 天一 entry of KR (方技部２, 陰陽道下, p. 177, img. 11, left page)**
quotes, before the 暦林問答集's §53:

> 〔簾中抄下方違附土忌〕天一〈五日づゝふたがる〉乙卯の日より、五日は卯のかたにあり、卯といふは東なり、そののちしだいにめぐる、こよみにつきたり、そなたにとゞまらず、大かたいむことも、大將軍の方のごとし、

"The 簾中抄 (book 2, 'changing direction, with the earth taboos'): 天一
— it blocks five days at a time. From the 乙卯 day, for five days, it is
in the 卯 direction; 卯 means east. After that it goes round in order;
the almanac carries it. One does not stay [the night] in that direction;
what is avoided is in general as for the direction of 大將軍."

> 〔倭名類聚抄二神靈〕天一神〈和名、奈加加美〉百鬼經云、天一神、天女化身也、

"The 倭名類聚抄: 天一神, in Japanese *nakagami*; the 百鬼經 says 天一神 is
a heavenly woman's transformation body."

So in the 簾中抄 as KR prints it, the course was in the almanac
(«こよみにつきたり»), and the thing avoided is staying overnight towards
it, with the rest "as for 大將軍". Its "five days at a time", starting
at 乙卯 in the east, is not the 暦林問答集's six days in each corner
from 己酉.

**KR, p. 176, img. 11, right page**, the 拾芥抄 on how far "the direction"
reaches:

> 〔拾芥抄下末方角〕天一太白方事　件方可忌正方一辰也、假令十丈者、以一丈五尺六寸六分爲正方、此外非忌限、大將軍王相諸禁忌方角皆同之、天一太白自大將軍王相八卦忌方重可忌避、是件大將軍方等日數久之故也、見保憲勘文之由、宗明朝臣所談也、

"The 拾芥抄: on the directions of 天一 and 太白. In that direction what
is to be avoided is the true direction, one branch [of the twelve]: if
the distance is ten 丈, then 1 丈 5 尺 6 寸 6 分 is the true direction;
outside it is not within the taboo. The directions of 大將軍, 王相 and
the other taboos are all the same. 天一 and 太白 are to be avoided more
strictly than the taboo directions of 大將軍, 王相 and the 八卦, because
those last many days; 宗明 朝臣 said this is in 保憲's report."
(«自» read as "than"; the sentence could also be taken otherwise.)

**KR, p. 178, img. 12, right page**: the course itself, as the 江次第抄
gives it for the New Year's 四方拜, agrees with the 暦林問答集's:

> 〔江次第抄正月〕四方拜〈略〉天一　己酉至甲寅六日在艮方、乙卯至己未五日在卯方、庚申至乙丑六日在巽方、丙寅至寅午五日在午方、辛未至丙子六日在坤方、丁丑至辛巳五日在酉方、壬午至丁亥六日在乾方、戊子至壬辰五日在子方、癸巳至戊申十六日在天上、天一在天上之時、向乾拜之、爲秘事也、

"天一: 己酉 to 甲寅, six days, in the 艮 direction; 乙卯 to 己未, five, 卯;
庚申 to 乙丑, six, 巽; 丙寅 to 庚午 (printed «寅午»), five, 午; 辛未 to
丙子, six, 坤; 丁丑 to 辛巳, five, 酉; 壬午 to 丁亥, six, 乾; 戊子 to 壬辰,
five, 子; 癸巳 to 戊申, sixteen days, in heaven. While 天一 is in heaven,
one bows towards 乾: this is a secret matter." And the diary 台記 (same
page): «久安六年十二月二十八日庚午、自冷泉參東三條、〈略〉是夜須留宿、而依天一方歸冷泉»
— he should have stayed the night at 東三條, but went back to 冷泉
because of 天一's direction. 庚午 is the fifth day of 丙寅–庚午, 天一 in
the south.

**KR, p. 188, img. 17, right page**: what is done when one cannot keep
out of 天一's direction for the night:

> 〔拾芥抄上本諸頌〕方塞夜誦〈天一神角六方五、謂之誦〉大威德功德自在通王佛〈天一神方塞夜、禮拜誦十反、卽無咎、〉又內典華嚴經文云、件誦云、迷故三界常　悟故十方空　本來無東西　奈所有南北〈已上謂之天一神頌〉

"The 拾芥抄, the verses: the verse for a night with the direction
blocked (天一神, six in a corner, five on a side; this is called the
verse). 'Buddha 大威德功德自在通王' — on a night when 天一神 blocks the
direction, bow and recite it ten times, and there is no harm. Also from
the 華嚴經: 'Deluded, the three worlds are fixed; awakened, the ten
directions are empty; from the first there is no east or west; what
south or north is there?' — this is called the 天一神 verse."

### How a 方違え is made

**KR, 方違, p. 190, img. 18, right page**, from the 貞丈雜記:

> 〔貞丈雜記十六神佛〕一方違と云は、たとへば明日東の方へ行かんとおもふに、東の方其年の金神に當ル歟、又は臨時に天一神、太白神などに當り、其方へ行ば凶しと云時は、前日の宵に出て、人の方へ行て、一夜とまりて、明日其所より行けば、方角凶しからず、物まいる方へ行也、方角を引たがへて行く故、方違と云也、

"A 方違え is this: if one means to go east tomorrow, and the east falls
on that year's 金神, or for the time being on 天一神, 太白神 or the like,
so that going that way is bad, then one leaves on the evening before,
goes to someone's house [in another direction], stays one night, and
the next day sets out from there: then the direction is not bad. One
goes [first] the other way; because the direction is turned aside, it
is called 方違." («物まいる方へ行也» and the small note after «方違と云也»
are not read with certainty on the scan.)

The same page, the 簾中抄 on 大將軍 (the eight generals are RD92's): its
方違え is a night away from home before the 節分 and one night in
forty-five elsewhere, «方違のことは、節分のまへの夜より、我家に、一夜もとゞまらず、又人の家もしは我家なれど本所にあらざるところにては、四十五日に、一夜[たがふべきなり]»;
and **p. 191, img. 18, left page**, the 拾芥抄 on the night itself:

> 〔拾芥抄下末方角〕〈略〉方違所、過亥時、畢可還、不得至天明云〈光平說、一夜方違、次日歸本所〉

"At the place of the 方違え, once the hour of the boar is past one may
go back; one need not stay till dawn (光平's view: a one-night 方違え,
and back home the next day)."

So the old texts KR prints make the 方違え one night spent away, in a
house that lies in another direction, before setting out; for 天一神
the 拾芥抄 also gives a verse recited ten times on a night when the
direction cannot be avoided. Neither is in the 暦林問答集.

### 日遊神: where it is when it is not in the house

**GR §43, img. 46, left page** (read again on the scan; K3-R's text
stands, «巳酉» on the block for 己酉 and «戊巳» for 戊己, the 巳/己 of
this print):

> 自癸巳日至巳酉日十七日在屋内又戊巳日居屋舎内餘日皆運轉八方今暦所載者只在屋舎内耳八方遊行者皆略之

"From 癸巳 to 己酉, seventeen days, it is inside the house; on 戊 and 己
days too it dwells in the house; **on the other days it goes round the
eight directions**. What the almanac of today carries is only its
being in the house; its wandering in the eight directions is all left
out."

The 暦林問答集 names the wandering and gives no course: the almanac of
1414 already left it out.

**KK 卷三 義例一 日遊神, img. 60, right page.** The Qing almanac's handbook
quotes the 曆例 and then argues:

> 曆例曰癸巳至丁酉日在房内北戊戌己亥日在房内中庚子辛丑壬寅日在房内南癸卯日在房内西甲辰至丁未日在房内東戊申日又在中己酉日出遊四十四日遊神所在之方不宜安產室掃舍宇設牀帳其義未明
> 今按日遊神載於時憲書明代承元授時曆即有之其前則莫可考矣曆例曰其義未明自來未有爲之說者然俗所遵信南方民俗又有所謂鶴神方者出行忌抵向之

"The 曆例: from 癸巳 to 丁酉 it is in the north of the room; on 戊戌 and
己亥 in the middle of the room; 庚子, 辛丑, 壬寅 in the south; 癸卯 in the
west; 甲辰 to 丁未 in the east; on 戊申 in the middle again; on 己酉 it
goes out and wanders for forty-four days. In the direction where the
wandering god is, it is not fitting to set up a birth room, sweep the
house or put up bed curtains; the reason is not clear.
Note: 日遊神 is printed in the 時憲書 [the Qing almanac]; the Ming, which
took over the Yuan's 授時曆, had it already; before that it cannot be
traced. The 曆例 says its reason is not clear, and nobody has explained
it. But what common people believe — in the south the folk also have
what they call the direction of 鶴神, which one avoids facing when
setting out."

**Img. 60, left page**, the 鶴神's course, from 婁元禮's 田家五行 as KK
quotes it: «鶴神己酉日下地東北方乙卯轉正東庚申轉東南丙寅轉正南辛未轉西南丁丑轉正西壬午轉
[img. 61] 西北戊子轉正北癸巳上天» — 己酉 down to earth in the north-east,
乙卯 east, 庚申 south-east, 丙寅 south, 辛未 south-west, 丁丑 west, 壬午
north-west, 戊子 north, 癸巳 up to heaven: the 暦林問答集's course of 天一,
day for day. KK's own count on the same page: six days in a corner,
five on a side, «凡居四維則六日而去居四正則五日而去».

**Img. 61, right page**, KK's conclusion:

> 今紬繹之暗與日遊神相應蓋日遊神以癸巳日在室共十六日至己酉日而出遊四方共四十四日鶴神以癸巳日上天亦共十六日至己酉而下地巡歷四方亦共四十四日此以爲在室則彼以爲在天其在四方則同此四十四日也

"Drawing it out now, it tallies closely with 日遊神: 日遊神 is in the
room from 癸巳, sixteen days in all, and on 己酉 goes out and wanders the
four quarters, forty-four days in all; 鶴神 goes up to heaven on 癸巳,
also sixteen days, and on 己酉 comes down to earth and goes round the
four quarters, also forty-four days. Where the one is said to be in the
room, the other is said to be in heaven; in the four quarters it is the
same forty-four days."

**Img. 62, left page:**

> 故室中之象似之而細區其方仍始自北由北而南而西而東即日遊神所在之方也安產室安牀則不宜抵向日遊神出行則不宜犯鶴神總以其爲陰煞之氣故忌之也

"So the room's figure resembles it, and divides its directions finely,
again from the north: from the north to the south, the west and the
east — these are the places of 日遊神. When setting up a birth room or a
bed, do not face 日遊神; when setting out, do not offend 鶴神: both are
avoided because they are the breath of yin killing." (It then takes
the name 鶴 for a corruption of 噩, «意者鶴爲噩字之訛», and the god for
something like 金神, «噩神猶金神歟».)

So the one old text read that gives 日遊神 a course outside the house
is KK, a Chinese handbook of 1741, and it gives it by **identifying**
the outside course with 鶴神's, which is 天一's course of the 暦林問答集;
its own source, the 曆例, says only "forty-four days out" and "the
reason is not clear". KK's sixteen days in the room (癸巳–戊申, with a
place in the room for each day) are not the 暦林問答集's seventeen
(癸巳–己酉) and every 戊 and 己 day.

**The Japanese house positions: KR 方技部１, 日遊, p. 115 (img. 62, left
page) to p. 116 (img. 63, right page)**, after the 暦林問答集's §43:

> 〔頭書長暦上〕天一神遊行ノ方ハ、万事ニ凶ベシ、就中此ノ方ニ向テ、具ヲ立テ、敵ヲ追、對決、臨產、殺生ニキラフナリ、本文ニ產婦遁家臨產ノ時、常宅ヲノガレテ產屋ヘ入ル折節、天一遊行ノ方ニ向テ行座スルコトヲ凶義ナリ、サテ天一天上シ玉フハ、癸巳ヨリ戊申マデ十六日ノアイダナリ、此內ニハ、方角ノ祟リハナケレドモ、天一ノ臣下、日遊神、娑婆ニ下リテ、人家ヲ塞グ故ヘ、家內ニ於テ其所座ノ方ヲバ不可汚、總而不淨騒動ノ義ニ凶也、
> 日遊神、民家ニ於テ所座ノ方、
> 癸巳ヨリ五日ノ間ハ家內ノ北方　戊戌ヨリ二日ノ間ハ同中央　庚子ヨリ三日ノ間ハ同南方　癸卯一日ハ同西方　甲辰ヨリ四日ノ間ハ同東方　戊申一日ハ同中央　以上十六日ノ間ハ天一天上也、

"The 頭書長暦: the direction where 天一神 wanders is bad for everything;
above all, facing it one avoids setting up arms (具, read *tsunae*),
pursuing an enemy, a confrontation, childbirth and killing. The main
text means that a woman who leaves her usual house to give birth in a
birth hut must not go and sit facing the direction where 天一 wanders.
天一 is in heaven sixteen days, from 癸巳 to 戊申; in these there is no
curse of direction, but 天一's servant 日遊神 comes down to the world and
blocks the houses of men, so inside the house the place where it sits
must not be soiled; any impurity or commotion is bad. Where 日遊神 sits
in a commoner's house: five days from 癸巳, the north of the house; two
days from 戊戌, the middle; three days from 庚子, the south; 癸卯, one
day, the west; four days from 甲辰, the east; 戊申, one day, the middle.
These sixteen days are 天一天上."

The 頭書長暦's places in the house are KK's places in the room, day for
day; it says nothing of where 日遊神 is on the other forty-four days.

**The Meiji almanac-books** say the same and no more: 日遊神 is 天一神's
servant, «天一神の臣下に日遊神と申すあり天一天上の間は日遊神地を守る此神人間の家に住する神にて不淨を嫌ふにより天一天上十六日の間は家の内とりわけ掃淨め清淨にすべし»
(独占易学全書, img. 19, right page, p. 32: "during 天一天上 日遊神
guards the earth; it lives in men's houses and hates impurity, so for
the sixteen days the house above all is to be swept and kept clean"),
and the 永代万暦大雑書 of 1883 (img. 48) has the same wording (compared on the whole page, not word by word); the 1884
大雑書 (img. 19) words it otherwise («天一天上十六日の間ハ家内を掃除し万事清浄にすべし»,
read in a cursive print, not with certainty word by word). These books
turn the 暦林問答集's «此日勿掃屋舎内», "do not sweep inside the house",
into "sweep it clean" (the modern reading found in K3-R's *Open*), and
none gives 日遊神 a course outside the house.

The same books give 天一神's course with five days in each direction
from 庚戌: «天一神地を巡る方角は庚戌日より甲寅日まで五日が間艮の方にあり乙卯日より己未日まで五日が間東にあり庚申日より甲子日まで五日が間巽にあり余は次の圖にてしるべし»
(独占易学全書, img. 19, left page, p. 33; its figure, p. 34, img. 20,
is an empty frame with the caption «天一神方位圖» and the warning «此方に向ひ万つゝしむべし軍を出せば弓をれ産をすれば死す其余談合かけ合ことゞ皆調はず»
— "facing it be careful in everything: lead out an army and the bows
break, give birth and die; any other talk or bargaining all fails");
the 1884 book has «庚戌の日より甲寅の日まで五日艮にあり乙卯日より己未の日まで東にあり»
and in its figure «丙寅より庚午迄五日» for the south (its other labels
not read with certainty). Five days from 庚戌 in the north-east and
from 庚申 in the south-east are the 暦林問答集's six from 己酉 and from
庚申 with a day lost; eight times five is 40, not 44, and the books do
not say where the other days go. A difference stated, not settled.

### Whether today's almanac carries either daily

- **The old texts.** The 暦林問答集 (1414): the almanac of its day
  printed 日遊's days in the house and left out its course
  («今暦所載者只在屋舎内耳»). The 簾中抄 as KR prints it: 天一's course
  «こよみにつきたり», the almanac carried it. KK (1741): 日遊神 is
  printed in the Qing 時憲書.
- **koyomi8**, 「暦注の説明（その２）」: 天一天上 among the 選日, «方角に関する禁忌を生み出す天一神が天上に去る為、方角に関する禁忌が無くなる期間と考えられた。「方違え」の多くは地上に天一神が在る場合の方角の禁忌を避けるもの。»
  (天一神, which makes the direction taboos, goes to heaven, so the
  taboos lapse; most 方違え were to avoid the taboo of 天一神 on earth).
  「天一天上と塞がり」 gives the course with the 暦林問答集's dates (己酉
  NE 6 … 戊子 N 5) and calls 天一神 «十二神将の主将で、中神（なかがみ）»,
  the chief of the twelve generals; it says the site's own day data
  marks «天一天上の終わり», nothing of a printed almanac's daily
  direction. 「方塞がりと方違え」: the 方違え as a night in another's
  house in another direction, later shortened «泊まらないといけない　→　行くだけでいい　→　いったふりだけでいい».
  Neither page names 日遊神.
- **The NAOJ 暦Wiki** 「暦注」 page has none of 天一, 日遊, 方違, 方位,
  方角 or 選日.
- So the digests read say nothing on whether today's printed almanac
  shows the day's 天一神 direction or 日遊神 outside the house; the
  paper 高島暦 (D12) is still what settles it.

### What the readings would rest on

- 天一神's daily direction: the 暦林問答集's §53 course (己酉 NE six days,
  乙卯 E five, 庚申 SE six, 丙寅 S five, 辛未 SW six, 丁丑 W five, 壬午 NW
  six, 戊子 N five; 癸巳–戊申 in heaven), the 江次第抄 the same; avoided
  towards it: "anything done facing it", battle, childbirth (§53); in
  the 頭書長暦 also pursuing an enemy, a confrontation and killing; in
  the 簾中抄 staying the night in its direction.
- The 方違え: not in the 暦林問答集; in the texts KR quotes, a night
  spent in a house in another direction before setting out (貞丈雜記,
  簾中抄), one may go home after the hour of the boar (拾芥抄); for a
  night that cannot be avoided, the 天一神 verse ten times (拾芥抄).
- 日遊神 outside the house: no Japanese text read gives a course; the
  暦林問答集 says it goes round the eight directions and the almanac
  leaves this out; only KK (Chinese, 1741) gives one, and only by
  equating it with 鶴神's, which is 天一's.

### Further printed books on 日遊, 大將軍 and 六畜 (inv-c, 2026-11-16)

Found by the NDL Lab full-text search (`lab.ndl.go.jp/dl/api/book/search?keyword=日遊神`)
and read as the NDL's machine text (`fulltext-json/<pid>`, page = frame
number), except where an image is named. Machine text only unless said.

- **Sixteen days in the house, none of 戊 and 己, in every later book.**
  『除災招福神秘開運法』 (高島易断所, 神宮館, 1924; pid 922749, frame 83, 第七項
  «天一天上、日遊神の吉凶日»): 天一神's heaven is «癸巳の日から戊申の日まで»,
  «十六日», 日遊神 «人間の家に住して不淨を忌むこと甚だしい», to be swept clean
  in these days; then the course «己酉の日から … 四十四日の間は四方を巡る»
  (five days each from 乙卯 E, 乙亥 W, 乙丑 S, 乙酉 N, 庚辰 NW, 庚戌 NE, 庚申 SE,
  庚午 SW). The OCR of the ruby text is broken; the figures are those of the
  parts that read cleanly. Same sixteen days and house places (北 五日, 中央
  二日, 南 三日, 西 一日, 東 四日, 中央 一日): 『通俗観相易占大鑑』 (石龍子, 栄文堂,
  1920; pid 925151, frames 48–49), 『鴻池信託寶鑑』 (1928; pid 2535588,
  frame 26), 『家庭寶鑑』 (pid 2535587, frame 30), 『方位細鑑』 (和佐化竜, MS,
  享和頃; pid 2541333, frames 66–67: «癸巳日ヨリ天上シテ … 日遊神地ニ下ツテ
  人間ノ室宅ノ中ニ居ス», 癸巳 北 5, 戊戌 中央 2, 庚子 南 3, 癸卯 西 1, 甲辰 東 4,
  戊申 中央 1), 『民家日用廣益秘事大全』 (1851 print; pid 2555511, frame 27:
  «癸巳の日より天にのぼり戊申の日下り給ふなり此十六日の間を天一天上とは
  いふなり»). None has seventeen days or a 戊・己 rule; the 暦林問答集's
  «又戊巳日居屋舎内» (§43) is found in none of them. Searched for a 戊己
  clause with 日遊 in these eight books: none.
- **Whether the almanac prints it.** 『除災招福神秘開運法』 frame 56 says
  of the 八將神 and 天一神: «舊曆のうちに昔から之れを記されてある» (the old
  almanacs have long recorded them). No book says what a 高島暦 of its own
  year printed against each day; the paper almanac is still the only source
  for q496.
- **大將軍's width (q488).** 『方位細鑑』 (pid 2541333, frames 53–55) keeps the
  old wide rule as the book's own «正説»: 大將軍 is to be avoided in «二干三支»,
  quoting 安倍晴道's 三鏡暦 «凡ソ大将軍ハ可レ忌二千三支 … 東方ノ之甲乙ノ方也
  三支寅卯辰ノ之方也», and saying «此伝拾芥抄ニモ抜セリ»; it names 的殺 (the
  seat), 対殺 (opposite) and their 前殺 and 後殺, four branches in all, and
  says that during a 遊行 only 的殺 and 対殺 are to be deeply avoided and
  the two stems and the 前殺 and 後殺 need not be. Later books give the
  seat as one branch: 『除災招福神秘開運法』 frame 61: 大將軍 in 子 卯 午 酉,
  «三年塞り», 寅卯辰 three years in the 亥子丑 side (a table by years), no
  stems; 『独占易学全書』 (pid 760755, frame 26): the table of 大將軍's
  direction by year, one branch. So the wide rule is in a book of about
  1801–04 as the author's own, and the 1901–1924 books keep a single
  branch (with the 3-year stay).
- **六畜 (q625).** 『独占易学全書』 (1901; pid 760755) page 32 of the book,
  frame 40, read on the image (IIIF R0000040): «(豹尾)は黄幡対沖に居し変動
  すること豹尾の動くに似たり此方に向て屎尿すること莫れ又六畜を求むべから
  ず», and «(死符)死符は是旧歳破とし病符は旧大歳とす共に百事忌むべし».
  The livestock ban stands with 豹尾, as in the Chinese rows; 歳破 has none.
  This shows the Japanese almanac handbook of 1901 with the livestock at
  豹尾 and does not explain the 暦林問答集's clause at 歳破.
- **金神's two 遊行 (q499).** 『通俗観相易占大鑑』 (1920; pid 925151, frame 61):
  one table, by season, from a 寅 day: spring 甲寅–戊午 S, summer 丙寅–庚午 W,
  autumn 庚寅–甲午 N, winter 壬寅–丙午 E, and a fifth line 戊寅–壬午 for
  the 土用 whose direction the OCR lost;
  the 遊行 is to be avoided too. 『除災招福神秘開運法』 frame 61 gives the
  金神 as the 年塞り, the 月塞り and, for the day, 天一神's; no second
  list by the day's stem and no case where two meet. 『方位細鑑』 frame 54
  says that where 大將軍's 的殺 and the 金神's curse coincide, the book
  marks the 大將軍 and does not treat the 金神 («金神ハ説サス»).

### Open

- Question 492 ([q0492](questions/q0492.md)): the 暦林問答集 keeps 日遊 in the house seventeen days, 癸巳 to
  己酉, and on every 戊 and 己 day besides; the 曆例 (in the 協紀辨方書)
  and the 頭書長暦 keep it sixteen days, 癸巳 to 戊申, with a place in the
  house for each day and nothing of 戊 and 己. Which does an onmyōdō
  practitioner follow, and does the printed almanac mark the 戊・己 days
  as 日遊 days?
- Question 493 ([q0493](questions/q0493.md)): is 日遊神's course outside the house, on the forty-four days,
  reckoned in Japan at all? The 協紀辨方書 makes it 鶴神's, which is 天一's;
  the 暦林問答集 says only that it goes round the eight directions. Is
  there a Japanese reckoning, or is the day's 日遊神 only "in the house
  or not"?
- Question 494 ([q0494](questions/q0494.md)): the 簾中抄, as 古事類苑 prints it, has 天一 block "five days
  at a time" from 乙卯 in the east, and the Meiji 大雑書 have five days
  each from 庚戌 in the north-east; the 暦林問答集 and the 江次第抄 have
  six days in each corner from 己酉. Is the five-day count a different
  reckoning, or a shortening of the same?
- Question 495 ([q0495](questions/q0495.md)): the 拾芥抄's sentence «天一太白自大將軍王相八卦忌方重可忌避»:
  are 天一 and 太白 to be avoided more strictly than the 大將軍, 王相 and
  八卦 directions, or is the sense another?
- Question 496 ([q0496](questions/q0496.md)): does the printed 高島暦 (or 神宮館's almanac) of today show
  the day's 天一神 direction in its day columns, and 日遊神 on any day
  other than the 天一天上 days? (D12.)

### Searched and not found

- 方違え in the 暦林問答集: no 方違, 違方 or 方忌 in the NDL machine full
  text of MS (pid 2533201, 2026-10-31); 違 four times, none on
  directions. GR has no machine full text.
- 日遊神's course outside the house in a Japanese text: not in GR §43, in
  the 頭書長暦 or 簾中抄 as 古事類苑 prints them, nor in the three Meiji
  almanac-books (pid 760755, 759984, 760747); the NDL full-text search
  for 日遊所在 (2026-10-31) found, besides KK and these, only diaries and
  modern studies (玉葉, 吾妻鏡, 鎌倉遺文, studies of birth rooms; most
  of them NDL premises only), all on 日遊 in the house at a birth.
- 日遊神 on koyomi8.com: not named on 「暦注の説明（その２）」, 「方塞がりと方違え」
  or 「天一天上と塞がり」; a site search returned no page for it.
- 天一, 日遊, 方違 on the NAOJ 暦Wiki: not on the 「暦注」 page; the wiki's
  own search page (`?cmd=search`) returned only the front page.

## The direction gods' open questions in the old texts (RD107)

Read 2026-11-01, by eye on the NDL Digital Collections' scans (IIIF
images, no model); the NDL's machine full text (`lab.ndl.go.jp/dl/api/book/fulltext-json/<pid>`
and `.../book/search?keyword=…`) used only to find the pages and, where
marked *OCR only*, to count. Questions 484–487, 489, 491–495 and 497–501
(RD92's, RD93's and RD94's), each put to the old text that speaks to it.
The paper 高島暦's questions (488, 490, 496, 502) are not this reading's.

**Answer in short.**

- The year table of the eight gods is old and whole in two Japanese
  texts: the 簠簋内伝 (巻一 §3, 八将神方) prints all eight by the year's
  branch, the 大將軍, 歳殺, 黄幡 and 歳刑 in single branches exactly as the
  modern digests (484, 485, 486, 487); the 拾芥抄 gives the 大將軍's by
  triad, and the 簾中抄 and 江次第抄 as printed in the 古事類苑 the same.
  The Edo kana almanacs print the same single branches.
- The 簠簋内伝's gloss of each god, not the 暦林問答集's, is what the
  kana almanacs print; so the 歳破 has "not to cross water, not to board
  a ship" there, and livestock stands under the 豹尾 (489).
- The year of the gods turns at 立春, so far as the 方違え practice
  shows (491).
- 日遊 is in the house on the 戊 and 己 days as well as the seventeen
  days: the court almanac of 応安七 marks it so (492); no outer course
  is found (493); the five-day count is the cardinal stay of the same
  reckoning, the almanac keeping five and six (494).
- The 拾芥抄's sentence reads, on its grammar and its own reason, that
  天一 and 太白 are to be avoided more strictly than the 大將軍, 王相
  and 八卦 directions (495).
- The 金神 year table of the Edo almanacs and of today is the 拾芥抄's,
  a blend of the 簠簋内伝's two tables, with 乙庚 = 辰巳 alone; 戊癸 is
  申酉子丑 in every old text and every almanac read, so 午未申酉 is a
  slip (497, 498). Which 遊行 wins on a day both claim: no text says
  (499). The 假名暦略註 is 塙保己一's vernacular gloss of the calendar
  (501), the text itself not open.

### The texts and the scans

- **簠簋内伝, 1919 printing (HK1919)**, NDL pid 1911335 (as in *RD93*
  above): 巻一 §3 八将神方, img. 9 (left page, the table) and img. 10
  (the rest of the table and the eight glosses). Read by eye.
- **拾芥抄**, 『拾芥抄 3巻』 [洞院公賢] [編], NDL pid **2543902**, call
  number WA7-46, catalogued «[慶長年間]» (a woodblock print; the NDL
  holds a second, pid 2544228, with 洞院実煕 [補] named, and the
  略要抄 pid 2570189 and 898152, the same text), PDM. 巻下 方角禁忌: img. 21
  (the 大將軍 and its 遊行 by the year), img. 22 (the 王相, the 天一太白
  sentence), img. 26 (the 金神七殺方), img. 54–55 (the 金神's 遊行, the
  大將軍's). Read by eye on pid 2543902; the typeset 故実叢書 (pid
  772010, 1906, p. 57 of its text) read for its punctuation. Cited as **SG**.
- **古事類苑 方技部２**, pid 897743 (KJ above), the 大將軍 article, img. 6–8,
  天一方 and 太白 img. 11 (pp. 176–177, read by eye), 方違
  img. 18 (the 簾中抄 and 方角禁忌撰, read as the machine text stands,
  with the page's lines checked); the other quotations *OCR only*.
- **洞院公定日記**, 文科大学史誌叢書, 1908, NDL pid 1885479, img. 10 (the
  具注暦 of 応安七年, 8 January onward; the day entries; read by eye),
  and its whole machine text, with the 御堂関白記 volumes (pids
  2590937–2591262) and the 満済准后日記 (1287513, 1287515, 1287527),
  for the counts of 日遊在内 (*OCR only*).
- **The Ise kana almanacs** (伊勢度会暦, 伊勢内宮暦; NDL pids 2534319–2535242
  and others), 302 dated copies of 1684–1871 by the catalogue's
  volume field; their machine text read for the 金神 row (*OCR only*), and
  by eye: 『[伊勢内宮暦]』 延享二年 (1745), pid 2534320, img. 2; 『[古暦帖]』 [5],
  pid 2546786, img. 2 (the catalogue says 1669; the page's heading
  reads 文化二年 乙丑); the 八将神's columns as a 明治44 book reproduces them,
  『四十四年男女開運天眼鏡』 (小関金山, 1911), pid 904548, img. 10.
- **塙検校伝** (渡辺知三郎, 1892, pid 781882, p. 21 of the text),
  **塙保己一** (杉本文太郎, 1902, pid 781884), 『塙保己一先生』 (阪本百次郎,
  1912, pid 781885), and the NDL catalogue's 『假名暦本名頒暦畧註』.
- **Meiji almanac-books**: 『永代万暦大雑書大全』 (手塚貞彦, 1882, pid 759985,
  img. 22), 『新選明治日用年代記』 (樺井達之助, 1884, pid 771737, img. 73),
  『軽便』 (1894, pid 904217, img. 24); *OCR only*.

### The 簠簋内伝's 八将神方 (HK1919 img. 9–10; Q484–487, 489)

The table runs in rows across the twelve years, each row a god, written
with leader lines; read on the scan:

> 三　八将神方
> 年　子 丑 寅 卯 辰 巳 午 未 申 酉 戌 亥
> 大歳神方　子丑寅卯辰巳午未申酉戌亥
> 大将軍方　酉酉子子子卯卯卯午午午酉
> 大陰神方　戌亥子丑寅卯辰巳午未申酉
> 歳刑神方　卯戌巳子辰申午丑寅酉未亥
> 歳破神方　午未申酉戌亥子丑寅卯辰巳
> 歳殺神方　未辰丑戌未辰丑戌未辰丑戌
> 黄幡神方　辰丑戌未辰丑戌未辰丑戌未
> 豹尾神方　戌未辰丑戌未辰丑戌未辰丑

(The table's head, «年 子年より乃至亥の年・亥の方也», reads as "from the 子
year to the 亥 year, the 亥 year's direction"; the rows are the year's
branch in order.) Then:

> 右八将神者牛頭天王王子。而春夏秋冬四十用行疫神也。太歳神方者厥歳其方也。以此一神方、諸餘七神方可知之者也

"These eight generals are the princes of Gozu Tennō (牛頭天王),
plague-bringing gods who act for forty days in each of spring, summer,
autumn and winter. The 大歳's direction is that of its year; from this
one, the other seven can be known." The glosses (the same page):

> 第一太歳神 総光天王 本地薬師如来 向此方造作大吉、敢不截木
> 第二大将軍 魔王天王 本地佗化自在天 向此方万事凶、故世人号二年塞
> 第三大陰神 倶摩羅天王 本地聖観自在尊 向此方万事凶、殊嫁娶結婚等凶
> 第四歳刑神 得達神天王 本地堅牢地神 向此方犯土凶、雖爾兵具収大吉
> 第五歳破神 良侍天王 本地河泊大水神 向此方不渡海河、造作則牛馬死
> 第六歳殺神 侍神相天王 本地大威徳 向此方不取弓箭、嫁娶結婚等凶
> 第七黄幡神 宅神相天王 本地摩利支天 向此方開軍神幡吉、収財宝尤凶
> 第八豹尾神 蛇毒気神 本地三宝大荒神 向此方大小便凶、宜不収六畜

("In the first, the 大歳: building towards it is greatly good; do not
fell trees. The 大將軍: everything towards it bad, so the world calls
it the year's blocking (年塞). The 大陰: everything bad, marrying above
all. The 歳刑: breaking ground bad, but gathering arms is greatly good.
The 歳破: do not cross sea or river; if one builds, horses and cattle
die. The 歳殺: do not take bow and arrow; marrying bad. The 黄幡: opening
the war-god's banner is good, taking in wealth is worst. The 豹尾: urinating
and defecating bad; it is fitting not to take in the six domestic animals.")
The table was read in HK1919 only; the 1632 print (pid 2533009) and two
other printings (pids 2544991 and 2532173, catalogue dates 1578 and
1600 in machine form) have the eight glosses in their machine text,
not compared further.

**What this answers.**

- **Q484** (the 大將軍's 仲 by the year): 亥子丑 → 酉, 寅卯辰 → 子,
  巳午未 → 卯, 申酉戌 → 午, as the digests. Three texts give the same
  assignment: this table; the 拾芥抄 (below); the 江次第抄 and the 簾中抄
  as the 古事類苑 prints them (below). **Answered.**
- **Q485** (the 歳殺): 申子辰 → 未, 巳酉丑 → 辰, 寅午戌 → 丑, 亥卯未 → 戌,
  as the digests; the row above gives it year by year. **Answered**
  (the 暦林問答集 gives none; this text does).
- **Q486** (the 黄幡): the row gives 子 → 辰, 丑 → 丑, 寅 → 戌, 卯 → 未,
  辰 → 辰, 巳 → 丑, 午 → 戌, 未 → 未, 申 → 辰, 酉 → 丑, 戌 → 戌, 亥 → 未:
  the grave of the year's triad (申子辰 water → 辰; 巳酉丑 metal → 丑;
  寅午戌 fire → 戌; 亥卯未 wood → 未), not of the year branch's own
  agent (a 寅 year would give 未, the wood grave's own, if the branch's
  agent; the row gives 戌). **Answered.**
- **Q487** (the 歳刑's branch): the row gives a single branch for every
  year, 子 → 卯, 丑 → 戌, 寅 → 巳, 卯 → 子, 辰 → 辰, 巳 → 申, 午 → 午,
  未 → 丑, 申 → 寅, 酉 → 酉, 戌 → 未, 亥 → 亥, as the digests. **Answered
  for the single branch**; whether the printed 方位吉凶図 shades the quarter or
  the branch is below.
- **Q489** (the 歳破 and livestock): the 簠簋内伝 says that building towards
  it kills horses and cattle (牛馬死), and that one does not cross sea or
  river: livestock stands on the bad side, as the 暦林問答集 §11 says it;
  the NDL exhibition's «acquiring livestock good» is not in this text.

### What the kana almanacs print (Q487, Q489)

The glosses the Ise kana almanacs print under the eight, as read by eye
on『[伊勢内宮暦]』 延享二年, pid 2534320, img. 2, and the 『[古暦帖]』 [5],
pid 2546786, img. 2 (the columns of one year), and as the machine text
of dozens of copies carries them (the lines are the same in all that
were looked at): 大歳 «此方にむかひて万よし 但木をきらず»; 大將軍 «ことしまで
三年ふさがり»; 大陰 «此方にむかひてさんをせず»; 歳刑 «むかひてたねまかず»;
歳破 «むかひてわたましせず ふねのりはじめず»; 歳殺 «此方よりよめとらず»;
黄幡 «むかひて弓はじめよし»; 豹尾 «むかひて大小へんせず ちくるいもとめず»
(*the 豹尾's last words in the 1745 copy read «ちくるいもとめず», by eye
on the 古暦帖's line*). Against the 簠簋内伝's glosses (above) these are
the same, each cut to a clause: the 歳破's «ふねのり» is the 簠簋's «不渡
海河», the 歳殺's «よめとらず» its «嫁娶結婚等凶», the 黄幡's «弓はじめ» its
«開軍神幡吉», the 豹尾's «大小便・畜類» its «大小便凶、不収六畜». So:

- **Q489**: the printed almanac of the Edo period has **no livestock rule
  under the 歳破**; livestock stands under the 豹尾 («ちくるいもとめず»), as
  in the 暦林問答集's §14 and the 簠簋内伝. The 暦林問答集's §11 clause is not
  carried into the almanac. 柄沢照覚's 『方鑑図解大全』 (1913, pid 918621,
  p. 11 of its text) and 『家相宝鑑図解』 (1909, pid 760113) repeat the
  暦林問答集's: do not seek horses and cattle from the 歳破's direction.
  The NDL exhibition's «acquiring livestock good» under the 歳破 is not
  seen in any almanac read (dozens of copies, 1712–1860s, *OCR only*, and
  the 1911 book's reproduction by eye), nor in any text; its source is
  unknown. The 暦林問答集 §31's 歳對 (the 歳破's place, "harmless")
  and §11 are not reconciled by any text read. **Narrowed**; the
  paper 高島暦 still not seen (D12).
- **Q487, the second half**: the Edo almanac's own 方位図 (a wheel of
  twenty-four sectors, bottom of the page) names each god by a kana
  label in **one sector**, not by shading a quarter (pid 2534320 img. 2,
  by eye; which sector is which branch not mapped here). The almanac's
  columns give one branch for the 歳刑 («さいけう ○の方», e.g. 戌 in the
  乙丑 year) and for the 黄幡 (丑 in a 丑 year, the triad's grave). The
  1911 book's reproduction gives for the 辛亥 year 大將軍 酉, 大陰 酉,
  歳刑 亥, 歳破 巳, 歳殺 戌, 黄幡 未, 豹尾 丑: the table above for the 亥 year.
  **Narrowed**: single branch in the columns and in the wheel.

### The 拾芥抄 on the 大將軍, 王相 and 天一 and 太白 (SG img. 21–22; Q484, Q495)

SG img. 21, the left page, the lower lines (read by eye; the machine text
gives «発行説南復始» for the last four characters, the print reads
«訖南復始», the 南 perhaps 而):

> 今案云、大将軍大白之精、天之客、太一紫微宮方伯之神、不居四孟、常行四仲以正四方、三歳一移、百事不可犯之、仮令太歳在寅卯辰、大将軍常在子方、太歳在巳午未、大将軍在卯方、太歳在申酉戌、大将軍在午方、太歳在亥子丑、大将軍在酉方、訖南復始

and img. 21 and 22, the next lines:

> 歳次寅卯辰年在子方也、巳午未年在卯、申酉戌年在午、亥子丑年在酉、四十五日事、他人領宿留四十五日之後、自件所当大将軍者不可犯土造作云云

("Now I consider: the 大將軍 is the essence of Venus, the guest of heaven,
the governor god of the purple palace of Taiyi; it does not stay in the
four 孟 but always goes in the four 仲 to set the four quarters right,
moves once in three years, and nothing is to be done offending it. If
the year star is in 寅卯辰, the 大將軍 is in the 子 direction; in 巳午未, in
卯; in 申酉戌, in 午; in 亥子丑, in 酉; … and begins again. … " The year
by year assignment is the digests' and the 簠簋内伝's. The passage is the
暦林問答集 §8's quotation of the 新撰陰陽書 and then the assignment; the
暦林問答集 stops before it.)

The 天一太白 sentence, img. 22 (left page, left column; read by eye):

> 天一太白方事　件方可忌正方一辰也、仮令十丈者、以一丈五尺六寸六分為正方、此外非忌限、大将軍王相諸禁忌方角皆同之、天一太白自大将軍王相八卦忌方重可忌避、是件大将軍方等日数久之故也、見保憲勘文之由宗明朝臣所談也

"On the directions of 天一 and 太白. That direction is to be avoided as
the exact quarter, one 辰 wide; for instance, if it is ten 丈, a one 丈
five 尺 six 寸 six 分 is the exact quarter, and outside this is not the
limit of avoidance. The same holds for the 大將軍's and the 王相's and all
forbidden directions' corners. **天一 and 太白, more than the 大將軍, 王相
and 八卦 forbidden directions, are to be avoided heavily; this is
because those 大將軍 directions and the rest last many days.** It is said
that this is to be seen in 保憲's 勘文, as 宗明朝臣 related." Then 保憲's
saying: for neighbours' breaking of ground the 大將軍's and 王相's
directions are avoided within 45 paces, the 八卦's within 300 paces, a
little over four 町; but one's own breaking ground is avoided however
far.

The 故実叢書 (1906) prints the same, with its stops «天一太白。自大將軍王相
八卦忌方。重可忌避», and the 古事類苑 (KJ img. 11) with its commas «天一
太白自大將軍、王相、八卦忌方、重可忌避、是件大將軍方等、日數久之故也»;
both break after 天一太白, 大將軍 … 忌方 as "than". The 簾中抄 as the 古
事類苑 prints it says of 天一 «大かたいむことも、大將軍の方のごとし»
(as to the rest of the avoidance, as the 大將軍's direction).

**Q495, answered on the grammar and the sentence's own reason**: «自 A 重
可忌避» is the comparison "more heavily than A", and the reason clause
says why the others are weighed lighter: the 大將軍's, 王相's and 八卦's
directions last many days (the 大將軍 three years, the 王相 a season),
while 天一 and 太白 stay a few days (the 天一 five or six, the 太白 one).
That the long-lasting ones were treated more lightly is also seen in a
diary KJ img. 12 quotes («大將軍忌者、忌之内令他所給可宜», "as to the 大將軍's
avoidance, it is fitting to lodge elsewhere within it") and in the 遊行
days, when building towards the 大將軍's own direction is free (KJ img. 8). **Answered, the grammar's only doubt being
that 自 can also be "from"** (then the sentence would say that the
大將軍 etc. are avoided heavily because they last long, and 天一, 太白 are
mentioned only as sharing the exact-quarter rule). The reason clause
does not fit that reading: it would then explain the heavy avoidance of
the long ones, and the heavy avoidance would be the same as the
preceding sentence's, which already says the rule is the same for all.

### Where the 大將軍's year begins (Q491)

The year of the gods turns at 立春, not at the new year, wherever the
old texts speak of when the avoidance begins:

- the 簾中抄, as KJ img. 18 prints it: «方違のことは、節分のまへの夜より、
  我家に、一夜もとどまらず», "of 方違え: from the night before the
  節分 one does not stay a night at one's own house";
- the 方角禁忌撰 (KJ img. 18): «假令大將軍移東之年、立春之前夜違方後、毎夜可違之»,
  "if the 大將軍 has moved to the east, from the night before 立春, after
  the 方違え, one makes the 方違え each night";
- the 山槐記 (KJ img. 20), 安元元年十二月十七日: a 方違え to a house «節
  是明日依立春也», "because tomorrow is 立春" (the 立春 falling before the
  new year, in the twelfth month);
- the 拾芥抄 (SG img. 26), on the 八卦's: «普通之習、従立春節居住所忌避也»,
  "by common practice one avoids the dwelling from the 立春 節".

All four speak of the 大將軍 or the 八卦's and the 方違え, none of the
eight as a set; the 暦林問答集 is silent. **Narrowed**: for the 大將軍 the
year turns at the eve of 立春 in the court practice; for the others
nothing is said, and the almanacs print the whole year's set at its head.

### 日遊 (Q492, Q493) and 天一 (Q494)

**Q492.** The court's 具注暦 marks the days «日遊在内». Counted over the
machine text of the 洞院公定日記's 応安七年 具注暦 (pid 1885479), six
volumes of the 御堂関白記 and three of the 満済准后日記 (*OCR only*; some 150–190 entries of each day's 干支 in all, the entry
taken from its heading «NN日<干支>» to the next, and the note searched
within it): the 日遊在内 stands on the days 甲午 to 己酉 (and,
the 癸 days being badly read, on the 癸巳 and 癸卯 between them) and on
**every 戊 and 己 day** (戊辰 戊寅 戊子 戊戌 戊申 戊午; 己巳 己卯 己丑 己亥
己酉 己未), at some 20–45% of the entries of each (the rest lost to the
OCR) and at 0–7% of every other day. By eye on pid 1885479 img. 10: the
具注暦 gives «日遊在内» to **十二日戊寅** and **十三日己卯** (beside «大歳對 …»),
none to 十一日丁丑, 十日丙子 or 九日乙亥. So the court almanac kept the
暦林問答集's rule (seventeen days, and the 戊・己 days), not the
曆例's sixteen. **Answered for the old almanac**; whether the printed
almanac of today marks the 戊・己 days stays D12's.

**Q493.** Nothing. The 具注暦 says only «日遊在内»; 日遊 on a day not in
the house is not given a direction in any text read (the 暦林問答集 §43,
the 拾芥抄, the 簠簋内伝, the 古事類苑, the 大唐陰陽書's day lists, the
Meiji books); the NDL search for 日遊在東, 在南, 在西, 在北, 日遊遊行 and
日遊神遊行 found no page (「日遊在外」 hits only the Indian sun's course
in Buddhist texts). **Dead end.**

**Q494.** The 洞院公定日記's 具注暦 prints 天一's direction on the first
day of each stay: 丁丑 西, 壬午 戌亥, 戊子 子, then 天上 (壬辰; the 癸巳
unread); 乙卯 卯, 庚申 辰巳, 丙寅 午, 辛未 未申, 丁丑 酉 (img. 10 and the
machine text over the five months): the starts 乙卯, 庚申, 丙寅, 辛未,
丁丑, 壬午, 戊子 are five, six, five, six, five, six, five days apart, the
暦林問答集's count. So the 簾中抄's «天一五日づふたがる乙卯の日より、五日は卯
のかたにあり、…そののちしだいにめぐる、こよみにつきたり» is the first stay
(five days in the east, from 乙卯) and a general "five days at a time", the
exact days being "in the calendar"; **not a different reckoning in the
court's almanac**. The Meiji books' five days from 庚戌 are not
explained by any older text read; the 庚戌 is the day after the 暦林問答集's
己酉 start. **Narrowed.**

### 金神 (Q497–Q501)

**Q497, Q498: the 拾芥抄's table.** SG img. 26 (read by eye):

> 金神七殺方事　〔小〕当二白九紫方時無忌
> 甲己年在午未申酉方、乙庚年在辰巳方、丙辛年在寅卯午未子丑方、丁壬年在寅卯戌亥方、戊癸年在申酉子丑方
> 已上作犯一拝殺七人、家人不足、隣人慎之。大呂才百忌暦文也、但異本文章頻有削乎

("The 金神's seven killings. … Offending it in building kills seven
of the household; its people are not enough, neighbours beware. This is
the text of 呂才's 百忌暦, but in other copies the wording has often been
cut.") The small note: "if it falls on the 二白 or 九紫 direction, no
avoidance at that time". This is **neither of the 簠簋内伝's two tables**:
乙庚 is 辰巳 only (§5 辰巳戌亥, §6 寅卯辰巳: the common two) and 丙辛 is
六方 子丑寅卯午未 (§5 子丑寅卯, §6 子丑午未: the two together); 甲己, 丁壬,
戊癸 as in both. The Edo almanacs print this table: in the Ise almanacs
(machine text, some seventy dated copies, 1712–1860) the row after the 歳徳 is
甲己 «むまひつし … さるとり» (午未申酉); 乙庚 «たつ» and «み» (辰巳; by eye
in the 延享二 copy, pid 2534320 img. 2, the 金神 label with «たつ» on one
side and «み» on the other); 丙辛 «ねうしとら(う) … うむまひつし» (子丑寅卯
午未); 丁壬 «とら(う) … いぬ(い)» (寅卯戌亥); 戊癸 «ねうし … さるとり» (子丑申酉).
**Q497 answered: the Edo almanac followed the 拾芥抄's table, and
today's 乙庚 = 辰巳 alone is that table's row**; the 拾芥抄's own
attribution is to the 百忌暦. **Q498 answered: 戊癸 = 申酉子丑 in the
簠簋内伝 (§5, §6), the 拾芥抄 and every almanac read; 午未申酉 is
the 甲己 row, and koyomi8's is a slip.**

**金神遊行 in the 拾芥抄** (img. 54–55, read by eye; the heading «金神遊行事»
is the last line of img. 54): «春乙卯日より六日東に有り、夏丙午日より六日南に
有り、秋辛酉日より六日西に有り、冬壬子日より六日北に有り», "six days", where
the 簠簋内伝 §8 says five; the 拾芥抄 gives no §7 (the 寅 days). Then
the 大將軍's: «甲子東行て己巳本処返、丙子南行て辛巳本処返、戊子中央行て癸巳
本処帰、庚子西行て乙巳本処返、壬子北行て丁巳本処返» (so the 暦林問答集
§54, with the return days given), «此日間行て妄子細四方固» (the last words
not read with certainty). The Meiji books print both 遊行: 『永代万暦大雑書大全』
(1882, pid 759985, img. 22) and 『軽便』 (1894, pid 904217, img. 24) give
both lists, by the 寅 days and by the seasons, five days each, and add
that on the 遊行 days the god's own direction may be used («遊行日ハ本方ヲ用
ルモ妨ナシ»); 『新選明治日用年代記』 (1884, pid 771737, img. 73) gives the
seasons six days each. *OCR only.*

**Q499 (which 遊行 wins).** No text says. The 簠簋内伝 (§7, §8), the
Meiji books and the digests give the two lists side by side without a
rule; the only thing said is that on a 遊行 day the god's own direction is
free. **Not found.**

**Q500 (the 戊寅 days).** The 簠簋内伝 (§7) puts the god on the 戊寅
days in the centre, the small note under it «丑未辰戌», and the 1919
printing adds that the saying "all ten directions are blocked" is wrong.
The note names the four 丑未辰戌 as the directions on those days; so
the sentence denies a universal block, not the four, and it does not
make every outer direction free. The 『新選明治日用年代記』 and the
Meiji books name only "the centre". **Narrowed**; no text says the
other directions are "free".

**Q501 (the 假名暦略註).** 塙保己一's works are listed in his lives as
«假名暦略註 暦の諺解 壹巻» (the 塙検校伝, 1892), «假名暦略註 暦の該を解し
たもの» (1902, with the reading かなごよみりやくちう in 1912); the NDL
catalogue lists 『假名暦本名頒暦畧註』 by 塙保己一 (1746–1821), dated 1806,
subtitle «寳暦甲戌元暦» (pids 14487066 and 13589337, no machine text; the
静嘉堂 catalogue lists it too). The 古事類苑's quotation is a glossary
in kana («大さい 漢字太歲也», «きもん 漢字鬼門», «天一天上 …», «金神 正説なし, …»),
which is what a "vernacular gloss of the calendar" is. **Answered
as very probable**; the text itself not open, so the quotation not
found in it. (The «頒暦略注» listed in 新城新蔵's 『迷信』 and the
«増補頒暦略註» of 1806 by 小島好謙 named in 林鶴一's 『本邦編暦史』 are
other works.)

### Open

- Question: does the printed 方位吉凶図 of today's almanac (高島暦) shade
  the 歳刑's quarter or its one branch, and which sector of the Edo
  almanac's wheel is which branch (the wheel names each god in one of
  twenty-four sectors; its orientation was not mapped)?
- Question: is the 拾芥抄's 天一太白 sentence read as "more strictly
  than" by the tradition itself (a commentary on the 拾芥抄, the
  Edo 拾芥抄 notes), or only on the grammar?
- Question: what is the date of the 簠簋内伝's 八将神 table, and of the
  拾芥抄's 金神七殺方 (both are in prints whose catalogue dates are only
  those of the printing)? The attributions (安倍晴明; 洞院公賢) are the
  books' own and the catalogue's.
- Question: why does the 暦林問答集 (§11) forbid livestock from the 歳破's
  direction while the 簠簋内伝 and the kana almanacs put livestock under
  the 豹尾 (and the 簠簋's 歳破 kills livestock only if one builds)? And
  what text is the NDL exhibition's «acquiring livestock good» under the
  歳破?
- Question: is the five-day 天一 from 庚戌 in the Meiji 大雑書 a
  schematic, or a different tradition (the 庚戌 is the day after 己酉)?

### Searched and not found

- 日遊's outer course in a Japanese text: not in the 暦林問答集 §43, the
  拾芥抄, the 簠簋内伝, the 古事類苑's entries, the 大唐陰陽書 (its day
  lists), the 具注暦 of 応安七, the 御堂関白記 and the 満済准后日記
  (only 日遊在内); NDL full-text queries 日遊在東, 日遊在南, 日遊在西,
  日遊在北, 日遊遊行, 日遊神遊行 (2026-11-01): no page.
- A text that says which 金神遊行 wins: not in the 簠簋内伝, 拾芥抄, the
  Meiji almanac-books read (three) or the 古事類苑.
- The 歳破's «livestock good»: not in the kana almanacs (dozens of copies,
  1712–1860s, machine text; two by eye), not in the 簠簋内伝, 拾芥抄 or
  古事類苑.
- An old text that gives the 歳殺's, 黄幡's and 歳刑's branches in a
  triad rule rather than a table: the 暦林問答集 (§10 gives the 歳刑
  by quarter); the 簠簋内伝 gives only the table.
- The 假名暦略註's own text: the NDL pids 14487066 and 13589337 have no
  machine text and no open images (2026-11-01).

## The direction gods' last questions in the old texts (RD163)

Read 2026-11-05, by eye on the NDL Digital Collections' images (IIIF, full
size, in crops; no model); the NDL's machine text used only to find pages,
and marked *OCR only* where nothing else was done. One headed work browser
for the NDL's exhibition page, closed after it. Questions 485–487, 489,
493–495, 498–501 and 530–534. RD107 (above) had already given a first
answer to most of them; this reading adds what it did not have, above all
the year heads of the court calendars.

**Answer in short.**

| Question | State | In a line |
| --- | --- | --- |
| 485 歳殺's branch | answered | Printed at the head of every 具注暦 from 756 on, all twelve years seen; as a rule by the triad in the 協紀辨方書 |
| 486 黄幡's grave | answered | The triad's: the 協紀辨方書 says so in words (常居三合墓辰), and the twelve year heads agree |
| 487 歳刑, quarter or branch | answered | Both are one rule: each member of the triad falls on the member of the quarter in the same place; single branch in all twelve heads and in the almanacs |
| 489 歳破 and livestock | narrowed | The almanac has no livestock clause under the 歳破; the 歳對 of §31 is a class of day, not the direction |
| 493 日遊 outside the house | dead end | Nothing new in a Japanese reckoning; one Japanese note joins 天一 to the Chinese 鶴神 |
| 494 天一's five days | answered, with 534 | Repeats 534 in part: a shortening, not a tradition |
| 495 拾芥抄's sentence | answered, with 531 | Repeats 531: "than" |
| 498 koyomi8's 戊癸 | answered | As RD107: a slip; two more witnesses |
| 499 which 遊行 wins | narrowed | No text rules; the oldest witnesses carry only one list, and a 1927 almanac merges the two |
| 500 the 戊寅 days | answered for one almanac | The 1927 almanac: only the four corners, in 土用; "the others no hindrance" |
| 501 假名暦略註 | answered | 塙保己一's 假名暦本名頒暦畧註: its images are open, and KJ's quotations are on them |
| 530 today's 方位吉凶図; the Edo wheel | narrowed | The Edo wheel mapped (south at the top); a 1931 高島 almanac names the 歳刑 in one branch; today's paper not seen |
| 531 拾芥抄, "than" in the tradition | answered | The 1656 print's reading marks and the old manuscript's kana both give it |
| 532 dates | narrowed | The year table was in use by 756; the 金神 rows by 1093–1149; the 金神 section stands in a manuscript no later than the early Muromachi |
| 533 livestock, the exhibition | narrowed | Traced as far as the texts go; the exhibition's sentence has no text behind it that was found |
| 534 the 庚戌 start | answered | The day of descent left out of the count; then a five-day schematic |

Repeats: 495 and 531 are one question; 494 and 534 overlap (534 is its
second half); 489 and 533 overlap (533 is its first half and the
exhibition); the second half of 487 is the first half of 530.

### The texts and the scans

Beside those of RD92–RD94 and RD107 (GR, KK = pid 2574120, KJ, HK1632,
HK1919, SG = pid 2543902). All PDM by the manifest.

- **古事類苑 方技部３** (神宮司庁, [明42], pid 897744), 方技部六 曆道下, p. 374–375,
  img. 7: the 具注暦 of 天平勝寶八歲, from the 續修東大寺正倉院文書 十四;
  **方技部１** (pid 897742) p. 138, img. 74. Typeset quotation, read on KJ's page.
- **御堂関白記 [15]** (藤原道長; 立命館出版部, 昭11, call number 貴箱-13,
  pid 2591262): the typeset volume of the facsimile; the heads of the
  具注暦 of 長德四 (img. 20), 長德五 (img. 42), 長保二 (img. 61), 長保六 (img. 71),
  寛弘二 (img. 93), 寛弘四 (img. 110), 寛弘六 (img. 133), 寛仁二 (img. 206).
  A □ of the print stands for a character lost in the original.
- **満済准后日記** (写, 応永18–29, WA1-1), the original scrolls: 第1軸 pid
  1287509 img. 3 (應永十八), 第2軸 pid 1287511 img. 4 (應永廿), 第3軸 pid
  1286818 img. 3 (應永廿一), 第4軸 pid 1287513 img. 3 (應永廿二), 第11軸 pid
  1287527 img. 3 (應永廿九).
- **應永四年具注暦** ([応永3 (1396) 頃] 写, WA16-156, pid 2585025), img. 4.
- **簠簋内伝, 1578**: 『三国相傳陰陽輨轄簠簋内傳金烏玉兎集 3巻』 [1], 天正6 [1578]
  写, WA16-51, pid 2544991, img. 10–13 (cited HK1578): an older manuscript
  than RD107 read. The colophon (img. 13) has «天正六年», the rest not read
  with certainty. The volume ends «三国相傳宣明暦經註上巻終».
- **拾芥抄**: the 古鈔本 of the 史料編纂所 in facsimile (古典保存会, 昭和12, 430-84,
  pid 1685680), img. 30–31, 33, with 橋本進吉's 解説, img. 43–45 (cited SGM);
  the print with reading marks, 村上勘兵衛, 明暦2 (1656), pid 2580208, img. 23.
- **略要抄**, 天文23 ([3], pid 2570189): *OCR only*.
- **假名暦本名頒暦畧註**, 検校保己一 [校], 特2-113, pid 14487066 (and 特2-113イ,
  pid 13589337), 29 images: img. 2–8, 13, 28 by eye (cited HR).
- **方鑒精義大成 2巻** (松浦東凛, 河内屋八兵衛ほか, 享和4 [1804], 852-75, pid
  2565913, 2565914): [1] img. 33–35, [2] img. 6, 7, 37 (cited HS). The
  catalogue's date is 1804; the preface (*OCR only*) says 享和二年.
- **永暦雑書天文大成綱目** (刊, no date, 148.8-E38, pid 2543210), img. 20.
- **こよみ便覧** (太玄斎 校訂, 天明7 [1787], pid 2536637), img. 9.
- **Almanacs**: 『こよみの友』 (池上雪枝 編, 明19.12, pid 760341), img. 11; 『御重寶』
  昭和3年 (高島易斷所本部 編纂, 神靈舘, 1927, pid 2535554), img. 5; 大正14年
  (1924, pid 2535553), *OCR only* for its gloss; 『家庭寶鑑』 昭和4年 (關西信託,
  1928, pid 2535587), img. 9; 『御暦寶』 昭和6年 (高島易斷研究所本部 編纂, 神明館,
  1930, pid 2535572), img. 3.
- **Later books**: 『占の話』 (伊藤徳之助, 大正10, pid 925872), img. 58; 『現代社会要典』
  (雄文館, 昭和4, pid 1030565), img. 352; 『万暦三世相 : 永代雑書』 (竜沢慎作 著,
  高島易断講究所 編, 神宮館, 昭和12, pid 1032282), img. 91.
- **新鐫司臺選輯應驗全暦發明通書** [2] (萬暦37序刊, ね-21, pid 2552090), img. 39.

### The year heads of the 具注暦 (Q485, Q486, Q487, Q532)

Every court calendar opens with the year's gods, each with its branch. The
oldest here, KJ p. 374 (img. 7), the calendar of 756:

> 天平勝寶八歲曆日　凡三百五十五日
> 大將在丙申　大陰在午　大將軍在午　歲刑在寅
> 歲破在寅　歲殺在未　黃幡在辰　豹尾在戌
> 右件太歲已下、其地不可穿鑿、動土因有崩壞事、須營者、日與上吉幷者、修營無妨、

("The calendar of the eighth year of Tenpyō-shōhō, 355 days. [The 大歳] at
丙申, the 大陰 at 午, the 大將軍 at 午, the 歳刑 at 寅, the 歳破 at 寅, the 歳殺
at 未, the 黄幡 at 辰, the 豹尾 at 戌. From the 大歳 down, their ground may
not be dug or the earth moved; should something have collapsed and need
building, it may be repaired on a day that falls with the highest good
days." KJ prints «大將在丙申», where the later heads have 大歳.) The
later heads keep the same words, «右件大歳已下其地不可穿鑿動治因有頽壞事須修營者…».

One head for each of the twelve branches, read on the page (— = not read:
lost in the original, or below the crop):

| Year's branch | Calendar | Image | 大將軍 | 大陰 | 歳刑 | 歳破 | 歳殺 | 黄幡 | 豹尾 |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| 子 | 長保二 庚子 (1000) | 2591262/61 | 酉 | — | 卯 | — | 未 | 辰 | — |
| 丑 | 應永四 丁丑 (1397) | 2585025/4 | 酉 | 亥 | 戌 | 未 | 辰 | 丑 | 未 |
| 寅 | 應永廿九 壬寅 (1422) | 1287527/3 | 子 | 子 | 巳 | 申 | 丑 | 戌 | 辰 |
| 卯 | 應永十八 辛卯 (1411) | 1287509/3 | 子 | 丑 | 子 | 酉 | 戌 | 未 | 丑 |
| 辰 | 長保六 甲辰 (1004) | 2591262/71 | 子 | — | 辰 | — | 未 | 辰 | — |
| 巳 | 應永廿 癸巳 (1413) | 1287511/4 | 卯 | 卯 | 申 | 亥 | 辰 | 丑 | 未 |
| 午 | 應永廿一 甲午 (1414) | 1286818/3 | 卯 | 辰 | 午 | 子 | 丑 | 戌 | 辰 |
| 未 | 應永廿二 乙未 (1415) | 1287513/3 | 卯 | 巳 | 丑 | 丑 | 戌 | 未 | 丑 |
| 申 | 天平勝寶八 丙申 (756) | 897744/7 | 午 | 午 | 寅 | 寅 | 未 | 辰 | 戌 |
| 酉 | 寛弘六 己酉 (1009) | 2591262/133 | 午 | 未 | 酉 | 卯 | 辰 | 丑 | 未 |
| 戌 | 長德四 戊戌 (998) | 2591262/20 | 午 | 申 | 未 | 辰 | 丑 | 戌 | 辰 |
| 亥 | 長德五 己亥 (999) | 2591262/42 | 酉 | — | 亥 | — | 戌 | 未 | — |

Every cell read agrees with the 簠簋内伝's table (RD107), and so with the
modern digests. The heads of 寛仁二 (戊午, 大將軍 卯, 歳刑 午), 寛弘二 (乙巳, 大將軍 卯, 歳刑 申,
黄幡 丑) and 寛弘四 (丁未, 大將軍 卯, 歳刑 丑) were read beside them and do not
differ. So the table the 暦林問答集 leaves out is what the
court's own calendar printed each year, over more than 650 years in these
witnesses.

### The rules behind the rows, in the 協紀辨方書 (KK 卷三 義例一)

**歳煞** (img. 42, the first page; read in crops):

> 神樞經曰歲煞者陰氣尤毒謂之煞也常居四季之陰氣能遊天上○李鼎祚曰寅午戌煞在丑巳酉丑煞在辰申子辰煞在未亥卯未煞在戌○廣聖歷曰歲煞之地不可穿鑿修營移徙犯之者傷子孫六畜

(The name's second character, a form of 鼎, is not certain; the running
text after «穿» read on the crop. "The 神樞經: the 歳煞 is where yin breath
is most poisonous, so it is called 煞; it always stays in the four 季. 李鼎祚:
寅午戌 at 丑, 巳酉丑 at 辰, 申子辰 at 未, 亥卯未 at 戌. The 廣聖歷: its ground may
not be dug, built on or moved to; who offends it harms children and
grandchildren and the six domestic animals.") **Q485 answered**: the rule is
the modern one, in a text; the year heads show it in use from 756.

**黄幡** (img. 34):

> 乾坤寶典曰黄幡者旌旗也常居三合墓辰所理之地不可開門取土嫁娶納財市買及有造作犯之者主有損亡○廣聖歷曰黄幡者寅午戌歲在戌申子辰歲在辰亥卯未歲在未巳酉丑歲在丑○曹震圭曰黄幡者歲君安居之位華蓋也故取三合五行墓辰墓者土也故言其黄…

("The 乾坤寶典: the 黄幡 is a banner; it always stays at the grave branch of
the triad. Its ground: no opening a gate, taking earth, marrying, taking
in wealth, trading or building. The 廣聖歷: 寅午戌 years at 戌, 申子辰 at 辰,
亥卯未 at 未, 巳酉丑 at 丑. 曹震圭: … so it takes the grave of the triad's
agent; the grave is earth, so it is called yellow.") **Q486 answered: the
year's triad**, in words, and the 暦林問答集's "grave of the 大歳" means that;
img. 35 repeats it, «黄幡者三合之季».

**歳刑** (img. 47):

> 翼氏風角曰金剛火強各守其方木落歸根水流趨末○曾門經曰巳酉丑金之位刑在西方言金恃其剛物莫與對寅午戌火之位刑在南方言火恃其強物莫與對亥卯未木之位刑在北方言木恃榮華故陰氣刑之使其彫落申子辰水之位刑在東方言水恃陰邪故陽氣刑之使不復歸所以子刑卯丑刑戌寅刑巳卯刑子巳刑申未刑丑申刑寅戌刑未辰午酉亥爲自刑也
> …○考原曰相刑之說翼氏最明蓋以巳酉丑刑申酉戌則巳刑申酉自刑丑刑戌也以寅午戌刑巳午未則寅刑巳午自刑戌刑未也以申子辰刑寅卯辰則申刑寅子刑卯辰自刑也以亥卯未刑亥子丑則亥自刑卯…

("… So 子 punishes 卯, 丑 戌, 寅 巳, 卯 子, 巳 申, 未 丑, 申 寅, 戌 未; 辰, 午, 酉, 亥
punish themselves. … The 考原: since 巳酉丑 punishes 申酉戌, 巳 punishes 申, 酉
itself, 丑 戌; since 寅午戌 punishes 巳午未, 寅 punishes 巳, 午 itself, 戌 未;
since 申子辰 punishes 寅卯辰, 申 punishes 寅, 子 卯, 辰 itself; since 亥卯未
punishes 亥子丑, 亥 itself, 卯 …". The last words run on to img. 48, not read.)

The 曾門經's first sentences are the 暦林問答集 §10's quarters almost word for
word; the same passage goes on to the single branches. So **the quarter
and the branch are one rule**: the triad's three branches are laid on the
quarter's three in order. RM stops at the quarter and keeps only its earth
line. **Q487 answered**: old texts give all twelve, and the year heads print
one branch for every year.

### 歳破 and livestock (Q489, Q533)

What each text says under the 歳破 and where livestock stands, by eye:

| Text | Under the 歳破 | Livestock elsewhere |
| --- | --- | --- |
| KK img. 42, 35, 16 (廣聖歷, 乾坤寶典) | «不可興造移徙嫁娶遠行犯者主損財物及害家長惟戰伐向之吉»: no building, moving, marrying or long journey; only battle facing it is good. KK adds that this good is the 大歳's, the enemy being placed at the 歳破 | 歳煞: harms «六畜»; 豹尾: «不可嫁娶納奴婢進六畜及興造» |
| 暦林問答集 §11, §14 | no breaking ground or moving; horses and cattle not sought (MS: brought) from it | 豹尾: tailed beasts not brought |
| 簠簋内伝 HK1578 img. 11 | «向此方不渡海川造作則牛馬死» | 豹尾: «向此方大小便凶宜不收六畜» |
| 假名暦 (the kana almanac, 1745) | no moving, no first boarding | 豹尾: «ちくるいもとめす» |
| HR img. 5 (1806) | «此方に向て土を動し手斧始移徙婚姻或は船乗遠行等に大に悪し», then the grading of §11: 寅申巳亥 no blame, 子午卯酉 a little bad, 丑未辰戌 very bad; **no livestock** | 黄幡 (img. 6): from it «畜類を求めば» bad (the reading of the verb not certain), and of the first archery «本説なし»; 豹尾 (img. 6): 奴婢 and beasts |
| HS [1] img. 35 (1804) | moving, building, sea and river; «或又牛馬を求るにも不吉方とす» | |
| こよみの友 img. 11 (1886) | «此方にむかひて造作舟乗或ハ牛馬その外畜類を求むるに用ひず何事もすべて凶なり» | |
| 御重寶 昭和3年 img. 5 (1927) | «移轉又は舟乗りをすべからず» | 豹尾: «凡ての畜類を求むべからず» |
| 家庭寶鑑 昭和4年 img. 9 (1928) | «此方に向つて旅行普請移轉等凶» | 豹尾: «此方より畜類を求めず» |

So there are two lines. The almanac line (簠簋内伝, the kana almanacs, the
Taishō and Shōwa almanacs of the 高島 name) keeps livestock under the 豹尾.
The handbook line (暦林問答集 §11, then 方鑒精義大成, こよみの友, and 柄沢照覚 as RD107
read him) adds it to the 歳破 as well, always as bad. **No text read calls
livestock good there**, and the one thing the Chinese handbook does call good
towards the 歳破 is battle. The exhibition's page (read again in the browser,
2026-11-05) says livestock is good there, and shows no source for its glosses.
Why RM §11 added the clause is not stated anywhere read; RM's own §14 words
for the 豹尾 are nearly the same, «馬牛犬之有尾類不可於其方来也», against §11's
«馬牛之類不可於其方求(MS 来)矣».

**The 歳對 of §31.** The calendar of 756 (KJ p. 375, img. 7) lists 歳位, 歳前,
歳對, 歳後 with 母倉 and the 建除 among the days of second rank:

> 歲位　歲前　歲對　歲後　母倉　滿平定成收開
> 右件次吉、亦所用之、與凶及凶會、幷不可用、其歲位、乘輿用之、公侯已下不可用、歲前公侯已上用之、歲對歲後庶人已上通用之吉、

("These are next in goodness and may also be used; not with bad days or the
bad meetings. The 歳位 the sovereign uses, those below the lords may not;
the 歳前, lords and above; the 歳對 and 歳後, commoners and above may all use
them, and it is good.") The ranks are §31's. The later calendars write
大歳位, 大歳前, 大歳對, 大歳後 in the day entries (pid 1287513 img. 3, pid
1287527 img. 3). So §31 speaks of **a class of day**, the 歳破 of a direction
for the year; that is why one is harmless and the other not. No text says
this in words; it follows from the place each has in the calendar. The
question's "same place" holds only for RM's own example.

### 日遊 outside the house (Q493)

Nothing to add to RD107's dead end. HS [2] img. 9 (1804) has the god only in
the house: «日遊の方は天一天上十六日の間其初の日より起て室宅の内を巡るの忌方なり», north five
days, centre two, south three, and so on. Two
things are new. KJ 方技部１ p. 138 (img. 74) quotes the 和漢名數續編 on 十方暗,
with a small note:

> 未知處出、如天一天上者、通書大全所謂鶴神遊方、毎日各有避忌、但癸巳日到戊申日鶴神在天、無避忌者是也、

("… as for 天一天上, it is what the 通書大全 calls the 鶴神's wandering
directions, each day having its avoidance; only from 癸巳 to 戊申 the 鶴神 is
in heaven and there is no avoidance.") So a Japanese note makes the 天一 of
the calendar the Chinese 鶴神, which KK (RD94) makes the outer course of
日遊神; it does not itself name 日遊. And the 日遊太歳 of the Ming 通書 (pid
2552090 img. 39, «日遊太歲詩»), by the day's stem for a bride, shares only
its name. **Dead end**: in Japan 日遊 is "in the house or not".

### 天一's start (Q494, Q534)

| Text | North-east | Then | Count |
| --- | --- | --- | --- |
| 暦林問答集 §53; 江次第抄 | 己酉–甲寅, six | 五, 六, 五, 六, 五, 六, 五 | 44 |
| こよみ便覧 (1787), img. 9; 家庭寶鑑 (1928), p. 30 of the scan's text (*OCR only*) | 己酉–甲寅, six | the same | 44 |
| 永暦雑書天文大成綱目 img. 20 | 庚戌–甲寅, five | 東 five, 巽 **six** (庚申–乙丑), 南 five, 坤 six …, by its wheel | 43, with 己酉 the descent |
| 万暦三世相 (1937), img. 91 | 庚戌–甲寅, five | 東 five, 巽 six, 南 five, 坤 six, 西 five, 乾 six, 北 five | 43 |
| 独占易学全書 (1901; RD94) | 庚戌–甲寅, five | 巽 庚申–甲子, five, the rest by a figure | |
| 現代社会要典 (1929), img. 352 | 庚戌–甲寅, five | every direction five, running on: 乙卯, 庚申, 乙丑 (printed 乙卯), 庚午, 乙亥, 庚辰, 乙酉–己丑 | 40 |

永暦雑書, img. 20, the text beside the wheel:

> 己酉の日降りて地に宥事□十二日その方角庚戌の日より甲寅まで五日が間艮の方にあり乙卯の日より己未まで五日が東に宥是に準じ餘は圖を見て知るべし

(The character before 十二 not clear on the crop; the machine text has 四. "On
the 己酉 day it comes down and stays on earth …; its directions: from 庚戌
to 甲寅, five days, in the 艮 direction; from 乙卯 to 己未, five days, in the
east; the rest by this, see the figure.") Its wheel gives 巽 «庚申より乙丑まで六日がゝり»,
南 «丙寅より庚午まで五日がゝり», 坤 «辛未より丙子まで六日», 西 «丁丑より辛巳まで五日», and
in the centre «癸巳より戊申まで十六日のあひだ天に». The 1937 book says outright
what it sees:

> 天一神が地の八方を巡るは五日宛で四十日となつて居るのもある、こゝには四十三日となつて居る、これは下界へ降る日の己酉の日が何れにもつかず中途になつて居る爲めかそれ等の説明は何にもない。

("Some have it go round the eight directions five days each, forty days;
here it is forty-three. Perhaps because 己酉, the day of its descent, belongs
to none of them and is left between; no explanation is given.") So **Q534,
Q494: not a different tradition.** Step one, in the Edo 雑書: 己酉 counts as
the day of coming down, and the first corner starts on the next day: the
same course with one day lost, the other seven stays unchanged. Step two,
by the Meiji and Taishō books: every stay made five, which is a schematic
and no longer fits (forty days from 庚戌 end on 己丑, three days short of
癸巳). The Shōwa almanac of 1928 still has the old six and five. The 簾中抄's
"five days at a time" remains RD107's: the first stay and a round number.

### The 拾芥抄's sentence in the tradition (Q495, Q531)

- **The print of 1656** (pid 2580208, img. 23), with reading marks, by eye:

  > 天一太白自二大將軍王相八卦忌方一重ク可二忌避一是伴大將軍方等日數久之故也

  («伴» for «件» in this block.) The mark sends 自 after 忌方: "from / than
  the 忌方", then "heavily to be avoided". This is the 拾芥抄 as an Edo reader
  was taught to read it.
- **The old manuscript** (SGM img. 30, the last column, running to img. 31),
  in kana beside the text:

  > 天一太白方シハ自大将軍王相八卦忌方ハ重可忌避是件大将軍方ハ日數久之故也

  The small kana after the first 方 are not certain (シハ or ツハ); those
  after 忌方 and the second 方 are ハ. «自 … 方ハ» is "than the … directions"
  with the topic ハ, so the same sense; the sentence of the reason takes the
  long ones as its subject. The manuscript gives no comment of its own.

**Q495 and Q531 answered**: "more heavily than", in the tradition's own
reading marks, and the doubt RD107 left ("from") is closed. HS [2] img. 37
(1804) does not comment on the sentence but agrees on the reason: 方違え for
天一 once took seven or thirteen days, and «將亦大將軍所在の方は日數久しきが故に方違の式も
亦別例あり»; and HS [1] img. 34 that the taboo of 天一 was once the first of all.

### 金神 (Q498, Q499, Q500, Q532)

**Q498.** As RD107: a slip. Two more witnesses by eye have 戊癸 = 申酉子丑: SGM
img. 33 and HK1578 img. 12 (子丑申酉).

**Which lists exist where (Q499).**

| Text | §7, by the 寅 days | §8, by the seasons |
| --- | --- | --- |
| HK1578 (1578), img. 12 | absent: §5 only, then 三鏡; the volumes [2], [3] (pid 2544992, 2544993, *OCR only*) have only «月ノ金神» at the 月塞方 | absent |
| [寛永年間] copy, pid 2532173 (*OCR only*) | absent the same way | absent |
| SGM | absent | absent |
| 拾芥抄, print (RD107) | absent | six days |
| HK1632, HK1919 | five days | five days |
| HR img. 8 (1806) | absent | «春は乙卯より東へ六日 夏は丙午より南へ六日 秋は辛酉より西へ六日 冬は壬子より北へ六日» |
| HS [2] img. 6–7 (1804) | five days | five days |

The two lists stand together in the 1632 print of the 簠簋内伝 and after it;
in the shorter copies of the same book neither was found. HS, the one Edo book
that argues about 遊行, gives both and no order between them. What it does
rule (img. 7):

> 右金神遊行の例也尤遊行先の方可忌之是又遊行跡の方猥に犯し用る事なかれ崇咎あり金神の方は其禁忌一支に限る故に遊行跡地幅を論ずるに不及譬ば遊行の節は崇殺の氣七分遊行して凡三分の殺氣本位に止るなり是に向ひ犯す則は其氣に當て災禍あり此又口訣の趣なり
> 右大將軍金神遊行の用格は暦林簠簋循環暦長暦等に遊行雖出之謾りに不可犯之有口傳なんど記して戒置了

("These are the 金神's 遊行. The direction it goes to is above all to be
avoided; and the direction it has left is not to be used lightly either,
there is harm. … At a 遊行 seven parts of the killing breath go out and about
three parts stay in the seat; offend it and the disaster comes. This is the
oral teaching. On the use of 遊行 of the 大將軍 and 金神, the 暦林, 簠簋, 循環暦,
長暦 and others print them, 'but not to be offended lightly, there is an oral
tradition': so they warn." The titles as read on the block; the third not
certain.) On that teaching both directions a clash names are avoided, and the
seat as well: nothing needs to win. It is the book's own teaching, stated as
oral. Against it the almanacs of the 1920s free the seat (below).

The almanacs:

- 『家庭寶鑑』 昭和4年 (1928), img. 9, prints the two under separate heads,
  «金神四季の遊行日» and «平時遊行日», and the rule «金神遊行中は其の方凶とし本宮災なし遊行せざる時は本宮凶とす»
  (during the 遊行 that direction is bad and the seat has no harm; otherwise the
  seat is bad). It has 夏 丙午 西方, 秋 辛酉 南方, transposed against all the others.
- 『占の話』 (1921), img. 58–59: «金神の遊行日に二種ある», the second «四季に限らず».
  No rule.
- 『御重寶』 昭和3年 (1927), img. 5, **merges them**, under «金神遊行日»:

  > 春　甲寅日から五日間南方除けば他は吉　夏　丙寅日より五日間西方除けば他は吉
  > 秋　庚寅日より五日間北を除けば他は吉　冬　壬寅日より五日間東を除けば他は吉
  > 四季の土用中は戊寅の日より壬午の日まで五日間辰未戌丑の方へ遊行する故に此四隅を除けば他の方位は差支なし、本命納音火に屬するものは金神殺の祟り少なし

  ("Spring: from the 甲寅 day five days, apart from the south all else is good;
  summer: 丙寅, the west; autumn: 庚寅, the north; winter: 壬寅, the east. In the
  土用 of the four seasons, from 戊寅 to 壬午, five days, it goes to the 辰未戌丑
  directions, so apart from these four corners no direction is hindered. For those
  whose birth 納音 is fire the 金神's harm is little.") The §8 start days are gone,
  and each 寅 stay is tied to one season, which leaves no day with two claims.

**Q499 narrowed**: no old text rules. Three answers in later print: both avoided
and the seat too (1804); the two kept apart under names, without a rule (1928);
one list made of the two (1927). Which the paper 高島暦 of today follows is D12's.

**Q500.** HS [2] img. 6: «戊寅の日より五日中央にあり», no more. The 1927 almanac
answers it: the god is at the 丑未辰戌 corners, in 土用 only, and every other
direction is unhindered, which is what HK1919's small note «丑未辰戌» and its
denial of 十方塞 say together. **Answered for that almanac**; against it stands
only the 1804 teaching on the seat.

### The dates (Q532)

- **The 八将神 table.** The eight stood in the calendar's head in 756 with the
  branches of the table. The 簠簋内伝's own table is seen no earlier than the copy of
  1578 (HK1578 img. 10–11, all eight rows read, the same as HK1919's; its 大將軍
  gloss «故世人号三歳塞» where RD107 read HK1919 as 二年塞). So the table is far
  older than the book that prints it whole; **the book's date stays open**.
- **The 金神七殺方.** SGM img. 33 has it as item 八十八, with the small note and
  the 百忌暦 attribution, and goes on «又云金神方造犯土事切忌之若犯此法無所祈但三白九紫有氣之方量園林植竹林起樓閣掘池即轉其災當得其慶云々»
  (略要抄 names 安倍晴道 here, *OCR only*). The table:

  > 甲己年在午未申酉方　乙庚年在辰巳方　丙辛年在寅卯午未子丑方　丁壬年在寅卯戌亥方　戊癸年在申酉子丑方

  This is the 拾芥抄's table, in a manuscript which 橋本進吉 (img. 44–45) dates from
  its back papers and hand to no later than the early Muromachi, and whose contents
  he puts after 安倍宗明 (it cites him), of the time of Toba, at the earliest. He
  leaves its relation to the 拾芥抄 open and holds the composition not datable.
  That is his judgement, not read in any older record.
- **The rows in use.** The diaries KJ prints (RD93) fit the table: 寛治七 (1093, 癸酉)
  disputes the north (戊癸: 子丑); 永久二 (1114, 甲午) south (甲己: 午未); 久安四 and
  五 (1148 戊辰, 1149 己巳) «今明兩年金神在酉» (both rows hold 酉). And 玉海's «犯一神殺七人» of 1173 is the
  table's closing line in SGM, «已上作犯一神殺七人家人不足隣人慎之» (RD107 read «一拝» in
  the print; SGM's 神 is the sense). So those two rows at least were
  reckoned so by 1093–1149; the rows that differ between the 簠簋内伝's tables
  (乙庚, 丙辛) are not tested by any diary read.
- HS [1] img. 34 says of the 金神: that an almanac-maker's record of some three
  hundred years before (from 1804) called it a recent teaching not shown by the
  old masters, and that it then came into the 具注暦 and the 頒暦. No such record
  was seen.

**Narrowed**: use is dated, the two books are not.

### The 假名暦略註 (Q501)

**Answered.** RD107's "no open images" was wrong: both pids serve their images.
HR opens «假名暦 本名頒暦 畧註 / 寳暦甲戌元暦» (img. 2) and closes (img. 28):

> 右一條以岡部河内守一德本書寫　文化三年正月　檢校保己一

("This one item copied from the book of 岡部河内守一德. 文化三年 [1806], first
month. 檢校保己一.") It is a kana glossary, each entry headed by the almanac's kana
with its characters. KJ's quotations are on its pages, by eye: 大さい (img. 3),
金神 (img. 7: «金神 正説なし或説に庚申の神是を金神といふ七殺とは西方純金の氣を主どる方位也…
雜書に間日を書は誤なり»), 天一天上 (img. 13). So KJ's 「假名暦略註」 is this book. The
colophon makes 保己一 its copyist or printer from 岡部一德's text, not plainly its
author, though the catalogue and his lives name him. It also lists 大將軍遊行 (img. 4),
the eight, and 太白神 and 方違え with notes from 和訓栞 (upper margin, img. 7).

### The wheel (Q530, Q487)

**The Edo wheel**, 『伊勢内宮暦』 延享二 (乙丑), pid 2534320, img. 2, read with each label
turned upright. The ring has the twenty-four, with **南 at the top, 西 to the right,
北 at the bottom, 東 to the left**: clockwise from the top 午 丁 未 坤 申 庚 酉 辛 戌 乾 亥
壬 子 癸 丑 艮 寅 甲 卯 乙 辰 巽 巳 丙. So left and right are as on a map held with south up.

| Sector | Label | The 丑 year's table |
| --- | --- | --- |
| 庚 | あきの方 | 歳徳 in 庚 (乙庚) |
| 酉 | ふさがり | 大將軍 酉 |
| 戌 | さいけう | 歳刑 戌 |
| 亥 | 大おん | 大陰 亥 |
| 丑 | 大さい…, and beside it a label for the 黄幡 | 大歳 丑, 黄幡 丑 |
| 辰 | さいせつ, 金神 small | 歳殺 辰; 金神 乙庚 辰 |
| 巳 | 金神 | 金神 乙庚 巳 |
| 未 | さいは, with a second word, the 豹尾's (not certain) | 歳破 未, 豹尾 未 |

Every label fits the table, and the 歳刑 has the one sector 戌 of the 申酉戌 quarter.

**A 高島 almanac**, 『御暦寶』 昭和6年 (辛未), pid 2535572, img. 3, «吉凶方位»: an octagon
of the nine stars with the ring of twenty-four inside, **南 at the top** again, 西 to
the right, each god's name in the band outside its sector and no shading. 歳刑神 stands
with 歳破神 and 豹尾神 (and a 大金神) at the 丑 end of the ring, inside a stepped line;
whether the line takes in 艮 as well was not settled at this size. A 未 year has 歳刑
丑. The almanac's own column of the years before gives one branch (御重寶 昭和3年 img. 5:
«歳刑神 辰の方»; 家庭寶鑑 昭和4年: «歳刑神 申の方»). **Narrowed**: one branch in the
Edo wheel, the columns and a printed diagram of 1931; the paper 高島暦 of today not
seen (NDL holds 神宮館高島暦 of 1973–2002 by the catalogue, no images, no pid).

### Open

- Question: does the paper 高島暦 of today print the 金神's 遊行 as two lists, or
  merged as the 御重寶 of 昭和3年 has them, and does it free the god's seat during a
  遊行? (D12.)
- Question: the 簠簋内伝's copies of 1578 and the 寛永 years have neither 金神遊行 list and
  no 異説, and the 1632 print has both; are §6–§9 an addition of the printed text, or
  did the short copies cut them? A copy older than 1578 would decide.
- Question: why does the 暦林問答集 §11 add horses and cattle to the 歳破, when no
  Chinese source quoted in the 協紀辨方書 has them there? Is there a source for the
  clause in the 暦例 it cites?
- Question: where does the NDL exhibition's «家畜を求めるを吉» under the 歳破 come from?
  The page names no source.
- Question: who wrote the 假名暦略註: 岡部一德, whose book 保己一 says he copied, or
  保己一, as his lives say?
- Question: what is the date of the 簠簋内伝? (The date of the 拾芥抄's 金神七殺方 likewise,
  beyond "no later than the early Muromachi".)
- Question: on 1931's wheel, does the stepped line round the 歳刑 take in 艮?

Doubts in the text: the name in KK img. 42 (a form of 鼎); the kana of SGM img. 30
after 方; HR img. 6's verb after 畜類; the 永暦雑書's number before 十二; the third title
in HS [2] img. 7; the second word in the 未 sector of the Edo wheel.

### Searched and not found

- A text that calls livestock good towards the 歳破: not in the 暦林問答集, the 簠簋内伝, KK,
  HR, HS, こよみの友, the 1924–1928 almanacs; the NDL full-text search for 歳破 with 畜類,
  六畜, 牛馬, 家畜 and 吉 or 買, and 畜類を求, 畜類を買, 六畜を買, 六畜を求, 牛馬を買, 牛馬を求,
  歳破神, 歳破方 (2026-11-05): only the prohibitions above.
- A source line on the exhibition's page 「干支②方位神」: none on the page, no link to a
  reference list (2026-11-05).
- A commentary on the 拾芥抄 that discusses the 天一太白 sentence: the full-text search
  for 重可忌避, 自大将軍王相, 件大将軍方等, 日数久之故, 天一太白方 finds only the prints, the
  略要抄, 故実叢書 and 古事類苑.
- A rule for which 金神遊行 wins: not in HS, HR, 占の話 or the three almanacs; 金神遊行 and
  金神の遊行 in the full-text search, the first 25 hits of each.
- 日遊 with a direction outside the house: 日遊方 in the full-text search finds only the
  方鑒精義大成 (house only) and unrelated Chinese text.
- 金神 in the 二中歴 of the 史籍集覧 (pid 926468), its 方隅歷 and all pages: no hit in the
  machine text.
- A year head of the 具注暦 for 歳殺 and 黄幡 before 756: not looked for beyond KJ's pages.
- The 高島暦 of today: the NDL lists 神宮館高島暦 without images; 高島暦 in the full-text
  search finds only mentions.

## The Japanese almanac's last questions (RD172)

Read 2026-11-06, by eye on the NDL Digital Collections' images (IIIF, full size,
enlarged; no model), the NDL's machine text (the Lab full-text API) used to find
the pages and marked *OCR only* where nothing more was done, and the library
records of the NDL, Kyoto University and Tohoku University for dates. Questions
488, 490 and 623–629.

**Answer in short.**

| Question | State | In a line |
| --- | --- | --- |
| 488 how wide each god's direction | narrowed | A 1937 book of the 高島 name keeps the quarter as one view and says «今は之れを用ひず» (not used now); the 1931 diagram draws sectors of one to three branches; today's paper not seen |
| 490 the 大將軍's outings | answered for 1937, with 623 narrowed | The 1937 book prints the outings, six days each, in the order 東 中 北 南 西, and «此の遊行の間は本處に憚りなし»; the paper of today not seen |
| 623 the 金神's 遊行 in two lists or merged | narrowed | A 1928 almanac prints them as two lists with the rule on the seat; the 1927 one merged; the paper of today not seen |
| 624 §6–§9 added or cut | narrowed | A third short copy, 慶長16 (1611), has no list and no 異説; no copy older than 1578 found |
| 625 RM §11's livestock | dead end | No source found |
| 626 the exhibition's «家畜を求めるを吉» | dead end | Repeats 489/533 of RD163: no source on the page, none in any text read |
| 627 who wrote the 假名暦略註 | narrowed | The libraries catalogue it as 保己一's from the colophon alone; the colophon says copied from 岡部一德's book; no other record of 岡部一德's own text |
| 628 the date of the 簠簋内伝 | answered as far as the NDL goes | The NDL's own note: a forgery «鎌倉時代末期から室町時代までに成立» (late Kamakura to Muromachi) |
| 629 the stepped line on 1931's wheel | narrowed | The line enters the 艮 strip by a small notch; whether it is meant to take 艮 in is not decided by the picture |

Repeats: 626 is the exhibition half of 489/533 (RD163); 628's second half
repeats 532 (RD163); 623 and 490 each ask what "the printed almanac of today"
does, which no digitised page can show.

### The texts and the scans

- **萬曆三世相 : 永代雑書** (竜沢慎作 著, 高島易断講究所 編, 神宮館, 昭和12 [1937],
  pid 1032282), p. 153–154, img. 84–85 (cited MS37). PDM by the NDL's rights
  line as for RD163's other volumes.
- **家庭寶鑑** 昭和4年 (關西信託, 1928, pid 2535587), img. 9, again at full size.
- **御暦寶** 昭和6年 (高島易斷研究所本部 編纂, 神明館, 1930, pid 2535572), img. 3 at
  native size (4822 × 4400): the 吉凶方位 wheel.
- **簠簋内伝**, 慶長16 (1611) copy, 『三國相傳陰陽輨轄簠簋内傳金烏玉兎集』 5巻 (深宗 写,
  WA16-164, pid 2532305), img. 11–12 (cited HK1611); the NDL records of this
  copy, of the 天正6 copies (pid 2544991–2544993, WA16-51) and of the 簠簋抄 print
  of 正保4 (1647, pid 2606709; Kyoto University RB00033336).
- **假名暦本名頒暦畧註**: the Kyoto University record RB00028685 (和/か/035, 26 leaves)
  beside HR (RD163).

### 大將軍: the width, and the outings (Q488, Q490)

MS37 p. 153, img. 84, the 大將軍's paragraph, read on the scan:

> 大將軍は俗に三年塞がり又は單に塞がりといふ、火星の精、方伯の辰百事犯すべからず、之を犯せば三年死滅す、若し他人の領に宿留すること四十五日の後件の所より大將軍に當らば土を犯し造作すべからずともいふ、大將軍は十二支を四方に配し各々三年、寅卯辰の如きは東方に屬し、逆に一位退き北方を以て大將軍の所在と爲す巳午未の如き南方に屬す一位退き卯の方なり、一說に二干三支を忌むべしと例令ば卯の方に在れば甲乙と寅卯辰の方共にこれを忌む今は之

and, over the page, p. 154, img. 85:

> れを用ひず、又遊行の日あり。(其間日六日)
> 甲子より東に行きて己巳に本處に返る　戊子より中央に行きて癸巳に返る　壬子より北に行きて丁巳に返る　丙子より南に行きて辛巳に返る　庚子に西に行きて乙巳に返る
> 此の遊行の間は本處に憚りなし。大將軍は遊行の方は萬事に用ふべからず、金の精なれば深く恐るべく當るべからず。

("The 大將軍 is commonly called the three-year block, or simply the block; the
spirit of Mars (火星), the lord of the quarter's branch: nothing at all may be
done against it, and whoever does so is wiped out in three years. If one stays
forty-five days in another's land and then the place falls on the 大將軍, one
must not break ground or build there. The 大將軍 distributes the twelve
branches over the four quarters, three years each: 寅 卯 辰 belong to the east
and it goes back one place, so the north is its seat; 巳 午 未 belong to the
south and it goes back one place, so it is in 卯. One view says two stems and
three branches are to be avoided: for example, when it is in the 卯 direction,
甲 and 乙 and the directions 寅 卯 辰 are all avoided. Now this is not
used. There are also days of outing (six days between): from 甲子 it goes east
and returns to its place at 己巳; from 戊子 to the centre, back at 癸巳; from
壬子 to the north, back at 丁巳; from 丙子 to the south, back at 辛巳; on 庚子
to the west, back at 乙巳. During the outing there is no hindrance at its
place. In the direction of an outing nothing at all may be used; it being
the spirit of metal, one must fear it deeply and not meet it.")

(The book calls the god «火星の精» in the first lines and «金の精» on p. 154; the
two are left as printed.) What this gives:

- **The width (Q488).** The 暦林問答集's ruling that 寅, 甲, 卯, 乙 and 辰 are avoided
  together (§8) stands in the 1937 book as «一說», one view, and the book adds
  «今は之れを用ひず»: the wide reading is not used. Its own rule is one branch
  (the book's figure and its sentence «子の年は子の方、丑の年は丑の方を忌むべき»
  on p. 152 are for the 太歳). Its assignment of the runs agrees with the digests'
  table (RD92): the years 寅卯辰 are the east's, and the god sits one place back,
  at the north (子); the years 巳午未 are the south's and it sits at 卯. This is
  a Shōwa prose statement of how the seat is reached; it names no anchor year. The 1928 almanac says only «此方三年塞りと云ふ萬事凶»
  (家庭寶鑑 img. 9) and the 1930 one the same without a width.
- **A diagram.** 御暦寶 昭和6年 img. 3 (native size) draws the 吉凶方位 as a ring of
  the twenty-four mountains, inside an octagon of the nine stars, and the gods'
  names in sectors outside it; those sectors are **not** equal: one or two
  branches for the 大金神 and the 死符, a group of three (歳破, 歳刑, 豹尾, all 丑
  in a 未 year) in one sector, the rest wider, so the diagram does not give each
  god a fixed width, only the place of each name. No shading of a quarter.
- **The outings (Q490).** The 1937 book keeps them, in the order 東 中 北 南 西 (RM
  §54 has 卯, centre, 午, 酉, 子), **six days each from the 子 day to the 巳 day**
  (RM: five, 子 to 辰, and the return on the 巳 day); the 巳 day on which it
  returns is the day after RM's last. It says the seat has no hindrance during
  an outing («本處に憚りなし») and that the direction of the outing is bad for
  everything. The question's second half, an outing to the direction already
  held (甲子–戊辰 to 卯 in the eastern years), is not taken up by the book; it
  prints the first outing as «東». So the book keeps RM's two statements, the
  freeing of the seat and the badness of the direction gone to, and does not
  discuss their overlap. The paper 高島暦 of today is not seen.

### 金神 in the 1928 almanac (Q623)

家庭寶鑑 昭和4年 (1928), pid 2535587, img. 9, the 八將神方位 page, read on the scan:
the 金神 (with the picture of the god) sits in a box of the 八將神's page, left of
two lists: «金神四季の遊行日» (春 乙卯の日より五日間東方に遊ぶ; 夏 丙午の日より五日間南方;
秋 辛酉の日より五日間 [the page's reading, with 西] ; 冬 壬子の日より五日間北方) and a
second heading «平時遊行日» with five lines (甲寅 five days south, 丙寅 west, 戊寅 centre,
庚寅 north, 壬寅 east), and under both:

> 金神遊行中は其の方凶とし本宮災なし。遊行せざる時は本宮凶とす

("During the 金神's outing the direction it goes to is bad and its own seat is
free of harm. When it is not on an outing, its seat is bad.") The two lists
are two lists here and are not merged; RD163 read the 御重寶 of 昭和3年 (1927) as
merging them. The rule on the seat is the one the 簠簋内伝 §9 has (RD93). The
text beside the lists has 大金神 and 姫金神 and «金神の方位を犯せば七人まで殺す»
(OCR only for this last line). Whether today's paper prints two lists or one
is not shown by any record seen.

### The 簠簋内伝's copies and date (Q624, Q628)

**A third short copy.** The NDL's copy of 慶長16 (1611), 5 volumes, pid 2532305,
img. 11 (right page) lists the 八将神 in §-order as «第六歳殺神 … 不渡海川造作
則牛馬死», «第八豹尾神 … 向此方大小便凶宜不収六畜», then the 天徳神's months, and
«金神七殺之方» with the years: the years listed in rows after it; img. 12
(left page) continues the years and the 金神's sentence, which reads «右此金神者巨旦大王
精魂也七魄遊行而殺戮南閻浮提諸衆生故尤可厭之者也» ("This 金神 is the spirit of the
great king 巨旦; its seven souls go about and kill; so the beings of the
southern continent must avoid it above all"), then «三鏡之方», and the volume
closes (img. 12, left) with «三國相傳宣明暦註上巻終» and the copyist's colophon
«于時慶長拾六年辛亥三月中旬 朝熊岳 明王院 … 深宗書之» (the last characters not
read with certainty). There is no 金神遊行 list, no 異説 and no free days; the
word 遊行 occurs once, in the sentence about the seven souls. This is the form of
the 天正6 copies (HK1578, RD163), so three manuscripts of 1578–1611 are short and
the printing of 1632 has the lists. **Narrowed**: the short form is not one copy's
accident; no copy older than 1578 was found, so whether the lists are an addition
of the print or a cut of the copies stays open. The records of the 簠簋抄 (正保4,
1647: 簠簋内伝 with a commentary; Kyoto University RB00033336) and of the 寛文7
(1667) print at Tohoku (Fujiwara Bunko 藤原文/3835) state no colophon on their
pages.

**The date (Q628).** The NDL's note on the 1611 copy (record R100000039-I2532305,
解題): the work is handed down as by 安倍晴明 of the Heian period, and «鎌倉時代
末期から室町時代までに成立した偽書と考えられる». So the catalogue's answer is a
range, late Kamakura to Muromachi (about 1300–1570), and a forgery's attribution.
That does not narrow the 拾芥抄's 金神七殺方 (RD163, Q532): that is a separate
witness with its own range.

### 假名暦略註 (Q627)

Kyoto University's record (RB00028685, 假名暦本名頒暦畧註, other titles 寳暦甲戌元暦
and 假名暦略注; 1 volume, 26 leaves, 23.4 × 16.2 cm, no place or publisher) names 保己一
(塙保己一, 1746–1821) as the author and 1806 as the date, and gives its ground:
the colophon HR img. 28, «以岡部河内守一德本書寫 文化三年正月 檢校保己一». So the library
catalogues it as 保己一's from the colophon, which says copied. Tokyo and Tohoku
hold copies likewise under 保己一's name. A search for a record of 岡部一德's own
text, or of a work of that name before 1806, found none; the two lives of 保己一
the question names are not among the pages read. **Narrowed**: the colophon is
the only evidence either way, and it reads as a copy.

### 歳破 and livestock (Q625, Q626)

The clause in RM §11 («馬牛之類不可於其方求矣», above) was looked for in the Chinese
side once more: a search of the web for 歲破 with 六畜, 牛馬 and 求, 取 found only a passage
of 論衡 (Wikisource 論衡/73) that quotes a 移徙法 calling the place opposite the 太歲
歲破 and saying moving, building and marrying towards it are bad, and nothing on animals.
KK's rows (RD163) have livestock under 歳煞 (六畜) and 豹尾 only. **Dead end** for
Q625: no source for the clause. Q626, the exhibition's «家畜を求めるを吉»: **dead
end**, repeating RD163's 533.

### The wheel (Q629)

御暦寶 昭和6年 (辛未), pid 2535572, img. 3, at native size and enlarged five times:
the ring's inner cells at the bottom of the figure (south at the top, north at
the bottom, east at the left) run, left to right, 寅, 艮, 丑, 癸, 子, 壬. A line
runs round the sector that carries 歳刑神, 歳破神, 豹尾神 (with 大金神's name); on its
upper side the line enters the strip of 艮 by a small rectangular notch that
reaches the radial between 艮 and 丑. The sector then belongs to 丑 and takes a
slice of 艮's strip at its outer edge. Whether the printer meant 艮 as taken in or
only shifted the line to fit the writing is not decided by the picture. **Narrowed**,
not answered.

### Open

- Question: does the paper 高島暦 of today print the 大將軍's outings and the freeing of
  its seat as the 1937 book does (six days, 子 day to 巳 day, seat free), or as RM does
  (five days)? Only a copy of today's paper answers it.
- Question: is there a 簠簋内伝 copy older than 1578, with or without the 金神's two
  遊行 lists, 異説 and free days? A colophon or a catalogue record of the 室町 would
  decide.
- Question: who is 岡部河内守一德, and does his book exist apart from 保己一's copy?

Doubts in the text: the 1611 copy's colophon characters after 朝熊岳 明王院 and the
year's sexagenary name; the reading of the autumn line (西 or another) in the
家庭寶鑑's four seasons; «火星» against «金の精» in MS37 p. 153–154; the notch on 1931's
wheel.

### Searched and not found

- A source for the clause «馬牛之類不可於其方求» of the 歳破: not in KK's rows, the 論衡
  passage on the 移徙法 or a web search for 歲破 with 六畜, 牛馬 (2026-11-06).
- A copy of the 簠簋内伝 older than 1578: NDL (the records of 2532305, 2544991–2544993),
  Kyoto and Tohoku records read for dates only; none older.
- 岡部一德's own text, or any record of it: Kyoto, Tohoku, Tokyo records and a web
  search (2026-11-06); only 保己一's copy.
- 馬場真理子's 2024 article on the 暦略註 (時間学研究 15, pp. 15–31) and her 2017 one on
  the 暦林問答集 (東京大学リポジトリ, records/47693): bibliographic records only, no
  full text reachable (the repository answered 503).
- The 高島暦 of today: not seen; no record found beyond RD163's. 2026-11-16 (inv-c): NDL full-text search 日遊神 (12 books, eight read, above), 日遊神戊己, 日遊 癸巳 己酉, 日遊神 十七日, 天一神遊行方 0 hits; 歳破 + 馬牛 / 畜類 0 hits.
