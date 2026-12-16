/* This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/. */

package zanshin.core.texts

import zanshin.core.tibetan.DepartureFinding
import zanshin.core.tibetan.DeparturePart

/**
 * The readings of the bride's departure (ROADMAP P3, SPEC §5.9.3; WB vol. 1, ch. 23, pp. 365–377,
 * docs/sources/marriage.md): one reading per finding, its paragraph `reading.Departure.<PART>.<case>`, its *Remedy* row
 * beside it or shared by its part (`reading.Departure.<PART>.remedy`), its *How it falls* the engine's line. An earth
 * lord the departure names reads what ch. 23 says of it (`reading.Departure.EARTH_LORDS.<lord>`), with the lord's own
 * reading's rows after it. What several cases share is written once (SPEC §8.1, rule 5): a class's text the case
 * follows ([composed]), and the line under the part's name ([about]).
 */
object DepartureTexts {
    private const val ROOT = "reading.Departure."

    fun reading(f: DepartureFinding): Reading {
        val entry = f.note ?: f.reading
        val case = entry.removePrefix(ROOT)
        val text = composed(f, case)
        val key = ROOT + text.first()
        val rows = listOfNotNull(entry, f.reading, f.remedy?.removeSuffix(".remedy"), SAME_REMEDY[case]?.let { ROOT + it })
        return Reading(
            source = Sources.WHITE_BERYL_DEPARTURE,
            key = key,
            arg = MANSION_CASE.find(case)?.let { "Mansion.${it.groupValues[1]}.sanskrit" }?.takeIf { key != entry },
            then = text.drop(1).map { ROOT + it },
            aboutOf = "Departure.${about(case)}",
            falls = listOfNotNull(f.falls),
            alsoRows = rows.distinct() - key,
        )
    }

    /** The part's name, `DeparturePart.<PART>`. */
    fun part(p: DeparturePart): String = gloss(p)

    /** The texts of the paragraph, in order: the case's own alone, or with the class it shares. */
    private fun composed(f: DepartureFinding, case: String): List<String> {
        fun under(prefix: String) = case.startsWith("$prefix.")
        val last = case.substringAfterLast('.')
        return when {
            under("KHAM_YU") -> listOf("${case.substringBeforeLast('.')}.${f.tone.name}")
            under("TRIGRAM.SAME") -> listOf("TRIGRAM.SAME", case)
            under("MEWA.OBSTACLE") -> listOf("MEWA.OBSTACLE", case)
            under("YEAR.LOG_MEN") && last != "GAIN" -> listOf(case, "YEAR.LOG_MEN.BAD")
            under("YEAR.FLOURISH") -> listOf(case, "YEAR.FLOURISH")
            under("YEAR.AGE") -> listOf("YEAR.AGE", case)
            under("MANSION.GOOD") -> listOf("MANSION.GOOD")
            under("MANSION") && last in JOININGS -> listOf("MANSION.JOINING", case)
            under("MANSION") && last != "BIRTH_MANSION" && last != "BURNING" -> listOf("MANSION.BAD", case)
            under("HOUR") && last in BAD_HOURS -> listOf("HOUR.BAD", case)
            under("DIRECTION.MEWA") -> listOf(case, "DIRECTION.MEWA.${f.tone.name}")
            under("EARTH_LORDS") && last == "HAL_KHYI" -> listOf(case, "EARTH_LORDS.DOG")
            else -> listOf(case)
        }
    }

    /** Whose line stands under the part's name, `about.Departure.<…>`: the part's, or that of a check within it. */
    private fun about(case: String): String = when {
        case.startsWith("MEWA.GOD.") || case.startsWith("MEWA.MEETING.") -> "MEWA_GOD"
        case.startsWith("YEAR.LOG_MEN") -> "YEAR_LOG_MEN"
        case.startsWith("YEAR.SECTOR.") || case.startsWith("YEAR.FLOURISH.") -> "YEAR_STAGE"
        case.startsWith("DIRECTION.MEWA.") -> "DIRECTION_MEWA"
        case.startsWith("EARTH_LORDS.EarthLord.") || case == "EARTH_LORDS.GreatBlackDay" -> "EARTH_DAYS"
        else -> case.substringBefore('.')
    }

    /** The bad joinings of weekday and mansion, and the hours that go badly whatever their element. */
    private val JOININGS = setOf("BDUD_NYI", "CHI_SBYOR", "MI_PHROD_NYI", "MI_MTHUN_NYI", "JIG_NYI")
    private val BAD_HOURS = setOf("SEVENTH", "FOUR_EXECUTIONER", "GRAVE")

    /** A mansion of the moon, whose name fills its class's text. */
    private val MANSION_CASE = Regex("^MANSION\\.(?:GOOD\\.)?([A-Z]+)$")

    /** The cases WB gives one remedy with another, whose row is written once. */
    private val SAME_REMEDY = mapOf(
        "MONTH.COUNT.7" to "MONTH.COUNT.1",
        "MONTH.BIRTH_SEVENTH" to "MONTH.BIRTH_MONTH",
        "MONTH.LINE_CUT_MONTH" to "MONTH.RUIN_MONTH",
        "EARTH_LORDS.MonthLord.HAL_KHYI" to "EARTH_LORDS.YearLord.HAL_KHYI",
        "EARTH_LORDS.EarthLord.GNAM_KHYI" to "SKY_DOG.FOOD",
    )
}
