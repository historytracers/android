// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import com.historytracers.app.ui.components.BackArrowIcon
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.graphics.Paint
import android.graphics.Path
import android.graphics.Matrix
import android.graphics.RectF
import android.media.AudioAttributes
import android.media.SoundPool
import android.widget.Toast
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.platform.LocalUriHandler
import com.historytracers.app.R
import com.historytracers.app.data.UserPreferences
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.LocalUiStrings
import com.historytracers.app.ui.components.AutoSizeTitleText
import com.historytracers.app.ui.components.ScreenAudioButton
import com.historytracers.app.ui.features.bodyExerciseStringsForLanguage
import com.historytracers.app.ui.features.clapScreenStringsForLanguage
import com.historytracers.app.ui.theme.parseHexColor
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.nativeCanvas
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import com.historytracers.app.ui.components.safeOpenUri

private const val CLAP_SMARTPHONE_FILE = "b157654b-280f-41d1-92eb-27bd71575cc0"
private const val CLAP_CONTENT_ID = "d26e70c5-7501-4fbd-8981-d09c4a14ed3c"

private fun buildAndroidPath(): Path {
    return Path().apply {
        moveTo(-268.1f, 338f)
        rLineTo(21.7f, -21.7f)
        rCubicTo(2.3f, -2.3f, 3.5f, -5.3f, 3.5f, -8.5f)
        rLineTo(0f, -55.7f)
        rCubicTo(0f, -5.6f, 2.2f, -10.9f, 6.2f, -14.9f)
        rLineTo(32.4f, -32.4f)
        rCubicTo(2.1f, -2.1f, 5.8f, -1.8f, 7.4f, 0.8f)
        rCubicTo(2.8f, 4.4f, 5f, 11.4f, -1.4f, 18.9f)
        rCubicTo(-5.1f, 5.9f, -10.3f, 10.9f, -13.7f, 14.1f)
        rCubicTo(-2.2f, 2f, -2.2f, 5.4f, -0.1f, 7.5f)
        rCubicTo(2f, 2f, 5.3f, 2f, 7.3f, 0f)
        rLineTo(87.6f, -87.6f)
        rCubicTo(4.6f, -4.6f, 12.2f, -4.6f, 16.8f, 0f)
        rCubicTo(4.6f, 4.6f, 4.6f, 12.2f, 0f, 16.8f)
        rLineTo(-66.2f, 66.2f)
        rCubicTo(-2.4f, 2.4f, -2.4f, 6.4f, 0f, 8.8f)
        rCubicTo(2.4f, 2.4f, 6.4f, 2.4f, 8.8f, 0f)
        rLineTo(74.5f, -75.3f)
        rCubicTo(4.6f, -4.7f, 12.2f, -4.7f, 16.9f, 0f)
        rLineTo(1.8f, 1.8f)
        rCubicTo(4.6f, 4.6f, 4.6f, 12.1f, 0.1f, 16.8f)
        rLineTo(-70.4f, 71.3f)
        rCubicTo(-2.2f, 2.3f, -2.2f, 5.9f, 0f, 8.2f)
        rCubicTo(2.3f, 2.3f, 5.9f, 2.3f, 8.2f, 0f)
        rLineTo(61.2f, -61.2f)
        rCubicTo(4.6f, -4.6f, 12.2f, -4.6f, 16.8f, 0f)
        rLineTo(0.2f, 0.2f)
        rCubicTo(4.6f, 4.6f, 4.6f, 12.2f, 0f, 16.8f)
        rLineTo(-67.1f, 67.1f)
        rCubicTo(-1.7f, 1.7f, -1.7f, 4.6f, 0f, 6.3f)
        rCubicTo(1.7f, 1.7f, 4.6f, 1.7f, 6.3f, 0f)
        rLineTo(50.7f, -50.7f)
        rCubicTo(3.9f, -3.9f, 10.1f, -3.9f, 13.9f, 0f)
        rCubicTo(3.9f, 3.9f, 3.9f, 10.1f, 0f, 13.9f)
        rLineTo(-98.2f, 98.2f)
        close()
    }
}

@Composable
fun ClapScreen(
    skinColor: String = "#A5672C",
    onNavigateBack: () -> Unit = {},
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {}
) {
    val s = LocalUiStrings.current
    val bs = bodyExerciseStringsForLanguage(LocalAppLanguage.current)
    val xs = clapScreenStringsForLanguage(LocalAppLanguage.current)
    val handColor = remember(skinColor) { parseHexColor(skinColor) }

    val handPath = remember { buildAndroidPath() }
    val handBounds = remember(handPath) { RectF().also { handPath.computeBounds(it, true) } }

    var clapCount by remember { mutableIntStateOf(5) }
    var sliderPos by remember { mutableFloatStateOf(1200f) }
    fun cycleTime() = 2400f - sliderPos
    var isPlaying by remember { mutableStateOf(false) }
    var completed by remember { mutableIntStateOf(0) }
    var target by remember { mutableIntStateOf(0) }
    var showCompletionMessage by remember { mutableStateOf(false) }
    var showSourcesMenu by remember { mutableStateOf(false) }
    var showMainTextSubmenu by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val localDensity = LocalDensity.current
    var sourcesHeight by remember { mutableStateOf(56.dp) }

    val animationProgress = remember { Animatable(0f) }

    val context = LocalContext.current
    val preferences = remember { UserPreferences(context) }
    val soundPool = remember {
        SoundPool.Builder()
            .setMaxStreams(1)
            .setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_GAME)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                    .build()
            )
            .build()
    }
    val clapSoundId = remember { soundPool.load(context, R.raw.clap, 1) }
    DisposableEffect(Unit) {
        onDispose { soundPool.release() }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            Surface(
                tonalElevation = 3.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 4.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { onNavigateBack() }) {
                        BackArrowIcon()
                    }
                    AutoSizeTitleText(
                        text = bs.exercisingHands,
                        modifier = Modifier.padding(start = 8.dp).weight(1f)
                    )
                    ScreenAudioButton(
                        lessonId = CLAP_SMARTPHONE_FILE,
                        contentId = CLAP_CONTENT_ID
                    )
                }
            }

            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            // Very short windows (landscape, split screen): the whole page scrolls instead of
            // squeezing the controls. Otherwise only the instructions scroll, so the hands, the
            // controls and the play button always stay visible.
            val shortWindow = maxHeight < 340.dp
            val handsMaxHeight = (maxHeight * 0.16f).coerceIn(56.dp, 160.dp)
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .then(if (shortWindow) Modifier.verticalScroll(rememberScrollState()) else Modifier)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(if (maxHeight < 560.dp) 6.dp else 12.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .then(
                            if (shortWindow) Modifier
                            else Modifier.weight(1f, fill = false).verticalScroll(rememberScrollState())
                        ),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                Text(
                    text = bs.clapReinforce,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )

                Text(
                    text = bs.clapInstructions,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )

                Text(
                    text = bs.clapSkinColorHint,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )
                }

                Canvas(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = handsMaxHeight)
                            .aspectRatio(3f, matchHeightConstraintsFirst = true)
                    ) {
                        // Fit both hands (apart, before the clap) inside the canvas on any screen.
                        val bw = handBounds.width()
                        val bh = handBounds.height()
                        val s = minOf(size.height * 0.95f / bh, size.width / (bw * 2.3f))
                        val cx = size.width * 0.5f - handBounds.centerX() * s
                        val cy = size.height * 0.5f - handBounds.centerY() * s

                        val restOff = bw * 0.65f * s
                        val prog = animationProgress.value

                        val leftOff = -restOff + restOff * prog
                        val rightOff = restOff - restOff * prog

                        val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                            color = handColor.hashCode()
                            style = Paint.Style.FILL
                            strokeJoin = Paint.Join.ROUND
                        }

                        val leftMatrix = Matrix()
                        leftMatrix.setTranslate(cx + leftOff, cy)
                        leftMatrix.preScale(s, s)
                        val left = Path()
                        left.addPath(handPath, leftMatrix)
                        drawContext.canvas.nativeCanvas.drawPath(left, paint)

                        val rightMatrix = Matrix()
                        rightMatrix.setTranslate(cx + rightOff, cy)
                        rightMatrix.preScale(s, s)
                        val right = Path()
                        right.addPath(handPath, rightMatrix)
                        drawContext.canvas.nativeCanvas.drawPath(right, paint)
                    }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(xs.numberOfClaps, style = MaterialTheme.typography.bodyLarge)

                    FilledIconButton(
                        onClick = { if (!isPlaying && clapCount > 1) clapCount-- },
                        modifier = Modifier.size(40.dp),
                        enabled = !isPlaying && clapCount > 1
                    ) {
                        Text("-", style = MaterialTheme.typography.titleMedium)
                    }

                    Text(
                        text = clapCount.toString(),
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.width(48.dp),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )

                    FilledIconButton(
                        onClick = { if (!isPlaying && clapCount < 9) clapCount++ },
                        modifier = Modifier.size(40.dp),
                        enabled = !isPlaying && clapCount < 9
                    ) {
                        Text("+", style = MaterialTheme.typography.titleMedium)
                    }
                }

                Row(
                    modifier = Modifier.widthIn(max = 360.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(bs.speedSlow, style = MaterialTheme.typography.bodySmall)
                    Slider(
                        value = sliderPos,
                        onValueChange = { if (!isPlaying) sliderPos = it },
                        valueRange = 400f..2000f,
                        modifier = Modifier.weight(1f),
                        enabled = !isPlaying
                    )
                    Text(bs.speedFast, style = MaterialTheme.typography.bodySmall)
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    FilledIconButton(
                        onClick = {
                            if (isPlaying) return@FilledIconButton
                            if (clapCount < 1) {
                                completed = 0
                                target = 0
                                return@FilledIconButton
                            }
                            isPlaying = true
                            completed = 0
                            target = clapCount
                            showCompletionMessage = false
                            scope.launch { preferences.recordLessonCompletion() }
                            scope.launch {
                                val animDuration = (cycleTime() * 0.75f).toInt()
                                val pauseDuration = (cycleTime() * 0.25f).toInt()
                                for (i in 0 until clapCount) {
                                    animationProgress.snapTo(0f)
                                    animationProgress.animateTo(
                                        targetValue = 1f,
                                        animationSpec = tween(durationMillis = animDuration)
                                    )
                                    soundPool.play(clapSoundId, 1f, 1f, 1, 0, 1f)
                                    animationProgress.snapTo(1f)
                                    animationProgress.animateTo(
                                        targetValue = 0f,
                                        animationSpec = tween(durationMillis = animDuration)
                                    )
                                    completed++
                                    if (i < clapCount - 1) {
                                        delay(pauseDuration.toLong())
                                    }
                                }
                                isPlaying = false
                                onScoreChanged(currentScore + 2)
                                preferences.markWorkoutSectionCompleted("exercising_hands")
                                showCompletionMessage = true
                            }
                        },
                        modifier = Modifier.size(64.dp),
                        shape = CircleShape,
                        enabled = !isPlaying
                    ) {
                        Icon(
                            Icons.Default.PlayArrow,
                            contentDescription = null,
                            modifier = Modifier.size(32.dp),
                            tint = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }

                    Text(
                        text = "$completed / $target",
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.Bold
                    )
                }

                // Room for the Sources menu (measured: it grows with the font scale), so it
                // never covers the play button.
                Spacer(Modifier.height(sourcesHeight))
            }
            }
        }

        if (showCompletionMessage) {
            Text(
                text = bs.exercisingHandsCompletionMessage,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2E7D32),
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 70.dp)
            )
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .onSizeChanged { sourcesHeight = with(localDensity) { it.height.toDp() } }
                .padding(bottom = 8.dp, start = 8.dp)
        ) {
            val uriHandler = LocalUriHandler.current
            val context = LocalContext.current

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .clickable { showSourcesMenu = true }
                    .padding(8.dp)
            ) {
                Icon(
                    Icons.Filled.Book,
                    contentDescription = null,
                    modifier = Modifier.size(32.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = s.common.sources,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            DropdownMenu(
                expanded = showSourcesMenu && !showMainTextSubmenu,
                onDismissRequest = { showSourcesMenu = false }
            ) {
                DropdownMenuItem(
                    text = { Text(s.common.originalText) },
                    trailingIcon = {
                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null)
                    },
                    onClick = { showMainTextSubmenu = true }
                )
            }

            DropdownMenu(
                expanded = showSourcesMenu && showMainTextSubmenu,
                onDismissRequest = { showMainTextSubmenu = false }
            ) {
                DropdownMenuItem(
                    text = { Text(s.common.copyUrl) },
                    onClick = {
                        showSourcesMenu = false
                        showMainTextSubmenu = false
                        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                        clipboard.setPrimaryClip(ClipData.newPlainText("URL", "https://www.historytracers.org/index.html?page=class_content&arg=f6587eb2-c0db-4ce0-bed7-901835116466"))
                        Toast.makeText(context, s.common.copyUrl, Toast.LENGTH_SHORT).show()
                    }
                )
                DropdownMenuItem(
                    text = { Text(s.common.goToUrl) },
                    onClick = {
                        showSourcesMenu = false
                        showMainTextSubmenu = false
                        safeOpenUri(uriHandler, "https://www.historytracers.org/index.html?page=class_content&arg=f6587eb2-c0db-4ce0-bed7-901835116466")
                    }
                )
            }
        }
    }
}
