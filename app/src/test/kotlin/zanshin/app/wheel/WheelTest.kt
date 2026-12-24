/* This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/. */

package zanshin.app.wheel

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import zanshin.core.tibetan.SpecialDay
import zanshin.core.tibetan.TibetanCalendar
import zanshin.core.tibetan.TibetanFestival
import java.time.LocalDate
import kotlin.math.hypot

/** The prayer wheel's turning, its layout and its colours (SPEC §10.12). */
class WheelTest {
    private fun run(motion: WheelMotion, seconds: Double) = repeat((seconds * 60).toInt()) { motion.step(1.0 / 60) }

    @Test
    fun `it turns by itself at the slow turn`() {
        val motion = WheelMotion()
        run(motion, 3.0)
        assertEquals(WheelMotion.REST * 3, motion.angle, 1e-3)
    }

    @Test
    fun `a flick speeds it up to the most, and it eases back`() {
        val motion = WheelMotion()
        motion.touch(1000.0)
        assertEquals(WheelMotion.MAX, motion.speed, 1e-9)
        run(motion, 60.0)
        assertEquals(WheelMotion.REST, motion.speed, 1e-3)
    }

    @Test
    fun `a finger either way raises the speed and never lowers it or turns it back`() {
        val motion = WheelMotion()
        motion.touch(-5.0)
        assertEquals(5.0, motion.speed, 1e-9, "against the turning counts as with it")
        motion.touch(-1.0)
        assertEquals(5.0, motion.speed, 1e-9, "a slower finger takes nothing away")
        motion.touch(-1000.0)
        assertEquals(WheelMotion.MAX, motion.speed, 1e-9)
        val before = motion.angle
        motion.step(0.05)
        assertTrue(motion.angle > before)
    }

    @Test
    fun `each tap adds, up to the most`() {
        val motion = WheelMotion()
        motion.nudge()
        assertEquals(WheelMotion.REST + WheelMotion.NUDGE, motion.speed, 1e-9)
        motion.nudge()
        assertEquals(WheelMotion.REST + 2 * WheelMotion.NUDGE, motion.speed, 1e-9)
        repeat(20) { motion.nudge() }
        assertEquals(WheelMotion.MAX, motion.speed, 1e-9)
        run(motion, 60.0)
        assertEquals(WheelMotion.REST, motion.speed, 1e-3)
    }

    @Test
    fun `a slow finger with it changes nothing`() {
        val motion = WheelMotion()
        motion.touch(5.0)
        motion.touch(1.0)
        assertEquals(5.0, motion.speed, 1e-9)
    }

    private fun rest(finger: WheelFinger, motion: WheelMotion, seconds: Double) = repeat((seconds * 60).toInt()) {
        finger.step(1.0 / 60)
        motion.step(1.0 / 60)
    }

    @Test
    fun `a finger resting holds the wheel, and letting go leaves it at the slow turn`() {
        val motion = WheelMotion()
        motion.touch(WheelMotion.MAX)
        val finger = WheelFinger(motion, 10f)
        finger.down(100f, 100f)
        rest(finger, motion, 0.5)
        assertTrue(motion.held)
        assertEquals(0.0, motion.speed, 0.0)
        val stood = motion.angle
        finger.move(103f, 102f, 50.0)
        rest(finger, motion, 2.0)
        assertEquals(stood, motion.angle, 0.0, "a finger's tremble does not free it")
        finger.up()
        assertFalse(motion.held)
        assertEquals(WheelMotion.REST, motion.speed, 0.0)
        motion.step(0.05)
        assertTrue(motion.angle > stood)
    }

    @Test
    fun `a quick tap quickens a little and does not hold`() {
        val motion = WheelMotion()
        val finger = WheelFinger(motion, 10f)
        finger.down(100f, 100f)
        rest(finger, motion, 0.1)
        finger.up()
        assertFalse(motion.held)
        assertTrue(motion.speed > WheelMotion.NUDGE)
        assertTrue(motion.speed < WheelMotion.MAX / 4)
    }

    @Test
    fun `a swipe speeds it either way, also out of a hold`() {
        for (rate in listOf(9.0, -9.0)) {
            val motion = WheelMotion()
            val finger = WheelFinger(motion, 10f)
            finger.down(100f, 100f)
            rest(finger, motion, 0.5)
            assertTrue(motion.held)
            finger.move(200f, 100f, rate)
            assertFalse(motion.held)
            assertEquals(9.0, motion.speed, 1e-9)
            rest(finger, motion, 1.0)
            assertFalse(motion.held, "a finger stopped after a swipe does not hold")
            finger.up()
            assertTrue(motion.speed > WheelMotion.REST)
        }
    }

    @Test
    fun `a finger lost to the system never leaves the wheel held`() {
        val motion = WheelMotion()
        val finger = WheelFinger(motion, 10f)
        finger.down(0f, 0f)
        rest(finger, motion, 0.5)
        finger.up()
        finger.up()
        assertFalse(motion.held)
        assertEquals(WheelMotion.REST, motion.speed, 0.0)
    }

    @Test
    fun `a gap in the frames counts as one short step`() {
        val motion = WheelMotion()
        motion.step(3600.0)
        assertTrue(motion.angle < 0.1)
    }

    @Test
    fun `a finger counts in every direction`() {
        for ((x, y) in listOf(100f to 0f, -100f to 0f, 0f to 100f, 0f to -100f)) {
            assertEquals(2.0, WheelMotion.fingerRate(x, y, 50f), 1e-9)
        }
        assertEquals(10.0, WheelMotion.fingerRate(300f, -400f, 50f), 1e-9)
        assertEquals(0.0, WheelMotion.fingerRate(100f, 100f, 0f), 0.0, "before the first drawing there is no radius")
    }

    @Test
    fun `the mantra is cut after each tsheg, and its stacks stay whole`() {
        assertEquals(listOf("ཨོཾ་", "མ་", "ཎི་", "པདྨེ་", "ཧཱུྃ་"), wheelClusters("ཨོཾ་མ་ཎི་པདྨེ་ཧཱུྃ"))
        assertEquals(listOf("om ", "mani "), wheelClusters("  om mani "))
        assertEquals(listOf("ཐཱ།", "ཨོཾ་"), wheelClusters("ཐཱ། ཨོཾ"), "the space after a shad is no piece of its own")
        assertEquals(emptyList<String>(), wheelClusters("   "))
    }

    @Test
    fun `every mantra offered is in script, and only the own line has none`() {
        for (mantra in WheelMantra.entries) {
            if (mantra == WheelMantra.OWN) {
                assertEquals(null, mantra.text)
            } else {
                assertTrue(mantra.text!!.all { it == ' ' || it in 'ༀ'..'࿿' }, mantra.name)
            }
        }
        assertEquals(WheelMantra.entries.size, WheelMantra.entries.map { it.text }.toSet().size)
    }

    @Test
    fun `Machig's mantra holds the ḍākinīs' five syllables, in their order`() {
        val machig = wheelClusters(WheelMantra.MACHIG.text!!).map { it.trimEnd('་') }
        // Thirteen syllables as the texts count them; eleven pieces, ཨཱཿ having no tsheg after it and སིདྡྷི being one stack.
        assertEquals(11, machig.size)
        val five = wheelClusters(WheelMantra.DAKINIS.text!!).map { it.trimEnd('་') }
        assertEquals(five, machig.filter { it in five })
    }

    @Test
    fun `only the own line and Machig's mantra may turn counter-clockwise`() {
        assertEquals(listOf(WheelMantra.MACHIG, WheelMantra.OWN), WheelMantra.entries.filter { it.reversible })
        assertEquals(-30.0, WheelLook("x", WheelForm.DRUM, 0, 0, reversed = true).drawn(30.0), 0.0)
    }

    @Test
    fun `a drum fills the width and stays within the height`() {
        for ((advance, tall) in listOf(4f to 1.3f, 2.5f to 1.3f, 16f to 1.3f)) {
            for ((w, h) in listOf(1080f to 1000f, 1080f to 400f, 400f to 1000f)) {
                val fit = wheelFit(WheelForm.DRUM, w, h, advance, tall, 1f)
                assertTrue(fit.radius * 2 <= w)
                assertTrue(fit.em * tall <= h * 0.8f + 1, "$advance $tall in $w by $h")
                assertEquals(fit.repeats * advance * fit.em, (2 * Math.PI * fit.radius).toFloat(), 1f)
            }
        }
    }

    @Test
    fun `a ring stays within the canvas and clear of its centre`() {
        for ((advance, tall, widest) in listOf(Triple(4f, 1.3f, 1.1f), Triple(2.5f, 1.3f, 0.8f), Triple(16f, 1.3f, 1.2f), Triple(4.7f, 0.55f, 2.2f))) {
            val fit = wheelFit(WheelForm.RING, 1080f, 900f, advance, tall, widest)
            assertTrue(hypot(fit.radius + fit.em * tall / 2, fit.em * widest / 2) <= 450f, "a corner of the widest piece")
            assertTrue(fit.radius - fit.em * tall / 2 > 0)
            assertTrue(fit.em * widest <= fit.radius + 1, "a piece no wider than the ring's radius")
        }
    }

    @Test
    fun `every pair stands 4_5 to 1 or better`() {
        for (pair in WheelColours.entries) {
            val ratio = WheelColours.contrast(pair.script, pair.ground)
            assertTrue(ratio >= 4.5, "$pair: $ratio")
        }
    }

    @Test
    fun `every script and ground chosen apart becomes a listed pair, the exact ones themselves`() {
        var exact = 0
        for ((script, s) in WheelColours.OLD_SCRIPTS) {
            for ((ground, g) in WheelColours.OLD_GROUNDS) {
                val pair = WheelColours.carriedOver(script, ground)
                val same = WheelColours.entries.firstOrNull { it.script == s && it.ground == g }
                if (same != null) {
                    exact++
                    assertEquals(same, pair, "$script on $ground")
                } else {
                    assertEquals(g, pair.ground, "$script on $ground keeps its ground")
                    assertEquals(WheelColourGroup.DARK, pair.group)
                }
            }
        }
        assertEquals(36, WheelColours.OLD_SCRIPTS.size * WheelColours.OLD_GROUNDS.size)
        assertEquals(8, exact)
        assertEquals(WheelColours.GREEN_ON_FOREST, WheelColours.carriedOver("GOLD", "FOREST"))
        assertEquals(WheelColours.GOLD_ON_MAROON, WheelColours.carriedOver(null, "MAROON"))
        assertEquals(WheelColours.WHITE_ON_INDIGO, WheelColours.carriedOver("BLUE", "INDIGO"))
        assertEquals(WheelColours.GOLD_ON_BLACK, WheelColours.carriedOver("NONE", "NONE"))
    }

    @Test
    fun `dark text only on the light grounds and the elements' white and yellow`() {
        val dark = WheelColours.entries.filter { it.darkText }.toSet()
        assertEquals(
            setOf(
                WheelColours.MAROON_ON_PAPER, WheelColours.RED_ON_PAPER, WheelColours.INDIGO_ON_WHITE, WheelColours.INK_ON_SAFFRON,
                WheelColours.EARTH, WheelColours.IRON,
            ),
            dark,
        )
    }

    @Test
    fun `every practice day has a figure, and a festival's stands before it`() {
        val expected = mapOf(
            SpecialDay.EIGHTH to WheelDay.MEDICINE,
            SpecialDay.NINTH to WheelDay.PROTECTORS,
            SpecialDay.TENTH to WheelDay.GURU,
            SpecialDay.FULL_MOON to WheelDay.AMITABHA,
            SpecialDay.TWENTY_FOURTH to WheelDay.PROTECTORS,
            SpecialDay.TWENTY_FIFTH to WheelDay.DAKINIS,
            SpecialDay.TWENTY_NINTH to WheelDay.PROTECTORS,
            SpecialDay.NEW_MOON to WheelDay.SHAKYAMUNI,
        )
        for (day in SpecialDay.entries) assertEquals(expected.getValue(day), WheelDay.of(null, day), day.name)
        assertEquals(null, WheelDay.of(null, null))
        // The Buddha's festivals on a full moon turn Śākyamuni's, not Amitābha's; the Guru's birth and the thanksgiving their own.
        assertEquals(WheelDay.SHAKYAMUNI, WheelDay.of(TibetanFestival.SAGA_DAWA_DUCHEN, SpecialDay.FULL_MOON))
        assertEquals(WheelDay.SHAKYAMUNI, WheelDay.of(TibetanFestival.LHABAB_DUCHEN, null))
        assertEquals(WheelDay.GURU, WheelDay.of(TibetanFestival.GURU_BIRTH, SpecialDay.TENTH))
        assertEquals(WheelDay.PROTECTORS, WheelDay.of(TibetanFestival.PROTECTORS, SpecialDay.TWENTY_NINTH))
        // A festival of no one figure leaves the practice day's, or none.
        assertEquals(WheelDay.AMITABHA, WheelDay.of(TibetanFestival.ZAMLING_CHISANG, SpecialDay.FULL_MOON))
        assertEquals(WheelDay.PROTECTORS, WheelDay.of(TibetanFestival.MIPHAM, SpecialDay.TWENTY_NINTH))
        assertEquals(null, WheelDay.of(TibetanFestival.LOSAR, null))
        assertEquals(null, WheelDay.of(TibetanFestival.DUDJOM, null))
    }

    @Test
    fun `a year's days carry the figures of their practice days and festivals`() {
        var marked = 0
        var day = LocalDate.of(2026, 1, 1)
        while (day.year == 2026) {
            val tibetan = TibetanCalendar.of(day)
            val figure = WheelDay.of(tibetan)
            if (figure != null) marked++
            if (tibetan.holiday == null) {
                assertEquals(tibetan.specialDay?.let { WheelDay.of(null, it) }, figure, "$day")
            }
            if (tibetan.holiday?.festival == TibetanFestival.SAGA_DAWA_DUCHEN) assertEquals(WheelDay.SHAKYAMUNI, figure)
            day = day.plusDays(1)
        }
        // Eight practice days a month, less the dates the calendar skips, and the festivals off them.
        assertTrue(marked in 90..110, "$marked marked days in 2026")
    }

    @Test
    fun `each figure turns a mantra of its own in script, the protectors none, on a pair of the list`() {
        for (day in WheelDay.entries) {
            if (day == WheelDay.PROTECTORS) {
                assertEquals(null, day.mantra)
            } else {
                assertTrue(day.mantra != null && day.mantra != WheelMantra.OWN && day.mantra!!.text != null, day.name)
            }
            assertTrue(WheelColours.contrast(day.colours.script, day.colours.ground) >= 4.5, day.name)
        }
        assertEquals(WheelMantra.MEDICINE, WheelDay.MEDICINE.mantra)
        assertEquals(WheelColours.AZURE_ON_LAPIS, WheelDay.MEDICINE.colours)
        assertEquals(
            setOf(WheelColours.AZURE_ON_LAPIS, WheelColours.GOLD_ON_RED, WheelColours.ROSE_ON_CRIMSON, WheelColours.FLAME_ON_BLACK),
            WheelColours.entries.filter { it.group == WheelColourGroup.DAYS }.toSet(),
        )
    }
}
