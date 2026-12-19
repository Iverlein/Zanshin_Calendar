/* This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/. */

package zanshin.app.ui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.unit.dp

/** The stroke icons of the design, 24×24, drawn from SVG path data; tinted by the Icon that shows them. */
object Icons {
    val Menu = stroke("M4 7h16M4 12h16M4 17h16")
    val ChevronDown = stroke("M6 9l6 6 6-6", 2f)
    val ChevronLeft = stroke("M15 5l-7 7 7 7", 2f)
    val ChevronRight = stroke("M9 5l7 7-7 7", 2f)
    val Close = stroke("M6 6l12 12M18 6 6 18")
    val Check = stroke("M5 12l5 5 9-10", 2.2f)
    val Info = stroke("M12 3a9 9 0 1 0 0 18a9 9 0 1 0 0-18M12 11v6M12 7.5v.5")
    /** A push pin, for the works pinned to the Works section (ROADMAP U19); [Pin] is a place's. */
    val Pushpin = stroke("M9 3.5h6M10 3.5l-.8 6.5L6 13.5h12l-3.2-3.5-.8-6.5M12 13.5V21", 1.7f)
    val Pin = stroke("M12 21s-7-6.2-7-11.5a7 7 0 0 1 14 0C19 14.8 12 21 12 21zM12 7a2.5 2.5 0 1 0 0 5a2.5 2.5 0 1 0 0-5")
    val Crosshair = stroke("M12 5a7 7 0 1 0 0 14a7 7 0 1 0 0-14M12 10a2 2 0 1 0 0 4a2 2 0 1 0 0-4M12 2v3M12 19v3M2 12h3M19 12h3")
    val Search = stroke("M11 5a6 6 0 1 0 0 12a6 6 0 1 0 0-12M20 20l-4.5-4.5", 2f)
    val Sunrise = stroke("M3 19h18M7 19a5 5 0 0 1 10 0M12 4v6M9.5 6.5 12 4l2.5 2.5", 1.7f)
    val Sunset = stroke("M3 19h18M7 19a5 5 0 0 1 10 0M12 10V4M9.5 7.5 12 10l2.5-2.5", 1.7f)
    val Sun = stroke(
        "M12 8a4 4 0 1 0 0 8a4 4 0 1 0 0-8M12 2.5v2M12 19.5v2M2.5 12h2M19.5 12h2" +
            "M5.3 5.3l1.4 1.4M17.3 17.3l1.4 1.4M5.3 18.7l1.4-1.4M17.3 6.7l1.4-1.4",
        1.7f,
    )

    val Contrast = stroke("M12 3a9 9 0 1 0 0 18a9 9 0 1 0 0-18M12 3v18M12 7.5h4.6M12 12h6M12 16.5h4.6", 1.6f)
    val Globe = stroke("M12 3a9 9 0 1 0 0 18a9 9 0 1 0 0-18M3.5 9h17M3.5 15h17M12 3c-2.4 2.6-3.6 5.6-3.6 9s1.2 6.4 3.6 9M12 3c2.4 2.6 3.6 5.6 3.6 9s-1.2 6.4-3.6 9", 1.6f)

    /** A clock face, for the hours of the day. */
    val Clock = stroke("M12 3a9 9 0 1 0 0 18a9 9 0 1 0 0-18M12 7v5l3.5 2", 1.7f)

    /** A bell with its clapper, for the morning notice. */
    val Bell = stroke("M6 16.5V11a6 6 0 0 1 12 0v5.5l1.5 1.5h-15zM10 20.5a2 2 0 0 0 4 0M12 3v2", 1.7f)

    /** A singing bowl and its striker, for the meditation timer. */
    val Bowl = stroke("M3 9.5h18M3 9.5c0 4.7 4 8.5 9 8.5s9-3.8 9-8.5M8.5 20.5h7M15.5 3.5l3 4", 1.7f)

    /** A prayer wheel on its handle, with the weight on its chain, for the prayer wheel. */
    val PrayerWheel = stroke("M8 6.5h8v8H8zM12 3.5v3M12 14.5v7M16 8.5l3.5 2.5M19.5 11v.5", 1.7f)

    /** A heart with the beat of a pulse, for the Health screen. */
    /** The earth lords' row (ROADMAP T2.26): a compass. */
    val Compass = stroke("M12 3a9 9 0 1 0 0 18a9 9 0 1 0 0-18zM14.8 9.2l-1.6 4-4 1.6 1.6-4z", 1.7f)
    val Pulse = stroke("M12 20s-7.5-4.6-7.5-10.3A4.2 4.2 0 0 1 12 7.2a4.2 4.2 0 0 1 7.5 2.5C19.5 15.4 12 20 12 20zM7.5 12h2.2l1.2-2.2 2 4.2 1.2-2h2.4", 1.7f)

    /** The 3×3 board of the nine stars. */
    val Board = stroke("M4 4h16v16H4zM9.33 4v16M14.67 4v16M4 9.33h16M4 14.67h16", 1.6f)

    /** A white pebble and a black one as the reckonings' charts draw them, a nought and a cross, for the Reckonings. */
    val Pebbles = stroke("M8.5 8.5a3.5 3.5 0 1 0 0 7a3.5 3.5 0 1 0 0-7M14.5 9l6 6M20.5 9l-6 6", 1.7f)

    /** A crescent moon, for a dream (ROADMAP U30). */
    val Moon = stroke("M19.5 14.5A8 8 0 1 1 9.5 4.5a6.3 6.3 0 0 0 10 10z", 1.7f)

    /** A butter lamp with its flame, for a death (ROADMAP U30). */
    val Lamp = stroke("M12 3.5c1.5 1.9 1.9 3.2 1.9 4.1a1.9 1.9 0 0 1-3.8 0c0-.9.4-2.2 1.9-4.1zM5 11.5h14c0 2.9-3.1 4.8-7 4.8s-7-1.9-7-4.8zM12 16.3v3.2M8.5 20.5h7", 1.7f)

    /** A question mark in a circle, for a question or a sign (ROADMAP U30). */
    val Question = stroke("M12 3a9 9 0 1 0 0 18a9 9 0 1 0 0-18M9.6 9.5a2.4 2.4 0 1 1 3.4 2.2c-.7.3-1 .8-1 1.5v.5M12 16.7v.3", 1.7f)

    /** A head and shoulders, for the saved people. */
    val Person = stroke("M12 4a4 4 0 1 0 0 8a4 4 0 1 0 0-8M4.5 20c.6-3.6 3.6-6 7.5-6s6.9 2.4 7.5 6", 1.7f)
    val Pencil = stroke("M4 20h4L19 9l-4-4L4 16v4zM13 7l4 4", 1.7f)
    val Plus = stroke("M12 5v14M5 12h14", 2f)

    private fun stroke(path: String, width: Float = 1.8f): ImageVector =
        ImageVector.Builder(defaultWidth = 24.dp, defaultHeight = 24.dp, viewportWidth = 24f, viewportHeight = 24f)
            .addPath(
                pathData = PathParser().parsePathString(path).toNodes(),
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = width,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            )
            .build()
}
