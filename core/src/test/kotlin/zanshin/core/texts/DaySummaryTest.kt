/* This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/. */

package zanshin.core.texts

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import zanshin.core.kyureki.KyuSei
import zanshin.core.kyureki.Kyureki
import zanshin.core.kyureki.Rekichu
import zanshin.core.kyureki.Rokuyo
import zanshin.core.kyureki.Tone
import zanshin.core.tibetan.Animal
import zanshin.core.tibetan.CombinationDay
import zanshin.core.tibetan.Electional
import zanshin.core.tibetan.Mansion
import zanshin.core.tibetan.TibetanCalendar
import zanshin.core.tibetan.ZodiacSign
import zanshin.core.tibetan.nectarHours
import zanshin.core.tibetan.risingSign
import zanshin.core.tibetan.ownDays
import zanshin.core.tibetan.personalDay
import zanshin.core.tibetan.personalMansions
import java.time.LocalDate

/** ROADMAP R3: the summary lists only what the readings state, and keeps both sides of a disagreement. */
class DaySummaryTest {
    @Test
    fun `every listed activity is named by the annotations it cites`() {
        var date = LocalDate.of(2026, 1, 1)
        var disputedDays = 0
        while (date.year == 2026) {
            val rk = Rekichu.of(date)
            val s = DaySummary.of(Kyureki.of(date), rk, KyuSei.IPPAKU)
            assertEquals(rk.mark, s.mark, "$date")
            for (n in s.activities) {
                assertTrue(n.good.isNotEmpty() || n.avoid.isNotEmpty(), "$date ${n.activity}")
                n.good.forEach { assertTrue(n.activity in Activities.of(it.reading!!.goodKeys), "$date ${n.activity} ${it.kanji}") }
                n.avoid.forEach { assertTrue(n.activity in Activities.of(it.reading!!.avoidKeys), "$date ${n.activity} ${it.kanji}") }
                assertEquals(n.good.isNotEmpty() && n.avoid.isNotEmpty(), n.disputed)
            }
            // A held mansion names its works to avoid only (the 暦林問答集 §64).
            val held = s.held.map { it.kanji }.toSet()
            assertEquals(!rk.goodByStemAndBranch && Texts.SHUKU[rk.shuku]!!.goodKeys.isNotEmpty(), held.isNotEmpty(), "$date")
            val named = s.byTone.values.flatten().flatMap { e ->
                e.reading?.let { (if (e.kanji in held) emptyList() else Activities.of(it.goodKeys)) + Activities.of(it.avoidKeys) }.orEmpty()
            }.toSet()
            assertEquals(named, s.activities.map { it.activity }.toSet(), "$date: activities left out")
            val aside = s.setAside.values.flatten()
            assertEquals(rk.setAside.size, aside.size, "$date")
            assertTrue(aside.none { it in s.byTone.values.flatten() }, "$date: a set-aside annotation still counted")
            if (s.activities.any { it.disputed }) disputedDays++
            date = date.plusDays(1)
        }
        // Annotations disagree often enough that hiding either side would change the picture.
        assertTrue(disputedDays > 0)
    }

    @Test
    fun `every family is drawn for some activity`() {
        assertEquals(ActivityFamily.entries.toSet(), Activity.entries.map { it.family }.toSet())
    }

    @Test
    fun `the summary line shows the families of 23 October 2026`() {
        val date = LocalDate.of(2026, 10, 23)
        val s = DaySummary.of(Kyureki.of(date), Rekichu.of(date))
        // 先負, 成, 牛宿, 一粒万倍日, 大明日, 母倉日, 三隣亡, 大犯土: 9 named good, 12 to avoid, building both ways;
        // 成 by the 暦林問答集 §22 names offering rites, building, moving house, weddings, setting out and cutting clothes
        // (D8). 三隣亡 and 大犯土 leave stem and branch not good, so 牛宿's own lists do not count (the 暦林問答集 §64).
        assertEquals(listOf("牛宿"), s.held.map { it.kanji })
        assertEquals(9, s.good.size)
        assertEquals(12, s.avoid.size)
        assertEquals(
            listOf(ActivityFamily.EVERYTHING, ActivityFamily.WEDDING, ActivityFamily.JOURNEY, ActivityFamily.MOVING_HOUSE,
                ActivityFamily.BUILDING, ActivityFamily.BEGINNING, ActivityFamily.SHRINE, ActivityFamily.CLOTHES, ActivityFamily.CONDUCT),
            s.goodFamilies,
        )
        assertEquals(
            listOf(ActivityFamily.BUILDING, ActivityFamily.EARTH, ActivityFamily.WELL, ActivityFamily.FIELD, ActivityFamily.DISPUTE, ActivityFamily.CONDUCT),
            s.avoidFamilies,
        )
        assertEquals(setOf(ActivityFamily.BUILDING), s.disputedFamilies)
    }

    @Test
    fun `the 旧暦 line takes four families a side, a side's spare places to the other`() {
        val busy = LocalDate.of(2026, 10, 23).let { DaySummary.of(Kyureki.of(it), Rekichu.of(it)) }
        // Nine good and six to avoid: four each, in family order.
        assertEquals(
            listOf(ActivityFamily.EVERYTHING, ActivityFamily.WEDDING, ActivityFamily.JOURNEY, ActivityFamily.MOVING_HOUSE) to
                listOf(ActivityFamily.BUILDING, ActivityFamily.EARTH, ActivityFamily.WELL, ActivityFamily.FIELD),
            busy.familyRow(),
        )
        // Over a year: no place left empty while a side has more, each side the first of its families.
        var date = LocalDate.of(2026, 1, 1)
        while (date.year == 2026) {
            val s = DaySummary.of(Kyureki.of(date), Rekichu.of(date))
            val (good, avoid) = s.familyRow()
            assertTrue(good.size + avoid.size <= DaySummary.ROW_SLOTS, "$date")
            assertEquals(minOf(DaySummary.ROW_SLOTS, s.goodFamilies.size + s.avoidFamilies.size), good.size + avoid.size, "$date: a place left empty")
            assertEquals(s.goodFamilies.take(good.size), good, "$date")
            assertEquals(s.avoidFamilies.take(avoid.size), avoid, "$date")
            date = date.plusDays(1)
        }
    }

    @Test
    fun `the black day of 5 February 2026 counts no other lower-band note`() {
        val date = LocalDate.of(2026, 2, 5)
        val s = DaySummary.of(Kyureki.of(date), Rekichu.of(date))
        assertEquals(listOf("大明日", "天恩日", "復日"), s.setAside.entries.single { it.key.kanji == "受死日" }.value.map { it.kanji })
        val counted = s.byTone.values.flatten().map { it.kanji }
        assertTrue("受死日" in counted)
        assertTrue(listOf("大明日", "天恩日", "復日").none { it in counted }, "$counted")
    }

    @Test
    fun `the Tibetan day of 1 November 2026, weighed`() {
        // Sunday with Ārdrā: the raven and fire with water, both unlucky, are the day's result (WB p. 333, SPEC §5.12).
        val s = DaySummary.of(TibetanCalendar.of(LocalDate.of(2026, 11, 1)))
        assertVerdict(s, Tone.BAD, VerdictBy.COMBINATION, DayFactor.GREAT_COMBINATION, "Raven", "Fire – Water")
        // The trigram has no tone of its own and is not among the factors of the day's tone.
        assertEquals(listOf("Raven", "Fire – Water", "Viṣṭi"), s.byTone.getValue(Tone.BAD).map { it.kanji })
        assertEquals(setOf(Tone.BAD), s.byTone.keys)
        // Funerals: every factor that names them avoids them, the 22nd with the White Beryl's chapter 34 (p. 414);
        // the trigram's list stands beside them, and the pig's results in the White Beryl (vol. 2, p. 358).
        assertEquals(listOf("Sunday", "Ārdrā", "day 22", "Pig", "Khon"), s.activities.single { it.activity == Activity.FUNERALS }.avoid.map { it.kanji })
        // Destroying: the element pair, the death combination, names it good itself, and the others that agree
        // stand beside it. Rāhu's autumn course (fierce work good on the 22nd, WB p. 239) is not among them: its
        // chapter counts the Chinese seasons, in which the 9th month is mid-winter. Khon on the date is good for
        // suppressing (WB ch. 33, p. 365; ROADMAP O13).
        assertEquals(listOf("Fire – Water", "Ārdrā", "day 22", "Viṣṭi", "Khon"), s.activities.single { it.activity == Activity.DESTROYING }.good.map { it.kanji })
        // The bad combination makes the day unlucky, but does not decide works it does not name: bathing, which
        // Sunday, Ārdrā and the 22nd name good, stays good.
        assertEquals(listOf("Sunday", "Ārdrā", "day 22"), s.activities.single { it.activity == Activity.BATHING }.good.map { it.kanji })
        // Study: Rāhu, Sunday and Ārdrā name it good, the pig to avoid; Rāhu, the strongest, decides. The 22nd names
        // it both ways (learning writing, astrology and crafts good; study to avoid) and says nothing.
        val study = s.activities.single { it.activity == Activity.STUDY }
        assertEquals(listOf("Rāhu", "Sunday", "Ārdrā"), study.good.map { it.kanji })
        assertEquals(listOf("Pig"), study.outweighed.map { it.kanji })
    }

    @Test
    fun `where the combinations disagree, the strongest factor decides`() {
        // 28 January 2026: Wednesday with Kṛttikā is grub (lucky) but fire with water (unlucky). Wednesday, the special
        // days (the demon king and a day of accomplishment, one voice), Gara and Śubha are lucky; the 10th is not.
        // Wednesday, the strongest with a tone, decides (WB vol. 2, p. 376: by strength, not by number).
        val s = DaySummary.of(TibetanCalendar.of(LocalDate.of(2026, 1, 28)))
        assertVerdict(s, Tone.GOOD, VerdictBy.STRONGEST, DayFactor.WEEKDAY, "Wednesday")
        assertEquals(listOf("Wednesday", "Demon king", "Day of accomplishment", "Gara", "Śubha"), s.byTone.getValue(Tone.GOOD).map { it.kanji })
        // An activity goes the same way: building, which Wednesday names good, is avoided by Kṛttikā, the 10th and the
        // snake, and zon on the date avoids setting up a hand-mill (WB ch. 33, ROADMAP O13); weaker factors do not
        // outweigh the planet.
        val building = s.activities.single { it.activity == Activity.BUILDING }
        assertEquals(listOf("Wednesday"), building.good.map { it.kanji })
        assertEquals(listOf("Kṛttikā", "day 10", "Snake", "Zon"), building.outweighed.map { it.kanji })
    }

    @Test
    fun `special days that disagree say nothing`() {
        // 18 January 2026: Sunday with Mūla, grub but fire with water; the demon king and a day of accomplishment
        // are lucky, the Rdo rje gtsug lag makes it a day of discord too, so the special days take no side.
        // Sunday is mixed and the 30th unlucky; Catuṣpada and Dhruva are lucky, but the date is stronger than both.
        val day = TibetanCalendar.of(LocalDate.of(2026, 1, 18))
        assertEquals(listOf(CombinationDay.MI_MTHUN_NYI), day.gtsugLagDays)
        val s = DaySummary.of(day)
        assertVerdict(s, Tone.BAD, VerdictBy.STRONGEST, DayFactor.LUNAR_DATE, "day 30")
        assertEquals(listOf("day 30"), s.byTone.getValue(Tone.BAD).map { it.kanji })
    }

    @Test
    fun `as many on each side, the strongest still decides`() {
        // 19 May 2026: Tuesday with Rohiṇī, rtag myos (lucky) but earth with fire (unlucky). Tuesday and Atigaṇḍa are
        // unlucky, the 3rd and Taitila lucky: Tuesday, the strongest of them, decides.
        val s = DaySummary.of(TibetanCalendar.of(LocalDate.of(2026, 5, 19)))
        assertVerdict(s, Tone.BAD, VerdictBy.STRONGEST, DayFactor.WEEKDAY, "Tuesday")
        assertEquals(listOf("Tuesday", "Atigaṇḍa"), s.byTone.getValue(Tone.BAD).map { it.kanji })
        // Two that disagree on a work: the planet leads the mansion (the kun phan me long's rule 2).
        val pillars = s.activities.single { it.activity == Activity.CONSECRATION }
        // The 3rd, a waxing date, is good for consecration in the White Beryl's chapter 34 (p. 419), and outweighed too.
        // The day's link, the sense sources, is bad for consecration in the lists (box 49) and stands with Tuesday.
        assertEquals(listOf("Tuesday", "Sense sources"), pillars.avoid.map { it.kanji })
        assertEquals(listOf("Rohiṇī", "day 3"), pillars.outweighed.map { it.kanji })
    }

    @Test
    fun `every Tibetan activity is weighed as the day is`() {
        val rank = DayFactor.entries.map { it.english }
        var date = LocalDate.of(2026, 1, 1)
        while (date.year == 2026) {
            val day = TibetanCalendar.of(date)
            val s = DaySummary.of(day)
            val verdict = s.verdict!!
            assertTrue(s.disputedFamilies.isEmpty(), "$date")
            assertEquals(setOf(verdict.tone), s.byTone.keys, "$date: only the day's tone is listed")
            val pair = Texts.ELEMENT_PAIR.getValue(day.elementPair)
            for (n in s.activities) {
                val side = n.good + n.avoid
                assertTrue(n.good.isEmpty() || n.avoid.isEmpty(), "$date ${n.activity}")
                assertEquals(side.sortedBy { rank.indexOf(it.english) }, side, "$date ${n.activity}: rank order")
                // A work the element pair names goes its way, whatever the others say.
                if (n.activity in Activities.of(pair.goodKeys)) {
                    assertTrue(n.good.any { it.english == DayFactor.ELEMENT_PAIR.english }, "$date ${n.activity}: the pair names it")
                }
            }
            date = date.plusDays(1)
        }
    }

    @Test
    fun `the deciding factor is the strongest on the day's side`() {
        // ROADMAP U2: the voice named as deciding leads the voices on the day's side, and none stronger takes the
        // other side; where the combination decides, its two parts agree.
        val counts = sortedMapOf<DayFactor, Int>()
        var date = LocalDate.of(2000, 1, 1)
        while (date.year < 2050) {
            val s = DaySummary.of(TibetanCalendar.of(date))
            val v = s.verdict!!
            assertEquals(v.deciding, s.byTone.getValue(v.tone).take(v.deciding.size), "$date")
            assertTrue(v.deciding.all { it.tone == v.tone }, "$date")
            assertEquals(v.by == VerdictBy.COMBINATION, v.factor == DayFactor.GREAT_COMBINATION, "$date")
            if (v.factor == DayFactor.GREAT_COMBINATION) assertEquals(2, v.deciding.size, "$date")
            counts.merge(v.factor, 1, Int::plus)
            date = date.plusDays(1)
        }
        // The yoga never decides in these years: the date or the karaṇa before it always has a tone.
        assertEquals(
            mapOf(
                DayFactor.GREAT_COMBINATION to 9672,
                DayFactor.WEEKDAY to 7708,
                DayFactor.COMBINATION_DAY to 568,
                DayFactor.LUNAR_DATE to 292,
                DayFactor.KARANA to 23,
            ),
            counts,
        )
    }

    @Test
    fun `the counts beside the Tibetan line`() {
        // The row's counts (ROADMAP T2.7): every work on one side, so they add up to the day's works.
        val s = DaySummary.of(TibetanCalendar.of(LocalDate.of(2026, 11, 1)))
        assertEquals(58 to 38, s.good.size to s.avoid.size)
        // Days whose lists run against their tone, more than twice as many works on the other side (SPEC §5.12).
        var date = LocalDate.of(2000, 1, 1)
        var against = 0
        var byCombination = 0
        var days = 0
        while (date.year < 2050) {
            val d = DaySummary.of(TibetanCalendar.of(date))
            days++
            if (d.verdict!!.by == VerdictBy.COMBINATION) byCombination++
            val (with, other) = if (d.verdict!!.tone == Tone.GOOD) d.good.size to d.avoid.size else d.avoid.size to d.good.size
            assertEquals(d.activities.size, with + other, "$date")
            if (d.againstTone != null) {
                against++
                assertEquals(other, d.againstTone, "$date")
            }
            assertEquals(other > 2 * with, d.againstTone != null, "$date")
            date = date.plusDays(1)
        }
        // 2082 before Rāhu's course among the earth lords (ROADMAP T2.13) put its lists in his tier, 2067 before
        // the White Beryl's results of the day animals joined the nyi ma's lists (T2.24), 2018 before the mewa and
        // the link joined the trigram's voice (T2.25), 2006 before the White Beryl's days of the twelve links joined the
        // link's lists (T2.27), 2047 before making new clothes was told apart from putting them on, and sewing tents
        // from both, 1946 before the corrections from the readings (T2.28), 1945 before the councils' bad date was read
        // ༢༢ on the scan, 1947 before trade's dates, good for buying or for selling, went to neither side, 1955 before the
        // sme ba of funerals and of suppressing the sri were read again, 1956 before ch. 35's times to beware for
        // learning joined (O14), 1942 before the White Beryl's lists for the trigram and sme ba on the date (O13).
        assertEquals(1892, against)
        // The page's examples (ROADMAP U24): an unlucky day with 84 works good and 10 to avoid; 21 December 2026, unlucky
        // too, with 62 and 33, which runs against its tone only in the hours whose period turns more works good; and a
        // day that keeps to its tone.
        assertEquals(84, DaySummary.of(TibetanCalendar.of(LocalDate.of(2026, 12, 18))).againstTone)
        assertEquals(null, DaySummary.of(TibetanCalendar.of(LocalDate.of(2026, 12, 21))).againstTone)
        assertEquals(null, DaySummary.of(TibetanCalendar.of(LocalDate.of(2026, 10, 2))).againstTone)
        assertEquals(18263 to 9672, days to byCombination)
    }

    @Test
    fun `the Tibetan line of 1 November 2026 shows the heaviest works`() {
        val s = DaySummary.of(TibetanCalendar.of(LocalDate.of(2026, 11, 1)))
        val (good, avoid) = s.row()
        // Crafts and astrology first; then destroying: the element pair (10), Ārdrā (7), the 22nd (5), Viṣṭi (4)
        // and khon (1, WB ch. 33); and killing, which Ārdrā's verse names good with the pair and Viṣṭi.
        assertEquals(listOf(29, 29, 27), good.take(3).map { it.weight })
        assertEquals(
            listOf(ActivityFamily.BUILDING, ActivityFamily.LEARNING, ActivityFamily.DESTROYING, ActivityFamily.BLADE),
            good.map { it.activity.family },
        )
        assertEquals(
            listOf(ActivityFamily.WEDDING, ActivityFamily.FUNERAL, ActivityFamily.DISPUTE, ActivityFamily.SACRED),
            avoid.map { it.activity.family },
        )
    }

    @Test
    fun `the day animal speaks with the White Beryl's results`() {
        fun decided(date: LocalDate, work: Activity): Pair<Tone, List<String>> {
            val s = DaySummary.of(TibetanCalendar.of(date))
            val n = s.activities.single { it.activity == work }
            assertEquals(DayFactor.DAY_ANIMAL, n.decider, "$date $work")
            return s.sideOf(work)!!.first to (n.good + n.avoid).map { it.kanji }
        }
        // 4 October 2026, a horse day: its results name seeking friends good (WB vol. 2, p. 357), and so does the day's
        // link, feeling, meeting friends (p. 354).
        assertEquals(Tone.GOOD to listOf("Horse", "Feeling"), decided(LocalDate.of(2026, 10, 4), Activity.FRIENDSHIP))
        // 3 October 2026, a snake day: cutting forests is to be avoided (p. 357).
        assertEquals(Tone.BAD to listOf("Snake"), decided(LocalDate.of(2026, 10, 3), Activity.FELLING_TREES))
        // 7 October 2026, a dog day: feasts are good by the activity lists, of which the dog's results say nothing.
        assertEquals(Tone.GOOD to listOf("Dog"), decided(LocalDate.of(2026, 10, 7), Activity.FEASTS))
        // 6 December 2026, a pig day: the lists avoid suppressing the sri, the pig's results name it good (p. 358),
        // and the White Beryl, above them, decides.
        assertTrue("suppressing_sri" in Electional.bad { Animal.PIG in it.animals })
        assertEquals(Tone.GOOD to listOf("Pig", "Gin"), decided(LocalDate.of(2026, 12, 6), Activity.SUPPRESSING_SRI))
    }

    @Test
    fun `the mansion speaks with the White Beryl's verse`() {
        // 1 November 2026, Ārdrā: its verse names killing and cutting good (WB vol. 2, p. 316), with the element pair and Viṣṭi.
        val ardra = DaySummary.of(TibetanCalendar.of(LocalDate.of(2026, 11, 1)))
        assertEquals(listOf("Fire – Water", "Ārdrā", "Viṣṭi"), ardra.activities.single { it.activity == Activity.KILLING }.good.map { it.kanji })
        // 28 January 2026, Kṛttikā: its verse avoids war and raids (p. 314); Wednesday and the snake (chapter 34, p. 421)
        // agree. The demon king, weaker than both, is outweighed, and so are the Zon trigram, good for military training
        // in the box's good column (KP box 53, O1), and the day's link, the sense sources, which names taking a town
        // good (p. 353).
        val krittika = DaySummary.of(TibetanCalendar.of(LocalDate.of(2026, 1, 28)))
        val war = krittika.activities.single { it.activity == Activity.WAR }
        assertEquals(listOf("Wednesday", "Kṛttikā", "Snake"), war.avoid.map { it.kanji })
        assertEquals(listOf("Demon king", "Zon", "Sense sources"), war.outweighed.map { it.kanji })
        assertEquals(listOf("Wednesday", "Kṛttikā", "Snake"), krittika.activities.single { it.activity == Activity.ROBBERY }.avoid.map { it.kanji })
        // The Zhol print reads «དྲ་གྱོན», cutting and wearing new clothes, where the 1996 edition sets «དྲ་གྱོད» (docs/sources/mansion-verses.md).
        val verse = Texts.MANSION.getValue(Mansion.KRITTIKA)
        assertTrue("cutting_and_wearing_new_clothes" in verse.avoidKeys && "disputes" !in verse.avoidKeys)
    }

    @Test
    fun `the Tibetan line shows each family once, heaviest first`() {
        var date = LocalDate.of(2026, 1, 1)
        while (date.year == 2026) {
            val s = DaySummary.of(TibetanCalendar.of(date))
            val (good, avoid) = s.row()
            val families = (good + avoid).map { it.activity.family }
            assertEquals(families.distinct(), families, "$date: a family twice")
            assertTrue(families.size <= DaySummary.ROW_SLOTS, "$date")
            assertTrue(good.all { it.good.isNotEmpty() } && avoid.all { it.avoid.isNotEmpty() }, "$date: a work on the wrong side")
            for (side in listOf(good, avoid)) assertEquals(side.sortedByDescending { it.weight }, side, "$date: heaviest first")
            // Half the places each, unless a side has fewer families to show.
            val goodFamilies = s.good.map { it.activity.family }.toSet()
            val avoidFamilies = s.avoid.map { it.activity.family }.toSet()
            if (goodFamilies.size >= 8 && avoidFamilies.size >= 8) assertEquals(4 to 4, good.size to avoid.size, "$date")
            // A family left out of a side weighs no more there than the lightest shown on it.
            for ((side, notes) in listOf(good to s.good, avoid to s.avoid)) {
                if (side.size < 4) continue
                val shown = families.toSet()
                val left = notes.filter { it.activity.family !in shown }.maxOfOrNull { it.weight } ?: continue
                assertTrue(left <= side.last().weight, "$date: ${side.last().activity} shown before a heavier work")
            }
            date = date.plusDays(1)
        }
    }

    @Test
    fun `haircuts are weighed on every day, so the haircut row has a side`() {
        // The Almanac's Haircut row shows this side and the factor that decides it (ROADMAP T2.1).
        var date = LocalDate.of(2000, 1, 1)
        while (date.year < 2050) {
            val s = DaySummary.of(TibetanCalendar.of(date))
            val n = s.activities.singleOrNull { it.activity == Activity.HAIRCUTS }
            assertTrue(n != null && (n.good.isEmpty() != n.avoid.isEmpty()), "$date: haircuts not weighed")
            assertEquals(if (n!!.good.isNotEmpty()) Tone.GOOD to n.good else Tone.BAD to n.avoid, s.sideOf(Activity.HAIRCUTS), "$date")
            date = date.plusDays(1)
        }
        // 1 January 2026, the 13th, a Thursday: FPMT's day is good, Thursday's lists avoid haircuts and decide.
        val (tone, standing) = DaySummary.of(TibetanCalendar.of(LocalDate.of(2026, 1, 1))).sideOf(Activity.HAIRCUTS)!!
        assertEquals(Tone.BAD, tone)
        assertEquals("Thursday", standing.first().kanji)
        assertTrue(13 in Texts.HAIRCUT_GOOD)
    }

    /** The test birth date, 1 June 1976, a Tuesday of the Fire Dragon year: its life force is earth (ROADMAP T2.19). */
    @Test
    fun `the roles of one weekday are one entry`() {
        val born = TibetanCalendar.of(LocalDate.of(1976, 6, 1))
        fun weekday(date: LocalDate): Pair<String, Tone> {
            val d = TibetanCalendar.of(date)
            val s = DaySummary.of(d, personalDay(born.yearAnimal, d.weekday), personalMansions(born.yearAnimal, d.mansion), ownDays(born, d))
            return s.personal.first().let { it.kanji to it.tone }
        }
        // Sunday: the Dragon's luck day (p. 330) and fire, the mother of earth.
        assertEquals("Luck day · Mother weekday" to Tone.GOOD, weekday(LocalDate.of(2026, 10, 4)))
        // Monday: water, which earth overcomes.
        assertEquals("Friend weekday" to Tone.GOOD, weekday(LocalDate.of(2026, 10, 5)))
        // Tuesday: the weekday of birth, and fire again.
        assertEquals("Birth weekday · Mother weekday" to Tone.GOOD, weekday(LocalDate.of(2026, 10, 6)))
        // Thursday: the Dragon's anti day and wood, which overcomes earth: every work avoided (p. 338).
        assertEquals("Anti day · Enemy weekday" to Tone.BAD, weekday(LocalDate.of(2026, 10, 8)))
        // Friday: iron, the child of earth, middling, and no side.
        assertEquals("Child weekday" to Tone.NEUTRAL, weekday(LocalDate.of(2026, 10, 9)))
        assertEquals(Tone.MIXED, sharedTone(listOf(Tone.GOOD, Tone.NEUTRAL, Tone.BAD)))
        assertEquals(Tone.GOOD, sharedTone(listOf(Tone.GOOD, Tone.NEUTRAL)))
    }

    @Test
    fun `the person's own days are listed and not weighed`() {
        // 1 November 2026, Sunday with Ārdrā: for a Snake year Ārdrā is both the power and the slayer mansion (WB p. 330).
        val day = TibetanCalendar.of(LocalDate.of(2026, 11, 1))
        val own = DaySummary.of(day, personalDay(Animal.SNAKE, day.weekday), personalMansions(Animal.SNAKE, day.mansion))
        assertEquals(listOf("Power mansion" to Tone.GOOD, "Slayer mansion" to Tone.BAD), own.personal.map { it.kanji to it.tone })
        assertEquals(listOf("Ārdrā", "Ārdrā"), own.personal.map { it.english })
        // A Dragon's luck day is Sunday (Rabten's table).
        assertEquals(listOf("Luck day" to "Sunday"), DaySummary.of(day, personalDay(Animal.DRAGON, day.weekday)).personal.map { it.kanji to it.english })
        // For every birth year, on every day of 2026, the tone and the works are those of the day without a birth date.
        val born = TibetanCalendar.of(LocalDate.of(1976, 6, 1))
        var date = LocalDate.of(2026, 1, 1)
        while (date.year == 2026) {
            val d = TibetanCalendar.of(date)
            val plain = DaySummary.of(d)
            assertTrue(plain.personal.isEmpty())
            for (animal in Animal.entries) {
                val s = DaySummary.of(d, personalDay(animal, d.weekday), personalMansions(animal, d.mansion))
                assertEquals(plain.verdict, s.verdict, "$date $animal")
                assertEquals(plain.byTone, s.byTone, "$date $animal")
                assertEquals(plain.activities, s.activities, "$date $animal")
                assertEquals(personalMansions(animal, d.mansion).size + (if (personalDay(animal, d.weekday) != null) 1 else 0), s.personal.size)
            }
            // The birth date's own days (T2.19) weigh nothing either; the weekday's roles are one entry.
            val own = ownDays(born, d)
            val s = DaySummary.of(d, personalDay(born.yearAnimal, d.weekday), personalMansions(born.yearAnimal, d.mansion), own)
            assertEquals(plain.verdict, s.verdict, "$date born")
            assertEquals(plain.byTone, s.byTone, "$date born")
            assertEquals(plain.activities, s.activities, "$date born")
            assertEquals(1 + personalMansions(born.yearAnimal, d.mansion).size + own.count { !it.isWeekday }, s.personal.size, "$date born")
            date = date.plusDays(1)
        }
    }

    /**
     * WB vol. 2, p. 338: on the enemy weekday of one's element "every work is to be avoided", on the
     * death mansion "anything is bad" (ROADMAP E6). For the test birth date, 1 June 1976, earth by the
     * life force and a Dragon, that is Thursday (wood) and the Dragon's slayer mansion, Pūrvaphalgunī
     * (p. 330).
     */
    @Test
    fun `the days the White Beryl avoids every work on, for the test birth date`() {
        val born = TibetanCalendar.of(LocalDate.of(1976, 6, 1))
        fun summary(date: LocalDate): DaySummary {
            val d = TibetanCalendar.of(date)
            return DaySummary.of(d, personalDay(born.yearAnimal, d.weekday), personalMansions(born.yearAnimal, d.mansion), ownDays(born, d))
        }
        val october = (1..31).map { LocalDate.of(2026, 10, it) }
        val days = october.associateWith { summary(it) }.filterValues { it.avoidAll.isNotEmpty() }
        assertEquals(
            mapOf(
                1 to listOf("Enemy weekday" to "Thursday"),
                8 to listOf("Enemy weekday" to "Thursday"),
                // Friday, day 29 of the 8th month: gre in Henning's list too.
                9 to listOf("Slayer mansion" to "Pūrvaphalgunī"),
                15 to listOf("Enemy weekday" to "Thursday"),
                22 to listOf("Enemy weekday" to "Thursday"),
                29 to listOf("Enemy weekday" to "Thursday"),
            ),
            days.entries.associate { (date, s) -> date.dayOfMonth to s.avoidAll.map { it.kanji to it.english } },
        )
        for ((date, s) in days) {
            val plain = DaySummary.of(TibetanCalendar.of(date))
            // No good list for the person; the day's tone, avoid list and weighing stay everyone's.
            assertTrue(s.good.isEmpty(), "$date")
            assertTrue(s.row().first.isEmpty(), "$date")
            assertEquals(plain.avoid, s.avoid, "$date")
            assertEquals(plain.verdict, s.verdict, "$date")
            assertEquals(plain.activities, s.activities, "$date")
            assertTrue(plain.good.isNotEmpty(), "$date")
        }
        // Without a birth date nothing is avoided for anyone.
        october.forEach { assertTrue(DaySummary.of(TibetanCalendar.of(it)).avoidAll.isEmpty()) }
    }

    /**
     * ROADMAP U19: the pinned works as the brief gives them, good first, then to avoid, then those no voice names,
     * each in the families' order; on the person's day of every work to avoid, every pinned work is to avoid.
     */
    @Test
    fun `the pinned works stand as the brief gives them`() {
        var date = LocalDate.of(2026, 1, 1)
        while (date.year == 2026) {
            val s = DaySummary.of(TibetanCalendar.of(date))
            val named = s.activities.associateBy { it.activity }
            val unnamed = Activity.entries.filter { it !in named }.take(2)
            val pinned = s.pinned(s.activities.map { it.activity }.reversed() + unnamed + unnamed)
            // Each once, with the brief's own note, the unnamed with none.
            assertEquals(s.activities.size + unnamed.size, pinned.size, "$date")
            pinned.forEach { (a, n) -> assertEquals(named[a], n, "$date $a") }
            val sides = pinned.map { (_, n) -> if (n == null) 2 else if (n.good.isNotEmpty()) 0 else 1 }
            assertEquals(sides.sorted(), sides, "$date")
            for (side in 0..2) {
                val works = pinned.filterIndexed { i, _ -> sides[i] == side }.map { it.first }
                assertEquals(works.sortedWith(compareBy<Activity> { it.family }.thenBy { it }), works, "$date")
            }
            date = date.plusDays(1)
        }
        // 8 October 2026 is Thursday, the enemy weekday of the test birth date (above).
        val born = TibetanCalendar.of(LocalDate.of(1976, 6, 1))
        val d = TibetanCalendar.of(LocalDate.of(2026, 10, 8))
        val enemy = DaySummary.of(d, personalDay(born.yearAnimal, d.weekday), personalMansions(born.yearAnimal, d.mansion), ownDays(born, d))
        val good = enemy.activities.first { it.good.isNotEmpty() }.activity
        val avoid = enemy.activities.first { it.avoid.isNotEmpty() }
        val unnamed = Activity.entries.first { a -> enemy.activities.none { it.activity == a } }
        val pinned = enemy.pinned(listOf(good, avoid.activity, unnamed)).toMap()
        assertEquals(avoid, pinned[avoid.activity])
        assertEquals(enemy.avoidAll, pinned.getValue(good)!!.avoid)
        assertEquals(enemy.avoidAll, pinned.getValue(unnamed)!!.avoid)
        assertTrue(pinned.values.all { it!!.good.isEmpty() })
    }

    @Test
    fun `the hours above the Tibetan day of 1 November 2026`() {
        // The 9th month, a Sunday: Libra rises at daybreak (KP §9), and Jupiter rules the 6th half by day and the 2nd and 9th by night
        // (KP §10, nectar-periods.md): 10:00–11:00, 18:00–19:00 and 01:00–02:00.
        val hours = DaySummary.of(TibetanCalendar.of(LocalDate.of(2026, 11, 1))).hours!!
        assertEquals(
            listOf(
                PeriodRun(0, 2, Tone.BAD, listOf(ZodiacSign.LIBRA, ZodiacSign.SCORPIO)),
                PeriodRun(2, 1, Tone.GOOD, listOf(ZodiacSign.SAGITTARIUS)),
                PeriodRun(3, 1, Tone.BAD, listOf(ZodiacSign.CAPRICORN)),
                PeriodRun(4, 2, Tone.GOOD, listOf(ZodiacSign.AQUARIUS, ZodiacSign.PISCES)),
                PeriodRun(6, 1, Tone.BAD, listOf(ZodiacSign.ARIES)),
                PeriodRun(7, 2, Tone.GOOD, listOf(ZodiacSign.TAURUS, ZodiacSign.GEMINI)),
                PeriodRun(9, 1, Tone.BAD, listOf(ZodiacSign.CANCER)),
                PeriodRun(10, 2, Tone.GOOD, listOf(ZodiacSign.LEO, ZodiacSign.VIRGO)),
            ),
            hours.periods,
        )
        assertEquals(listOf(5, 13, 20), hours.nectar)
    }

    @Test
    fun `the hours cover the day once and are not weighed`() {
        var date = LocalDate.of(2026, 1, 1)
        while (date.year == 2026) {
            val d = TibetanCalendar.of(date)
            val hours = DaySummary.of(d).hours!!
            // Twelve hours in order, each in one run with its own sign and WB's verdict on it; neighbouring runs differ.
            assertEquals((0 until 12).toList(), hours.periods.flatMap { r -> (r.first until r.first + r.count).toList() }, "$date")
            for (r in hours.periods) {
                assertEquals(r.count, r.signs.size, "$date")
                r.signs.forEachIndexed { i, sign ->
                    assertEquals(risingSign(d.month, r.first + i), sign, "$date")
                    assertEquals(r.tone, Texts.DUS_SBYOR.getValue(sign).first, "$date $sign")
                }
            }
            hours.periods.zipWithNext().forEach { (a, b) -> assertTrue(a.tone != b.tone, "$date") }
            // All twelve signs rise in a day: seven hours to accomplish, five to avoid.
            assertEquals(7, hours.periods.filter { it.tone == Tone.GOOD }.sumOf { it.count }, "$date")
            assertEquals(nectarHours(d.weekday), hours.nectar, "$date")
            date = date.plusDays(1)
        }
        // The 旧暦 day has none.
        assertEquals(null, DaySummary.of(Kyureki.of(LocalDate.of(2026, 11, 1)), Rekichu.of(LocalDate.of(2026, 11, 1))).hours)
    }

    @Test
    fun `the brief groups the works by the voices that carry them`() {
        var date = LocalDate.of(2026, 1, 1)
        while (date.year == 2026) {
            val s = DaySummary.of(TibetanCalendar.of(date))
            for ((good, notes) in listOf(true to s.good, false to s.avoid)) {
                val groups = notes.byVoices(good)
                // Every work once, in its old order within its group; one group to each set of voices.
                assertEquals(notes, groups.flatMap { it.second }.sortedBy { notes.indexOf(it) }, "$date")
                assertEquals(groups.size, groups.map { it.first }.distinct().size, "$date")
                for ((voices, works) in groups) {
                    works.forEach { assertEquals(voices, if (good) it.good else it.avoid, "$date ${it.activity}") }
                    assertEquals(works, works.sortedBy { notes.indexOf(it) }, "$date")
                }
                // Groups in the works' order: more voices first, then the stronger.
                assertEquals(groups.map { notes.indexOf(it.second.first()) }.sorted(), groups.map { notes.indexOf(it.second.first()) }, "$date")
            }
            date = date.plusDays(1)
        }
        // 1 November 2026: bathing is one of the works Sunday, Ārdrā and the 22nd carry together.
        val s = DaySummary.of(TibetanCalendar.of(LocalDate.of(2026, 11, 1)))
        val bathing = s.good.byVoices(true).single { (_, works) -> works.any { it.activity == Activity.BATHING } }
        assertEquals(listOf("Sunday", "Ārdrā", "day 22"), bathing.first.map { it.kanji })
    }

    @Test
    fun `the In brief row gives the hours against the day's tone`() {
        // 1 November 2026, unlucky: the hours to be accomplished.
        val unlucky = DaySummary.of(TibetanCalendar.of(LocalDate.of(2026, 11, 1)))
        assertEquals(listOf(2 to 1, 4 to 2, 7 to 2, 10 to 2), unlucky.hoursAgainst.map { it.first to it.count })
        assertTrue(unlucky.hoursAgainst.all { it.tone == Tone.GOOD })
        var date = LocalDate.of(2026, 1, 1)
        while (date.year == 2026) {
            val s = DaySummary.of(TibetanCalendar.of(date))
            val against = if (s.verdict!!.tone == Tone.GOOD) Tone.BAD else Tone.GOOD
            assertEquals(s.hours!!.periods.filter { it.tone == against }, s.hoursAgainst, "$date")
            date = date.plusDays(1)
        }
        // On the person's enemy weekday every work is to be avoided, and no hour is placed above it.
        val born = TibetanCalendar.of(LocalDate.of(1976, 6, 1))
        val d = TibetanCalendar.of(LocalDate.of(2026, 10, 8))
        val enemy = DaySummary.of(d, personalDay(born.yearAnimal, d.weekday), personalMansions(born.yearAnimal, d.mansion), ownDays(born, d))
        assertTrue(enemy.avoidAll.isNotEmpty())
        assertTrue(enemy.hoursAgainst.isEmpty())
        // The 旧暦 day has no hours.
        assertTrue(DaySummary.of(Kyureki.of(LocalDate.of(2026, 11, 1)), Rekichu.of(LocalDate.of(2026, 11, 1))).hoursAgainst.isEmpty())
    }

    @Test
    fun `the rokuyo times come from their readings`() {
        assertEquals(setOf(DayTime.AFTERNOON) to setOf(DayTime.MORNING), rokuyoTimes(Rokuyo.SENBU))
        assertEquals(setOf(DayTime.MORNING, DayTime.EVENING) to setOf(DayTime.NOON), rokuyoTimes(Rokuyo.TOMOBIKI))
        assertEquals(setOf(DayTime.NOON) to emptySet<DayTime>(), rokuyoTimes(Rokuyo.SHAKKO))
        assertEquals(emptySet<DayTime>() to emptySet<DayTime>(), rokuyoTimes(Rokuyo.TAIAN))
    }

    /** The Tibetan day's tone, how it was decided, and the deciding voice with its members' names. */
    private fun assertVerdict(s: DaySummary, tone: Tone, by: VerdictBy, factor: DayFactor, vararg deciding: String) {
        val v = s.verdict!!
        assertEquals(Triple(tone, by, factor), Triple(v.tone, v.by, v.factor))
        assertEquals(deciding.toList(), v.deciding.map { it.kanji })
    }

    /**
     * The haircut in the hour (SPEC §5.13): WB's chapter 34 (vol. 2, p. 420) puts haircuts good while
     * Aries, Taurus, Gemini, Leo, Virgo or Pisces rises and bad under Scorpio, Libra, Capricorn and
     * Cancer, and the periods' own readings agree; Sagittarius and Aquarius name none, and in their
     * hours the day's side stands. On the person's day of [DaySummary.avoidAll] it stands in every hour.
     */
    @Test
    fun `within its hour the combination period decides a haircut`() {
        val good = setOf(ZodiacSign.ARIES, ZodiacSign.TAURUS, ZodiacSign.GEMINI, ZodiacSign.LEO, ZodiacSign.VIRGO, ZodiacSign.PISCES)
        val bad = setOf(ZodiacSign.SCORPIO, ZodiacSign.LIBRA, ZodiacSign.CAPRICORN, ZodiacSign.CANCER)
        var date = LocalDate.of(2026, 1, 1)
        while (date.year == 2026) {
            val day = TibetanCalendar.of(date)
            val s = DaySummary.of(day)
            val hours = s.inHours(Activity.HAIRCUTS, day.month)
            for (h in 0 until 12) {
                val sign = risingSign(day.month, h)
                val expected = when (sign) {
                    in good -> WorkInHour(Tone.GOOD, sign, emptyList())
                    in bad -> WorkInHour(Tone.BAD, sign, emptyList())
                    else -> s.sideOf(Activity.HAIRCUTS)!!.let { (tone, standing) -> WorkInHour(tone, null, standing) }
                }
                assertEquals(expected, hours[h], "$date hour $h")
            }
            date = date.plusDays(1)
        }
        // 15 October 2026, the 5th of the 9th month, a Thursday: Libra rises at 05:00, Sagittarius at 09:00 and
        // Aquarius at 13:00, the two hours the day's own side holds; Pisces to Gemini good from 15:00 to 23:00.
        val day = TibetanCalendar.of(LocalDate.of(2026, 10, 15))
        val s = DaySummary.of(day)
        val thursday = s.sideOf(Activity.HAIRCUTS)!!
        assertEquals("Thursday", thursday.second.first().kanji)
        assertEquals(
            listOf(Tone.BAD, Tone.BAD, thursday.first, Tone.BAD, thursday.first, Tone.GOOD, Tone.GOOD, Tone.GOOD, Tone.GOOD, Tone.BAD, Tone.GOOD, Tone.GOOD),
            s.inHours(Activity.HAIRCUTS, day.month).map { it!!.tone },
        )
        // The same day is the test birth date's enemy weekday (1 June 1976): no hour stands above it.
        val born = TibetanCalendar.of(LocalDate.of(1976, 6, 1))
        val mine = DaySummary.of(day, personalDay(born.yearAnimal, day.weekday), personalMansions(born.yearAnimal, day.mansion), ownDays(born, day))
        assertTrue(mine.avoidAll.isNotEmpty())
        assertTrue(mine.inHours(Activity.HAIRCUTS, day.month).all { it == WorkInHour(thursday.first, null, thursday.second) })
    }

    /**
     * The lists for the present hour (SPEC §10.3): every work takes the side [DaySummary.inHours] gives
     * it in that hour, the haircut row's rule for every work, the period's works first and marked with
     * its sign, the day's tone unchanged; on the person's day of every work to avoid nothing moves.
     */
    @Test
    fun `the brief's lists follow the hour's combination period`() {
        var date = LocalDate.of(2026, 1, 1)
        while (date.year == 2026) {
            val day = TibetanCalendar.of(date)
            val s = DaySummary.of(day)
            val byHour = (s.activities.map { it.activity } + Activity.entries).distinct().associateWith { s.inHours(it, day.month) }
            for (h in 0 until 12) {
                val now = s.atHour(day.month, h)
                val sign = risingSign(day.month, h)
                assertEquals(s.verdict, now.verdict, "$date hour $h")
                for ((work, hours) in byHour) {
                    val n = now.activities.singleOrNull { it.activity == work }
                    val expected = hours[h]
                    assertEquals(expected?.tone, n?.let { if (it.good.isNotEmpty()) Tone.GOOD else Tone.BAD }, "$date hour $h $work")
                    assertEquals(expected?.sign, n?.period, "$date hour $h $work")
                    if (n?.period != null) assertEquals(listOf(sign.english), (n.good + n.avoid).map { it.kanji }, "$date hour $h $work")
                    if (n != null) assertTrue(!n.disputed, "$date hour $h $work")
                }
                val moved = now.activities.takeWhile { it.period != null }
                assertTrue(now.activities.drop(moved.size).none { it.period != null }, "$date hour $h: the period's works first")
                assertEquals(HourNow(h, sign, moved.count { it.good.isNotEmpty() }, moved.count { it.avoid.isNotEmpty() }), now.now)
            }
            date = date.plusDays(1)
        }
        // 15 October 2026 at 15:00, Pisces rising: haircuts good by the hour, though Thursday avoids them, and the day's
        // tone stands.
        val day = TibetanCalendar.of(LocalDate.of(2026, 10, 15))
        val s = DaySummary.of(day)
        val pisces = s.atHour(day.month, 5)
        assertEquals(ZodiacSign.PISCES, pisces.now!!.sign)
        val haircut = pisces.activities.single { it.activity == Activity.HAIRCUTS }
        assertEquals(listOf("Pisces"), haircut.good.map { it.kanji })
        assertEquals(s.sideOf(Activity.HAIRCUTS)!!.second, haircut.outweighed)
        assertEquals("Thursday", haircut.outweighed.first().kanji)
        assertEquals(Tone.BAD, s.sideOf(Activity.HAIRCUTS)!!.first)
        // The test birth date's enemy weekday: the day's own lists in every hour.
        val born = TibetanCalendar.of(LocalDate.of(1976, 6, 1))
        val mine = DaySummary.of(day, personalDay(born.yearAnimal, day.weekday), personalMansions(born.yearAnimal, day.mansion), ownDays(born, day))
        assertTrue((0 until 12).all { mine.atHour(day.month, it) == mine })
    }
}
