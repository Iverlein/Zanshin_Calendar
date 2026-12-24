/* This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/. */

package zanshin.app.wheel

import android.content.Context
import android.content.SharedPreferences
import zanshin.app.CalendarKind
import zanshin.app.Days
import zanshin.app.Settings
import zanshin.app.bell.BellSettings
import zanshin.core.tibetan.TibetanCalendar
import java.time.Instant
import java.time.ZoneId
import java.time.ZonedDateTime

/** The prayer wheel's settings (SPEC §10.12), one set for the screen and the wallpaper; stored on the device only. */
class WheelSettings(context: Context) {
    val prefs: SharedPreferences = context.getSharedPreferences("zanshin", Context.MODE_PRIVATE)
    private val app = Settings(context)

    var mantra: WheelMantra
        get() = enumOf(KEY_MANTRA, WheelMantra.MANI)
        set(value) = prefs.edit().putString(KEY_MANTRA, value.name).apply()

    /** The user's own line, for [WheelMantra.OWN]. */
    var ownLine: String
        get() = prefs.getString(KEY_OWN, null).orEmpty()
        set(value) = prefs.edit().putString(KEY_OWN, BellSettings.cleanMessage(value)).apply()

    /**
     * Whether [mantra] turns counter-clockwise: off by default, kept apart for the user's own line and for each
     * [WheelMantra.reversible] mantra, and never on for any other.
     */
    fun reversed(mantra: WheelMantra): Boolean = mantra.reversible && prefs.getBoolean(reversedKey(mantra), false)

    fun setReversed(mantra: WheelMantra, value: Boolean) {
        if (mantra.reversible) prefs.edit().putBoolean(reversedKey(mantra), value).apply()
    }

    private fun reversedKey(mantra: WheelMantra): String =
        if (mantra == WheelMantra.OWN) KEY_OWN_REVERSED else KEY_REVERSED + mantra.name

    var form: WheelForm
        get() = enumOf(KEY_FORM, WheelForm.DRUM)
        set(value) = prefs.edit().putString(KEY_FORM, value.name).apply()

    /** The script and ground as one pair; a script and ground stored apart, as before, become a pair on first read. */
    var colours: WheelColours
        get() {
            if (prefs.contains(KEY_SCRIPT) || prefs.contains(KEY_GROUND)) {
                val pair = WheelColours.carriedOver(prefs.getString(KEY_SCRIPT, null), prefs.getString(KEY_GROUND, null))
                prefs.edit().putString(KEY_COLOURS, pair.name).remove(KEY_SCRIPT).remove(KEY_GROUND).apply()
                return pair
            }
            return enumOf(KEY_COLOURS, WheelColours.DEFAULT)
        }
        set(value) = prefs.edit().putString(KEY_COLOURS, value.name).apply()

    /** Whether the screen stays on while only the wheel is shown. */
    var keepScreenOn: Boolean
        get() = prefs.getBoolean(KEY_KEEP_ON, false)
        set(value) = prefs.edit().putBoolean(KEY_KEEP_ON, value).apply()

    /** Whether the wheel takes the day's mantra and colours on the practice days and festivals; off by default. */
    var follow: Boolean
        get() = prefs.getBoolean(KEY_FOLLOW, false)
        set(value) = prefs.edit().putBoolean(KEY_FOLLOW, value).apply()

    /** Whether [surface] follows the day once [follow] is on; each on by default. */
    fun follows(surface: WheelSurface): Boolean = prefs.getBoolean(surface.key, true)

    fun setFollows(surface: WheelSurface, value: Boolean) = prefs.edit().putBoolean(surface.key, value).apply()

    /** The mantra the days of [day] turn: its own unless another was set; none for the mantra chosen for every day. */
    fun mantraOf(day: WheelDay): WheelMantra? = when (val stored = prefs.getString(KEY_DAY + day.name + MANTRA, null)) {
        null -> day.mantra
        else -> WheelMantra.entries.firstOrNull { it.name == stored }
    }

    fun setMantraOf(day: WheelDay, value: WheelMantra?) = prefs.edit().putString(KEY_DAY + day.name + MANTRA, value?.name ?: AS_CHOSEN).apply()

    /** The pair the days of [day] turn: its own unless another was set; none for the pair chosen for every day. */
    fun coloursOf(day: WheelDay): WheelColours? = when (val stored = prefs.getString(KEY_DAY + day.name + COLOURS, null)) {
        null -> day.colours
        else -> WheelColours.entries.firstOrNull { it.name == stored }
    }

    fun setColoursOf(day: WheelDay, value: WheelColours?) = prefs.edit().putString(KEY_DAY + day.name + COLOURS, value?.name ?: AS_CHOSEN).apply()

    /** The zone whose clock turns the Tibetan day, the saved place's as on the page and the widget. */
    private val zone: ZoneId get() = app.place?.place?.zone ?: ZoneId.systemDefault()

    /** The figure of the Tibetan day running at [now], whether or not anything follows it. */
    fun today(now: Instant = Instant.now()): WheelDay? = WheelDay.of(TibetanCalendar.of(Days.today(CalendarKind.TIBETAN, zone, now)))

    /** The figure [surface] shows at [now]: today's, if the wheel follows the day there. */
    fun dayOn(surface: WheelSurface, now: Instant = Instant.now()): WheelDay? = if (follow && follows(surface)) today(now) else null

    /** When the Tibetan day running at [now] ends, 05:00 on the place's clock (SPEC §4). */
    fun dayTurn(now: Instant = Instant.now()): Instant {
        val date = Days.today(CalendarKind.TIBETAN, zone, now)
        return ZonedDateTime.of(date.plusDays(1), Days.DAWN, zone).toInstant()
    }

    /** The pair shown on a day of [day], or on a day of no figure. */
    fun colours(day: WheelDay?): WheelColours = day?.let(::coloursOf) ?: colours

    /** What the wheel shows on a day of [day], or on a day of no figure; an own line left empty shows the first mantra. */
    fun look(day: WheelDay? = null): WheelLook {
        val words = day?.let(::mantraOf) ?: mantra
        val text = words.text ?: ownLine.ifEmpty { WheelMantra.MANI.text.orEmpty() }
        val pair = colours(day)
        // An own line left empty shows the first mantra, which never turns the other way.
        val turnsBack = reversed(words) && (words != WheelMantra.OWN || ownLine.isNotEmpty())
        return WheelLook(text, form, pair.script, pair.ground, turnsBack)
    }

    private val WheelSurface.key: String
        get() = when (this) {
            WheelSurface.WALLPAPER -> KEY_FOLLOW_WALLPAPER
            WheelSurface.SCREEN -> KEY_FOLLOW_SCREEN
        }

    private inline fun <reified T : Enum<T>> enumOf(key: String, default: T): T =
        prefs.getString(key, null)?.let { name -> enumValues<T>().firstOrNull { it.name == name } } ?: default

    companion object {
        private const val KEY_MANTRA = "wheel_mantra"
        private const val KEY_OWN = "wheel_own"
        private const val KEY_OWN_REVERSED = "wheel_own_reversed"
        private const val KEY_REVERSED = "wheel_reversed_"
        private const val KEY_FORM = "wheel_form"
        private const val KEY_COLOURS = "wheel_colours"

        /** The script and ground stored apart before they were chosen as a pair. */
        private const val KEY_SCRIPT = "wheel_script"
        private const val KEY_GROUND = "wheel_ground"
        private const val KEY_KEEP_ON = "wheel_keep_on"
        private const val KEY_FOLLOW = "wheel_follow"
        private const val KEY_FOLLOW_WALLPAPER = "wheel_follow_wallpaper"
        private const val KEY_FOLLOW_SCREEN = "wheel_follow_screen"

        /** A day's own mantra and pair, `wheel_day_<figure>_mantra` and `_colours`: a name of the list, or [AS_CHOSEN]. */
        private const val KEY_DAY = "wheel_day_"
        private const val MANTRA = "_mantra"
        private const val COLOURS = "_colours"
        private const val AS_CHOSEN = "AS_CHOSEN"

        /** Whether a preference key is one of the wheel's, for the wallpaper to draw it anew. */
        fun isWheelKey(key: String?): Boolean = key?.startsWith("wheel_") == true
    }
}
