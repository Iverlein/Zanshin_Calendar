/* This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/. */

package zanshin.app.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import zanshin.app.DayInfo
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.iverlein.zanshin.R
import java.time.LocalDate
import java.time.LocalTime
import zanshin.app.LocalLabels
import zanshin.app.Person
import zanshin.app.Reckonings
import zanshin.core.kyureki.Tone
import zanshin.core.texts.Catalog
import zanshin.core.texts.Texts
import zanshin.core.texts.gloss
import zanshin.core.tibetan.Ewts
import zanshin.core.tibetan.Element
import zanshin.core.tibetan.Force
import zanshin.core.tibetan.IllnessBoard
import zanshin.core.tibetan.IllnessTreeVerdict
import zanshin.core.tibetan.PebbleColour
import zanshin.core.tibetan.Sign
import zanshin.core.tibetan.Forces
import zanshin.core.tibetan.IllnessHelper
import zanshin.core.tibetan.IllnessPebble
import zanshin.core.tibetan.IllnessReckoning
import zanshin.core.tibetan.IllnessYearPair
import zanshin.core.tibetan.SME_BA_COLOURS
import zanshin.core.tibetan.YearOfLife

/**
 * The one who fell ill (ROADMAP U34): a [label] for the page, the Tibetan [birthYear] and its [sign], and a [gender]
 * where it is known. The person, a living relative with a birth year (a year alone counts as the Tibetan year that
 * begins in it, as the relatives do) or someone else by a birth date.
 */
data class Sick(val label: String, val birthYear: Int, val sign: Sign, val gender: zanshin.core.tibetan.Gender?) {
    companion object {
        fun of(person: Person, label: String) = Sick(label, Reckonings.birthYear(person), Reckonings.birthSign(person), person.gender)

        fun of(r: zanshin.app.Relative, label: String) = r.birth?.let { Sick(label, it.tibetanYear, YearOfLife.yearSign(it.tibetanYear), r.sex) }

        fun of(date: LocalDate, label: String) = zanshin.core.tibetan.TibetanCalendar.of(date).let { Sick(label, it.year, Sign(it.yearElement, it.yearAnimal), null) }
    }
}

/** When the illness began (U34, D40): just now, this morning, or a day and time of one's own. */
private enum class Began { NOW, MORNING, OWN }

/** The morning's hour for "this morning": the second hour of the day's light, a time to set otherwise. */
private val MORNING = LocalTime.of(7, 0)

/**
 * The illness asked before it is read (ROADMAP U34, D40): who fell ill, of [person] and their living relatives with a
 * birth year or someone else by a birth date, and when it began, then "Read the illness"; nothing is named before
 * it. The reading then stands under a line saying whose and when, with "Change" back to the questions. Under both
 * steps the line that the tradition's reading is not a diagnosis. Health and the Reckonings open this same page.
 */
@Composable
fun IllnessPage(person: Person?, zone: java.time.ZoneId, onOpen: (Annotation) -> Unit) {
    val labels = LocalLabels.current
    val today = remember(zone) { LocalDate.now(zone) }
    var who by rememberSaveable { mutableStateOf<String?>(if (person != null) "self" else null) }
    var otherBirth by rememberSaveable { mutableStateOf<LocalDate?>(null) }
    var began by rememberSaveable { mutableStateOf(Began.NOW) }
    var date by rememberSaveable { mutableStateOf(today) }
    var time by rememberSaveable { mutableStateOf(LocalTime.now(zone).withSecond(0).withNano(0)) }
    var read by rememberSaveable { mutableStateOf(false) }
    var picking by remember { mutableStateOf(false) }
    var clock by remember { mutableStateOf(false) }
    var day by remember { mutableStateOf(false) }

    val relatives = person?.relatives?.list.orEmpty().filter { !it.died && it.birth != null }
    val someone = stringResource(R.string.illness_someone_else)
    val sick: Sick? = when {
        who == "self" && person != null -> Sick.of(person, personLabel(person))
        who?.startsWith("r") == true -> relatives.firstOrNull { "r${it.id}" == who }?.let { r ->
            Sick.of(r, r.name.ifBlank { relativeLabel(person!!.relatives, r, labels) })
        }
        who == "other" -> otherBirth?.let { Sick.of(it, someone) }
        else -> null
    }
    val muted = body.copy(fontSize = 13.sp, color = Palette.faint, lineHeight = 18.sp)

    if (!read || sick == null) {
        Section(stringResource(R.string.illness_who))
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            if (person != null) Choice(personLabel(person), who == "self") { who = "self" }
            relatives.forEach { r ->
                Choice(r.name.ifBlank { relativeLabel(person!!.relatives, r, labels) }, who == "r${r.id}") { who = "r${r.id}" }
            }
            Choice(otherBirth?.let { labels.string(R.string.illness_someone_born, it.format(labels.shortDateYear)) } ?: someone, who == "other") {
                who = "other"
                picking = true
            }
        }
        Section(stringResource(R.string.illness_when))
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Choice(stringResource(R.string.illness_just_now), began == Began.NOW) {
                began = Began.NOW; date = today; time = LocalTime.now(zone).withSecond(0).withNano(0)
            }
            Choice(labels.string(R.string.illness_this_morning, MORNING.format(labels.clock)), began == Began.MORNING) {
                began = Began.MORNING; date = today; time = MORNING
            }
            Choice(
                if (began == Began.OWN) labels.string(R.string.illness_own_time_set, date.format(labels.shortDateYear), time.format(labels.clock)) else stringResource(R.string.illness_own_time),
                began == Began.OWN,
            ) { began = Began.OWN; day = true }
        }
        androidx.compose.material3.Button(
            onClick = { read = true },
            enabled = sick != null,
            colors = androidx.compose.material3.ButtonDefaults.buttonColors(containerColor = Palette.saffron, contentColor = Palette.ink),
            modifier = Modifier.padding(top = 12.dp),
        ) { Text(stringResource(R.string.illness_read), style = body.copy(fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = Palette.ink)) }
        if (sick == null && who == "other") Text(stringResource(R.string.illness_someone_needs_date), style = muted)
        Text(stringResource(R.string.illness_not_diagnosis), style = muted, modifier = Modifier.padding(top = 8.dp))
    } else {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                labels.string(R.string.illness_asked, sick.label, date.format(labels.shortDate), time.format(labels.clock)),
                style = body.copy(fontSize = 15.sp, lineHeight = 21.sp),
                modifier = Modifier.weight(1f),
            )
            androidx.compose.material3.TextButton(onClick = { read = false }) {
                Text(stringResource(R.string.reckonings_change), style = body.copy(fontSize = 15.sp, color = Palette.saffron))
            }
        }
        Text(stringResource(R.string.illness_not_diagnosis), style = muted)
        IllnessReading(sick, date, time, zone, onOpen)
    }

    if (picking) {
        BirthDateDialog(otherBirth, onSave = { otherBirth = it; picking = false }, onDismiss = { picking = false })
    }
    if (day) {
        BirthDateDialog(
            date,
            onSave = { date = it; day = false; clock = true },
            onDismiss = { day = false },
            title = stringResource(R.string.illness_day_dialog),
            years = (today.year - 1)..today.year,
        )
    }
    if (clock) {
        BellTimeDialog(
            stringResource(R.string.illness_time_dialog),
            time,
            onSet = { time = it; clock = false },
            onDismiss = { clock = false },
            note = stringResource(R.string.illness_time_dialog_note),
        )
    }
}

/**
 * WB's illness reckoning (SPEC §10.10, ROADMAP H2b) for [sick], fallen ill at [time] on [date], in U32's form (U34):
 * the answer, where the illness comes from, the element most among the five pebbles; what to do, the remedies of
 * every reading shown gathered; the doors to open, the pebble doors that are blocked; who can help, the household's
 * nurse, physician and messenger by the sick one's life force and the hearth-keeper's stage at the present hour in
 * [zone]; then, folded, the day's own illness readings, the moment of falling ill, the five pebbles, the body's
 * pebbles together, the harmful spirit, the nineteen pebbles and the board of the fifteen starting points.
 */
@Composable
fun IllnessReading(sick: Sick, date: LocalDate, time: LocalTime, zone: java.time.ZoneId, onOpen: (Annotation) -> Unit) {
    val labels = LocalLabels.current
    val onset = remember(date, time) { IllnessReckoning.onset(date, time) }
    val day = onset.day
    // The hour of reckoning, for the hearth-keeper's stage (p. 442: the hour the question is asked).
    val now = remember(zone) { java.time.LocalDateTime.now(zone).let { IllnessReckoning.onset(it.toLocalDate(), it.toLocalTime()) } }
    val birth = sick.sign
    val board = remember(sick, day.year) { IllnessReckoning.board(birth, sick.birthYear, day.year) }
    val muted = body.copy(fontSize = 13.sp, color = Palette.muted, lineHeight = 19.sp)

    // The answer: where the illness comes from (p. 435), the element most among the five pebbles.
    val chiefs = IllnessReckoning.chief(onset.pebbles).map { chiefAnnotation(it) }
    val five = labels.string(R.string.illness_five_line, onset.pebbles.joinToString(", ") { gloss(it, "inText") })
    Section(stringResource(R.string.illness_where_from))
    val named = labels.string(R.string.illness_chief_title, IllnessReckoning.chief(onset.pebbles).joinToString(", ") { gloss(it, "inText") })
    AnswerCard(
        Tone.NEUTRAL,
        named,
        five,
        onClick = { onOpen(if (chiefs.size == 1) chiefs[0] else Annotation(named, "", Tone.NEUTRAL, null, titleIsKanji = false, parts = chiefs)) },
    )

    // What to do: the Remedy rows of the readings shown, gathered (a starting point mostly white left out).
    val together = togetherAnnotations(board)
    val readings = onsetReadings(onset) + listOfNotNull(board.bodyClass?.let { Texts.illnessClass(it) }) + personReadings(sick, onset, now, board)
    WhatToDo(gatheredRemedies(readings), stringResource(R.string.illness_no_remedy))

    // The doors to open (p. 419): the blocked pebble doors.
    Section(stringResource(R.string.illness_doors))
    val doors = doorAnnotations(board)
    doors.forEach { AnnotationRow(it, onOpen) }
    if (doors.isEmpty()) Text(stringResource(R.string.illness_door_open), style = muted)

    // Who can help (p. 445): the household's helpers by the sick one's life force, and the hearth-keeper's stage.
    Section(stringResource(R.string.illness_who_helps))
    helperAnnotations(sick, now).forEach { AnnotationRow(it, onOpen) }

    Section(stringResource(R.string.form_read_further))
    AnnotationRow(fallingIllAnnotation(DayInfo.of(date, zone).tibetan), onOpen)
    val moment = momentAnnotations(onset)
    Fold(stringResource(R.string.illness_section_moment), "illness-moment", moment.map { it.tone }, moment.size) {
        moment.forEach { AnnotationRow(it, onOpen) }
    }
    val split = IllnessReckoning.split(onset.pebbles)?.takeIf { it in IllnessReckoning.SPLITS }?.let { splitAnnotation(it) }
    val fiveRows = listOfNotNull(split) + chiefs
    Fold(stringResource(R.string.illness_section_five), "illness-five", fiveRows.map { it.tone }, fiveRows.size) {
        Text(five, style = body.copy(fontSize = 14.sp, color = Palette.muted, lineHeight = 20.sp))
        fiveRows.forEach { AnnotationRow(it, onOpen) }
    }
    Fold(stringResource(R.string.match_section_together), "illness-together", together.map { it.tone }, together.size) {
        val fifteen = board.tree(Force.BODY)
        val white = fifteen.count { it == PebbleColour.WHITE }
        val black = fifteen.count { it == PebbleColour.BLACK }
        together.forEach { AnnotationRow(it, onOpen) }
        Text(labels.string(if (board.bodyClass == null) R.string.illness_class_none else R.string.illness_class_counts, white, black), style = muted)
    }
    val spirit = spiritAnnotations(sick, onset)
    Fold(stringResource(R.string.illness_section_spirit), "illness-spirit", spirit.map { it.tone }, spirit.size) {
        spirit.forEach { AnnotationRow(it, onOpen) }
    }
    val nineteen = IllnessReckoning.nineteen(birth, onset)
    Fold(stringResource(R.string.illness_section_nineteen), "illness-nineteen", nineteen.map { if (it.white) Tone.GOOD else Tone.BAD }, nineteen.size) {
        Nineteen(nineteen, onOpen)
    }
    Fold(stringResource(R.string.illness_section_board), "illness-board", board.points.map { toneOf(it.pebbles) }, board.points.size + Force.entries.size) {
        Board(board, onOpen)
    }
    Text(stringResource(R.string.illness_note), style = muted, modifier = Modifier.padding(top = 10.dp))
}

/**
 * Falling ill on the onset's date (ROADMAP H1, moved from Health's front by D40): one row, its parts what it means by
 * the date's round of eight, the weekday, the link and the goddess of the day, each as the day page reads them; marked
 * on the perilous dates.
 */
@Composable
internal fun fallingIllAnnotation(day: zanshin.core.tibetan.TibetanDay): Annotation {
    val labels = LocalLabels.current
    val illness = zanshin.core.texts.ReadingRow.ILLNESS.label
    val tibetanLabel = stringResource(R.string.row_tibetan)
    val perilous = day.day in zanshin.core.tibetan.Health.PERILOUS_DATES
    val round = zanshin.core.tibetan.Health.illnessDate(day.day)
    val parts = buildList {
        add(
            Annotation(
                labels.string(R.string.health_date_title, labels.ordinal(day.day)),
                if (round == day.day) labels.string(R.string.health_date_own) else labels.string(R.string.health_date_round, labels.ordinal(round)),
                if (perilous) Tone.BAD else Tone.NEUTRAL,
                null,
                titleIsKanji = false,
                details = listOf(illness to Catalog.text("reading.LunarDateIllness.$round.illness")),
            ),
        )
        add(
            Annotation(
                day.weekday.english,
                stringResource(R.string.health_weekday_note),
                Tone.NEUTRAL,
                null,
                titleIsKanji = false,
                details = listOf(illness to Catalog.text("reading.Weekday.${day.weekday.name}.illness")),
            ),
        )
        remember(day.jd) { zanshin.core.tibetan.DayLetters.link(day) }?.let { linkDay ->
            add(
                Annotation(
                    Ewts.named(linkDay.link.english.replaceFirstChar(Char::uppercase), linkDay.link.wylie),
                    stringResource(R.string.health_link_note),
                    Tone.NEUTRAL,
                    null,
                    titleIsKanji = false,
                    details = listOf(illness to Catalog.text("reading.TwelveLinks.${linkDay.link.name}.illness")),
                ),
            )
        }
        val goddess = Ewts.named(day.trigram.goddessName, day.trigram.goddess)
        add(
            Annotation(
                goddess,
                stringResource(R.string.tib_trigram_subtitle, day.trigram.english),
                Tone.NEUTRAL,
                Texts.TRIGRAM[day.trigram],
                titleIsKanji = false,
                details = listOf(tibetanLabel to goddess),
            ),
        )
    }
    return Annotation(
        stringResource(R.string.illness_section_day),
        stringResource(if (perilous) R.string.health_illness_note_perilous else R.string.health_illness_note),
        if (perilous) Tone.BAD else Tone.NEUTRAL,
        null,
        subtitle = parts.joinToString(" · ") { it.title.substringBefore(" (") } + if (perilous) " · " + stringResource(R.string.health_perilous) else "",
        titleIsKanji = false,
        parts = parts,
    )
}

/** The moment of falling ill (ROADMAP H2b): the trigram with its cause, ransom and flight, the day animal, the mewa and the planet. */
@Composable
private fun momentAnnotations(onset: zanshin.core.tibetan.IllnessOnset): List<Annotation> {
    val labels = LocalLabels.current
    val trigram = onset.trigram
    val named = Ewts.named(trigram.english, trigram.wylie)
    fun row(title: String, reading: zanshin.core.texts.Reading) = Annotation(title = title, english = "", tone = Tone.NEUTRAL, reading = reading, titleIsKanji = false)
    val mewa = onset.mewa
    return listOf(
        row(labels.string(R.string.illness_trigram_title, named), Texts.illnessTrigram(trigram)),
        row(labels.string(R.string.illness_trigram_cause_title, named), Texts.illnessTrigramCause(trigram)),
        row(labels.string(R.string.illness_trigram_ransom_title, named), Texts.illnessTrigramRansom(trigram)),
        row(labels.string(R.string.illness_flee_title, named), Texts.illnessFlee(trigram)),
        row(labels.string(R.string.illness_day_title, gloss(onset.dayAnimal).lowercase()), Texts.illnessDay(onset.dayAnimal)),
        row(labels.string(R.string.illness_mewa_title, mewa, Catalog.text("Colour.${SME_BA_COLOURS[mewa - 1]}")), Texts.illnessMewa(mewa)),
        row(labels.string(R.string.illness_planet_title, onset.day.weekday.english.replaceFirstChar(Char::uppercase)), Texts.illnessPlanet(onset.day.weekday)),
    )
}

/** The kind of harmful spirit by the sick one's birth mewa (ROADMAP H2b), the reach, the year and the ransom. */
@Composable
private fun spiritAnnotations(sick: Sick, onset: zanshin.core.tibetan.IllnessOnset): List<Annotation> {
    val labels = LocalLabels.current
    val day = onset.day
    val mewa = onset.mewa
    val natal = YearOfLife.yearSmeBa(sick.birthYear)
    val kind = IllnessReckoning.spiritKind(natal, mewa)
    val birth = sick.sign
    return listOfNotNull(
        Annotation(
            title = kind.english.replaceFirstChar(Char::uppercase),
            english = labels.string(R.string.illness_spirit_subtitle, natal, Catalog.text("Colour.${SME_BA_COLOURS[natal - 1]}"), mewa, Catalog.text("Colour.${SME_BA_COLOURS[mewa - 1]}")),
            tone = Tone.NEUTRAL,
            reading = Texts.illnessSpirit(mewa, kind),
            titleIsKanji = false,
        ),
        sick.gender?.let { g ->
            val reach = IllnessReckoning.reach(birth, sick.birthYear, g, day.year)
            Annotation(title = labels.string(R.string.illness_reach_title, reach.english), english = "", tone = Tone.NEUTRAL, reading = Texts.illnessReach(reach), titleIsKanji = false)
        },
        Annotation(
            title = labels.string(R.string.illness_year_title, gloss(birth.element, "inText"), gloss(day.yearAnimal).lowercase()),
            english = "", tone = Tone.NEUTRAL, reading = Texts.illnessYear(birth.element, IllnessYearPair.of(day.yearAnimal)), titleIsKanji = false,
        ),
        Annotation(
            title = labels.string(R.string.illness_ransom_title, gloss(birth.animal).lowercase()),
            english = "", tone = Tone.NEUTRAL, reading = Texts.illnessRansom(birth.animal), titleIsKanji = false,
        ),
    )
}

/** The helpers by the sick one's life force (p. 445) and the hearth-keeper's stage at the hour of asking, [now] (p. 442). */
@Composable
private fun helperAnnotations(sick: Sick, now: zanshin.core.tibetan.IllnessOnset): List<Annotation> {
    val labels = LocalLabels.current
    val vitality = sick.sign.forces.vitality
    val hour = Forces.hours(Forces.signs(now.day).date)[now.minutes / 120].sign.animal
    val stage = IllnessReckoning.stage(sick.sign, hour)
    return IllnessHelper.entries.map { h ->
        Annotation(
            title = labels.string(R.string.illness_helper_title, h.english.replaceFirstChar(Char::uppercase), gloss(IllnessReckoning.helper(h, vitality), "inText")),
            english = "", tone = Tone.NEUTRAL, reading = Texts.illnessHelper(h), titleIsKanji = false,
        )
    } + Annotation(
        title = labels.string(R.string.illness_stage_title, stage.english),
        english = labels.string(R.string.illness_stage_subtitle, gloss(hour).lowercase()),
        tone = Tone.NEUTRAL, reading = Texts.illnessStage(stage), titleIsKanji = false,
    )
}

/** A split of two elements among the five pebbles that p. 436 names (ROADMAP H2c). */
@Composable
private fun splitAnnotation(split: String): Annotation = Annotation(
    title = LocalLabels.current.string(R.string.illness_split_title, split.split('_').joinToString(" · ") { s -> "${s.last()} ${gloss(Element.valueOf(s.dropLast(1)), "inText")}" }),
    english = "",
    tone = Tone.NEUTRAL,
    reading = Texts.illnessSplit(split),
    titleIsKanji = false,
)

/** The illness of the element [e] that is most among the five pebbles (p. 435). */
@Composable
private fun chiefAnnotation(e: Element): Annotation = Annotation(
    title = LocalLabels.current.string(R.string.illness_chief_title, gloss(e, "inText")),
    english = "",
    tone = Tone.NEUTRAL,
    reading = Texts.ELEMENT_ILLNESS.getValue(e),
    titleIsKanji = false,
)

/** [f]'s plank-tree on [board] with its verdict (pp. 422–423), its pebbles drawn by the three five-rows. */
@Composable
private fun treeAnnotation(board: IllnessBoard, f: Force): Annotation {
    val labels = LocalLabels.current
    val tree = board.tree(f)
    val verdict = board.verdict(f)
    return Annotation(
        title = labels.string(R.string.illness_tree_title, gloss(f).replaceFirstChar(Char::uppercase), stringResource(VERDICT.getValue(verdict))),
        english = "",
        tone = toneOf(tree),
        reading = Texts.illnessTree(f, verdict),
        subtitle = labels.string(R.string.illness_tree_drawn, drawn(tree.take(5)), drawn(tree.subList(5, 10)), drawn(tree.drop(10))),
        titleIsKanji = false,
    )
}

/** The spirit the body's [n] black pebbles name (p. 425). */
@Composable
private fun blackAnnotation(n: Int): Annotation =
    Annotation(title = LocalLabels.current.string(R.string.illness_black_title, n), english = "", tone = Tone.BAD, reading = Texts.illnessBlack(n), titleIsKanji = false)

/** The blocked pebble doors of [board] (p. 419): one row each, or one for all four. */
@Composable
private fun doorAnnotations(board: IllnessBoard): List<Annotation> {
    val labels = LocalLabels.current
    val blocked = Force.entries.filter { board.door[it.ordinal] == PebbleColour.BLACK }
    return (if (blocked.size == 4) listOf(null) else blocked).map { f ->
        Annotation(
            title = if (f == null) stringResource(R.string.illness_door_all) else labels.string(R.string.illness_door_title, gloss(f)),
            english = "",
            tone = Tone.BAD,
            reading = Texts.illnessDoor(f),
            titleIsKanji = false,
        )
    }
}

/**
 * The body's pebbles together (ROADMAP R5; docs/sources/verdicts.md, RD58): the spirit the body's black pebbles name
 * (p. 425), the four plank-trees' verdicts (pp. 422–423), the blocked pebble doors (p. 419) and the class of the
 * body's fifteen (p. 425; the notes, vol. 2, p. 496), each as the board reckons it.
 */
@Composable
private fun togetherAnnotations(board: IllnessBoard): List<Annotation> {
    val labels = LocalLabels.current
    val trees = Force.entries.map { treeAnnotation(board, it) }
    return buildList {
        board.bodyBlack.takeIf { it > 0 }?.let { add(blackAnnotation(it)) }
        add(
            Annotation(
                title = stringResource(R.string.illness_trees_title),
                english = Force.entries.map { labels.string(R.string.illness_trees_one, gloss(it), stringResource(VERDICT.getValue(board.verdict(it)))) }.joinToString(" · "),
                tone = Tone.NEUTRAL, reading = null, titleIsKanji = false, parts = trees,
            ),
        )
        addAll(doorAnnotations(board))
        board.bodyClass?.let { c ->
            add(
                Annotation(
                    title = labels.string(R.string.illness_class_title, c.english),
                    english = "",
                    tone = when (c.white) { true -> Tone.GOOD; false -> Tone.BAD; null -> Tone.MIXED },
                    reading = Texts.illnessClass(c),
                    titleIsKanji = false,
                ),
            )
        }
    }
}

/** The readings of the moment of falling ill and of the five pebbles, as the view below shows them. */
private fun onsetReadings(onset: zanshin.core.tibetan.IllnessOnset): List<zanshin.core.texts.Reading> = buildList {
    val t = onset.trigram
    add(Texts.illnessTrigram(t)); add(Texts.illnessTrigramCause(t)); add(Texts.illnessTrigramRansom(t)); add(Texts.illnessFlee(t))
    add(Texts.illnessDay(onset.dayAnimal)); add(Texts.illnessMewa(onset.mewa)); add(Texts.illnessPlanet(onset.day.weekday))
    IllnessReckoning.split(onset.pebbles)?.takeIf { it in IllnessReckoning.SPLITS }?.let { add(Texts.illnessSplit(it)) }
    IllnessReckoning.chief(onset.pebbles).forEach { add(Texts.ELEMENT_ILLNESS.getValue(it)) }
}

/**
 * The readings the view shows for [person] as the sick one, in its order, the starting points mostly white left out;
 * [now] the moment of asking, for the hearth-keeper's stage.
 */
private fun personReadings(sick: Sick, onset: zanshin.core.tibetan.IllnessOnset, now: zanshin.core.tibetan.IllnessOnset, board: IllnessBoard): List<zanshin.core.texts.Reading> = buildList {
    val day = onset.day
    val birth = sick.sign
    val birthYear = sick.birthYear
    add(Texts.illnessSpirit(onset.mewa, IllnessReckoning.spiritKind(YearOfLife.yearSmeBa(birthYear), onset.mewa)))
    sick.gender?.let { add(Texts.illnessReach(IllnessReckoning.reach(birth, birthYear, it, day.year))) }
    add(Texts.illnessYear(birth.element, IllnessYearPair.of(day.yearAnimal)))
    add(Texts.illnessRansom(birth.animal))
    IllnessReckoning.nineteen(birth, onset).forEach { add(Texts.illnessPebble(it)) }
    Force.entries.forEach { add(Texts.illnessTree(it, board.verdict(it))) }
    board.bodyBlack.takeIf { it > 0 }?.let { add(Texts.illnessBlack(it)) }
    Force.entries.filter { board.door[it.ordinal] == PebbleColour.BLACK }.let { b -> (if (b.size == 4) listOf(null) else b).forEach { add(Texts.illnessDoor(it)) } }
    board.points.filter { toneOf(it.pebbles) != Tone.GOOD }.forEach { add(Texts.illnessPoint(it.n)) }
    IllnessHelper.entries.forEach { add(Texts.illnessHelper(it)) }
    val hour = Forces.hours(Forces.signs(now.day).date)[now.minutes / 120].sign.animal
    add(Texts.illnessStage(IllnessReckoning.stage(birth, hour)))
}

/** The sixteen fought pebbles of the nineteen (ROADMAP H2d), with the count of white and black, each opening its reading. */
@Composable
private fun Nineteen(pebbles: List<IllnessPebble>, onOpen: (Annotation) -> Unit) {
    val labels = LocalLabels.current
    Text(
        labels.string(R.string.illness_nineteen_line, pebbles.count { it.white }, pebbles.count { !it.white }),
        style = body.copy(fontSize = 14.sp, color = Palette.muted, lineHeight = 20.sp),
        modifier = Modifier.padding(bottom = 4.dp),
    )
    pebbles.forEach { p ->
        AnnotationRow(
            Annotation(
                title = labels.string(R.string.illness_pebble_title, p.aspect.english.replaceFirstChar(Char::uppercase), p.time.english, stringResource(if (p.white) R.string.illness_white else R.string.illness_black)),
                english = "",
                tone = if (p.white) Tone.GOOD else Tone.BAD,
                reading = Texts.illnessPebble(p),
                titleIsKanji = false,
            ),
            onOpen,
        )
    }
}

/** A pebble drawn: ○ white, × black, ◐ speckled. */
private fun drawn(p: List<PebbleColour>) = p.joinToString("") { when (it) { PebbleColour.WHITE -> "○"; PebbleColour.BLACK -> "×"; PebbleColour.SPECKLED -> "◐" } }

/** More white than black good, more black bad, else mixed. */
private fun toneOf(p: List<PebbleColour>): Tone = p.count { it == PebbleColour.WHITE }.compareTo(p.count { it == PebbleColour.BLACK }).let {
    if (it > 0) Tone.GOOD else if (it < 0) Tone.BAD else Tone.MIXED
}

/**
 * The board of the fifteen starting points (ROADMAP H2g): each aspect's plank-tree with its verdict, the spirit the
 * body's black pebbles name, the pebble door's blocked doors, and the fifteen points, each with the year reached and its
 * four pebbles, opening its reading.
 */
@Composable
private fun Board(board: IllnessBoard, onOpen: (Annotation) -> Unit) {
    val labels = LocalLabels.current
    fun name(s: Sign) = labels.string(R.string.element_animal, gloss(s.element), gloss(s.animal))
    Force.entries.forEach { AnnotationRow(treeAnnotation(board, it), onOpen) }
    board.bodyBlack.takeIf { it > 0 }?.let { AnnotationRow(blackAnnotation(it), onOpen) }
    val blocked = Force.entries.filter { board.door[it.ordinal] == PebbleColour.BLACK }
    doorAnnotations(board).forEach { AnnotationRow(it, onOpen) }
    if (blocked.isEmpty()) Text(stringResource(R.string.illness_door_open), style = body.copy(fontSize = 14.sp, color = Palette.muted, lineHeight = 20.sp))
    board.points.forEach { p ->
        AnnotationRow(
            Annotation(
                title = labels.string(R.string.illness_point_title, p.n, drawn(p.pebbles)),
                english = labels.string(R.string.illness_point_reached, name(p.reached)),
                tone = toneOf(p.pebbles),
                reading = Texts.illnessPoint(p.n),
                titleIsKanji = false,
                spokenTitle = labels.string(R.string.illness_point_spoken, p.n, p.pebbles.count { it == PebbleColour.WHITE }, p.pebbles.count { it == PebbleColour.BLACK }),
            ),
            onOpen,
        )
    }
}

private val VERDICT = mapOf(
    IllnessTreeVerdict.STANDS to R.string.illness_tree_stands,
    IllnessTreeVerdict.MOSTLY_WHITE to R.string.illness_tree_mostly_white,
    IllnessTreeVerdict.SPECKLED to R.string.illness_tree_speckled,
    IllnessTreeVerdict.MOSTLY_BLACK to R.string.illness_tree_mostly_black,
    IllnessTreeVerdict.BROKEN to R.string.illness_tree_broken,
)
