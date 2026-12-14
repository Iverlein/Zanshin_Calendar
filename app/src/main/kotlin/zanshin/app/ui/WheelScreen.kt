/* This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/. */

package zanshin.app.ui

import android.app.Activity
import android.app.WallpaperManager
import android.content.ActivityNotFoundException
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.view.WindowManager
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.util.VelocityTracker
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.LocalViewConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import io.github.iverlein.zanshin.R
import zanshin.app.wheel.WheelFinger
import zanshin.app.wheel.WheelColourGroup
import zanshin.app.wheel.WheelColours
import zanshin.app.wheel.WheelForm
import zanshin.app.wheel.WheelLook
import zanshin.app.wheel.WheelMantra
import zanshin.app.wheel.WheelMotion
import zanshin.app.wheel.WheelPainter
import zanshin.app.wheel.WheelSettings
import zanshin.app.wheel.WheelWallpaper

private val MANTRA_NAMES = listOf(
    WheelMantra.MANI to R.string.wheel_mantra_mani,
    WheelMantra.VAJRA_GURU to R.string.wheel_mantra_vajra_guru,
    WheelMantra.TARA to R.string.wheel_mantra_tara,
    WheelMantra.MANJUSHRI to R.string.wheel_mantra_manjushri,
    WheelMantra.VAJRAPANI to R.string.wheel_mantra_vajrapani,
    WheelMantra.MEDICINE to R.string.wheel_mantra_medicine,
    WheelMantra.SHAKYAMUNI to R.string.wheel_mantra_shakyamuni,
    WheelMantra.OWN to R.string.wheel_mantra_own,
)
private val COLOUR_NAMES = mapOf(
    WheelColours.GOLD_ON_BLACK to R.string.wheel_colours_gold_on_black,
    WheelColours.GOLD_ON_MAROON to R.string.wheel_colours_gold_on_maroon,
    WheelColours.WHITE_ON_MAROON to R.string.wheel_colours_white_on_maroon,
    WheelColours.WHITE_ON_INDIGO to R.string.wheel_colours_white_on_indigo,
    WheelColours.TURQUOISE_ON_INDIGO to R.string.wheel_colours_turquoise_on_indigo,
    WheelColours.GREEN_ON_FOREST to R.string.wheel_colours_green_on_forest,
    WheelColours.RED_ON_INK to R.string.wheel_colours_red_on_ink,
    WheelColours.GOLD_ON_UMBER to R.string.wheel_colours_gold_on_umber,
    WheelColours.MAROON_ON_PAPER to R.string.wheel_colours_maroon_on_paper,
    WheelColours.RED_ON_PAPER to R.string.wheel_colours_red_on_paper,
    WheelColours.INDIGO_ON_WHITE to R.string.wheel_colours_indigo_on_white,
    WheelColours.INK_ON_SAFFRON to R.string.wheel_colours_ink_on_saffron,
    WheelColours.WOOD to R.string.wheel_colours_wood,
    WheelColours.FIRE to R.string.wheel_colours_fire,
    WheelColours.EARTH to R.string.wheel_colours_earth,
    WheelColours.IRON to R.string.wheel_colours_iron,
    WheelColours.WATER to R.string.wheel_colours_water,
)

/** The syllable each swatch shows in its script's colour. */
private const val OM = "\u0F68\u0F7C\u0F7E"

/** The five elements' own names, under their swatches. */
private val ELEMENT_NAMES = mapOf(
    WheelColours.WOOD to R.string.wheel_element_wood,
    WheelColours.FIRE to R.string.wheel_element_fire,
    WheelColours.EARTH to R.string.wheel_element_earth,
    WheelColours.IRON to R.string.wheel_element_iron,
    WheelColours.WATER to R.string.wheel_element_water,
)

private val GROUP_NAMES = listOf(
    WheelColourGroup.DARK to R.string.wheel_colours_dark,
    WheelColourGroup.LIGHT to R.string.wheel_colours_light,
    WheelColourGroup.ELEMENTS to R.string.wheel_colours_elements,
)

/**
 * The prayer wheel (SPEC §10.12), a screen of its own from the menu's Practice group: the wheel, turning, with the
 * mantra, its form and colours under it, or beside it where the screen is wider than tall, the way to the wheel alone
 * and the way to the wallpaper. The turning carries over between the wheel here and the wheel alone.
 */
@Composable
fun WheelScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val settings = remember { WheelSettings(context) }
    var look by remember { mutableStateOf(settings.look) }
    val motion = remember { WheelMotion() }
    var alone by rememberSaveable { mutableStateOf(false) }
    if (alone) {
        WheelAlone(look, motion, settings.keepScreenOn) { alone = false }
        return
    }
    Column(
        Modifier
            .fillMaxSize()
            .background(Palette.ink)
            .windowInsetsPadding(WindowInsets.safeDrawing),
    ) {
        Row(Modifier.fillMaxWidth().heightIn(min = 64.dp).padding(start = 6.dp, top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) { Icon(Icons.ChevronLeft, contentDescription = stringResource(R.string.back), tint = Palette.text) }
            Text(stringResource(R.string.wheel_title), style = body.copy(fontSize = 18.sp, fontWeight = FontWeight.SemiBold))
        }
        BoxWithConstraints(Modifier.fillMaxSize()) {
            if (maxWidth > maxHeight) {
                Row(Modifier.fillMaxSize()) {
                    TurningWheel(look, motion, Modifier.weight(1f).fillMaxHeight())
                    Options(settings, { look = settings.look }, { alone = true }, Modifier.weight(1f).fillMaxHeight())
                }
            } else {
                Column(Modifier.fillMaxSize()) {
                    TurningWheel(look, motion, Modifier.fillMaxWidth().weight(1f))
                    Options(settings, { look = settings.look }, { alone = true }, Modifier.fillMaxWidth().weight(1f))
                }
            }
        }
    }
}

/**
 * Nothing on the screen but the wheel: no frame, no bars, no words, every touch going to the wheel, so that only the
 * system's back leaves it. With [keepOn] the screen stays lit for as long as it lasts.
 */
@Composable
private fun WheelAlone(look: WheelLook, motion: WheelMotion, keepOn: Boolean, onLeave: () -> Unit) {
    BackHandler(onBack = onLeave)
    val view = LocalView.current
    DisposableEffect(view) {
        val window = (view.context as Activity).window
        val bars = WindowCompat.getInsetsController(window, view)
        bars.systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        bars.hide(WindowInsetsCompat.Type.systemBars())
        // The window's flag, not view.keepScreenOn: that one stays set if the app was left and come back to meanwhile.
        if (keepOn) window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        onDispose {
            window.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
            bars.show(WindowInsetsCompat.Type.systemBars())
        }
    }
    TurningWheel(look, motion, Modifier.fillMaxSize())
}

/** The wheel on its ground, turning while the screen is seen; a finger acts on it as [WheelFinger] tells. */
@Composable
private fun TurningWheel(look: WheelLook, motion: WheelMotion, modifier: Modifier) {
    val context = LocalContext.current
    val painter = remember { WheelPainter(context) }
    val slop = LocalViewConfiguration.current.touchSlop
    val finger = remember(motion) { WheelFinger(motion, slop) }
    var frame by remember { mutableLongStateOf(0L) }
    DisposableEffect(painter) { onDispose { painter.release() } }
    LaunchedEffect(motion) {
        var last = 0L
        while (true) {
            withFrameNanos { now ->
                if (last != 0L) {
                    val seconds = (now - last) / 1e9
                    finger.step(seconds)
                    motion.step(seconds)
                }
                last = now
                frame = now
            }
        }
    }
    val description = stringResource(R.string.desc_wheel)
    Canvas(
        modifier
            .clipToBounds()
            .semantics { contentDescription = description }
            .pointerInput(painter) {
                awaitEachGesture {
                    val down = awaitFirstDown(requireUnconsumed = false)
                    finger.down(down.position.x, down.position.y)
                    val tracker = VelocityTracker()
                    tracker.addPosition(down.uptimeMillis, down.position)
                    try {
                        do {
                            val event = awaitPointerEvent()
                            val change = event.changes.firstOrNull { it.id == down.id } ?: break
                            tracker.addPosition(change.uptimeMillis, change.position)
                            val velocity = tracker.calculateVelocity()
                            finger.move(change.position.x, change.position.y, painter.rate(velocity.x, velocity.y))
                            change.consume()
                        } while (change.pressed)
                    } finally {
                        // Also when the screen goes with the finger still down: a wheel is never left held.
                        finger.up()
                    }
                }
            },
    ) {
        @Suppress("UNUSED_EXPRESSION") frame // read here, so that each frame draws anew
        drawIntoCanvas { painter.draw(it.nativeCanvas, size.width.toInt(), size.height.toInt(), motion.angle, look) }
    }
}

/** The way to the wheel alone, the mantra, the form, the two colours and the way to the wallpaper. */
@Composable
private fun Options(settings: WheelSettings, onChange: () -> Unit, onAlone: () -> Unit, modifier: Modifier) {
    val context = LocalContext.current
    var mantra by remember { mutableStateOf(settings.mantra) }
    var form by remember { mutableStateOf(settings.form) }
    var colours by remember { mutableStateOf(settings.colours) }
    var editingOwn by remember { mutableStateOf(false) }
    var keepOn by remember { mutableStateOf(settings.keepScreenOn) }
    var reversed by remember { mutableStateOf(settings.ownReversed) }
    Column(
        modifier.verticalScroll(rememberScrollState()).padding(top = 12.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Column(Modifier.padding(horizontal = 24.dp, vertical = 8.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Pill(stringResource(R.string.wheel_alone), Palette.saffron, onAlone)
            Text(stringResource(R.string.wheel_alone_note), style = body.copy(fontSize = 13.sp, lineHeight = 19.sp, color = Palette.faint))
        }
        Toggle(stringResource(R.string.wheel_keep_on), stringResource(R.string.wheel_keep_on_subtitle), keepOn) {
            keepOn = it
            settings.keepScreenOn = it
        }
        Separator()
        SectionLabel(stringResource(R.string.wheel_section_mantra))
        Box(Modifier.padding(horizontal = 24.dp, vertical = 8.dp)) {
            Choice(null, MANTRA_NAMES.map { (m, name) -> m to stringResource(name) }, mantra) {
                if (it == WheelMantra.OWN) {
                    editingOwn = true
                } else {
                    mantra = it
                    settings.mantra = it
                    onChange()
                }
            }
        }
        // Only a line of one's own may turn the other way; the owner's caution stands beside the switch (SPEC §10.12).
        if (mantra == WheelMantra.OWN) {
            Toggle(stringResource(R.string.wheel_reversed), stringResource(R.string.wheel_reversed_note), reversed) {
                reversed = it
                settings.ownReversed = it
                onChange()
            }
        }
        Separator()
        SectionLabel(stringResource(R.string.wheel_section_look))
        Column(Modifier.padding(horizontal = 24.dp, vertical = 8.dp), verticalArrangement = Arrangement.spacedBy(18.dp)) {
            Choice(
                stringResource(R.string.wheel_form),
                listOf(WheelForm.DRUM to stringResource(R.string.wheel_form_drum), WheelForm.RING to stringResource(R.string.wheel_form_ring)),
                form,
            ) {
                form = it
                settings.form = it
                onChange()
            }
            Swatches(colours) {
                colours = it
                settings.colours = it
                onChange()
            }
        }
        if (context.packageManager.hasSystemFeature(PackageManager.FEATURE_LIVE_WALLPAPER)) {
            Separator()
            Column(Modifier.padding(horizontal = 24.dp, vertical = 8.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Pill(stringResource(R.string.wheel_set_wallpaper), Palette.saffron) { openWallpaperPicker(context) }
                Text(stringResource(R.string.wheel_wallpaper_note), style = body.copy(fontSize = 13.sp, lineHeight = 19.sp, color = Palette.faint))
            }
        }
    }
    if (editingOwn) {
        MessageDialog(
            settings.ownLine,
            hint = stringResource(R.string.wheel_own_hint),
            default = "",
            title = stringResource(R.string.wheel_own_title),
            onSave = {
                settings.ownLine = it
                if (settings.ownLine.isNotEmpty()) {
                    mantra = WheelMantra.OWN
                    settings.mantra = WheelMantra.OWN
                } else if (mantra == WheelMantra.OWN) {
                    mantra = WheelMantra.MANI
                    settings.mantra = WheelMantra.MANI
                }
                onChange()
                editingOwn = false
            },
            onDismiss = { editingOwn = false },
        )
    }
}

/**
 * The colours under one heading, a row of pairs per group under its small title: each a circle of the ground with ཨོཾ
 * in the script's colour, the chosen one ringed; the elements named under theirs.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun Swatches(selected: WheelColours, onSelect: (WheelColours) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(stringResource(R.string.wheel_colours), style = body.copy(fontSize = 14.sp, color = Palette.muted))
        for ((group, title) in GROUP_NAMES) {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(stringResource(title), style = body.copy(fontSize = 12.sp, color = Palette.faint))
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    for (option in WheelColours.entries.filter { it.group == group }) {
                        Swatch(option, option == selected, ELEMENT_NAMES[option]?.let { stringResource(it) }) { onSelect(option) }
                    }
                }
            }
        }
    }
}

/** One pair: a circle of its ground with ཨོཾ in its script, a radio named in full, and [label] under it if any. */
@Composable
private fun Swatch(option: WheelColours, on: Boolean, label: String?, onSelect: () -> Unit) {
    val description = stringResource(COLOUR_NAMES.getValue(option))
    Column(
        Modifier
            .widthIn(min = 48.dp)
            .clickable(role = Role.RadioButton, onClick = onSelect)
            .semantics(mergeDescendants = true) {
                contentDescription = description
                this.selected = on
            },
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(Modifier.size(48.dp), contentAlignment = Alignment.Center) {
            Box(
                Modifier
                    .size(44.dp)
                    .border(2.dp, if (on) Palette.saffron else Color.Transparent, CircleShape)
                    .padding(4.dp)
                    .background(Color(option.ground), CircleShape)
                    .border(1.dp, Palette.lineStrong, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                // A picture of the pair, as large at every font scale.
                val size = with(LocalDensity.current) { 16.dp.toSp() }
                Text(OM, style = TextStyle(fontFamily = TibetanSerif, fontSize = size, color = Color(option.script)), modifier = Modifier.offset(y = 3.dp).clearAndSetSemantics {})
            }
        }
        if (label != null) {
            Text(label, style = body.copy(fontSize = 12.sp, color = Palette.muted), modifier = Modifier.clearAndSetSemantics {})
        }
    }
}

/** Android's own page for this wallpaper; where a phone has none, its list of live wallpapers. */
private fun openWallpaperPicker(context: Context) {
    val own = Intent(WallpaperManager.ACTION_CHANGE_LIVE_WALLPAPER)
        .putExtra(WallpaperManager.EXTRA_LIVE_WALLPAPER_COMPONENT, ComponentName(context, WheelWallpaper::class.java))
    try {
        context.startActivity(own)
    } catch (_: ActivityNotFoundException) {
        runCatching { context.startActivity(Intent(WallpaperManager.ACTION_LIVE_WALLPAPER_CHOOSER)) }
    }
}
