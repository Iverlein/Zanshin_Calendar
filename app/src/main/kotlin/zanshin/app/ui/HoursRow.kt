/* This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/. */

package zanshin.app.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.CustomAccessibilityAction
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.customActions
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.iverlein.zanshin.R
import zanshin.app.LocalLabels
import zanshin.core.kyureki.Tone
import zanshin.core.texts.DaySummary
import zanshin.core.texts.HoursShortForm
import zanshin.core.texts.Texts
import zanshin.core.tibetan.HourSign
import zanshin.core.tibetan.TibetanDay
import zanshin.core.tibetan.risingSign

/**
 * The hours on the leaf (ROADMAP U6, U28, SPEC §10.3): the combination period, the one factor the texts put above
 * every factor of the day (WB vol. 2, p. 376). A strip of the twelve two-hour periods from 05:00, each coloured by
 * the White Beryl's verdict on the sign rising in it, with the present moment marked on today's page; under it,
 * today, one line: the present period's side and the hour it lasts to ("now good, until 19:00"). A tap opens the
 * hours panel through [onHour] at the present hour; the runs against the day's tone are read there (D31). Nothing
 * is weighed anew. Screen readers get the present hour with its sign and every run's full times, with an action
 * for each.
 */
@Composable
fun HoursRow(summary: DaySummary, day: TibetanDay, hourSigns: List<HourSign>, current: Int?, nowMinute: Int?, onHour: (Int?) -> Unit) {
    val hours = summary.hours ?: return
    val labels = LocalLabels.current
    val periods = remember(day.month) { (0 until 12).map { risingSign(day.month, it) } }
    val tones = remember(periods) { periods.map { Texts.DUS_SBYOR.getValue(it).first } }
    val label = stringResource(R.string.hours_row_label)
    val openHour = stringResource(R.string.hours_open)
    val nowText = current?.let { i ->
        val sign = periods[i]
        stringResource(
            R.string.hours_row_now,
            hourName(hourSigns[i], labels),
            hourSpan(hourSigns[i]),
            sign.english,
            stringResource(if (tones[i] == Tone.GOOD) R.string.hours_period_good else R.string.hours_period_bad),
        )
    }
    // The present side and the hour it lasts to, at the latest the day's end at 05:00.
    val nowShort = current?.let { i ->
        var last = i
        while (last < 11 && tones[last + 1] == tones[i]) last++
        stringResource(if (tones[i] == Tone.GOOD) R.string.leaf_now_good else R.string.leaf_now_avoid, "%02d:00".format(HoursShortForm.startHour(last + 1)))
    }
    // Every run's times for screen readers, each with an action that opens its hour.
    val runs = hours.periods.map { clockSpan(5 * 60 + it.first * 120, it.count * 120) to it }
    val runLabels = mapOf(Tone.GOOD to stringResource(R.string.brief_hours_good), Tone.BAD to stringResource(R.string.brief_hours_bad))
    val spoken = label + ": " + (nowText?.let { "$it; " } ?: "") + runLabels.entries.joinToString("; ") { (tone, name) ->
        name + " " + runs.filter { it.second.tone == tone }.joinToString { it.first }
    }
    Column(
        Modifier
            .fillMaxWidth()
            .heightIn(min = 44.dp)
            .clickable(role = Role.Button, onClickLabel = openHour) { onHour(current) }
            .clearAndSetSemantics {
                contentDescription = spoken
                customActions = runs.map { (time, run) -> CustomAccessibilityAction("$openHour, $time") { onHour(run.first); true } }
            }
            .padding(vertical = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        HourStrip(tones, nowMinute, Modifier.fillMaxWidth())
        if (nowShort != null && current != null) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ToneDot(tones[current])
                Text(nowShort, style = body.copy(fontSize = 14.sp, lineHeight = 19.sp, color = Palette.muted))
            }
        }
    }
}

/**
 * The twelve two-hour periods from 05:00 as a strip, each coloured by its combination period's tone and
 * those to avoid at half height (ROADMAP U22), the clock hour under every third, and the present minute as a mark. A tap on it is the row's, which
 * opens the panel at the present hour: a tap by period opened whatever hour the finger fell on.
 */
@Composable
private fun HourStrip(tones: List<Tone>, nowMinute: Int?, modifier: Modifier = Modifier) {
    val measurer = rememberTextMeasurer()
    val labelStyle = TextStyle(fontFamily = Figtree, fontSize = 12.sp, color = Palette.faint)
    val description = stringResource(R.string.hours_strip_description)
    // The bar, a gap, and the clock hours under it, as tall as they are set at the font scale.
    val labelHeight = with(LocalDensity.current) { remember(this, labelStyle) { measurer.measure("05", labelStyle).size.height }.toDp() }
    Canvas(
        modifier
            .height(12.dp + labelHeight)
            .clearAndSetSemantics { contentDescription = description },
    ) {
        val gap = 2.dp.toPx()
        val bar = 10.dp.toPx()
        val cell = (size.width - gap * 11) / 12
        for (i in 0 until 12) {
            // A period to avoid at half the height of one to be accomplished (ROADMAP U22), on the same foot: the
            // strip is read by its height as well as its colour.
            val height = if (tones[i] == Tone.BAD) bar / 2 else bar
            drawRoundRect(
                color = toneColor(tones[i]).copy(alpha = 0.8f),
                topLeft = Offset(i * (cell + gap), bar - height),
                size = Size(cell, height),
                cornerRadius = CornerRadius(2.dp.toPx()),
            )
            if (i % 3 == 0) {
                val text = measurer.measure("%02d".format((5 + i * 2) % 24), labelStyle)
                drawText(text, topLeft = Offset(i * (cell + gap), bar + 2.dp.toPx()))
            }
        }
        nowMinute?.let { m ->
            val x = ((m - 5 * 60 + 1440) % 1440) / 1440f * size.width
            drawLine(Palette.saffron, Offset(x, -2.dp.toPx()), Offset(x, bar + 2.dp.toPx()), strokeWidth = 2.dp.toPx())
        }
    }
}
