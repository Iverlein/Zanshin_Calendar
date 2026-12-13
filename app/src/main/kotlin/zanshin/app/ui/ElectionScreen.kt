/* This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/. */

package zanshin.app.ui

import android.util.LruCache
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.iverlein.zanshin.R
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import zanshin.app.LocalLabels
import zanshin.app.civilSpan
import zanshin.core.kyureki.Tone
import zanshin.core.texts.Activity
import zanshin.core.texts.ActivityFamily
import zanshin.core.texts.Election
import zanshin.core.tibetan.Couple
import zanshin.core.tibetan.DepartureDay
import zanshin.core.texts.ElectionDay
import zanshin.core.texts.ElectionMonth
import zanshin.core.texts.ElectionSpan
import zanshin.core.texts.KyurekiElection
import zanshin.core.texts.KyurekiElectionDay
import zanshin.core.texts.KyurekiElectionMonth
import zanshin.core.texts.KyurekiSpan
import zanshin.core.texts.SummaryEntry
import zanshin.core.texts.PeriodRun
import zanshin.core.texts.VerdictBy
import java.time.LocalDate

/** The spans offered, in Tibetan months from the shown day's (ROADMAP E2). */
private val SPANS = listOf(1 to R.string.election_span_1, 3 to R.string.election_span_3, Election.MAX_MONTHS to R.string.election_span_12)

/** Spans weighed once and kept, per start, length and birth date: a year is some 380 day summaries (ROADMAP E1). */
private object Spans {
    private val cache = LruCache<Triple<LocalDate, Int, LocalDate?>, ElectionSpan>(4)

    fun of(from: LocalDate, months: Int, birth: LocalDate?): ElectionSpan =
        cache[Triple(from, months, birth)] ?: ElectionSpan.of(from, months, birth).also { cache.put(Triple(from, months, birth), it) }
}

/** The 旧暦 spans, kept the same way (ROADMAP E5). */
private object KyurekiSpans {
    private val cache = LruCache<Triple<LocalDate, Int, LocalDate?>, KyurekiSpan>(4)

    fun of(from: LocalDate, months: Int, birth: LocalDate?): KyurekiSpan =
        cache[Triple(from, months, birth)] ?: KyurekiSpan.of(from, months, birth).also { cache.put(Triple(from, months, birth), it) }
}

/**
 * The election (SPEC §10.8, ROADMAP E2): [work] picked from the families of the works some list
 * names, or by search; then the span from [from], the shown day, its days as a grid per Tibetan
 * month with the work's hours in each (E3), and under them the good days, best first, each opening
 * its workings and from there its day page through [onOpenDay]. With [birth] set the person's days
 * of WB's p. 338 are not offered (E6). With [kyureki], the 旧暦's (E5): a grid per 旧暦 month, the
 * days named good in date order and the disputed days apart, unranked.
 */
@Composable
fun ElectionScreen(
    from: LocalDate,
    birth: LocalDate?,
    kyureki: Boolean,
    work: Activity?,
    onWork: (Activity?) -> Unit,
    /** The person and their spouse, for the bride's going on the bride's works (ROADMAP P3); none without a spouse. */
    couple: Couple? = null,
    onOpenDay: (LocalDate) -> Unit,
    onBack: () -> Unit,
) {
    var months by rememberSaveable { mutableStateOf(1) }
    Column(
        Modifier
            .fillMaxSize()
            .background(Palette.ink)
            .windowInsetsPadding(WindowInsets.safeDrawing),
    ) {
        Row(Modifier.fillMaxWidth().heightIn(min = 64.dp).padding(start = 6.dp, top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) { Icon(Icons.ChevronLeft, contentDescription = stringResource(R.string.back), tint = Palette.text) }
            Text(stringResource(R.string.election_title), style = body.copy(fontSize = 18.sp, fontWeight = FontWeight.SemiBold))
        }
        when {
            work == null -> WorkPicker(if (kyureki) KyurekiElection.WORKS else Election.WORKS, onWork)
            kyureki -> KyurekiResult(from, birth, work, months, { months = it }, onChange = { onWork(null) }, onOpenDay)
            else -> Result(from, birth, work, months, { months = it }, onChange = { onWork(null) }, onOpenDay, couple)
        }
    }
}

/**
 * The works by family, each family opening its works, and a search over their names in the app's language,
 * under [prompt]. With [checked] a work is ticked rather than picked: the Works section's chooser (ROADMAP U19).
 */
@Composable
internal fun WorkPicker(
    offered: Map<ActivityFamily, List<Activity>>,
    onWork: (Activity) -> Unit,
    prompt: String = stringResource(R.string.election_pick),
    checked: Set<Activity>? = null,
) {
    var query by rememberSaveable { mutableStateOf("") }
    var open by rememberSaveable { mutableStateOf<String?>(null) }
    val locale = LocalLabels.current.locale
    val matches = remember(query, locale, offered) {
        val q = query.trim().lowercase(locale)
        if (q.isEmpty()) emptyList() else offered.values.flatten().filter { q in it.english.lowercase(locale) }.sortedBy { it.english.lowercase(locale) }
    }
    LazyColumn(Modifier.fillMaxSize(), contentPadding = androidx.compose.foundation.layout.PaddingValues(start = 24.dp, end = 24.dp, bottom = 32.dp)) {
        item {
            Column(Modifier.padding(bottom = 12.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(prompt, style = body.copy(fontSize = 16.sp, color = Palette.muted))
                Row(
                    Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .background(Palette.surface, RoundedCornerShape(12.dp))
                        .border(1.dp, Palette.line, RoundedCornerShape(12.dp))
                        .padding(horizontal = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Icon(Icons.Search, contentDescription = null, tint = Palette.faint, modifier = Modifier.size(18.dp))
                    BasicTextField(
                        value = query,
                        onValueChange = { query = it },
                        singleLine = true,
                        textStyle = body.copy(fontSize = 16.sp),
                        cursorBrush = SolidColor(Palette.text),
                        modifier = Modifier.weight(1f),
                        decorationBox = { inner ->
                            if (query.isEmpty()) Text(stringResource(R.string.election_search), style = body.copy(fontSize = 16.sp, color = Palette.faint))
                            inner()
                        },
                    )
                }
            }
        }
        if (query.isNotBlank()) {
            if (matches.isEmpty()) item { Text(stringResource(R.string.election_no_match), style = body.copy(color = Palette.faint)) }
            items(matches) { WorkRow(it, onWork, checked = checked?.contains(it)) }
        } else {
            for ((family, works) in offered) {
                item(key = "family ${family.name}") {
                    FamilyRow(family, works.size, open == family.name) { open = if (open == family.name) null else family.name }
                }
                if (open == family.name) items(works, key = { "work ${it.name}" }) { WorkRow(it, onWork, indent = true, checked = checked?.contains(it)) }
            }
        }
    }
}

@Composable
private fun FamilyRow(family: ActivityFamily, count: Int, open: Boolean, onToggle: () -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .heightIn(min = 52.dp)
            .clickable(role = Role.Button, onClick = onToggle),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        CueIcon(CueGlyphs.FAMILY.getValue(family), Palette.text, 24.dp)
        Text(family.english.replaceFirstChar { it.uppercase() }, style = body.copy(fontSize = 16.sp), modifier = Modifier.weight(1f))
        Text("$count", style = body.copy(fontSize = 13.sp, color = Palette.faint))
        Icon(if (open) Icons.ChevronDown else Icons.ChevronRight, contentDescription = null, tint = Palette.faint, modifier = Modifier.size(16.dp))
    }
}

/**
 * The Works section's chooser (ROADMAP U19, SPEC §10.3): the election's works by family and by search, each
 * ticked to pin it and kept at once; the haircut is not offered, since the section always holds it.
 */
@Composable
fun PinWorksSheet(pinned: List<Activity>, onPinned: (List<Activity>) -> Unit, onDismiss: () -> Unit) {
    val offered = remember { Election.WORKS.mapValues { (_, works) -> works - Activity.HAIRCUTS }.filterValues { it.isNotEmpty() } }
    Sheet(onDismiss) {
        Text(
            stringResource(R.string.works_pin),
            style = body.copy(fontSize = 22.sp, fontWeight = FontWeight.SemiBold),
            modifier = Modifier.padding(start = 24.dp, end = 24.dp, bottom = 12.dp),
        )
        WorkPicker(
            offered,
            { w -> onPinned(if (w in pinned) pinned - w else pinned + w) },
            prompt = stringResource(R.string.works_pin_note),
            checked = pinned.toSet(),
        )
    }
}

/** A work to pick, or with [checked] not null a work to tick, its tick at the end. */
@Composable
private fun WorkRow(work: Activity, onWork: (Activity) -> Unit, indent: Boolean = false, checked: Boolean? = null) {
    Row(
        Modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .then(
                if (checked == null) Modifier.clickable(role = Role.Button) { onWork(work) }
                else Modifier.toggleable(checked, role = Role.Checkbox) { onWork(work) },
            )
            .padding(start = if (indent) 38.dp else 0.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        if (!indent) CueIcon(CueGlyphs.of(work), Palette.muted, 20.dp)
        Text(withTibetan(work.english.replaceFirstChar { it.uppercase() }), style = body.copy(fontSize = 15.sp), modifier = Modifier.weight(1f))
        if (checked == true) Icon(Icons.Check, contentDescription = null, tint = Palette.saffron, modifier = Modifier.size(20.dp))
    }
}

/** The election for [work]: the span's chips, each Tibetan month's grid and hours, then the best days. */
@Composable
private fun Result(
    from: LocalDate,
    birth: LocalDate?,
    work: Activity,
    months: Int,
    onMonths: (Int) -> Unit,
    onChange: () -> Unit,
    onOpenDay: (LocalDate) -> Unit,
    couple: Couple? = null,
) {
    // Weighed off the main thread; a year takes a moment on a phone.
    val election by produceState<Election?>(null, from, months, birth, work) {
        value = null
        value = withContext(Dispatchers.Default) { Spans.of(from, months, birth).election(work) }
    }
    // The couple's departure on each day, for the bride's works (ROADMAP P3): beside the days' sides, not in them.
    val departure by produceState<Map<LocalDate, DepartureDay>?>(null, from, months, birth, work, couple) {
        value = null
        if (couple != null && work in Election.BRIDE_WORKS) value = withContext(Dispatchers.Default) { Spans.of(from, months, birth).departure(couple) }
    }
    LazyColumn(
        Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(start = 24.dp, end = 24.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        item { WorkHeading(work, Palette.saffron, onChange) }
        item { SpanChips(months, Palette.saffron, onMonths) }
        val e = election
        if (e == null) {
            item { Text(stringResource(R.string.election_weighing), style = body.copy(color = Palette.faint)) }
            return@LazyColumn
        }
        items(e.months, key = { "month ${it.first.jd}" }) { MonthBlock(it, from) }
        departure?.let { dep ->
            item { SectionTitle(stringResource(R.string.departure_election_title)) }
            items(e.months, key = { "departure ${it.first.jd}" }) { DepartureBlock(it, dep, from) }
            item { Text(withTibetan(stringResource(R.string.departure_election_note)), style = note) }
        }
        if (birth != null && e.days.any { it.avoidAll.isNotEmpty() }) {
            item { Text(withTibetan(stringResource(R.string.election_for_you_note)), style = note) }
        }
        item { SectionTitle(stringResource(R.string.election_best)) }
        if (e.best.isEmpty()) item { Text(stringResource(R.string.election_none), style = body.copy(color = Palette.muted)) }
        items(e.best, key = { "day ${it.day.jd}" }) { BestDay(it, onOpenDay) }
        item { Text(withTibetan(stringResource(R.string.election_order_note)), style = note) }
        item { Text(withTibetan(stringResource(R.string.election_hours_note)), style = note) }
    }
}

/**
 * The 旧暦 election for [work] (ROADMAP E5): the span's chips, each 旧暦 month's grid, then the days
 * some annotation names the work good on and none to avoid, in date order, and the disputed days
 * apart. Unranked, as the page is: no published rule ranks one kind of annotation above another.
 */
@Composable
private fun KyurekiResult(
    from: LocalDate,
    birth: LocalDate?,
    work: Activity,
    months: Int,
    onMonths: (Int) -> Unit,
    onChange: () -> Unit,
    onOpenDay: (LocalDate) -> Unit,
) {
    val election by produceState<KyurekiElection?>(null, from, months, birth, work) {
        value = null
        value = withContext(Dispatchers.Default) { KyurekiSpans.of(from, months, birth).election(work) }
    }
    LazyColumn(
        Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(start = 24.dp, end = 24.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        item { WorkHeading(work, Palette.vermilion, onChange) }
        item { SpanChips(months, Palette.vermilion, onMonths) }
        val e = election
        if (e == null) {
            item { Text(stringResource(R.string.election_reading), style = body.copy(color = Palette.faint)) }
            return@LazyColumn
        }
        items(e.months, key = { "month ${it.first.date}" }) { KyurekiMonthBlock(it, from) }
        item { SectionTitle(stringResource(R.string.election_kyu_good)) }
        if (e.good.isEmpty()) item { Text(stringResource(R.string.election_kyu_none), style = body.copy(color = Palette.muted)) }
        items(e.good, key = { "good ${it.date}" }) { KyurekiDayRow(it, onOpenDay) }
        if (e.disputed.isNotEmpty()) {
            item { SectionTitle(stringResource(R.string.election_kyu_disputed)) }
            items(e.disputed, key = { "disputed ${it.date}" }) { KyurekiDayRow(it, onOpenDay) }
        }
        item { Text(stringResource(R.string.election_kyu_note), style = note) }
    }
}

/** The picked work with its family's glyph in [accent], and "Change", which returns to the picker. */
@Composable
private fun WorkHeading(work: Activity, accent: androidx.compose.ui.graphics.Color, onChange: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        CueIcon(CueGlyphs.of(work), accent, 26.dp)
        Text(
            withTibetan(work.english.replaceFirstChar { it.uppercase() }),
            style = body.copy(fontSize = 20.sp, fontWeight = FontWeight.SemiBold),
            modifier = Modifier.weight(1f),
        )
        Text(
            stringResource(R.string.election_change),
            style = body.copy(fontSize = 14.sp, color = Palette.muted),
            modifier = Modifier.heightIn(min = 44.dp).clickable(role = Role.Button, onClick = onChange).padding(horizontal = 4.dp, vertical = 12.dp),
        )
    }
}

/** One 旧暦 month: its heading and its days as a grid, the good mark where named good only, the avoid mark to avoid only, the half-filled one where both. */
@Composable
private fun KyurekiMonthBlock(m: KyurekiElectionMonth, from: LocalDate) {
    val labels = LocalLabels.current
    val first = m.first
    val month = labels.month(first.month, first.leapMonth)
    val description = stringResource(R.string.desc_election_kyu_grid, month, m.days.first().work.english)
    val good = stringResource(R.string.brief_good)
    val avoid = stringResource(R.string.brief_avoid)
    val blank = stringResource(R.string.election_kyu_blank)
    fun names(entries: List<SummaryEntry>) = entries.joinToString { "${it.kanji} ${it.english}" }
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        MonthHeading(month, m.days.first().date, m.days.last().date, from)
        Box(Modifier.semantics { contentDescription = description }) {
            WorkGrid(
                heading = null,
                cells = m.days.map { WorkCell(it.day.day, it.side ?: Tone.NEUTRAL, marked = it.date == from, civil = it.date.dayOfMonth) },
                key = first.date,
                initial = -1,
                accent = Palette.vermilion,
            ) { k ->
                val d = m.days[k]
                val verdict = listOfNotNull(
                    d.good.takeIf { it.isNotEmpty() }?.let { "$good: ${names(it)}" },
                    d.avoid.takeIf { it.isNotEmpty() }?.let { "$avoid: ${names(it)}" },
                ).joinToString(" · ").ifEmpty { blank }
                stringResource(R.string.election_cell, d.date.format(labels.headerDate), d.day.day, verdict)
            }
        }
    }
}

/**
 * A 旧暦 day named good, or disputed: its civil and 旧暦 dates and the annotations on each side, each
 * kanji showing its English on tap; it opens a balloon with "Open the day", its 旧暦 page.
 */
@Composable
private fun KyurekiDayRow(d: KyurekiElectionDay, onOpenDay: (LocalDate) -> Unit) {
    val labels = LocalLabels.current
    var open by remember { mutableStateOf(false) }
    Box {
        Row(
            Modifier
                .fillMaxWidth()
                .clickable(role = Role.Button) { open = !open }
                .padding(vertical = 6.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            ToneDot(d.side ?: Tone.NEUTRAL, modifier = Modifier.padding(top = 6.dp))
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(d.date.format(labels.headerDate), style = body.copy(fontSize = 16.sp, fontWeight = FontWeight.SemiBold))
                    Text(
                        stringResource(R.string.election_tibetan_date, labels.month(d.day.month, d.day.leapMonth), d.day.day),
                        style = body.copy(fontSize = 13.sp, color = Palette.muted),
                    )
                }
                Side(stringResource(R.string.brief_good), Palette.good, d.good)
                Side(stringResource(R.string.brief_avoid), Palette.bad, d.avoid)
            }
        }
        if (open) {
            Balloon(
                listOf(BalloonRow(stringResource(R.string.election_work), d.work.english)),
                actions = listOf(BalloonAction(stringResource(R.string.election_open_day)) { onOpenDay(d.date) }),
                onDismiss = { open = false },
            )
        }
    }
}

/** One side of a 旧暦 day: its label in [color], then its annotations. */
@Composable
private fun Side(label: String, color: androidx.compose.ui.graphics.Color, entries: List<SummaryEntry>) {
    if (entries.isEmpty()) return
    Row(verticalAlignment = Alignment.Top, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(label, style = body.copy(fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = color), modifier = Modifier.padding(top = 2.dp))
        Terms(entries, small = true, modifier = Modifier.weight(1f))
    }
}

private val note get() = body.copy(fontSize = 13.sp, lineHeight = 19.sp, color = Palette.faint)

/**
 * A lunar month's heading with the civil span its grid covers, "9th month · 11 Oct – 9 Nov"
 * (ROADMAP U14): the span's own days, so the first month starts at [from], the shown day.
 */
@Composable
private fun MonthHeading(month: String, first: LocalDate, last: LocalDate, from: LocalDate) {
    val labels = LocalLabels.current
    val (start, end) = civilSpan(first, last, from.year, labels.shortDate, labels.shortDateYear)
    Text(
        stringResource(R.string.election_month_span, month.replaceFirstChar { it.uppercase() }, start, end),
        style = body.copy(fontSize = 15.sp, fontWeight = FontWeight.SemiBold),
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SpanChips(months: Int, accent: androidx.compose.ui.graphics.Color, onMonths: (Int) -> Unit) {
    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        for ((n, label) in SPANS) {
            val on = n == months
            Text(
                stringResource(label),
                style = body.copy(fontSize = 14.sp, fontWeight = if (on) FontWeight.SemiBold else FontWeight.Normal, color = if (on) accent else Palette.muted),
                modifier = Modifier
                    .heightIn(min = 40.dp)
                    .border(1.dp, if (on) accent else Palette.lineStrong, RoundedCornerShape(20.dp))
                    .clickable(role = Role.RadioButton) { onMonths(n) }
                    .padding(horizontal = 14.dp, vertical = 10.dp),
            )
        }
    }
}

/** One Tibetan month: its heading, its days as a grid (red where to avoid, a ring for the person's days), and the work's hours. */
@Composable
private fun MonthBlock(m: ElectionMonth, from: LocalDate) {
    val labels = LocalLabels.current
    val first = m.first
    val month = labels.month(first.month, first.leapMonth)
    val description = stringResource(R.string.desc_election_grid, month, m.days.first().work.english)
    val good = stringResource(R.string.brief_good)
    val avoid = stringResource(R.string.brief_avoid)
    val blank = stringResource(R.string.election_blank)
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        MonthHeading(month, m.days.first().date, m.days.last().date, from)
        Box(Modifier.semantics { contentDescription = description }) {
            WorkGrid(
                heading = null,
                cells = m.days.map {
                    WorkCell(it.day.day, it.side ?: Tone.NEUTRAL, marked = it.date == from, forYou = it.avoidAll.isNotEmpty(), civil = it.date.dayOfMonth)
                },
                key = first.jd,
                initial = -1,
            ) { k ->
                val d = m.days[k]
                val verdict = when {
                    d.avoidAll.isNotEmpty() -> stringResource(R.string.election_cell_for_you, d.avoidAll.joinToString { it.kanji })
                    d.side == null -> blank
                    else -> stringResource(R.string.election_side_by, if (d.side == Tone.GOOD) good else avoid, deciding(d))
                }
                stringResource(R.string.election_cell, d.date.format(labels.headerDate), d.day.day, verdict)
            }
        }
        Hours(stringResource(R.string.election_hours_good), Tone.GOOD, m.good)
        Hours(stringResource(R.string.election_hours_avoid), Tone.BAD, m.avoid)
    }
}

/** The couple's departure over one month of the span (ROADMAP P3): each day's verdict of its month and day, as a grid. */
@Composable
private fun DepartureBlock(m: ElectionMonth, departure: Map<LocalDate, DepartureDay>, from: LocalDate) {
    val labels = LocalLabels.current
    val month = labels.month(m.first.month, m.first.leapMonth)
    val days = m.days.mapNotNull { d -> departure[d.date]?.let { d to it } }
    if (days.isEmpty()) return
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        MonthHeading(month, m.days.first().date, m.days.last().date, from)
        WorkGrid(
            heading = null,
            cells = days.map { (d, dep) -> WorkCell(d.day.day, tone(dep.dayVerdict), marked = d.date == from, civil = d.date.dayOfMonth) },
            key = "departure ${m.first.jd}",
            initial = -1,
        ) { k ->
            val (d, dep) = days[k]
            val bad = dep.findings.filter { it.weighed && it.tone == zanshin.core.tibetan.DepartureTone.BAD && it.scope != zanshin.core.tibetan.DepartureScope.YEAR }
            stringResource(
                R.string.departure_cell, d.date.format(labels.headerDate), d.day.day, toneLabel(tone(dep.dayVerdict)),
                bad.joinToString(", ") { zanshin.core.texts.DepartureTexts.part(it.part) }.ifEmpty { "—" },
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun Hours(label: String, tone: Tone, runs: List<PeriodRun>) {
    if (runs.isEmpty()) return
    Row(verticalAlignment = Alignment.Top, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        ToneDot(tone, modifier = Modifier.padding(top = 6.dp))
        Column {
            Text(label, style = body.copy(fontSize = 13.sp, color = Palette.muted))
            FlowRow(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                for (r in runs) Text(clockSpan(5 * 60 + r.first * 120, r.count * 120), style = body.copy(fontSize = 15.sp))
            }
        }
    }
}

/** What decided a day for the work, in a few words: "by the combination", or the factor by name ("by Monday"). */
@Composable
private fun deciding(d: ElectionDay): String =
    if (d.by == VerdictBy.COMBINATION) stringResource(R.string.brief_by_combination) else stringResource(R.string.brief_by_factor, d.standing.first().kanji)

/**
 * A good day: its civil and Tibetan dates, what decides it and the voices standing, the person's
 * own days marked; it opens its workings, the voices with their kinds, and from there its day page.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun BestDay(d: ElectionDay, onOpenDay: (LocalDate) -> Unit) {
    val labels = LocalLabels.current
    var open by remember { mutableStateOf(false) }
    val by = deciding(d)
    val combination = d.summary.combinationTone
    Box {
        Row(
            Modifier
                .fillMaxWidth()
                .clickable(role = Role.Button) { open = !open }
                .padding(vertical = 6.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            ToneDot(Tone.GOOD, modifier = Modifier.padding(top = 6.dp))
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                    // A span runs into the next year: the date with its weekday and year, as the header gives it.
                    Text(d.date.format(labels.headerDate), style = body.copy(fontSize = 16.sp, fontWeight = FontWeight.SemiBold))
                    Text(
                        stringResource(R.string.election_tibetan_date, labels.month(d.day.month, d.day.leapMonth), d.day.day),
                        style = body.copy(fontSize = 13.sp, color = Palette.muted),
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(by, style = body.copy(fontSize = 14.sp))
                    // The combination's tone orders days of one rank (ROADMAP E, the order's third step).
                    combination?.let { ToneDot(it, size = 8.dp) }
                }
                // The voices beside the deciding one, only where there are some (ROADMAP U14): never "by Friday", then "Friday".
                if (d.beside.isNotEmpty()) {
                    Text(withTibetan(d.beside.joinToString(" · ") { it.kanji }), style = body.copy(fontSize = 13.sp, color = Palette.muted))
                }
                if (d.personal.isNotEmpty()) {
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), itemVerticalAlignment = Alignment.CenterVertically) {
                        Text(stringResource(R.string.brief_for_you), style = body.copy(fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Palette.saffron))
                        for (p in d.personal) {
                            ToneDot(p.tone, size = 8.dp)
                            Text(withTibetan(p.kanji), style = body.copy(fontSize = 12.sp, color = Palette.muted))
                        }
                    }
                }
                if (d.nectar.isNotEmpty()) {
                    Text(
                        stringResource(R.string.election_nectar, d.nectar.joinToString { clockSpan(5 * 60 + it * 60, 60) }),
                        style = body.copy(fontSize = 12.sp, color = Palette.saffron),
                    )
                }
            }
        }
        if (open) {
            Balloon(
                listOf(BalloonRow(stringResource(R.string.good_for), d.work.english)) + d.standing.map { BalloonRow(it.english, it.kanji) },
                actions = listOf(BalloonAction(stringResource(R.string.election_open_day)) { onOpenDay(d.date) }),
                onDismiss = { open = false },
            )
        }
    }
}
