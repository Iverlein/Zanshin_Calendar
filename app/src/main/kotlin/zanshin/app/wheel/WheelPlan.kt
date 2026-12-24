/* This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/. */

package zanshin.app.wheel

import zanshin.app.bell.BellSettings
import zanshin.core.tibetan.SpecialDay
import zanshin.core.tibetan.TibetanDay
import zanshin.core.tibetan.TibetanFestival
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.exp
import kotlin.math.floor
import kotlin.math.hypot
import kotlin.math.max
import kotlin.math.min

/** How the wheel stands (SPEC §10.12): a drum seen from the side, or a ring seen from above. */
enum class WheelForm { DRUM, RING }

/** The groups the wheel's colours are offered in (SPEC §10.12). */
enum class WheelColourGroup { DARK, LIGHT, ELEMENTS, DAYS }

/**
 * The wheel's colours, chosen as one pair of script and ground (SPEC §10.12), each standing 4.5:1 or better. The dark
 * pairs keep the colours of the script and ground once chosen apart; the five elements are the colours the Tibetan page
 * gives them (Berzin 4), in their generating order; the days' pairs are those the practice days turn by default
 * ([WheelDay]), after the frames painted for the same days (§10.3), and can be chosen on any day.
 */
enum class WheelColours(val group: WheelColourGroup, val script: Int, val ground: Int) {
    GOLD_ON_BLACK(WheelColourGroup.DARK, 0xFFE3A94F.toInt(), 0xFF000000.toInt()),
    GOLD_ON_MAROON(WheelColourGroup.DARK, 0xFFE3A94F.toInt(), 0xFF3A1117.toInt()),
    WHITE_ON_MAROON(WheelColourGroup.DARK, 0xFFF2EEE4.toInt(), 0xFF3A1117.toInt()),
    WHITE_ON_INDIGO(WheelColourGroup.DARK, 0xFFF2EEE4.toInt(), 0xFF101B3A.toInt()),
    TURQUOISE_ON_INDIGO(WheelColourGroup.DARK, 0xFF5FC9BC.toInt(), 0xFF101B3A.toInt()),
    GREEN_ON_FOREST(WheelColourGroup.DARK, 0xFF9CCB98.toInt(), 0xFF0F2A1E.toInt()),
    RED_ON_INK(WheelColourGroup.DARK, 0xFFEC8468.toInt(), 0xFF111311.toInt()),
    GOLD_ON_UMBER(WheelColourGroup.DARK, 0xFFE3A94F.toInt(), 0xFF2A1A0E.toInt()),
    MAROON_ON_PAPER(WheelColourGroup.LIGHT, 0xFF6B1A24.toInt(), 0xFFF3EBDD.toInt()),
    RED_ON_PAPER(WheelColourGroup.LIGHT, 0xFF8E2418.toInt(), 0xFFF3EBDD.toInt()),
    INDIGO_ON_WHITE(WheelColourGroup.LIGHT, 0xFF1E2C5E.toInt(), 0xFFFAF8F2.toInt()),
    INK_ON_SAFFRON(WheelColourGroup.LIGHT, 0xFF1A1410.toInt(), 0xFFE8A33D.toInt()),
    WOOD(WheelColourGroup.ELEMENTS, 0xFFF2EEE4.toInt(), 0xFF2E6B3A.toInt()),
    FIRE(WheelColourGroup.ELEMENTS, 0xFFF2EEE4.toInt(), 0xFFA3271F.toInt()),
    EARTH(WheelColourGroup.ELEMENTS, 0xFF5A1018.toInt(), 0xFFE7B93C.toInt()),
    IRON(WheelColourGroup.ELEMENTS, 0xFF1F3A7A.toInt(), 0xFFF4F1EA.toInt()),
    WATER(WheelColourGroup.ELEMENTS, 0xFFF2EEE4.toInt(), 0xFF1F4E9A.toInt()),
    AZURE_ON_LAPIS(WheelColourGroup.DAYS, 0xFF6FB7F0.toInt(), 0xFF0B1E4F.toInt()),
    GOLD_ON_RED(WheelColourGroup.DAYS, 0xFFF4CF7A.toInt(), 0xFF8E1B1B.toInt()),
    ROSE_ON_CRIMSON(WheelColourGroup.DAYS, 0xFFF6C9C0.toInt(), 0xFF5A0F2E.toInt()),
    FLAME_ON_BLACK(WheelColourGroup.DAYS, 0xFFF0803C.toInt(), 0xFF0A0605.toInt()),
    ;

    /** Whether dark text and icons read better over the ground than light ones: black stands more against it than white. */
    val darkText: Boolean get() = darkTextOn(ground)

    companion object {
        val DEFAULT = GOLD_ON_BLACK

        /** The script colours once offered apart, by their stored names. */
        val OLD_SCRIPTS = mapOf(
            "GOLD" to 0xFFE3A94F.toInt(),
            "WHITE" to 0xFFF2EEE4.toInt(),
            "RED" to 0xFFEC8468.toInt(),
            "GREEN" to 0xFF9CCB98.toInt(),
            "BLUE" to 0xFF8DB4E8.toInt(),
            "TURQUOISE" to 0xFF5FC9BC.toInt(),
        )

        /** The grounds once offered apart, by their stored names. */
        val OLD_GROUNDS = mapOf(
            "BLACK" to 0xFF000000.toInt(),
            "INK" to 0xFF111311.toInt(),
            "MAROON" to 0xFF3A1117.toInt(),
            "INDIGO" to 0xFF101B3A.toInt(),
            "FOREST" to 0xFF0F2A1E.toInt(),
            "UMBER" to 0xFF2A1A0E.toInt(),
        )

        /**
         * The pair a script and ground chosen apart become: the pair of both colours if there is one, else the first
         * dark pair on the same ground, else the default. A name not stored is the old default, gold or black.
         */
        fun carriedOver(script: String?, ground: String?): WheelColours {
            val s = OLD_SCRIPTS[script ?: "GOLD"]
            val g = OLD_GROUNDS[ground ?: "BLACK"]
            return entries.firstOrNull { it.script == s && it.ground == g }
                ?: entries.firstOrNull { it.group == WheelColourGroup.DARK && it.ground == g }
                ?: DEFAULT
        }

        fun darkTextOn(argb: Int): Boolean {
            val l = luminance(argb)
            return (l + 0.05) / 0.05 > 1.05 / (l + 0.05)
        }

        /** The relative luminance of an sRGB colour (WCAG). */
        fun luminance(argb: Int): Double {
            fun channel(shift: Int): Double {
                val c = (argb shr shift and 0xFF) / 255.0
                return if (c <= 0.03928) c / 12.92 else Math.pow((c + 0.055) / 1.055, 2.4)
            }
            return 0.2126 * channel(16) + 0.7152 * channel(8) + 0.0722 * channel(0)
        }

        /** The contrast of two colours (WCAG), from 1 to 21. */
        fun contrast(a: Int, b: Int): Double {
            val la = luminance(a)
            val lb = luminance(b)
            return (maxOf(la, lb) + 0.05) / (minOf(la, lb) + 0.05)
        }
    }
}

/**
 * The mantras offered (SPEC §10.12), each as printed in the work the claim wheel-mantras names for it, in script alone;
 * [OWN] is the user's own line. Their names are the interface's (`wheel_mantra_*`). [DAKINIS] is the five syllables the
 * owner set for the ḍākinīs' day, spelled as Mipham and the treasures of Rtsa gsum gling pa print them inside longer
 * mantras; [AMITABHA] Karma chags med's six syllables; [MACHIG] the thirteen syllables recited in his sādhana where
 * Machig Labdrön is the deity, which hold those five. [reversible] marks the lines that may turn counter-clockwise if the
 * user says so: the user's own, and Machig's, whose author has the garlands of her rites turn to the left.
 */
enum class WheelMantra(val text: String?, val reversible: Boolean = false) {
    MANI(BellSettings.MANTRA),
    VAJRA_GURU("ཨོཾ་ཨཱཿཧཱུྃ་བཛྲ་གུ་རུ་པདྨ་སིདྡྷི་ཧཱུྃ"),
    TARA("ཨོཾ་ཏཱ་རེ་ཏུཏྟཱ་རེ་ཏུ་རེ་སྭཱ་ཧཱ"),
    MANJUSHRI("ཨོཾ་ཨ་ར་པ་ཙ་ན་དྷཱིཿ"),
    VAJRAPANI("ཨོཾ་བཛྲ་པཱ་ཎི་ཧཱུྃ"),
    MEDICINE("ཏདྱ་ཐཱ། ཨོཾ་བྷཻ་ཥ་ཛྱེ་བྷཻ་ཥ་ཛྱེ། མ་ཧཱ་བྷཻ་ཥ་ཛྱེ། བྷཻ་ཥ་ཛྱེ་རཱ་ཛཱ་ཡ། ས་མུངྒ་ཏེ་སྭཱ་ཧཱ"),
    SHAKYAMUNI("ཏདྱ་ཐཱ། ཨོཾ་མུ་ནེ་མུ་ནེ་མ་ཧཱ་མུ་ན་ཡེ་སྭཱ་ཧཱ"),
    AMITABHA("ཨོཾ་ཨ་མི་དྷེ་ཝ་ཧྲཱིཿ"),
    DAKINIS("བཾ་ཧ་རི་ནི་ས"),
    MACHIG("ཨཱོཾ་ཨཱཿཧཱུྃ་བཾ་གུ་རུ་ཧ་རི་ནི་ས་སིདྡྷི་ཧཱུྃ", reversible = true),
    OWN(null, reversible = true),
}

/**
 * The figures whose days the wheel can follow (SPEC §10.12): each with the mantra and the pair its days turn unless
 * the user sets others, [mantra] none where the chosen mantra stays, as on the protectors' days, whose mantras are
 * not offered. The days are the practice days of the month (§5.8) and the festivals with one plain figure (§5.7).
 */
enum class WheelDay(val mantra: WheelMantra?, val colours: WheelColours) {
    MEDICINE(WheelMantra.MEDICINE, WheelColours.AZURE_ON_LAPIS),
    GURU(WheelMantra.VAJRA_GURU, WheelColours.GOLD_ON_MAROON),
    AMITABHA(WheelMantra.AMITABHA, WheelColours.GOLD_ON_RED),
    DAKINIS(WheelMantra.DAKINIS, WheelColours.ROSE_ON_CRIMSON),
    PROTECTORS(null, WheelColours.FLAME_ON_BLACK),
    SHAKYAMUNI(WheelMantra.SHAKYAMUNI, WheelColours.GOLD_ON_BLACK),
    ;

    companion object {
        /** The figure of a calendar day, if it has one. */
        fun of(day: TibetanDay): WheelDay? = of(day.holiday?.festival, day.specialDay)

        /**
         * A festival's figure stands before the practice day's, as its frame does on the page (§10.3); a festival
         * with no one figure, Losar, Zamling Chisang and the masters' days, leaves the practice day's.
         */
        fun of(festival: TibetanFestival?, practice: SpecialDay?): WheelDay? = festival?.let(::of) ?: practice?.let(::of)

        private fun of(festival: TibetanFestival): WheelDay? = when (festival) {
            TibetanFestival.CHOTRUL_DUCHEN, TibetanFestival.BIRTH, TibetanFestival.SAGA_DAWA_DUCHEN,
            TibetanFestival.CHOKHOR_DUCHEN, TibetanFestival.ENTRY_INTO_WOMB, TibetanFestival.LHABAB_DUCHEN,
            -> SHAKYAMUNI
            TibetanFestival.GURU_BIRTH -> GURU
            TibetanFestival.PROTECTORS -> PROTECTORS
            TibetanFestival.LOSAR, TibetanFestival.ZAMLING_CHISANG, TibetanFestival.MIPHAM, TibetanFestival.JIGME_LINGPA,
            TibetanFestival.DUDJOM, TibetanFestival.LONGCHENPA,
            -> null
        }

        private fun of(practice: SpecialDay): WheelDay = when (practice) {
            SpecialDay.EIGHTH -> MEDICINE
            SpecialDay.TENTH -> GURU
            SpecialDay.FULL_MOON -> AMITABHA
            SpecialDay.TWENTY_FIFTH -> DAKINIS
            SpecialDay.NINTH, SpecialDay.TWENTY_FOURTH, SpecialDay.TWENTY_NINTH -> PROTECTORS
            SpecialDay.NEW_MOON -> SHAKYAMUNI
        }
    }
}

/** Where a wheel is shown, each following the day or not by its own switch (SPEC §10.12). */
enum class WheelSurface { WALLPAPER, SCREEN }

/**
 * What the painter needs: the words, the form and the two colours, and whether the wheel turns [reversed],
 * counter-clockwise, which only a line of the user's own can (SPEC §10.12).
 */
data class WheelLook(val text: String, val form: WheelForm, val script: Int, val ground: Int, val reversed: Boolean = false) {
    /** The angle to draw for [angle] turned: the same motion, the other way round when [reversed]. */
    fun drawn(angle: Double): Double = if (reversed) -angle else angle
}

/**
 * The turning (SPEC §10.12): [angle] runs on at [speed], which eases back to the slow turn. Only a finger [held] on it
 * stops it, and letting go leaves it at the slow turn; it never runs backwards.
 */
class WheelMotion {
    var angle = 0.0
        private set
    var speed = REST
        private set
    var held = false
        private set

    /** Moves the wheel on by [seconds]; a long gap, the screen having been away, counts as one short step. */
    fun step(seconds: Double) {
        if (held) return
        val dt = seconds.coerceIn(0.0, MAX_STEP)
        speed = REST + (speed - REST) * exp(-dt / EASE)
        angle = (angle + speed * dt) % TURN
    }

    /** A finger moving at [rate] radians a second, either way: the wheel takes up that speed if it is turning slower. */
    fun touch(rate: Double) {
        speed = max(speed, min(abs(rate), MAX))
    }

    /** A touch that carries no speed of its own, a tap or the home button: added to the speed, so that taps add up. */
    fun nudge() {
        speed = min(speed + NUDGE, MAX)
    }

    /** Stops the wheel where it stands, until [letGo]. */
    fun hold() {
        held = true
        speed = 0.0
    }

    /** Lets a held wheel go, at the slow turn. */
    fun letGo() {
        if (held) {
            held = false
            speed = REST
        }
    }

    companion object {
        const val TURN = 2 * PI

        /** One turn in thirty seconds. */
        const val REST = TURN / 30

        /** Two turns a second, above which the script is only a blur. */
        const val MAX = TURN * 2

        /** The time constant of the ease back to the slow turn, seconds. */
        const val EASE = 5.0

        /** What one tap adds: a quarter turn a second, so that eight quick ones reach [MAX]. */
        const val NUDGE = TURN / 4
        private const val MAX_STEP = 0.1

        /** The turning a finger's velocity gives a wheel of [radius], in any direction. */
        fun fingerRate(velocityX: Float, velocityY: Float, radius: Float): Double =
            if (radius > 0) hypot(velocityX.toDouble(), velocityY.toDouble()) / radius else 0.0
    }
}

/**
 * One finger on the wheel, told apart by what it does (SPEC §10.12): lifted at once it is a tap, which [WheelMotion.nudge]s;
 * resting for [HOLD] seconds it holds the wheel until it lifts; moved past [slop] pixels it is a swipe, which brings the wheel
 * up to its speed, also out of a hold.
 */
class WheelFinger(private val motion: WheelMotion, private val slop: Float) {
    private var pressed = false
    private var swiping = false
    private var startX = 0f
    private var startY = 0f
    private var rested = 0.0

    fun down(x: Float, y: Float) {
        pressed = true
        swiping = false
        startX = x
        startY = y
        rested = 0.0
    }

    /** The finger at (x, y), moving at [rate] radians a second by [WheelPainter.rate]. */
    fun move(x: Float, y: Float, rate: Double) {
        if (!pressed) return
        if (!swiping) {
            if (hypot(x - startX, y - startY) < slop) return
            swiping = true
            motion.letGo()
            motion.nudge()
        }
        motion.touch(rate)
    }

    /** Called with each frame's [seconds], before [WheelMotion.step]. */
    fun step(seconds: Double) {
        if (!pressed || swiping || motion.held) return
        rested += seconds
        if (rested >= HOLD) motion.hold()
    }

    /** The finger lifted, or lost to the system; safe to call when none is down. */
    fun up() {
        if (!pressed) return
        pressed = false
        if (motion.held) motion.letGo() else if (!swiping) motion.nudge()
    }

    companion object {
        /** Longer than a tap, shorter than the system's long press. */
        const val HOLD = 0.3
    }
}

/**
 * The words as the wheel lays them out: cut after each tsheg, shad or space, so that a stack stays whole, and closed
 * by a tsheg or a space so that the end meets the beginning as the mantra comes round again.
 */
fun wheelClusters(text: String): List<String> {
    val line = text.trim()
    if (line.isEmpty()) return emptyList()
    val out = mutableListOf<String>()
    val cluster = StringBuilder()
    for (c in line) {
        cluster.append(c)
        if (c in BREAKS) {
            if (cluster.isNotBlank()) out += cluster.toString()
            cluster.clear()
        }
    }
    if (cluster.isNotEmpty()) out += cluster.toString() + if (cluster.last() in 'ༀ'..'࿿') TSHEG else ' '
    return out
}

private const val TSHEG = '་'
private const val BREAKS = "་།༎ "

/** The size of the script and how many times the mantra goes round. */
data class WheelFit(val repeats: Int, val em: Float, val radius: Float)

/**
 * The fit in a [width] by [height] canvas, for a mantra [advance] ems long and [tall] ems high, its widest piece [widest]
 * ems. A drum's mantra closes on its circumference, going round more times where one round would stand taller than the
 * canvas; a ring's goes round as often as keeps its script clear of the centre and each straight piece on the curve, the
 * corners of the widest within the canvas, and [WheelFit.radius] is the middle of the script.
 */
fun wheelFit(form: WheelForm, width: Float, height: Float, advance: Float, tall: Float, widest: Float): WheelFit = when (form) {
    WheelForm.DRUM -> {
        val radius = width / 2 * 0.94f
        val least = ceil(TURN_F * radius * tall / (advance * height * 0.8f)).toInt()
        val repeats = max(1, least)
        WheelFit(repeats, TURN_F * radius / (repeats * advance), radius)
    }
    WheelForm.RING -> {
        val outer = min(width, height) / 2 * 0.94f
        val repeats = max(1, ceil(max(RING_CLEARANCE * tall, widest) * TURN_F / advance).toInt())
        val round = repeats * advance / TURN_F
        val em = outer / hypot(round + tall / 2, widest / 2)
        WheelFit(repeats, em, round * em)
    }
}

private const val TURN_F = (2 * PI).toFloat()

/** A ring's middle stands at least this many times the script's height from the centre. */
private const val RING_CLEARANCE = 1.1f

/** A size in whole pixels, at least one. */
internal fun wholePixels(value: Float): Int = max(1, floor(value).toInt())
