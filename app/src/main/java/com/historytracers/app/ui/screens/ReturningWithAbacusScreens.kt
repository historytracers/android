// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import com.historytracers.app.ui.components.LessonFooterSpacer
import com.historytracers.app.ui.components.LessonFrame
import com.historytracers.app.ui.components.LessonNavRow
import com.historytracers.app.ui.components.ReservedMessage
import com.historytracers.app.ui.components.ScreenBackButton
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Book
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.semantics.CustomAccessibilityAction
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.customActions
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.historytracers.app.data.ContentRepository
import com.historytracers.app.data.ContentResult
import com.historytracers.app.data.UserPreferences
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.LocalUiStrings
import com.historytracers.app.ui.components.AutoSizeTitleText
import com.historytracers.app.ui.components.MarkdownText
import com.historytracers.app.ui.components.ScreenAudioButton
import com.historytracers.app.ui.components.TextRenderer
import com.historytracers.app.ui.components.keepButtonsWhole
import com.historytracers.app.ui.components.safeOpenUri
import com.historytracers.app.ui.features.hubTitleStringsForLanguage
import com.historytracers.app.ui.features.returningWithAbacusScreenStringsForLanguage
import com.historytracers.common.HTSource
import com.historytracers.common.SMGameContent
import com.historytracers.common.SMGameFile
import kotlinx.coroutines.delay
import kotlin.math.abs

private const val RWA_SMARTPHONE_FILE = "7f3a2c48-9b61-4d5e-8a07-2c4e9d1b6f35"
private const val RWA_HISTORYTRACERS_ORIGIN = "https://www.historytracers.org/"
private const val RWA_SECTION_ID = "returning_with_abacus"

private const val RWA_CONTENT_INTRO = "1f0a2b3c-4d5e-4f60-8a7b-9c1d2e3f4a51"
private const val RWA_CONTENT_VISUALIZING = "2a1b3c4d-5e6f-4a70-8b8c-0d1e2f3a4b52"
private const val RWA_CONTENT_THINKING = "3b2c4d5e-6f70-4b81-9c9d-1e2f3a4b5c53"
private const val RWA_CONTENT_BORROWING = "4c3d5e6f-7081-4c92-8d0e-2f3a4b5c6d54"
private const val RWA_CONTENT_ON_ABACUS = "5d4e6f70-8192-4da3-9e1f-3a4b5c6d7e55"
private const val RWA_CONTENT_PLAY = "6e5f7081-92a3-4eb4-8f20-4b5c6d7e8f56"
private const val RWA_CONTENT_CONCLUSION = "7f608192-a3b4-4fc5-9031-5c6d7e8f9a57"

// The simplified abacus used in this class has only two columns: tens and units.
private const val RWA_COLUMNS = 2
private const val RWA_UPPER_MAX = 1
private const val RWA_LOWER_MAX = 4
private const val RWA_CANVAS_RATIO = 1.15f

@Composable
fun ReturningWithAbacusIntroScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    ReturningWithAbacusContent(
        contentId = RWA_CONTENT_INTRO,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigateNext = onNavigateNext
    )
}

@Composable
fun ReturningWithAbacusVisualizingScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    ReturningWithAbacusContent(
        contentId = RWA_CONTENT_VISUALIZING,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

@Composable
fun ReturningWithAbacusThinkingScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    ReturningWithAbacusContent(
        contentId = RWA_CONTENT_THINKING,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

@Composable
fun ReturningWithAbacusBorrowingScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    ReturningWithAbacusContent(
        contentId = RWA_CONTENT_BORROWING,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

@Composable
fun ReturningWithAbacusOnAbacusScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    ReturningWithAbacusContent(
        contentId = RWA_CONTENT_ON_ABACUS,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

@Composable
fun ReturningWithAbacusPlayScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    ReturningWithAbacusContent(
        contentId = RWA_CONTENT_PLAY,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

@Composable
fun ReturningWithAbacusConclusionScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateToAbacus: () -> Unit = {}
) {
    ReturningWithAbacusContent(
        contentId = RWA_CONTENT_CONCLUSION,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateToAbacus = onNavigateToAbacus
    )
}

private fun rwaSmileEmoji(smile: String): String = when (smile) {
    "thinking", "think" -> "\uD83E\uDD14"
    "happy", "smile" -> "\uD83D\uDE0A"
    "nerd" -> "\uD83E\uDD13"
    "shocking", "surprise", "surprising" -> "\uD83D\uDE32"
    "party" -> "\uD83E\uDD73"
    "inlove", "loving" -> "\uD83D\uDE0D"
    else -> "\uD83D\uDE0A"
}

private fun rwaSourceUrl(page: String): String =
    if (page.startsWith("index.html")) RWA_HISTORYTRACERS_ORIGIN + page else page

@Composable
private fun ReturningWithAbacusContent(
    contentId: String,
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: (() -> Unit)? = null,
    onNavigateNext: (() -> Unit)? = null,
    onNavigateToAbacus: (() -> Unit)? = null
) {
    val s = LocalUiStrings.current
    val xs = returningWithAbacusScreenStringsForLanguage(LocalAppLanguage.current)
    val hts = hubTitleStringsForLanguage(LocalAppLanguage.current)
    val language = LocalAppLanguage.current
    val context = LocalContext.current
    val repo = remember { ContentRepository(context) }
    val preferences = remember { UserPreferences(context) }
    var game by remember { mutableStateOf<SMGameFile?>(null) }
    var error by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(language) {
        game = null
        error = null
        when (val result = repo.loadAndParse("$language/$RWA_SMARTPHONE_FILE")) {
            is ContentResult.SMGame -> game = result.data
            is ContentResult.Error -> error = result.message
            else -> error = s.common.unsupportedContentType
        }
    }

    val contentList = game?.content ?: emptyList()
    val content = contentList.firstOrNull { it.id == contentId }

    // Awards are applied as deltas to the score the parent holds now, so any score it
    // receives while this lesson stays on screen (for example from Drive sync) is kept.
    val latestScore by rememberUpdatedState(currentScore)
    var pendingAward by remember { mutableIntStateOf(0) }

    LaunchedEffect(currentScore) {
        // The parent applied the value we reported (or changed it): a new delta starts.
        pendingAward = 0
    }

    fun award(points: Int) {
        if (points <= 0) return
        pendingAward += points
        onScoreChanged(latestScore + pendingAward)
    }

    var arrivalHandled by remember(contentId) { mutableStateOf(false) }

    LaunchedEffect(content) {
        val node = content
        if (node != null && !arrivalHandled) {
            arrivalHandled = true
            award(node.score)
            if (onNavigateToAbacus != null) {
                preferences.markAbacusSectionCompleted(RWA_SECTION_ID)
                preferences.recordLessonCompletion()
            }
        }
    }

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
                ScreenBackButton(onClick = onNavigateBack)
                AutoSizeTitleText(
                    text = xs.title,
                    modifier = Modifier.padding(start = 8.dp).weight(1f)
                )
                ScreenAudioButton(
                    lessonId = RWA_SMARTPHONE_FILE,
                    contentId = contentId
                )
            }
        }

        LessonFrame {
            when {
                game == null && error == null -> Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
                error != null -> Text(
                    text = "${s.common.error}: $error",
                    modifier = Modifier.padding(16.dp)
                )
                content == null -> Text(
                    text = "${s.common.error}: ${s.common.unsupportedContentType}",
                    modifier = Modifier.padding(16.dp)
                )
                else -> Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(lessonScrollState)
                        .heightIn(min = viewportHeight)
                        .padding(horizontal = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(Modifier.height(8.dp))

                    content.text?.forEach { text ->
                        if (text == null) return@forEach
                        if (text.format?.contains("markdown") == true) {
                            MarkdownText(text = text.text ?: "")
                        } else {
                            TextRenderer(text = text, repo = repo)
                        }
                        Spacer(Modifier.height(8.dp))
                    }

                    if (content.answer != null) {
                        ReturningWithAbacusAnswerSection(
                            content = content,
                            onAnswered = { points -> award(points) }
                        )
                    }

                    Spacer(Modifier.height(8.dp))
                    // The free space goes above the abacus, so on tall screens the board and
                    // the buttons sit right above the Sources menu; short ones scroll.
                    Spacer(Modifier.weight(1f))

                    when (contentId) {
                        RWA_CONTENT_VISUALIZING -> ReturningWithAbacusSetAbacus()
                        RWA_CONTENT_PLAY -> ReturningWithAbacusPlayback()
                    }

                    Spacer(Modifier.height(8.dp))
                    LessonNavRow {
                        if (onNavigatePrev != null) {
                            FilledTonalButton(
                                onClick = onNavigatePrev,
                                colors = ButtonDefaults.filledTonalButtonColors(
                                    containerColor = Color(0xFF4CAF50),
                                    contentColor = Color.White
                                )
                            ) {
                                Icon(
                                    Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = null,
                                    modifier = Modifier.size(24.dp)
                                )
                                Spacer(Modifier.width(8.dp))
                                Text(s.common.previous, fontWeight = FontWeight.Bold)
                            }
                        }
                        if (onNavigateNext != null) {
                            FilledTonalButton(
                                onClick = onNavigateNext,
                                colors = ButtonDefaults.filledTonalButtonColors(
                                    containerColor = Color(0xFF4CAF50),
                                    contentColor = Color.White
                                )
                            ) {
                                Text(s.common.next, fontWeight = FontWeight.Bold)
                                Spacer(Modifier.width(8.dp))
                                Icon(
                                    Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = null,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }
                    }

                    if (onNavigateToAbacus != null) {
                        FilledTonalButton(
                            onClick = onNavigateToAbacus,
                            colors = ButtonDefaults.filledTonalButtonColors(
                                containerColor = Color(0xFF4CAF50),
                                contentColor = Color.White
                            ),
                            modifier = Modifier.keepButtonsWhole().padding(top = 8.dp)
                        ) {
                            Text(hts.abacus, fontWeight = FontWeight.Bold)
                        }
                    }

                    LessonFooterSpacer()
                }
            }

            content?.takeIf { it.smile.isNotEmpty() }?.let { node ->
                Text(
                    text = rwaSmileEmoji(node.smile),
                    fontSize = 40.sp,
                    modifier = Modifier
                        .lessonFooter(Alignment.BottomEnd)
                        .padding(bottom = 8.dp, end = 8.dp)
                )
            }

            content?.sourceMenu?.takeIf { it.isNotEmpty() }?.let { sources ->
                ReturningWithAbacusSourcesMenu(
                    sources = sources,
                    modifier = Modifier.lessonFooter(Alignment.BottomStart)
                )
            }
        }
    }
}

@Composable
private fun ReturningWithAbacusAnswerSection(
    content: SMGameContent,
    onAnswered: (Int) -> Unit
) {
    val s = LocalUiStrings.current
    val xs = returningWithAbacusScreenStringsForLanguage(LocalAppLanguage.current)
    var selected by remember { mutableStateOf<String?>(null) }
    var hasSubmitted by remember { mutableStateOf(false) }
    var awarded by remember { mutableStateOf(false) }

    val correctAnswer = when (val rawAnswer = content.answer) {
        is Boolean -> if (rawAnswer) "yes" else "no"
        else -> rawAnswer?.toString()?.lowercase()
    }

    fun submit(answer: String) {
        selected = answer
        hasSubmitted = true
        if (!awarded) {
            awarded = true
            val points = if (answer == correctAnswer) content.score else content.score / 2
            onAnswered(points)
        }
    }

    Spacer(Modifier.height(8.dp))

    if (!hasSubmitted) {
        Row(
            modifier = Modifier.keepButtonsWhole(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = { submit("yes") },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF4CAF50),
                    contentColor = Color.White
                )
            ) {
                Text(s.common.yes)
            }
            Button(
                onClick = { submit("no") },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF4CAF50),
                    contentColor = Color.White
                )
            ) {
                Text(s.common.no)
            }
        }
    } else {
        val isCorrect = selected == correctAnswer
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(horizontal = 8.dp)
        ) {
            Text(
                text = if (isCorrect) "\uD83C\uDF89 ${s.common.correct} \uD83C\uDF89" else xs.wrongAnswerMessage,
                color = if (isCorrect) Color(0xFF2E7D32) else MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            if (isCorrect) {
                Spacer(Modifier.height(4.dp))
                Text(
                    text = xs.scoreDoubledMessage,
                    color = Color(0xFF2E7D32),
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

private data class RwaColumnState(val upper: Int = 0, val lower: Int = 0) {
    val value: Int get() = (upper * 5 + lower).coerceIn(0, 9)
    fun normalize(): RwaColumnState {
        val digit = (upper * 5 + lower).coerceIn(0, 9)
        return RwaColumnState(upper = digit / 5, lower = digit % 5)
    }
}

private fun rwaValue(state: List<RwaColumnState>): Long {
    var result = 0L
    for (column in state) {
        result = result * 10 + column.value
    }
    return result
}

private class RwaLayout(
    val height: Float,
    val beamTop: Float,
    val beamBottom: Float,
    val beadRadius: Float,
    val centers: List<Float>
)

private fun rwaLayout(width: Float, height: Float): RwaLayout {
    val beamTop = height * 0.42f
    val beamBottom = beamTop + height * 0.04f
    val beadRadius = height * 0.049f
    val centers = listOf(width * 0.33f, width * 0.67f)
    return RwaLayout(height, beamTop, beamBottom, beadRadius, centers)
}

private fun rwaUpperActiveY(layout: RwaLayout, index: Int): Float =
    layout.beamTop - layout.beadRadius - index * layout.beadRadius * 2.04f

private fun rwaUpperInactiveY(layout: RwaLayout, index: Int): Float =
    layout.height * 0.02f + layout.beadRadius + index * layout.beadRadius * 2.04f

private fun rwaLowerActiveY(layout: RwaLayout, index: Int): Float =
    layout.beamBottom + layout.beadRadius + index * layout.beadRadius * 2.04f

// Inactive lower beads rest against the bottom of the rod, in the slot next to
// their index, so the free space always stays between the two groups of beads.
private fun rwaLowerInactiveY(layout: RwaLayout, index: Int): Float =
    layout.beamBottom + layout.beadRadius + (index + 1) * layout.beadRadius * 2.04f

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ReturningWithAbacusSetAbacus() {
    val s = LocalUiStrings.current
    val xs = returningWithAbacusScreenStringsForLanguage(LocalAppLanguage.current)
    val configuration = LocalConfiguration.current
    val abacusState = remember { mutableStateOf(List(RWA_COLUMNS) { RwaColumnState() }) }
    val maxCanvasHeight = (configuration.screenHeightDp * 0.34f).dp
    val rodNames = listOf(xs.rodTens, xs.rodUnits)

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        BoxWithConstraints(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            val canvasHeight = minOf(maxWidth / RWA_CANVAS_RATIO, maxCanvasHeight)
            val canvasWidth = canvasHeight * RWA_CANVAS_RATIO
            Canvas(
                modifier = Modifier
                    .size(canvasWidth, canvasHeight)
                    .pointerInput(Unit) {
                        detectTapGestures { offset ->
                            handleRwaAbacusTap(
                                offset.x,
                                offset.y,
                                size.width.toFloat(),
                                size.height.toFloat(),
                                abacusState
                            )
                        }
                    }
                    // Screen reader and keyboard users operate each rod through these
                    // actions; they update the same state as the tap handler.
                    .semantics {
                        contentDescription =
                            "${xs.abacusLabel}: ${rwaValue(abacusState.value)}"
                        customActions = rodNames.flatMapIndexed { rod, rodName ->
                            listOf(
                                CustomAccessibilityAction(xs.rodAddAction.format(rodName)) {
                                    changeRwaRod(abacusState, rod, 1)
                                },
                                CustomAccessibilityAction(xs.rodRemoveAction.format(rodName)) {
                                    changeRwaRod(abacusState, rod, -1)
                                },
                                CustomAccessibilityAction(xs.rodClearAction.format(rodName)) {
                                    changeRwaRod(abacusState, rod, null)
                                }
                            )
                        }
                    }
            ) {
                drawRwaAbacus(abacusState.value, size)
            }
        }

        Spacer(Modifier.height(8.dp))

        // Wraps instead of breaking a label in the middle on narrow phones or with large fonts.
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(40.dp),
                color = Color(0xFF2E241F),
                modifier = Modifier.align(Alignment.CenterVertically)
            ) {
                Text(
                    text = "${s.common.valuePrefix}${rwaValue(abacusState.value)}",
                    color = Color(0xFFF2ECD8),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp)
                )
            }
            FilledTonalButton(
                onClick = { abacusState.value = List(RWA_COLUMNS) { RwaColumnState() } },
                colors = ButtonDefaults.filledTonalButtonColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Text(s.common.reset, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ReturningWithAbacusPlayback() {
    val s = LocalUiStrings.current
    val xs = returningWithAbacusScreenStringsForLanguage(LocalAppLanguage.current)
    val configuration = LocalConfiguration.current
    val maxCanvasHeight = (configuration.screenHeightDp * 0.30f).dp

    val stages = remember {
        listOf(
            List(RWA_COLUMNS) { RwaColumnState() },
            listOf(RwaColumnState(upper = 0, lower = 2), RwaColumnState(upper = 1, lower = 0)),
            listOf(RwaColumnState(upper = 0, lower = 1), RwaColumnState(upper = 1, lower = 0)),
            listOf(RwaColumnState(upper = 0, lower = 1), RwaColumnState(upper = 1, lower = 3)),
            listOf(RwaColumnState(upper = 0, lower = 1), RwaColumnState(upper = 1, lower = 3))
        )
    }
    val captions = listOf(xs.stepStart, xs.stepSet25, xs.stepTens, xs.stepComplement, xs.stepDone)

    var step by remember { mutableIntStateOf(0) }
    var playing by remember { mutableStateOf(false) }

    LaunchedEffect(playing) {
        if (!playing) return@LaunchedEffect
        while (playing && step < stages.size - 1) {
            delay(1600)
            if (!playing) break
            step++
        }
        if (step >= stages.size - 1) playing = false
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        BoxWithConstraints(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            val canvasHeight = minOf(maxWidth / RWA_CANVAS_RATIO, maxCanvasHeight)
            val canvasWidth = canvasHeight * RWA_CANVAS_RATIO
            Canvas(modifier = Modifier.size(canvasWidth, canvasHeight)) {
                drawRwaAbacus(stages[step.coerceIn(0, stages.size - 1)], size)
            }
        }

        Spacer(Modifier.height(6.dp))

        // The slot fits the longest caption, so the board does not move during the demonstration.
        ReservedMessage(
            text = captions[step.coerceIn(0, captions.size - 1)],
            reserved = captions,
            modifier = Modifier.padding(horizontal = 8.dp)
        )

        Spacer(Modifier.height(8.dp))

        // Wraps instead of breaking a label in the middle on narrow phones or with large fonts.
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            FilledTonalButton(
                onClick = {
                    if (playing) {
                        playing = false
                    } else {
                        if (step >= stages.size - 1) step = 0
                        playing = true
                    }
                },
                colors = ButtonDefaults.filledTonalButtonColors(
                    containerColor = Color(0xFF4CAF50),
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = if (playing) s.common.stop else xs.play,
                    fontWeight = FontWeight.Bold
                )
            }
            FilledTonalButton(
                onClick = {
                    playing = false
                    step = 0
                },
                colors = ButtonDefaults.filledTonalButtonColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Text(s.common.reset, fontWeight = FontWeight.Bold)
            }
        }
    }
}

/** Applies an accessibility action to one rod: add/remove a bead, or clear it (null). */
private fun changeRwaRod(
    state: MutableState<List<RwaColumnState>>,
    rod: Int,
    delta: Int?
): Boolean {
    val current = state.value.getOrNull(rod) ?: return false
    val digit = if (delta == null) 0 else (current.value + delta).coerceIn(0, 9)
    state.value = state.value.toMutableList().also {
        it[rod] = RwaColumnState(upper = digit / 5, lower = digit % 5)
    }
    return true
}

private fun handleRwaAbacusTap(
    x: Float,
    y: Float,
    canvasWidth: Float,
    canvasHeight: Float,
    state: MutableState<List<RwaColumnState>>
) {
    val layout = rwaLayout(canvasWidth, canvasHeight)
    val columnSpacing = layout.centers[1] - layout.centers[0]
    val column = layout.centers.indexOfFirst { abs(x - it) < columnSpacing * 0.42f }
    if (column < 0) return
    val cx = layout.centers[column]
    val current = state.value[column]
    val hitRadius = layout.beadRadius * 1.35f

    for (index in 0 until RWA_UPPER_MAX) {
        val activeY = rwaUpperActiveY(layout, index)
        val inactiveY = rwaUpperInactiveY(layout, index)
        val beadY = if (index < current.upper) activeY else inactiveY
        if (abs(y - beadY) <= hitRadius && abs(x - cx) <= hitRadius && y < layout.beamTop) {
            val newUpper = if (index < current.upper) index else index + 1
            state.value = state.value.toMutableList().also {
                it[column] = current.copy(upper = newUpper.coerceIn(0, RWA_UPPER_MAX)).normalize()
            }
            return
        }
    }

    for (index in 0 until RWA_LOWER_MAX) {
        val activeY = rwaLowerActiveY(layout, index)
        val inactiveY = rwaLowerInactiveY(layout, index)
        val beadY = if (index < current.lower) activeY else inactiveY
        if (abs(y - beadY) <= hitRadius && abs(x - cx) <= hitRadius && y > layout.beamBottom) {
            val newLower = if (index < current.lower) index else index + 1
            state.value = state.value.toMutableList().also {
                it[column] = current.copy(lower = newLower.coerceIn(0, RWA_LOWER_MAX)).normalize()
            }
            return
        }
    }
}

private fun DrawScope.drawRwaAbacus(state: List<RwaColumnState>, size: Size) {
    val layout = rwaLayout(size.width, size.height)

    drawRect(color = Color(0xFFFEF5E0), size = size)

    drawRect(
        color = Color(0xFFDAC894).copy(alpha = 0.45f),
        topLeft = Offset(size.width * 0.02f, layout.beamTop - size.height * 0.05f),
        size = Size(size.width * 0.96f, layout.beamBottom - layout.beamTop + size.height * 0.10f)
    )

    for (column in 0 until RWA_COLUMNS) {
        val cx = layout.centers[column]
        drawLine(
            color = Color(0xFFB08054),
            start = Offset(cx, size.height * 0.02f),
            end = Offset(cx, size.height * 0.98f),
            strokeWidth = size.height * 0.008f
        )
    }

    drawRect(
        color = Color(0xFFC9A86B),
        topLeft = Offset(size.width * 0.01f, layout.beamTop),
        size = Size(size.width * 0.98f, layout.beamBottom - layout.beamTop)
    )
    drawRect(
        color = Color(0xFFF5E2B0),
        topLeft = Offset(size.width * 0.01f, layout.beamTop + size.height * 0.008f),
        size = Size(size.width * 0.98f, size.height * 0.008f)
    )

    for (column in 0 until RWA_COLUMNS) {
        val cx = layout.centers[column]
        val columnState = state.getOrNull(column) ?: RwaColumnState()

        for (index in 0 until RWA_UPPER_MAX) {
            val active = index < columnState.upper
            val cy = if (active) rwaUpperActiveY(layout, index) else rwaUpperInactiveY(layout, index)
            drawRwaBead(cx, cy, layout.beadRadius, size, upper = true, active = active)
        }

        for (index in 0 until RWA_LOWER_MAX) {
            val active = index < columnState.lower
            val cy = if (active) rwaLowerActiveY(layout, index) else rwaLowerInactiveY(layout, index)
            drawRwaBead(cx, cy, layout.beadRadius, size, upper = false, active = active)
        }
    }

    drawRect(
        color = Color(0xFFB48B5A),
        topLeft = Offset(size.width * 0.006f, size.height * 0.006f),
        size = Size(size.width * 0.988f, size.height * 0.988f),
        style = Stroke(width = size.height * 0.012f)
    )
    drawRect(
        color = Color(0xFFF9EEC7),
        topLeft = Offset(size.width * 0.02f, size.height * 0.02f),
        size = Size(size.width * 0.96f, size.height * 0.96f),
        style = Stroke(width = size.height * 0.008f)
    )
}

private fun DrawScope.drawRwaBead(
    cx: Float,
    cy: Float,
    radius: Float,
    size: Size,
    upper: Boolean,
    active: Boolean
) {
    val baseColor = when {
        upper && active -> Color(0xFFC03A28)
        upper -> Color(0xFF9C2C1E)
        active -> Color(0xFF3A6068)
        else -> Color(0xFF2A4A52)
    }
    val lightColor = when {
        upper && active -> Color(0xFFF06A50)
        upper -> Color(0xFFC75845)
        active -> Color(0xFF7DA0AE)
        else -> Color(0xFF5C7C8A)
    }
    val outline = when {
        upper -> Color(0xFF4A2018)
        else -> Color(0xFF1A3A3A)
    }

    drawCircle(color = baseColor, radius = radius, center = Offset(cx, cy))
    drawCircle(color = lightColor, radius = radius * 0.86f, center = Offset(cx, cy))
    drawCircle(
        color = outline,
        radius = radius,
        center = Offset(cx, cy),
        style = Stroke(width = size.height * 0.005f)
    )
    drawCircle(
        color = Color(0xFFFFF3DC),
        radius = radius * 0.2f,
        center = Offset(cx - radius * 0.3f, cy - radius * 0.3f)
    )
}

@Composable
private fun ReturningWithAbacusSourcesMenu(sources: List<HTSource>, modifier: Modifier = Modifier) {
    val s = LocalUiStrings.current
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current
    var showSourcesMenu by remember { mutableStateOf(false) }
    var activeSource by remember { mutableStateOf<HTSource?>(null) }

    Box(
        modifier = modifier.padding(bottom = 8.dp, start = 8.dp)
    ) {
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
            expanded = showSourcesMenu && activeSource == null,
            onDismissRequest = { showSourcesMenu = false }
        ) {
            sources.forEach { source ->
                DropdownMenuItem(
                    text = { Text(source.text) },
                    trailingIcon = {
                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null)
                    },
                    onClick = { activeSource = source }
                )
            }
        }

        DropdownMenu(
            expanded = showSourcesMenu && activeSource != null,
            onDismissRequest = { activeSource = null }
        ) {
            activeSource?.let { source ->
                val url = rwaSourceUrl(source.page)
                DropdownMenuItem(
                    text = { Text(s.common.copyUrl) },
                    onClick = {
                        showSourcesMenu = false
                        activeSource = null
                        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                        clipboard.setPrimaryClip(ClipData.newPlainText("URL", url))
                        Toast.makeText(context, s.common.copyUrl, Toast.LENGTH_SHORT).show()
                    }
                )
                DropdownMenuItem(
                    text = { Text(s.common.goToUrl) },
                    onClick = {
                        showSourcesMenu = false
                        activeSource = null
                        safeOpenUri(uriHandler, url)
                    }
                )
            }
        }
    }
}
