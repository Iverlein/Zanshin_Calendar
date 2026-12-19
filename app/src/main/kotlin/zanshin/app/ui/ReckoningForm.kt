/* This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/. */

package zanshin.app.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.iverlein.zanshin.R
import zanshin.app.LocalLabels
import zanshin.core.kyureki.Tone
import zanshin.core.texts.Catalog

/*
 * One form for every reckoning (ROADMAP U32): the answer, what to do, what to watch, read further (the sections
 * folded, each a line with its count and marks) and how it is reckoned. The pieces shared by the reckonings' views.
 */

/** [mark] centred on the first line of a text beside it whose line height is [lineHeight], at any font scale. */
@Composable
internal fun FirstLine(lineHeight: TextUnit, mark: @Composable () -> Unit) {
    val height = with(LocalDensity.current) { lineHeight.toDp() }
    Box(Modifier.height(height), contentAlignment = Alignment.Center) { mark() }
}

/**
 * The answer (U32): a raised card with the verdict's mark and its sentence, the figure it rests on under it, and what
 * [more] adds; a tap opens [onClick], the sheet of the reading the verdict is.
 */
@Composable
internal fun AnswerCard(tone: Tone, verdict: String, figure: String?, onClick: (() -> Unit)?, more: @Composable () -> Unit = {}) {
    Column(
        Modifier
            .padding(top = 4.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Palette.raised)
            .let { if (onClick == null) it else it.clickable(role = Role.Button, onClick = onClick) }
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            FirstLine(23.sp) { ToneDot(tone, size = 12.dp) }
            Text(verdict, style = body.copy(fontSize = 17.sp, lineHeight = 23.sp, fontWeight = FontWeight.Medium), modifier = Modifier.weight(1f))
        }
        if (figure != null) Text(figure, style = body.copy(fontSize = 13.sp, lineHeight = 18.sp, color = Palette.muted))
        more()
    }
}

/** The four aspects or any named marks in a row that wraps: each [marks] entry a mark and its name, [bold] the one in bold. */
@Composable
internal fun MarkRow(marks: List<Pair<Tone, String>>, spoken: List<String>, bold: Int? = null) {
    FlowRow(horizontalArrangement = Arrangement.spacedBy(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
        marks.forEachIndexed { i, (tone, name) ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.semantics(mergeDescendants = true) { contentDescription = spoken[i] },
            ) {
                ToneDot(tone, size = 9.dp)
                Text(name, style = body.copy(fontSize = 14.sp, fontWeight = if (i == bold) FontWeight.SemiBold else FontWeight.Normal))
            }
        }
    }
}

/**
 * What to do (U32): the remedies of the readings the answer gathers, the catalog keys [keys] whose `.remedy` is their
 * Remedy row (`gatheredRemedies`), each on a line of its own in the reading's words; [none] where there is none. Past
 * [SHOWN] the rest wait behind "N more", opened in place, so that the page stays short and nothing is taken out.
 */
@Composable
internal fun WhatToDo(keys: List<String>, none: String) {
    Section(stringResource(R.string.form_what_to_do))
    if (keys.isEmpty()) {
        Text(none, style = body.copy(fontSize = 14.sp, lineHeight = 20.sp, color = Palette.muted))
        return
    }
    val labels = LocalLabels.current
    var all by rememberSaveable(keys) { mutableStateOf(false) }
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        (if (all) keys else keys.take(SHOWN)).forEach { k ->
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                FirstLine(21.sp) { Box(Modifier.size(5.dp).clip(RoundedCornerShape(50)).background(Palette.saffron)) }
                Text(
                    withTibetan(Catalog.text("$k.remedy").replaceFirstChar { it.uppercase(labels.locale) }),
                    style = body.copy(fontSize = 15.sp, lineHeight = 21.sp),
                    modifier = Modifier.weight(1f),
                )
            }
        }
        if (!all && keys.size > SHOWN) {
            Text(
                labels.plural(R.plurals.form_more, keys.size - SHOWN),
                style = body.copy(fontSize = 15.sp, color = Palette.saffron),
                modifier = Modifier
                    .heightIn(min = 40.dp)
                    .clickable(role = Role.Button) { all = true }
                    .padding(vertical = 8.dp),
            )
        }
    }
}

/** The remedies shown before "N more". */
private const val SHOWN = 3

/**
 * A section folded (U32, D39): its name, how many readings it holds and their marks on the line under it, opened in
 * place by a tap and kept open while the screen is ([key] tells it apart). The page above does not move when it opens.
 */
@Composable
internal fun Fold(title: String, key: String, tones: List<Tone>, count: Int, content: @Composable () -> Unit) {
    var open by rememberSaveable(key) { mutableStateOf(false) }
    val labels = LocalLabels.current
    val state = stringResource(if (open) R.string.menu_group_open else R.string.menu_group_closed)
    Column {
        Row(
            Modifier
                .fillMaxWidth()
                .heightIn(min = 52.dp)
                .clickable(role = Role.Button) { open = !open }
                .semantics { stateDescription = state }
                .padding(top = 10.dp, bottom = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(title.uppercase(labels.locale), style = body.copy(fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Palette.muted, letterSpacing = 1.sp, lineHeight = 16.sp))
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (tones.any { it != Tone.NEUTRAL }) {
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(3.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            tones.filter { it != Tone.NEUTRAL }.take(MARKS).forEach { ToneDot(it, size = 8.dp) }
                        }
                    }
                    Text(labels.plural(R.plurals.form_readings, count), style = body.copy(fontSize = 13.sp, color = Palette.faint, lineHeight = 17.sp))
                }
            }
            Icon(Icons.ChevronDown, contentDescription = null, tint = Palette.muted, modifier = Modifier.size(18.dp).rotate(if (open) 180f else 0f))
        }
        AnimatedVisibility(open, enter = expandVertically(expandFrom = Alignment.Top), exit = shrinkVertically(shrinkTowards = Alignment.Top)) {
            Column(Modifier.padding(bottom = 8.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) { content() }
        }
    }
}

/** The most marks a folded section's line draws: past them the count says the rest. */
private const val MARKS = 16
