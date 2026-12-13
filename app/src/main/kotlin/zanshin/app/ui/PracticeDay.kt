/* This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/. */

package zanshin.app.ui

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.layout.Placeable
import androidx.compose.ui.layout.SubcomposeLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.iverlein.zanshin.R
import zanshin.core.texts.Texts
import zanshin.core.tibetan.SpecialDay
import zanshin.core.tibetan.TibetanFestival
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt

/*
 * The practice days of the month and the festivals on the Tibetan page (SPEC §10.3): the date stands in an aureole,
 * as a buddha's image does, on a lotus seat, with an emblem at its crown, painted in the manner of a Central Tibetan
 * thangka (ROADMAP T6.1, T6.2; the pictures cut by tools/practice_frames.py), and the day's name under it opens a
 * balloon with what is practised.
 */

/** The picture of a day, [w] × [h] dp, with the numeral's window from ([x0], [y0]) to ([x1], [y1]). */
class Frame internal constructor(@DrawableRes val res: Int, val w: Float, val h: Float, val x0: Float, val y0: Float, val x1: Float, val y1: Float)

// The large paintings, the practice days', the festivals' and the 旧暦 festivals', share one geometry, the numeral's window inside the
// plain disc (tools/practice_frames.py).
fun largeFrame(@DrawableRes res: Int) = Frame(res, 250f, 258f, 54f, 72f, 196f, 186f)

/**
 * The frame of a festival, which on a practice day stands in place of the day's own (T6.2, T6.4).
 */
fun frameOf(festival: TibetanFestival): Frame = when (festival) {
    TibetanFestival.LOSAR -> R.drawable.festival_losar
    TibetanFestival.CHOTRUL_DUCHEN -> R.drawable.festival_chotrul_duchen
    TibetanFestival.BIRTH -> R.drawable.festival_birth
    TibetanFestival.SAGA_DAWA_DUCHEN -> R.drawable.festival_saga_dawa_duchen
    TibetanFestival.ZAMLING_CHISANG -> R.drawable.festival_zamling_chisang
    TibetanFestival.CHOKHOR_DUCHEN -> R.drawable.festival_chokhor_duchen
    TibetanFestival.ENTRY_INTO_WOMB -> R.drawable.festival_entry_into_womb
    TibetanFestival.LHABAB_DUCHEN -> R.drawable.festival_lhabab_duchen
    TibetanFestival.PROTECTORS -> R.drawable.festival_protectors
    TibetanFestival.MIPHAM -> R.drawable.festival_mipham
    TibetanFestival.GURU_BIRTH -> R.drawable.festival_guru_birth
    TibetanFestival.JIGME_LINGPA -> R.drawable.festival_jigme_lingpa
    TibetanFestival.DUDJOM -> R.drawable.festival_dudjom
    TibetanFestival.LONGCHENPA -> R.drawable.festival_longchenpa
}.let(::largeFrame)

/** The frame of a practice day. */
fun frameOf(day: SpecialDay): Frame {
    return when (day) {
        SpecialDay.EIGHTH -> largeFrame(R.drawable.practice_8)
        SpecialDay.TENTH -> largeFrame(R.drawable.practice_10)
        SpecialDay.FULL_MOON -> largeFrame(R.drawable.practice_15)
        SpecialDay.TWENTY_FIFTH -> largeFrame(R.drawable.practice_25)
        SpecialDay.TWENTY_NINTH -> largeFrame(R.drawable.practice_29)
        SpecialDay.NEW_MOON -> largeFrame(R.drawable.practice_30)
        SpecialDay.NINTH, SpecialDay.TWENTY_FOURTH -> Frame(R.drawable.practice_small, 170f, 172f, 26f, 41f, 144f, 137f)
    }
}

/** The accent of a practice day: saffron for the buddhas and the guru, vermilion for the ḍākinīs and the protectors. */
fun practiceColor(day: SpecialDay): Color = when (day) {
    SpecialDay.TWENTY_FIFTH, SpecialDay.TWENTY_NINTH, SpecialDay.NINTH, SpecialDay.TWENTY_FOURTH -> Palette.vermilion
    else -> Palette.saffron
}

/**
 * [content], the day's numeral, in the painted [frame]: the picture is scaled so that its window holds the
 * numeral, whatever the font scale, and the numeral stands at the window's centre. Where the width is short of
 * that, the picture is made smaller to fit and the numeral with it.
 */
@Composable
fun FrameOrnament(frame: Frame, content: @Composable () -> Unit) {
    val f = frame
    val painter = painterResource(f.res)
    Layout(content = {
        Image(painter, contentDescription = null, contentScale = ContentScale.FillBounds)
        content()
    }) { measurables, constraints ->
        val numeral = measurables[1].measure(Constraints())
        // Pixels per dp of the picture: by the numeral's height, or its width when it is wider than the window.
        val wanted = max(numeral.height / (f.y1 - f.y0), numeral.width / (f.x1 - f.x0))
        val s = if (constraints.hasBoundedWidth) min(wanted, constraints.maxWidth / f.w) else wanted
        val width = (f.w * s).roundToInt()
        val height = (f.h * s).roundToInt()
        val picture = measurables[0].measure(Constraints.fixed(width, height))
        layout(width, height) {
            picture.place(0, 0)
            val x = ((f.x0 + f.x1) / 2 * s - numeral.width / 2f).roundToInt()
            val y = ((f.y0 + f.y1) / 2 * s - numeral.height / 2f).roundToInt()
            if (s < wanted) numeral.placeWithLayer(x, y) { scaleX = s / wanted; scaleY = s / wanted } else numeral.place(x, y)
        }
    }
}

/**
 * The day's numeral [figure], bare or in its painted frame, with [label] ("from dawn") beside it: the label keeps
 * the width of its longest word, so that it never breaks inside one, and the figure takes the rest. [tone], the
 * Tibetan day's tone (ROADMAP U23, D27), stands under the label, beside the numeral, where each of its short lines
 * fits whole there and the whole beside the numeral's height; otherwise it is set as one line under the numeral,
 * above the month (a festival's frame, a large font, Russian). Which of the two is found by measuring the lines.
 */
@Composable
fun DayHeadline(figure: @Composable () -> Unit, label: @Composable () -> Unit, tone: (@Composable (beside: Boolean) -> Unit)? = null) {
    SubcomposeLayout { constraints ->
        val bounded = constraints.hasBoundedWidth
        val gap = 12.dp.roundToPx()
        val toneGap = 10.dp.roundToPx()
        val text = subcompose("label") { Box { label() } }.single()
        val least = text.minIntrinsicWidth(Constraints.Infinity)
        val figureMax = if (bounded) (constraints.maxWidth - gap - least).coerceAtLeast(0) else Constraints.Infinity
        val placedFigure = subcompose("figure") { Box { figure() } }.single().measure(Constraints(maxWidth = figureMax))
        val free = if (bounded) (constraints.maxWidth - placedFigure.width - gap).coerceAtLeast(0) else Constraints.Infinity
        val placedText = text.measure(Constraints(maxWidth = free))
        var beside: Placeable? = null
        var under: Placeable? = null
        if (tone != null) {
            val b = subcompose("beside") { Box { tone(true) } }.single()
            val fits = b.maxIntrinsicWidth(Constraints.Infinity) <= free &&
                placedText.height + toneGap + b.maxIntrinsicHeight(free) <= placedFigure.height
            if (fits) {
                beside = b.measure(Constraints(maxWidth = free))
            } else {
                val full = if (bounded) constraints.maxWidth else Constraints.Infinity
                under = subcompose("under") { Box { tone(false) } }.single().measure(Constraints(maxWidth = full))
            }
        }
        val right = placedText.height + (beside?.let { toneGap + it.height } ?: 0)
        val top = max(placedFigure.height, right)
        val width = maxOf(placedFigure.width + gap + max(placedText.width, beside?.width ?: 0), under?.width ?: 0)
        layout(if (bounded) min(width, constraints.maxWidth) else width, top + (under?.let { toneGap + it.height } ?: 0)) {
            placedFigure.place(0, 0)
            placedText.place(placedFigure.width + gap, 0)
            beside?.place(placedFigure.width + gap, placedText.height + toneGap)
            under?.place(0, top + toneGap)
        }
    }
}

/**
 * The practice day's name under the numeral, opening a balloon with the day's reading and its rows (the practice,
 * when it is strong); a skipped date's day says where it comes from.
 */
@Composable
fun PracticeLine(day: SpecialDay, movedFrom: Int?, open: Boolean, onToggle: () -> Unit) {
    val reading = Texts.SPECIAL_DAY.getValue(day)
    Column {
        BalloonText(
            text = withTibetan(day.english),
            style = body.copy(fontSize = 19.sp, fontWeight = FontWeight.Medium, color = practiceColor(day), lineHeight = 25.sp),
            open = open,
            onToggle = onToggle,
            lead = reading.summary,
            rows = reading.rows.map { (row, text) -> BalloonRow(row.label, text, stacked = true) },
        )
        movedFrom?.let { Text(stringResource(R.string.tib_moved_from_day, it), style = body.copy(fontSize = 14.sp, color = Palette.muted)) }
    }
}
