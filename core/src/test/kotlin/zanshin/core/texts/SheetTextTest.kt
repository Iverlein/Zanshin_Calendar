/* This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/. */

package zanshin.core.texts

import zanshin.core.tibetan.Mansion
import zanshin.core.tibetan.Weekday
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue

/** SPEC §8.1, rule 11, and §10.3: what one sheet shows of its readings (ROADMAP X12, X13). */
class SheetTextTest {
    private val la = "the la (བླ, bla)"

    @Test
    fun `a word's bracket stands once on a sheet`() {
        val t = SheetText()
        assertEquals("$la sits here", t.show("$la sits here"))
        assertEquals("the la moves; the nāgas (ཀླུ, klu) and the nāgas", t.show("$la moves; the nāgas (ཀླུ, klu) and the nāgas (ཀླུ, klu)"))
        // An English bracket is not a word's.
        assertEquals("lucky (mostly)", t.show("lucky (mostly)"))
    }

    @Test
    fun `a folded part does not take the bracket from what follows it`() {
        val t = SheetText()
        assertEquals(la, t.fold().show(la))
        assertEquals(la, t.show(la))
        assertEquals("the la", t.fold().show(la))
    }

    @Test
    fun `births, deaths, livestock and their like are folded, nothing is lost`() {
        val r = Texts.WEEKDAY.getValue(Weekday.SUNDAY)
        val shown = SheetText().reading(r)
        assertEquals(r.rows.map { it.first }.toSet(), (shown.rows + shown.more).map { it.first }.toSet())
        assertTrue(shown.more.map { it.first }.containsAll(listOf(ReadingRow.NATURE, ReadingRow.BIRTH, ReadingRow.DEATH)))
        assertTrue(shown.rows.none { it.first.almanac })
    }

    @Test
    fun `a family's line is the same for all of it and shown once`() {
        val a = Texts.MANSION.getValue(Mansion.ASHVINI)
        assertEquals(a.about, Texts.MANSION.getValue(Mansion.BHARANI).about)
        assertFalse(a.about.isNullOrBlank())
        assertEquals(null, SheetText().reading(a, about = false).about)
    }

    @Test
    fun `a sheet explains the rites and spirits it names, each once`() {
        val lines = Words.on(listOf("$la and the tsen's thread-cross (བཙན་མདོས, btsan mdos)", "a thread-cross (མདོས, mdos)"))
        assertEquals(listOf(Catalog.text("word.bla"), Catalog.text("word.mdos")), lines)
        assertEquals(listOf(Catalog.text("word.mdos")), Words.on(listOf("$la, a thread-cross (མདོས, mdos)"), but = lines.take(1)))
    }

    @Test
    fun `a word its family's line explains is not explained again`() {
        val lord = "an earth lord (ས་བདག, sa bdag)"
        assertEquals(1, Words.on(listOf(lord)).size)
        assertEquals(emptyList<String>(), Words.on(listOf(lord), but = Words.told(listOf("about.EarthLord", "about.Weekday"))))
    }

    @Test
    fun `a diagram's caption leaves out the brackets the sheet shows and keeps another's`() {
        val sheet = SheetText()
        sheet.show("friend (གྲོགས, grogs)")
        assertEquals("friend · lucky", sheet.caption("friend (གྲོགས, grogs) · lucky"))
        val other = "death (འཆི་བ, 'chi ba)"
        assertEquals(other, sheet.caption(other))
        assertEquals(other, sheet.caption(other))
        assertEquals(other, sheet.show(other))
    }
}
