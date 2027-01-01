// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import com.historytracers.app.ui.components.ScreenBackButton
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.graphics.Paint
import android.widget.Toast
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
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
import com.historytracers.app.ui.components.TextRenderer
import com.historytracers.app.ui.components.keepButtonsWhole
import com.historytracers.app.ui.components.lessonImage
import com.historytracers.app.ui.components.safeOpenUri
import com.historytracers.app.ui.features.continuityScreenStringsForLanguage
import com.historytracers.app.ui.features.fillingSpacesScreenStringsForLanguage
import com.historytracers.app.ui.theme.OnButtonYellow
import com.historytracers.common.HTSource
import com.historytracers.common.SMGameContent
import com.historytracers.common.SMGameFile
import com.historytracers.app.ui.components.ScreenAudioButton
import com.historytracers.app.ui.components.LessonFooterSpacer
import com.historytracers.app.ui.components.LessonFrame
import com.historytracers.app.ui.components.LessonNavRow
import androidx.compose.foundation.layout.heightIn

/** Section recorded in [com.historytracers.app.data.UserPreferences.completedContinuitySections]. */
const val FILLING_SPACES_SECTION_ID = "filling_spaces"

private const val SMARTPHONE_GAME_FILE = "a2f0fc1d-12ac-4020-b951-fe6613ff7049"
private const val HISTORYTRACERS_ORIGIN = "https://www.historytracers.org/"

private const val INTRO_ID = "90c89f06-45c9-4f7b-83b1-db57f5b29467"
private const val FIRST_STEP_ID = "df9c4459-6ac1-4eef-beb0-04581add7e73"
private const val FRACTIONATING_ID = "81218524-2e26-4a11-8cd0-9877a8098030"
private const val SPLITTING_ID = "19858937-38e2-440c-90af-6bddb2c14598"
private const val FILLING_ID = "f99692ea-e8d5-4fe8-891b-6438558c7f32"
private const val TRYING_ID = "dbf9712b-197d-4f81-ba8c-6d1fd83965d3"
private const val THINKING_ID = "bc72619d-6073-42ac-ad75-5b57e960ca2d"
private const val BETWEEN_ID = "a7511e23-a354-4218-bc85-a2993b2a15ed"
private const val CONCLUSION_ID = "e7698a83-5ede-42f5-b93f-83cc43977e02"

/** Introduction: the empty spaces between the numbers of a path. */
@Composable
fun FillingSpacesIntroScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesContent(
        contentId = INTRO_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigateNext = onNavigateNext
    )
}

/** One whole sheet of paper covers the path, but it is longer than each space. */
@Composable
fun FillingSpacesFirstStepScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesContent(
        contentId = FIRST_STEP_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** 11 numbers, but 10 spaces of the same length. */
@Composable
fun FillingSpacesFractionatingScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesContent(
        contentId = FRACTIONATING_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** Hands-on: measure and mark a region of length 10 in 10 equal parts. */
@Composable
fun FillingSpacesSplittingScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesContent(
        contentId = SPLITTING_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** The 10 parts, still joined in one region, fill the 10 spaces. */
@Composable
fun FillingSpacesFillingScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesContent(
        contentId = FILLING_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** The same sheet split into other numbers of equal parts. */
@Composable
fun FillingSpacesTryingScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesContent(
        contentId = TRYING_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** Yes/No question: can a part be split again? */
@Composable
fun FillingSpacesThinkingScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesContent(
        contentId = THINKING_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** The part between 0 and 1 is split into ten tenths. */
@Composable
fun FillingSpacesBetweenScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesContent(
        contentId = BETWEEN_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** Conclusion: completes the class and returns to its hub. */
@Composable
fun FillingSpacesConclusionScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateToContinuity: () -> Unit = {}
) {
    FillingSpacesContent(
        contentId = CONCLUSION_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateToContinuity = onNavigateToContinuity
    )
}

private fun smileEmoji(smile: String): String = when (smile) {
    "thinking", "think" -> "\uD83E\uDD14"
    "happy", "smile" -> "\uD83D\uDE0A"
    "nerd" -> "\uD83E\uDD13"
    "shocking", "surprise", "surprising" -> "\uD83D\uDE32"
    "party" -> "\uD83E\uDD73"
    "inlove", "loving" -> "\uD83D\uDE0D"
    else -> "\uD83D\uDE0A"
}

private fun sourceUrl(page: String): String =
    if (page.startsWith("index.html")) HISTORYTRACERS_ORIGIN + page else page

@Composable
private fun FillingSpacesContent(
    contentId: String,
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: (() -> Unit)? = null,
    onNavigateNext: (() -> Unit)? = null,
    onNavigateToContinuity: (() -> Unit)? = null
) {
    val s = LocalUiStrings.current
    val xs = fillingSpacesScreenStringsForLanguage(LocalAppLanguage.current)
    val cs = continuityScreenStringsForLanguage(LocalAppLanguage.current)
    val language = LocalAppLanguage.current
    val context = LocalContext.current
    val repo = remember { ContentRepository(context) }
    val preferences = remember { UserPreferences(context) }
    var game by remember { mutableStateOf<SMGameFile?>(null) }
    var error by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(language) {
        game = null
        error = null
        when (val result = repo.loadAndParse("$language/$SMARTPHONE_GAME_FILE")) {
            is ContentResult.SMGame -> game = result.data
            is ContentResult.Error -> error = result.message
            else -> error = s.common.unsupportedContentType
        }
    }

    val contentList = game?.content ?: emptyList()
    val content = contentList.firstOrNull { it.id == contentId }

    val initialScore = remember { currentScore }
    var totalAwarded by remember { mutableIntStateOf(0) }

    fun award(points: Int) {
        if (points <= 0) return
        totalAwarded += points
        onScoreChanged(initialScore + totalAwarded)
    }

    var arrivalHandled by remember(contentId) { mutableStateOf(false) }

    LaunchedEffect(content) {
        val node = content
        if (node != null && !arrivalHandled) {
            arrivalHandled = true
            award(node.score)
            if (onNavigateToContinuity != null) {
                preferences.completeContinuitySection(FILLING_SPACES_SECTION_ID)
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
                    lessonId = SMARTPHONE_GAME_FILE,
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
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    content.text?.forEach { text ->
                        if (text.format == "markdown") {
                            MarkdownText(text = text.text ?: "")
                        } else {
                            TextRenderer(text = text, repo = repo)
                        }
                        Spacer(Modifier.height(8.dp))
                    }

                    FillingSpacesFigureFor(content.id)

                    if (content.answer != null) {
                        AnswerSection(
                            content = content,
                            onAnswered = { points -> award(points) },
                            wrongAnswerMessage = xs.wrongAnswerMessage,
                            scoreDoubledMessage = xs.scoreDoubledMessage
                        )
                    }

                    Spacer(Modifier.height(24.dp))

                    Spacer(Modifier.weight(1f))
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

                    if (onNavigateToContinuity != null) {
                        Spacer(Modifier.height(16.dp))
                        FilledTonalButton(
                            onClick = onNavigateToContinuity,
                            modifier = Modifier.keepButtonsWhole(),
                            colors = ButtonDefaults.filledTonalButtonColors(
                                containerColor = Color(0xFF4CAF50),
                                contentColor = Color.White
                            )
                        ) {
                            Text(cs.title, fontWeight = FontWeight.Bold)
                        }
                    }

                    LessonFooterSpacer()
                }
            }

            content?.takeIf { it.smile.isNotEmpty() }?.let { node ->
                Text(
                    text = smileEmoji(node.smile),
                    fontSize = 40.sp,
                    modifier = Modifier
                        .lessonFooter(Alignment.BottomEnd)
                        .padding(bottom = 8.dp, end = 8.dp)
                )
            }

            content?.sourceMenu?.takeIf { it.isNotEmpty() }?.let { sources ->
                SourcesMenu(
                    sources = sources,
                    modifier = Modifier.lessonFooter(Alignment.BottomStart)
                )
            }
        }
    }
}

private val PaperColor = Color(0xFFADD8E6)
private val PaperBorderColor = Color(0xFF1565C0)

/** Natural height of the figures; [lessonImage] shrinks them when the page is too tall. */
private val FIGURE_HEIGHT = 170.dp

/** Height of the figures that show only the path, so no empty area is left above it. */
private val PATH_ONLY_HEIGHT = 96.dp

/** Widest figure, so the paper does not become a thin strip in landscape. */
private val FIGURE_MAX_WIDTH = 480.dp

/** Numbers of the path used by the class, from 0 to 10. */
private val PATH_LABELS = (0..10).map { it.toString() }

/** Length of the sheet in the hands-on activity, and the splits whose parts have a whole length. */
private const val SHEET_LENGTH = 10
private val SHEET_PARTS = listOf(1, 2, 5, 10)

/** Figure of each screen; the question and the conclusion have none. */
@Composable
private fun FillingSpacesFigureFor(contentId: String) {
    when (contentId) {
        INTRO_ID -> PaperOnPath(labels = PATH_LABELS, parts = 0)
        FIRST_STEP_ID -> PaperOnPath(labels = PATH_LABELS, parts = 1)
        FRACTIONATING_ID -> PaperOnPath(
            labels = PATH_LABELS,
            parts = 0,
            spaceLabels = (1..10).map { it.toString() }
        )
        SPLITTING_ID -> PaperOnPath(labels = (0..SHEET_LENGTH).map { it.toString() }, parts = 10)
        FILLING_ID -> PaperOnPath(labels = PATH_LABELS, parts = 10)
        TRYING_ID -> SplittingPaperApp()
        BETWEEN_ID -> PaperOnPath(
            labels = List(11) { if (it == 0) "0" else if (it == 10) "1" else "" },
            parts = 10,
            spaceLabels = List(10) { "1/10" }
        )
    }
}

/**
 * A path with one mark per label and, above it, a sheet of paper split into [parts] equal parts
 * (0 draws no paper). [spaceLabels] are written in the middle of the spaces between the marks.
 */
@Composable
private fun PaperOnPath(
    labels: List<String>,
    parts: Int,
    spaceLabels: List<String> = emptyList()
) {
    val figureHeight = if (parts > 0) FIGURE_HEIGHT else PATH_ONLY_HEIGHT
    val lineColor = MaterialTheme.colorScheme.onSurface
    val textPaint = remember {
        Paint().apply {
            textAlign = Paint.Align.CENTER
            isAntiAlias = true
        }
    }
    Canvas(
        modifier = Modifier
            .widthIn(max = FIGURE_MAX_WIDTH)
            .lessonImage(figureHeight)
            .fillMaxWidth()
            .height(figureHeight)
    ) {
        val margin = 12.dp.toPx()
        val left = margin
        val length = size.width - 2 * margin
        val spaces = labels.size - 1
        val step = length / spaces
        // The figure follows the width of the phone, not its font scale: the numbers must fit
        // in the space between two marks.
        val textSize = minOf(14.dp.toPx(), step * 0.5f)
        val pathY = size.height - 34.dp.toPx()
        val paperTop = 6.dp.toPx()
        val paperBottom = pathY - 10.dp.toPx()

        if (parts > 0) {
            val partLength = length / parts
            for (part in 0 until parts) {
                val topLeft = Offset(left + part * partLength, paperTop)
                val partSize = Size(partLength, paperBottom - paperTop)
                drawRect(PaperColor, topLeft, partSize)
                drawRect(PaperBorderColor, topLeft, partSize, style = Stroke(1.5.dp.toPx()))
            }
        }

        // The path and its marks.
        drawLine(
            color = lineColor,
            start = Offset(left, pathY),
            end = Offset(left + length, pathY),
            strokeWidth = 2.5.dp.toPx(),
            cap = StrokeCap.Round
        )
        textPaint.color = lineColor.toArgb()
        textPaint.textSize = maxOf(textSize, 11.dp.toPx())
        // Marks closer than two digits would overlap their numbers: write every other one.
        val labelEvery = if (step < textPaint.measureText("00") * 1.15f) 2 else 1
        labels.forEachIndexed { index, label ->
            val x = left + index * step
            drawLine(
                color = lineColor,
                start = Offset(x, pathY),
                end = Offset(x, pathY + 8.dp.toPx()),
                strokeWidth = 2.dp.toPx()
            )
            if (index % labelEvery == 0) {
                drawContext.canvas.nativeCanvas.drawText(label, x, pathY + 24.dp.toPx(), textPaint)
            }
        }

        if (spaceLabels.isNotEmpty()) {
            val onPaper = parts > 0
            textPaint.textSize = if (onPaper) minOf(13.dp.toPx(), step * 0.42f) else textSize
            if (onPaper) textPaint.color = OnButtonYellow.toArgb()
            spaceLabels.forEachIndexed { index, label ->
                val centerX = left + (index + 0.5f) * step
                val centerY = if (onPaper) (paperTop + paperBottom) / 2f else pathY - step * 0.75f
                if (!onPaper) {
                    // One numbered circle per space: 10 circles between 11 numbers.
                    drawCircle(PaperColor, radius = step * 0.42f, center = Offset(centerX, centerY))
                    drawCircle(
                        PaperBorderColor,
                        radius = step * 0.42f,
                        center = Offset(centerX, centerY),
                        style = Stroke(1.5.dp.toPx())
                    )
                    textPaint.color = OnButtonYellow.toArgb()
                }
                val baseline = centerY - (textPaint.ascent() + textPaint.descent()) / 2f
                drawContext.canvas.nativeCanvas.drawText(label, centerX, baseline, textPaint)
            }
        }
    }
}

/** The sheet of length 10, split into the number of equal parts chosen with the minus/plus buttons. */
@Composable
private fun SplittingPaperApp() {
    val xs = fillingSpacesScreenStringsForLanguage(LocalAppLanguage.current)
    var choice by rememberSaveable { mutableIntStateOf(1) }
    val parts = SHEET_PARTS[choice]
    val partLength = SHEET_LENGTH / parts

    PaperOnPath(labels = (0..SHEET_LENGTH step partLength).map { it.toString() }, parts = parts)
    Row(
        modifier = Modifier.keepButtonsWhole(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        FilledTonalIconButton(onClick = { choice-- }, enabled = choice > 0) {
            Icon(Icons.Default.Remove, contentDescription = xs.fewerParts)
        }
        Text(
            text = xs.numberOfParts.format(parts),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.weight(1f, fill = false).padding(horizontal = 12.dp)
        )
        FilledTonalIconButton(onClick = { choice++ }, enabled = choice < SHEET_PARTS.lastIndex) {
            Icon(Icons.Default.Add, contentDescription = xs.moreParts)
        }
    }
    Spacer(Modifier.height(4.dp))
    Text(
        text = xs.lengthOfEachPart.format(parts, partLength),
        style = MaterialTheme.typography.bodyLarge,
        textAlign = TextAlign.Center
    )
}

@Composable
private fun AnswerSection(
    content: SMGameContent,
    onAnswered: (Int) -> Unit,
    wrongAnswerMessage: String,
    scoreDoubledMessage: String
) {
    val s = LocalUiStrings.current
    var selected by remember { mutableStateOf<String?>(null) }
    var hasSubmitted by remember { mutableStateOf(false) }
    var awarded by remember { mutableStateOf(false) }

    val correctAnswer = content.answer?.toString()?.lowercase()

    fun submit(answer: String) {
        selected = answer
        hasSubmitted = true
        if (!awarded) {
            awarded = true
            val points = if (answer == correctAnswer) content.score else content.score / 2
            onAnswered(points)
        }
    }

    Spacer(Modifier.height(16.dp))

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
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            Text(
                text = if (isCorrect) "\uD83C\uDF89 ${s.common.correct} \uD83C\uDF89" else wrongAnswerMessage,
                color = if (isCorrect) Color(0xFF2E7D32) else MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            if (isCorrect) {
                Spacer(Modifier.height(4.dp))
                Text(
                    text = scoreDoubledMessage,
                    color = Color(0xFF2E7D32),
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
private fun SourcesMenu(sources: List<HTSource>, modifier: Modifier = Modifier) {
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
                val url = sourceUrl(source.page)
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
