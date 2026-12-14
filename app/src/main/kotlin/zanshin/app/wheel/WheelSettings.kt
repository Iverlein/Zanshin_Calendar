/* This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/. */

package zanshin.app.wheel

import android.content.Context
import android.content.SharedPreferences
import zanshin.app.bell.BellSettings

/** The prayer wheel's settings (SPEC §10.12), one set for the screen and the wallpaper; stored on the device only. */
class WheelSettings(context: Context) {
    val prefs: SharedPreferences = context.getSharedPreferences("zanshin", Context.MODE_PRIVATE)

    var mantra: WheelMantra
        get() = enumOf(KEY_MANTRA, WheelMantra.MANI)
        set(value) = prefs.edit().putString(KEY_MANTRA, value.name).apply()

    /** The user's own line, for [WheelMantra.OWN]. */
    var ownLine: String
        get() = prefs.getString(KEY_OWN, null).orEmpty()
        set(value) = prefs.edit().putString(KEY_OWN, BellSettings.cleanMessage(value)).apply()

    /** Whether a line of the user's own turns counter-clockwise; off by default, never for an offered mantra. */
    var ownReversed: Boolean
        get() = prefs.getBoolean(KEY_OWN_REVERSED, false)
        set(value) = prefs.edit().putBoolean(KEY_OWN_REVERSED, value).apply()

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

    /** What the wheel shows now; an own line left empty shows the first mantra. */
    val look: WheelLook
        get() {
            val text = mantra.text ?: ownLine.ifEmpty { WheelMantra.MANI.text.orEmpty() }
            val pair = colours
            return WheelLook(text, form, pair.script, pair.ground, mantra == WheelMantra.OWN && ownLine.isNotEmpty() && ownReversed)
        }

    private inline fun <reified T : Enum<T>> enumOf(key: String, default: T): T =
        prefs.getString(key, null)?.let { name -> enumValues<T>().firstOrNull { it.name == name } } ?: default

    companion object {
        private const val KEY_MANTRA = "wheel_mantra"
        private const val KEY_OWN = "wheel_own"
        private const val KEY_OWN_REVERSED = "wheel_own_reversed"
        private const val KEY_FORM = "wheel_form"
        private const val KEY_COLOURS = "wheel_colours"

        /** The script and ground stored apart before they were chosen as a pair. */
        private const val KEY_SCRIPT = "wheel_script"
        private const val KEY_GROUND = "wheel_ground"
        private const val KEY_KEEP_ON = "wheel_keep_on"

        /** Whether a preference key is one of the wheel's, for the wallpaper to draw it anew. */
        fun isWheelKey(key: String?): Boolean = key?.startsWith("wheel_") == true
    }
}
