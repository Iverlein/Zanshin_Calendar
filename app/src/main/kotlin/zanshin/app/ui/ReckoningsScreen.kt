/* This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/. */

package zanshin.app.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.iverlein.zanshin.R
import zanshin.app.LocalLabels
import zanshin.app.Person
import zanshin.app.Reckoning
import zanshin.app.Reckonings
import zanshin.core.texts.gloss
import zanshin.core.tibetan.Ewts
import zanshin.core.tibetan.YearOfLife
import zanshin.core.tibetan.Circles
import zanshin.core.tibetan.HouseholdRound
import zanshin.core.tibetan.SmallReckonings
import zanshin.core.tibetan.Thirty
import zanshin.core.tibetan.MomentReckoning
import zanshin.core.tibetan.PebbleColour
import java.time.ZoneId
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.TextButton
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import zanshin.app.MatchReading
import zanshin.app.ReckoningHours
import zanshin.app.Relation
import zanshin.app.Relative
import zanshin.core.kyureki.Tone
import zanshin.core.texts.Catalog
import zanshin.core.tibetan.Care
import zanshin.core.tibetan.Force
import zanshin.core.tibetan.MatchWhole
import java.time.Instant
import java.time.ZonedDateTime

/**
 * The Reckonings section (SPEC §10.11, ROADMAP R1, U30): the front page for [person], each reckoning opening on a view
 * of its own. [year] is the Tibetan year of the day shown when the section was opened; [opened] is the reckoning it
 * opens straight on, from the year's balloon, or null for the front page. Back leads the way it came: from a
 * reckoning to the front page, unless the section was opened on it, and from the front page out through [onBack].
 * [hours] keeps the moment each person's year was first reckoned at (D43), changed through [onHours]; what a
 * reckoning lacks is asked for where it is missing (U31) and saved with the person through [onSavePerson].
 */
@Composable
fun ReckoningsScreen(
    year: Int,
    opened: Reckoning?,
    zone: ZoneId,
    place: zanshin.core.astro.Place?,
    person: Person?,
    hours: ReckoningHours,
    onHours: (ReckoningHours) -> Unit,
    onSavePerson: (Person) -> Unit,
    onPeople: () -> Unit,
    onBack: () -> Unit,
) {
    var shown by rememberSaveable { mutableStateOf(opened) }
    var sheet by remember { mutableStateOf<Annotation?>(null) }
    var ask by remember { mutableStateOf<Ask?>(null) }
    // The year of age's year, stepped on its own view; never before the person's first year.
    var shownYear by rememberSaveable(person?.birth) { mutableStateOf(person?.let { maxOf(year, Reckonings.birthYear(it)) } ?: year) }
    val back = { if (shown != null && opened == null) shown = null else onBack() }
    BackHandler(onBack = back)

    // The moment the shown year was first reckoned at, kept with the person and the year (D43); the present one until
    // it is kept.
    val opening = remember { ZonedDateTime.now(zone) }
    val reckoned = person?.let { p -> hours.at(p, shownYear)?.let { Instant.ofEpochSecond(it).atZone(zone) } } ?: opening
    LaunchedEffect(person, shownYear, hours) {
        if (person != null && hours.at(person, shownYear) == null) onHours(hours.keep(person, shownYear, opening.toEpochSecond()))
    }
    val reckonAgain = { person?.let { onHours(hours.keep(it, shownYear, ZonedDateTime.now(zone).toEpochSecond())) }; Unit }
    val hour = hourOfReckoning(zone, reckoned)

    Column(
        Modifier
            .fillMaxSize()
            .background(Palette.ink)
            .windowInsetsPadding(WindowInsets.safeDrawing),
    ) {
        val open: (Annotation) -> Unit = { sheet = it }
        val onAsk: (Ask) -> Unit = { ask = it }
        when (shown) {
            null -> FrontPage(person, shownYear, reckoned, hour, zone, onPeople, back, open, onAsk, reckonAgain) { shown = it }
            Reckoning.BIRTH -> BirthView(person, onPeople, back, open, onAsk)
            Reckoning.MATCH -> MatchView(person, onPeople, back, open, onAsk)
            Reckoning.YEAR_OF_AGE -> YearOfAgeView(person, shownYear, hour, reckoned, onYear = { shownYear = it }, onPeople, back, open, onAsk, reckonAgain)
            Reckoning.HOUSEHOLD -> HouseholdView(person, shownYear, hour, onYear = { shownYear = it }, onPeople, back, open, onAsk)
            Reckoning.DEAD -> DeadView(person, onPeople, back, open, onAsk)
            Reckoning.THIRTY -> ThirtyScreen(person, onPeople, back, open)
            Reckoning.CIRCLES -> CirclesScreen(person, onPeople, back, open)
            Reckoning.SMALL -> SmallView(person, shownYear, onYear = { shownYear = it }, onPeople, back, open)
            Reckoning.MOMENT -> MomentView(person, zone, onPeople, back, open) { shown = Reckoning.DREAM }
            Reckoning.ILLNESS -> IllnessView(person, zone, onPeople, back, open)
            Reckoning.DREAM -> DreamScreen(zone, place, back)
        }
    }
    sheet?.let { ReadingSheet(it) { sheet = null } }
    if (person != null) when (val a = ask) {
        null -> Unit
        Ask.Gender -> PersonDialog(initial = person, onSave = { onSavePerson(it); ask = null }, onDelete = null, onDismiss = { ask = null })
        is Ask.Kin -> RelativeDialog(
            tree = person.relatives,
            owner = personLabel(person),
            initial = a.initial,
            of = a.initial?.of,
            onSave = { onSavePerson(person.copy(relatives = person.relatives.put(it))); ask = null },
            onDelete = null,
            onDismiss = { ask = null },
            presetRelation = a.relation,
            presetDied = a.died,
            presetHousehold = a.household,
        )
    }
}

/**
 * What a reckoning lacks, asked for where it is missing (ROADMAP U31): the person's own gender, in the person's
 * dialog, or a relative, [Kin.initial] to complete or a new one entered under the person as [Kin.relation], having
 * [Kin.died] or of the [Kin.household].
 */
sealed interface Ask {
    data object Gender : Ask

    data class Kin(val initial: Relative?, val relation: Relation? = null, val died: Boolean = false, val household: Boolean = false) : Ask

    companion object {
        /** The person's mother, entered without a birth year, or a new one. */
        fun mother(p: Person): Ask = Kin(p.relatives.under(null).firstOrNull { it.relation == Relation.MOTHER }, Relation.MOTHER)

        /** The person's father, entered without a birth year, or a new one: a son's hundred pebbles need his year. */
        fun father(p: Person): Ask = Kin(p.relatives.under(null).firstOrNull { it.relation == Relation.FATHER }, Relation.FATHER)

        /** The person's spouse entered without a birth year, or a new one. */
        fun spouse(p: Person): Ask = Kin(p.relatives.under(null).firstOrNull { it.relation == Relation.SPOUSE && it.birth == null }, Relation.SPOUSE)
    }
}

/** The one thing a reckoning lacks, in the accent, opening the dialog that adds it (ROADMAP U31). */
@Composable
internal fun AskRow(text: String, onClick: () -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .clickable(role = Role.Button, onClick = onClick)
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Icon(Icons.Plus, contentDescription = null, tint = Palette.saffron, modifier = Modifier.size(18.dp))
        Text(text, style = body.copy(fontSize = 15.sp, lineHeight = 20.sp, color = Palette.saffron), modifier = Modifier.weight(1f))
    }
}

/** The screen's header: Back, the title with a line under it, and what [trailing] adds at the end. */
@Composable
private fun Header(title: String, subtitle: String?, onBack: () -> Unit, trailing: @Composable () -> Unit = {}) {
    Row(Modifier.fillMaxWidth().heightIn(min = 64.dp).padding(start = 6.dp, end = 6.dp, top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        IconButton(onClick = onBack) { Icon(Icons.ChevronLeft, contentDescription = stringResource(R.string.back), tint = Palette.text) }
        Column(Modifier.weight(1f)) {
            Text(title, style = body.copy(fontSize = 18.sp, fontWeight = FontWeight.SemiBold, lineHeight = 23.sp))
            if (subtitle != null) Text(subtitle, style = body.copy(fontSize = 13.sp, color = Palette.muted, lineHeight = 17.sp))
        }
        trailing()
    }
}

/** The body under a header, scrolling. */
@Composable
private fun Body(content: @Composable () -> Unit) {
    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(start = 24.dp, end = 24.dp, top = 12.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) { content() }
}

/** Without a person chosen: what the reckonings need, and the way to People. */
@Composable
private fun NoPerson(onPeople: () -> Unit) {
    Text(stringResource(R.string.reckonings_no_person), style = body.copy(fontSize = 15.sp, lineHeight = 21.sp, color = Palette.muted), modifier = Modifier.padding(top = 12.dp))
    ScreenLinkRow(stringResource(R.string.menu_people), stringResource(R.string.health_choose_person), onPeople, Icons.Person)
}

/** The book's name under a screen's plain one (D42), with what [more] adds after it. */
@Composable
private fun bookLine(book: Int, more: String? = null): String = listOfNotNull(stringResource(book), more).joinToString(" · ")

/** "Your 51st year": the year of age's plain name (D42). */
@Composable
private fun yearName(person: Person, year: Int): String =
    LocalLabels.current.let { it.string(R.string.reckonings_your_year, it.ordinal(YearOfLife.age(Reckonings.birthYear(person), year))) }

/** "You and Dolma", or "Your marriage" without the spouse's name (D42). */
@Composable
private fun matchName(m: MatchReading?): String =
    m?.spouseName?.takeIf { it.isNotBlank() }?.let { stringResource(R.string.reckonings_match_name, it) } ?: stringResource(R.string.reckonings_match_plain)

/**
 * The front page (ROADMAP U30, D37 (b)): the person with "Change"; the year's card; "You and your family", the birth,
 * the match and the household, each with its verdict and mark or the one thing it lacks (U31); "When something
 * happens", an illness, a dream, a death, a question or a sign; and, until they move into the year (U33), the year's
 * other counts. With no one chosen the card asks for a birth date, and the illness and the dream still open.
 */
@Composable
private fun FrontPage(
    person: Person?,
    year: Int,
    reckoned: ZonedDateTime,
    hour: zanshin.core.tibetan.HourSign,
    zone: ZoneId,
    onPeople: () -> Unit,
    onBack: () -> Unit,
    onOpen: (Annotation) -> Unit,
    onAsk: (Ask) -> Unit,
    onReckonAgain: () -> Unit,
    onShow: (Reckoning) -> Unit,
) {
    val labels = LocalLabels.current
    Header(stringResource(R.string.menu_reckonings), person?.let { personLabel(it) } ?: stringResource(R.string.menu_no_one_chosen), onBack) {
        TextButton(onClick = onPeople) { Text(stringResource(R.string.reckonings_change), style = body.copy(fontSize = 15.sp, color = Palette.saffron)) }
    }
    Body {
        if (person == null) {
            Card {
                Text(stringResource(R.string.reckonings_no_person), style = body.copy(fontSize = 15.sp, lineHeight = 21.sp))
                AskRow(stringResource(R.string.reckonings_ask_birth), onPeople)
            }
        } else {
            val r = remember(person, year, hour) { Reckonings.yearOfAge(person, year, hour) }
            if (r != null) YearCard(person, r, reckoned, { onShow(Reckoning.YEAR_OF_AGE) }, onOpen, onAsk, onReckonAgain)

            Section(stringResource(R.string.reckonings_section_family))
            val birth = remember(person) { Reckonings.birth(person) }
            val whole = remember(person) { Reckonings.birthWhole(person) }
            when {
                birth == null -> FrontRow(Icons.Pebbles, stringResource(R.string.reckonings_birth_name), null, stringResource(R.string.reckonings_ask_mother)) { onAsk(Ask.mother(person)) }
                person.gender == null -> FrontRow(Icons.Pebbles, stringResource(R.string.reckonings_birth_name), null, stringResource(R.string.reckonings_ask_gender)) { onAsk(Ask.Gender) }
                whole == null && birth.father == null -> FrontRow(Icons.Pebbles, stringResource(R.string.reckonings_birth_name), null, stringResource(R.string.reckonings_ask_father)) { onAsk(Ask.father(person)) }
                whole == null -> FrontRow(Icons.Pebbles, stringResource(R.string.reckonings_birth_name), null, stringResource(R.string.birth_together_needed), ask = false) { onShow(Reckoning.BIRTH) }
                else -> FrontRow(
                    Icons.Pebbles, stringResource(R.string.reckonings_birth_name),
                    when (whole) {
                        zanshin.core.tibetan.BirthWhole.GOOD -> Tone.GOOD
                        zanshin.core.tibetan.BirthWhole.EVEN -> Tone.MIXED
                        zanshin.core.tibetan.BirthWhole.BAD -> Tone.BAD
                    },
                    whole.english.replaceFirstChar { it.uppercase(labels.locale) },
                ) { onShow(Reckoning.BIRTH) }
            }
            val m = remember(person) { Reckonings.match(person) }
            when {
                m != null -> {
                    val w = Reckonings.matchWhole(m)
                    FrontRow(
                        Icons.Pebbles, matchName(m),
                        when (w) {
                            MatchWhole.KARMA -> Tone.GOOD
                            MatchWhole.KIN, MatchWhole.MIXED -> Tone.MIXED
                            MatchWhole.ENMITY -> Tone.BAD
                        },
                        gloss(w).replaceFirstChar { it.uppercase(labels.locale) },
                    ) { onShow(Reckoning.MATCH) }
                }
                person.gender == null -> FrontRow(Icons.Pebbles, matchName(null), null, stringResource(R.string.reckonings_ask_gender)) { onAsk(Ask.Gender) }
                person.relatives.list.none { it.of == null && it.relation == Relation.SPOUSE && it.birth != null } ->
                    FrontRow(Icons.Pebbles, matchName(null), null, stringResource(R.string.reckonings_ask_spouse)) { onAsk(Ask.spouse(person)) }
                else -> FrontRow(Icons.Pebbles, matchName(null), Tone.NEUTRAL, stringResource(R.string.match_needed_short)) { onShow(Reckoning.MATCH) }
            }
            val h = remember(person, year, hour) { Reckonings.household(person, year, hour) }
            val round = h.round
            if (round != null) {
                FrontRow(
                    Icons.Pebbles, stringResource(R.string.reckonings_household_name),
                    if (round.blackTheMore) Tone.BAD else Tone.GOOD,
                    stringResource(if (round.blackTheMore) R.string.reckonings_household_black else R.string.reckonings_household_white),
                ) { onShow(Reckoning.HOUSEHOLD) }
            } else {
                val (text, a) = householdAsk(person, h, labels)
                FrontRow(Icons.Pebbles, stringResource(R.string.reckonings_household_name), null, text) { onAsk(a) }
            }
        }

        Section(stringResource(R.string.reckonings_section_happens))
        FrontRow(Icons.Pulse, stringResource(R.string.reckonings_illness_name), null, stringResource(R.string.reckonings_illness_subtitle), ask = false) { onShow(Reckoning.ILLNESS) }
        FrontRow(Icons.Moon, stringResource(R.string.reckonings_dream_name), null, stringResource(R.string.reckonings_dream_subtitle), ask = false) { onShow(Reckoning.DREAM) }
        if (person != null) {
            val dead = remember(person) { Reckonings.dead(person) }
            val reckoned = dead.count { it.second != null }
            when {
                dead.isEmpty() -> FrontRow(Icons.Lamp, stringResource(R.string.reckonings_dead_name), null, stringResource(R.string.reckonings_ask_dead)) { onAsk(Ask.Kin(null, died = true)) }
                reckoned == 0 -> FrontRow(Icons.Lamp, stringResource(R.string.reckonings_dead_name), null, labels.string(R.string.reckonings_ask_complete, relativeLabel(person.relatives, dead[0].first, labels))) { onAsk(Ask.Kin(dead[0].first)) }
                else -> FrontRow(Icons.Lamp, stringResource(R.string.reckonings_dead_name), null, labels.string(R.string.reckonings_dead_subtitle, reckoned), ask = false) { onShow(Reckoning.DEAD) }
            }
            FrontRow(Icons.Question, stringResource(R.string.reckonings_moment_name), null, stringResource(R.string.reckonings_moment_line), ask = false) { onShow(Reckoning.MOMENT) }

            // The year's other counts, until block 107 moves them into the year (U33).
            Section(stringResource(R.string.reckonings_section_counts))
            val age = YearOfLife.age(Reckonings.birthYear(person), Reckonings.presentYear())
            val circles = Circles.all(Reckonings.birthSign(person), age)
            FrontRow(
                Icons.Pebbles, stringResource(R.string.circles_title), Tone.NEUTRAL,
                labels.string(R.string.reckonings_circles_subtitle, labels.ordinal(age), circles.sumOf { c -> c.pebbles.values.count { it == PebbleColour.WHITE } }, circles.sumOf { c -> c.pebbles.values.count { it == PebbleColour.BLACK } }),
                ask = false,
            ) { onShow(Reckoning.CIRCLES) }
            val points = Thirty.all(Reckonings.birthSign(person), age)
            FrontRow(
                Icons.Pebbles, stringResource(R.string.thirty_title), Tone.NEUTRAL,
                labels.string(R.string.reckonings_circles_subtitle, labels.ordinal(age), points.sumOf { p -> p.pebbles.count { it == PebbleColour.WHITE } }, points.sumOf { p -> p.pebbles.count { it == PebbleColour.BLACK } }),
                ask = false,
            ) { onShow(Reckoning.THIRTY) }
            val smallAge = YearOfLife.age(Reckonings.birthYear(person), year)
            FrontRow(
                Icons.Pebbles, stringResource(R.string.reckonings_small_name), Tone.NEUTRAL,
                labels.string(R.string.reckonings_small_subtitle, labels.ordinal(smallAge), SmallReckonings.startingPoints(Reckonings.birthSign(person), smallAge).sumOf { it.cut.size }),
                ask = false,
            ) { onShow(Reckoning.SMALL) }
        } else {
            FrontRow(Icons.Question, stringResource(R.string.reckonings_moment_name), null, stringResource(R.string.reckonings_moment_line), ask = false) { onShow(Reckoning.MOMENT) }
        }
    }
}

/** What the household round lacks (U31): the first of the household without a birth year or a gender, or more people. */
private fun householdAsk(person: Person, h: zanshin.app.HouseholdReading, labels: zanshin.app.Labels): Pair<String, Ask> {
    if (h.missing.isNotEmpty()) {
        val first = h.missing.first()
        return if (first == null) labels.string(R.string.reckonings_ask_gender) to Ask.Gender
        else labels.string(R.string.reckonings_ask_member, first.name.ifBlank { relativeLabel(person.relatives, first, labels) }) to Ask.Kin(first)
    }
    return labels.string(R.string.reckonings_ask_household, h.members.size, HouseholdRound.FEWEST) to Ask.Kin(null, household = true)
}

/** [mark] centred on the first line of a text beside it whose line height is [lineHeight], at any font scale. */
@Composable
private fun FirstLine(lineHeight: androidx.compose.ui.unit.TextUnit, mark: @Composable () -> Unit) {
    val height = with(androidx.compose.ui.platform.LocalDensity.current) { lineHeight.toDp() }
    androidx.compose.foundation.layout.Box(Modifier.height(height), contentAlignment = Alignment.Center) { mark() }
}

/** A raised card on the front page. */
@Composable
private fun Card(onClick: (() -> Unit)? = null, content: @Composable () -> Unit) {
    Column(
        Modifier
            .padding(top = 8.dp, bottom = 8.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Palette.raised)
            .let { if (onClick == null) it else it.clickable(role = Role.Button, onClick = onClick) }
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) { content() }
}

/**
 * The year's card (ROADMAP U30, D43): "Your 51st year" and the year's sign, the verdict in a sentence by the aspect
 * that matters most, the four aspects with their marks, the hour it was reckoned at with "Reckon again", and "What to
 * do this year", which opens the year together's sheet with its remedies; a tap elsewhere opens the year. Without a
 * gender it asks for one.
 */
@Composable
private fun YearCard(
    person: Person,
    r: zanshin.core.tibetan.YearReckoning,
    reckoned: ZonedDateTime,
    onYear: () -> Unit,
    onOpen: (Annotation) -> Unit,
    onAsk: (Ask) -> Unit,
    onReckonAgain: () -> Unit,
) {
    val labels = LocalLabels.current
    val together = yearTogetherAnnotation(r, Reckonings.kin(person), labels)
    Card(onClick = onYear) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(yearName(person, r.year), style = body.copy(fontSize = 20.sp, fontWeight = FontWeight.SemiBold, lineHeight = 26.sp))
                Text(
                    labels.string(R.string.reckonings_year_header, labels.string(R.string.element_animal, gloss(r.present.element), gloss(r.present.animal)), r.year, r.year + 1),
                    style = body.copy(fontSize = 13.sp, color = Palette.muted, lineHeight = 18.sp),
                )
            }
            Icon(Icons.ChevronRight, contentDescription = null, tint = Palette.faint, modifier = Modifier.size(16.dp))
        }
        val chief = Care.of(r.gender, r.age).force
        if (together == null || chief == null) {
            AskRow(stringResource(R.string.reckonings_ask_gender)) { onAsk(Ask.Gender) }
            return@Card
        }
        val first = r.predictive(chief)!!
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.padding(top = 4.dp)) {
            FirstLine(22.sp) { ToneDot(colourTone(first), size = 12.dp) }
            Text(Catalog.text("reading.YearTogether.${first.name}"), style = body.copy(fontSize = 16.sp, lineHeight = 22.sp), modifier = Modifier.weight(1f))
        }
        FlowRow(horizontalArrangement = Arrangement.spacedBy(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp), modifier = Modifier.padding(top = 2.dp)) {
            Force.entries.forEach { f ->
                val c = r.predictive(f)!!
                val name = f.english.replaceFirstChar { it.uppercase(labels.locale) }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.semantics(mergeDescendants = true) { contentDescription = labels.string(R.string.year_predictive_title, name, colourWord(c, labels)) },
                ) {
                    ToneDot(colourTone(c), size = 9.dp)
                    Text(name, style = body.copy(fontSize = 14.sp, fontWeight = if (f == chief) FontWeight.SemiBold else FontWeight.Normal))
                }
            }
        }
        Text(labels.string(R.string.year_care_title, chief.english), style = body.copy(fontSize = 13.sp, color = Palette.muted, lineHeight = 18.sp))
        r.hour?.let { h ->
            Text(
                labels.string(R.string.reckonings_reckoned, reckoned.format(labels.shortDate), hourName(h, labels)),
                style = body.copy(fontSize = 13.sp, color = Palette.muted, lineHeight = 18.sp),
            )
        }
        // The two buttons wrap one under the other where large text leaves no room for both (A2).
        FlowRow(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            TextButton(onClick = { onOpen(together) }) { Text(stringResource(R.string.reckonings_what_to_do), style = body.copy(fontSize = 15.sp, color = Palette.saffron, fontWeight = FontWeight.Medium)) }
            TextButton(onClick = onReckonAgain) { Text(stringResource(R.string.reckonings_reckon_again), style = body.copy(fontSize = 14.sp, color = Palette.muted)) }
        }
    }
}

/**
 * A row of the front page: [icon], the plain [title] and under it the verdict [line] with its [tone]'s mark, or, with
 * [ask], the one thing it lacks in the accent (U31).
 */
@Composable
private fun FrontRow(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, tone: Tone?, line: String, ask: Boolean = tone == null, onClick: () -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .heightIn(min = 56.dp)
            .clickable(role = Role.Button, onClick = onClick)
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Icon(icon, contentDescription = null, tint = Palette.muted, modifier = Modifier.size(22.dp))
        Column(Modifier.weight(1f)) {
            Text(title, style = body.copy(fontSize = 16.sp, fontWeight = FontWeight.Medium, lineHeight = 21.sp))
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                if (tone != null && tone != Tone.NEUTRAL) {
                    val spoken = toneLabel(tone)
                    FirstLine(19.sp) { ToneDot(tone, size = 9.dp, modifier = Modifier.semantics { contentDescription = spoken }) }
                }
                Text(line, style = body.copy(fontSize = 14.sp, lineHeight = 19.sp, color = if (ask) Palette.saffron else Palette.muted))
            }
        }
        Icon(if (ask) Icons.Plus else Icons.ChevronRight, contentDescription = null, tint = if (ask) Palette.saffron else Palette.faint, modifier = Modifier.size(16.dp))
    }
}

/** The thirty starting points of [person] in the present year (SPEC §5.9.7, ROADMAP R2v). */
@Composable
private fun ThirtyScreen(person: Person?, onPeople: () -> Unit, onBack: () -> Unit, onOpen: (Annotation) -> Unit) {
    Header(stringResource(R.string.thirty_title), person?.let { personLabel(it) }, onBack)
    Body {
        if (person == null) {
            NoPerson(onPeople)
            return@Body
        }
        val birth = Reckonings.birthSign(person)
        val age = YearOfLife.age(Reckonings.birthYear(person), Reckonings.presentYear())
        ThirtyView(person, birth, age, remember(person, age) { Thirty.all(birth, age) }, onOpen)
    }
}

/** The thirteen circles of [person] in the present year (SPEC §5.9.6, ROADMAP R2u). */
@Composable
private fun CirclesScreen(person: Person?, onPeople: () -> Unit, onBack: () -> Unit, onOpen: (Annotation) -> Unit) {
    Header(stringResource(R.string.circles_title), person?.let { personLabel(it) }, onBack)
    Body {
        if (person == null) {
            NoPerson(onPeople)
            return@Body
        }
        val birth = Reckonings.birthSign(person)
        val age = YearOfLife.age(Reckonings.birthYear(person), Reckonings.presentYear())
        CirclesView(person, birth, age, remember(person, age) { Circles.all(birth, age) }, onOpen)
    }
}

/** The household round (SPEC §5.9.10, ROADMAP R9) of [person]'s household in the Tibetan year [year], stepped a year at a time from their first. */
@Composable
private fun HouseholdView(person: Person?, year: Int, hour: zanshin.core.tibetan.HourSign, onYear: (Int) -> Unit, onPeople: () -> Unit, onBack: () -> Unit, onOpen: (Annotation) -> Unit, onAsk: (Ask) -> Unit) {
    val labels = LocalLabels.current
    val sign = YearOfLife.yearSign(year)
    Header(
        stringResource(R.string.reckonings_household_name),
        bookLine(R.string.household_title, labels.string(R.string.reckonings_year_header, labels.string(R.string.element_animal, gloss(sign.element), gloss(sign.animal)), year, year + 1)),
        onBack,
    ) {
        if (person != null) {
            val first = Reckonings.birthYear(person)
            IconButton(onClick = { onYear(year - 1) }, enabled = year > first) {
                Icon(Icons.ChevronLeft, contentDescription = stringResource(R.string.reckonings_year_before), tint = if (year > first) Palette.muted else Palette.faint)
            }
            IconButton(onClick = { onYear(year + 1) }) {
                Icon(Icons.ChevronRight, contentDescription = stringResource(R.string.reckonings_year_after), tint = Palette.muted)
            }
        }
    }
    Body {
        if (person == null) {
            NoPerson(onPeople)
        } else {
            val h = remember(person, year, hour) { Reckonings.household(person, year, hour) }
            HouseholdRoundView(person, h, onOpen)
            if (h.round == null) householdAsk(person, h, labels).let { (text, a) -> AskRow(text) { onAsk(a) } }
        }
    }
}

/** Ch. 27's small reckonings (SPEC §5.9.9, ROADMAP R6) of [person] in the Tibetan year [year], stepped a year at a time from their first. */
@Composable
private fun SmallView(person: Person?, year: Int, onYear: (Int) -> Unit, onPeople: () -> Unit, onBack: () -> Unit, onOpen: (Annotation) -> Unit) {
    val labels = LocalLabels.current
    val sign = YearOfLife.yearSign(year)
    Header(
        stringResource(R.string.reckonings_small_name),
        bookLine(R.string.small_title) + " · " + labels.string(R.string.reckonings_year_header, labels.string(R.string.element_animal, gloss(sign.element), gloss(sign.animal)), year, year + 1),
        onBack,
    ) {
        if (person != null) {
            val first = Reckonings.birthYear(person)
            IconButton(onClick = { onYear(year - 1) }, enabled = year > first) {
                Icon(Icons.ChevronLeft, contentDescription = stringResource(R.string.reckonings_year_before), tint = if (year > first) Palette.muted else Palette.faint)
            }
            IconButton(onClick = { onYear(year + 1) }) {
                Icon(Icons.ChevronRight, contentDescription = stringResource(R.string.reckonings_year_after), tint = Palette.muted)
            }
        }
    }
    Body {
        if (person == null) NoPerson(onPeople) else SmallReckoningsView(person, year, onOpen)
    }
}

/**
 * WB's illness reckoning (SPEC §10.10, ROADMAP H2b), the Health screen's Illness tab on a day of its own: today to
 * begin with at the present time, stepped day by day.
 */
@Composable
private fun IllnessView(person: Person?, zone: ZoneId, onPeople: () -> Unit, onBack: () -> Unit, onOpen: (Annotation) -> Unit) {
    val labels = LocalLabels.current
    var date by rememberSaveable { mutableStateOf(java.time.LocalDate.now(zone)) }
    var time by rememberSaveable { mutableStateOf(java.time.LocalTime.now(zone).withSecond(0).withNano(0)) }
    Header(stringResource(R.string.reckonings_illness_name), bookLine(R.string.illness_title, date.format(labels.headerDate)), onBack) {
        IconButton(onClick = { date = date.minusDays(1) }) { Icon(Icons.ChevronLeft, contentDescription = stringResource(R.string.health_day_before), tint = Palette.muted) }
        IconButton(onClick = { date = date.plusDays(1) }) { Icon(Icons.ChevronRight, contentDescription = stringResource(R.string.health_day_after), tint = Palette.muted) }
    }
    Body { IllnessReckoningView(person, date, time, zone, { time = it }, onPeople, onOpen) }
}

/** The reckoning of the moment (SPEC §5.9.5, ROADMAP R2o), now at [zone]. */
@Composable
private fun MomentView(person: Person?, zone: ZoneId, onPeople: () -> Unit, onBack: () -> Unit, onOpen: (Annotation) -> Unit, onDream: () -> Unit) {
    Header(stringResource(R.string.reckonings_moment_name), bookLine(R.string.moment_title, person?.let { personLabel(it) }), onBack)
    Body { MomentReckoningView(remember { Reckonings.moment(java.time.ZonedDateTime.now(zone)) }, person, onPeople, onOpen, onDream) }
}

/**
 * The dream reading (SPEC §5.9.11, ROADMAP S2): the night before a day of its own, today to begin with, stepped day by
 * day; it asks for no one.
 */
@Composable
private fun DreamScreen(zone: ZoneId, place: zanshin.core.astro.Place?, onBack: () -> Unit) {
    val labels = LocalLabels.current
    var date by rememberSaveable { mutableStateOf(java.time.LocalDate.now(zone)) }
    Header(stringResource(R.string.reckonings_dream_name), bookLine(R.string.dream_title, date.format(labels.headerDate)), onBack) {
        IconButton(onClick = { date = date.minusDays(1) }) { Icon(Icons.ChevronLeft, contentDescription = stringResource(R.string.health_day_before), tint = Palette.muted) }
        IconButton(onClick = { date = date.plusDays(1) }) { Icon(Icons.ChevronRight, contentDescription = stringResource(R.string.health_day_after), tint = Palette.muted) }
    }
    Body { DreamReadingView(date, place) }
}

/** The reckoning for the dead (SPEC §5.9.4, ROADMAP R2n) of [person]'s relatives who have died, or what it needs. */
@Composable
private fun DeadView(person: Person?, onPeople: () -> Unit, onBack: () -> Unit, onOpen: (Annotation) -> Unit, onAsk: (Ask) -> Unit) {
    Header(stringResource(R.string.reckonings_dead_name), bookLine(R.string.dead_title, person?.let { personLabel(it) }), onBack)
    Body {
        if (person == null) {
            NoPerson(onPeople)
            return@Body
        }
        DeadReckoningView(person, remember(person) { Reckonings.dead(person) }, onAsk, onOpen)
    }
}

/** The reckoning of [person]'s birth (SPEC §5.9.2, ROADMAP R2), or what it needs. */
@Composable
private fun BirthView(person: Person?, onPeople: () -> Unit, onBack: () -> Unit, onOpen: (Annotation) -> Unit, onAsk: (Ask) -> Unit) {
    val b = remember(person) { person?.let { Reckonings.birth(it) } }
    Header(stringResource(R.string.reckonings_birth_name), bookLine(R.string.birth_title, person?.let { personLabel(it) }), onBack)
    Body {
        when {
            person == null -> NoPerson(onPeople)
            b == null -> {
                Text(stringResource(R.string.birth_natal_needed), style = body.copy(fontSize = 15.sp, lineHeight = 21.sp, color = Palette.muted), modifier = Modifier.padding(top = 12.dp))
                AskRow(stringResource(R.string.reckonings_ask_mother)) { onAsk(Ask.mother(person)) }
                PowerSection(person, onOpen)
            }
            else -> {
                if (person.gender == null) AskRow(stringResource(R.string.reckonings_ask_gender)) { onAsk(Ask.Gender) }
                else if (person.gender == zanshin.core.tibetan.Gender.MALE && b.father == null) AskRow(stringResource(R.string.reckonings_ask_father)) { onAsk(Ask.father(person)) }
                BirthReckoningView(person, b, onOpen)
            }
        }
    }
}

/** The marriage match of [person] and their spouse (SPEC §5.9.3, ROADMAP R3), or what it needs. */
@Composable
private fun MatchView(person: Person?, onPeople: () -> Unit, onBack: () -> Unit, onOpen: (Annotation) -> Unit, onAsk: (Ask) -> Unit) {
    val m = remember(person) { person?.let { Reckonings.match(it) } }
    Header(matchName(m), bookLine(R.string.match_title, person?.let { personLabel(it) }), onBack)
    Body {
        when {
            person == null -> NoPerson(onPeople)
            m == null -> {
                Text(stringResource(R.string.match_needed), style = body.copy(fontSize = 15.sp, lineHeight = 21.sp, color = Palette.muted), modifier = Modifier.padding(top = 12.dp))
                when {
                    person.gender == null -> AskRow(stringResource(R.string.reckonings_ask_gender)) { onAsk(Ask.Gender) }
                    person.relatives.list.none { it.of == null && it.relation == Relation.SPOUSE && it.birth != null } ->
                        AskRow(stringResource(R.string.reckonings_ask_spouse)) { onAsk(Ask.spouse(person)) }
                }
            }
            else -> MatchReckoningView(m, onOpen)
        }
    }
}

/**
 * The year of age (SPEC §5.9.1) of [person] in the Tibetan year [year], stepped a year at a time from their first;
 * [hour] the hour of reckoning, that of the moment [reckoned] the year was first reckoned at (D43).
 */
@Composable
private fun YearOfAgeView(
    person: Person?,
    year: Int,
    hour: zanshin.core.tibetan.HourSign,
    reckoned: ZonedDateTime,
    onYear: (Int) -> Unit,
    onPeople: () -> Unit,
    onBack: () -> Unit,
    onOpen: (Annotation) -> Unit,
    onAsk: (Ask) -> Unit,
    onReckonAgain: () -> Unit,
) {
    val labels = LocalLabels.current
    val sign = YearOfLife.yearSign(year)
    val r = remember(person, year, hour) { person?.let { Reckonings.yearOfAge(it, year, hour) } }
    Header(
        person?.let { yearName(it, year) } ?: stringResource(R.string.year_title),
        bookLine(R.string.year_title, labels.string(R.string.reckonings_year_header, labels.string(R.string.element_animal, gloss(sign.element), gloss(sign.animal)), year, year + 1)),
        onBack,
    ) {
        if (person != null) {
            val first = Reckonings.birthYear(person)
            IconButton(onClick = { onYear(year - 1) }, enabled = year > first) {
                Icon(Icons.ChevronLeft, contentDescription = stringResource(R.string.reckonings_year_before), tint = if (year > first) Palette.muted else Palette.faint)
            }
            IconButton(onClick = { onYear(year + 1) }) {
                Icon(Icons.ChevronRight, contentDescription = stringResource(R.string.reckonings_year_after), tint = Palette.muted)
            }
        }
    }
    Body {
        if (person == null || r == null) NoPerson(onPeople) else YearOfAge(person, r, reckoned, onOpen, onAsk, onReckonAgain)
    }
}
