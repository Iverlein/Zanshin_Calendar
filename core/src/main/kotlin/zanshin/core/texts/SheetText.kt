/* This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/. */

package zanshin.core.texts

/**
 * The texts of one open sheet as its reader meets them (SPEC §8.1, rule 11; ROADMAP X13, the owner's D34): a
 * Tibetan word's bracket, its script and Wylie, stands at the word's first mention on the sheet and not again.
 * Pass every text through [show] in the order the sheet shows it, one [SheetText] to a sheet.
 */
class SheetText private constructor(private val seen: MutableSet<String>) {
    constructor() : this(mutableSetOf())

    /** [text] without the brackets an earlier text of the sheet has shown; those it shows now are shown. */
    fun show(text: String): String = BRACKET.replace(text) { m -> if (seen.add(wylie(m.groupValues[1]))) m.value else "" }

    /** Marks a term the sheet shows by itself, outside its texts ([wylie] as the engine writes it); false when it was shown. */
    fun name(wylie: String): Boolean = seen.add(wylie)

    /** [text] as a diagram's caption on the sheet gives it: without the brackets the sheet shows, its own not counted. */
    fun caption(text: String): String = fold().show(text)

    /** Whether the sheet shows the bracket of the term [wylie]. */
    fun shows(wylie: String): Boolean = wylie in seen

    /** For a part that stands folded: it drops what is shown above it, and its own brackets do not count as shown. */
    fun fold(): SheetText = SheetText(seen.toMutableSet())

    /** [r] as the sheet shows it, its about line only where [about] says the sheet has not shown it. */
    fun reading(r: Reading, about: Boolean = true): Shown {
        val line = if (about) r.about?.let(::show) else null
        val summary = show(r.summary)
        val good = r.good.map(::show)
        val avoid = r.avoid.map(::show)
        val (folded, open) = r.rows.partition { (row, _) -> r.folds(row) }
        val rows = open.map { (row, text) -> row to show(text) }
        val below = fold()
        return Shown(line, summary, good, avoid, rows, folded.map { (row, text) -> row to below.show(text) })
    }

    /** A reading's texts as one sheet shows them; [more] are the rows under "More from the almanac" ([Reading.folds]). */
    data class Shown(
        val about: String?,
        val summary: String,
        val good: List<String>,
        val avoid: List<String>,
        val rows: List<Pair<ReadingRow, String>>,
        val more: List<Pair<ReadingRow, String>>,
    )

    companion object {
        /** A Tibetan word's bracket with the space before it: its script, a comma, its Wylie. */
        private val BRACKET = Regex(" \\(([\\u0F00-\\u0FFF][^()]*)\\)")

        private fun wylie(bracket: String): String = bracket.substringAfter(", ", bracket)

        /** [text] without its brackets: a word's line stands under a text that has given the word's. */
        internal fun bare(text: String): String = BRACKET.replace(text, "")

        /** The Wylie of every word [text] names. */
        internal fun named(text: String): List<String> =
            BRACKET.findAll(text).flatMap { it.groupValues[1].split("; ") }.map(::wylie).toList()
    }
}

/**
 * The rites and spirits the readings name, each in one line for a reader who meets it for the first time (ROADMAP
 * X12, the owner's D32): `word.<Wylie>` of the catalog, a space written "_". A sheet gives the lines of the words
 * its texts name ([on]), in the order it names them. The senses are [Sources.DICTIONARIES]'.
 */
object Words {
    /** Words the readings write in full whose line is the plain word's: the tsen's and the gyalpo's thread-cross. */
    private val SAME_AS = mapOf("btsan mdos" to "mdos", "rgyal mdos" to "mdos", "bsangs" to "bsang")

    /** The families whose own line under the title says what a word's line would say again. */
    private val TOLD_BY = mapOf(
        "about.EarthLord" to "sa bdag", "about.LogMen" to "log men", "about.YearTrigram" to "spar kha", "about.Trigram" to "spar kha", "about.DateTrigram" to "spar kha",
        "about.DateSmeBa" to "sme ba", "about.YearMewa" to "sme ba", "about.YearSector" to "dar gud", "about.RiseDecline" to "dar gud",
    )

    private fun key(wylie: String) = "word." + (SAME_AS[wylie] ?: wylie).replace(' ', '_')

    /** The lines of the words [texts] name by their brackets, each once; [but] those of the lines already given. */
    fun on(texts: List<String>, but: Collection<String> = emptyList()): List<String> =
        texts.flatMap(SheetText::named).map(::key).distinct().mapNotNull { Catalog.textOrNull(it) }.map(SheetText::bare) - but.toSet()

    /** The lines that the families' lines [abouts], `about.*` keys a sheet has shown, make needless on it. */
    fun told(abouts: Collection<String>): List<String> = abouts.mapNotNull(TOLD_BY::get).map { SheetText.bare(Catalog.text(key(it))) }

    /** Whether [word], a `word.*` key of the catalog, is one a reading's bracket [wylie] leads to. */
    internal fun leads(wylie: String, word: String): Boolean = key(wylie) == word
}
