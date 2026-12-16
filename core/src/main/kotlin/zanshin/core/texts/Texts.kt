/* This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/. */

package zanshin.core.texts

import zanshin.core.kyureki.Choku
import zanshin.core.kyureki.Ehou
import zanshin.core.kyureki.HasshoGod
import zanshin.core.kyureki.KyuSei
import zanshin.core.kyureki.Rokuyo
import zanshin.core.kyureki.Senjitsu
import zanshin.core.kyureki.Shuku
import zanshin.core.kyureki.SolarTerm
import zanshin.core.kyureki.StarRelation
import zanshin.core.kyureki.Tone
import zanshin.core.kyureki.Zassetsu
import zanshin.core.tibetan.AskerMeet
import zanshin.core.tibetan.AskerPlace
import zanshin.core.tibetan.MomentPlaces
import zanshin.core.tibetan.BeerDrunk
import zanshin.core.tibetan.BeerGiven
import zanshin.core.tibetan.EatenCount
import zanshin.core.tibetan.GrainMeasure
import zanshin.core.tibetan.LifePart
import zanshin.core.tibetan.LifeVerdict
import zanshin.core.tibetan.MomentGate
import zanshin.core.tibetan.SickLife
import zanshin.core.tibetan.MomentSquare
import zanshin.core.tibetan.SixtyCount
import zanshin.core.tibetan.SquareFate
import zanshin.core.tibetan.SquareGuard
import zanshin.core.tibetan.ZodiacSign
import zanshin.core.tibetan.GradedObstacle
import zanshin.core.tibetan.BuildingDoor
import zanshin.core.tibetan.BuildingSign
import zanshin.core.tibetan.Circle
import zanshin.core.tibetan.AskingSign
import zanshin.core.tibetan.LaDecline
import zanshin.core.tibetan.LaWander
import zanshin.core.tibetan.StartingCheck
import zanshin.core.tibetan.StartingPoint
import zanshin.core.tibetan.WombEnd
import zanshin.core.tibetan.TurtleClass
import zanshin.core.tibetan.ThirtyBoard
import zanshin.core.tibetan.ThirtyPoint
import zanshin.core.tibetan.DeadCut
import zanshin.core.tibetan.DeadOldKind
import zanshin.core.tibetan.DeadRebirth
import zanshin.core.tibetan.Animal
import zanshin.core.tibetan.BirthReckoning
import zanshin.core.tibetan.BadYearPebble
import zanshin.core.tibetan.HiddenWheel
import zanshin.core.tibetan.MatchWhole
import zanshin.core.tibetan.SiblingsWin
import zanshin.core.tibetan.SpouseKind
import zanshin.core.tibetan.BirthShare
import zanshin.core.tibetan.DpalByur
import zanshin.core.tibetan.BirthSet
import zanshin.core.tibetan.BirthWhole
import zanshin.core.tibetan.DeadWhole
import zanshin.core.tibetan.HundredKin
import zanshin.core.tibetan.MomentPeriod
import zanshin.core.tibetan.IllnessSpiritKind
import zanshin.core.tibetan.IllnessPebble
import zanshin.core.tibetan.IllnessYearPair
import zanshin.core.tibetan.IllnessHelper
import zanshin.core.tibetan.IllnessTreeVerdict
import zanshin.core.tibetan.IllnessAspect
import zanshin.core.tibetan.IllnessClass
import zanshin.core.tibetan.LineGroup
import zanshin.core.tibetan.LineStage
import zanshin.core.tibetan.BadYear
import zanshin.core.tibetan.MatchMeeting
import zanshin.core.tibetan.MatchMewa
import zanshin.core.tibetan.MatchParent
import zanshin.core.tibetan.MatchPlanet
import zanshin.core.tibetan.MatchTrigramLine
import zanshin.core.tibetan.MewaPathYear
import zanshin.core.tibetan.MatchReckoning
import zanshin.core.tibetan.matchStageGrade
import zanshin.core.tibetan.MatchTrigramKind
import zanshin.core.tibetan.PairLine
import zanshin.core.tibetan.PairList
import zanshin.core.tibetan.YearSexes
import zanshin.core.tibetan.PebbleColour
import zanshin.core.tibetan.PreciousPebble
import zanshin.core.tibetan.RaisingDay
import zanshin.core.tibetan.RaisingMonth
import zanshin.core.tibetan.RoundRead
import zanshin.core.tibetan.NiSha
import zanshin.core.tibetan.Sign
import zanshin.core.tibetan.Electional
import zanshin.core.tibetan.DayLetters
import zanshin.core.tibetan.HundredFeet
import zanshin.core.tibetan.Link
import zanshin.core.tibetan.ElementPair
import zanshin.core.tibetan.Karana
import zanshin.core.tibetan.Kinship
import zanshin.core.tibetan.Forces
import zanshin.core.tibetan.BirthChild
import zanshin.core.tibetan.BirthOmen
import zanshin.core.tibetan.PowerYear
import zanshin.core.tibetan.GroupCut
import zanshin.core.tibetan.YearPlace
import zanshin.core.tibetan.Element
import zanshin.core.tibetan.LunarDayClass
import zanshin.core.tibetan.Mansion
import zanshin.core.tibetan.PersonalDay
import zanshin.core.tibetan.PersonalMansion
import zanshin.core.tibetan.OwnDay
import zanshin.core.tibetan.SpecialDay
import zanshin.core.tibetan.SeasonReckoning
import zanshin.core.tibetan.TibetanFestival
import zanshin.core.tibetan.CombinationDay
import zanshin.core.tibetan.Direction
import zanshin.core.tibetan.CourseDay
import zanshin.core.tibetan.AnimalFall
import zanshin.core.tibetan.CourseFall
import zanshin.core.tibetan.EveryMonthFall
import zanshin.core.tibetan.HourFall
import zanshin.core.tibetan.DepartureFall
import zanshin.core.tibetan.SeasonMonth
import zanshin.core.tibetan.AnimalPlace
import zanshin.core.tibetan.ChineseHours
import zanshin.core.tibetan.nectarHours
import zanshin.core.tibetan.Fall
import zanshin.core.tibetan.GreatBlackDay
import zanshin.core.tibetan.MonthFall
import zanshin.core.tibetan.RahuBySeason
import zanshin.core.tibetan.CourseEvent
import zanshin.core.tibetan.EarthLordCourse
import zanshin.core.tibetan.EarthLordCourses
import zanshin.core.tibetan.MonthEntries
import zanshin.core.tibetan.GreatCombination
import zanshin.core.tibetan.Trigram
import zanshin.core.tibetan.Weekday
import zanshin.core.tibetan.Yoga
import zanshin.core.tibetan.Force
import zanshin.core.tibetan.Gender
import zanshin.core.tibetan.Care
import zanshin.core.tibetan.Harsh
import zanshin.core.tibetan.HarshYear
import zanshin.core.tibetan.KinObstacle
import zanshin.core.tibetan.LogMenPlace
import zanshin.core.tibetan.Pebbles
import zanshin.core.tibetan.Sector
import zanshin.core.tibetan.SmeBaObstacle
import zanshin.core.tibetan.ElementQuarter
import zanshin.core.tibetan.GraveMansion
import zanshin.core.tibetan.Humour
import zanshin.core.tibetan.MedicalSeason

/*
 * Readings shown on demand (SPEC §8). Each has a published source and a
 * licence; its text is in the catalog (`texts/texts.properties`). The default
 * is this project's own English statement of what the source says (MPL-2.0);
 * wording adapted from Japanese Wikipedia is CC BY-SA 4.0. Nothing under a
 * non-commercial licence: F-Droid would flag it as a non-free asset.
 */

enum class License {
    OWN, CC_BY_SA;

    val label: String get() = gloss(this)
}

data class Source(val title: String, val publisher: String, val url: String)

/**
 * The rows of a reading (SPEC §8.1, *The shape of a reading*, rule 3; ROADMAP X2), in the order a
 * sheet shows them, after the "good for" and "avoid" lists and before the app's workings. Each row is
 * a catalog entry `<reading>.<key>` beside the reading's own text ([Reading.rowKey]); its label is
 * the catalog term `ReadingRow.<NAME>`, so that it translates. No other rows: `CatalogTest` fails on
 * a row key that is not one of these.
 */
enum class ReadingRow(
    val key: String,
    /**
     * An omen or an attribute the almanac adds, not a ruling on the day's works: the sheet folds it under "More
     * from the almanac" (ROADMAP X13, the owner's D35), as it does the [ILLNESS] of an entry that has a [BIRTH].
     */
    val almanac: Boolean = false,
) {
    ALSO_CALLED("also_called"),
    NATURE("nature", almanac = true),
    DIRECTION("direction"),
    PRACTICE("practice"),
    STRONG("strong"),
    AVOID_START("avoid_start"),
    SETTING_OUT("setting_out"),
    RANK("rank"),
    REMEDY("remedy"),
    SPIRITS("spirits"),
    ILLNESS("illness"),
    RITES("rites"),
    LA("la"),
    BIRTH("birth", almanac = true),
    DEATH("death", almanac = true),
    LIVESTOCK("livestock", almanac = true),
    PLANET("planet", almanac = true),
    FOODS("foods", almanac = true),
    THROUGH_DAY("through_day"),
    WANDERS("wanders"),
    FREE_DAYS("free_days"),
    FALLS("falls"),
    ;

    val label: String get() = gloss(this)
}

/**
 * A sourced reading. Its text lives in the catalog (SPEC §8.2): the summary
 * under [key], its rows beside the entry's own text ([rowKey]), and the
 * wordings of the "good for" and "avoid" lists under `wording.<key>`. The
 * lists keep the source's wording, one catalog entry per wording, so
 * `Activities` can tell which act each one names.
 */
data class Reading(
    val goodKeys: List<String> = emptyList(),
    val avoidKeys: List<String> = emptyList(),
    val source: Source,
    val license: License = License.OWN,
    /** Further sources for parts of the summary, under the same licence. */
    val also: List<Source> = emptyList(),
    /** Catalog key of the summary, set by [keyed] for most readings; none in the catalog when the source gives only the lists. */
    val key: String = "",
    /** Catalog key of the text that fills the summary's {0}. */
    val arg: String? = null,
    /** Further texts for {0}, after [arg]'s: one earth lord doing several things on a day, in one entry. */
    val moreArgs: List<String> = emptyList(),
    /**
     * How a course by date fell on the shown day, the lines of its *How it falls* row (SPEC §8.1, rule 4), which the
     * engine names ([EarthLordCourses.fall]); a reading whose line is a text of the catalog has its own `.falls` row.
     */
    val falls: List<Fall> = emptyList(),
    /**
     * Further catalog keys whose rows join the reading's own, row by row, after them: a remedy the
     * source gives once for a group of entries (the nine-multiples', the tombs'), or a second fact
     * that bears on the entry (a bad stage's rite beside its aspect's decline).
     */
    val alsoRows: List<String> = emptyList(),
    /**
     * Catalog keys of the texts that follow the one under [key] in the paragraph: what the entry adds to its
     * class, whose text is written once under [key] (SPEC §8.1, rule 5; ROADMAP X13). A key with no text is left out.
     */
    val then: List<String> = emptyList(),
    /** The family whose one line [about] shows, where it is not [key]'s own. */
    val aboutOf: String? = null,
    /** A Together's Remedy row: [rowKeys]' remedies listed rite by rite, the most general first ([Rites]), not joined. */
    val listsRites: Boolean = false,
) {
    val summary: String
        get() = (listOf(key) + then).mapNotNull { Catalog.textOrNull(it) }.joinToString(" ") { fill(it) }

    /**
     * The one line that says what a thing of this family is ("What a lunar mansion is"), shown on every sheet under
     * its title (SPEC §8.1, ROADMAP X12; the owner's D33): `about.<Family>` of the catalog, the family the second
     * part of [key]. Null for a family whose readings explain themselves.
     */
    val about: String?
        get() = aboutKey?.let { Catalog.textOrNull(it) }

    val aboutKey: String?
        get() = (aboutOf ?: key.split('.').takeIf { it.size > 1 && it[0] == "reading" }?.get(1))?.let { "about.${ABOUT_OF[it] ?: it}" }

    /**
     * The catalog key the reading's rows stand beside: under a family's note (`reading.<Family>`,
     * filled with {0}), the entry's own text that [arg] names; else [key], the entry itself, whose
     * [arg] is a part of the day (an earth lord's strike, today's line).
     */
    val rowKey: String
        get() = arg?.takeIf { it.startsWith("reading.") && key.count { c -> c == '.' } == 1 } ?: key

    /** The keys the reading's rows stand beside: [rowKey], then [alsoRows]. */
    val rowKeys: List<String>
        get() = listOf(rowKey) + alsoRows

    /**
     * The reading's rows in [ReadingRow]'s order, each filled as the summary is, {0} taking [arg]'s text; a row
     * that more than one of [rowKeys] holds is their texts joined, in that order. *How it falls* is [falls]'
     * lines where the catalog has no such row.
     */
    val rows: List<Pair<ReadingRow, String>>
        get() = ReadingRow.entries.mapNotNull { row ->
            rowKeys.mapNotNull { k -> Catalog.textOrNull("$k.${row.key}") }.takeIf { it.isNotEmpty() }
                ?.let { texts -> if (listsRites && row == ReadingRow.REMEDY) Rites.list(texts).joinToString("\n") { "• $it" } else texts.joinToString("; ") }
                ?.let { row to fill(it) }
                ?: (row to fallLines(falls)).takeIf { row == ReadingRow.FALLS && falls.isNotEmpty() }
        }

    private fun fill(text: String): String = arg?.let { a -> Catalog.fill(text, (listOf(a) + moreArgs).joinToString(" ") { Catalog.text(it) }) } ?: text

    /** Whether [row] stands folded under "More from the almanac" ([ReadingRow.almanac]). */
    fun folds(row: ReadingRow): Boolean =
        row.almanac || row == ReadingRow.ILLNESS && rowKeys.any { Catalog.textOrNull("$it.${ReadingRow.BIRTH.key}") != null }

    val good: List<String> get() = goodKeys.map { Catalog.text("wording.$it") }
    val avoid: List<String> get() = avoidKeys.map { Catalog.text("wording.$it") }

    private companion object {
        /** The families explained by another's line: Rāhu's courses, the two spears, what stands by its class. */
        val ABOUT_OF = mapOf(
            "RahuGeneral" to "Rahu", "RahuMonth" to "Rahu", "RahuSeason" to "Rahu", "GreatSpear" to "Spear",
            "WorksSign" to "DusSbyor", "YearDecline" to "YearSector", "Mansion" to "MansionClass", "GreatBlackDay" to "EarthLord",
        )
    }
}

/**
 * A date as an ordinal, "8th", «8-е»: the catalog's `DateOrdinal.<category>` with the number, the
 * category English's (one: 1st, 21st; two: 2nd, 22nd; few: 3rd, 23rd; other), so that a language
 * whose ordinals do not change by the number gives all four the same.
 */
fun dateOrdinal(n: Int): String {
    val category = when {
        n % 100 in 11..13 -> "other"
        n % 10 == 1 -> "one"
        n % 10 == 2 -> "two"
        n % 10 == 3 -> "few"
        else -> "other"
    }
    return Catalog.format("DateOrdinal.$category", n.toString())
}

/**
 * The *How it falls* line of a course (SPEC §8.1, rule 4), the line of its table that holds the shown day:
 * "the 8th, 18th and 28th of the spring months; today the 8th of the first month of spring", "the 15th and
 * 28th of the first month of spring; today the 15th", "the dragon and sheep days of the first month of
 * spring; today a sheep day, in the warmth of the morning".
 */
fun fallLine(f: Fall): String {
    fun month(season: Int) = Catalog.text("CourseFall.month.$season")
    val line = when (f) {
        is CourseFall -> Catalog.format(
            "CourseFall.line",
            Catalog.format("CourseFall.dates", *f.dates.map(::dateOrdinal).toTypedArray()),
            Catalog.text("CourseFall.season.${f.quarter}"),
            dateOrdinal(f.date),
            month(f.season),
        )
        is MonthFall -> when {
            f.dates.size == 1 -> Catalog.format("CourseFall.once", dateOrdinal(f.date), month(f.season))
            f.dates.size == 30 -> Catalog.format("CourseFall.every", month(f.season), dateOrdinal(f.date))
            f.dates.size >= 20 -> Catalog.format("CourseFall.allBut", month(f.season), dateList((1..30).toSet() - f.dates), dateOrdinal(f.date))
            else -> Catalog.format("CourseFall.month", dateList(f.dates), month(f.season), dateOrdinal(f.date))
        }
        is AnimalFall -> Catalog.format(
            if (f.wholeSeason) "CourseFall.seasonAnimals" else "CourseFall.animals",
            joined(Animal.entries.filter { it in f.animals }.map(::animalOf)),
            if (f.wholeSeason) Catalog.text("CourseFall.season.${f.season / 3}") else month(f.season),
            animalOf(f.animal),
        )
        is EveryMonthFall -> Catalog.format("CourseFall.everyMonth", dateList(f.dates), dateOrdinal(f.date))
        is HourFall -> Catalog.format("HourFall.${f.rule}", *f.terms.map(::fallTerm).toTypedArray())
        is DepartureFall -> Catalog.format("DepartureFall.${f.rule}", *f.terms.map(::fallTerm).toTypedArray())
    }
    val at = f.at?.let { key ->
        key.removePrefix("CourseAt.hour.").takeIf { it != key }?.let { Catalog.format("CourseAt.hour", animalOf(Animal.valueOf(it))) } ?: Catalog.text(key)
    }
    return at?.let { Catalog.format("CourseFall.at", line, it) } ?: line
}

/** The lines of a *How it falls* row: one line, or several, each under what the course does on it, one to a line. */
fun fallLines(falls: List<Fall>): String {
    val lines = falls.map { it to fallLine(it) }.distinctBy { it.second }
    return lines.singleOrNull()?.second
        ?: lines.joinToString("\n") { (f, line) -> f.label?.let { Catalog.format("CourseFall.labelled", Catalog.text(it), line) } ?: line }
}

/** An animal as a line names its day or hour: "dragon", «дракона». */
private fun animalOf(a: Animal): String = Catalog.text(glossKey(a, "of"))

/** One term of an [HourFall]'s line, as its doc says. */
private fun fallTerm(t: Any): String = when (t) {
    is Animal -> animalOf(t)
    is AnimalPlace -> Catalog.text(glossKey(t.animal, "place"))
    is SeasonMonth -> Catalog.text("CourseFall.month.${t.season}")
    is Enum<*> -> Catalog.textOrNull(glossKey(t, "inText")) ?: Catalog.text(glossKey(t))
    is List<*> -> joined(t.map { fallTerm(it!!) })
    else -> t.toString()
}

/** Dates in order, three or more in a row as a range: "the 10th, 17th to 22nd and 24th to 30th". */
private fun dateList(dates: Set<Int>): String {
    val runs = mutableListOf<IntRange>()
    for (d in dates.sorted()) if (runs.isNotEmpty() && runs.last().last == d - 1) runs[runs.lastIndex] = runs.last().first..d else runs += d..d
    return joined(
        runs.flatMap { r ->
            if (r.count() >= 3) listOf(Catalog.format("CourseFall.range", dateOrdinal(r.first), dateOrdinal(r.last))) else r.map(::dateOrdinal)
        },
    )
}

/** "a, b and c", in the catalog's words. */
private fun joined(items: List<String>): String =
    if (items.size < 2) {
        items.joinToString()
    } else {
        Catalog.format("CourseFall.and", items.dropLast(1).reduce { a, b -> Catalog.format("CourseFall.comma", a, b) }, items.last())
    }

/** Readings keyed by term, each summary under `reading.<Enum>.<NAME>`. */
private fun <E : Enum<E>> keyed(vararg entries: Pair<E, Reading>): Map<E, Reading> =
    entries.associate { (e, r) -> e to r.copy(key = "reading.${glossKey(e)}") }

/**
 * Keyed readings under their family's note (SPEC §8.1, rule 5): the summary is `reading.<Enum>`, a
 * sentence the whole family shares, its {0} filled with the entry's own text, where the rows stand too.
 */
private fun <E : Enum<E>> Map<E, Reading>.underNote(): Map<E, Reading> =
    mapValues { (_, r) -> r.copy(key = r.key.substringBeforeLast('.'), arg = r.key) }

/**
 * Sources name a text by its English name first, then its title in Tibetan
 * script and in Wylie, in brackets (SPEC §8): the Wylie as BDRC catalogues
 * it, so that the text can be found there.
 */
object Sources {
    private const val WHITE_BERYL = "The White Beryl (ཕུག་ལུགས་རྩིས་ཀྱི་ལེགས་བཤད་མཁས་པའི་མགུལ་རྒྱན་བཻཌཱུར་དཀར་པོའི་དོ་ཤལ, Phug lugs rtsis kyi legs bshad mkhas pa'i mgul rgyan bai DUr dkar po'i do shal)"
    private const val KUN_PHAN_ME_LONG_TITLE = "The Stainless All-Benefiting Mirror (འབྲས་རྩིས་བཻ་དཀར་དགོངས་དོན་དྲི་མེད་ཀུན་ཕན་མེ་ལོང, 'Bras rtsis bai dkar dgongs don dri med kun phan me long)"
    val TODAN_ROKUYO = Source("こよみ博物館「六曜」", "株式会社トーダン (Todan)", "https://www.todan.co.jp/koyomi_museum/basic/rekichu/6.html")
    val TODAN_CHOKU = Source("こよみ博物館「十二直」", "株式会社トーダン (Todan)", "https://www.todan.co.jp/koyomi_museum/basic/rekichu/12.html")
    val TODAN_SHUKU = Source("こよみ博物館「二十八宿」", "株式会社トーダン (Todan)", "https://www.todan.co.jp/koyomi_museum/basic/rekichu/28.html")
    val WP_ROKUYO = Source("六曜", "Japanese Wikipedia", "https://ja.wikipedia.org/wiki/六曜")
    val WP_KAGEDAN = Source("暦注下段", "Japanese Wikipedia", "https://ja.wikipedia.org/wiki/暦注下段")
    val WP_ICHIRYU = Source("一粒万倍日", "Japanese Wikipedia", "https://ja.wikipedia.org/wiki/一粒万倍日")
    val WP_FUJOJU = Source("不成就日", "Japanese Wikipedia", "https://ja.wikipedia.org/wiki/不成就日")
    val WP_SANRINBO = Source("三隣亡", "Japanese Wikipedia", "https://ja.wikipedia.org/wiki/三隣亡")
    val WP_TENICHI = Source("天一神", "Japanese Wikipedia", "https://ja.wikipedia.org/wiki/天一神")
    val WP_HASSEN = Source("八専", "Japanese Wikipedia", "https://ja.wikipedia.org/wiki/八専")
    val WP_JIPPO = Source("十方暮", "Japanese Wikipedia", "https://ja.wikipedia.org/wiki/十方暮")
    val WP_TSUCHI = Source("犯土", "Japanese Wikipedia", "https://ja.wikipedia.org/wiki/犯土")
    val WP_KOSHIN = Source("庚申待", "Japanese Wikipedia", "https://ja.wikipedia.org/wiki/庚申待")
    val WP_KYUSEI = Source("九星", "Japanese Wikipedia", "https://ja.wikipedia.org/wiki/九星")
    val WP_KIGAKU = Source("九星気学", "Japanese Wikipedia", "https://ja.wikipedia.org/wiki/九星気学")
    val WP_TOSHITOKU = Source("歳徳神", "Japanese Wikipedia", "https://ja.wikipedia.org/wiki/歳徳神")
    /** The 八将神's directions by the year where the 暦林問答集 gives no rule (ROADMAP K5, RD92); facts only. */
    val WP_HASSHO = Source("八将神", "Japanese Wikipedia", "https://ja.wikipedia.org/wiki/八将神")
    val WP_OBON = Source("お盆", "Japanese Wikipedia", "https://ja.wikipedia.org/wiki/お盆")
    /** The 三箇の悪日 by birth year: the classical text, read on the NDL scan, and koyomi8's table of it. */
    val FUKI_NAIDEN = Source(
        "The Hoki Naiden, Collection of the Golden Crow and the Jade Hare (三國相傳陰陽輨轄簠簋内傳金烏玉兎集, Sangoku sōden on'yō kankatsu hoki naiden kin'u gyokuto shū), vol. 1,「三箇悪日」, 田中太右衛門, 1919",
        "国立国会図書館デジタルコレクション (NDL)",
        "https://dl.ndl.go.jp/pid/1911335/1/20",
    )
    /** 金神's directions by the year's stem, its wanderings and its free days: the same printing, vol. 1, §5, §7–§9. */
    val FUKI_NAIDEN_KONJIN = Source(
        "The Hoki Naiden, Collection of the Golden Crow and the Jade Hare (三國相傳陰陽輨轄簠簋内傳金烏玉兎集, Sangoku sōden on'yō kankatsu hoki naiden kin'u gyokuto shū), vol. 1,「金神七殺方」to「金神四季間日事」, 田中太右衛門, 1919",
        "国立国会図書館デジタルコレクション (NDL)",
        "https://dl.ndl.go.jp/pid/1911335/1/11",
    )
    /**
     * The 旧暦 page's first voice (SPEC §8.1, ROADMAP D8): 賀茂在方's questions and answers of 1414, read on the
     * NDL's scan of the 群書類從 woodblock (docs/sources/kyureki.md, K3-R); public domain.
     */
    val RYAKURIN = Source(
        "Questions and Answers from the Forest of the Calendar (暦林問答集, Rekirin mondōshū), 賀茂在方, 1414, in 群書類從 vol. 506",
        "国立国会図書館デジタルコレクション (NDL)",
        "https://dl.ndl.go.jp/pid/14488380",
    )
    /** 歳下食 by the year's branch, a second witness to Wikipedia's table, read on the NDL scan. */
    val DOKUSEN_EKIGAKU = Source(
        "The Complete Book of Divination (独占易学全書, Dokusen ekigaku zensho), ed. 開運館,「歳下食日」, 又間精華堂, Osaka 1901, p. 54",
        "国立国会図書館デジタルコレクション (NDL)",
        "https://dl.ndl.go.jp/pid/760758/1/29",
    )
    val KOYOMI8_GEDAN = Source("暦注の説明（その３）・下段について", "こよみのページ (koyomi8.com)", "https://koyomi8.com/sub/rekicyuu_doc03.html")
    val KB_TORA = Source("「寅の日」, in the Great Dictionary of the Japanese Language, Selected Edition (精選版 日本国語大辞典, Seisenban Nihon kokugo daijiten)", "Kotobank", "https://kotobank.jp/word/寅の日")
    val KB_MI = Source("「巳の日」, in the Great Dictionary of the Japanese Language, Selected Edition (精選版 日本国語大辞典, Seisenban Nihon kokugo daijiten)", "Kotobank", "https://kotobank.jp/word/巳の日")
    val KB_KINOENE = Source("「甲子」, in the Encyclopedia Nipponica (日本大百科全書, Nihon daihyakka zensho) and the World Encyclopedia (世界大百科事典, Sekai daihyakka jiten)", "Kotobank", "https://kotobank.jp/word/甲子")
    /** The deities' yearly days of the 旧暦 page (ROADMAP T6.5; docs/sources/deity-days.md, RD412, RD413). */
    val TOTO_SAIJIKI = Source(
        "The Eastern Capital's Year of Rites (東都歳事記, Tōto saijiki), 斎藤月岑, 1838, vols. 1–2",
        "国立国会図書館デジタルコレクション (NDL)",
        "https://dl.ndl.go.jp/pid/8369317",
    )
    val TOTO_SAIJIKI_AUTUMN = Source(
        "The Eastern Capital's Year of Rites (東都歳事記, Tōto saijiki), 斎藤月岑, 1838, vols. 3–4",
        "国立国会図書館デジタルコレクション (NDL)",
        "https://dl.ndl.go.jp/pid/8369318",
    )
    val HINAMI_KIJI = Source(
        "Kyoto's Rites Day by Day (日次紀事, Hinami kiji), 黒川道祐, the first month",
        "国立国会図書館デジタルコレクション (NDL)",
        "https://dl.ndl.go.jp/pid/1170263/1/40",
    )
    val HINAMI_KIJI_ELEVENTH = Source(
        "Kyoto's Rites Day by Day (日次紀事, Hinami kiji), 黒川道祐, the eleventh month",
        "国立国会図書館デジタルコレクション (NDL)",
        "https://dl.ndl.go.jp/pid/1170283/1/17",
    )
    val DAIGOJI_GODAIRIKI = Source("五大力尊仁王会｜年中行事", "醍醐寺 (Daigo-ji)", "https://www.daigoji.or.jp/event/detail1.html")
    val KB_HATSUUMA = Source("「初午」 and 「伏見稲荷大社」, in the Encyclopedia Nipponica (日本大百科全書) and the World Encyclopedia (世界大百科事典)", "Kotobank", "https://kotobank.jp/word/初午")
    val KB_HATSUFUDO = Source("「初不動」, in the Great Dictionary of the Japanese Language, Selected Edition (精選版 日本国語大辞典), and 「縁日」, in the World Encyclopedia (世界大百科事典)", "Kotobank", "https://kotobank.jp/word/初不動")
    val KB_SHIMAN = Source("「四万六千日」, in the Encyclopedia Nipponica (日本大百科全書) and the World Encyclopedia (世界大百科事典)", "Kotobank", "https://kotobank.jp/word/四万六千日")
    val KB_JIZOBON = Source("「地蔵盆」, in the Encyclopedia Nipponica (日本大百科全書) and the World Encyclopedia (世界大百科事典)", "Kotobank", "https://kotobank.jp/word/地蔵盆")
    val KB_OHARAE = Source("「大祓」 and 「茅の輪」, in the Encyclopedia Nipponica (日本大百科全書) and the Yamakawa Dictionary of Japanese History (山川 日本史小辞典)", "Kotobank", "https://kotobank.jp/word/大祓")
    val KB_JUYA = Source("「十夜」, in the Encyclopedia Nipponica (日本大百科全書) and the World Encyclopedia (世界大百科事典)", "Kotobank", "https://kotobank.jp/word/十夜")
    val KAJITSU_TOSHINAMIGUSA = Source(
        "The Year's Waves of Flowers and Fruit (華実年浪草, Kajitsu toshinami-gusa), 三余斎麁文, 1783, winter vol. 2",
        "国立国会図書館デジタルコレクション (NDL)",
        "https://dl.ndl.go.jp/pid/2556913/1/17",
    )
    val KB_HATSUYUME = Source("「初夢」, in the Encyclopedia Nipponica (日本大百科全書, Nihon daihyakka zensho)", "Kotobank", "https://kotobank.jp/word/初夢-115268")
    val MORISADA_MANKO = Source(
        "Morisada's Sketches (守貞謾稿, Morisada mankō), 喜田川守貞, the author's manuscript, book 26",
        "国立国会図書館デジタルコレクション (NDL)",
        "https://dl.ndl.go.jp/pid/2592412/1/10",
    )
    val KB_NEMATSURI = Source("「子祭」, in the Great Dictionary of the Japanese Language, Selected Edition (精選版 日本国語大辞典) and デジタル大辞泉", "Kotobank", "https://kotobank.jp/word/子祭")
    val KB_DAIGOJI = Source("「醍醐寺」 and 「五大力菩薩」, in the Encyclopedia Nipponica (日本大百科全書) and the World Encyclopedia (世界大百科事典)", "Kotobank", "https://kotobank.jp/word/醍醐寺")
    val NAOJ_SEKKU = Source("暦Wiki「節句」", "国立天文台 暦計算室 (NAOJ)", "https://eco.mtk.nao.ac.jp/koyomi/wiki/C0E1B6E7.html")
    val NAOJ_JUSANYA = Source("暦Wiki「中秋の名月とは/十三夜」", "国立天文台 暦計算室 (NAOJ)", "https://eco.mtk.nao.ac.jp/koyomi/wiki/C3E6BDA9A4CECCBEB7EEA4C8A4CF2FBDBDBBB0CCEB.html")
    val NAOJ_ZASSETSU = Source("暦Wiki「雑節とは？」", "国立天文台 暦計算室 (NAOJ)", "https://eco.mtk.nao.ac.jp/koyomi/wiki/B5A8C0E12FBBA8C0E1A4C8A4CFA1A9.html")
    val NAOJ_SEKKI = Source("こよみ用語解説「二十四節気」", "国立天文台 暦計算室 (NAOJ)", "https://eco.mtk.nao.ac.jp/koyomi/faq/24sekki.html")
    val NAOJ_SEKKI_WIKI = Source("暦Wiki「季節/二十四節気とは？」, 「節月」", "国立天文台 暦計算室 (NAOJ)", "https://eco.mtk.nao.ac.jp/koyomi/wiki/B5A8C0E12FC6F3BDBDBBCDC0E1B5A4A4C8A4CFA1A9.html")
    val KOYOMI8_SEKKI = Source("二十四節気・解説", "こよみのページ (koyomi8.com)", "https://koyomi8.com/24doc.html")

    /** The 24 terms' glosses, image 7 of the NDL's scan (docs/sources/kyureki.md, K6-R); public domain. */
    val KOYOMI_BINRAN = Source(
        "The Almanac Handbook (こよみ便覧, Koyomi binran), 太玄斎 校訂, 江戸, 蔦屋重三郎, 天明7 (1787)",
        "National Diet Library Digital Collections",
        "https://dl.ndl.go.jp/pid/2536637/1/7",
    )
    val FPMT_HAIR = Source(
        "From the Sutra Chapter of Bodhisattva's Hair: Pacifying the Date of Cutting Hair, tr. Lama Zopa Rinpoche (བླ་མ་བཟོད་པ་རིན་པོ་ཆེ, bla ma bzod pa rin po che), 2008",
        "FPMT",
        "https://fpmt.org/wp-content/uploads/teachers/zopa/advice/pdf/cutting_hair_advice_lzr08.pdf",
    )
    val RABTEN = Source("Tibetan Calendar 2026, Fire-Horse Year 2153", "Edition Rabten", "https://www.rabten.eu/downloads/calendarEN.pdf")
    val WHITE_BERYL_PEBBLES = Source(
        "$WHITE_BERYL, Desi Sangye Gyatso (སྡེ་སྲིད་སངས་རྒྱས་རྒྱ་མཚོ, sde srid sangs rgyas rgya mtsho), ff. 248b–254a and 295b–299a, with the " +
            "Moonbeams (འབྱུང་རྩིས་མན་ངག་ཟླ་བའི་འོད་ཟེར, 'Byung rtsis man ngag zla ba'i 'od zer) of Lochen Dharmaśrī (ལོ་ཆེན་དྷརྨ་ཤྲཱི, lo chen d+har+ma shrI), ff. 28a/b and 31b–32a; " +
            "the four aspects ff. 156a/b, 158a",
        "BDRC W1KG12714",
        "https://library.bdrc.io/show/bdr:MW1KG12714",
    )
    /** The senses of the rites and spirits behind the catalog's `word.*` lines ([Words]); the lines are our own. */
    val DICTIONARIES = Source(
        "The Great Tibetan-Chinese Dictionary (བོད་རྒྱ་ཚིག་མཛོད་ཆེན་མོ, Bod rgya tshig mdzod chen mo), with the Rangjung Yeshe and Ives Waldo dictionaries, as keyed in Christian Steinert's Tibetan dictionary set",
        "Christian Steinert",
        "https://github.com/christiansteinert/tibetan-dictionary",
    )
    /** The White Beryl, 1996 edition; [pages] names the section, the pages are the printed ones (chapter 33 in vol. 2). */
    private fun whiteBeryl(pages: String, volume: Int = 2) = Source(
        "$WHITE_BERYL, Desi Sangye Gyatso (སྡེ་སྲིད་སངས་རྒྱས་རྒྱ་མཚོ, sde srid sangs rgyas rgya mtsho), 1685; China Tibetology Publishing House " +
            "(ཀྲུང་གོའི་བོད་ཀྱི་ཤེས་རིག་དཔེ་སྐྲུན་ཁང, krung go'i bod kyi shes rig dpe skrun khang), Beijing 1996, vol. $volume, $pages",
        "BDRC MW2CZ8040",
        "https://library.bdrc.io/show/bdr:MW2CZ8040",
    )
    /** Vol. 1, chapter 21's signs of the years of life and chapter 24, the obstacle years (SPEC §5.9, docs/sources/year-of-life.md). */
    val WHITE_BERYL_YEAR_OF_LIFE = whiteBeryl("chapter 21, pp. 255–258, and chapter 24, pp. 380–416", volume = 1)
    /** A bad stage of the energy: its rank (ch. 21), the aspect in decline (ch. 24, p. 409) and the stage's spirits and rite (ch. 25, pp. 440–442). */
    val WHITE_BERYL_YEAR_STAGES = whiteBeryl("chapter 21, p. 258, chapter 24, p. 409, and chapter 25, pp. 440–442", volume = 1)
    /** Each element's illness, its seat, door and signs (ROADMAP H2a, docs/sources/health.md, RD12, RD22). */
    val WHITE_BERYL_ELEMENT_ILLNESS = whiteBeryl("chapter 25, pp. 435 and 438–439", volume = 1)
    /** The illness and spirit by the trigram, the day and the mewa of falling ill (ROADMAP H2b, corpus/wb/ch25.md). */
    val WHITE_BERYL_ILLNESS_ONSET = whiteBeryl("chapter 25, pp. 427–435", volume = 1)
    /** The board of the fifteen starting points, the pebble door, the plank-trees and the spirit by black count (ROADMAP H2g). */
    val WHITE_BERYL_ILLNESS_BOARD = whiteBeryl("chapter 25, pp. 417–425", volume = 1)
    /** The illness named by five element pebbles and their split (ROADMAP H2c). */
    val WHITE_BERYL_ILLNESS_FIVE = whiteBeryl("chapter 25, pp. 435–436, with the notes in vol. 2, p. 497", volume = 1)
    /** The nineteen pebbles, the weekday's planet and the trigram's reward (ROADMAP H2d). */
    val WHITE_BERYL_ILLNESS_NINETEEN = whiteBeryl("chapter 25, pp. 445–448, with the notes in vol. 2, p. 498", volume = 1)
    /** The trigram's ransom and the rite of fleeing (ROADMAP H2d). */
    val WHITE_BERYL_ILLNESS_RITES = whiteBeryl("chapter 25, pp. 443–445", volume = 1)
    /** The progressed year, the sky year and the ransom by the year animal (ROADMAP H2e). */
    val WHITE_BERYL_ILLNESS_YEAR = whiteBeryl("chapter 25, pp. 426–427 and 429–431, with the notes in vol. 2, p. 496", volume = 1)
    /** The nine classes of the fifteen and their rites (ROADMAP R5, docs/sources/verdicts.md, RD58; claims/illness-classes-by-difference.md). */
    val WHITE_BERYL_ILLNESS_CLASSES = whiteBeryl("chapter 25, p. 425, with the notes in vol. 2, pp. 495–496", volume = 1)
    /** The twelve stages of the hearth-keeper and the people the sick need (ROADMAP H2f). */
    val WHITE_BERYL_ILLNESS_STAGES = whiteBeryl("chapter 25, pp. 440–442 and 445, with the notes in vol. 2, p. 498", volume = 1)
    /** The predictive pebbles (ch. 24, pp. 380–385), each place counted once by its colour and a tie speckled by Mipham's notes (vol. 2, pp. 490 and 495; D16). */
    val WHITE_BERYL_PREDICTIVE = whiteBeryl("chapter 24, pp. 380–385, with the notes in vol. 2, pp. 490 and 495", volume = 1)
    /** Whose aspect matters most (ch. 20, p. 242) and the black pebbles to be treated in earnest (ch. 24, pp. 415–416). */
    val WHITE_BERYL_YEAR_CARE = whiteBeryl("chapter 20, p. 242, and chapter 24, pp. 415–416", volume = 1)
    /** The year of age together: the four classes' verdicts gathered (ch. 24, p. 385) and each obstacle weighed by Mipham's notes (vol. 2, pp. 492–495; D17). */
    val WHITE_BERYL_YEAR_TOGETHER = whiteBeryl("chapter 24, p. 385, with the notes in vol. 2, pp. 492–495", volume = 1)
    val WHITE_BERYL_HOUSEHOLD = whiteBeryl("chapter 24, pp. 385–387 and 415, with the notes in vol. 2, pp. 490–491", volume = 1)
    /** Vol. 1, chapter 22's natal trigram and the births on each trigram (ROADMAP P2, docs/sources/year-of-life.md, RD13–RD14). */
    val WHITE_BERYL_BIRTH = whiteBeryl("chapter 22, pp. 261 and 286–288, with the notes in vol. 2, p. 476", volume = 1)
    /** The birth reckoning's five children by the natal trigram (ROADMAP R2, docs/sources/year-of-life.md, RD13). */
    val WHITE_BERYL_BIRTH_CHILDREN = whiteBeryl("chapter 22, p. 294", volume = 1)
    /** The parents' trigrams at the birth (ROADMAP R2, docs/sources/year-of-life.md, RD13). */
    val WHITE_BERYL_PARENTS_TRIGRAMS = whiteBeryl("chapter 22, p. 326", volume = 1)
    /** The cutting and tearing among one's own aspects (ROADMAP R2, docs/sources/year-of-life.md). */
    val WHITE_BERYL_CUTS = whiteBeryl("chapter 22, pp. 281–283", volume = 1)
    /** The first, middle and last years (ROADMAP R2, docs/sources/year-of-life.md). */
    val WHITE_BERYL_YEAR_PLACE = whiteBeryl("chapter 22, pp. 283–284", volume = 1)
    /** The marriage match's years: the kinds not joined and the bad years (ROADMAP R3, docs/sources/marriage.md). */
    val WHITE_BERYL_MATCH_YEARS = whiteBeryl("chapter 23, pp. 351–354", volume = 1)
    /** The marriage match's natal trigrams (ROADMAP R3, docs/sources/marriage.md). */
    val WHITE_BERYL_MATCH_TRIGRAM = whiteBeryl("chapter 23, pp. 361–363", volume = 1)
    /** The marriage match's rise and decline (ROADMAP R3, docs/sources/marriage.md). */
    val WHITE_BERYL_MATCH_RISE = whiteBeryl("chapter 23, pp. 363–364", volume = 1)
    /** The marriage match's parents' years (ROADMAP R3, docs/sources/marriage.md). */
    val WHITE_BERYL_MATCH_PARENTS = whiteBeryl("chapter 23, pp. 359–360", volume = 1)
    /** The marriage match's birth mewas (ROADMAP R3, docs/sources/marriage.md). */
    val WHITE_BERYL_MATCH_MEWA = whiteBeryl("chapter 23, p. 363", volume = 1)
    /** The marriage match's planets of birth (ROADMAP R3, docs/sources/marriage.md). */
    val WHITE_BERYL_MATCH_PLANET = whiteBeryl("chapter 23, p. 360", volume = 1)
    val WHITE_BERYL_MATCH_TIMES = whiteBeryl("chapter 23, p. 360, with the notes in vol. 2, p. 525", volume = 1)
    /** The marriage match (ROADMAP R3, docs/sources/marriage.md). */
    val WHITE_BERYL_MATCH = whiteBeryl("chapter 23, pp. 355–357 and 359", volume = 1)
    /** The marriage match's hidden and deeper hidden (ROADMAP R3, docs/sources/marriage.md, open question 161). */
    val WHITE_BERYL_MATCH_HIDDEN = whiteBeryl("chapter 21, p. 255, and chapter 23, pp. 357–359, with the notes in vol. 2, p. 524", volume = 1)
    /** The marriage match's siblings' number (ROADMAP R3, docs/sources/verdicts.md, RD21). */
    val WHITE_BERYL_MATCH_SIBLINGS = whiteBeryl("chapter 23, p. 359, with the notes in vol. 2, p. 525", volume = 1)
    /** The marriage match's bad years for the couple (ROADMAP R3, docs/sources/verdicts.md, RD21). */
    val WHITE_BERYL_MATCH_PEBBLE = whiteBeryl("chapter 23, pp. 353–354, with the notes in vol. 2, pp. 523–524", volume = 1)
    /** The match together (ROADMAP R4, docs/sources/verdicts.md, RD21). */
    val WHITE_BERYL_MATCH_TOGETHER = whiteBeryl("chapter 23, pp. 351, 355 and 364, with the notes in vol. 2, pp. 523–526", volume = 1)
    /** The kinds of spouse, aspect by aspect (ROADMAP R3, docs/sources/verdicts.md, RD21). */
    val WHITE_BERYL_SPOUSE_KIND = whiteBeryl("chapter 23, p. 355, with the notes in vol. 2, p. 524", volume = 1)
    /** Sangye Gyatso's replies on WB; reply 113 places the inner meetings among the kinds of spouse (docs/sources/verdicts.md, RD21). */
    val REMOVING_THE_TARNISH = Source(
        "Removing the Tarnish (གཡའ་སེལ, g.ya' sel), Desi Sangye Gyatso (སྡེ་སྲིད་སངས་རྒྱས་རྒྱ་མཚོ, sde srid sangs rgyas rgya mtsho), reply 113",
        "BDRC MW8226",
        "https://library.bdrc.io/show/bdr:MW8226",
    )
    /** The line of births (ROADMAP R2, docs/sources/year-of-life.md). */
    val WHITE_BERYL_BIRTH_LINE = whiteBeryl("chapter 22, pp. 297–299, with the notes in vol. 2, p. 476", volume = 1)
    /** Glory and misfortune against the parents' years (ROADMAP R2, docs/sources/year-of-life.md). */
    val WHITE_BERYL_DPAL_BYUR = whiteBeryl("chapter 22, pp. 295–297, with the notes in vol. 2, p. 476", volume = 1)
    /** The five against the body, destiny, the luck and the mewa (ROADMAP R2, docs/sources/year-of-life.md). */
    val WHITE_BERYL_BIRTH_SHARES = whiteBeryl("chapter 22, pp. 294–295", volume = 1)
    /** The four precious pebbles (ROADMAP R2, docs/sources/year-of-life.md). */
    val WHITE_BERYL_PRECIOUS = whiteBeryl("chapter 22, pp. 260 and 262, with vol. 2, pp. 46 and 476", volume = 1)
    /** Raising a child hard to raise (ROADMAP R2, docs/sources/year-of-life.md). */
    val WHITE_BERYL_RAISING = whiteBeryl("chapter 22, pp. 347–348, with the notes in vol. 2, pp. 488–489", volume = 1)
    /** The birth read whole: its sets, its board and the rule for the whole (ROADMAP R4, docs/sources/verdicts.md, RD19). */
    val WHITE_BERYL_BIRTH_WHOLE = whiteBeryl("chapter 22, pp. 331, 338 and 349, with the notes in vol. 2, p. 484", volume = 1)
    /** The moment's trigram and mewa (ROADMAP R2o, docs/sources/reckonings.md, RD17). */
    val WHITE_BERYL_MOMENT = whiteBeryl("chapter 30, pp. 156–162, with the notes on p. 535")
    /** The moment's later reckonings: the mewa as spirits, wealth, illness and demon by the moment's element (D24). */
    val WHITE_BERYL_MOMENT_LATER = whiteBeryl("chapter 30, pp. 164–170, with the notes on p. 536")
    /** The moment's places: the mewa as places, the forefathers', the three mewa joined, the asker's house, field and grave (ROADMAP R2z). */
    val WHITE_BERYL_MOMENT_PLACES = whiteBeryl("chapter 30, pp. 162–168, with the notes on pp. 535–536")
    /** The thirteen gates and the counts after them (ROADMAP R2z). */
    val WHITE_BERYL_MOMENT_GATES = whiteBeryl("chapter 30, pp. 170–172, with the notes on p. 536")
    /** The moment's small examinations: wealth, beer, the houses, the sick, food, hair and trade (ROADMAP R2z). */
    val WHITE_BERYL_MOMENT_SIGNS = whiteBeryl("chapter 30, pp. 168–170, with the notes on p. 536")
    /** The moment's observed signs: dreams, the asker, the road, the place, oath and implements, voices and callers, posture (ROADMAP R2z). */
    val WHITE_BERYL_MOMENT_OBSERVED = whiteBeryl("chapter 30, pp. 144–151 and 170")
    /** The reckoning for the dead's first examination (ROADMAP R2n, docs/sources/reckonings.md, RD16). */
    val WHITE_BERYL_DEAD_TIME = whiteBeryl("chapter 29, pp. 45–46 and 55–57, with the notes on pp. 500–501")
    /** The dead's second examination, the reason the death met (ch. 29, pp. 57–58; the notes, p. 503; the regent's reply 148 on the colours). */
    val WHITE_BERYL_DEAD_CAUSE = whiteBeryl("chapter 29, pp. 57–58, with the notes, p. 503", volume = 2)
    /** The dead's third examination, which demon carried the dead off (ch. 29, pp. 58–68; the notes, p. 503). */
    val WHITE_BERYL_DEAD_DEMON = whiteBeryl("chapter 29, pp. 58–68, with the notes, p. 503", volume = 2)
    /** The thirty starting points of ch. 26 (pp. 453–473), as the circles by D21–D23 (the notes, vol. 2, pp. 532–533). */
    val WHITE_BERYL_THIRTY = whiteBeryl("chapter 26, pp. 453–473, with the notes in vol. 2, pp. 532–533", volume = 1)
    /** Ch. 28's small signs: building a house (p. 42). */
    val WHITE_BERYL_SMALL_SIGNS = whiteBeryl("chapter 28, p. 42", volume = 2)
    /** Ch. 27's small reckonings: the starting points of p. 17, the la, the grave, the womb, the birth, the rounds by age (pp. 16–20). */
    val WHITE_BERYL_SMALL_RECKONINGS = whiteBeryl("chapter 27, pp. 16–20", volume = 2)
    /** Ch. 27's reckonings of the time of asking: Brahmā's month for one gone abroad (pp. 13–14) and the signs of p. 19. */
    val WHITE_BERYL_ASKING = whiteBeryl("chapter 27, pp. 13–14 and 19", volume = 2)
    /** The thirteen circles of ch. 27 (pp. 3–21), counted from the power by the notes (vol. 2, p. 533; D19, D20). */
    val WHITE_BERYL_CIRCLES = whiteBeryl("chapter 27, pp. 3–21, with the notes, p. 533", volume = 2)
    /** The dead's later examinations: provisions, strikes, rites (ch. 29, pp. 75–132; the notes, pp. 505–517; D18 for the trigram and mewa). */
    val WHITE_BERYL_MEWA_VESSEL = whiteBeryl("chapter 29, pp. 54–55, with the notes, p. 502", volume = 2)
    val WHITE_BERYL_DEAD_LATER = whiteBeryl("chapter 29, pp. 75–132, with the notes, pp. 505–517", volume = 2)
    /** The dead's fifth and sixth examinations, the rebirth and help by virtue (ch. 29, pp. 70–72). */
    val WHITE_BERYL_DEAD_REBIRTH = whiteBeryl("chapter 29, pp. 70–72", volume = 2)
    /** The hundred pebbles' deciding pebbles (ROADMAP R2m, docs/sources/claims/birth-hundred-board.md). */
    val WHITE_BERYL_HUNDRED = whiteBeryl("chapter 22, pp. 261 and 329–331, with the notes in vol. 2, p. 475", volume = 1)
    /** The four of rise and decline at the birth (ROADMAP R2, docs/sources/year-of-life.md). */
    val WHITE_BERYL_RISE_DECLINE = whiteBeryl("chapter 22, pp. 331–333, with the notes in vol. 2, p. 475", volume = 1)
    /** The births on each natal mewa (ROADMAP R2, docs/sources/year-of-life.md). */
    val WHITE_BERYL_BIRTH_MEWA = whiteBeryl("chapter 22, pp. 288–294", volume = 1)
    /** The five bodies and the thirty paired-year elements (ROADMAP R2, docs/sources/year-of-life.md). */
    val WHITE_BERYL_BODIES = whiteBeryl("chapter 22, pp. 271–275", volume = 1)
    /** The twelve years in brief and the sixty in full (ROADMAP R2, docs/sources/year-of-life.md). */
    val WHITE_BERYL_SIXTY_YEARS = whiteBeryl("chapter 22, pp. 263–271", volume = 1)
    /** The triads of one luck (ROADMAP R2, docs/sources/year-of-life.md). */
    val WHITE_BERYL_LUCK_TRIAD = whiteBeryl("chapter 22, pp. 280–281", volume = 1)
    /** The year's own destiny, the pebble of power (ROADMAP R2, docs/sources/year-of-life.md). */
    val WHITE_BERYL_POWER_YEAR = whiteBeryl("chapter 22, pp. 261 and 275–280", volume = 1)
    /** Vol. 1, chapter 24's obstacles that need a spouse's, a parent's or a son's signs (ROADMAP P2, docs/sources/year-of-life.md, RD14). */
    val WHITE_BERYL_KIN_OBSTACLES = whiteBeryl("chapter 24, pp. 388, 390 and 409, with the notes in vol. 2, p. 492", volume = 1)
    /** The sectors' ranks and pebbles, the trigrams' elements, the natal trigram's count (docs/sources/year-of-life.md). */
    val MOONBEAMS = Source(
        "The Moonbeams (འབྱུང་རྩིས་མན་ངག་ཟླ་བའི་འོད་ཟེར, 'Byung rtsis man ngag zla ba'i 'od zer) of Lochen Dharmaśrī (ལོ་ཆེན་དྷརྨ་ཤྲཱི, lo chen d+har+ma shrI), " +
            "in the Great Collection of Tibetan Astrology (བོད་ཀྱི་རྩིས་རིག་ཀུན་འདུས་ཆེན་མོ, Bod kyi rtsis rig kun 'dus chen mo), vol. 3, pp. 493–494, 496 and 507, " +
            "Sichuan Nationalities Publishing House (སི་ཁྲོན་མི་རིགས་དཔེ་སྐྲུན་ཁང, si khron mi rigs dpe skrun khang), Chengdu 1998",
        "BDRC MW28845",
        "https://library.bdrc.io/show/bdr:MW28845",
    )
    val WHITE_BERYL_YOGAS = whiteBeryl("pp. 347–349")
    val WHITE_BERYL_KARANAS = whiteBeryl("pp. 349–351")
    val WHITE_BERYL_LUNAR_DATES = whiteBeryl("pp. 297–304")
    /** Chapter 34's work 34, bathing and washing the hair: the thirty hair dates' results. */
    val WHITE_BERYL_HAIR_DATES = whiteBeryl("p. 404")
    val WHITE_BERYL_PERSONAL_MANSIONS = whiteBeryl("p. 330")
    /** A person's own weekdays and mansions: the works p. 338, the own weekday's p. 312, the element's weekdays p. 330 with the table p. 346. */
    val WHITE_BERYL_OWN_DAYS = whiteBeryl("pp. 337–338, with p. 312 and the tables pp. 345–346")
    val WHITE_BERYL_WEEKDAYS = whiteBeryl("pp. 308–312")
    val WHITE_BERYL_MANSION_VERSES = whiteBeryl("pp. 313–328")
    val WHITE_BERYL_MANSION_CLASSES = whiteBeryl("pp. 328–329")
    /** Chapter 34, the important works one by one, whose lists the kun phan me long's boxes digest (SPEC §5.10), with the times to beware of ch. 35 its work 52 points to. */
    val WHITE_BERYL_WORKS = whiteBeryl("pp. 378–428, 432")
    /** Chapter 33: the results of the trigram and sme ba rising on the date, and their remedies (ROADMAP O13). */
    val WHITE_BERYL_DATE_SIGNS = whiteBeryl("pp. 365–367")
    val WHITE_BERYL_EARTH_LORDS = whiteBeryl("pp. 223–226")
    /** The results of the twelve day animals, the *nyi ma*, and the six opposed pairs (docs/sources/day-animals.md). */
    val WHITE_BERYL_DAY_ANIMALS = whiteBeryl("pp. 356–359")
    /** The days of the twelve links: each link's works, directions, birth and remedy (docs/sources/day-letters.md). */
    val WHITE_BERYL_LINKS = whiteBeryl("pp. 351–356")
    /** The earth lords that move by date (ch. 31), with their results in ch. 33 (the strikes p. 364, the sky doors pp. 368–369). */
    val WHITE_BERYL_EARTH_LORD_COURSES = whiteBeryl("pp. 226–235, with the results p. 364 and the sky doors' pp. 368–369")
    /** The year's earth lords that go round with the year (ch. 31, pp. 174–198; docs/sources/year-month-earth-lords.md, RD3). */
    val WHITE_BERYL_YEAR_EARTH_LORDS = whiteBeryl("chapter 31, pp. 174–198")
    /** The bride's departure, the second examination of the marriage chapter (vol. 1, ch. 23, pp. 365–377; docs/sources/marriage.md, RD15). */
    val WHITE_BERYL_DEPARTURE = whiteBeryl("chapter 23, pp. 365–377", volume = 1)
    /** The month's earth lords (ch. 31, pp. 199–223; docs/sources/year-month-earth-lords.md, RD4). */
    val WHITE_BERYL_MONTH_EARTH_LORDS = whiteBeryl("chapter 31, pp. 199–223")
    /** The times within the day: the almanac's day entries (vol. 1, pp. 177–178) and chapter 15 on the sun's terms (docs/sources/almanac-page.md). */
    val WHITE_BERYL_TIMES = whiteBeryl("pp. 177–178, and chapter 15, pp. 180–182", volume = 1)
    /** The black months and the *ki kang* black months (p. 212), with the black month's results (p. 359) (docs/sources/month-entries.md). */
    val WHITE_BERYL_BLACK_MONTHS = whiteBeryl("p. 212, with the results p. 359")
    /** The black months' rule in the chapter on the sun's terms (vol. 1, p. 183) and the month heading that writes them (p. 176). */
    val WHITE_BERYL_MONTH_HEADING = whiteBeryl("pp. 176 and 183", volume = 1)
    /** The seasonal signs of chapter 16: the Ṛṣi's and the pig's seven days (pp. 187–189), the comet (p. 186). */
    val WHITE_BERYL_SEASON_SIGNS = whiteBeryl("chapter 16, pp. 186–189", volume = 1)
    /**
     * The letters of the day (docs/sources/day-letters.md): the Kālacakra's and the *dbyangs 'char*'s vowels
     * and consonants in the preliminary chapter (vol. 1, pp. 16–17), the twelve links' months (p. 16) and their
     * table (pp. 150–153), the hundred feet on ch. 12's wheel (p. 97), and the almanac's day entries (pp. 173, 177–178).
     */
    val WHITE_BERYL_LETTERS = whiteBeryl("pp. 16–19, 97, 150–153, 173 and 177–178", volume = 1)
    /**
     * The eclipses of chapter 9: whether Rāhu seizes the moon or the sun (pp. 59 and 65) by the karaṇa reckoning
     * of chapter 4 (pp. 31–32), and the virtue multiplied (p. 62) (docs/sources/month-entries.md).
     */
    val WHITE_BERYL_ECLIPSES = whiteBeryl("chapter 4, pp. 31–32, and chapter 9, pp. 59, 62 and 65", volume = 1)
    /** The *Kun 'dus chen mo*'s restatement of WB's comet count, which reckons the years from the rab byung's start (docs/sources/month-entries.md). */
    val KUN_DUS_COMET = Source(
        "The Great Collection of Tibetan Astrology (བོད་ཀྱི་རྩིས་རིག་ཀུན་འདུས་ཆེན་མོ, Bod kyi rtsis rig kun 'dus chen mo), vol. 2, p. 145, " +
            "Sichuan Nationalities Publishing House (སི་ཁྲོན་མི་རིགས་དཔེ་སྐྲུན་ཁང, si khron mi rigs dpe skrun khang), Chengdu 1998",
        "BDRC MW28845",
        "https://library.bdrc.io/show/bdr:MW28845",
    )
    /** The earth lords of the hour, after those that move by date (docs/sources/earth-lord-courses.md). */
    val WHITE_BERYL_HOUR_EARTH_LORDS = whiteBeryl("pp. 235–236")
    /** The triads' klung rta and the twelve animals' places (vol. 1, p. 254), and the four-slayers counted up and down (p. 235). */
    val WHITE_BERYL_KLUNG_RTA = whiteBeryl("pp. 235 and 254", volume = 1)
    /** The twelve hidden earth lords by year, month, day and hour (vol. 2, p. 221), the hour's by the month's (p. 236). */
    val WHITE_BERYL_HIDDEN_LORDS = whiteBeryl("pp. 221 and 236")
    /** The black sky dog's body over the twelve places, for year, month, day and hour (vol. 2, p. 197), the hour's by the year's (p. 236). */
    val WHITE_BERYL_GNAM_KHYI = whiteBeryl("pp. 196–197 and 236")
    /** The twelve hours of the Chinese reckoning after the day animals' results (p. 359), and the hour above the day's animal sign (p. 376). */
    val WHITE_BERYL_HOURS = whiteBeryl("p. 359, with the weighing p. 376")
    /** The ritual manual that glosses the four rough times, «གུང་གཉིས་དང་ཟེར་གཉིས» (docs/sources/weighing.md, *The hour of rule 2*). */
    val KING_KANG = Source(
        "The Practice of the Small Red Kingkang Taught by the Northern Lord, Its Visualisations Condensed to Their Key Points " +
            "(བྱང་བདག་གསུང་ཀིང་ཀང་དམར་ཆུང་གི་ལག་ལེན་དམིགས་སྐོར་གནད་དྲིལ, Byang bdag gsung king kang dmar chung gi lag len dmigs skor gnad dril), " +
            "by Lobsal Gyatso (བློ་གསལ་རྒྱ་མཚོ, blo gsal rgya mtsho), in the Treasury of Precious Revelations (རིན་ཆེན་གཏེར་མཛོད་ཆེན་མོ, rin chen gter mdzod chen mo), " +
            "Shechen Publications, New Delhi 2007–2008, vol. 54",
        "BDRC MW1KG14",
        "https://library.bdrc.io/show/bdr:MW1KG14",
    )
    /** The model almanac, whose day boxes write the courses (docs/sources/earth-lord-courses.md). */
    val WHITE_BERYL_MODEL_ALMANAC = whiteBeryl("the model almanac, pp. 154–171", volume = 1)
    val WHITE_BERYL_BLA_MKHYEN = whiteBeryl("p. 224, with the year's astrologer spirit (བླ་མཁྱེན, bla mkhyen) p. 180, the remedy's texts in full p. 189 and the day's mewa (སྨེ་བ, sme ba) p. 192")
    /** The five texts the bla mkhyen's remedy names (WB vol. 2, p. 180), in one print of the Collected Dhāraṇīs. */
    val GZUNGS_BSDUS = Source(
        "The Collected Dhāraṇīs (གཟུངས་བསྡུས, gzungs bsdus), also titled A Garland of Wish-Fulfilling Jewels, the Cherished Essence of the Ocean of Sūtra and Tantra " +
            "(མདོ་རྒྱུད་གསུང་རབ་རྒྱ་མཚོའི་སྙིང་པོ་གཅེས་པར་བཏུས་པ་འདོད་འབྱུང་ནོར་བུའི་ཕྲེང་བ, Mdo rgyud gsung rab rgya mtsho'i snying po gces par btus pa 'dod 'byung nor bu'i phreng ba), " +
            "Konchhog Lhadrepa (དཀོན་མཆོག་ལྷ་བྲིས, dkon mchog lha bris), Delhi 1994: with Reciting the Names of Mañjuśrī in part ka (ཀ, ka), the White Parasol in part ca (ཅ, ca), " +
            "the Ratnaketu Dhāraṇī in part nya (ཉ, nya) and the Eight Appearances of Heaven and Earth in part po (པོ, po)",
        "BDRC MW1KG5988",
        "https://library.bdrc.io/show/bdr:MW1KG5988",
    )
    val SNANG_BRGYAD = Source(
        "The Sūtra of the Eight Appearances of Heaven and Earth (འཕགས་པ་གནམ་ས་སྣང་བརྒྱད་ཅེས་བྱ་བ་ཐེག་པ་ཆེན་པོའི་མདོ, " +
            "'Phags pa gnam sa snang brgyad ces bya ba theg pa chen po'i mdo), in the Collected Dhāraṇīs, Delhi 1994, part po (པོ, po)",
        "BDRC MW1KG5988_508E3D",
        "https://library.bdrc.io/show/bdr:MW1KG5988_508E3D",
    )
    val GDUGS_DKAR = Source(
        "The Supreme Accomplishment of Invincible Averting, Sitātapatrā Born from the Uṣṇīṣa of the Tathāgata " +
            "(འཕགས་པ་དེ་བཞིན་གཤེགས་པའི་གཙུག་ཏོར་ནས་བྱུང་བའི་གདུགས་དཀར་པོ་ཅན་གཞན་གྱིས་མི་ཐུབ་པ་ཕྱིར་ཟློག་པ་ཆེན་མོ་མཆོག་ཏུ་གྲུབ་པ, " +
            "'Phags pa de bzhin gshegs pa'i gtsug tor nas byung ba'i gdugs dkar po can gzhan gyis mi thub pa phyir zlog pa chen mo mchog tu grub pa), Toh 591",
        "84000",
        "https://84000.co/translation/toh591",
    )
    val MTSHAN_BRJOD = Source(
        "Reciting the Names of Mañjuśrī (འཕགས་པ་འཇམ་དཔལ་གྱི་མཚན་ཡང་དག་པར་བརྗོད་པ, 'Phags pa 'jam dpal gyi mtshan yang dag par brjod pa), Toh 360",
        "84000",
        "https://84000.co/translation/toh360",
    )
    val TOG_GZUNGS = Source(
        "The Ratnaketu Dhāraṇī (འཕགས་པ་འདུས་པ་ཆེན་པོ་རིན་པོ་ཆེ་ཏོག་གི་གཟུངས་ཞེས་བྱ་བ་ཐེག་པ་ཆེན་པོའི་མདོ, " +
            "'Phags pa 'dus pa chen po rin po che tog gi gzungs zhes bya ba theg pa chen po'i mdo), Toh 138",
        "84000",
        "https://84000.co/translation/toh138",
    )
    /** Blo bzang sbyin pa's account of the day's sme ba, which way it counts and from which wood-mouse day (docs/sources/earth-lords.md). */
    val BLO_BZANG_SBYIN_PA_DAY_SME_BA = Source(
        "Lobsang Jinpa (བློ་བཟང་སྦྱིན་པ, blo bzang sbyin pa), A Flower Offered to Mañjughoṣa, an Entry to the Chinese Reckoning " +
            "(ཙི་ནའི་རྩིས་ལ་འཇུག་པའི་ཡི་གེ་འཇམ་དབྱངས་མཆོད་པའི་མེ་ཏོག, Tsi na'i rtsis la 'jug pa'i yi ge 'jam dbyangs mchod pa'i me tog), " +
            "in his Collected Works (གསུང་འབུམ, gsung 'bum), Gansu Nationalities Publishing House (ཀན་སུའུ་མི་རིགས་དཔེ་སྐྲུན་ཁང, kan su'u mi rigs dpe skrun khang), Lanzhou 2003, vol. 3",
        "BDRC MW25151_4E0A69",
        "https://library.bdrc.io/show/bdr:MW25151_4E0A69",
    )
    val MDO_KHAMS_STOD_DAY_SME_BA = Source(
        "A Garland of Nectar Drops, the Essence of the Words of the Learned and Accomplished of Upper Dokham " +
            "(ཡུལ་མདོ་ཁམས་སྟོད་ཀྱི་མཁས་གྲུབ་རྣམ་པའི་གསུང་བཅུད་བདུད་རྩིའི་ཐིགས་ཕྲེང, Yul mdo khams stod kyi mkhas grub rnam pa'i gsung bcud bdud rtsi'i thigs phreng), " +
            "vol. 10, Tibet Ancient Books Publishing House (བོད་ལྗོངས་དཔེ་རྙིང་དཔེ་སྐྲུན་ཁང, bod ljongs dpe rnying dpe skrun khang), Lhasa 2012",
        "BDRC MW1PD152297",
        "https://library.bdrc.io/show/bdr:MW1PD152297",
    )
    val WHITE_BERYL_GODDESSES = whiteBeryl("pp. 449–450", volume = 1)
    /** The element's mansions and grave mansions, counted by the life force (docs/sources/personal-mansions.md, *By element*). */
    val WHITE_BERYL_ELEMENT_MANSIONS = whiteBeryl("p. 330, with the tables pp. 345–346")
    /** The la as the mother of the life force, and the life force of the year animals (docs/sources/health.md, RD10). */
    val WHITE_BERYL_LA = whiteBeryl("chapter 21, p. 253", volume = 1)
    /** The year of age on the seven-red, by its colour alone, the full round and the short (docs/sources/health.md, RD10). */
    val WHITE_BERYL_SEVEN_RED = whiteBeryl("chapter 24, pp. 403–404", volume = 1)
    private const val FOUR_TANTRAS = "The Four Tantras (རྒྱུད་བཞི, rgyud bzhi), the Serthang print (གསེར་ཐང, gser thang)"
    /** The humours' seasons and hours, and conduct by the place (docs/sources/health.md, RD9). */
    val FOUR_TANTRAS_ROOT = Source(
        "$FOUR_TANTRAS, the Root Tantra (རྩ་རྒྱུད, rtsa rgyud), chapters 3 and 6, pp. 9–13",
        "BDRC MW3CN5036",
        "https://library.bdrc.io/show/bdr:MW3CN5036",
    )
    /** The six seasons' food and conduct (docs/sources/health.md, RD9). */
    val FOUR_TANTRAS_SEASONS = Source(
        "$FOUR_TANTRAS, the Explanatory Tantra (བཤད་རྒྱུད, bshad rgyud), chapter 14, pp. 49–50",
        "BDRC MW3CN5036",
        "https://library.bdrc.io/show/bdr:MW3CN5036",
    )
    /** The dream reading for a sick dreamer (ROADMAP S2): the Explanatory Tantra's dreams of the sick and their rule of the night, and the dreams of chapters 15, 23, 27, 81 and 91 (claims/dream-catalogue.md). */
    val FOUR_TANTRAS_DREAMS = Source(
        "$FOUR_TANTRAS, the Explanatory Tantra (བཤད་རྒྱུད, bshad rgyud), chapter 7, p. 34, with the Drathang print (གྲྭ་ཐང, grwa thang); " +
            "the Instructional Tantra (མན་ངག་རྒྱུད, man ngag rgyud), chapters 15, 23, 27, 81 and 91",
        "BDRC MW3CN5036",
        "https://library.bdrc.io/show/bdr:MW3CN5036",
    )
    /** The dream reading's line of the night (ROADMAP S2): Marpa's song in his Lives, and Karma Chakmé's rule. */
    val DREAM_NIGHT = Source(
        "The Life of Marpa (མར་པའི་རྣམ་ཐར, mar pa'i rnam thar) of Pawo Tsuklak Trengwa (དཔའ་བོ་གཙུག་ལག་ཕྲེང་བ, dpa' bo gtsug lag phreng ba); " +
            "Karma Chakmé (ཀརྨ་ཆགས་མེད, karma chags med), the prophecy of dreams in verse (རྨི་ལམ་ལུང་བསྟན, rmi lam lung bstan)",
        "BDRC",
        "https://library.bdrc.io/",
    )
    /** The Lama Gongdü's signs of good and bad dreams (ROADMAP S2, RD208). */
    val DREAM_LAMA_GONGDU = Source(
        "The stages of the signs of good and bad dreams, from the Lama Gongdü (བླ་མ་དགོངས་འདུས, bla ma dgongs 'dus) of Sangye Lingpa " +
            "(སངས་རྒྱས་གླིང་པ, sangs rgyas gling pa), in the Rinchen Terdzö (རིན་ཆེན་གཏེར་མཛོད, rin chen gter mdzod), vol. 42, pp. 961–971",
        "BDRC MW1KG14_2DD1B5",
        "https://library.bdrc.io/show/bdr:MW1KG14_2DD1B5",
    )
    /** The Svapnohana of Vibhūticandra, Derge Tengyur (ROADMAP S2, RD207). */
    val DREAM_SVAPNOHANA = Source(
        "Vibhūticandra, the Svapnohana, Derge Tengyur (སྡེ་དགེ་བསྟན་འགྱུར, sde dge bstan 'gyur), vol. 28, pp. 268–271",
        "BDRC MW23703_1749",
        "https://library.bdrc.io/show/bdr:MW23703_1749",
    )
    /** Advayavajra's Svapna-īkṣā, Derge Tengyur (ROADMAP S2, RD207). */
    val DREAM_SVAPNA_IKSA = Source(
        "Advayavajra, the Svapna-īkṣā, Derge Tengyur (སྡེ་དགེ་བསྟན་འགྱུར, sde dge bstan 'gyur), vol. 49, pp. 261–262",
        "BDRC MW23703_2100",
        "https://library.bdrc.io/show/bdr:MW23703_2100",
    )
    /** The method of examining dreams under Sakya Paṇḍita's name, a Mongolian National Library manuscript (ROADMAP S2, RD209). */
    val DREAM_SAKYA = Source(
        "A method of examining dreams, under the name of Sakya Pandita (ས་སྐྱ་པཎྜི་ཏ, sa skya paN+Di ta), manuscript, pp. 40–55",
        "BDRC MW1NLM933_A02C49",
        "https://library.bdrc.io/show/bdr:MW1NLM933_A02C49",
    )
    /** Klong rdol bla ma's verses on dream signs, the ACIP etext, with the 1993 article that quotes them (facts only) (ROADMAP S2, RD209). */
    val DREAM_LONGDOL = Source(
        "Longdöl Lama (ཀློང་རྡོལ་བླ་མ, klong rdol bla ma), a method of examining the various dream signs, ACIP etext; " +
            "with China Tibetology, 1993 no. 4, pp. 66–80, for its facts",
        "BDRC MW1ALS06558E",
        "https://library.bdrc.io/show/bdr:MW1ALS06558E",
    )
    /** The extended method of reading dream signs, 'Bri gung (ROADMAP S2, RD210). */
    val DREAM_DRIGUNG = Source(
        "The extended method of reading dream signs, in the Drikung (འབྲི་གུང, 'bri gung) collection, Chengdu 2021, vol. 41, pp. 186–195",
        "BDRC MW3KG218_O3KG218_VTCXE7",
        "https://library.bdrc.io/show/bdr:MW3KG218_O3KG218_VTCXE7",
    )
    /** Karma chags med's Magic Mirror, a method of examining dreams (ROADMAP S2, RD210). */
    val DREAM_MAGIC_MIRROR = Source(
        "Karma Chakmé (ཀརྨ་ཆགས་མེད, karma chags med), the Magic Mirror, a method of examining dreams, Tashijong 1985, pp. 679–682",
        "BDRC MW23766_5DC139",
        "https://library.bdrc.io/show/bdr:MW23766_5DC139",
    )
    val WHITE_BERYL_RAHU = whiteBeryl("pp. 236–239")
    val WHITE_BERYL_DUS_SBYOR = whiteBeryl("pp. 371–376")
    val WHITE_BERYL_COMBINATION_DAYS = whiteBeryl("pp. 335–337, with the table p. 341")
    val WHITE_BERYL_GTSUG_LAG_DAYS = whiteBeryl("p. 337, with the table p. 342")
    val WHITE_BERYL_RISING_DATES = whiteBeryl("chapter 33, p. 313")

    val WHITE_BERYL_BURNING_DATES = whiteBeryl("p. 351 and chapter 34, pp. 404, 414 and 426, with the dates in vol. 1, p. 177")
    val WHITE_BERYL_GREAT_BLACK_DAY = whiteBeryl("p. 226")
    val WHITE_BERYL_COMBINATIONS = whiteBeryl("pp. 331–333, with the table in vol. 1, pp. 148–149")
    /** The birth mansion as the mansion of the birth date: ch. 3, section 7, «སྐྱེས་སྐར་ངོས་འཛིན་གྱི་རྩིས». */
    val PHUG_PA_DBYANGS_CHAR = Source(
        "Phugpa Lhündrub Gyatso (ཕུག་པ་ལྷུན་གྲུབ་རྒྱ་མཚོ, phug pa lhun grub rgya mtsho), The Sound of Supreme Joy, an Extensive Commentary on the Glorious Svarodaya, Victorious in Battle " +
            "(དཔལ་གཡུལ་ལས་རྣམ་པར་རྒྱལ་བ་དབྱངས་འཆར་བའི་རྒྱ་ཆེར་འགྲེལ་པ་མཆོག་ཏུ་དགའ་བའི་སྒྲ་དབྱངས, " +
            "Dpal g.yul las rnam par rgyal ba dbyangs 'char ba'i rgya cher 'grel pa mchog tu dga' ba'i sgra dbyangs), ch. 3",
        "BDRC MW1NLM5184",
        "https://library.bdrc.io/show/bdr:MW1NLM5184",
    )
    val NOR_BU_ME_LONG = Source(
        "The Jewel Mirror That Makes Elemental Divination Clear (འབྲས་རྩིས་རབ་གསལ་ནོར་བུའི་མེ་ལོང, 'Bras rtsis rab gsal nor bu'i me long), " +
            "in The Scriptures of the Glorious Sakyapas (དཔལ་ལྡན་ས་སྐྱ་པའི་གསུང་རབ, Dpal ldan sa skya pa'i gsung rab), vol. 7, " +
            "Nationalities Publishing House (མི་རིགས་དཔེ་སྐྲུན་ཁང, mi rigs dpe skrun khang), Beijing 2004, p. 64",
        "BDRC MW29978_8B19DD",
        "https://library.bdrc.io/show/bdr:MW29978_8B19DD",
    )
    val HENNING_SYMBOLS = Source("Symbolic details of the Kālacakra calendar", "Edward Henning", "http://www.kalacakra.org/calendar/symlst.htm")
    val HENNING_ARCHIVE = Source("Phugpa Tibetan calendar list", "Edward Henning", "http://www.kalacakra.org/calendar/tiblist.htm")
    val BERZIN_ASTROLOGY_1 = Source("Details of Tibetan Astrology 1: Philosophical Context and Horoscopes", "Alexander Berzin, Study Buddhism", "https://studybuddhism.com/en/advanced-studies/history-culture/tibetan-astrology/details-of-tibetan-astrology-1-philosophical-context-and-horoscopes")
    val HENNING_ELECTIONAL = Source("Horary and electional astrology of the five components", "Edward Henning", "http://www.kalacakra.org/calendar/tibast03.htm")
    /** The print Henning translated the activity lists from; his doubled mansions are read on it (SPEC §5.10). */
    val KUN_PHAN_ME_LONG = Source(
        "$KUN_PHAN_ME_LONG_TITLE, the Tolé Gön (མཐོ་ལས་དགོན, mtho las dgon) print, the activity tables (img. 21–65)",
        "BDRC MW4CZ65561",
        "https://library.bdrc.io/show/bdr:MW4CZ65561",
    )
    /** The same print's chart of Rāhu's general course by date, the White Beryl's grouped by direction (§7, img. 78). */
    val KUN_PHAN_ME_LONG_DUS_SBYOR = Source(
        "$KUN_PHAN_ME_LONG_TITLE, the Tolé Gön (མཐོ་ལས་དགོན, mtho las dgon) print, the sign rising in each hour by month (img. 81–82)",
        "BDRC MW4CZ65561",
        "https://library.bdrc.io/show/bdr:MW4CZ65561",
    )
    val KUN_PHAN_ME_LONG_NECTAR = Source(
        "$KUN_PHAN_ME_LONG_TITLE, the Tolé Gön (མཐོ་ལས་དགོན, mtho las dgon) print, Jupiter's nectar periods by day and by night (img. 81–82)",
        "BDRC MW4CZ65561",
        "https://library.bdrc.io/show/bdr:MW4CZ65561",
    )
    val KUN_PHAN_ME_LONG_RAHU = Source(
        "$KUN_PHAN_ME_LONG_TITLE, the Tolé Gön (མཐོ་ལས་དགོན, mtho las dgon) print, Rāhu's course by date (img. 78)",
        "BDRC MW4CZ65561",
        "https://library.bdrc.io/show/bdr:MW4CZ65561",
    )
    /** The same print's chart of the day's earth lords: where each sits, the hearth god, the witnessing earth lord (§16, img. 103). */
    val KUN_PHAN_ME_LONG_EARTH_LORDS = Source(
        "$KUN_PHAN_ME_LONG_TITLE, the Tolé Gön (མཐོ་ལས་དགོན, mtho las dgon) print, the earth lords of the day (img. 103)",
        "BDRC MW4CZ65561",
        "https://library.bdrc.io/show/bdr:MW4CZ65561",
    )
    /** Karma chags med's verse on the times that multiply merit: the month's days and who comes on them (SPEC §5.8). */
    val RI_CHOS_DAYS = Source(
        "Karma Chakmé (ཀརྨ་ཆགས་མེད, karma chags med), Mountain Dharma (རི་ཆོས, ri chos), the times that multiply merit, Sertar, pp. 286–288",
        "BDRC MW3CN4735",
        "https://library.bdrc.io/show/bdr:MW3CN4735",
    )
    /** The note on the six times of the month in the Larung print of Longchenpa's commentary on the Guhyagarbha. */
    val SIX_TIMES_NOTE = Source(
        "Longchenpa (ཀློང་ཆེན་པ, klong chen pa), Dispelling the Darkness of the Ten Directions (ཕྱོགས་བཅུའི་མུན་སེལ, phyogs bcu'i mun sel), Sertar 2006, p. 568, note 1035",
        "BDRC MW1KG9042",
        "https://library.bdrc.io/show/bdr:MW1KG9042",
    )
    /** Patrul Rinpoche on the feast of the waxing tenth by day and the waning tenth by night. */
    val PATRUL_TENTHS = Source(
        "Patrul Rinpoche (དཔལ་སྤྲུལ, dpal sprul), collected works, Chengdu 2009, vol. 1, pp. 380–381",
        "BDRC MW1PD107142",
        "https://library.bdrc.io/show/bdr:MW1PD107142",
    )
    /** Shechen Gyaltsab's monthly round: the 29th's fulfilment, the guru on the 10th, the yidam or ḍākinī on the 25th. */
    val SHECHEN_GYALTSAB_ROUND = Source(
        "Shechen Gyaltsab (ཞེ་ཆེན་རྒྱལ་ཚབ, zhe chen rgyal tshab) Gyurme Pema Namgyal, collected works, Shechen 2011, vol. 13, p. 441",
        "BDRC MW1PD133163",
        "https://library.bdrc.io/show/bdr:MW1PD133163",
    )
    /** Dilgo Khyentse's short life of Mipham: his passing at sunset on the 29th of the fourth month. */
    val MIPHAM_LIFE = Source(
        "Dilgo Khyentse (དིལ་མགོ་མཁྱེན་བརྩེ, dil mgo mkhyen brtse), the short life of Mipham (མི་ཕམ་འཇམ་དབྱངས་རྣམ་རྒྱལ་རྒྱ་མཚོའི་རྣམ་ཐར་སྙིང་བསྡུས, mi pham 'jam dbyangs rnam rgyal rgya mtsho'i rnam thar snying bsdus), p. 117",
        "BDRC MW8LS20744",
        "https://library.bdrc.io/show/bdr:MW8LS20744",
    )
    /** Khenpo Tsewang Dongyal's life of Dudjom Rinpoche: his passing on the 18th of the eleventh month. */
    val DUDJOM_LIFE = Source(
        "Khenpo Tsewang Dongyal (མཁན་པོ་ཚེ་དབང་དོན་རྒྱལ, mkhan po tshe dbang don rgyal), the life of Dudjom Rinpoche (བདུད་འཇོམས་འཇིགས་བྲལ་ཡེ་ཤེས་རྡོ་རྗེའི་རྣམ་ཐར, bdud 'joms 'jigs bral ye shes rdo rje'i rnam thar), Sarnath 2003, p. 205",
        "BDRC MW29259",
        "https://library.bdrc.io/show/bdr:MW29259",
    )
    /** The rule-book of the Mindroling assembly: the Guru's tenth of the fifth month with dances and the Lama Sangdü rite. */
    val MINDROLING_RULES = Source(
        "The rule-book of the Mindroling (སྨིན་གྲོལ་གླིང, smin grol gling) assembly (བཅའ་ཁྲིམས, bca' khrims), in the collected works of Terdak Lingpa, Dehradun 1998, vol. ma, img. 177",
        "BDRC MW22096",
        "https://library.bdrc.io/show/bdr:MW22096",
    )
    /** Shechen Gyaltsab on the tenth day: the monkey month is the fifth Hor month in the Phugpa tradition. */
    val SHECHEN_GYALTSAB_TENTH = Source(
        "Shechen Gyaltsab (ཞེ་ཆེན་རྒྱལ་ཚབ, zhe chen rgyal tshab), the benefits of the tenth day (ཚེས་བཅུའི་ཕན་ཡོན, tshes bcu'i phan yon), collected works, Paro, vol. 13, p. 541",
        "BDRC MW3916_14B019",
        "https://library.bdrc.io/show/bdr:MW3916_14B019",
    )
    /** The Nyingma monasteries of Rebkong: Longchenpa's offering of the time on the 18th of the twelfth month. */
    val REBGONG_NYINGMA = Source(
        "The Nyingma monasteries of Rebkong (རེབ་གོང་རྫོང་ཁོངས་སུ་ཡོད་པའི་རྙིང་མའི་དགོན་སྡེའི་སྐོར, reb gong rdzong khongs su yod pa'i rnying ma'i dgon sde'i skor)",
        "BDRC MW1GS91829_4310F3",
        "https://library.bdrc.io/show/bdr:MW1GS91829_4310F3",
    )
    /** The students of Rigpa's calendar: the masters' anniversaries by Tibetan date. */
    val RIGPA_CALENDAR = Source("Yearly events overview", "Tibetan Buddhist Calendar (students of Rigpa)", "https://tibetanbuddhistcalendar.org/yearly-events-overview/")
    /** Lochen Dharmaśrī: householders take the one-day vow on the full moon, the new moon and the eighth. */
    val LOCHEN_ONE_DAY_VOW = Source(
        "Minling Lochen Dharmaśrī (སྨིན་གླིང་ལོ་ཆེན, smin gling lo chen), commentary on the Ascertainment of the Three Vows (སྡོམ་གསུམ་རྣམ་ངེས, sdom gsum rnam nges), Sertar, img. 55 and 58",
        "BDRC MW3CN4872",
        "https://library.bdrc.io/show/bdr:MW3CN4872",
    )
    /** Not killing and freeing lives on the 8th, the 15th and the new moon of every month. */
    val FREEING_LIVES_DAYS = Source(
        "Thubten Chökyi Drakpa, the benefits of freeing lives and ransoming life (ཚེ་ཐར་སྲོག་བསླུའི་ཕན་ཡོན, tshe thar srog bslu'i phan yon), Lhasa 2016, img. 351",
        "BDRC MW1KG25122",
        "https://library.bdrc.io/show/bdr:MW1KG25122",
    )
    val LOTSAWA_TENTH = Source(
        "A Prayer Invoking the Benefits of the Festival of the Tenth Day (ཚེས་བཅུའི་ཕན་ཡོན་གསོལ་འདེབས, tshes bcu'i phan yon gsol 'debs), " +
            "by Rigdzin Jigme Lingpa (རིག་འཛིན་འཇིགས་མེད་གླིང་པ, rig 'dzin 'jigs med gling pa), tr. Rigpa Translations, 2013",
        "Lotsawa House",
        "https://www.lotsawahouse.org/tibetan-masters/jigme-lingpa/benefits-of-the-tenth-day",
    )
}

object Texts {

    val ROKUYO: Map<Rokuyo, Reading> = keyed(
        Rokuyo.SENSHO to Reading(goodKeys = listOf("the_morning", "quick_decisions"), avoidKeys = listOf("the_afternoon"), source = Sources.TODAN_ROKUYO),
        Rokuyo.TOMOBIKI to Reading(goodKeys = listOf("celebrations", "morning_and_evening"), avoidKeys = listOf("noon", "funerals_custom"), source = Sources.TODAN_ROKUYO),
        Rokuyo.SENBU to Reading(goodKeys = listOf("the_afternoon", "calm"), avoidKeys = listOf("the_morning", "haste", "disputes"), source = Sources.TODAN_ROKUYO),
        Rokuyo.BUTSUMETSU to Reading(avoidKeys = listOf("new_beginnings", "weddings"), source = Sources.TODAN_ROKUYO),
        Rokuyo.TAIAN to Reading(goodKeys = listOf("travel", "moving_house", "marriage", "opening_a_shop", "everything"), source = Sources.TODAN_ROKUYO),
        Rokuyo.SHAKKO to Reading(goodKeys = listOf("around_noon"), avoidKeys = listOf("celebrations", "fire", "blades"), source = Sources.TODAN_ROKUYO),
    ).mapValues { (_, r) -> r.copy(also = listOf(Sources.WP_ROKUYO)) }

    /**
     * The 十二直 by the 暦林問答集 §22 (GR img. 32–34; docs/sources/kyureki.md, *The 中段*): what each station is, and
     * the works its citations name good; it names none to avoid (ROADMAP D8, the owner, 2026-12-02). The stations'
     * tones stay the page's.
     */
    val CHOKU: Map<Choku, Reading> = keyed(
        Choku.TATSU to Reading(goodKeys = listOf("rites_of_land_and_grain", "capping", "raising_pillars", "taking_in_wealth_and_servants", "setting_out"), source = Sources.RYAKURIN),
        Choku.NOZOKU to Reading(goodKeys = listOf("treating_illness", "offering_rites", "preparing_medicine", "acupuncture"), source = Sources.RYAKURIN),
        Choku.MITSU to Reading(goodKeys = listOf("building_a_house", "moving_house", "weddings", "taking_in_wealth_and_servants", "cutting_new_clothes", "setting_out", "building_carts", "plastering_the_hearth"), source = Sources.RYAKURIN),
        Choku.TAIRA to Reading(goodKeys = listOf("building_a_house", "moving_house", "weddings", "taking_in_wealth_and_servants", "cutting_new_clothes"), source = Sources.RYAKURIN),
        Choku.SADAN to Reading(goodKeys = listOf("building_a_house", "moving_house", "weddings", "settling_a_house", "taking_in_wealth_and_servants", "cutting_new_clothes", "buying_horses_and_oxen", "moving_earth", "offering_rites"), source = Sources.RYAKURIN),
        Choku.TORU to Reading(goodKeys = listOf("setting_nets", "hunting", "arresting_thieves"), source = Sources.RYAKURIN),
        Choku.YABURU to Reading(goodKeys = listOf("seizing_demons", "treating_illness", "raising_troops"), source = Sources.RYAKURIN),
        Choku.AYAUSHI to Reading(goodKeys = listOf("setting_nets", "fishing", "hunting", "felling_trees"), source = Sources.RYAKURIN),
        Choku.NARU to Reading(goodKeys = listOf("offering_rites", "entering_the_palace", "building_a_house", "moving_house", "weddings", "setting_out", "cutting_new_clothes"), source = Sources.RYAKURIN),
        Choku.OSAN to Reading(goodKeys = listOf("building_a_house", "taking_a_new_home", "entering_the_palace", "moving_house", "weddings", "mending_walls", "setting_nets", "making_arrests", "hunting", "sowing", "planting_trees"), source = Sources.RYAKURIN),
        Choku.HIRAKU to Reading(goodKeys = listOf("building_a_house", "moving_earth", "moving_house", "weddings", "taking_in_wealth_and_servants", "setting_up_gates", "offering_rites", "setting_out", "starting_school", "capping", "taking_office", "treating_illness"), source = Sources.RYAKURIN),
        Choku.TOZU to Reading(goodKeys = listOf("repairing_dykes", "filling_holes"), source = Sources.RYAKURIN),
    )

    /**
     * The 二十八宿 by the 宿曜経's seven classes as the 暦林問答集 gives them (§59; docs/sources/kyureki.md, *The 二十八宿*):
     * each lodge's class and the works its days are good for, 牛 apart as the auspicious lodge whose horse hour is good
     * every day; the text names none to avoid (the owner, 2026-12-02). They count only where stem and branch are good
     * (§64, `DaySummary.held`).
     */
    val SHUKU: Map<Shuku, Reading> = mapOf(
        "STEADY" to (listOf(Shuku.HITSU, Shuku.YOKU, Shuku.TO, Shuku.HEKI) to
            listOf("building_palaces_temples_and_houses", "sowing", "weddings", "making_household_goods", "entering_the_practice_hall", "receiving_consecration")),
        "GENTLE" to (listOf(Shuku.SHI, Shuku.KAKU, Shuku.BO, Shuku.KEI) to
            listOf("learning_arts_and_crafts", "learning_mantras", "receiving_consecration", "marriage_talks", "lending_money", "meeting_great_people", "capping", "setting_out", "taking_medicine")),
        "HARMFUL" to (listOf(Shuku.SHIN2, Shuku.RYU, Shuku.SHIN, Shuku.BI) to
            listOf("besieging_towns", "raising_troops", "attacking_enemies")),
        "SWIFT" to (listOf(Shuku.KI2, Shuku.SHIN3, Shuku.I, Shuku.RO) to
            listOf("setting_out", "starting_school", "taking_medicine", "entering_the_practice_hall", "receiving_consecration")),
        "FIERCE" to (listOf(Shuku.SEI2, Shuku.CHO, Shuku.KI, Shuku.SHITSU) to
            listOf("hunting", "sacrifice_to_heaven", "seeking_military_might")),
        "LIGHT" to (listOf(Shuku.SEI, Shuku.KO, Shuku.JO, Shuku.KYO, Shuku.KIH) to
            listOf("learning_to_ride", "sowing", "taking_medicine")),
        "MIXED" to (listOf(Shuku.BO2, Shuku.TEI) to
            listOf("making_household_goods", "funerals", "kindling_fire", "taking_a_new_home", "covenants")),
        "AUSPICIOUS" to (listOf(Shuku.GYU) to
            listOf("around_noon")),
    ).flatMap { (kind, lodges) ->
        val (members, good) = lodges
        // The seven classes are written once each (ROADMAP X16): the lodges of one class have one text and one list.
        members.map { it to Reading(goodKeys = good, source = Sources.RYAKURIN, key = "reading.ShukuClass.$kind") }
    }.toMap()

    val KYUSEI: Map<KyuSei, Reading> = KyuSei.entries.associateWith {
        Reading(key = "reading.${glossKey(it)}", source = Sources.WP_KYUSEI, license = License.CC_BY_SA)
    }

    /**
     * The relation of one's birth star to the day star (九星気学). Relations from Japanese
     * Wikipedia 九星; the school from 九星気学.
     */
    val KIGAKU: Map<StarRelation, Reading> = StarRelation.entries.associateWith {
        Reading(
            key = "reading.${glossKey(it)}",
            source = Sources.WP_KYUSEI, license = License.CC_BY_SA, also = listOf(Sources.WP_KIGAKU),
        )
    }

    val SENJITSU: Map<Senjitsu, Reading> = keyed(
        Senjitsu.TENSHA to Reading(goodKeys = listOf("everything"), source = Sources.RYAKURIN, also = listOf(Sources.WP_KAGEDAN)),
        Senjitsu.ICHIRYU_MANBAI to Reading(goodKeys = listOf("beginnings"), source = Sources.WP_ICHIRYU, license = License.CC_BY_SA),
        Senjitsu.DAIMYO to Reading(goodKeys = listOf("building", "moving_house", "travel"), source = Sources.WP_KAGEDAN, license = License.CC_BY_SA),
        // The 暦林問答集 names no works for 天恩 (§32): the lists are the digest's, where the old text is silent (D8).
        Senjitsu.TENON to Reading(goodKeys = listOf("celebrations"), avoidKeys = listOf("mourning"), source = Sources.RYAKURIN, license = License.CC_BY_SA, also = listOf(Sources.WP_KAGEDAN)),
        Senjitsu.BOSO to Reading(goodKeys = listOf("everything"), source = Sources.RYAKURIN, also = listOf(Sources.WP_KAGEDAN)),
        Senjitsu.SETTOKU to Reading(goodKeys = listOf("extending_a_house", "earthworks"), source = Sources.WP_KAGEDAN, license = License.CC_BY_SA),
        Senjitsu.KISHUKU to Reading(goodKeys = listOf("everything"), source = Sources.WP_KAGEDAN, license = License.CC_BY_SA),
        Senjitsu.TORA to Reading(avoidKeys = listOf("weddings"), source = Sources.KB_TORA),
        Senjitsu.MI to Reading(source = Sources.KB_MI),
        Senjitsu.TSUCHINOTO_MI to Reading(source = Sources.KB_MI),
        Senjitsu.KINOE_NE to Reading(source = Sources.KB_KINOENE),
        Senjitsu.TENICHI_TENJO to Reading(goodKeys = listOf("journeys_in_any_direction"), avoidKeys = listOf("sweeping_the_house"), source = Sources.RYAKURIN, license = License.CC_BY_SA, also = listOf(Sources.WP_TENICHI)),
        Senjitsu.JUSHI to Reading(avoidKeys = listOf("visiting_the_sick", "taking_medicine", "acupuncture", "travel"), source = Sources.WP_KAGEDAN, license = License.CC_BY_SA),
        Senjitsu.JISSHI to Reading(avoidKeys = listOf("everything"), source = Sources.WP_KAGEDAN, license = License.CC_BY_SA),
        Senjitsu.KIKO to Reading(avoidKeys = listOf("long_journeys", "coming_home", "moving_house", "bringing_in_a_bride"), source = Sources.RYAKURIN, also = listOf(Sources.WP_KAGEDAN)),
        Senjitsu.CHIIMI to Reading(avoidKeys = listOf("acupuncture", "bloodshed"), source = Sources.RYAKURIN, also = listOf(Sources.WP_KAGEDAN)),
        Senjitsu.TENKA to Reading(avoidKeys = listOf("raising_the_ridgepole", "roofing", "house_repairs", "moving_house"), source = Sources.WP_KAGEDAN, license = License.CC_BY_SA),
        Senjitsu.JIKA to Reading(avoidKeys = listOf("moving_earth", "laying_foundations", "raising_pillars", "digging_wells", "sowing", "building_graves", "funerals"), source = Sources.WP_KAGEDAN, license = License.CC_BY_SA),
        Senjitsu.OMO to Reading(avoidKeys = listOf("long_journeys", "leading_an_army"), source = Sources.RYAKURIN, also = listOf(Sources.WP_KAGEDAN)),
        Senjitsu.FUJOJU to Reading(avoidKeys = listOf("weddings", "opening_a_shop", "naming_a_child", "moving_house", "contracts", "starting_lessons", "making_wishes"), source = Sources.WP_FUJOJU, license = License.CC_BY_SA),
        Senjitsu.SANRINBO to Reading(avoidKeys = listOf("raising_the_ridgepole", "breaking_ground", "any_building_work", "climbing_high"), source = Sources.WP_SANRINBO, license = License.CC_BY_SA),
        Senjitsu.JIPPOGURE to Reading(avoidKeys = listOf("new_ventures"), source = Sources.WP_JIPPO, license = License.CC_BY_SA),
        Senjitsu.HASSEN to Reading(source = Sources.WP_HASSEN, license = License.CC_BY_SA),
        Senjitsu.HASSEN_MABI to Reading(source = Sources.WP_HASSEN, license = License.CC_BY_SA),
        Senjitsu.OTSUCHI to Reading(avoidKeys = listOf("digging", "wells", "sowing", "earthworks", "felling_trees", "ground_breaking_rites"), source = Sources.WP_TSUCHI, license = License.CC_BY_SA),
        Senjitsu.KOTSUCHI to Reading(avoidKeys = listOf("digging", "wells", "sowing", "earthworks", "felling_trees", "ground_breaking_rites"), source = Sources.WP_TSUCHI, license = License.CC_BY_SA),
        Senjitsu.TSUCHI_MABI to Reading(source = Sources.WP_TSUCHI, license = License.CC_BY_SA),
        // The 暦林問答集 names no works for 歳下食 (§51): the lists are the digest's, where the old text is silent (D8).
        Senjitsu.SAIGEJIKI to Reading(avoidKeys = listOf("eating_and_drinking_heavily", "sowing", "opening_rice_bales", "planting"), source = Sources.RYAKURIN, license = License.CC_BY_SA, also = listOf(Sources.WP_KAGEDAN, Sources.DOKUSEN_EKIGAKU)),
        // «更不可為凶事» (§40): the ill deed is the funeral; good works "as the matter allows", none named to avoid.
        Senjitsu.JUNICHI to Reading(avoidKeys = listOf("funerals"), source = Sources.RYAKURIN, also = listOf(Sources.WP_KAGEDAN)),
        // «吉凶皆同重日也» (§41).
        Senjitsu.FUKUNICHI to Reading(avoidKeys = listOf("funerals"), source = Sources.RYAKURIN, also = listOf(Sources.WP_KAGEDAN)),
        Senjitsu.KANOE_SARU to Reading(source = Sources.WP_KOSHIN, license = License.CC_BY_SA),
        // The 簠簋内伝's own reading of the three, «萬事不用», kept by D8 point 2.
        Senjitsu.TAIKA to Reading(avoidKeys = listOf("everything"), source = Sources.FUKI_NAIDEN, also = listOf(Sources.KOYOMI8_GEDAN)),
        Senjitsu.ROSHAKU to Reading(avoidKeys = listOf("everything"), source = Sources.FUKI_NAIDEN, also = listOf(Sources.KOYOMI8_GEDAN)),
        Senjitsu.METSUMON to Reading(avoidKeys = listOf("everything"), source = Sources.FUKI_NAIDEN, also = listOf(Sources.KOYOMI8_GEDAN)),
    )

    val ZASSETSU: Map<Zassetsu, Reading> = keyed(
        Zassetsu.SETSUBUN to Reading(source = Sources.NAOJ_ZASSETSU),
        Zassetsu.HIGAN_IRI to Reading(source = Sources.NAOJ_ZASSETSU),
        Zassetsu.HIGAN to Reading(source = Sources.NAOJ_ZASSETSU),
        Zassetsu.HIGAN_AKE to Reading(source = Sources.NAOJ_ZASSETSU),
        Zassetsu.SHANICHI to Reading(source = Sources.RYAKURIN, also = listOf(Sources.NAOJ_ZASSETSU)),
        Zassetsu.HACHIJUHACHIYA to Reading(source = Sources.NAOJ_ZASSETSU),
        Zassetsu.NYUBAI to Reading(source = Sources.NAOJ_ZASSETSU),
        Zassetsu.HANGESHO to Reading(source = Sources.NAOJ_ZASSETSU),
        Zassetsu.DOYO_IRI to Reading(source = Sources.RYAKURIN, also = listOf(Sources.NAOJ_ZASSETSU)),
        Zassetsu.DOYO to Reading(source = Sources.RYAKURIN, also = listOf(Sources.NAOJ_ZASSETSU)),
        Zassetsu.DOYO_USHI to Reading(source = Sources.NAOJ_ZASSETSU),
        Zassetsu.NIHYAKUTOKA to Reading(source = Sources.NAOJ_ZASSETSU),
        Zassetsu.NIHYAKUHATSUKA to Reading(source = Sources.NAOJ_ZASSETSU),
    )

    /**
     * The 24 solar terms (ROADMAP K6, D8): what each marks, glossed after the 暦林問答集 (§17) where it explains the
     * name and after the こよみ便覧 where it does not, the month a 節 opens or a 中 names, and what hangs on it; each with
     * its month's name as Also called and the 暦林問答集's direction and element as Direction (the owner, 2026-12-02).
     * The NAOJ and koyomi8 for the facts in our own words.
     */
    val SOLAR_TERM: Map<SolarTerm, Reading> = keyed(
        *SolarTerm.entries.map {
            it to Reading(source = Sources.RYAKURIN, also = listOf(Sources.KOYOMI_BINRAN, Sources.NAOJ_SEKKI, Sources.NAOJ_SEKKI_WIKI, Sources.KOYOMI8_SEKKI, Sources.NAOJ_ZASSETSU))
        }.toTypedArray(),
    )

    /**
     * The year's eight direction gods (ROADMAP K5): what the 暦林問答集 says is avoided towards each and allowed, its
     * star as Also called (§6, §8–§14). Their directions where it gives no rule are the printed almanac's, after
     * Japanese Wikipedia (`YearGods`); no lists, since the works are barred towards a direction, not on a day.
     */
    val YEAR_GOD: Map<HasshoGod, Reading> = keyed(
        *HasshoGod.entries.map {
            it to Reading(
                source = Sources.RYAKURIN,
                also = if (it in setOf(HasshoGod.TAISAI, HasshoGod.TAION, HasshoGod.SAIHA)) emptyList() else listOf(Sources.WP_HASSHO),
            )
        }.toTypedArray(),
    )

    /** 金神, the year's metal god, from the 簠簋内伝 alone (ROADMAP K5, D9: the owner's choice of 2026-10-31): no works named, so no lists. */
    val KONJIN = Reading(key = "reading.Konjin", source = Sources.FUKI_NAIDEN_KONJIN)

    /** 天一神's daily direction and course, the 暦林問答集 §53 (ROADMAP K5, D9: the owner's choice of 2026-10-31): "anything done facing it", so no lists. */
    val TENICHI = Reading(key = "reading.Tenichi", source = Sources.RYAKURIN)

    /** The 大将軍's outings day by day, the 暦林問答集 §54 (ROADMAP K5, the owner's choice of 2026-11-06). */
    val DAISHOGUN = Reading(key = "reading.Daishogun", source = Sources.RYAKURIN)

    val EHOU: Map<Ehou, Reading> = Ehou.entries.associateWith {
        Reading(key = "reading.Ehou", source = Sources.RYAKURIN, license = License.CC_BY_SA, also = listOf(Sources.WP_TOSHITOKU))
    }

    /**
     * Lunar days on which cutting one's hair brings a good result, per the same source. FPMT's list, not the
     * White Beryl's: WB gives no haircut results by date, and its thirty hair dates, for washing the hair (p. 404,
     * [hairDate]), share FPMT's result on 17 dates and its good or bad on 25 (docs/sources/hair-dates.md).
     */
    val HAIRCUT_GOOD: Set<Int> = setOf(3, 4, 5, 8, 9, 10, 11, 13, 14, 15, 18, 19, 22, 23, 26, 27)

    /**
     * Result of cutting one's hair on each lunar day, 1–30: the result alone under `reading.Haircut.<day>`, the short
     * form the page's rows show, under the note of a good date or of one to avoid, which gives the ruling.
     */
    val HAIRCUT: List<Reading> = (1..30).map {
        Reading(key = "reading.Haircut.${if (it in HAIRCUT_GOOD) "GOOD" else "AVOID"}", arg = "reading.Haircut.$it", source = Sources.FPMT_HAIR)
    }

    /**
     * The same verdict as a list of the date, good or to avoid, so that the day in brief weighs it
     * with the date's other lists and the hair-cutting row and the brief do not go separate ways
     * (SPEC §5.12).
     */
    val HAIRCUT_LIST: List<Reading> = (1..30).map {
        if (it in HAIRCUT_GOOD) Reading(goodKeys = listOf("haircuts"), source = Sources.FPMT_HAIR)
        else Reading(avoidKeys = listOf("haircuts"), source = Sources.FPMT_HAIR)
    }

    /**
     * The White Beryl's seven classes of mansions (vol. 2, pp. 328–329; docs/sources/mansions.md), by which the
     * readings of 26 are written; Bharaṇī is in none of them in the print and has a text of its own.
     */
    private val MANSION_CLASS: Map<Mansion, String> = mapOf(
        "UNSTABLE" to listOf(Mansion.PUSHYA, Mansion.HASTA, Mansion.REVATI, Mansion.ASHVINI),
        "VERY_STABLE" to listOf(Mansion.ROHINI, Mansion.UTTARAPHALGUNI, Mansion.UTTARASHADHA, Mansion.SHATABHISHAJ),
        "QUICK_GOOD" to listOf(Mansion.MRIGASHIRAS, Mansion.CITRA, Mansion.ANURADHA, Mansion.UTTARABHADRAPADA),
        "BAD_RESULT" to listOf(Mansion.ARDRA, Mansion.ASHLESHA, Mansion.JYESHTHA, Mansion.MULA),
        "QUICK_CHANGING" to listOf(Mansion.PUNARVASU, Mansion.SVATI, Mansion.SHRAVANA, Mansion.DHANISHTHA),
        "ACCOMPLISHING" to listOf(Mansion.MAGHA, Mansion.PURVAPHALGUNI, Mansion.PURVASHADHA, Mansion.PURVABHADRAPADA),
        "NEUTRAL" to listOf(Mansion.KRITTIKA, Mansion.VISHAKHA),
    ).flatMap { (c, ms) -> ms.map { it to c } }.toMap()

    /**
     * The lunar mansion: its kind of work and nature, its planet and foods as
     * rows, and what the White Beryl's verse on it, the list of mansions and the
     * activity lists name it good or bad for, the verse first (SPEC §5.10).
     * Where the White Beryl's seven classes put a mansion otherwise than
     * Henning's line (Śatabhiṣaj, Uttarabhādrapadā, Revatī), its class is the
     * reading (docs/sources/mansions.md).
     */
    val MANSION: Map<Mansion, Reading> = Mansion.entries.associateWith { m ->
        val (verseGood, verseAvoid) = MansionVerses.LISTS.getValue(m)
        Reading(
            goodKeys = (verseGood + Electional.MANSION_ACTIVITIES.getValue(m) + Electional.good { m in it.mansions }).distinct(),
            avoidKeys = (verseAvoid + Electional.bad { m in it.mansions }).distinct(),
            source = Sources.HENNING_ELECTIONAL,
            also = listOf(Sources.WHITE_BERYL_MANSION_VERSES, Sources.KUN_PHAN_ME_LONG, Sources.WHITE_BERYL_WORKS, Sources.WHITE_BERYL_MANSION_CLASSES),
            // The class is written once, with what is good in it; then what the mansion adds (ROADMAP X14).
            key = MANSION_CLASS[m]?.let { "reading.MansionClass.$it" } ?: "reading.${glossKey(m)}",
            then = listOfNotNull("reading.${glossKey(m)}".takeIf { m in MANSION_CLASS }),
            alsoRows = listOfNotNull("reading.${glossKey(m)}".takeIf { m in MANSION_CLASS }),
        )
    }

    /**
     * The yoga: the White Beryl's short reading and the gist of its longer
     * verse, and what its avoidance verse says of it, its whole length or its
     * start as a row (docs/sources/yogas.md).
     */
    val YOGA: Map<Yoga, Reading> = keyed(*Yoga.entries.map { it to Reading(source = Sources.WHITE_BERYL_YOGAS) }.toTypedArray())

    /**
     * The yoga's dot: unlucky for the three the White Beryl says to avoid
     * whole and the three whose short reading names a harm, mixed for the
     * others it says to avoid in their first chu tshod (3, 5, 6 or 9) and the two it
     * calls middling, lucky for the rest. Its ranking verse is not used: it
     * counts from sel ba, but its 18th and its good line have no reading in
     * any source found (docs/sources/yogas.md, "Ranking").
     */
    val YOGA_TONE: Map<Yoga, Tone> = Yoga.entries.associateWith {
        when (it) {
            Yoga.VYATIPATA, Yoga.PARIGHA, Yoga.VAIDHRITI, Yoga.ATIGANDA, Yoga.SHULA, Yoga.GANDA -> Tone.BAD
            Yoga.VISHKAMBHA, Yoga.VYAGHATA, Yoga.VAJRA, Yoga.HARSHANA -> Tone.MIXED
            else -> Tone.GOOD
        }
    }

    /**
     * The karaṇa: what the White Beryl's verse on it names good, and for Viṣṭi
     * what to avoid and its common remedy (docs/sources/karanas.md).
     */
    val KARANA: Map<Karana, Reading> = keyed(
        Karana.VAVA to Reading(goodKeys = listOf("virtue", "lasting_work", "work_on_the_move", "increasing_rites", "preparing_medicine", "dharma_practice", "reciting_mantras"), source = Sources.WHITE_BERYL_KARANAS),
        Karana.BALAVA to Reading(goodKeys = listOf("serving_the_teacher", "the_brahmins_affairs", "ordination", "the_parents_affairs", "fire_offerings", "honouring_and_service", "work_with_cattle"), source = Sources.WHITE_BERYL_KARANAS),
        Karana.KAULAVA to Reading(goodKeys = listOf("gathering_merit", "making_images", "consecration", "disputes", "trade", "power_rites", "unsteady_and_moving_work", "moving_goods"), source = Sources.WHITE_BERYL_KARANAS),
        Karana.TAITILA to Reading(goodKeys = listOf("gathering_power", "prayers_for_good_fortune", "power_rites", "increasing_rites", "making_friends", "joyful_occasions"), source = Sources.WHITE_BERYL_KARANAS),
        Karana.GARA to Reading(goodKeys = listOf("field_work", "taking_a_new_home"), source = Sources.WHITE_BERYL_KARANAS),
        Karana.VANIJA to Reading(goodKeys = listOf("buying_and_trading", "lasting_work"), source = Sources.WHITE_BERYL_KARANAS),
        Karana.VISHTI to Reading(goodKeys = listOf("killing_others", "preparing_poison", "harsh_work", "fierce_rites"), avoidKeys = listOf("virtue", "empowerment", "consecration", "lawsuits", "marriage"), source = Sources.WHITE_BERYL_KARANAS),
        Karana.SHAKUNI to Reading(goodKeys = listOf("increasing_rites", "mantras", "cursing", "preparing_medicine"), source = Sources.WHITE_BERYL_KARANAS),
        Karana.CATUSHPADA to Reading(goodKeys = listOf("worship_of_brahmins", "affairs_of_state", "work_with_cattle", "weapon_tormas"), source = Sources.WHITE_BERYL_KARANAS),
        Karana.NAGA to Reading(goodKeys = listOf("lasting_work", "killing_and_robbing", "works_of_good_fortune"), source = Sources.WHITE_BERYL_KARANAS),
        Karana.KIMSTUGHNA to Reading(goodKeys = listOf("virtue", "killing_people", "robbing", "works_of_good_fortune", "wished_for_increase", "empowerment"), source = Sources.WHITE_BERYL_KARANAS),
    )

    /**
     * The karaṇa's dot: Viṣṭi unlucky, since the verse names every virtuous
     * work bad on it and good only harsh ones; the others lucky, since their
     * verses name only what they are good for.
     */
    val KARANA_TONE: Map<Karana, Tone> = Karana.entries.associateWith { if (it == Karana.VISHTI) Tone.BAD else Tone.GOOD }

    /** The four perilous dates of every month (the White Beryl, p. 302). */
    val PERILOUS_DATES: Set<Int> = setOf(8, 15, 22, 30)

    /**
     * The lunar date, 1–30: the White Beryl's good and bad activities, with its
     * place in the five-fold cycle, a birth and a death on it, the four
     * perilous dates and where the la, the life-spirit, sits in a person and in a horse (bla gnas) (docs/sources/lunar-dates.md);
     * the date's result for washing the hair ([hairDate]) is cited with it.
     */
    val LUNAR_DATE: List<Reading> = listOf(
        Reading(goodKeys = listOf("setting_out", "making_images", "lawsuits", "breaking_ground", "pacifying_rites", "war_not_east", "buying_livestock"), avoidKeys = listOf("teaching_dharma", "washing_the_hair", "funeral_rites", "marriage", "giving_anything_out", "worship_of_deities", "averting_rites", "suppressing_sri", "ordination"), source = Sources.WHITE_BERYL_LUNAR_DATES, key = "reading.LunarDate.1"),
        Reading(goodKeys = listOf("consecration", "enthronement", "building_a_hearth", "sowing", "digging_ponds_and_wells", "increasing_rites", "buying_livestock"), avoidKeys = listOf("lawsuits", "setting_out", "washing_the_hair", "building_dams", "fire_offerings"), source = Sources.WHITE_BERYL_LUNAR_DATES, key = "reading.LunarDate.2"),
        Reading(goodKeys = listOf("ordination", "consecration", "setting_out", "lawsuits", "building", "taking_a_new_home", "washing_the_hair", "fire_offerings", "increasing_rites", "power_rites", "war_not_south", "buying_livestock"), avoidKeys = listOf("retinue_and_marriage", "digging_ponds_canals_and_wells"), source = Sources.WHITE_BERYL_LUNAR_DATES, key = "reading.LunarDate.3"),
        Reading(goodKeys = listOf("washing_the_hair", "trade", "taking_servants", "felling_trees", "prostrations", "suppressing_sri", "power_rites", "fierce_rites", "buying_livestock"), avoidKeys = listOf("ordination", "consecration", "setting_out", "bloodletting_and_moxibustion", "leading_an_army", "marriage", "digging_ponds_and_wells", "sowing"), source = Sources.WHITE_BERYL_LUNAR_DATES, key = "reading.LunarDate.4"),
        Reading(goodKeys = listOf("ordination", "washing_the_hair", "setting_out", "consecration", "taking_servants", "pacifying_rites", "buying_livestock"), avoidKeys = listOf("funeral_rites", "marriage"), source = Sources.WHITE_BERYL_LUNAR_DATES, key = "reading.LunarDate.5"),
        Reading(goodKeys = listOf("washing_the_hair", "consecration", "breaking_ground", "increasing_rites"), avoidKeys = listOf("setting_out", "hearing_dharma", "ordination", "taking_servants", "buying_livestock", "enthronement", "building", "marriage"), source = Sources.WHITE_BERYL_LUNAR_DATES, key = "reading.LunarDate.6"),
        Reading(goodKeys = listOf("building", "consecration", "setting_out", "digging_ponds_canals_and_wells", "taking_a_new_home", "funeral_rites", "building_a_hearth", "lawsuits", "war_not_east", "power_rites"), avoidKeys = listOf("washing_the_hair", "taking_servants", "marriage", "ordination", "buying_livestock"), source = Sources.WHITE_BERYL_LUNAR_DATES, key = "reading.LunarDate.7"),
        Reading(goodKeys = listOf("attacking_enemies", "judging_disputes", "enthronement", "consecration", "oaths", "suppressing_sri", "washing_the_hair", "making_images", "building_a_hearth", "fierce_rites"), avoidKeys = listOf("marriage", "new_clothes", "setting_out", "bloodletting", "ordination", "sowing", "digging_ponds_canals_and_wells", "buying_livestock"), source = Sources.WHITE_BERYL_LUNAR_DATES, key = "reading.LunarDate.8"),
        Reading(goodKeys = listOf("enthronement", "consecration", "setting_out", "suppressing_sri", "pacifying_rites", "war_not_south"), avoidKeys = listOf("washing_the_hair", "taking_servants", "funeral_rites", "marriage"), source = Sources.WHITE_BERYL_LUNAR_DATES, key = "reading.LunarDate.9"),
        Reading(goodKeys = listOf("washing_the_hair", "ordination", "consecration", "enthronement", "building_temples_and_stupas", "making_images", "war_not_south", "planting", "increasing_rites"), avoidKeys = listOf("setting_out", "taking_servants", "buying_livestock"), source = Sources.WHITE_BERYL_LUNAR_DATES, key = "reading.LunarDate.10"),
        Reading(goodKeys = listOf("washing_the_hair", "bathing", "tying_on_amulets", "enthronement", "consecration", "ordination", "building", "war_not_south", "breaking_ground", "bloodletting_and_moxibustion", "setting_out", "fierce_rites"), avoidKeys = listOf("taking_servants", "buying_livestock", "breaking_in_livestock"), source = Sources.WHITE_BERYL_LUNAR_DATES, key = "reading.LunarDate.11"),
        Reading(goodKeys = listOf("consecration", "enthronement", "building_temples_and_stupas", "building_a_hearth", "making_images", "sowing", "digging_ponds_canals_and_wells", "pacifying_rites", "war_not_south_or_west"), avoidKeys = listOf("setting_out", "washing_the_hair", "taking_servants", "buying_livestock", "fire_offerings", "ordination"), source = Sources.WHITE_BERYL_LUNAR_DATES, key = "reading.LunarDate.12"),
        Reading(goodKeys = listOf("enthronement", "washing_the_hair", "setting_out", "consecration", "building", "building_a_hearth", "building_temples_and_stupas", "making_images", "fire_offerings", "building_dams", "increasing_rites"), avoidKeys = listOf("digging_ponds_and_wells", "taking_servants", "buying_livestock"), source = Sources.WHITE_BERYL_LUNAR_DATES, key = "reading.LunarDate.13"),
        Reading(goodKeys = listOf("washing_the_hair", "ordination", "consecration", "buying_livestock", "building", "setting_out", "power_rites"), avoidKeys = listOf("sowing", "teaching_dharma", "taking_servants"), source = Sources.WHITE_BERYL_LUNAR_DATES, key = "reading.LunarDate.14"),
        Reading(goodKeys = listOf("six_rites", "taking_a_new_home", "making_images", "building_temples_and_stupas", "consecration", "sowing", "prosperity_rites", "setting_out", "empowerment", "dharma_practice", "washing_the_hair", "gaining_wealth", "funeral_rites", "enthronement", "averting_rites", "building", "buying_livestock"), avoidKeys = listOf("oaths", "marriage", "ordination", "giving_a_child_away", "paying_debts"), source = Sources.WHITE_BERYL_LUNAR_DATES, key = "reading.LunarDate.15"),
        Reading(goodKeys = listOf("breaking_ground", "field_work", "pacifying_rites", "washing_the_hair", "buying_servants_and_goods", "buying_livestock"), avoidKeys = listOf("consecration", "setting_out", "robbery", "quarrels", "building", "enthronement"), source = Sources.WHITE_BERYL_LUNAR_DATES, key = "reading.LunarDate.16"),
        Reading(goodKeys = listOf("funeral_rites", "setting_out", "building_a_hearth", "building", "digging_ponds_and_wells", "sowing", "increasing_rites"), avoidKeys = listOf("washing_the_hair", "building_dams", "fire_offerings", "marriage", "buying_livestock"), source = Sources.WHITE_BERYL_LUNAR_DATES, key = "reading.LunarDate.17"),
        Reading(goodKeys = listOf("washing_the_hair", "virtuous_work", "making_images", "suppressing_sri", "building_a_hearth", "sowing", "building_dams", "fire_offerings", "fierce_rites", "roofing", "hanging_doors", "setting_out", "bloodletting_and_moxibustion", "funeral_rites", "enthronement"), avoidKeys = listOf("digging_ponds_canals_and_wells", "marriage", "buying_livestock"), source = Sources.WHITE_BERYL_LUNAR_DATES, key = "reading.LunarDate.18"),
        Reading(goodKeys = listOf("breaking_ground", "suppressing_sri", "setting_out", "washing_the_hair", "building", "pacifying_rites", "field_work"), avoidKeys = listOf("funeral_rites", "consecration", "enthronement", "building_temples_and_stupas", "marriage", "making_images", "buying_livestock"), source = Sources.WHITE_BERYL_LUNAR_DATES, key = "reading.LunarDate.19"),
        Reading(goodKeys = listOf("increasing_rites"), avoidKeys = listOf("washing_the_hair", "consecration", "enthronement", "setting_out", "making_images"), source = Sources.WHITE_BERYL_LUNAR_DATES, key = "reading.LunarDate.20"),
        Reading(goodKeys = listOf("planting", "setting_out", "power_rites", "buying_livestock"), avoidKeys = listOf("consecration", "taking_servants", "enthronement", "marriage", "building_temples", "making_images", "washing_the_hair"), source = Sources.WHITE_BERYL_LUNAR_DATES, key = "reading.LunarDate.21"),
        Reading(goodKeys = listOf("learning_writing_astrology_and_crafts", "building_a_hearth", "washing_the_hair", "digging_ponds_canals_and_wells", "planting", "gtad_and_sri_rites", "work_with_rock", "buying_livestock"), avoidKeys = listOf("taking_a_new_home", "consecration", "enthronement", "making_images", "council", "marriage", "burial", "setting_out", "taking_servants", "building", "buying_goods", "breaking_in_livestock", "fire_offerings", "building_flood_dikes"), source = Sources.WHITE_BERYL_LUNAR_DATES, key = "reading.LunarDate.22"),
        Reading(goodKeys = listOf("building", "building_a_hearth", "setting_out", "ordination", "washing_the_hair", "sowing", "fire_offerings", "building_dams", "pacifying_rites"), avoidKeys = listOf("digging_ponds_canals_and_wells", "buying_livestock", "buying_servants_and_goods", "consecration", "enthronement"), source = Sources.WHITE_BERYL_LUNAR_DATES, key = "reading.LunarDate.23"),
        Reading(goodKeys = listOf("taking_servants", "buying_goods", "buying_livestock", "setting_out", "sowing", "increasing_rites"), avoidKeys = listOf("enthronement", "consecration", "washing_the_hair"), source = Sources.WHITE_BERYL_LUNAR_DATES, key = "reading.LunarDate.24"),
        Reading(goodKeys = listOf("building", "buying_fields", "setting_out", "breaking_ground", "suppressing_sri", "funeral_rites", "sowing", "fierce_rites", "war_not_east", "buying_livestock"), avoidKeys = listOf("washing_the_hair", "consecration", "enthronement", "taking_servants"), source = Sources.WHITE_BERYL_LUNAR_DATES, key = "reading.LunarDate.25"),
        Reading(goodKeys = listOf("washing_the_hair", "sowing", "breaking_ground", "fierce_rites"), avoidKeys = listOf("taking_servants", "setting_out", "buying_goods", "buying_livestock", "enthronement", "consecration", "building"), source = Sources.WHITE_BERYL_LUNAR_DATES, key = "reading.LunarDate.26"),
        Reading(goodKeys = listOf("setting_out", "washing_the_hair", "funeral_rites", "sowing", "building_a_hearth", "digging_ponds_and_wells", "increasing_rites"), avoidKeys = listOf("enthronement", "consecration", "buying_servants_and_goods", "making_images", "building_temples", "marriage", "fire_offerings", "building_flood_dikes"), source = Sources.WHITE_BERYL_LUNAR_DATES, key = "reading.LunarDate.27"),
        Reading(goodKeys = listOf("fire_offerings", "building_dams", "power_rites"), avoidKeys = listOf("washing_the_hair", "setting_out", "funeral_rites", "taking_servants", "digging_ponds_and_canals", "marriage", "enthronement", "consecration", "sowing", "buying_goods", "buying_livestock", "war_south_or_west"), source = Sources.WHITE_BERYL_LUNAR_DATES, key = "reading.LunarDate.28"),
        Reading(goodKeys = listOf("teaching_dharma", "subduing_enemies", "setting_out", "suppressing_sri", "fierce_rites"), avoidKeys = listOf("sowing", "taking_servants", "breaking_in_livestock", "brewing_beer", "washing_the_hair", "consecration", "funeral_rites", "enthronement", "bloodletting_and_moxibustion", "making_images", "buying_livestock"), source = Sources.WHITE_BERYL_LUNAR_DATES, key = "reading.LunarDate.29"),
        Reading(goodKeys = listOf("power_rites", "sowing"), avoidKeys = listOf("consecration", "enthronement", "washing_the_hair", "setting_out", "bloodletting_and_moxibustion", "funeral_rites", "marriage", "buying_servants_and_goods", "buying_livestock"), source = Sources.WHITE_BERYL_LUNAR_DATES, key = "reading.LunarDate.30"),
    ).mapIndexed { i, r ->
        // The date's class is written once (ROADMAP X13): its paragraph, name and remedy, then what the date adds, the
        // la's rule of every date and the illness of its place in the cycle of eight.
        val date = i + 1
        r.copy(
            key = "reading.${glossKey(LunarDayClass.of(date))}",
            then = listOf(r.key) + if (date in PERILOUS_DATES) listOf("reading.LunarDate.perilous") else emptyList(),
            alsoRows = listOf(r.key, "reading.LunarDate.every", "reading.LunarDateIllness.${i % 8 + 1}"),
            also = listOf(Sources.WHITE_BERYL_HAIR_DATES),
        )
    }

    /**
     * What washing the hair on the date brings, 1–30: the White Beryl's "hair dates", which it says differ a
     * little from its date readings (vol. 2, p. 404), the result alone under `HairDate.<day>`. A detail of the
     * lunar date's sheet, not a reading (ROADMAP X3), cited with [LUNAR_DATE]; the good and bad dates that
     * follow them are the list of box 37 (docs/sources/hair-dates.md).
     */
    fun hairDate(date: Int): String = Catalog.text("HairDate.$date")

    /**
     * The lunar date's dot: lucky on the three virtuous days of the five-fold
     * cycle, unlucky on the other two; mixed for a virtuous day that is also
     * one of the perilous dates (the 8th and the 22nd).
     */
    fun lunarDateTone(date: Int): Tone = when {
        !LunarDayClass.of(date).virtuous -> Tone.BAD
        date in PERILOUS_DATES -> Tone.MIXED
        else -> Tone.GOOD
    }

    /**
     * The date's trigram as the day of one of the White Beryl's eight
     * goddesses: what an illness that comes on that day is traced to, the
     * spirits that harm, how it shows and the rites named for it
     * (docs/sources/lunar-day-signs.md). An illness reading only, so it
     * carries no lists and no tone.
     */
    val TRIGRAM: Map<Trigram, Reading> = keyed(*Trigram.entries.map { it to Reading(source = Sources.WHITE_BERYL_GODDESSES) }.toTypedArray())

    /**
     * The weekday: the White Beryl's verse on its planet, with what it names
     * good and bad, when the planet is strong, setting out, a birth and a
     * death (docs/sources/weekdays.md).
     */
    val WEEKDAY: Map<Weekday, Reading> = keyed(
        Weekday.SUNDAY to Reading(
            goodKeys = listOf("enthronement", "founding_a_palace", "affairs_of_state", "meeting_great_people", "fire_offerings", "preparing_medicine", "bathing", "empowerment", "ordination", "planting_trees", "making_weapons", "building_a_hearth", "raising_banners", "sowing", "averting_thieves", "horse_racing", "breaking_in_horses_and_livestock", "prosperity_rites", "spectacles", "naming", "building_dams", "saddling", "crafts_in_gold_wood_leather_and_bone", "work_with_fire", "smoke_offerings", "reciting_scripture", "worship_of_deities", "presenting_petitions", "prostrations", "study", "going_into_the_forest", "feasts", "making_perfumes", "auspicious_work"),
            avoidKeys = listOf("oaths", "funeral_rites", "carrying_out_the_dead", "harsh_words", "pacifying_rites", "visiting_the_sick", "bloodletting_and_moxibustion", "temple_foundations", "cutting_hair_and_nails", "cutting_and_wearing_new_clothes", "sewing_tents", "taking_a_new_home", "suppressing_sri", "building_towns", "planting", "digging_ponds_and_canals", "breaking_ground", "marriage", "consecration", "planting_flowers", "moving_house", "breaking_in_oxen", "building_storehouses", "sending_out_wealth", "reconciliation", "lawsuits_and_disputes", "setting_out"),
            source = Sources.WHITE_BERYL_WEEKDAYS,
        ),
        Weekday.MONDAY to Reading(
            goodKeys = listOf("preparing_medicine", "sowing", "brewing_beer", "bathing", "work_with_water", "auspicious_work", "taking_servants", "offerings_to_nagas", "building_a_hearth", "taking_a_new_home", "worship_of_deities", "digging_ponds_and_canals", "breaking_ground", "consecration", "marriage", "making_perfumes", "breaking_in_oxen", "spectacles", "reconciliation", "washing_the_hair", "cutting_hair_and_nails", "taking_elixirs", "putting_on_ornaments", "prostrations", "matchmaking", "cutting_clothes", "dairy_work", "breaking_in_horses", "field_work", "planting_trees", "grain_work", "bloodletting_and_moxibustion", "offerings_to_the_lama", "prosperity_rites", "pacifying_rites", "increasing_rites", "temple_foundations", "making_images"),
            avoidKeys = listOf("receiving_wealth", "sending_out_wealth", "funeral_rites", "suppressing_sri", "carrying_out_the_dead", "power_rites", "fierce_rites", "ordination", "hearing_dharma", "lawsuits", "war", "wearing_new_clothes", "building", "making_weapons", "building_dams", "fire_offerings", "hunting", "setting_out"),
            source = Sources.WHITE_BERYL_WEEKDAYS,
        ),
        Weekday.TUESDAY to Reading(
            goodKeys = listOf("war", "martial_skills", "appointing_generals", "fierce_rites", "subduing_enemies", "enthronement", "judging_disputes", "lawsuits", "averting_rites", "suppressing_sri", "horse_racing", "saddling", "fire_offerings", "hurling_zor", "directing_magic", "collecting_debts", "taking_new_lands", "raising_dogs", "moxibustion", "work_with_gold_coral_and_swords", "destroying_forts", "power_rites", "building_flood_dikes"),
            avoidKeys = listOf("ordination", "consecration", "marriage", "bathing", "putting_on_ornaments", "virtuous_work", "empowerment", "divination", "burial", "funeral_rites", "council", "taking_servants", "building", "building_temples", "making_images", "astrology", "preparing_medicine", "crafts", "cutting_hair_and_nails", "sending_out_wealth", "bloodletting", "building_towns", "gatherings", "feasts", "sowing", "worship_of_deities", "building_a_hearth", "building_storehouses", "digging_ponds_and_canals", "field_work", "breaking_ground", "planting_trees", "planting_flowers", "lasting_work", "auspicious_work", "spectacles", "reconciliation", "prosperity_rites", "trade", "cutting_and_wearing_new_clothes", "sewing_tents", "moving_house", "pacifying_rites", "increasing_rites", "setting_out"),
            source = Sources.WHITE_BERYL_WEEKDAYS,
        ),
        Weekday.WEDNESDAY to Reading(
            goodKeys = listOf("poetry_and_grammar", "writing_treatises", "reciting_mantras", "work_with_jewels", "earthworks", "trade", "taking_vows", "consecration", "learning_writing_and_astrology", "empowerment", "studying_the_dharma", "work_with_water", "reconciliation", "seeking_connections", "taking_a_new_home", "putting_on_ornaments", "cutting_and_wearing_new_clothes", "lawsuits", "prosperity_rites", "taking_a_retinue", "pacifying_rites", "washing_the_hair", "presenting_offerings", "building", "digging_ponds_canals_and_wells", "building_temples", "making_images", "building_storehouses", "moving_house", "planting", "breaking_ground", "crafts", "planting_trees", "planting_flowers", "breaking_in_livestock", "astrology_and_divination", "funeral_rites", "saddling", "bloodletting_and_moxibustion", "matchmaking", "cutting_hair_and_nails", "bathing", "magic_shows", "virtuous_work", "increasing_rites", "setting_out"),
            avoidKeys = listOf("ordination", "brewing_beer", "sending_out_wealth", "building_a_hearth", "building_dams", "hearing_dharma", "preparing_medicine", "taking_a_bride", "power_rites", "averting_rites", "disputes", "judging_disputes", "war", "robbery", "fierce_rites"),
            source = Sources.WHITE_BERYL_WEEKDAYS,
        ),
        Weekday.THURSDAY to Reading(
            goodKeys = listOf("ordination", "empowerment", "consecration", "taking_vows", "marriage", "cutting_and_wearing_new_clothes", "sowing", "virtuous_work", "mandala_rites", "fire_offerings", "learning_the_sciences", "teaching_and_hearing_the_dharma", "enthronement", "bloodletting_and_moxibustion", "power_rites", "preparing_medicine", "astrology_and_divination", "building", "building_a_hearth", "taking_a_new_home", "brewing_beer", "reciting_mantras", "putting_on_ornaments", "trade", "suppressing_sri", "building_temples", "making_images", "sewing_tents", "raising_banners", "woodwork", "moving_house", "breaking_in_livestock", "saddling", "taking_a_retinue", "reconciliation", "feasts", "planting_flowers", "planting_trees", "washing_the_hair", "work_with_jewels", "averting_rites", "directing_magic", "the_parents_affairs", "council", "lasting_work", "auspicious_work", "setting_out"),
            avoidKeys = listOf("roofing", "burial", "oaths", "war", "sending_out_livestock", "cutting_hair_and_nails", "hurling_mdos_torma_and_zor", "crafts", "funeral_rites"),
            source = Sources.WHITE_BERYL_WEEKDAYS,
        ),
        Weekday.FRIDAY to Reading(
            goodKeys = listOf("worship_of_deities", "teaching_dharma", "ordination", "consecration", "virtuous_work", "making_images", "brewing_beer", "seeking_friends", "sowing", "matchmaking", "marriage", "trade", "putting_on_ornaments", "making_perfumes", "farming", "building_temples", "building_new_houses", "laying_foundations", "cutting_and_wearing_new_clothes", "building", "digging_ponds_and_canals", "metal_and_jewel_work", "bloodletting", "increasing_rites", "moxibustion", "taking_a_new_home", "spectacles", "taking_a_retinue", "funeral_rites", "horse_racing", "games", "building_a_hearth", "feasts", "washing_the_hair", "cutting_hair_and_nails", "breaking_ground", "saddling", "council", "lasting_work", "auspicious_work", "astrology_and_divination", "learning_the_sciences", "reconciliation", "affairs_of_state", "judging_disputes", "presenting_petitions", "prostrations", "presenting_offerings", "building_dams", "consorting_with_women", "power_rites", "setting_out"),
            avoidKeys = listOf("feuds", "moving_house", "paying_debts", "hurling_mdos_torma_and_zor", "robbery", "fierce_rites", "sending_out_livestock"),
            source = Sources.WHITE_BERYL_WEEKDAYS,
        ),
        Weekday.SATURDAY to Reading(
            goodKeys = listOf("taking_a_new_home", "laying_foundations", "gaining_wealth", "long_life_and_prosperity_rites", "acquiring_goods_and_livestock", "leading_an_army", "field_work", "building_towns", "planting_flowers", "planting_trees", "ironwork", "digging_ponds_and_wells", "breaking_ground", "suppressing_sri", "raising_banners", "building_storehouses", "building", "naming", "consorting_with_women", "making_weapons", "black_rites", "raising_dogs", "astrology", "robbery", "sowing", "killing_others"),
            avoidKeys = listOf("ordination", "consecration", "restoring_vows", "virtuous_work", "council", "auspicious_work", "lasting_work", "cutting_and_wearing_new_clothes", "cutting_hair_and_nails", "increasing_rites", "power_rites", "bloodletting_and_moxibustion", "washing_the_hair", "preparing_medicine", "trade", "averting_rites", "marriage", "sending_out_wealth", "sewing_tents", "funeral_rites", "moving_house", "games", "building_temples", "making_images", "trading_land_and_houses", "saddling", "feasts", "reconciliation", "worship_of_deities", "putting_on_ornaments", "enthronement", "serving_the_king", "prostrations", "presenting_offerings", "affairs_of_state", "judging_disputes", "fighting_enemies", "taking_a_retinue", "spectacles", "setting_out"),
            source = Sources.WHITE_BERYL_WEEKDAYS,
        ),
    )

    /**
     * The weekday's dot: unlucky for Tuesday and Saturday, fierce planets on
     * which the chapter's closing verse says virtuous work is avoided; mixed
     * for Sunday, which that verse names with them though its own verse calls
     * it peaceful; lucky for the other four.
     */
    fun weekdayTone(w: Weekday): Tone = when (w) {
        Weekday.TUESDAY, Weekday.SATURDAY -> Tone.BAD
        Weekday.SUNDAY -> Tone.MIXED
        else -> Tone.GOOD
    }

    /** The activity lists of one factor: lists only, which the weighing reads, with no text of their own. */
    private fun electional(arg: String, good: List<String>, bad: List<String>) =
        Reading(
            goodKeys = good, avoidKeys = bad, source = Sources.KUN_PHAN_ME_LONG, also = listOf(Sources.WHITE_BERYL_WORKS, Sources.HENNING_ELECTIONAL),
            key = "reading.Electional.$arg",
        )

    /**
     * A White Beryl verse's good and avoid lists first, then the activity lists' [good] and [bad] without each
     * entry that names a work of the verse's other side, since the White Beryl counts above them (SPEC §5.10).
     */
    private fun verseFirst(verse: Pair<List<String>, List<String>>, good: List<String>, bad: List<String>): Pair<List<String>, List<String>> {
        val (verseGood, verseAvoid) = verse
        fun against(side: List<String>): (String) -> Boolean {
            val named = Activities.of(side)
            return { key -> Activities.of(listOf(key)).any { it in named } }
        }
        return (verseGood + good.filterNot(against(verseAvoid))).distinct() to (verseAvoid + bad.filterNot(against(verseGood))).distinct()
    }

    /** What the activity lists name each weekday, lunar date, day animal and trigram good or bad for. */
    val ELECTIONAL_WEEKDAY: Map<Weekday, Reading> = Weekday.entries.associateWith { w ->
        electional("weekday", Electional.good { w in it.weekdays }, Electional.bad { w in it.weekdays })
    }
    val ELECTIONAL_DATE: Map<Int, Reading> = (1..30).associateWith { d ->
        electional("date", Electional.good { d in it.dates }, Electional.bad { d in it.dates })
    }

    /**
     * The date's lists in the Hor months where some list names that month's date alone ([zanshin.core.tibetan.Factors.monthDates]).
     * The month's own date outweighs the plain date of the other side: work 14 names the 25th good and the 12th month's 25th bad.
     */
    val ELECTIONAL_MONTH_DATE: Map<Pair<Int, Int>, Reading> =
        Electional.ACTIVITIES.flatMap { it.good.monthDates + it.bad.monthDates }.toSet().associateWith { md ->
            val (_, d) = md
            electional(
                "date",
                Electional.ACTIVITIES.filter { md in it.good.monthDates || d in it.good.dates && md !in it.bad.monthDates }.map { it.wording },
                Electional.ACTIVITIES.filter { md in it.bad.monthDates || d in it.bad.dates && md !in it.good.monthDates }.map { it.wording },
            )
        }

    /** What the activity lists name lunar date [date] of Hor month [month] good or bad for. */
    fun electionalDate(month: Int, date: Int): Reading = ELECTIONAL_MONTH_DATE[month to date] ?: ELECTIONAL_DATE.getValue(date)
    /**
     * The day animal's lists: the White Beryl's results of the twelve day animals first ([DayAnimalVerses]),
     * then the activity lists without the works the White Beryl names the other way, since it counts above
     * them (SPEC §5.10).
     */
    val ELECTIONAL_ANIMAL: Map<Animal, Reading> = Animal.entries.associateWith { a ->
        val (goodKeys, avoidKeys) = verseFirst(DayAnimalVerses.LISTS.getValue(a), Electional.good { a in it.animals }, Electional.bad { a in it.animals })
        Reading(
            goodKeys = goodKeys,
            avoidKeys = avoidKeys,
            source = Sources.WHITE_BERYL_DAY_ANIMALS,
            also = listOf(Sources.KUN_PHAN_ME_LONG, Sources.WHITE_BERYL_WORKS, Sources.HENNING_ELECTIONAL),
            key = "reading.Electional.animal",
        )
    }
    /**
     * The lunar date's animal, the *nyi ma* (open question 9): where the earth
     * lord sits in the house on a day of that animal, in which part of the
     * house, where the hearth god is, and the earth lord who witnesses it,
     * all for the reckoning of the dead (WB vol. 2, pp. 223–226, and the *kun
     * phan me long*'s chart, img. 103; docs/sources/earth-lords.md), with
     * the day animal's lists ([ELECTIONAL_ANIMAL]): the White Beryl's results of the day animals and the activity lists.
     */
    val EARTH_LORD: Map<Animal, Reading> = Animal.entries.associateWith { a ->
        val lists = ELECTIONAL_ANIMAL.getValue(a)
        Reading(
            goodKeys = lists.goodKeys, avoidKeys = lists.avoidKeys, source = Sources.WHITE_BERYL_EARTH_LORDS,
            also = listOf(Sources.KUN_PHAN_ME_LONG_EARTH_LORDS, Sources.WHITE_BERYL_DAY_ANIMALS, Sources.HENNING_ELECTIONAL, Sources.KUN_PHAN_ME_LONG),
            key = "reading.EarthLord", arg = "reading.EarthLord.${a.name}",
        )
    }
    /**
     * The *bla mkhyen* of the day, in the direction of the day's seven-red
     * (WB vol. 2, p. 224), with what the year's section names avoided towards
     * it, whom it harms and the remedy (p. 180); the day's sme ba by the count
     * of [zanshin.core.tibetan.DaySmeBa]. Its direction fills the summary.
     */
    val BLA_MKHYEN: Map<Direction, Reading> = Direction.entries.associateWith { d ->
        Reading(
            avoidKeys = listOf(
                "markets", "any_building_work", "seeking_land", "taking_out_a_corpse", "building_graves", "founding_a_palace",
                "funeral_rites", "taking_in_a_dog", "setting_up_a_gate", "building_a_hearth", "war", "robbery",
            ),
            source = Sources.WHITE_BERYL_BLA_MKHYEN,
            also = listOf(
                Sources.GZUNGS_BSDUS, Sources.GDUGS_DKAR, Sources.SNANG_BRGYAD, Sources.MTSHAN_BRJOD, Sources.TOG_GZUNGS,
                Sources.BLO_BZANG_SBYIN_PA_DAY_SME_BA, Sources.MDO_KHAMS_STOD_DAY_SME_BA,
            ),
            key = "reading.BlaMkhyen", arg = glossKey(d),
        )
    }
    /**
     * The date's trigram: what the White Beryl names good and to avoid when it rises on the date (ch. 33, [DateSignVerses]),
     * then the activity lists without the works it names the other way, since it counts above them (ROADMAP O13), and
     * its remedy (p. 367) as the Remedy row.
     */
    val ELECTIONAL_TRIGRAM: Map<Trigram, Reading> = Trigram.entries.associateWith { t ->
        val (good, avoid) = verseFirst(DateSignVerses.TRIGRAM.getValue(t), Electional.good { t in it.trigrams }, Electional.bad { t in it.trigrams })
        Reading(
            goodKeys = good, avoidKeys = avoid, source = Sources.WHITE_BERYL_DATE_SIGNS,
            also = listOf(Sources.KUN_PHAN_ME_LONG, Sources.WHITE_BERYL_WORKS, Sources.HENNING_ELECTIONAL),
            key = "reading.Electional.trigram", alsoRows = listOf("reading.DateTrigram.${t.name}"),
        )
    }

    /**
     * The trigram row's sheet: the goddess's reading with what the trigram rising on the date is good and bad for
     * ([ELECTIONAL_TRIGRAM], the White Beryl's ch. 33 above the boxes) and its remedy (ROADMAP O13).
     */
    val TRIGRAM_SHEET: Map<Trigram, Reading> = Trigram.entries.associateWith { t ->
        val lists = ELECTIONAL_TRIGRAM.getValue(t)
        TRIGRAM.getValue(t).let { it.copy(goodKeys = lists.goodKeys, avoidKeys = lists.avoidKeys, also = it.also + Sources.WHITE_BERYL_DATE_SIGNS, alsoRows = it.alsoRows + lists.alsoRows) }
    }

    /**
     * The element pair of weekday and mansion, the small combination: the
     * White Beryl's verse on the ten (vol. 2, p. 333), with what each is good
     * for; the names as Rabten prints them. The verse's close, that the pair
     * makes every work good or bad over the weekday and the mansion, is the
     * family's line (`about.ElementPair`), and each pair's grade its *Rank* row.
     */
    val ELEMENT_PAIR: Map<ElementPair, Reading> = keyed(
        ElementPair.EARTH_EARTH to wbPair("setting_up_supports", "building", "buying_fields", "increasing_rites", "council", "lasting_work"),
        ElementPair.WATER_WATER to wbPair("trade", "field_work", "preparing_medicine", "bathing", "taking_a_bride", "long_life_and_prosperity_rites"),
        ElementPair.EARTH_WATER to wbPair("putting_on_ornaments", "games", "feasts"),
        ElementPair.FIRE_FIRE to wbPair("trade", "sowing", "giving_anything_out", "prosperity_rites", "virtuous_work"),
        ElementPair.WIND_WIND to wbPair("travel", "reconciliation", "unsteady_and_moving_work", "fierce_rites"),
        ElementPair.FIRE_WIND to wbPair("worship_of_deities", "dharma_practice", "pacifying_rites", "increasing_rites", "power_rites"),
        ElementPair.EARTH_WIND to wbPair(),
        ElementPair.WATER_WIND to wbPair(),
        ElementPair.EARTH_FIRE to wbPair("leading_an_army", "subduing_enemies", "fierce_rites", "disputes"),
        ElementPair.FIRE_WATER to wbPair("killing_others", "directing_magic", "preparing_poison"),
    )

    private fun wbPair(vararg good: String) = Reading(goodKeys = good.toList(), source = Sources.WHITE_BERYL_COMBINATIONS, also = listOf(Sources.RABTEN))

    /**
     * Rāhu's course by lunar date, the White Beryl's detailed account (vol. 2,
     * pp. 237–238; docs/sources/rahu.md): on the sixteen dates it enters a
     * direction or turns back, when and where it moves, and what that day is
     * good and bad for. Dates it does not name have no entry. This and the
     * general course both add its course over the hours of any day (p. 239).
     */
    val RAHU: Map<Int, Reading> = mapOf(
        1 to rahu(1, good = listOf("fierce_rites", "hurling_zor")),
        4 to rahu(4, good = listOf("taking_a_bride", "trade", "felling_trees", "virtuous_work", "brewing_beer"), avoid = listOf("funerals", "teaching_dharma", "reconciliation")),
        6 to rahu(6, good = listOf("fierce_rites")),
        8 to rahu(8, good = listOf("lawsuits", "attacking_enemies", "robbery", "oaths"), avoid = listOf("washing_the_hair", "sewing", "taking_a_bride", "bathing")),
        11 to rahu(11, good = listOf("killing_others", "black_rites")),
        12 to rahu(12, good = listOf("bathing", "feasts", "paying_debts", "washing_the_hair", "sowing"), avoid = listOf("taking_servants", "breaking_in_livestock")),
        14 to rahu(14, good = listOf("fierce_rites")),
        15 to rahu(15, good = listOf("worship_of_deities", "prosperity_rites", "empowerment", "dharma_practice"), avoid = listOf("sending_out_wealth", "oaths", "taking_a_bride", "giving_a_child_away")),
        17 to rahu(17, good = listOf("fierce_rites")),
        18 to rahu(18, good = listOf("ordination", "building_temples_and_stupas", "setting_out", "leading_an_army"), avoid = listOf("oaths", "prostrations", "building", "hanging_doors", "roofing")),
        21 to rahu(21, good = listOf("fierce_rites")),
        22 to rahu(22, good = listOf("crafts", "learning_writing_and_astrology", "digging_ponds_and_canals", "gtad_and_sri_rites", "council"), avoid = listOf("building_a_house", "breaking_in_livestock")),
        24 to rahu(24, good = listOf("fierce_rites")),
        25 to rahu(25, good = listOf("buying_fields", "building"), avoid = listOf("sending_out_wealth", "leading_an_army")),
        27 to rahu(27),
        29 to rahu(29, good = listOf("fierce_rites", "subduing_enemies"), avoid = listOf("dharma_practice", "sowing", "brewing_beer")),
    )

    private fun rahu(date: Int, good: List<String> = emptyList(), avoid: List<String> = emptyList()) = Reading(
        goodKeys = good, avoidKeys = avoid, source = Sources.WHITE_BERYL_RAHU, key = "reading.Rahu.$date",
        alsoRows = listOf("reading.Rahu"),
    )

    /**
     * The combination period (*dus sbyor*) of each sign, the White Beryl's
     * chapter on the twelve houses at the moment (vol. 2, pp. 371–376;
     * docs/sources/combination-period.md): what is to be done and avoided
     * while the sign rises, and whether the period is to be accomplished
     * (lucky) or avoided (unlucky). The text holds it above every factor of
     * the day, since their works are all complete in its house.
     */
    val DUS_SBYOR: Map<ZodiacSign, Pair<Tone, Reading>> = mapOf(
        ZodiacSign.ARIES to dusSbyor("ARIES", Tone.BAD, good = listOf("empowerment", "ordination", "taking_servants", "cutting_hair_and_nails", "fighting_enemies", "war", "robbery", "seeking_connections", "fire_offerings", "fierce_rites"), avoid = listOf("consecration", "building_temples_and_stupas", "making_images", "taking_a_bride", "building_walls", "bloodletting_and_moxibustion", "trade", "bringing_rain", "virtuous_acts_for_the_living", "council", "auspicious_work", "digging_ponds_canals_and_wells", "sowing", "worship_of_deities", "planting_trees_and_flowers", "pacifying_rites", "power_rites", "increasing_rites")),
        ZodiacSign.TAURUS to dusSbyor("TAURUS", Tone.GOOD, good = listOf("ordination", "fire_offerings", "power_rites", "fierce_rites", "putting_on_ornaments", "taking_a_bride", "cutting_and_wearing_new_clothes", "crafts", "bloodletting_and_moxibustion", "astrology_and_divination", "cutting_hair_and_nails", "worship_of_deities", "averting_rites", "suppressing_sri", "building_temples_and_stupas", "making_images", "presenting_offerings", "consecration", "building_walls", "buying_fields", "building_storehouses", "council", "auspicious_work", "virtuous_acts_for_the_living", "digging_ponds_canals_and_wells", "sowing", "sewing_tents", "raising_banners", "taking_servants", "matchmaking", "planting_trees_and_flowers", "breaking_in_horses_and_livestock", "trade", "taking_a_new_home", "spectacles"), avoid = listOf()),
        ZodiacSign.GEMINI to dusSbyor("GEMINI", Tone.GOOD, good = listOf("empowerment", "consecration", "dharma_practice", "worship_of_deities", "preparing_medicine", "building_temples", "making_images", "raising_banners", "taking_a_bride", "cutting_and_wearing_new_clothes", "putting_on_ornaments", "crafts", "digging_ponds_canals_and_wells", "cutting_hair_and_nails", "trade", "planting_trees_and_flowers", "spectacles", "bloodletting_and_moxibustion", "study", "naming", "increasing_rites"), avoid = listOf("power_rites", "fierce_rites", "pacifying_rites", "ordination", "building_walls")),
        ZodiacSign.CANCER to dusSbyor("CANCER", Tone.BAD, good = listOf("suppressing_sri", "digging_ponds_and_wells", "work_with_water", "increasing_rites", "bringing_rain", "leading_an_army", "unsteady_and_moving_work"), avoid = listOf("consecration", "building_walls", "cutting_and_wearing_new_clothes", "crafts", "auspicious_work", "council", "virtuous_acts_for_the_living", "taking_servants", "washing_the_hair", "cutting_hair_and_nails", "worship_of_deities", "making_images", "sowing", "building_storehouses", "raising_banners", "breaking_in_horses_and_livestock", "horse_racing", "preparing_medicine")),
        ZodiacSign.LEO to dusSbyor("LEO", Tone.GOOD, good = listOf("ordination", "building_temples_and_stupas", "worship_of_deities", "fire_offerings", "pacifying_rites", "power_rites", "averting_rites", "astrology_and_divination", "suppressing_sri", "putting_on_ornaments", "taking_a_bride", "enthronement", "building_walls", "building_a_hearth", "sewing_tents", "first_wearing_of_new_clothes", "crafts", "cutting_hair_and_nails", "virtuous_acts_for_the_living", "auspicious_work", "council", "honouring_and_petitioning", "empowerment", "spectacles", "breaking_in_horses_and_livestock", "horse_racing", "leading_an_army", "taking_a_retinue", "raising_banners", "trade", "reconciliation", "building_dams"), avoid = listOf()),
        ZodiacSign.VIRGO to dusSbyor("VIRGO", Tone.GOOD, good = listOf("building_temples", "making_images", "taking_a_bride", "putting_on_ornaments", "cutting_and_wearing_new_clothes", "crafts", "washing_the_hair", "preparing_medicine", "bloodletting_and_moxibustion", "building_walls", "reconciliation", "setting_out", "astrology_and_divination", "cutting_hair_and_nails", "auspicious_work", "virtuous_acts_for_the_living", "council", "building_dams", "trade", "pacifying_rites", "increasing_rites", "lasting_work", "unsteady_and_moving_work", "affairs_of_state"), avoid = listOf("ordination", "leading_an_army", "fierce_rites")),
        ZodiacSign.LIBRA to dusSbyor("LIBRA", Tone.BAD, good = listOf("farming", "trade", "breaking_ground", "lasting_work", "astrology_and_divination", "building_dams", "power_rites"), avoid = listOf("consecration", "making_images", "taking_a_bride", "crafts", "auspicious_work", "council", "virtuous_acts_for_the_living", "washing_the_hair", "bathing", "cutting_hair_and_nails", "building_walls", "planting_trees_and_flowers", "bringing_rain", "raising_banners", "naming", "taking_servants", "pacifying_rites", "increasing_rites")),
        ZodiacSign.SCORPIO to dusSbyor("SCORPIO", Tone.BAD, good = listOf("consecration", "empowerment", "averting_rites", "suppressing_sri", "serving_the_king", "lasting_work", "trade", "fierce_rites", "making_weapons"), avoid = listOf("building_temples", "making_images", "enthronement", "bringing_rain", "cutting_clothes", "building_walls", "taking_a_bride", "council", "auspicious_work", "virtuous_acts_for_the_living", "preparing_medicine", "bloodletting_and_moxibustion", "cutting_hair_and_nails", "sewing_tents", "building_storehouses", "leading_an_army", "farming", "sowing", "raising_banners", "worship_of_deities", "naming", "reconciliation", "pacifying_rites", "increasing_rites", "power_rites")),
        ZodiacSign.SAGITTARIUS to dusSbyor("SAGITTARIUS", Tone.GOOD, good = listOf("building_temples", "making_images", "suppressing_sri", "setting_out", "taking_a_bride", "putting_on_ornaments", "enthronement", "first_wearing_of_new_clothes", "preparing_medicine", "taking_a_retinue", "astrology_and_divination", "averting_rites", "sewing_tents", "building_walls", "digging_ponds_and_wells", "breaking_ground", "medical_treatment", "breaking_in_horses_and_livestock", "virtuous_acts_for_the_living", "council", "auspicious_work", "spectacles", "raising_banners", "leading_an_army", "naming", "averting_thieves", "pacifying_rites", "increasing_rites", "fierce_rites"), avoid = listOf("building_dams", "worship_of_deities", "ordination")),
        ZodiacSign.CAPRICORN to dusSbyor("CAPRICORN", Tone.BAD, good = listOf("ordination", "sowing", "digging_ponds_canals_and_wells", "taking_servants", "work_with_water", "travel", "freeing_the_bound", "taking_a_maidservant", "work_with_four_footed_animals", "setting_out", "lawsuits", "lasting_work", "washing_the_hair", "suppressing_sri", "theft_and_raids", "planting_flowers", "planting_trees", "killing_others"), avoid = listOf("consecration", "building_temples", "making_images", "crafts", "auspicious_work", "virtuous_acts_for_the_living", "council", "fire_offerings", "taking_a_bride", "enthronement", "preparing_medicine", "bloodletting_and_moxibustion", "cutting_hair_and_nails", "worship_of_deities", "building_walls", "sewing_tents", "pacifying_rites", "increasing_rites", "power_rites", "reconciliation", "raising_banners")),
        ZodiacSign.AQUARIUS to dusSbyor("AQUARIUS", Tone.GOOD, good = listOf("ordination", "building_temples_and_stupas", "making_images", "bathing", "washing_the_hair", "building_walls", "taking_a_new_home", "digging_ponds_canals_and_wells", "breaking_ground", "learning_writing_and_astrology", "auspicious_work", "virtuous_acts_for_the_living", "council", "pacifying_rites", "increasing_rites", "lasting_work", "building_a_hearth", "building_storehouses", "sowing", "planting_trees_and_flowers", "sewing_tents", "naming"), avoid = listOf("bloodletting_and_moxibustion", "fierce_rites", "leading_an_army", "horse_racing", "building_dams")),
        ZodiacSign.PISCES to dusSbyor("PISCES", Tone.GOOD, good = listOf("dharma_practice", "ordination", "study", "putting_on_ornaments", "taking_a_bride", "enthronement", "cutting_clothes", "crafts", "cutting_hair_and_nails", "building_walls", "building_a_hearth", "preparing_medicine", "bloodletting_and_moxibustion", "astrology_and_divination", "washing_the_hair", "bathing", "breaking_ground", "farming", "work_with_cattle", "sowing", "travel", "learning_the_sciences", "setting_out", "sewing_tents", "reconciliation", "planting_trees_and_flowers", "spectacles", "naming", "pacifying_rites"), avoid = listOf("building_temples_and_stupas", "making_images", "increasing_rites", "fierce_rites", "leading_an_army", "building_dams", "fire_offerings")),
    )

    private fun dusSbyor(sign: String, tone: Tone, good: List<String>, avoid: List<String>) = tone to Reading(
        goodKeys = good, avoidKeys = avoid, source = Sources.WHITE_BERYL_DUS_SBYOR, also = listOf(Sources.KUN_PHAN_ME_LONG_DUS_SBYOR),
        key = "reading.DusSbyor.$sign",
    )

    /**
     * The works' own hours (SPEC §5.13): for each sign, the works the White Beryl's chapter 34 names
     * good or to avoid while it rises ([zanshin.core.tibetan.WhiteBerylWorks.SIGNS]), in the order of
     * the lists. Each is that work's particular case, which stands above the period's general
     * reading for it (WB vol. 2, p. 376: «དམིགས་བསལ་བྱུང་ན་དེ་ཉིད་གཙོ»); none where the chapter names none.
     */
    val WORKS_SIGN: Map<ZodiacSign, Reading> = ZodiacSign.entries.associateWith { sign ->
        Reading(
            goodKeys = Electional.ACTIVITIES.filter { sign in it.good.signs }.map { it.wording },
            avoidKeys = Electional.ACTIVITIES.filter { sign in it.bad.signs }.map { it.wording },
            source = Sources.WHITE_BERYL_WORKS, key = "reading.WorksSign",
        )
    }

    /**
     * The combination period of [sign] as the hours show it: [DUS_SBYOR]'s reading without the
     * wordings that name an act ([Activities.of]) whose own hours ([WORKS_SIGN]) put it on the other
     * side, the particular case standing above the general one.
     */
    fun period(sign: ZodiacSign): Pair<Tone, Reading> {
        val (tone, reading) = DUS_SBYOR.getValue(sign)
        val own = WORKS_SIGN.getValue(sign)
        val ownGood = Activities.of(own.goodKeys)
        val ownAvoid = Activities.of(own.avoidKeys)
        fun against(key: String, other: Set<Activity>) = Activities.of(listOf(key)).any { it in other }
        return tone to reading.copy(
            goodKeys = reading.goodKeys.filterNot { against(it, ownAvoid) },
            avoidKeys = reading.avoidKeys.filterNot { against(it, ownGood) },
        )
    }

    /**
     * Rāhu's course by month (the White Beryl, vol. 2, pp. 238–239;
     * docs/sources/rahu.md): in the first two months of spring it moves "like a
     * messenger turning its head" through the parts of its body on given
     * dates, and in the three months of autumn it takes seven forms on given
     * dates, times and directions; on all of them fierce work is good. Keyed
     * by Tibetan month and date, each with its month's dates as its *How it falls* line. Summer and winter are not given. The passage
     * is in WB's chapter 31, which counts its seasons by the Chinese reckoning
     * ([SeasonReckoning.CHINESE]: its p. 206 goes through the tiger to sheep
     * months and then "the three of autumn", and the bad days of p. 228 by
     * animal month are those of its "other way" by season-month): spring is
     * the 11th, 12th and 1st months, autumn the 5th to the 7th.
     */
    val RAHU_MONTH: Map<Pair<Int, Int>, Reading> = buildMap {
        val chinese = SeasonReckoning.CHINESE
        // In spring the part of its body Rāhu stands in, by the date.
        val spring = listOf(
            mapOf(6 to "eye", 9 to "right_shoulder", 11 to "left_shoulder", 13 to "heart"),
            mapOf(16 to "eye", 9 to "head", 11 to "heart", 13 to "left_shoulder", 19 to "right_shoulder"),
        )
        for ((season, parts) in spring.withIndex()) {
            for ((date, part) in parts) put(chinese.month(season) to date, rahuMonth(MonthFall(season, date, parts.keys), "SPRING", "SPRING.$part"))
        }
        val autumn = setOf(15, 11, 8, 4, 22, 25, 29)
        for (season in 6..8) for (date in autumn) put(chinese.month(season) to date, rahuMonth(MonthFall(season, date, autumn), "autumn.$date"))
    }

    private fun rahuMonth(fall: Fall, vararg then: String) = Reading(
        goodKeys = listOf("fierce_rites"), source = Sources.WHITE_BERYL_RAHU, key = "reading.RahuMonth", then = then.map { "reading.RahuMonth.$it" },
        falls = listOf(fall),
    )

    /**
     * Rāhu among the earth lords that move by date ([RahuBySeason], WB vol. 2, p. 232, section 27): the
     * dates of each season-month he seeks food on, when works great and small for the living and the
     * dead are avoided, above all work with earth and with mud («ཁྱད་པར་ས་ལས་འདམ་ལས་ངན», as the Zhol print
     * has it), and hurling zor and fierce work are auspicious. Keyed by season-month, 0–10; the
     * last month of winter has none. [rahuSeason] gives the day's, with its *How it falls* line.
     */
    val RAHU_SEASON: Map<Int, Reading> = (0..10).associateWith {
        Reading(
            goodKeys = listOf("hurling_zor", "fierce_rites"), avoidKeys = listOf("works_for_the_dead_and_the_living", "earthworks", "work_with_mud"),
            source = Sources.WHITE_BERYL_EARTH_LORD_COURSES, key = "reading.RahuSeason",
        )
    }

    /** Rāhu's course among the earth lords on [date] of Hor month [month], or null: [RAHU_SEASON]'s with the month's dates. */
    fun rahuSeason(month: Int, date: Int): Reading? = RahuBySeason.of(month, date)?.let { s ->
        RAHU_SEASON.getValue(s).copy(falls = listOf(MonthFall(s, date, RahuBySeason.DATES[s])))
    }

    /**
     * The earth lords that move by date ([EarthLordCourses], WB vol. 2, pp. 226–235;
     * docs/sources/earth-lord-courses.md): each course's reading, the whole course as WB gives it
     * under `reading.EarthLord.<COURSE>`, with the lists of what it names good and to avoid. A strike
     * names good what its turning names to avoid (p. 232: «ཐེབས་ལ་ … བཟང་། །བཟློག་ལ་དེ་དག་སྤང་བར་བྱ།»; p. 234 the
     * nāgas'); the *gnyan*'s strikes are judged "by the reasoning above" and carry no lists of their own.
     * Shown, not weighed: WB's order of strength (vol. 2, p. 376) does not rank the earth lords (SPEC §5.12).
     */
    fun earthLord(days: List<CourseDay>): Reading {
        val readings = days.map(::earthLord)
        return readings.singleOrNull() ?: readings.first().copy(
            goodKeys = readings.flatMap { it.goodKeys }.distinct(),
            avoidKeys = readings.flatMap { it.avoidKeys }.distinct(),
            moreArgs = readings.drop(1).mapNotNull { it.arg },
            falls = readings.flatMap { it.falls },
            alsoRows = readings.flatMap { it.alsoRows }.distinct(),
        )
    }

    /** One course's reading on one day, the course's own (SPEC §5.13). */
    fun earthLord(day: CourseDay): Reading {
        val c = day.course
        val key = "reading.EarthLord.${c.name}"
        fun r(good: List<String> = emptyList(), avoid: List<String> = emptyList(), arg: String? = null) = Reading(
            goodKeys = good, avoidKeys = avoid, source = Sources.WHITE_BERYL_EARTH_LORD_COURSES,
            also = listOf(Sources.WHITE_BERYL_MODEL_ALMANAC), key = key, arg = arg,
        )
        // A black month's line is its reading's own row, beside its third's or its year's key.
        fun black(good: List<String> = emptyList(), avoid: List<String>, arg: String?, line: String) = Reading(
            goodKeys = good, avoidKeys = avoid, source = Sources.WHITE_BERYL_BLACK_MONTHS,
            also = listOf(Sources.WHITE_BERYL_MONTH_HEADING), key = key, arg = arg, alsoRows = listOf(line),
        )
        val strike = day.event == CourseEvent.STRIKES
        fun struck(works: List<String>) =
            if (strike) r(good = works, arg = "$key.STRIKES") else r(avoid = works, arg = "$key.TURNS_BACK")
        val base = when (c) {
            // p. 212, with p. 359's list: «གསོན་གཤིན་བྱ་བ་ཐམས་ཅད་དང་། །ཁྱད་པར་ཤིད་མཁར་དགེ་བའི་ལས། …མཐུ་གཏད་མནན་བསྲེག་དགྲ་ལིང་འདྲི། །དྲག་ལས་དབྱེ་སེལ་སྦྱོར་བཤིག་བཟང»
            EarthLordCourse.ZLA_NAG -> black(
                good = listOf("directing_magic", "suppressing", "drawing_the_effigy", "fierce_rites", "separating_and_breaking_unions"),
                avoid = listOf(
                    "works_for_the_dead_and_the_living", "funeral_rites", "building_forts", "virtuous_work", "trade", "burial", "earthworks",
                    "sending_out_wealth", "weddings", "ordination", "consecration", "enthronement", "adding_storeys", "roofing", "making_images",
                    "taking_a_bride",
                ),
                arg = null,
                line = "$key.${day.variant}",
            )
            // p. 212: one work for each year, «ཚེས་བརྒྱད་ཐོ་རེངས་ཤིད་བྱས་ན། …ཉེར་གཉིས་བྱ་ཉལ་ཙམ་ལ་ནི། །དུས་དེར་ནོར་ཕྱིར་མི་བཏང་ངོ»
            EarthLordCourse.KI_KANG_ZLA_NAG -> black(
                avoid = when (Animal.valueOf(day.variant!!)) {
                    Animal.TIGER, Animal.RABBIT, Animal.DRAGON, Animal.SNAKE, Animal.MOUSE -> listOf("funeral_rites")
                    Animal.HORSE -> listOf("building_forts")
                    Animal.SHEEP -> listOf("trade")
                    Animal.MONKEY -> listOf("burial")
                    Animal.BIRD -> listOf("virtuous_work")
                    Animal.DOG -> listOf("earthworks")
                    Animal.PIG -> listOf("work_with_wood", "carrying_out_the_dead")
                    Animal.OX -> listOf("sending_out_wealth")
                },
                arg = "$key.${day.variant}",
                line = "$key.${day.variant}",
            )
            EarthLordCourse.NAG_CHEN -> r(
                good = listOf("black_rites"),
                avoid = listOf(
                    "works_for_the_dead_and_the_living", "sending_out_wealth", "empowerment", "consecration", "taking_a_bride",
                    "building", "building_graves", "trade", "virtuous_work",
                ),
            )
            EarthLordCourse.NAG_CHUNG -> r(avoid = listOf("death_rites", "taking_a_bride", "consecration", "feasts", "funeral_rites", "sending_out_wealth"))
            EarthLordCourse.PI_LING -> r(
                good = listOf("suppressing_and_gtad", "sending_hail", "hurling_zor", "throwing_mdos_and_torma", "attacking", "fierce_rites"),
                avoid = listOf(
                    "everything", "taking_a_bride", "moving_house", "building", "building_walls", "consecration", "building_temples_and_stupas",
                    "death_rites", "enthronement", "burial", "funeral_rites", "spectacles", "feasts", "drawing_mandalas", "raising_banners", "digging",
                ),
            )
            EarthLordCourse.ZIN_PHUNG -> r(
                avoid = when (day.variant) {
                    "middle" -> listOf("everything")
                    "0" -> listOf("building", "making_tsatsas", "drawing_mandalas", "filling_holes", "roofing", "seeking_a_grave_site")
                    "1" -> listOf("earthworks", "work_with_water", "digging_ponds_and_canals", "sowing", "grain_work", "wells")
                    "2" -> listOf("earthworks", "setting_up_growth", "building_walls", "pulling_down_the_yak_wood")
                    else -> listOf("earthworks", "building_temples_and_stupas", "laying_foundations")
                } + listOf("council", "taking_a_bride", "spectacles", "feasts", "building", "carrying_out_a_corpse", "funeral_rites", "war_and_raids").let {
                    if (day.variant == "middle") emptyList() else it
                }.distinct(),
                arg = "$key.${day.variant}",
            )
            EarthLordCourse.PHUNG_ZOR -> r(
                good = listOf("black_rites"),
                avoid = listOf(
                    "seeking_ones_aims", "moving_house", "feasts", "retreat_practice", "empowerment", "teaching", "giving_vows", "council",
                    "sending_messages", "taking_a_child_out", "carrying_out_a_corpse", "taking_a_bride", "burial", "war_and_raids", "spectacles",
                    "funeral_rites", "works_for_the_dead_and_the_living", "paying_debts", "virtuous_work", "building",
                ),
            )
            EarthLordCourse.KI_KANG -> r(
                good = listOf("fierce_and_harsh_work"),
                avoid = listOf("works_for_the_dead_and_the_living", "war", "spectacles", "paying_debts", "pacifying_rites", "virtuous_work"),
            )
            EarthLordCourse.HAL_KHYI -> r(
                good = listOf("directing_magic", "bad_work"),
                avoid = listOf(
                    "taking_a_bride", "building", "spectacles", "feasts", "funeral_rites", "war", "carrying_out_a_corpse", "giving_and_taking_dogs",
                    "moving_house", "counsel", "virtuous_work",
                ),
            )
            EarthLordCourse.GNAM_KHYI -> r(avoid = listOf("works_for_the_dead_and_the_living", "taking_a_bride", "building", "carrying_out_a_corpse"))
            EarthLordCourse.GNAM_SBYOR -> r(avoid = listOf("a_new_couple_joining", "taking_a_bride", "carrying_out_a_corpse"))
            EarthLordCourse.GZA_RGOD -> r(good = listOf("throwing_mdos_and_torma", "fierce_rites"), avoid = listOf("giving_and_taking_a_bride", "carrying_out_a_corpse"))
            EarthLordCourse.DBUL_PO -> r(
                avoid = listOf(
                    "feasts", "giving_wealth", "building", "taking_a_bride", "naming_a_child", "teaching", "consecration", "spectacles", "roofing",
                    "raising_banners", "carrying_out_a_corpse", "planting_fields", "opening_storehouses", "works_for_the_dead_and_the_living",
                ),
            )
            EarthLordCourse.GZA_BDUN -> r(
                good = listOf("black_rites"),
                avoid = listOf("white_work", "carrying_out_a_corpse", "funeral_rites", "building", "taking_a_bride", "taking_a_child_out"),
            )
            EarthLordCourse.NGAM_SHING -> r(
                good = listOf("honouring_a_spiritual_friend", "enthronement", "teaching", "inviting_a_teacher", "honouring_and_service"),
                avoid = listOf("taking_a_bride"),
            )
            EarthLordCourse.BAR_KHYI -> r(
                avoid = listOf(
                    "taking_a_bride", "cremation", "roofing", "consecration", "building", "spectacles", "feasts", "raising_banners", "seeking_ones_aims",
                ),
            )
            EarthLordCourse.KA_KHYUNG -> r(good = listOf("fierce_rites"), avoid = listOf("everything"))
            EarthLordCourse.DRA_CHEN -> r(avoid = listOf("feasts", "taking_a_bride", "carrying_out_a_corpse", "war", "works_for_the_dead_and_the_living"))
            EarthLordCourse.SDE_BRGYAD -> struck(
                listOf("hurling_zor", "throwing_mdos_and_torma", "suppressing_and_gtad", "sending_hail", "war_and_raids", "attacking", "fierce_rites"),
            )
            EarthLordCourse.SA_BDAG_BZLOG -> r(
                avoid = listOf("leading_an_army", "suppressing_and_gtad", "sending_hail", "bringing_rain", "breaking_ground", "naga_tormas_and_offerings"),
            )
            EarthLordCourse.SPUG_STON -> when (day.variant) {
                "grub" -> r(good = listOf("remedies_for_the_earth_lords"), arg = "$key.grub")
                "yal" -> r(avoid = listOf("remedies_for_the_earth_lords"), arg = "$key.yal")
                else -> r(avoid = listOf("sending_out_wealth", "sending_out_livestock"), arg = "$key.nor")
            }
            EarthLordCourse.GNYAN -> when (day.event) {
                CourseEvent.MOVES -> r(good = listOf("offerings_to_the_gnyan"), avoid = listOf("everything"), arg = "$key.MOVES")
                else -> r(arg = "$key.${day.event.name}")
            }
            EarthLordCourse.ZHAG_NAG -> r(
                good = listOf("fierce_rites"),
                avoid = listOf(
                    "seeking_a_grave_site", "building", "feasts", "consecration", "enthronement", "teaching_dharma", "a_new_land",
                    "taking_a_bride", "everything",
                ),
            )
            EarthLordCourse.KLU -> struck(listOf("naga_tormas_and_offerings", "bringing_rain", "suppressing_and_gtad"))
            EarthLordCourse.CLASS_TIMES -> r(arg = "$key.${day.variant!!.replace(' ', '_')}")
            EarthLordCourse.GNAM_SGO -> r(
                avoid = when (day.variant) {
                    "mgron po" -> listOf("seeking_ones_aims", "receiving_guests")
                    "tshong" -> listOf("trade")
                    "bu chung" -> listOf("a_small_childs_birth_feast_and_first_outing")
                    "dmag" -> listOf("leading_an_army")
                    "gnyen" -> listOf("marriage_alliances", "feasts")
                    "mkhar" -> listOf("building_forts")
                    "bag ma" -> listOf("taking_a_bride")
                    "dur" -> listOf("burial")
                    "shid" -> listOf("funeral_rites")
                    else -> listOf("everything")
                },
                arg = "$key.${day.variant!!.replace(' ', '_')}",
            ).let { it.copy(alsoRows = listOfNotNull(it.arg)) }
        }
        return base.copy(falls = listOfNotNull(EarthLordCourses.fall(day)))
    }

    /**
     * Jupiter's nectar periods ([zanshin.core.tibetan.nectarHours]): what the
     * print's activity boxes name them good for (boxes 17, 19, 26, 34, 49, 55,
     * 60; docs/sources/kp-activities.md); the rule is [nectarPeriods]' line.
     */
    val NECTAR_PERIODS = Reading(
        goodKeys = listOf("auspicious_work", "reconciliation", "raising_banners", "preparing_medicine", "consecration", "bringing_rain", "council"),
        source = Sources.KUN_PHAN_ME_LONG_NECTAR, also = listOf(Sources.KUN_PHAN_ME_LONG),
        key = "reading.NectarPeriods",
    )

    /** The nectar periods on a [weekday], their *How it falls* line the rule and the weekday's clock hours (nectar-periods.md). */
    fun nectarPeriods(weekday: Weekday): Reading = NECTAR_PERIODS.copy(
        falls = listOf(HourFall("nectar", listOf(weekday, nectarHours(weekday).map { "%02d:00–%02d:00".format((5 + it) % 24, (6 + it) % 24) }))),
    )

    /**
     * The seasonal signs of WB's ch. 16 ([zanshin.core.tibetan.MonthEntries.SeasonSign]): the Ṛṣi's seven days,
     * when the waters gain their eight qualities, with no works; the pig's, when the rain turns to poison, with
     * what is shunned in them (vol. 1, p. 187, «བཞོན་མར་ཕྱིར་གཏོང་ཆུ་ལས་དང་། །སྨན་དཔྱད་འཛེམ་པ»). Shown, not weighed.
     */
    val SEASON_SIGN: Map<MonthEntries.SeasonSign, Reading> = mapOf(
        MonthEntries.SeasonSign.RISHI to Reading(source = Sources.WHITE_BERYL_SEASON_SIGNS, key = "reading.SeasonSign.RISHI"),
        MonthEntries.SeasonSign.PIG to Reading(
            avoidKeys = listOf("sending_out_milk_and_butter", "work_with_water", "medical_treatment"),
            source = Sources.WHITE_BERYL_SEASON_SIGNS, key = "reading.SeasonSign.PIG",
        ),
    )

    /** The comet WB's count marks for a month ([zanshin.core.tibetan.MonthEntries.cometMonth]): a portent, no works. */
    val COMET = Reading(source = Sources.WHITE_BERYL_SEASON_SIGNS, also = listOf(Sources.KUN_DUS_COMET), key = "reading.Comet")

    /**
     * The date's sme ba ([zanshin.core.tibetan.TibetanDay.smeBa]): how the almanac counts it (WB vol. 1, p. 178),
     * and what the activity lists name each of the nine good or bad for (the *kun phan me long*'s boxes,
     * docs/sources/kp-activities.md). Weighed with the trigram and the link, below the seven factors (SPEC §5.12).
     */
    val DATE_SME_BA: Map<Int, Reading> = (1..9).associateWith { n ->
        // The White Beryl's own lists for the sme ba on the date first (ch. 33, ROADMAP O13), then the boxes'.
        val (good, avoid) = verseFirst(DateSignVerses.SME_BA.getValue(n), Electional.good { n in it.smeBa }, Electional.bad { n in it.smeBa })
        Reading(
            goodKeys = good, avoidKeys = avoid,
            source = Sources.KUN_PHAN_ME_LONG, also = listOf(Sources.WHITE_BERYL_LETTERS, Sources.WHITE_BERYL_DATE_SIGNS), key = "reading.DateSmeBa.$n",
        )
    }

    /**
     * The day's link of the twelve ([zanshin.core.tibetan.DayLetters.link], WB vol. 1, pp. 19, 150–153, 177): the
     * White Beryl's days of the twelve links first ([LinkVerses]), then the activity lists without the works the
     * White Beryl names the other way, since it counts above them (SPEC §5.10, as for the day animal). Weighed as
     * [DATE_SME_BA] is.
     */
    val TWELVE_LINK: Map<Link, Reading> = Link.entries.associateWith { l ->
        val (goodKeys, avoidKeys) = verseFirst(LinkVerses.LISTS.getValue(l), Electional.good { l in it.links }, Electional.bad { l in it.links })
        Reading(
            goodKeys = goodKeys, avoidKeys = avoidKeys,
            source = Sources.WHITE_BERYL_LINKS, also = listOf(Sources.WHITE_BERYL_LETTERS, Sources.KUN_PHAN_ME_LONG),
            key = "reading.TwelveLinks.${l.name}",
        )
    }

    /**
     * The fangs of the hundred feet on a person's birth mansion ([HundredFeet.of], WB vol. 1, pp. 97–98): the day's
     * result; the family's line (`about.HundredFeet`) names the malefics and benefics, the wheel is the family's *How it
     * falls* row, and what a malefic brings on each of the six holders their details (`Holder.<NAME>.struck`).
     * Shown, not weighed.
     */
    val HUNDRED_FEET: Map<HundredFeet.Result, Reading> = HundredFeet.Result.entries.associateWith {
        Reading(
            source = Sources.WHITE_BERYL_LETTERS, key = "reading.HundredFeet.${it.name}",
            alsoRows = listOf("reading.HundredFeet"),
        )
    }

    /**
     * The spear and the great spear ([HundredFeet.spear], WB vol. 1, pp. 98–99): every work avoided, a bride above
     * all, and what each body's spear brings her: a benefic's (Mercury, Jupiter, Venus) under `reading.Spear.<BODY>`,
     * a malefic's under `reading.GreatSpear.<BODY>`, read into the note's {0} by [spear].
     */
    val SPEAR: Map<DayLetters.Body, Reading> = spears("reading.Spear", benefics = true)
    val GREAT_SPEAR: Map<DayLetters.Body, Reading> = spears("reading.GreatSpear", benefics = false)

    private fun spears(key: String, benefics: Boolean): Map<DayLetters.Body, Reading> =
        DayLetters.Body.entries.filter { it != DayLetters.Body.MOON && (it in HundredFeet.MALEFICS) != benefics }.associateWith {
            Reading(
                avoidKeys = listOf("every_work", "giving_and_taking_a_bride"), source = Sources.WHITE_BERYL_LETTERS,
                key = key, arg = "$key.${it.name}", alsoRows = listOf(key),
            )
        }

    /** The day's spear or great spear, its note taking the line of each body whose face-on it is, in turn. */
    fun spear(sp: HundredFeet.Spear): Reading {
        val readings = sp.bodies.map { (if (sp.great) GREAT_SPEAR else SPEAR).getValue(it) }
        return readings.first().copy(moreArgs = readings.drop(1).map { it.arg!! })
    }
    val LUNAR_ECLIPSE = Reading(source = Sources.WHITE_BERYL_ECLIPSES, key = "reading.Eclipse.MOON")
    val SOLAR_ECLIPSE = Reading(source = Sources.WHITE_BERYL_ECLIPSES, key = "reading.Eclipse.SUN")

    /**
     * The earth lords of the hour (WB vol. 2, p. 235): *g.yu mdzod sngon mo*, the god of the hours, and
     * the earth lords *khang brtsegs* and *mtsho sngon*, each on the place of the hour that it is, as the
     * day's earth lord on its day's («དུས་ཚོད་གང་ཡིན་སྟེང་ན་གནས», «དུས་ཚོད་རང་རང་ཐོག་ན་གནས»); what WB names bad
     * there. The hour's *bla mkhyen* and *sa rgyal* have readings of their own below. Each hour's *How it
     * falls* names its place.
     */
    val HOUR_EARTH_LORDS: Map<Animal, Reading> = Animal.entries.associateWith {
        Reading(
            avoidKeys = listOf("giving_and_taking_a_bride", "funeral_rites", "building_a_hearth", "burial", "building_forts", "moving_house"),
            source = Sources.WHITE_BERYL_HOUR_EARTH_LORDS, also = listOf(Sources.SNANG_BRGYAD, Sources.GDUGS_DKAR, Sources.TOG_GZUNGS, Sources.GZUNGS_BSDUS),
            key = "reading.HourEarthLords", falls = listOf(HourFall("own", listOf(it, AnimalPlace(it)))),
        )
    }

    /**
     * The hour's *bla mkhyen* ([zanshin.core.tibetan.EarthLordCourses.hourBlaMkhyen], WB vol. 2, p. 235): on the
     * *klung rta* of the hour's triad, its avoidances the year's (p. 180), as [BLA_MKHYEN] gives them; its remedy
     * the day's, whose five texts stand once, in [BLA_MKHYEN]'s row.
     */
    val HOUR_BLA_MKHYEN: Map<Animal, Reading> = Animal.entries.associateWith {
        val on = EarthLordCourses.hourBlaMkhyen(it)
        Reading(
            avoidKeys = BLA_MKHYEN.getValue(Direction.NORTH).avoidKeys,
            source = Sources.WHITE_BERYL_HOUR_EARTH_LORDS,
            also = listOf(Sources.WHITE_BERYL_KLUNG_RTA, Sources.WHITE_BERYL_BLA_MKHYEN) + BLA_MKHYEN.getValue(Direction.NORTH).also.take(5),
            key = "reading.HourBlaMkhyen", falls = listOf(HourFall("place", listOf(it, on, AnimalPlace(on)))),
        )
    }

    /**
     * The hour's *sa rgyal* ([zanshin.core.tibetan.EarthLordCourses.hourSaRgyal], WB vol. 2, p. 236): on the
     * four-slayer in front of the hour; spectacles, corpse rites and building a fort avoided.
     */
    val HOUR_SA_RGYAL: Map<Animal, Reading> = Animal.entries.associateWith {
        val on = EarthLordCourses.hourSaRgyal(it)
        Reading(
            avoidKeys = listOf("spectacles", "funeral_rites", "building_forts"),
            source = Sources.WHITE_BERYL_HOUR_EARTH_LORDS, also = listOf(Sources.WHITE_BERYL_KLUNG_RTA),
            key = "reading.HourSaRgyal", falls = listOf(HourFall("place", listOf(it, on, AnimalPlace(on)))),
        )
    }

    /**
     * The hidden earth lord of each hour's animal, on its place (WB vol. 2, pp. 221 and 236); the lord's name fills
     * the summary, and the family's note holds the remedy all twelve share.
     */
    val HOUR_HIDDEN: Map<Animal, Reading> = Animal.entries.associateWith {
        Reading(
            avoidKeys = listOf("carrying_out_the_dead"),
            source = Sources.WHITE_BERYL_HIDDEN_LORDS,
            key = "reading.HourHidden", arg = "reading.HourHidden.${it.name}", alsoRows = listOf("reading.HourHidden"),
            falls = listOf(HourFall("own", listOf(it, AnimalPlace(it)))),
        )
    }

    /**
     * The black sky dog of the hour (WB vol. 2, pp. 197 and 236): its head on the hour's place and its tail on the
     * seventh, with what those two forbid; the other ten parts' works are in earth-lord-courses.md.
     */
    val HOUR_GNAM_KHYI: Map<Animal, Reading> = Animal.entries.associateWith {
        val tail = Animal.entries[(it.ordinal + 6) % 12]
        Reading(
            avoidKeys = listOf("building_forts", "funeral_rites", "taking_a_bride", "war", "building_temples_and_stupas"),
            source = Sources.WHITE_BERYL_GNAM_KHYI, also = listOf(Sources.GDUGS_DKAR),
            key = "reading.HourGnamKhyi", falls = listOf(HourFall("dog", listOf(it, AnimalPlace(it), tail, AnimalPlace(tail)))),
        )
    }

    /**
     * The black hours ([zanshin.core.tibetan.EarthLordCourses.blackHour], WB vol. 2, p. 236): the
     * important works bad, fierce work meeting the hour strikes home.
     */
    val BLACK_HOUR = Reading(
        goodKeys = listOf("fierce_rites"),
        avoidKeys = listOf(
            "seeking_a_grave_site", "building_forts", "feasts", "consecration", "enthronement", "teaching_dharma", "taking_a_new_land",
            "taking_a_bride", "important_works",
        ),
        source = Sources.WHITE_BERYL_HOUR_EARTH_LORDS, key = "reading.BlackHour",
    )

    /** The black hours of a day whose date's animal is [dateAnimal], its two black hours the *How it falls* line. */
    fun blackHour(dateAnimal: Animal): Reading = BLACK_HOUR.copy(
        falls = listOf(HourFall("black", listOf(dateAnimal, Animal.entries.filter { EarthLordCourses.blackHour(dateAnimal, it) }))),
    )

    /**
     * What each of the twelve hours of the Chinese reckoning is good for ([zanshin.core.tibetan.ChineseHours],
     * WB vol. 2, p. 359), from the hare hour at daybreak; the hour's own words fill the summary.
     */
    val HOUR_WORKS: Map<Animal, Reading> = mapOf(
        Animal.RABBIT to listOf("guarding_curd_and_beer", "binding_the_gongpo"),
        Animal.DRAGON to listOf("raising_fortune_and_prosperity"),
        Animal.SNAKE to listOf("mantras_taming_the_earth_lords"),
        Animal.HORSE to listOf("fierce_averting_recitation"),
        Animal.SHEEP to listOf("taming_madness_and_fainting"),
        Animal.MONKEY to listOf("expelling_adversity"),
        Animal.BIRD to listOf("fulfilling_the_protectors"),
        Animal.DOG to listOf("binding_the_serak"),
        Animal.PIG to listOf("taming_the_gremo"),
        Animal.MOUSE to listOf("mantras_summoning_fortune_and_prosperity"),
        Animal.OX to listOf("fierce_mantras"),
        Animal.TIGER to listOf("mantras_slaying_enemies"),
    ).mapValues { (animal, good) ->
        Reading(goodKeys = good, source = Sources.WHITE_BERYL_HOURS, key = "reading.HourWorks.${animal.name}")
    }

    /**
     * The four rough times ([zanshin.core.tibetan.ChineseHours.RoughTime], WB vol. 2, p. 359): only
     * averting, killing and fierce work goes well in them, nothing else.
     */
    val ROUGH_TIME = Reading(
        goodKeys = listOf("averting_killing_and_fierce_work"),
        avoidKeys = listOf("everything"),
        source = Sources.WHITE_BERYL_HOURS, also = listOf(Sources.KING_KANG),
        key = "reading.RoughTime",
    )

    /** The rough time [kind], its *How it falls* line the four and this one at the clock time [at]. */
    fun roughTime(kind: ChineseHours.RoughTime, at: String): Reading = ROUGH_TIME.copy(falls = listOf(HourFall("rough", listOf(kind, at))))

    /** The hour of one's own year ([zanshin.core.tibetan.ChineseHours.ownYearHour], WB vol. 2, p. 359). */
    val OWN_YEAR_HOUR = Reading(
        avoidKeys = listOf("fierce_and_harsh_work", "gatherings", "confrontations", "great_displays"),
        source = Sources.WHITE_BERYL_HOURS, key = "reading.OwnYearHour",
    )

    /** The hour of the own year of one born in a year of [birthAnimal], its *How it falls* line the hour. */
    fun ownYearHour(birthAnimal: Animal): Reading = OWN_YEAR_HOUR.copy(falls = listOf(HourFall("ownYear", listOf(birthAnimal))))

    /**
     * The *kun phan me long*'s rule 2 from WB vol. 2, p. 376, «ཉི་མ་དུས་ཚོད་མི་འདྲ་ན། །དུས་ཚོད་མཚོན་ཆ་རྣོ་བས་གཙོ»:
     * where the day's animal sign and the hour differ, the hour leads ([DaySummary.overruledInHour]). No lists:
     * the hours sheet names the works the hour turns.
     */
    val HOUR_OVER_DAY = Reading(source = Sources.WHITE_BERYL_HOURS, also = listOf(Sources.KUN_PHAN_ME_LONG), key = "reading.HourOverDay")

    /**
     * Rāhu's general course (the White Beryl, vol. 2, pp. 236–237, with the
     * rule for fierce work p. 238; the *kun phan me long*'s chart agrees
     * date by date; docs/sources/rahu.md), on the fourteen dates the detailed
     * course ([RAHU]) does not name: when and where Rāhu moves. No lists:
     * the course names no activities.
     */
    val RAHU_GENERAL: Map<Int, Reading> = (1..30).filter { it !in RAHU }.associateWith {
        Reading(
            source = Sources.WHITE_BERYL_RAHU, also = listOf(Sources.KUN_PHAN_ME_LONG_RAHU),
            key = "reading.RahuGeneral.$it", alsoRows = listOf("reading.Rahu"),
        )
    }

    /**
     * The special days of weekday and mansion (vol. 2, pp. 335–337, with the
     * table p. 341; docs/sources/combinations.md), with what each names good
     * and to avoid. In the weighing they speak as one, below the weekday and
     * the mansion, whose own results "are the main thing" (p. 337; SPEC §5.12),
     * which the family's line (`about.CombinationDay`) says.
     */
    val COMBINATION_DAY: Map<CombinationDay, Reading> = keyed(
        CombinationDay.GRUB_SBYOR to wbDay(good = listOf("everything")),
        CombinationDay.ZUNG_SBYOR to wbDay(good = listOf("pacifying_rites", "increasing_rites", "power_rites"), avoid = listOf("fierce_rites")),
        CombinationDay.BDUD_RGYAL to wbDay(good = listOf("fierce_rites", "subduing_enemies", "attacking_enemies")),
        CombinationDay.GRUB_NYI to wbDay(good = listOf("virtuous_work"), avoid = listOf("black_rites")),
        CombinationDay.BKRA_SHIS_NYI to wbDay(good = listOf("empowerment", "consecration", "worship_of_deities", "virtuous_work")),
        CombinationDay.PHEL_NYI to wbDay(good = listOf("virtuous_work", "learning_writing_and_astrology", "work_with_water", "digging_wells", "field_work", "sowing")),
        CombinationDay.CHUB_NYI to wbDay(good = listOf("virtuous_work")),
        CombinationDay.MTHUN_NYI to wbDay(good = listOf("reconciliation", "matchmaking", "helping_others")),
        CombinationDay.SBYOR_NYI to wbDay(good = listOf("worship_of_deities", "matchmaking", "spectacles", "virtuous_work", "increasing_rites"), avoid = listOf("black_rites")),
        CombinationDay.BDUD_NYI to wbDay(good = listOf("directing_magic"), avoid = listOf("marriage", "funerals", "setting_out")),
        CombinationDay.CHI_SBYOR to wbDay(avoid = listOf("building", "consecration", "long_life_and_prosperity_rites", "marriage", "setting_out")),
        CombinationDay.MI_PHROD_NYI to wbDay(good = listOf("subduing_enemies"), avoid = listOf("marriage", "funerals", "medical_treatment", "reconciliation")),
        CombinationDay.MI_MTHUN_NYI to wbDay(avoid = listOf("marriage", "funerals", "virtuous_work")),
        CombinationDay.JIG_NYI to wbDay(avoid = listOf("marriage", "funerals", "setting_out")),
        CombinationDay.GTAN_SPANG to wbDay(avoid = listOf("everything", "bloodletting_and_moxibustion")),
    )

    private fun wbDay(good: List<String> = emptyList(), avoid: List<String> = emptyList()) =
        Reading(goodKeys = good, avoidKeys = avoid, source = Sources.WHITE_BERYL_COMBINATION_DAYS)

    /**
     * The same kinds of special day reckoned by the *Rdo rje gtsug lag*,
     * which WB quotes after its own (p. 337, with the table p. 342;
     * docs/sources/combinations.md): each summary gives WB's own reading of
     * the kind, whose lists and rows it keeps, then what that text says of the
     * day where it says something; the family's line (`about.GtsugLagDay`) says
     * that it is that text's reckoning.
     */
    private val GTSUG_LAG_OWN = setOf(CombinationDay.GRUB_NYI, CombinationDay.MI_PHROD_NYI)

    val GTSUG_LAG_DAY: Map<CombinationDay, Reading> =
        listOf(CombinationDay.GRUB_NYI, CombinationDay.BDUD_NYI, CombinationDay.MI_PHROD_NYI, CombinationDay.MI_MTHUN_NYI, CombinationDay.JIG_NYI)
            .associateWith { c ->
                val own = COMBINATION_DAY.getValue(c)
                Reading(
                    goodKeys = own.goodKeys + listOfNotNull("dharma_practice".takeIf { c == CombinationDay.GRUB_NYI }),
                    avoidKeys = own.avoidKeys, source = Sources.WHITE_BERYL_GTSUG_LAG_DAYS,
                    key = "reading.CombinationDay.${c.name}", aboutOf = "GtsugLagDay",
                    then = listOfNotNull("reading.GtsugLagDay.${c.name}".takeIf { c in GTSUG_LAG_OWN }),
                )
            }

    /**
     * The burning date (*bsreg tshes*, [zanshin.core.tibetan.BurningDate]): its reading after the
     * karaṇas (vol. 2, p. 351), where bloodletting, moxibustion and virtuous work fail, cremation is
     * bad and fierce work favoured; chapter 34 names it among the times to avoid for bloodletting and
     * moxa, funerals, supports and temples, and life and wealth (pp. 404, 414, 426;
     * docs/sources/burning-dates.md). It stands with the special days, as in WB's almanac (vol. 1,
     * p. 177; SPEC §5.12).
     */
    val BURNING_DATE = Reading(
        goodKeys = listOf("fierce_rites"),
        avoidKeys = listOf("bloodletting_and_moxibustion", "virtuous_work", "cremation", "funerals", "setting_up_supports", "health_and_wealth"),
        source = Sources.WHITE_BERYL_BURNING_DATES,
        key = "reading.BurningDate",
    )

    /**
     * The weekday's rising date ([zanshin.core.tibetan.MonthEntries.risingDate]; WB vol. 2, p. 313): no ground of
     * illness, peaceful and fierce works alike good; shown beside the weekday and not weighed.
     */
    val RISING_DATE = Reading(source = Sources.WHITE_BERYL_RISING_DATES, key = "reading.RisingDate")

    /** The rising date of [weekday] on a date of [animal], its *How it falls* row naming the pair: "Saturn on a dog date". */
    fun risingDate(weekday: Weekday, animal: Animal): Reading =
        RISING_DATE.copy(arg = Catalog.format("RisingDate.pair", Catalog.text("Weekday.${weekday.name}.planet"), Catalog.text("Animal.${animal.name}.of")))

    /** The burning date of [weekday] with [date], its *How it falls* row naming the pair: "Sunday and the 12th". */
    fun burningDate(weekday: Weekday, date: Int): Reading =
        BURNING_DATE.copy(arg = Catalog.format("BurningDate.pair", Catalog.text(glossKey(weekday, "inText")), dateOrdinal(date)))

    /**
     * The great black day ([zanshin.core.tibetan.GreatBlackDay]) by season-month, 0 early spring … 11 late winter:
     * what happens on its date, then WB's results for all twelve (vol. 2, p. 226; docs/sources/great-black-day.md):
     * works for the dead and the living bad, above all sending out wealth, empowerment and consecration, a bride,
     * building, burial and trade; no virtuous work; harmful means go along with it. An earth lord of chapter 31,
     * shown with the *bla mkhyen* and not weighed: the texts that weigh the day do not place the earth lords.
     */
    val GREAT_BLACK_DAY: Map<Int, Reading> = (0..11).associateWith {
        Reading(
            goodKeys = listOf("black_rites"),
            avoidKeys = listOf(
                "works_for_the_dead_and_the_living", "sending_out_wealth", "empowerment", "consecration", "taking_a_bride",
                "building", "building_graves", "trade", "virtuous_work",
            ),
            source = Sources.WHITE_BERYL_GREAT_BLACK_DAY,
            key = "reading.GreatBlackDay", arg = "reading.GreatBlackDay.$it", alsoRows = listOf("reading.GreatBlackDay"),
            falls = listOf(CourseFall(it, GreatBlackDay.DATES[it], GreatBlackDay.DATES.subList(it / 3 * 3, it / 3 * 3 + 3))),
        )
    }

    /**
     * The 28 named combinations of weekday and mansion, the great combination
     * ('phrod chen): the White Beryl's short reading of each with the gist of
     * its verse (vol. 2, pp. 331–333; docs/sources/combinations.md). No lists:
     * the verses name fortunes, not activities.
     */
    val GREAT_COMBINATION: Map<GreatCombination, Reading> =
        keyed(*GreatCombination.entries.map { it to Reading(source = Sources.WHITE_BERYL_COMBINATIONS) }.toTypedArray())


    /**
     * The practice days of the month (SPEC §5.8): who comes or roams on each and the multiplier, after Karma chags
     * med's verse; the six days themselves after the Larung note; the practices after the Nyingma authors the pool
     * read (docs/sources/festivals.md and the practice-days claims).
     */
    val SPECIAL_DAY: Map<SpecialDay, Reading> = run {
        val vow = listOf(Sources.SIX_TIMES_NOTE, Sources.LOCHEN_ONE_DAY_VOW, Sources.FREEING_LIVES_DAYS)
        val tenth = listOf(Sources.SIX_TIMES_NOTE, Sources.LOTSAWA_TENTH, Sources.PATRUL_TENTHS, Sources.SHECHEN_GYALTSAB_ROUND)
        keyed(
            SpecialDay.EIGHTH to Reading(source = Sources.RI_CHOS_DAYS, also = vow),
            SpecialDay.NINTH to Reading(source = Sources.RI_CHOS_DAYS),
            SpecialDay.TENTH to Reading(source = Sources.RI_CHOS_DAYS, also = tenth),
            SpecialDay.FULL_MOON to Reading(source = Sources.RI_CHOS_DAYS, also = vow + Sources.RABTEN),
            SpecialDay.TWENTY_FOURTH to Reading(source = Sources.RI_CHOS_DAYS),
            SpecialDay.TWENTY_FIFTH to Reading(source = Sources.RI_CHOS_DAYS, also = tenth),
            SpecialDay.TWENTY_NINTH to Reading(source = Sources.RI_CHOS_DAYS, also = listOf(Sources.SIX_TIMES_NOTE, Sources.SHECHEN_GYALTSAB_ROUND)),
            SpecialDay.NEW_MOON to Reading(source = Sources.RI_CHOS_DAYS, also = vow + Sources.RABTEN),
        )
    }

    /** The great occasions the almanac writes at the head of the month (WB vol. 1, p. 176): the festivals' note. */
    private val FESTIVAL_HEADING = listOf(Sources.WHITE_BERYL_MONTH_HEADING)

    val TIBETAN_FESTIVAL: Map<TibetanFestival, Reading> = keyed(
        TibetanFestival.LOSAR to Reading(source = Sources.RABTEN, also = FESTIVAL_HEADING),
        TibetanFestival.CHOTRUL_DUCHEN to Reading(source = Sources.RABTEN, also = FESTIVAL_HEADING),
        TibetanFestival.BIRTH to Reading(source = Sources.HENNING_ARCHIVE, also = FESTIVAL_HEADING),
        TibetanFestival.SAGA_DAWA_DUCHEN to Reading(source = Sources.RABTEN, also = FESTIVAL_HEADING),
        TibetanFestival.ZAMLING_CHISANG to Reading(source = Sources.RABTEN, also = FESTIVAL_HEADING),
        TibetanFestival.CHOKHOR_DUCHEN to Reading(source = Sources.RABTEN, also = FESTIVAL_HEADING),
        TibetanFestival.ENTRY_INTO_WOMB to Reading(source = Sources.HENNING_ARCHIVE, also = FESTIVAL_HEADING),
        TibetanFestival.LHABAB_DUCHEN to Reading(source = Sources.RABTEN, also = FESTIVAL_HEADING),
        TibetanFestival.PROTECTORS to Reading(source = Sources.RABTEN, also = FESTIVAL_HEADING),
    ).underNote() + keyed(
        // The Nyingma days of RD410 (school-days.md): not the almanac's great occasions, so not under their note.
        TibetanFestival.MIPHAM to Reading(source = Sources.MIPHAM_LIFE, also = listOf(Sources.RIGPA_CALENDAR)),
        TibetanFestival.GURU_BIRTH to Reading(source = Sources.MINDROLING_RULES, also = listOf(Sources.SHECHEN_GYALTSAB_TENTH)),
        TibetanFestival.JIGME_LINGPA to Reading(source = Sources.RIGPA_CALENDAR),
        TibetanFestival.DUDJOM to Reading(source = Sources.DUDJOM_LIFE, also = listOf(Sources.RIGPA_CALENDAR)),
        TibetanFestival.LONGCHENPA to Reading(source = Sources.REBGONG_NYINGMA, also = listOf(Sources.RIGPA_CALENDAR)),
    )

    /** Kyūreki festivals, and those kept by the Gregorian date, by their kanji as in [zanshin.core.kyureki.Festival]. */
    val JAPANESE_FESTIVAL: Map<String, Reading> = mapOf(
        "旧正月" to Reading(source = Sources.NAOJ_SEKKU),
        "人日の節句" to Reading(source = Sources.NAOJ_SEKKU),
        "上巳の節句" to Reading(source = Sources.NAOJ_SEKKU),
        "端午の節句" to Reading(source = Sources.NAOJ_SEKKU),
        "七夕" to Reading(source = Sources.NAOJ_SEKKU),
        "十五夜" to Reading(source = Sources.NAOJ_JUSANYA),
        "重陽の節句" to Reading(source = Sources.NAOJ_SEKKU),
        "十三夜" to Reading(source = Sources.NAOJ_JUSANYA),
        "お盆" to Reading(source = Sources.WP_OBON, license = License.CC_BY_SA),
        // The deities' yearly days (ROADMAP T6.5).
        "初夢" to Reading(source = Sources.KB_HATSUYUME, also = listOf(Sources.MORISADA_MANKO)),
        "初午" to Reading(source = Sources.KB_HATSUUMA, also = listOf(Sources.TOTO_SAIJIKI)),
        "初不動" to Reading(source = Sources.KB_HATSUFUDO, also = listOf(Sources.TOTO_SAIJIKI)),
        "五大力尊仁王会" to Reading(source = Sources.DAIGOJI_GODAIRIKI, also = listOf(Sources.KB_DAIGOJI)),
        "四万六千日" to Reading(source = Sources.KB_SHIMAN, also = listOf(Sources.TOTO_SAIJIKI_AUTUMN)),
        "地蔵盆" to Reading(source = Sources.KB_JIZOBON),
        "夏越の祓" to Reading(source = Sources.KB_OHARAE, also = listOf(Sources.TOTO_SAIJIKI)),
        "十夜" to Reading(source = Sources.KB_JUYA, also = listOf(Sources.TOTO_SAIJIKI_AUTUMN)),
        "甲子祭" to Reading(source = Sources.KB_KINOENE, also = listOf(Sources.HINAMI_KIJI)),
        "子祭" to Reading(source = Sources.HINAMI_KIJI_ELEVENTH, also = listOf(Sources.KAJITSU_TOSHINAMIGUSA, Sources.KB_NEMATSURI)),
    ).mapValues { (kanji, r) -> r.copy(key = "reading.Festival.$kanji") }

    /** The la, life-force and slayer weekdays of the birth animal: Rabten's luck, life and anti days, WB p. 330's three weekdays. */
    val PERSONAL_DAY: Map<PersonalDay, Reading> = keyed(
        PersonalDay.LUCK to Reading(source = Sources.RABTEN, also = listOf(Sources.WHITE_BERYL_PERSONAL_MANSIONS)),
        PersonalDay.LIFE to Reading(source = Sources.RABTEN, also = listOf(Sources.WHITE_BERYL_PERSONAL_MANSIONS)),
        PersonalDay.ANTI to Reading(source = Sources.RABTEN, also = listOf(Sources.WHITE_BERYL_PERSONAL_MANSIONS)),
    )

    /** One's personal mansions (the White Beryl, p. 330, with the Sakya manual's prose beside its table), under the family's note. */
    val PERSONAL_MANSION: Map<PersonalMansion, Reading> = keyed(
        *PersonalMansion.entries.map {
            // The slayer mansion is the death mansion, on which p. 338 calls anything bad.
            val also = if (it == PersonalMansion.GSHED) listOf(Sources.WHITE_BERYL_OWN_DAYS) else emptyList()
            it to Reading(source = Sources.WHITE_BERYL_PERSONAL_MANSIONS, also = also + Sources.NOR_BU_ME_LONG)
        }.toTypedArray(),
    ).underNote()

    /** The works WB p. 338 names good on one's birth weekday and own weekday, as p. 312 does on the own weekday alone. */
    private val OWN_WEEKDAY_WORKS = listOf(
        "arraying_for_battle", "contests_of_skill", "pleading_a_case", "trade", "trials_of_strength", "dice", "horse_racing", "archery", "stirring_up_strife",
    )

    /**
     * One's own weekdays and mansion by the birth date (WB vol. 2, pp. 337–338): the birth and own
     * weekday's works, the mother's and friend's anything (p. 330), the child's middling, the enemy's
     * every work avoided, the birth mansion's works.
     */
    val OWN_DAY: Map<OwnDay, Reading> = keyed(
        OwnDay.BIRTH_WEEKDAY to Reading(goodKeys = OWN_WEEKDAY_WORKS, source = Sources.WHITE_BERYL_OWN_DAYS),
        OwnDay.OWN_WEEKDAY to Reading(goodKeys = OWN_WEEKDAY_WORKS, source = Sources.WHITE_BERYL_OWN_DAYS, also = listOf(Sources.WHITE_BERYL_PERSONAL_MANSIONS)),
        OwnDay.MOTHER_WEEKDAY to Reading(goodKeys = listOf("anything"), source = Sources.WHITE_BERYL_OWN_DAYS, also = listOf(Sources.WHITE_BERYL_PERSONAL_MANSIONS)),
        OwnDay.FRIEND_WEEKDAY to Reading(goodKeys = listOf("anything"), source = Sources.WHITE_BERYL_OWN_DAYS, also = listOf(Sources.WHITE_BERYL_PERSONAL_MANSIONS)),
        OwnDay.CHILD_WEEKDAY to Reading(source = Sources.WHITE_BERYL_PERSONAL_MANSIONS, also = listOf(Sources.WHITE_BERYL_OWN_DAYS)),
        OwnDay.ENEMY_WEEKDAY to Reading(avoidKeys = listOf("every_work"), source = Sources.WHITE_BERYL_OWN_DAYS),
        OwnDay.BIRTH_MANSION to Reading(
            goodKeys = listOf(
                "offerings_to_deities", "serving_the_lama", "generosity", "virtuous_works", "putting_on_ornaments_and_clothes",
                "taking_a_new_house", "planting_trees", "the_works_of_a_house",
            ),
            source = Sources.WHITE_BERYL_OWN_DAYS,
            also = listOf(Sources.PHUG_PA_DBYANGS_CHAR),
        ),
    )

    /** Lucky for the birth, own, mother and friend weekdays and the birth mansion; unlucky for the enemy weekday; none for the child's, which is middling. */
    /**
     * The day's mansion as a quarter of the person's element, counted by the life force (WB vol. 2, p. 330, with
     * the tables pp. 345–346): the own quarter good for anything, the mother's and friend's good, the child's
     * middling; the enemy's has no reading of its own, unlike the enemy weekday (SPEC §10.10).
     */
    val ELEMENT_QUARTER: Map<ElementQuarter, Reading> =
        keyed(*ElementQuarter.entries.map { it to Reading(source = Sources.WHITE_BERYL_ELEMENT_MANSIONS) }.toTypedArray())

    fun elementQuarterTone(q: ElementQuarter): Tone = when (q) {
        ElementQuarter.OWN, ElementQuarter.MOTHER, ElementQuarter.FRIEND -> Tone.GOOD
        ElementQuarter.CHILD, ElementQuarter.ENEMY -> Tone.NEUTRAL
    }

    /** The grave mansions, reckoned for the dead and with no reading for the living's day, one text for both (docs/sources/personal-mansions.md). */
    val GRAVE_MANSION: Map<GraveMansion, Reading> =
        GraveMansion.entries.associateWith { Reading(key = "reading.GraveMansion", source = Sources.WHITE_BERYL_ELEMENT_MANSIONS) }

    /** The la's element, the mother of the life force's (WB vol. 1, p. 253). */
    val LA_ELEMENT = Reading(source = Sources.WHITE_BERYL_LA, key = "reading.LaElement")

    /** The la's course within any day, and treatment avoided where it stands (WB vol. 2, p. 304). */
    val LA_HOURS = Reading(source = Sources.WHITE_BERYL_LUNAR_DATES, key = "reading.LaHours")

    /** The year of age on the seven-red by its colour alone (WB vol. 1, pp. 403–404); by the natal mewa it is [yearMewa]'s. */
    val SEVEN_RED_YEAR = Reading(source = Sources.WHITE_BERYL_SEVEN_RED, key = "reading.SevenRedYear")

    /** The Root Tantra's humours: each one's season and hours, its people and its country, and its conduct (ch. 3 and 6). */
    val HUMOUR: Map<Humour, Reading> = keyed(*Humour.entries.map { it to Reading(source = Sources.FOUR_TANTRAS_ROOT) }.toTypedArray())

    /**
     * Each element's illness (ROADMAP H2a; WB vol. 1, ch. 25, pp. 435 and 438–439, read on the scan, health.md): its
     * humour, its outer field, the organ within, its door and the signs once it has entered, the ground its sick
     * avoid, and as an Illness row the signs when it takes hold at its own time.
     */
    val ELEMENT_ILLNESS: Map<Element, Reading> = Element.entries.associateWith {
        Reading(key = "reading.ElementIllness.${it.name}", source = Sources.WHITE_BERYL_ELEMENT_ILLNESS)
    }

    /** The Explanatory Tantra's six seasons, their food and conduct (ch. 14); the two halves of winter share theirs. */
    val MEDICAL_SEASON: Map<MedicalSeason, Reading> = MedicalSeason.entries.associateWith {
        val winter = it == MedicalSeason.EARLY_WINTER || it == MedicalSeason.LATE_WINTER
        Reading(
            key = "reading.MedicalSeason.${it.name}", source = Sources.FOUR_TANTRAS_SEASONS,
            then = if (winter) listOf("reading.MedicalSeason.WINTER") else emptyList(),
        )
    }

    fun ownDayTone(d: OwnDay): Tone = when (d) {
        OwnDay.ENEMY_WEEKDAY -> Tone.BAD
        OwnDay.CHILD_WEEKDAY -> Tone.NEUTRAL
        else -> Tone.GOOD
    }

    /** Lucky for the bla, srog and dbang skar, which both texts call good for anything; unlucky for the other three, which they call bad. */
    fun personalMansionTone(m: PersonalMansion): Tone = when (m) {
        PersonalMansion.BLA, PersonalMansion.SROG, PersonalMansion.DBANG -> Tone.GOOD
        else -> Tone.BAD
    }

    /**
     * The pebble readings: one aspect of the birth year against the same aspect
     * of the lunar date, the month or the year. The ranking and the predictions
     * for the vitality pebbles follow the White Beryl's chapter on obstacle
     * years; the day and month contrasts its divination of health.
     */
    val PEBBLES: Map<Kinship, Reading> = Kinship.entries.associateWith {
        Reading(key = "reading.Kinship", arg = "reading.${glossKey(it)}", source = Sources.WHITE_BERYL_PEBBLES, also = listOf(Sources.BERZIN_ASTROLOGY_1))
    }

    /** A reading of the year of life (SPEC §5.9): [item] of the family [key], its rows and those of [alsoRows]. */
    private fun yearOfLife(key: String, item: String, alsoRows: List<String> = emptyList()) =
        Reading(key = "reading.$key.$item", source = Sources.WHITE_BERYL_YEAR_OF_LIFE, also = listOf(Sources.MOONBEAMS), alsoRows = alsoRows)

    /** The remedies of every nine-multiple, whatever its kind (WB vol. 1, p. 414): rows of their own, beside each one's. */
    private const val NINE_REMEDIES = "reading.NineMultiple"

    /**
     * Whose aspect matters most and how the black pebbles are met (ch. 20, p. 242; ch. 24, pp. 415–416): for a man
     * the vitality, for a child the body, for a woman the destiny; with no gender, all three.
     */
    fun yearCare(care: Care): Reading =
        Reading(key = "reading.YearCare.${care.name}", source = Sources.WHITE_BERYL_YEAR_CARE)

    /** The catalog's name of a pebble group: three, two or one white, two or one black, or one of each. */
    fun pebbleGroup(p: Pebbles): String = when (p) {
        Pebbles(3, 0) -> "W3"
        Pebbles(2, 0) -> "W2"
        Pebbles(1, 0) -> "W1"
        Pebbles(0, 2) -> "B2"
        Pebbles(0, 1) -> "B1"
        else -> "WB"
    }

    /** What the pebbles of [force] foretell (WB vol. 1, pp. 380–384). */
    fun yearPebble(force: Force, p: Pebbles): Reading = yearOfLife("YearPebble", "${force.name}.${pebbleGroup(p)}")

    /**
     * The predictive pebble of [force], white, black or speckled (pp. 384–385; a speckled one reads p. 381–384's one
     * white and one black, D16: that pebble's own text and remedy, after what makes it weaker); with [force] null, all
     * four white or all four black.
     */
    fun yearPredictive(force: Force?, colour: PebbleColour): Reading {
        val mixed = force?.takeIf { colour == PebbleColour.SPECKLED }?.let { "reading.YearPebble.${it.name}.WB" }
        return Reading(
            key = "reading.YearPredictive." + if (force == null) "ALL_${colour.name}" else if (mixed != null) colour.name else "${force.name}.${colour.name}",
            arg = mixed,
            alsoRows = listOfNotNull(mixed),
            source = Sources.WHITE_BERYL_PREDICTIVE,
            also = listOf(Sources.MOONBEAMS),
        )
    }

    /**
     * A stage of the energy; an aspect in one of the six bad stages also reads its decline (WB vol. 1, p. 409), whose
     * remedy rows come first, then the stage's own spirits and rite (ch. 25, pp. 440–442), as p. 409 sends them there.
     */
    fun yearSector(s: Sector, force: Force? = null): Reading =
        if (s.good || force == null) yearOfLife("YearSector", s.name)
        else Reading(
            key = "reading.YearDecline.${force.name}", arg = "reading.YearSector.${s.name}", alsoRows = listOf("reading.YearSector.${s.name}"),
            source = Sources.WHITE_BERYL_YEAR_STAGES, also = listOf(Sources.MOONBEAMS),
        )

    /** The progressed sign, with where its animal stands among the doors and the fives, if anywhere (p. 387). */
    fun logMen(place: LogMenPlace?): Reading = yearOfLife("LogMen", place?.name ?: "NONE")

    /**
     * A harsh year; the own year and the seventh are read by the relation of the year's element to the birth year's
     * (pp. 387–390). The own year, the seventh and the combined nine-multiple read under a note of their own, which
     * holds what each of their kind shares, and its rows; the tombs share their remedies (p. 415), and every
     * nine-multiple takes the nine-multiples' remedies (p. 414).
     */
    fun harsh(h: Harsh): Reading {
        val item = when {
            h.kinship != null -> "${h.year.name}.${h.kinship.name}"
            // The 6th and 7th combined nine-multiples read as the 1st and 2nd (p. 415).
            h.element != null -> "${h.year.name}.${h.element.name}.${(h.nth!! - 1) % 5 + 1}"
            else -> h.year.name
        }
        val entry = "reading.Harsh.$item"
        return when (h.year) {
            HarshYear.OWN_YEAR, HarshYear.SEVENTH, HarshYear.COMBINED_NINE -> Reading(
                key = "reading.Harsh.${h.year.name}", arg = entry,
                alsoRows = listOf(entry) + if (h.year == HarshYear.COMBINED_NINE) listOf(NINE_REMEDIES) else emptyList(),
                source = Sources.WHITE_BERYL_YEAR_OF_LIFE, also = listOf(Sources.MOONBEAMS),
            )
            HarshYear.NINE_TOMB, HarshYear.TRIGRAM_NINE, HarshYear.MEWA_NINE -> yearOfLife("Harsh", item, listOf(NINE_REMEDIES))
            HarshYear.TOMB_OWN_GREAT, HarshYear.TOMB_OWN_SMALL, HarshYear.TOMB_SLAYER_GREAT, HarshYear.TOMB_SLAYER_SMALL, HarshYear.TOMB_SIGN ->
                yearOfLife("Harsh", item, listOf("reading.Harsh.TOMB"))
            else -> yearOfLife("Harsh", item)
        }
    }

    /**
     * The year of age together (ROADMAP R4, D17): the four classes' verdicts gathered, read by the [colour] of the
     * aspect that matters most (WB vol. 1, ch. 24, p. 385); [remedies] the catalog keys whose Remedy rows join its own.
     */
    fun yearTogether(colour: PebbleColour, remedies: List<String>): Reading = Reading(
        key = "reading.YearTogether.${colour.name}", source = Sources.WHITE_BERYL_YEAR_TOGETHER, alsoRows = remedies, listsRites = true,
    )

    /** One reading of the household round (pp. 385–387). */
    fun householdRead(r: RoundRead): Reading = Reading(
        key = "reading.${r.family}.${r.key}",
        source = if (r.family == "MewaVessel") Sources.WHITE_BERYL_MEWA_VESSEL else Sources.WHITE_BERYL_HOUSEHOLD,
    )

    /** The household's pebbles taken together (p. 415), with the Remedy rows of the round's readings gathered. */
    fun householdTogether(blackTheMore: Boolean, remedies: List<String>): Reading = Reading(
        key = "reading.HouseholdTogether.${if (blackTheMore) "BLACK" else "WHITE"}", source = Sources.WHITE_BERYL_HOUSEHOLD, alsoRows = remedies, listsRites = true,
    )

    /** An obstacle of the year graded by Mipham's notes (vol. 2, pp. 492–494; D17). */
    fun yearGrade(g: GradedObstacle): Reading =
        Reading(key = "reading.YearGrade.${g.kind.name}.${g.grade.name}", source = Sources.WHITE_BERYL_YEAR_TOGETHER)

    /** A year of the nine-multiples, by gender and age (pp. 410–411), with the nine-multiples' remedies (p. 414). */
    fun nineMultiple(gender: Gender, age: Int): Reading = yearOfLife("NineMultiple", "${gender.name}.$age", listOf(NINE_REMEDIES))

    fun mewaObstacle(o: SmeBaObstacle): Reading = yearOfLife("MewaObstacle", o.name)

    fun yearTrigram(t: Trigram): Reading = yearOfLife("YearTrigram", t.name)

    /** What the natal trigram brings the one born on it (WB vol. 1, ch. 22, pp. 286–288). */
    fun natalTrigram(t: Trigram): Reading =
        Reading(key = "reading.NatalTrigram.${t.name}", source = Sources.WHITE_BERYL_BIRTH, also = listOf(Sources.MOONBEAMS))

    /**
     * What one born in a year of life force [vitality] on the natal trigram is (WB vol. 1, ch. 22, p. 294); a child of
     * a demon's reading is followed by the age at which its life force dies.
     */
    fun birthChild(c: BirthChild, vitality: Element): Reading = Reading(
        key = "reading.BirthChild.${c.name}",
        then = if (c == BirthChild.DEMON) listOf("reading.BirthChild.${c.name}.${vitality.name}") else emptyList(),
        source = Sources.WHITE_BERYL_BIRTH_CHILDREN,
        also = listOf(Sources.MOONBEAMS),
    )

    /** The kind of the birth year by its destiny against its life force (WB vol. 1, ch. 22, pp. 275–280). */
    fun powerYear(y: PowerYear): Reading =
        Reading(key = "reading.PowerYear.${y.name}", source = Sources.WHITE_BERYL_POWER_YEAR)

    /** Whose side of the family the kind [y] of a year of destiny [element] falls on (WB vol. 1, ch. 22, pp. 275–280). */
    fun powerYearOf(y: PowerYear, element: Element): Reading =
        Reading(key = "reading.PowerYearOf.${y.name}.${element.name}", source = Sources.WHITE_BERYL_POWER_YEAR)

    /** The nature of one born in a year of [animal], the twelve in brief (WB vol. 1, ch. 22, pp. 263–264). */
    fun yearNature(animal: Animal): Reading =
        Reading(key = "reading.YearNature.${animal.name}", source = Sources.WHITE_BERYL_SIXTY_YEARS)

    /** The reading of the birth year [birth] among the sixty (WB vol. 1, ch. 22, pp. 264–271). */
    fun sixtyYear(birth: Sign): Reading =
        Reading(key = "reading.SixtyYear.${birth.element.name}_${birth.animal.name}", source = Sources.WHITE_BERYL_SIXTY_YEARS)

    /** The body [body], the element of the birth year's body, in brief (WB vol. 1, ch. 22, p. 271). */
    fun bodyNature(body: Element): Reading =
        Reading(key = "reading.BodyNature.${body.name}", source = Sources.WHITE_BERYL_BODIES)

    /** The reading of the pair of years [birth] falls in among the thirty paired-year elements (WB vol. 1, ch. 22, pp. 271–275). */
    fun khaSrog(birth: Sign): Reading {
        val first = BirthReckoning.pairFirst(birth)
        return Reading(key = "reading.KhaSrog.${first.element.name}_${first.animal.name}", source = Sources.WHITE_BERYL_BODIES)
    }

    /**
     * The share [share] of one born on a trigram, or under a mewa, of element [against]: which of the five it makes
     * that share (WB vol. 1, ch. 22, pp. 294–295); a demon's reading is followed by what the demon's element brings, a
     * sentence or a row.
     */
    fun birthAspect(share: BirthShare, kind: BirthChild, against: Element): Reading {
        val key = "reading.BirthAspect.${share.name}.${kind.name}"
        val demon = if (kind == BirthChild.DEMON) listOf("$key.${against.name}") else emptyList()
        return Reading(key = key, then = demon, alsoRows = demon, source = Sources.WHITE_BERYL_BIRTH_SHARES)
    }

    /**
     * The birth together [w] (ROADMAP R4): the hundred's deciding pebbles weighed by force and number (WB vol. 1, ch. 22,
     * p. 349); [remedies] the catalog keys of the readings whose Remedy rows are gathered into its own.
     */
    fun birthTogether(w: BirthWhole, remedies: List<String>): Reading =
        Reading(key = "reading.BirthTogether.${w.name}", source = Sources.WHITE_BERYL_BIRTH_WHOLE, alsoRows = remedies, listsRites = true)

    /**
     * A set [set] of the hundred's deciding pebbles read whole (WB vol. 1, ch. 22, p. 338; the notes, vol. 2, p. 484); an
     * aspect rising or falling against its enemy is read alike for the three, and the life force's fall has a word of its own.
     */
    fun birthSet(set: BirthSet): Reading {
        val shared = listOf("RISES", "FALLS").firstOrNull { set.name.endsWith("_$it") }
        return Reading(
            key = "reading.BirthSet.${shared ?: set.name}",
            then = if (set == BirthSet.VITALITY_FALLS) listOf("reading.BirthSet.${set.name}") else emptyList(),
            source = Sources.WHITE_BERYL_BIRTH_WHOLE,
        )
    }

    /** The general verdict read from where the hundred lie on the board (WB vol. 1, ch. 22, p. 331). */
    fun birthBoard(): Reading = Reading(key = "reading.BirthBoard", source = Sources.WHITE_BERYL_BIRTH_WHOLE)

    /** The element [e] of the moment's hour (WB vol. 2, ch. 30, pp. 157–161). */
    fun momentElement(e: Element): Reading = Reading(key = "reading.MomentElement.${e.name}", source = Sources.WHITE_BERYL_MOMENT)

    /** The moment's mewa [n] as a spirit claiming its share, its harm and rite (WB vol. 2, ch. 30, pp. 164–165). */
    fun momentSpirit(n: Int): Reading = Reading(key = "reading.MomentSpirit.$n", source = Sources.WHITE_BERYL_MOMENT_LATER)

    /** Wealth, illness and the harming spirit by the moment's element [e], the hour's power (WB vol. 2, ch. 30, pp. 168–170; D24). */
    fun momentWealth(e: Element): Reading = Reading(key = "reading.MomentWealth.${e.name}", source = Sources.WHITE_BERYL_MOMENT_LATER)

    /**
     * The moment together (ROADMAP R5): the rites the moment's own readings lay, by the hour's element and the trigram
     * (WB vol. 2, ch. 30, pp. 156–161), gathered; [remedies] the catalog keys whose Remedy rows join its own.
     */
    fun momentTogether(remedies: List<String>): Reading = Reading(key = "reading.MomentTogether", source = Sources.WHITE_BERYL_MOMENT, alsoRows = remedies, listsRites = true)

    /** The moment's period of the day [p] (WB vol. 2, ch. 30, pp. 156–157). */
    fun momentPeriod(p: MomentPeriod): Reading = Reading(key = "reading.MomentPeriod.${p.name}", source = Sources.WHITE_BERYL_MOMENT)

    /** The moment's trigram [t] (WB vol. 2, ch. 30, p. 161). */
    fun momentTrigram(t: Trigram): Reading = Reading(key = "reading.MomentTrigram.${t.name}", source = Sources.WHITE_BERYL_MOMENT)

    /** The moment's mewa [n] (WB vol. 2, ch. 30, p. 162). */
    fun momentMewa(n: Int): Reading = Reading(key = "reading.MomentMewa.$n", source = Sources.WHITE_BERYL_MOMENT)

    /** The moment's mewa [n] as a place and a shape, with its foods (WB vol. 2, ch. 30, pp. 162–166; ROADMAP R2z). */
    fun momentMewaPlace(n: Int): Reading = Reading(key = "reading.MomentMewaPlace.$n", source = Sources.WHITE_BERYL_MOMENT_PLACES)

    /** The mewa [n] falling in the forefathers' place (WB vol. 2, ch. 30, pp. 163–164; the notes, p. 535). */
    fun momentForefathers(n: Int): Reading = Reading(key = "reading.MomentForefathers.$n", source = Sources.WHITE_BERYL_MOMENT_PLACES)

    /** The fate of the kin of square [square] in the three mewa joined (WB vol. 2, ch. 30, p. 165): whose square it is, then their fate. */
    fun momentSquare(square: MomentSquare, fate: SquareFate): Reading =
        Reading(key = "reading.MomentSquare.${square.number}", then = listOf("reading.MomentSquare.${square.number}.${fate.name}"), source = Sources.WHITE_BERYL_MOMENT_PLACES)

    /** The guardians a square's meeting shows (WB vol. 2, ch. 30, p. 165; the notes, p. 536). */
    fun momentGuard(guard: SquareGuard): Reading = Reading(key = "reading.MomentGuard.${guard.name}", source = Sources.WHITE_BERYL_MOMENT_PLACES)

    /**
     * The asker's house, field or grave fought by the moment (WB vol. 2, ch. 30, pp. 166–168; the notes, p. 536): by
     * what the moment's aspect is to the asker's, an element meeting itself by that element; null for a grave WB
     * gives no reading of.
     */
    fun askerPlace(m: AskerMeet): Reading? {
        val family = when (m.place) {
            AskerPlace.HOUSE -> "MomentHouse"
            AskerPlace.FIELD -> "MomentField"
            AskerPlace.GRAVE -> "MomentGrave"
        }
        val part = if (m.place == AskerPlace.GRAVE) MomentPlaces.graveKey(m) ?: return null
        else if (m.kinship == Kinship.IDENTITY) "SAME.${m.asker.name}" else m.kinship.name
        return Reading(key = "reading.$family.$part", source = Sources.WHITE_BERYL_MOMENT_PLACES)
    }

    /** Whether there is a field, by the asker's power's stage at the moment (WB vol. 2, ch. 30, p. 167). */
    fun momentFieldThere(there: Boolean): Reading =
        Reading(key = "reading.MomentFieldThere.${if (there) "YES" else "NO"}", source = Sources.WHITE_BERYL_MOMENT_PLACES)

    /** The grave's luck declining at the moment (WB vol. 2, ch. 30, p. 168). */
    fun momentGraveDecline(): Reading = Reading(key = "reading.MomentGraveDecline", source = Sources.WHITE_BERYL_MOMENT_PLACES)

    /** Kin and enemy at one's own place, by the moment's power's stage (WB vol. 2, ch. 30, p. 168; the notes, p. 536). */
    fun momentKin(good: Boolean): Reading =
        Reading(key = "reading.MomentKin.${if (good) "GOOD" else "BAD"}", source = Sources.WHITE_BERYL_MOMENT_PLACES)

    /** The nine eyes: who the mewa [n] falling in a place shows near it (WB vol. 2, ch. 30, p. 165; the notes, p. 536). */
    fun momentEye(n: Int): Reading = Reading(key = "reading.MomentEye.$n", source = Sources.WHITE_BERYL_MOMENT_PLACES)

    /** Where the grave's back faces, by the moment's element (WB vol. 2, ch. 30, p. 168). */
    fun momentGraveBack(): Reading = Reading(key = "reading.MomentGraveBack", source = Sources.WHITE_BERYL_MOMENT_PLACES)

    /**
     * [gate]'s year at [offset] from the year reached: its harm where [cuts], else the gate's harm not coming (WB vol. 2,
     * ch. 30, pp. 170–171); the king's and the fire ox's years up and down are read apart. The cut is said once for all
     * gates, and the gates of which WB says only "bad" share one text.
     */
    fun momentGate(gate: MomentGate, offset: Int, cuts: Boolean): Reading {
        if (!cuts) return Reading(key = "reading.MomentGate.CLEAR", source = Sources.WHITE_BERYL_MOMENT_GATES)
        val part = when {
            gate.checks.size > 1 -> "${gate.name}.${if (offset > 0) "UP" else "DOWN"}"
            gate == MomentGate.SKY || gate == MomentGate.PEACOCK || gate == MomentGate.EARTH_WANDERINGS -> "BADLY"
            else -> gate.name
        }
        return Reading(key = "reading.MomentGate.CUT", then = listOf("reading.MomentGate.$part"), source = Sources.WHITE_BERYL_MOMENT_GATES)
    }

    /** The counts after the gates of which WB gives only an image of the harm. */
    private val SIXTY_IMAGES = setOf(
        SixtyCount.EARTH_PIG, SixtyCount.EARTH_DRAGON, SixtyCount.EARTH_SHEEP_STONE, SixtyCount.IRON_DOG_CRYSTAL, SixtyCount.FIRE_OX, SixtyCount.WATER_SNAKE,
    )

    /**
     * A count after the gates falling on the asker (WB vol. 2, ch. 30, pp. 171–172): the cut, said once for all, then the
     * count's own harm; the four doors land on an animal instead of cutting, and their texts say where.
     */
    fun momentSixty(count: SixtyCount): Reading {
        val own = "reading.MomentSixty.${count.name}"
        if (count.lands.isNotEmpty()) return Reading(key = own, source = Sources.WHITE_BERYL_MOMENT_GATES)
        return Reading(
            key = "reading.MomentSixty.CUT",
            then = if (count in SIXTY_IMAGES) listOf("reading.MomentSixty.HARM", own) else listOf(own),
            source = Sources.WHITE_BERYL_MOMENT_GATES,
        )
    }

    /** The moment's small examinations of the asker (WB vol. 2, ch. 30, pp. 168–170; the notes, p. 536; ROADMAP R2z). */
    fun momentWealthThere(present: Boolean): Reading = Reading(key = "reading.MomentWealthThere.${if (present) "PRESENT" else "ABSENT"}", source = Sources.WHITE_BERYL_MOMENT_SIGNS)
    fun momentDemonMeet(k: Kinship): Reading = Reading(key = "reading.MomentDemonMeet.${k.name}", source = Sources.WHITE_BERYL_MOMENT_SIGNS)
    fun momentBeer(there: Boolean): Reading = Reading(key = "reading.MomentBeer.${if (there) "THERE" else "NONE"}", source = Sources.WHITE_BERYL_MOMENT_SIGNS)
    fun momentBeerGiven(g: BeerGiven): Reading = Reading(key = "reading.MomentBeerGiven.${g.name}", source = Sources.WHITE_BERYL_MOMENT_SIGNS)
    fun momentBeerDrunk(d: BeerDrunk): Reading = Reading(key = "reading.MomentBeerDrunk.${d.name}", source = Sources.WHITE_BERYL_MOMENT_SIGNS)
    fun momentBeerTaste(e: Element): Reading = Reading(key = "reading.MomentBeerTaste.${e.name}", source = Sources.WHITE_BERYL_MOMENT_SIGNS)
    fun momentHouses(): Reading = Reading(key = "reading.MomentHouses", source = Sources.WHITE_BERYL_MOMENT_SIGNS)
    fun momentSickCause(e: Element): Reading = Reading(key = "reading.MomentSickCause.${e.name}", source = Sources.WHITE_BERYL_MOMENT_SIGNS)
    fun momentSickLife(l: SickLife): Reading = Reading(key = "reading.MomentSickLife.${l.name}", source = Sources.WHITE_BERYL_MOMENT_SIGNS)
    fun momentSickBed(): Reading = Reading(key = "reading.MomentSickBed", source = Sources.WHITE_BERYL_MOMENT_SIGNS)
    fun momentEaten(e: Element): Reading = Reading(key = "reading.MomentEaten.${e.name}", source = Sources.WHITE_BERYL_MOMENT_SIGNS)
    fun momentEatenCount(c: EatenCount): Reading = Reading(key = "reading.MomentEatenCount.${c.name}", source = Sources.WHITE_BERYL_MOMENT_SIGNS)
    fun momentIllnessSeat(): Reading = Reading(key = "reading.MomentIllnessSeat", source = Sources.WHITE_BERYL_MOMENT_SIGNS)
    /** The asker's hair by the moment's element; none for earth, whose word the scan leaves doubtful. */
    fun momentHair(e: Element): Reading? = if (e == Element.EARTH) null else Reading(key = "reading.MomentHair.${e.name}", source = Sources.WHITE_BERYL_MOMENT_SIGNS)
    fun momentTrade(win: Boolean): Reading = Reading(key = "reading.MomentTrade.${if (win) "WIN" else "LOSE"}", source = Sources.WHITE_BERYL_MOMENT_SIGNS)
    fun momentDispute(win: Boolean): Reading = Reading(key = "reading.MomentDispute.${if (win) "WIN" else "LOSE"}", source = Sources.WHITE_BERYL_MOMENT_SIGNS)

    /** A part of a kin's life by the cutting on the figure (WB vol. 2, ch. 30, p. 163; the notes, pp. 535–536): the verdict, read alike for each [part]. */
    fun momentLifePart(@Suppress("UNUSED_PARAMETER") part: LifePart, verdict: LifeVerdict): Reading =
        Reading(key = "reading.MomentLifePart.${verdict.name}", source = Sources.WHITE_BERYL_MOMENT_PLACES)

    /** The forefathers' year against the moment: a fault in the grave or none (WB vol. 2, ch. 30, p. 168). */
    fun momentForefathersYear(fault: Boolean): Reading =
        Reading(key = "reading.MomentForefathersYear.${if (fault) "FAULT" else "NO_FAULT"}", source = Sources.WHITE_BERYL_MOMENT_PLACES)

    /** The grain of the casting by the moment's life force (WB vol. 2, ch. 30, p. 170). */
    fun momentGrain(g: GrainMeasure): Reading = Reading(key = "reading.MomentGrain.${g.name}", source = Sources.WHITE_BERYL_MOMENT_SIGNS)

    /** Where the casting's grain comes from and its vessel (WB vol. 2, ch. 30, p. 170). */
    fun momentGrainVessel(): Reading = Reading(key = "reading.MomentGrainVessel", source = Sources.WHITE_BERYL_MOMENT_SIGNS)

    /** The marks on the body by the moment's element, iron and water only, the rest of the line unsettled (WB vol. 2, ch. 30, p. 170). */
    /** The fighting enemies' verdict (WB vol. 2, ch. 30, p. 172; the notes, p. 537). */
    fun momentFight(verdict: PebbleColour): Reading = Reading(key = "reading.MomentFight.${verdict.name}", source = Sources.WHITE_BERYL_MOMENT_GATES)

    /** The signs WB gives one verdict together, by the text that says it once. */
    private val SIGN_CLASSES: Map<String, String> = listOf(
        "ROAD.EASE" to listOf("ADORNED", "FLAGS_MUSIC", "BOAT_GRASS"),
        "ROAD.WELL" to listOf("GREETED", "RIDER", "GOOD_NAME"),
        "ROAD.BADLY" to listOf("POORLY_ADORNED", "EMPTY", "HARSH_WORDS", "BEGGAR", "MOURNERS", "WIDOWED"),
        "ROAD.MOVE" to listOf("QUARREL", "CRIPPLED"),
        "CALLER.HARM" to listOf("DARK_MAN", "WHITE_CLOTHES", "CHILD", "FINE_HAIR"),
    ).flatMap { (text, signs) -> signs.map { "${text.substringBefore('.')}.$it" to "reading.MomentSign.$text" } }.toMap()

    /**
     * A sign met at the reckoning of the moment, of [group] (WB vol. 2, ch. 30, pp. 144–151, 170; ROADMAP R2z): its
     * group's one line, the verdict it shares with others where it has one ([SIGN_CLASSES]), then its own text. The bad
     * dreams share the one rite WB gives them.
     */
    fun momentSign(group: String, key: String): Reading {
        val own = "reading.MomentSign.$group.$key"
        val shared = SIGN_CLASSES["$group.$key"]
        return Reading(
            key = shared ?: own,
            then = if (shared == null) emptyList() else listOf(own),
            alsoRows = listOfNotNull(own.takeIf { shared != null }, "reading.MomentSign.DREAM.DARKENING".takeIf { group == "DREAM" && key in BAD_DREAMS }),
            aboutOf = "MomentSign.$group",
            source = Sources.WHITE_BERYL_MOMENT_OBSERVED,
        )
    }

    private val BAD_DREAMS = setOf("HOUSE", "MOURNING", "FALLING", "BODY", "DEFEAT", "MIND")

    /** The source of each dream text's verdicts (ROADMAP S2); WB's are its moment signs'. */
    val DREAM_SOURCES: Map<zanshin.core.tibetan.DreamText, Source> = zanshin.core.tibetan.DreamText.entries.associateWith {
        when (it) {
            zanshin.core.tibetan.DreamText.WB -> Sources.WHITE_BERYL_MOMENT_OBSERVED
            zanshin.core.tibetan.DreamText.ST -> Sources.FOUR_TANTRAS_DREAMS
            zanshin.core.tibetan.DreamText.LGD -> Sources.DREAM_LAMA_GONGDU
            zanshin.core.tibetan.DreamText.SVO -> Sources.DREAM_SVAPNOHANA
            zanshin.core.tibetan.DreamText.SVI -> Sources.DREAM_SVAPNA_IKSA
            zanshin.core.tibetan.DreamText.SKP -> Sources.DREAM_SAKYA
            zanshin.core.tibetan.DreamText.KLONG -> Sources.DREAM_LONGDOL
            zanshin.core.tibetan.DreamText.RRT -> Sources.DREAM_DRIGUNG
            zanshin.core.tibetan.DreamText.KCM -> Sources.DREAM_MAGIC_MIRROR
        }
    }

    fun momentMarks(e: Element): Reading? =
        if (e == Element.IRON || e == Element.WATER) Reading(key = "reading.MomentMarks.${e.name}", source = Sources.WHITE_BERYL_MOMENT_SIGNS) else null

    /** The illness, spirits and rite of the trigram [t] one fell ill under (ROADMAP H2b; WB vol. 1, ch. 25, pp. 427–428). */
    fun illnessTrigram(t: Trigram): Reading = Reading(key = "reading.IllnessTrigram.${t.name}", source = Sources.WHITE_BERYL_ILLNESS_ONSET)

    /**
     * The illness, spirits and rite of the day animal [a] of falling ill (ROADMAP H2b; WB vol. 1, ch. 25, pp. 428–429),
     * then whom it falls heavier on.
     */
    fun illnessDay(a: Animal): Reading = Reading(
        key = "reading.IllnessDay.${a.name}", source = Sources.WHITE_BERYL_ILLNESS_ONSET,
        then = listOf("reading.IllnessDay.${if (a in ILLNESS_DAY_MEN) "MAN" else "WOMAN"}"),
    )
    private val ILLNESS_DAY_MEN = setOf(Animal.TIGER, Animal.DRAGON, Animal.HORSE)

    /**
     * The illness, spirits, rites and ransom of the mewa [n] one fell ill under (ROADMAP H2b; WB vol. 1, ch. 25,
     * pp. 431–433), then when its ransom is sent, the green's to the water in its own text, and what is counted with it.
     */
    fun illnessMewa(n: Int): Reading = Reading(
        key = "reading.IllnessMewa.$n", source = Sources.WHITE_BERYL_ILLNESS_ONSET,
        then = listOfNotNull(
            when (n) { 1, 6, 8 -> "SUNRISE"; 2, 3 -> "SUNSET"; 5, 7, 9 -> "NOON"; else -> null },
            "COUNT",
        ).map { "reading.IllnessMewa.$it" },
    )

    /**
     * The spirit of [kind] under the mewa [n] one fell ill under (ROADMAP H2b; WB vol. 1, ch. 25, pp. 433–435): its
     * name and rite are the kind's rows, what raises the danger and the illness the mewa's.
     */
    fun illnessSpirit(n: Int, kind: IllnessSpiritKind): Reading = "reading.IllnessSpirit.$n".let {
        Reading(key = "$it.${kind.name}", source = Sources.WHITE_BERYL_ILLNESS_ONSET, then = listOf(it), alsoRows = listOf(it))
    }

    /** The illness of the five pebbles' [split], keyed `FIRE4_EARTH1` (ROADMAP H2c; WB vol. 1, ch. 25, pp. 435–436). */
    fun illnessSplit(split: String): Reading = Reading(key = "reading.IllnessSplit.$split", source = Sources.WHITE_BERYL_ILLNESS_FIVE)

    /**
     * One of the sixteen fought pebbles, white or black (ROADMAP H2d; WB vol. 1, ch. 25, pp. 445–447); a black one of
     * the rise and decline says first that the aspect stands in decline.
     */
    fun illnessPebble(p: IllnessPebble): Reading {
        val entry = "reading.IllnessPebble.${p.time.name}.${p.aspect.name}.${if (p.white) "WHITE" else "BLACK"}"
        val declines = !p.white && (p.aspect == IllnessAspect.LIFE_RISE || p.aspect == IllnessAspect.BODY_RISE)
        return if (declines) classed("reading.IllnessPebble.${p.aspect.name}.BLACK", entry, Sources.WHITE_BERYL_ILLNESS_NINETEEN)
        else Reading(key = entry, source = Sources.WHITE_BERYL_ILLNESS_NINETEEN)
    }

    /** The text of the class [key] first, then the [entry]'s own text and rows. */
    private fun classed(key: String, entry: String, source: Source): Reading =
        Reading(key = key, source = source, then = listOf(entry), alsoRows = listOf(entry))

    /** The spirit by the planet of the weekday [w] of falling ill (ROADMAP H2d; WB vol. 1, ch. 25, p. 447). */
    fun illnessPlanet(w: Weekday): Reading = Reading(key = "reading.IllnessPlanet.${w.name}", source = Sources.WHITE_BERYL_ILLNESS_NINETEEN)

    /** What an illness on the trigram [t] repays, and its spirits (ROADMAP H2d; WB vol. 1, ch. 25, pp. 447–448). */
    fun illnessTrigramCause(t: Trigram): Reading =
        Reading(key = "reading.IllnessTrigramCause.${t.name}", source = Sources.WHITE_BERYL_ILLNESS_NINETEEN)

    /** The ransom sent for an illness on the trigram [t] (ROADMAP H2d; WB vol. 1, ch. 25, pp. 443–444). */
    fun illnessTrigramRansom(t: Trigram): Reading =
        Reading(key = "reading.IllnessTrigramRansom.${t.name}", source = Sources.WHITE_BERYL_ILLNESS_RITES)

    /** Where the sick flee, and the rite, for an illness on the trigram [t] (ROADMAP H2d; WB vol. 1, ch. 25, pp. 444–445). */
    fun illnessFlee(t: Trigram): Reading = Reading(key = "reading.IllnessFlee.${t.name}", source = Sources.WHITE_BERYL_ILLNESS_RITES)

    /** Where the progressed year reaches, the life force against its life force [k] (ROADMAP H2e; WB vol. 1, ch. 25, p. 426). */
    fun illnessReach(k: Kinship): Reading = Reading(
        key = "reading.IllnessReach.${if (k == Kinship.MOTHER || k == Kinship.FRIEND) "RECOVERS" else k.name}",
        source = Sources.WHITE_BERYL_ILLNESS_YEAR,
    )

    /** The spirit by the power [e] and the sky year's pair [pair] (ROADMAP H2e; WB vol. 1, ch. 25, pp. 426–427). */
    fun illnessYear(e: Element, pair: IllnessYearPair): Reading =
        Reading(key = "reading.IllnessYear.${e.name}.${pair.name}", source = Sources.WHITE_BERYL_ILLNESS_YEAR)

    /** The ransom sent for a sick person of the year animal [a] (ROADMAP H2e; WB vol. 1, ch. 25, pp. 429–431). */
    fun illnessRansom(a: Animal): Reading = Reading(key = "reading.IllnessRansom.${a.name}", source = Sources.WHITE_BERYL_ILLNESS_YEAR)

    /** The harmer of the hearth-keeper's stage [s] (ROADMAP H2f; WB vol. 1, ch. 25, pp. 440–442). */
    fun illnessStage(s: Sector): Reading = Reading(key = "reading.IllnessStage.${s.name}", source = Sources.WHITE_BERYL_ILLNESS_STAGES)

    /** The starting point [n] of the board (ROADMAP H2g; WB vol. 1, ch. 25, pp. 417–419). */
    fun illnessPoint(n: Int): Reading = Reading(key = "reading.IllnessPoint.$n", source = Sources.WHITE_BERYL_ILLNESS_BOARD)

    /** The pebble door of [force] blocked, or all four with null (ROADMAP H2g; WB vol. 1, ch. 25, p. 419). */
    fun illnessDoor(force: Force?): Reading = Reading(key = "reading.IllnessDoor.${force?.let { DOOR.getValue(it) } ?: "ALL"}", source = Sources.WHITE_BERYL_ILLNESS_BOARD)
    private val DOOR = mapOf(Force.VITALITY to "LIFE", Force.BODY to "BODY", Force.DESTINY to "POWER", Force.LUCK to "LUCK")

    /** The verdict [v] of [force]'s plank-tree (ROADMAP H2g; WB vol. 1, ch. 25, pp. 422–423). */
    fun illnessTree(force: Force, v: IllnessTreeVerdict): Reading =
        Reading(key = "reading.IllnessTree.${force.name}.${v.name}", source = Sources.WHITE_BERYL_ILLNESS_BOARD)

    /** The spirit named by [n] black pebbles in the body's plank-tree (ROADMAP H2g; WB vol. 1, ch. 25, p. 425). */
    fun illnessBlack(n: Int): Reading = Reading(key = "reading.IllnessBlack.$n", source = Sources.WHITE_BERYL_ILLNESS_BOARD)

    /** The class [c] of the body's fifteen pebbles, with its rites (ROADMAP R5; WB vol. 1, ch. 25, p. 425; the notes, vol. 2, p. 496). */
    fun illnessClass(c: IllnessClass): Reading = "reading.IllnessClass.${c.name}".let {
        if (c == IllnessClass.WHITE_THIRD) Reading(key = it, source = Sources.WHITE_BERYL_ILLNESS_CLASSES)
        else classed("reading.IllnessClass.CONDITIONS", it, Sources.WHITE_BERYL_ILLNESS_CLASSES)
    }

    /**
     * The illness together (ROADMAP R5): the rites the reckonings of the illness lay, gathered; [remedies] the catalog keys
     * whose Remedy rows join its own (WB vol. 1, ch. 25).
     */
    fun illnessTogether(remedies: List<String>): Reading =
        Reading(key = "reading.IllnessTogether", source = Sources.WHITE_BERYL_ILLNESS_ONSET, also = listOf(Sources.WHITE_BERYL_ILLNESS_BOARD), alsoRows = remedies, listsRites = true)

    /** The helper [h] the sick need (ROADMAP H2f; WB vol. 1, ch. 25, p. 445). */
    fun illnessHelper(h: IllnessHelper): Reading = Reading(key = "reading.IllnessHelper.${h.name}", source = Sources.WHITE_BERYL_ILLNESS_STAGES)

    /** The dead's deciding pebble of [force], [colour] white or black: has the time of death come (WB vol. 2, ch. 29, pp. 55–56). */
    fun deadPebble(force: Force, colour: PebbleColour): Reading =
        Reading(key = "reading.DeadPebble.${force.name}.${colour.name}", source = Sources.WHITE_BERYL_DEAD_TIME)

    /** The dead's mewa test, [time] whether its small obstacles fell (WB vol. 2, ch. 29, p. 56). */
    fun deadMewa(time: Boolean): Reading = Reading(key = "reading.DeadMewa.${if (time) "TIME" else "NONE"}", source = Sources.WHITE_BERYL_DEAD_TIME)

    /** The dead's course of the years, fallen on its obstacles (WB vol. 2, ch. 29, p. 56). */
    fun deadCourse(): Reading = Reading(key = "reading.DeadCourse.TIME", source = Sources.WHITE_BERYL_DEAD_TIME)

    /** The reason the death met by [force]'s deciding pebble of colour [colour] (WB vol. 2, ch. 29, p. 57; *Removing the Tarnish*, reply 148). */
    fun deadCause(force: Force, colour: PebbleColour): Reading = Reading(
        key = "reading.DeadCause.${force.name}.${colour.name}", source = Sources.WHITE_BERYL_DEAD_CAUSE,
        also = listOf(Sources.REMOVING_THE_TARNISH),
    )

    /** The reason by the elements' cut [c] found most often among the dead's pebbles (WB vol. 2, ch. 29, p. 57; the notes, p. 503). */
    fun deadCut(c: DeadCut): Reading = Reading(key = "reading.DeadCut.${c.name}", source = Sources.WHITE_BERYL_DEAD_CAUSE)

    /** Which demon carried off one born in [animal]'s year, where it hides and its rite (WB vol. 2, ch. 29, pp. 58–60). */
    fun deadDemonYear(animal: Animal): Reading =
        Reading(key = "reading.DeadDemonYear.${animal.name}", source = Sources.WHITE_BERYL_DEAD_DEMON)

    /** What the day's animal [animal] of death says (WB vol. 2, ch. 29, p. 63). */
    fun deadDemonDay(animal: Animal): Reading =
        Reading(key = "reading.DeadDemonDay.${animal.name}", source = Sources.WHITE_BERYL_DEAD_DEMON)

    /** Where the devouring spirit hides on the weekday [w] of death, on whom the death repeats, and the rite (WB vol. 2, ch. 29, pp. 63–65). */
    fun deadDemonWeekday(w: Weekday): Reading =
        Reading(key = "reading.DeadDemonWeekday.${w.name}", source = Sources.WHITE_BERYL_DEAD_DEMON)

    /** The mansion [m] of death: the cause or carrier, who is at risk, and what is laid on the corpse (WB vol. 2, ch. 29, pp. 65–66). */
    fun deadDemonMansion(m: Mansion): Reading =
        Reading(key = "reading.DeadDemonMansion.${m.name}", source = Sources.WHITE_BERYL_DEAD_DEMON)

    /** The dead's former and next life by the day's animal [animal] of death (WB vol. 2, ch. 29, p. 71). */
    fun deadRebirthDay(animal: Animal): Reading =
        Reading(key = "reading.DeadRebirthDay.${animal.name}", source = Sources.WHITE_BERYL_DEAD_REBIRTH)

    /** The realm [r] the dead is born into by the hour of death (WB vol. 2, ch. 29, p. 71). */
    fun deadRebirthHour(r: DeadRebirth): Reading = Reading(
        key = "reading.DeadRebirthHour.${r.name}", source = Sources.WHITE_BERYL_DEAD_REBIRTH,
        alsoRows = if (r == DeadRebirth.GOD || r == DeadRebirth.HUMAN) emptyList() else listOf("reading.DeadRebirthHour.TURNED"),
    )

    /** Check [n] (1–8) of the thirty's [point], of colour [colour], and for a black one its remedy (WB vol. 1, ch. 26, pp. 454–471; D23). */
    fun thirtyCheck(point: ThirtyPoint, n: Int, colour: PebbleColour): Reading = Reading(
        key = "reading.ThirtyCheck.${point.name}.$n.${colour.name}", source = Sources.WHITE_BERYL_THIRTY,
    )

    /** A point's board read whole [b] (WB vol. 1, ch. 26, pp. 471–472; the notes, vol. 2, p. 533). */
    fun thirtyBoard(b: ThirtyBoard): Reading = Reading(key = "reading.ThirtyBoard.${b.name}", source = Sources.WHITE_BERYL_THIRTY)

    /** The corpse's provisions by the dead's trigram [t] at death (the ninth examination, WB vol. 2, ch. 29, p. 75; D18). */
    fun deadProvisions(t: Trigram): Reading = Reading(key = "reading.DeadProvisions.${t.name}", source = Sources.WHITE_BERYL_DEAD_LATER)

    /** The grave provisions by the dead's trigram [t] (the fifteenth examination, WB vol. 2, ch. 29, pp. 129–132; D18). */
    fun deadGraveProvisions(t: Trigram): Reading =
        Reading(key = "reading.DeadGraveProvisions.${t.name}", source = Sources.WHITE_BERYL_DEAD_LATER)

    /** The nine-eye strike at the dead's year of age [age] (the tenth examination, WB vol. 2, ch. 29, pp. 87–88). */
    fun deadNineEye(age: Int): Reading = Reading(key = "reading.DeadNineEye.$age", source = Sources.WHITE_BERYL_DEAD_LATER)

    /** The grave-day strike (the tenth examination, WB vol. 2, ch. 29, p. 88). */
    fun deadGraveDay(): Reading = Reading(key = "reading.DeadGraveDay.STRIKE", source = Sources.WHITE_BERYL_DEAD_LATER)

    /** The old kind [k] (the provisions of the old, WB vol. 2, ch. 29, pp. 77–79). */
    fun deadOldKind(k: DeadOldKind): Reading = Reading(key = "reading.DeadOldKind.${k.name}", source = Sources.WHITE_BERYL_DEAD_LATER)

    /** The other round of the old, by companion and son, alike for a man and a woman whose age no kind names (WB vol. 2, ch. 29, p. 79). */
    fun deadOldRound(@Suppress("UNUSED_PARAMETER") g: Gender): Reading = Reading(key = "reading.DeadOldRound", source = Sources.WHITE_BERYL_DEAD_LATER)

    /** Who may not handle the corpse by the mewa of death [m] (WB vol. 2, ch. 29, p. 93). */
    fun deadHandlerMewa(m: Int): Reading = Reading(
        key = "reading.DeadHandlerMewa.$m", source = Sources.WHITE_BERYL_DEAD_LATER,
        then = if (m in setOf(3, 5, 6)) listOf("reading.DeadHandlerMewa.NO_TASK") else emptyList(),
    )

    /** Who may not handle the corpse by the trigram of death [t] (WB vol. 2, ch. 29, p. 93). */
    fun deadHandlerTrigram(t: Trigram): Reading = Reading(key = "reading.DeadHandlerTrigram.${t.name}", source = Sources.WHITE_BERYL_DEAD_LATER)

    /** The bird's sending place of the death's eye by the trigram of death [t] (the eleventh examination, WB vol. 2, ch. 29, p. 94). */
    fun deadEye(t: Trigram): Reading = Reading(key = "reading.DeadEye.${t.name}", source = Sources.WHITE_BERYL_DEAD_LATER)

    /** The living the death's eye looks at (WB vol. 2, ch. 29, p. 94). */
    fun deadEyeLooks(): Reading = Reading(key = "reading.DeadEyeLooks.LOOKS", source = Sources.WHITE_BERYL_DEAD_LATER)

    /** One of the old not made an old one, by the mewa of birth and death (WB vol. 2, ch. 29, p. 82). */
    fun deadOldNotMade(): Reading = Reading(key = "reading.DeadOldNotMade.TWO_BLACK", source = Sources.WHITE_BERYL_DEAD_LATER)

    /** The thirteenth examination's rites for a death on the lunar date [d] (WB vol. 2, ch. 29, pp. 116–118). */
    fun deadRitesDate(d: Int): Reading = Reading(key = "reading.DeadRitesDate.$d", source = Sources.WHITE_BERYL_DEAD_LATER)

    /** The thirteenth examination's wheel for a death on the weekday [w]'s planet (WB vol. 2, ch. 29, pp. 118–119). */
    fun deadRitesPlanet(w: Weekday): Reading = Reading(key = "reading.DeadRitesPlanet.${w.name}", source = Sources.WHITE_BERYL_DEAD_LATER)

    /** The thirteenth examination's wheel for a death on the mewa [n] (WB vol. 2, ch. 29, p. 112; D18). */
    fun deadRitesMewa(n: Int): Reading = Reading(key = "reading.DeadRitesMewa.$n", source = Sources.WHITE_BERYL_DEAD_LATER)

    /** The thirteenth examination's white and black rites for a death on the trigram [t] (WB vol. 2, ch. 29, pp. 104–108; D18). */
    fun deadRitesTrigram(t: Trigram): Reading = Reading(key = "reading.DeadRitesTrigram.${t.name}", source = Sources.WHITE_BERYL_DEAD_LATER)

    /** The golden turtle's class [c] of a birth year, its pebbles, strength and rites (WB vol. 2, ch. 27, pp. 20–22). */
    fun turtleClass(c: TurtleClass): Reading = Reading(key = "reading.TurtleClass.${c.name}", source = Sources.WHITE_BERYL_CIRCLES)

    /** A parent and child both of the class [c] (WB vol. 2, ch. 27, p. 21). */
    fun turtleKin(c: TurtleClass): Reading = Reading(key = "reading.TurtleKin.${c.name}", source = Sources.WHITE_BERYL_CIRCLES)

    /** Two of a household whose classes [pair] are each other's executioners (WB vol. 2, ch. 27, p. 21). */
    fun turtleEnemy(pair: Pair<TurtleClass, TurtleClass>): Reading =
        Reading(key = "reading.TurtleEnemy.${pair.first.name}_${pair.second.name}", source = Sources.WHITE_BERYL_CIRCLES)

    /**
     * A building sign [s] on the door [d] (WB vol. 2, ch. 28, p. 42): the year and the progressed sign with whom the door
     * harms and its hundred names, the mewa alike on both doors, a trigram with the verdict and the rite all of them share.
     */
    fun building(s: BuildingSign, d: BuildingDoor): Reading {
        val (key, shared) = when (s) {
            BuildingSign.YEAR, BuildingSign.LOG_MEN -> s.name to d.name
            BuildingSign.MEWA -> s.name to null
            BuildingSign.TRIGRAM, BuildingSign.TRIGRAM_MOTHER, BuildingSign.TRIGRAM_SON -> "${s.name}.${d.name}" to "BY_TRIGRAM"
        }
        val then = listOfNotNull(shared?.let { "reading.Building.$it" })
        return Reading(key = "reading.Building.$key", then = then, alsoRows = then, source = Sources.WHITE_BERYL_SMALL_SIGNS)
    }

    /**
     * A starting point of p. 17 [p] cut inward on its check [c]: what the cut is, then within what time the harm comes and
     * for whom the point is reckoned, left out where [withPoint] is false (a sheet says it once); the ministers' body is
     * bought by an ogress, and the weapons' cut reads alike on all four (WB vol. 2, ch. 27, p. 17).
     */
    fun startingCut(p: StartingPoint, c: StartingCheck, withPoint: Boolean = true): Reading = Reading(
        key = "reading.StartingCut." + when {
            p == StartingPoint.WEAPONS -> p.name
            p == StartingPoint.MINISTERS && c == StartingCheck.BOUGHT -> "BOUGHT_OGRESS"
            else -> c.name
        },
        then = if (p == StartingPoint.WEAPONS || !withPoint) emptyList() else listOf("reading.StartingCut.${p.name}"),
        source = Sources.WHITE_BERYL_SMALL_RECKONINGS,
    )

    /** A round's check cut inward, by its [key]; the gods' and demons' trade reads alike on both its checks (WB vol. 2, ch. 27, pp. 18–19). */
    fun roundCut(key: String): Reading {
        val shared = if (key.startsWith("TRADE.")) listOf("reading.RoundCut.TRADE") else emptyList()
        return Reading(key = "reading.RoundCut.$key", then = shared, alsoRows = shared, source = Sources.WHITE_BERYL_SMALL_RECKONINGS)
    }

    /** A round's sign, by its [key] (WB vol. 2, ch. 27, pp. 18–19). */
    fun roundSign(key: String): Reading = Reading(key = "reading.RoundSign.$key", source = Sources.WHITE_BERYL_SMALL_RECKONINGS)

    /** One gone abroad: an aspect met by the month of asking, by [key], or the month's element, "MONTH.<element>" (WB vol. 2, ch. 27, pp. 13–14). */
    fun abroad(key: String): Reading = Reading(key = "reading.Abroad.$key", source = Sources.WHITE_BERYL_ASKING)

    /** A sign of the time of asking (WB vol. 2, ch. 27, p. 19). */
    fun askingSign(s: AskingSign): Reading = Reading(key = "reading.AskingSign.${s.name}", source = Sources.WHITE_BERYL_ASKING)

    /** The la wandering in the sky year (WB vol. 2, ch. 27, p. 16). */
    fun laWander(w: LaWander): Reading = Reading(key = "reading.LaWander.${w.name}", source = Sources.WHITE_BERYL_SMALL_RECKONINGS)

    /** The la and life in decline in the sky year (WB vol. 2, ch. 27, pp. 16–17). */
    fun laDecline(d: LaDecline): Reading = Reading(key = "reading.LaDecline.${d.name}", source = Sources.WHITE_BERYL_SMALL_RECKONINGS)

    /** The grave of [grave] entered by one of [gender], both sexes where it is null; the water grave alike for both (WB vol. 2, ch. 27, p. 16). */
    fun graveEntered(grave: Element, gender: Gender?): Reading {
        val keys = if (grave == Element.WATER) listOf("reading.GraveEntered.WATER")
        else (if (gender == null) Gender.entries else listOf(gender)).map { "reading.GraveEntered.${grave.name}.${it.name}" }
        return Reading(key = keys.first(), then = keys.drop(1), source = Sources.WHITE_BERYL_SMALL_RECKONINGS)
    }

    /** The inner end of the womb reached (WB vol. 2, ch. 27, p. 20). */
    fun wombEnd(w: WombEnd): Reading = Reading(key = "reading.WombEnd.${w.name}", source = Sources.WHITE_BERYL_SMALL_RECKONINGS)

    /** A son or daughter born in a year of the power [element] (WB vol. 2, ch. 27, p. 17). */
    fun birthPower(element: Element, gender: Gender): Reading =
        Reading(key = "reading.BirthPower.${element.name}.${gender.name}", source = Sources.WHITE_BERYL_SMALL_RECKONINGS)

    /** The pebble of [force] in [circle], of colour [colour], and for a black one its remedy (WB vol. 2, ch. 27, pp. 3–21). */
    fun circlePebble(circle: Circle, force: Force, colour: PebbleColour): Reading = Reading(
        key = "reading.CirclePebble.${circle.name}.${force.name}.${colour.name}", source = Sources.WHITE_BERYL_CIRCLES,
    )

    /** The inner reason by the dead's trigram [t] at death (WB vol. 2, ch. 29, p. 58; D18). */
    fun deadCauseTrigram(t: Trigram): Reading =
        Reading(key = "reading.DeadCauseTrigram.${t.name}", source = Sources.WHITE_BERYL_DEAD_CAUSE)

    /** The speckled middle reason by the dead's mewa [n] at death (WB vol. 2, ch. 29, p. 58; D18). */
    fun deadCauseMewa(n: Int): Reading = Reading(key = "reading.DeadCauseMewa.$n", source = Sources.WHITE_BERYL_DEAD_CAUSE)

    /** The spirit that carried the dead off by its trigram [t] at death, and the rite (WB vol. 2, ch. 29, pp. 60–62; D18). */
    fun deadDemonTrigram(t: Trigram): Reading =
        Reading(key = "reading.DeadDemonTrigram.${t.name}", source = Sources.WHITE_BERYL_DEAD_DEMON)

    /** The reading by the dead's mewa [n] at death, the devouring spirit and the rite (WB vol. 2, ch. 29, pp. 62–63; D18). */
    fun deadDemonMewa(n: Int): Reading = Reading(key = "reading.DeadDemonMewa.$n", source = Sources.WHITE_BERYL_DEAD_DEMON)

    /** The rebirth by the dead's mewa [n] at death, with the image that turns it (WB vol. 2, ch. 29, p. 71; D18). */
    fun deadRebirthMewa(n: Int): Reading = Reading(key = "reading.DeadRebirthMewa.$n", source = Sources.WHITE_BERYL_DEAD_REBIRTH)

    /** Help by virtue for one who died in [animal]'s year (WB vol. 2, ch. 29, p. 72). */
    fun deadVirtue(animal: Animal): Reading =
        Reading(key = "reading.DeadVirtue.${animal.name}", source = Sources.WHITE_BERYL_DEAD_REBIRTH)

    /** The hour of death, of [animal]: the month the life was cut, the devouring spirit and its rite (WB vol. 2, ch. 29, pp. 66–68). */
    fun deadDemonHour(animal: Animal): Reading =
        Reading(key = "reading.DeadDemonHour.${animal.name}", source = Sources.WHITE_BERYL_DEAD_DEMON)

    /** The reason by the animal [animal] of a time of death, the demon's cut in its seventh month (WB vol. 2, ch. 29, p. 58). */
    fun deadCauseTime(animal: Animal): Reading =
        Reading(key = "reading.DeadCauseTime.${animal.name}", source = Sources.WHITE_BERYL_DEAD_CAUSE)

    /** The dead's first examination read whole [w] (WB vol. 2, ch. 29, pp. 56–57). */
    fun deadWhole(w: DeadWhole): Reading = Reading(key = "reading.DeadWhole.${w.name}", source = Sources.WHITE_BERYL_DEAD_TIME)

    /**
     * The dead together (ROADMAP R5): the rites and provisions the examinations lay for one dead, gathered (WB vol. 2,
     * ch. 29, pp. 58–132); [remedies] the catalog keys whose Remedy rows join its own.
     */
    fun deadTogether(remedies: List<String>): Reading = Reading(
        key = "reading.DeadTogether", source = Sources.WHITE_BERYL_DEAD_DEMON, also = listOf(Sources.WHITE_BERYL_DEAD_LATER), alsoRows = remedies, listsRites = true,
    )

    /** The deciding pebble of the hundred's column [kin] of [force], of colour [colour] (WB vol. 1, ch. 22, pp. 329–331). */
    fun hundredPebble(force: Force, kin: HundredKin, colour: PebbleColour): Reading = Reading(
        key = "reading.HundredPebble.${force.name}.${kin.name}.${colour.name}",
        source = Sources.WHITE_BERYL_HUNDRED,
    )

    /**
     * Glory and misfortune [result] of one's aspect [force], of element [element] (WB vol. 1, ch. 22, pp. 295–297); the
     * life force's own foot is followed by its element's.
     */
    fun dpalByur(force: Force, result: DpalByur, element: Element): Reading {
        val key = "reading.DpalByur.${force.name}.${result.name}"
        val own = if (force == Force.VITALITY && result == DpalByur.OWN_FOOT) listOf("$key.${element.name}") else emptyList()
        return Reading(key = key, then = own, alsoRows = own, source = Sources.WHITE_BERYL_DPAL_BYUR)
    }

    /** The line of births [stage] under a forefather of [group]'s years (WB vol. 1, ch. 22, pp. 297–299); the crowded line's reading is followed by the group's. */
    fun birthLine(stage: LineStage, group: LineGroup): Reading {
        val own = if (stage == LineStage.CROWDED) listOf("reading.BirthLine.${stage.name}.${group.name}") else emptyList()
        return Reading(key = "reading.BirthLine.${stage.name}", then = own, alsoRows = own, source = Sources.WHITE_BERYL_BIRTH_LINE)
    }

    /** How the spouses' aspect [force] meets in the single match (WB vol. 1, ch. 23, pp. 355–357). */
    fun matchAspect(force: Force, meeting: MatchMeeting): Reading = Reading(
        key = if (meeting == MatchMeeting.MIDDLING) "reading.MatchAspect.MIDDLING" else "reading.MatchAspect.${force.name}.${meeting.name}",
        source = Sources.WHITE_BERYL_MATCH,
    )

    /** The wife of karma: all four aspects met as mother and son (WB vol. 1, ch. 23, p. 355). */
    fun matchKarma(): Reading = Reading(key = "reading.MatchAspect.KARMA", source = Sources.WHITE_BERYL_MATCH)

    /** The wheel [w] two mewas fall on in the hidden, or with [deeper] the deeper hidden, then the image of its three (WB vol. 1, ch. 23, pp. 357–359). */
    fun matchHidden(w: HiddenWheel, deeper: Boolean = false): Reading = Reading(
        key = "reading.MatchHidden.${w.name}", then = listOf("reading.MatchHidden.${listOf("FIRST", "MIDDLE", "LAST")[w.tier]}"),
        aboutOf = if (deeper) "MatchDeepHidden" else null, source = Sources.WHITE_BERYL_MATCH_HIDDEN,
    )

    /** Point 7's comparison [w] of the two sums (WB vol. 1, ch. 23, p. 359). */
    fun matchSiblings(w: SiblingsWin): Reading =
        Reading(key = "reading.MatchSiblings.${w.name}", source = Sources.WHITE_BERYL_MATCH_SIBLINGS)

    /** Point 7's agreement on the two sums together (WB vol. 1, ch. 23, p. 359). */
    fun matchSiblingsAgree(agree: Boolean): Reading =
        Reading(key = "reading.MatchSiblings.${if (agree) "AGREE" else "DISAGREE"}", source = Sources.WHITE_BERYL_MATCH_SIBLINGS)

    /** The couple's deciding pebble [p] over the bad years (WB vol. 1, ch. 23, pp. 353–354, and the notes). */
    fun badYearPebble(p: BadYearPebble): Reading =
        Reading(key = "reading.BadYearPebble.${p.name}", source = Sources.WHITE_BERYL_MATCH_PEBBLE)

    /**
     * The match together [w] (ROADMAP R4): the kinds of wife read as a whole, in general, and over them the karma
     * reckoning (WB p. 364; the notes, vol. 2, pp. 524 and 526); [remedies] the catalog keys of the rows below whose
     * Remedy rows are gathered into its own.
     */
    fun matchTogether(w: MatchWhole, remedies: List<String>): Reading = Reading(
        key = "reading.MatchTogether.${w.name}", source = Sources.WHITE_BERYL_MATCH_TOGETHER,
        also = listOf(Sources.REMOVING_THE_TARNISH), alsoRows = remedies, listsRites = true,
    )

    /** The kind of spouse [k] an aspect makes (WB vol. 1, ch. 23, p. 355; *Removing the Tarnish*, reply 113). */
    fun spouseKind(k: SpouseKind): Reading =
        Reading(key = "reading.SpouseKind.${k.name}", source = Sources.WHITE_BERYL_SPOUSE_KIND, also = listOf(Sources.REMOVING_THE_TARNISH))

    /** The two destinies' elements [pair] set together, then what all begetting or all cutting pairs share (WB vol. 1, ch. 23, p. 357). */
    fun matchDestiny(pair: Pair<Element, Element>): Reading = Reading(
        key = "reading.MatchDestiny.${pair.first.name}_${pair.second.name}",
        then = when (Forces.kinship(pair.first, pair.second)) {
            Kinship.IDENTITY -> emptyList()
            Kinship.MOTHER, Kinship.SON -> listOf("reading.MatchDestiny.BEGETS")
            Kinship.FRIEND, Kinship.ENEMY -> listOf("reading.MatchDestiny.CUTS")
        },
        source = Sources.WHITE_BERYL_MATCH,
    )

    /** A bad year for marriage [y] a spouse is born in (WB vol. 1, ch. 23, pp. 353–354); the six pairs of harsh years share a text and a rite. */
    fun badYear(y: BadYear): Reading {
        val harsh = if (y.name.startsWith("HARSH_")) listOf("reading.BadYear.HARSH") else emptyList()
        return Reading(key = "reading.BadYear.${y.name}", then = harsh, alsoRows = harsh, source = Sources.WHITE_BERYL_MATCH_YEARS)
    }

    /** Two spouses of the same kind of year [k], not to be joined (WB vol. 1, ch. 23, pp. 351–352). */
    fun matchSameKind(k: PowerYear): Reading = Reading(key = "reading.MatchSameKind.${k.name}", source = Sources.WHITE_BERYL_MATCH_YEARS)

    /** Husband and wife of one year animal [a] (WB vol. 1, ch. 23, p. 353). */
    fun matchSameAnimal(a: Animal): Reading = Reading(key = "reading.MatchSameAnimal.${a.name}", source = Sources.WHITE_BERYL_MATCH_YEARS)

    /** Husband and wife of one element [e] with years of sexes [s] (WB vol. 1, ch. 23, p. 353); null where WB's line is not read. */
    fun matchSameElement(e: Element, s: YearSexes): Reading? = "reading.MatchSameElement.${e.name}_${s.name}".let { k ->
        if (Catalog.textOrNull(k) == null) null else Reading(key = k, source = Sources.WHITE_BERYL_MATCH_YEARS)
    }

    /** The two birth mewas meeting as [m] (WB vol. 1, ch. 23, p. 363). */
    fun matchMewa(m: MatchMewa): Reading = Reading(key = "reading.MatchMewa.${m.name}", source = Sources.WHITE_BERYL_MATCH_MEWA)

    /** The natal trigrams [a] and [b] meeting (WB vol. 1, ch. 23, pp. 361–362): a bad kind, then the pair's own; null where they meet in no kind read. */
    fun matchTrigram(a: Trigram, b: Trigram): Reading? {
        val kind = MatchReckoning.trigramKind(a, b) ?: return null
        val own = when {
            kind == MatchTrigramKind.ONE -> listOf("reading.MatchTrigram.ONE.${a.name}")
            kind.good -> emptyList()
            else -> kind.pair(a, b)!!.let { (x, y) -> listOf("reading.MatchTrigram.${kind.name}.${x.name}_${y.name}") }
        }
        return Reading(key = "reading.MatchTrigram.${kind.name}", then = own, alsoRows = own, source = Sources.WHITE_BERYL_MATCH_TRIGRAM)
    }

    /** The children of the natal trigrams [a] and [b] (WB vol. 1, ch. 23, p. 363); null where WB names no number. */
    fun matchTrigramChildren(a: Trigram, b: Trigram): Reading? = MatchReckoning.trigramChildren(a, b)?.let { (x, y) ->
        Reading(key = "reading.MatchTrigramChildren.${x.name}_${y.name}", source = Sources.WHITE_BERYL_MATCH_TRIGRAM)
    }

    /** One of the eight hand-wavers, born on the natal trigram [t] (WB vol. 1, ch. 23, p. 362). */
    fun matchHandWaver(t: Trigram): Reading =
        Reading(key = "reading.MatchHandWaver.ALL", then = listOf("reading.MatchHandWaver.${t.name}"), source = Sources.WHITE_BERYL_MATCH_TRIGRAM)

    /** A spouse's life force falling on the stage [s] of the other's year: the stage's grade, then its own reading (WB vol. 1, ch. 23, pp. 363–364). */
    fun matchRiseDecline(s: Sector): Reading {
        val grade = when (matchStageGrade(s)) { true -> "BEST"; null -> "MIDDLING"; false -> "BAD" }
        return Reading(key = "reading.MatchRiseDecline.$grade", then = listOf("reading.MatchRiseDecline.${s.name}"), source = Sources.WHITE_BERYL_MATCH_RISE)
    }

    /** A spouse's stage counted from the parent [p], among the good six or not (WB vol. 1, ch. 23, pp. 359–360). */
    fun matchParentStage(p: MatchParent, good: Boolean): Reading =
        Reading(key = "reading.MatchParentStage.${p.name}.${if (good) "GOOD" else "BAD"}", source = Sources.WHITE_BERYL_MATCH_PARENTS)

    /** A bad year by mewa path [y] (WB vol. 1, ch. 23, p. 354). */
    fun mewaPathYear(y: MewaPathYear): Reading = Reading(key = "reading.MewaPathYear.${y.name}", source = Sources.WHITE_BERYL_MATCH_YEARS)

    /** A birth on a natal trigram read one by one [l] (WB vol. 1, ch. 23, p. 362). */
    fun matchTrigramLine(l: MatchTrigramLine): Reading = Reading(key = "reading.MatchTrigramLine.${l.name}", source = Sources.WHITE_BERYL_MATCH_TRIGRAM)

    /** A named list of pairs of year animals [l] (WB vol. 1, ch. 23, pp. 352–353). */
    fun matchPairList(l: PairList): Reading = Reading(key = "reading.MatchPairList.${l.name}", source = Sources.WHITE_BERYL_MATCH_YEARS)

    /** A pair of year animals read one by one [l] (WB vol. 1, ch. 23, pp. 352–353). */
    fun matchPairLine(l: PairLine): Reading = Reading(key = "reading.MatchPairLine.${l.name}", source = Sources.WHITE_BERYL_MATCH_YEARS)

    /** Husband and wife joined in the planet [p] (WB vol. 1, ch. 23, p. 360). */
    fun matchPlanet(p: MatchPlanet): Reading = Reading(key = "reading.MatchPlanet.${p.name}", source = Sources.WHITE_BERYL_MATCH_PLANET)
    /** Point 10 for one pair of birth months or days: they [agree] when they meet as nothing bad. */
    fun matchTime(agree: Boolean): Reading = Reading(key = "reading.MatchTime.${if (agree) "AGREE" else "DISAGREE"}", source = Sources.WHITE_BERYL_MATCH_TIMES)

    /** The *ni sha* reckoning [r] (WB vol. 1, ch. 23, p. 359). */
    fun matchNiSha(r: NiSha): Reading = Reading(key = "reading.MatchNiSha.${r.name}", source = Sources.WHITE_BERYL_MATCH)

    /** The aspect [force] in the stage [sector] of its rise and decline at the birth, then the stage's name (WB vol. 1, ch. 22, pp. 331–333). */
    fun riseDecline(force: Force, sector: Sector): Reading = Reading(
        key = "reading.RiseDecline.${force.name}.${sector.name}", then = listOf("reading.RiseDecline.${sector.name}"),
        source = Sources.WHITE_BERYL_RISE_DECLINE,
    )

    /** The precious pebble [p] white or black (WB vol. 1, ch. 22, p. 262); a speckled one has no reading. */
    fun preciousPebble(p: PreciousPebble, colour: PebbleColour): Reading? = if (colour == PebbleColour.SPECKLED) null else
        Reading(key = "reading.PreciousPebble.${p.name}.${colour.name}", source = Sources.WHITE_BERYL_PRECIOUS)

    /** Whom the birth month bears on (WB vol. 1, ch. 22, p. 348). */
    fun raisingMonth(r: RaisingMonth): Reading = Reading(key = "reading.RaisingMonth.${r.name}", source = Sources.WHITE_BERYL_RAISING)

    /** Whether the birth day makes the child hard or easy to raise (WB vol. 1, ch. 22, p. 348). */
    fun raisingDay(r: RaisingDay): Reading = Reading(key = "reading.RaisingDay.${r.name}", source = Sources.WHITE_BERYL_RAISING)

    /** The births under the natal mewa [natal], 1 to 9 (WB vol. 1, ch. 22, pp. 288–294). */
    fun birthMewa(natal: Int): Reading =
        Reading(key = "reading.BirthMewa.N$natal", source = Sources.WHITE_BERYL_BIRTH_MEWA)

    /** The reading of the triad of birth years whose luck is [luck] (WB vol. 1, ch. 22, pp. 280–281). */
    fun luckTriad(luck: Element): Reading =
        Reading(key = "reading.LuckTriad.${luck.name}", source = Sources.WHITE_BERYL_LUCK_TRIAD)

    /** The reading of a first, middle or last birth year (WB vol. 1, ch. 22, p. 283). */
    fun yearPlace(y: YearPlace): Reading =
        Reading(key = "reading.YearPlace.${y.name}", source = Sources.WHITE_BERYL_YEAR_PLACE)

    /** The reading of the birth year's aspect [cutter] cutting its aspect [cut] (WB vol. 1, ch. 22, pp. 281–282). */
    fun birthCut(cutter: Force, cut: Force): Reading =
        Reading(key = "reading.BirthCut.${cutter.name}_${cut.name}", source = Sources.WHITE_BERYL_CUTS)

    /** A cut of several of the birth year's aspects together (WB vol. 1, ch. 22, pp. 282–283). */
    fun groupCut(g: GroupCut): Reading =
        Reading(key = "reading.GroupCut.${g.name}", source = Sources.WHITE_BERYL_CUTS)

    /** The full reading of a first, middle or last birth year (WB vol. 1, ch. 22, pp. 283–284). */
    fun yearPlaceFull(y: YearPlace): Reading =
        Reading(key = "reading.YearPlaceFull.${y.name}", source = Sources.WHITE_BERYL_YEAR_PLACE)

    /** A reading of the parents' trigrams at the birth (WB vol. 1, ch. 22, p. 326). */
    fun birthOmen(o: BirthOmen): Reading =
        Reading(key = "reading.BirthOmen.${o.name}", source = Sources.WHITE_BERYL_PARENTS_TRIGRAMS)

    /** An obstacle of the year that comes with a spouse's, a parent's or a son's signs (WB vol. 1, ch. 24, pp. 388, 390, 409). */
    fun kinObstacle(o: KinObstacle): Reading =
        Reading(key = "reading.KinObstacle.${o.name}", source = Sources.WHITE_BERYL_KIN_OBSTACLES)

    /** The mewa of each natal group and the year's mewa its readings name (pp. 405–408); a natal mewa of the three whites is "W". */
    val YEAR_MEWA: Map<String, List<String>> = mapOf(
        "2" to listOf("3", "4", "5", "7", "6", "18", "9"),
        "3" to listOf("2", "4", "5", "7", "68", "19"),
        "4" to listOf("2", "3", "4", "5", "7", "18", "69"),
        "5" to listOf("2", "3", "4", "5", "7", "1689"),
        "7" to listOf("2", "3", "4", "5", "7", "1689"),
        "W" to listOf("2", "3", "4", "5", "7", "168", "9"),
        "9" to listOf("2", "3", "4", "5", "7", "168", "9"),
    )

    /** WB's reading of the year's mewa [current] for one born under [natal]; null where it gives none (the natal mewa itself, mostly). */
    fun yearMewa(natal: Int, current: Int): Reading? {
        val group = if (natal in setOf(1, 6, 8)) "W" else "$natal"
        val c = YEAR_MEWA.getValue(group).firstOrNull { "$current" in it } ?: return null
        return yearOfLife("YearMewa", "N$group.C$c")
    }
}
