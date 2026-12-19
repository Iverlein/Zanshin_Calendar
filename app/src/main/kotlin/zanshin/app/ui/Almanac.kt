/* This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/. */

package zanshin.app.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.iverlein.zanshin.R
import zanshin.core.kyureki.DayMark
import zanshin.core.kyureki.Tone
import zanshin.core.texts.Activities
import zanshin.core.texts.Activity
import zanshin.core.texts.Election
import zanshin.core.texts.Reading
import zanshin.core.texts.ReadingRow
import zanshin.core.texts.SheetText
import zanshin.core.texts.Words

fun toneColor(tone: Tone): Color = when (tone) {
    Tone.GOOD -> Palette.good
    Tone.BAD -> Palette.bad
    Tone.MIXED -> Palette.mixed
    Tone.NEUTRAL -> Palette.faint
}

@Composable
fun toneLabel(tone: Tone): String = stringResource(
    when (tone) {
        Tone.GOOD -> R.string.tone_lucky
        Tone.BAD -> R.string.tone_unlucky
        Tone.MIXED -> R.string.tone_mixed
        Tone.NEUTRAL -> R.string.tone_neutral
    },
)

/**
 * The almanac's own mark for the day, drawn rather than set in type: a black
 * dot for 受死日, a ring for 天赦日. [color] is the text colour, so the dot
 * reads on both themes.
 */
@Composable
fun DayMarkGlyph(mark: DayMark, color: Color, size: Dp, modifier: Modifier = Modifier) {
    val fill = when (mark) {
        DayMark.BLACK -> Modifier.background(color, CircleShape)
        DayMark.PARDON -> Modifier.border(size / 5, color, CircleShape)
    }
    Box(modifier.size(size).then(fill))
}

/**
 * A Tibetan word or kanji. Tapping it shows its English (and reading) in a
 * balloon; there is no underline — every such term is tappable (SPEC §10.1).
 */
@Composable
fun GlossText(
    text: String,
    english: String,
    style: TextStyle,
    reading: String? = null,
    preferAbove: Boolean = false,
    modifier: Modifier = Modifier,
    /** Replaces the reading and English rows, for terms with more to say. */
    rows: List<BalloonRow>? = null,
    /** What a screen reader says for [text]. */
    spoken: String = text,
) = GlossText(AnnotatedString(text), english, style, reading, preferAbove, modifier, rows, spoken)

/** As above, for a term that mixes scripts: a Tibetan term as its name, script and Wylie (SPEC §8.1). */
@Composable
fun GlossText(
    text: AnnotatedString,
    english: String,
    style: TextStyle,
    reading: String? = null,
    preferAbove: Boolean = false,
    modifier: Modifier = Modifier,
    rows: List<BalloonRow>? = null,
    spoken: String = text.text,
) {
    var open by remember { mutableStateOf(false) }
    val actionLabel = stringResource(R.string.action_english)
    Box(modifier) {
        Text(
            text = text,
            style = style,
            modifier = Modifier
                .clickable(role = Role.Button, onClickLabel = actionLabel) { open = !open }
                .semantics { contentDescription = "$spoken, $english" },
        )
        if (open) {
            Balloon(
                rows = rows ?: listOfNotNull(
                    reading?.let { BalloonRow(stringResource(R.string.row_reading), it) },
                    BalloonRow(stringResource(R.string.row_english), english),
                ),
                preferAbove = preferAbove,
                onDismiss = { open = false },
            )
        }
    }
}

@Composable
fun SectionTitle(text: String) {
    // In a drawer the title tells it where it stands, for the names on the drawer's edge (ROADMAP U27).
    val sections = LocalDrawerSections.current
    if (sections != null) DisposableEffect(text) { onDispose { sections.offsets.remove(text) } }
    Text(
        text.uppercase(),
        style = body.copy(fontSize = 12.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 1.2.sp, color = Palette.faint),
        modifier = Modifier.padding(top = 8.dp).then(if (sections != null) Modifier.onGloballyPositioned { sections.place(text, it) } else Modifier),
    )
}

/** What an annotation row opens: the term, its gloss and its sourced reading. */
data class Annotation(
    val title: String,
    val english: String,
    val tone: Tone,
    val reading: Reading?,
    val subtitle: String? = null,
    val titleIsKanji: Boolean = true,
    /** What a screen reader says for [title], when the title holds marks such as pebbles. */
    val spokenTitle: String? = null,
    /** How the entry was worked out, as label and value, shown under the reading. */
    val details: List<Pair<String, String>> = emptyList(),
    /** The term's Tibetan name as Wylie and English, shown under the gloss as SPEC §8.1 names it; tapping it gives the phonetics. */
    val tibetan: Pair<String, String>? = null,
    /** Drawn in place of the tone dot (the 恵方 compass). */
    val lead: (@Composable () -> Unit)? = null,
    /** Glyphs after the title in the row (the element pair, the haircut's scissors). */
    val glyphs: (@Composable () -> Unit)? = null,
    /** A diagram in the reading sheet, under the gloss (SPEC §10.4). */
    val diagram: (@Composable () -> Unit)? = null,
    /**
     * Entries shown as one row (the day's special days, Rāhu's courses): the row draws their dots
     * side by side and the sheet gives each reading in turn, under [english] as a note.
     */
    val parts: List<Annotation> = emptyList(),
    /** The factor that decides the Tibetan day's tone in the brief (ROADMAP U2): a mark in the row, a note in the sheet. */
    val decides: Boolean = false,
    /**
     * A voice whose tone is shown but does not decide the day (ROADMAP U6): its dot is an outline, and
     * its sheet says its lists still decide the works they name; only the deciding voice's dot is solid.
     */
    val outline: Boolean = false,
    /** How the app reads the entry, under the gloss: what a reading itself may not say (SPEC §8.1, rule 8). */
    val note: String? = null,
)

/**
 * The shape a tone is drawn in (ROADMAP U22): its second cue beside the colour, so that no reader needs the hue
 * (WCAG 1.4.1) — a circle for good, a diamond for bad, a circle half filled for mixed, a smaller circle for neutral.
 */
enum class ToneShape { CIRCLE, DIAMOND, HALF, SMALL }

fun toneShape(tone: Tone): ToneShape = when (tone) {
    Tone.GOOD -> ToneShape.CIRCLE
    Tone.BAD -> ToneShape.DIAMOND
    Tone.MIXED -> ToneShape.HALF
    Tone.NEUTRAL -> ToneShape.SMALL
}

/**
 * A tone's mark, the one drawn wherever a tone is (ROADMAP U12, U22): its shape ([toneShape]) in its colour, solid,
 * or as its contour where the tone is shown but does not decide the day (U6). 10 dp, the contour a fifth of that,
 * 2 dp, so that it is told from the solid mark at a glance; `PaletteTest` holds every tone to 3:1 on the
 * backgrounds it is drawn on.
 */
@Composable
fun ToneDot(tone: Tone, outline: Boolean = false, size: Dp = 10.dp, modifier: Modifier = Modifier) {
    val colour = toneColor(tone)
    Canvas(modifier.size(size)) { drawToneMark(tone, colour, center, this.size.minDimension, outline) }
}

/**
 * [tone]'s mark in [colour], [side] across, centred on [at]: [ToneDot]'s drawing, for the canvases that set a tone
 * among other marks (the dials). The diamond reaches a little past the circle's box, so that the two weigh alike.
 */
fun DrawScope.drawToneMark(tone: Tone, colour: Color, at: Offset, side: Float, outline: Boolean = false) {
    val stroke = side / 5
    val r = side / 2
    when (toneShape(tone)) {
        ToneShape.CIRCLE -> if (outline) drawCircle(colour, r - stroke / 2, at, style = Stroke(stroke)) else drawCircle(colour, r, at)
        ToneShape.SMALL -> {
            val small = side * 0.3f
            if (outline) drawCircle(colour, small - stroke / 3, at, style = Stroke(stroke / 1.5f)) else drawCircle(colour, small, at)
        }
        ToneShape.DIAMOND -> {
            val d = r * 1.18f - if (outline) stroke * 0.7f else 0f
            val path = Path().apply {
                moveTo(at.x, at.y - d)
                lineTo(at.x + d, at.y)
                lineTo(at.x, at.y + d)
                lineTo(at.x - d, at.y)
                close()
            }
            if (outline) drawPath(path, colour, style = Stroke(stroke, join = StrokeJoin.Miter)) else drawPath(path, colour)
        }
        ToneShape.HALF -> {
            val ring = r - stroke / 2
            drawCircle(colour, ring, at, style = Stroke(stroke))
            if (outline) {
                drawLine(colour, Offset(at.x, at.y - ring), Offset(at.x, at.y + ring), stroke)
            } else {
                drawArc(colour, 90f, 180f, useCenter = true, topLeft = Offset(at.x - r, at.y - r), size = Size(side, side))
            }
        }
    }
}

/** One annotation in a list: tone dot, term, English; opens its reading. */
@Composable
fun AnnotationRow(a: Annotation, onOpen: (Annotation) -> Unit) {
    val actionLabel = stringResource(R.string.action_meaning)
    val toneText = toneLabel(a.tone).let { if (a.outline) stringResource(R.string.dot_not_deciding, it) else it }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .clickable(role = Role.Button, onClickLabel = actionLabel) { onOpen(a) }
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        val lead = a.lead
        if (lead != null) {
            Box(Modifier.semantics { contentDescription = toneText }) { lead() }
        } else if (a.parts.isNotEmpty()) {
            val spoken = a.parts.map { toneLabel(it.tone) }.joinToString().let { if (a.outline) stringResource(R.string.dot_not_deciding, it) else it }
            Row(Modifier.semantics { contentDescription = spoken }, horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                a.parts.forEach { ToneDot(it.tone, a.outline) }
            }
        } else {
            ToneDot(a.tone, a.outline, modifier = Modifier.semantics { contentDescription = toneText })
        }
        Column(Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                withTibetan(a.title),
                style = if (a.titleIsKanji) {
                    body.copy(fontFamily = Mincho, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                } else {
                    body.copy(fontSize = 16.sp, fontWeight = FontWeight.Medium)
                },
                // The title gives way, not the glyphs and the mark after it: a long title at a large font breaks, and
                // "decides" stays whole (ROADMAP U27).
                modifier = Modifier.weight(1f, fill = false).then(a.spokenTitle?.let { spoken -> Modifier.semantics { contentDescription = spoken } } ?: Modifier),
            )
                a.glyphs?.invoke()
                if (a.decides) DecidesMark(a.tone)
            }
            val second = a.subtitle ?: a.english
            if (second.isNotEmpty()) Text(withTibetan(second), style = body.copy(fontSize = 13.sp, lineHeight = 18.sp, color = Palette.muted))
        }
    }
}

/**
 * The "decides" mark of the factor that decided the day's tone: plain text in that tone at 12 sp (ROADMAP U25), not
 * a pill, which would look like a button inside the row that is itself the tap.
 */
@Composable
private fun DecidesMark(tone: Tone) {
    Text(stringResource(R.string.brief_decides), style = body.copy(fontSize = 12.sp, lineHeight = 14.sp, fontWeight = FontWeight.SemiBold, color = toneColor(tone)), maxLines = 1, softWrap = false)
}

/**
 * Under the gloss of the factor that decided the day's tone, that it did; under a voice with a tone
 * that did not (ROADMAP U6), that its lists still decide the works they name.
 */
@Composable
private fun DecidesNote(a: Annotation) {
    if (a.decides) {
        Text(stringResource(R.string.brief_decides_note), style = body.copy(fontSize = 14.sp, color = toneColor(a.tone)))
    } else if (a.outline && a.tone != Tone.NEUTRAL) {
        Text(stringResource(R.string.brief_outweighed_note), style = body.copy(fontSize = 14.sp, lineHeight = 20.sp, color = Palette.muted))
    }
}

/**
 * One annotation's texts as its sheet shows them ([SheetText]): a Tibetan word's bracket at its first mention on the
 * sheet only, the family's line only over its first entry, and what the almanac adds under the fold.
 */
private data class BodyText(
    val title: String,
    val subtitle: String?,
    val gloss: String,
    val note: String?,
    val reading: SheetText.Shown?,
    /** The reading's rows, then how the entry was worked out. */
    val rows: List<Pair<String, String>>,
    /** The rows under "More from the almanac", and the lines of the rites and spirits only they name. */
    val more: List<Pair<String, String>>,
) {
    /** Every text that stands open, for the words it names. */
    val open: List<String>
        get() = listOfNotNull(title, gloss, note, reading?.about, reading?.summary) + reading?.good.orEmpty() + reading?.avoid.orEmpty() + rows.map { it.second }
}

/** [a]'s texts, [text] having shown what stands above it; [about] false where the sheet has the family's line already. */
@Composable
private fun bodyText(a: Annotation, large: Boolean, text: SheetText, about: Boolean): BodyText {
    val title = text.show(a.title)
    val subtitle = if (large) null else a.subtitle?.let(text::show)
    // An entry with no gloss of its own (the year of age's rows) shows its tone alone, not " · unlucky".
    val gloss = if (a.english.isBlank()) toneLabel(a.tone).replaceFirstChar(Char::uppercase) else stringResource(R.string.sheet_gloss_tone, a.english, toneLabel(a.tone))
    val shownGloss = text.show(gloss)
    val note = a.note?.let(text::show)
    a.tibetan?.let { (wylie, _) -> text.name(wylie) }
    val reading = a.reading?.let { text.reading(it, about) }
    return BodyText(
        title, subtitle, shownGloss, note, reading,
        rows = reading?.rows.orEmpty().map { (row, value) -> row.label to value } + shownDetails(a.details, text),
        more = reading?.more.orEmpty().map { (row, value) -> row.label to value },
    )
}

/** [details] without the *Tibetan* row of a word the sheet has named above with its bracket. */
@Composable
private fun shownDetails(details: List<Pair<String, String>>, text: SheetText): List<Pair<String, String>> {
    val tibetan = stringResource(R.string.row_tibetan)
    return details.map { (label, value) -> label to text.show(value) }
        .filter { (label, value) -> label != tibetan || value.any { it in '\u0F00'..'\u0FFF' } }
}

/**
 * The reading of an annotation, as a bottom sheet; its sources are in About & sources, not on the
 * sheet (SPEC §8.1). With [onElect] each wording of its lists opens its works among [offered], each
 * choosing a day for it (ROADMAP E2, E5): the Tibetan election's works by default, the 旧暦's on the
 * 旧暦 page.
 */
@Composable
fun ReadingSheet(
    a: Annotation,
    onElect: ((Activity) -> Unit)? = null,
    offered: Set<Activity> = Election.OFFERED,
    onDismiss: () -> Unit,
) {
    // The whole sheet's texts in one pass, in the order it shows them, each time it is composed: a bracket belongs
    // to its word's first mention, so no part may take its text on its own.
    val text = SheetText()
    val grouped = a.parts.isNotEmpty()
    val title = if (grouped) text.show(a.title) else ""
    val english = if (grouped) text.show(a.english) else ""
    val details = if (grouped) shownDetails(a.details, text) else emptyList()
    val abouts = mutableSetOf<String>()
    val bodies = (if (grouped) a.parts else listOf(a)).map { it to bodyText(it, !grouped, text, about = it.reading?.aboutKey?.let(abouts::add) ?: false) }
    val told = Words.told(abouts)
    val words = Words.on(listOf(title, english) + details.map { it.second } + bodies.flatMap { (_, t) -> t.open }, but = told)
    Sheet(onDismiss, dragHandle = { ToneBand(a.tone) }) {
        Column(
            Modifier
                .verticalScroll(rememberScrollState())
                .padding(start = 24.dp, end = 24.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            if (grouped) {
                Text(withTibetan(title), style = body.copy(fontSize = 22.sp, fontWeight = FontWeight.SemiBold))
                Text(withTibetan(english), style = body.copy(color = Palette.muted))
                DecidesNote(a)
                // The verdict's own rows, such as the haircut's good hours and hours to avoid.
                if (details.isNotEmpty()) DetailsBlock(details, rowLabelWidth())
                a.diagram?.let { SheetDiagram(text, it) }
            }
            bodies.forEachIndexed { i, (part, shown) ->
                if (grouped) Box(Modifier.fillMaxWidth().height(1.dp).background(Palette.line))
                ReadingBody(part, shown, text, i, large = !grouped, words + told, onElect, offered)
            }
            if (words.isNotEmpty()) {
                Box(Modifier.fillMaxWidth().height(1.dp).background(Palette.line))
                WordLines(stringResource(R.string.sheet_words), words)
            }
        }
    }
}

/** A diagram of the sheet whose texts are [text]. */
@Composable
private fun SheetDiagram(text: SheetText, diagram: @Composable () -> Unit) =
    CompositionLocalProvider(LocalSheetText provides text) { Centered(diagram) }

/**
 * One annotation's term, gloss, diagram, reading and workings, in a reading sheet, in the reader's
 * order (SPEC §8.1, §10.3): the family's one line, what a thing of this kind is, the paragraph, the "good for" and
 * "avoid" lists, the reading's rows in [ReadingRow]'s order, then the workings rows, how the entry was counted, in
 * one label column, and last, folded, what the almanac adds. [shown] are its texts, [text] the sheet's, [index] its place on the
 * sheet, [words] the lines of the words the sheet explains already, at its foot or under a title.
 */
@Composable
private fun ReadingBody(a: Annotation, shown: BodyText, text: SheetText, index: Int, large: Boolean, words: List<String>, onElect: ((Activity) -> Unit)?, offered: Set<Activity>) {
    val labelWidth = rowLabelWidth()
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                ToneDot(a.tone)
                Text(
                    withTibetan(shown.title),
                    style = when {
                        a.titleIsKanji -> body.copy(fontFamily = Mincho, fontWeight = FontWeight.Bold, fontSize = if (large) 28.sp else 22.sp)
                        large -> body.copy(fontSize = 22.sp, fontWeight = FontWeight.SemiBold)
                        else -> body.copy(fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                    },
                )
            }
            shown.subtitle?.let { Text(withTibetan(it), style = body.copy(fontSize = 13.sp, lineHeight = 18.sp, color = Palette.faint)) }
            Text(withTibetan(shown.gloss), style = body.copy(color = Palette.muted, lineHeight = 22.sp))
            shown.reading?.about?.let { Text(withTibetan(it), style = body.copy(fontSize = 14.sp, lineHeight = 20.sp, color = Palette.muted)) }
            DecidesNote(a)
            shown.note?.let { Text(withTibetan(it), style = body.copy(fontSize = 14.sp, lineHeight = 20.sp, color = Palette.muted)) }
            a.tibetan?.let { (wylie, english) ->
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        stringResource(R.string.row_tibetan),
                        style = rowLabelStyle,
                        modifier = Modifier.width(labelWidth).alignByBaseline(),
                    )
                    TibetanTerm(wylie, english, size = 18.sp, modifier = Modifier.alignByBaseline())
                }
            }
            a.diagram?.let { SheetDiagram(text, it) }
            val r = a.reading
            val t = shown.reading
            if (r == null || t == null) {
                // A part that is one row of another reading (the Health screen's illness rows) shows that row alone.
                if (shown.rows.isNotEmpty()) DetailsBlock(shown.rows, labelWidth) else Text(stringResource(R.string.sheet_no_reading), style = body.copy(color = Palette.faint))
                return@Column
            }
            if (t.summary.isNotBlank()) Text(withTibetan(t.summary), style = body.copy(fontSize = 16.sp, lineHeight = 23.sp))
            if (t.good.isNotEmpty()) ListBlock(stringResource(R.string.good_for), r.goodKeys, t.good, Palette.good, onElect, offered)
            if (t.avoid.isNotEmpty()) ListBlock(stringResource(R.string.avoid), r.avoidKeys, t.avoid, Palette.bad, onElect, offered)
            if (shown.rows.isNotEmpty()) DetailsBlock(shown.rows, labelWidth)
            if (shown.more.isNotEmpty()) MoreBlock(shown.more, index, labelWidth, words)
    }
}

/**
 * The rows the almanac adds to the day's ruling, omens for a birth or a death and the like, folded under one line
 * that names them (ROADMAP X13, the owner's D35); opened, they bring the lines of the words only they name.
 */
@Composable
private fun MoreBlock(rows: List<Pair<String, String>>, index: Int, labelWidth: Dp, words: List<String>) {
    var open by rememberSaveable(index) { mutableStateOf(false) }
    val title = stringResource(R.string.sheet_more)
    val state = stringResource(if (open) R.string.sheet_more_open else R.string.sheet_more_closed)
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Column(
            Modifier
                .fillMaxWidth()
                .heightIn(min = 48.dp)
                .clickable(role = Role.Button) { open = !open }
                .semantics { stateDescription = state }
                .padding(vertical = 6.dp),
            verticalArrangement = Arrangement.Center,
        ) {
            Text("$title ${if (open) "−" else "+"}", style = body.copy(fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = Palette.saffron))
            if (!open) Text(rows.joinToString(" · ") { it.first }, style = body.copy(fontSize = 13.sp, lineHeight = 18.sp, color = Palette.faint))
        }
        if (open) {
            DetailsBlock(rows, labelWidth)
            val own = Words.on(rows.map { it.second }, but = words)
            if (own.isNotEmpty()) WordLines(null, own)
        }
    }
}

/** The rites and spirits a sheet names, a line for each, for a reader who meets them for the first time (ROADMAP X12). */
@Composable
private fun WordLines(title: String?, lines: List<String>) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        title?.let { Text(it, style = body.copy(fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = Palette.muted)) }
        lines.forEach { Text(it, style = body.copy(fontSize = 13.sp, lineHeight = 19.sp, color = Palette.muted)) }
    }
}

private val rowLabelStyle: TextStyle get() = body.copy(fontSize = 13.sp, color = Palette.muted)

/**
 * The label column of a sheet's rows (ROADMAP X2): as wide as the longest of the reading rows'
 * labels in the shown language, on one line at the phone's font scale, so that "Spirits that harm"
 * and "Рождение сегодня" never break; never under 112 dp, and at most half the sheet, where
 * a longer label wraps. Every sheet in a language has the same column.
 */
@Composable
private fun rowLabelWidth(): Dp {
    val measurer = rememberTextMeasurer()
    val density = LocalDensity.current
    val labels = ReadingRow.entries.map { it.label }
    val widest = remember(labels, density) { labels.maxOf { measurer.measure(it, rowLabelStyle).size.width } }
    val sheet = minOf(LocalConfiguration.current.screenWidthDp.dp, 640.dp) - 48.dp
    return with(density) { widest.toDp() }.coerceIn(112.dp, maxOf(112.dp, sheet * 0.5f))
}

/** Label and value rows under a reading: its rows, then how its entry was worked out. */
@Composable
private fun DetailsBlock(rows: List<Pair<String, String>>, labelWidth: Dp) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        for ((label, value) in rows) {
            // Label and value share their first baseline: a value with Tibetan script has a taller line.
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(label, style = rowLabelStyle, modifier = Modifier.width(labelWidth).alignByBaseline())
                val style = body.copy(fontSize = 14.sp, lineHeight = 20.sp)
                if (value.startsWith("• ")) {
                    // A Together's rites, one to a line, each wrapping under its own text.
                    Column(Modifier.weight(1f).alignByBaseline(), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        value.split('\n').forEach { line ->
                            Row {
                                Text("•", style = style, modifier = Modifier.width(14.dp))
                                Text(withTibetan(line.removePrefix("• ")), style = style)
                            }
                        }
                    }
                } else {
                    Text(withTibetan(value), style = style, modifier = Modifier.weight(1f).alignByBaseline())
                }
            }
        }
    }
}

/**
 * A reading's list, its wordings [items] under their catalog [keys]. With [onElect], a wording that
 * names works among [offered] opens a balloon of them, each choosing a day for it.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ListBlock(title: String, keys: List<String>, items: List<String>, color: Color, onElect: ((Activity) -> Unit)?, offered: Set<Activity>) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(title, style = body.copy(fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = color))
        if (onElect == null) {
            Text(withTibetan(items.joinToString(" · ")), style = body.copy(lineHeight = 21.sp))
            return@Column
        }
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items.forEachIndexed { i, item ->
                val works = Activities.of(listOf(keys[i])).filter { it in offered }
                var open by remember { mutableStateOf(false) }
                // The separator stays with its word, so that no line starts with one. The words of a line share
                // a baseline: a wording with Tibetan script has a taller line, and centring would drop its neighbours.
                Box(Modifier.alignByBaseline()) {
                    Text(
                        withTibetan(if (i < items.lastIndex) "$item ·" else item),
                        style = body.copy(lineHeight = 21.sp),
                        modifier = if (works.isEmpty()) Modifier.padding(vertical = 4.dp) else Modifier
                            .clickable(role = Role.Button) { open = !open }
                            .padding(vertical = 4.dp),
                    )
                    if (open) {
                        Balloon(
                            listOf(BalloonRow(title, item)),
                            actions = works.map { w -> BalloonAction(stringResource(R.string.election_choose_work, w.english)) { onElect(w) } },
                            onDismiss = { open = false },
                        )
                    }
                }
            }
        }
    }
}

/** The top of a reading sheet: a band in the reading's tone, then the drag handle. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ToneBand(tone: Tone) {
    Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        Box(Modifier.fillMaxWidth().height(5.dp).background(toneColor(tone)))
        BottomSheetDefaults.DragHandle()
    }
}
