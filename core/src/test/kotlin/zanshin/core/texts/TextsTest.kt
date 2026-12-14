/* This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/. */

package zanshin.core.texts

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import zanshin.core.kyureki.HasshoGod
import zanshin.core.kyureki.Choku
import zanshin.core.kyureki.Ehou
import zanshin.core.kyureki.KyuSei
import zanshin.core.kyureki.Rokuyo
import zanshin.core.kyureki.Senjitsu
import zanshin.core.kyureki.Shuku
import zanshin.core.kyureki.SolarTerm
import zanshin.core.kyureki.StarRelation
import zanshin.core.kyureki.Zassetsu
import zanshin.core.tibetan.EarthLordCourses
import zanshin.core.tibetan.Animal
import zanshin.core.tibetan.ElementPair
import zanshin.core.tibetan.Karana
import zanshin.core.tibetan.Kinship
import zanshin.core.tibetan.Mansion
import zanshin.core.tibetan.PersonalDay
import zanshin.core.tibetan.PersonalMansion
import zanshin.core.tibetan.OwnDay
import zanshin.core.tibetan.SpecialDay
import zanshin.core.tibetan.TibetanFestival
import zanshin.core.tibetan.Weekday
import zanshin.core.tibetan.Yoga
import zanshin.core.tibetan.YearLord
import zanshin.core.tibetan.YearMonthEarthLords
import zanshin.core.tibetan.YearStanding

/** SPEC §8.1: nothing is shown without a published source. */
class TextsTest {
    private val all = listOf(
        Texts.ROKUYO, Texts.CHOKU, Texts.SHUKU, Texts.KYUSEI, Texts.SENJITSU, Texts.ZASSETSU, Texts.SOLAR_TERM, Texts.EHOU, Texts.YEAR_GOD,
        Texts.ELEMENT_PAIR, Texts.SPECIAL_DAY, Texts.TIBETAN_FESTIVAL, Texts.PERSONAL_DAY, Texts.KIGAKU, Texts.PEBBLES,
        Texts.MANSION, Texts.ELECTIONAL_WEEKDAY, Texts.ELECTIONAL_DATE, Texts.ELECTIONAL_ANIMAL, Texts.ELECTIONAL_TRIGRAM,
        Texts.YOGA, Texts.KARANA, Texts.PERSONAL_MANSION, Texts.WEEKDAY, Texts.TRIGRAM, Texts.GREAT_COMBINATION, Texts.COMBINATION_DAY, Texts.GTSUG_LAG_DAY, Texts.RAHU, Texts.RAHU_GENERAL, Texts.EARTH_LORD, Texts.BLA_MKHYEN,
        Texts.OWN_DAY, Texts.GREAT_BLACK_DAY, Texts.RAHU_SEASON,
    ).flatMap { it.values } + Texts.KONJIN + Texts.TENICHI + Texts.DUS_SBYOR.values.map { it.second } + Texts.ELECTIONAL_MONTH_DATE.values +
        Texts.HAIRCUT + Texts.HAIRCUT_LIST + Texts.LUNAR_DATE + Texts.BURNING_DATE + Texts.risingDate(Weekday.SATURDAY, Animal.DOG) +
        Texts.DATE_SME_BA.values + Texts.TWELVE_LINK.values + Texts.HUNDRED_FEET.values + Texts.SPEAR.values + Texts.GREAT_SPEAR.values + Texts.HOUR_EARTH_LORDS.values + Texts.BLACK_HOUR + Texts.HOUR_BLA_MKHYEN.values + Texts.HOUR_SA_RGYAL.values + Texts.HOUR_GNAM_KHYI.values + Texts.HOUR_HIDDEN.values +
        Texts.HOUR_WORKS.values + Texts.ROUGH_TIME + Texts.OWN_YEAR_HOUR + Texts.HOUR_OVER_DAY +
        // The earth lords that move by date: a reading for every course on every day it can fall.
        (1..12).flatMap { m -> (1..30).flatMap { d -> Animal.entries.flatMap { a -> EarthLordCourses.of(m, d, a).map(Texts::earthLord) } } }.distinct() +
        // The year's and the month's earth lords: every lord in every year of a sixty and every month's animal.
        (1984 until 2044).flatMap { y -> YearLord.entries.mapNotNull { l -> YearMonthEarthLords.seats(l, y).takeIf { it.isNotEmpty() }?.let { LordTexts.year(YearStanding(l, y, java.time.LocalDate.of(y - 1, 12, 21), it)) } } } +
        Animal.entries.flatMap { m -> YearMonthEarthLords.month(m).map(LordTexts::month) }

    @Test
    fun `every annotation has a sourced reading`() {
        fun <E : Enum<E>> complete(entries: List<E>, map: Map<E, Reading>) =
            assertEquals(entries.toSet(), map.keys, "missing readings")
        complete(Rokuyo.entries, Texts.ROKUYO)
        complete(Choku.entries, Texts.CHOKU)
        complete(Shuku.entries, Texts.SHUKU)
        complete(KyuSei.entries, Texts.KYUSEI)
        complete(Senjitsu.entries, Texts.SENJITSU)
        complete(Zassetsu.entries, Texts.ZASSETSU)
        complete(SolarTerm.entries, Texts.SOLAR_TERM)
        complete(HasshoGod.entries, Texts.YEAR_GOD)
        complete(Ehou.entries, Texts.EHOU)
        complete(ElementPair.entries, Texts.ELEMENT_PAIR)
        complete(SpecialDay.entries, Texts.SPECIAL_DAY)
        complete(TibetanFestival.entries, Texts.TIBETAN_FESTIVAL)
        complete(PersonalDay.entries, Texts.PERSONAL_DAY)
        complete(StarRelation.entries, Texts.KIGAKU)
        complete(Kinship.entries, Texts.PEBBLES)
        complete(Mansion.entries, Texts.MANSION)
        complete(Yoga.entries, Texts.YOGA)
        assertEquals(Yoga.entries.toSet(), Texts.YOGA_TONE.keys)
        complete(Karana.entries, Texts.KARANA)
        complete(PersonalMansion.entries, Texts.PERSONAL_MANSION)
        complete(OwnDay.entries, Texts.OWN_DAY)
        complete(Weekday.entries, Texts.WEEKDAY)
        assertEquals(30, Texts.LUNAR_DATE.size)
        assertEquals(30, Texts.HAIRCUT.size)
        (1..30).forEach { assertNotEquals("HairDate.$it", Texts.hairDate(it), "hair date $it in the catalog") }

        for (r in all) {
            for (s in listOf(r.source) + r.also) assertTrue(s.url.startsWith("http"), "source of \"${r.summary}\"")
            // The activity lists of a factor they do not name hold nothing; the weighing reads them, no sheet shows them.
            if (r.key.startsWith("reading.Electional.")) continue
            assertTrue(r.summary.isNotBlank() || r.good.isNotEmpty() || r.avoid.isNotEmpty(), "empty reading from ${r.source.title}")
        }
    }

    /** ROADMAP R1: every "good for" and "avoid" wording names an activity or a time of day, not both. */
    @Test
    fun `every listed wording maps to an activity or a time of day`() {
        val wordings = all.flatMap { it.goodKeys + it.avoidKeys }.toSet()
        for (w in wordings) {
            val kinds = listOfNotNull(Activities.BY_WORDING[w], Activities.TIMES[w])
            assertEquals(1, kinds.size, "\"$w\" must map to exactly one of activities or times")
        }
        assertEquals(wordings, Activities.BY_WORDING.keys + Activities.TIMES.keys, "wordings no reading uses")
        assertEquals(Activity.entries.toSet(), Activities.BY_WORDING.values.flatten().toSet(), "activities no wording names")
    }

    @Test
    fun `Rahu's course is read on every date, the detailed course where it has one`() {
        // The detailed course names sixteen dates; the general course, with no lists, the other fourteen.
        assertEquals((1..30).toSet(), Texts.RAHU.keys + Texts.RAHU_GENERAL.keys)
        assertTrue(Texts.RAHU.keys.none { it in Texts.RAHU_GENERAL })
        assertEquals(listOf(2, 3, 5, 7, 9, 10, 13, 16, 19, 20, 23, 26, 28, 30), Texts.RAHU_GENERAL.keys.sorted())
        assertTrue(Texts.RAHU_GENERAL.values.all { it.goodKeys.isEmpty() && it.avoidKeys.isEmpty() })
    }

    /** P. 322 on the Zhol print: «ཚེ་སྒྲུབ», not the machine's «ཚེ་སྣུབ» (claims/wb-p322-tshe-sgrub-anuradha.md). */
    @Test
    fun `Anuradha's good list has rites for long life`() {
        assertTrue("rites_for_long_life" in MansionVerses.LISTS.getValue(Mansion.ANURADHA).first)
    }
}
