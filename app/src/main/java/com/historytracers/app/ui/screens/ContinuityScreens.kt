// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import android.graphics.Paint
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.historytracers.app.data.UserPreferences
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.components.keepButtonsWhole
import com.historytracers.app.ui.components.lessonImage
import com.historytracers.app.ui.features.continuityScreenStringsForLanguage
import com.historytracers.app.ui.theme.OnButtonYellow

/** Section recorded in [com.historytracers.app.data.UserPreferences.completedFillingSpacesSections]. */
const val CONTINUITY_SECTION_ID = "continuity"

private const val SMARTPHONE_GAME_FILE = "a2f0fc1d-12ac-4020-b951-fe6613ff7049"

private const val INTRO_ID = "90c89f06-45c9-4f7b-83b1-db57f5b29467"
private const val FIRST_STEP_ID = "df9c4459-6ac1-4eef-beb0-04581add7e73"
private const val FRACTIONATING_ID = "81218524-2e26-4a11-8cd0-9877a8098030"
private const val SPLITTING_ID = "19858937-38e2-440c-90af-6bddb2c14598"
private const val FILLING_ID = "f99692ea-e8d5-4fe8-891b-6438558c7f32"
private const val TRYING_ID = "dbf9712b-197d-4f81-ba8c-6d1fd83965d3"
private const val THINKING_ID = "bc72619d-6073-42ac-ad75-5b57e960ca2d"
private const val BETWEEN_ID = "a7511e23-a354-4218-bc85-a2993b2a15ed"
private const val CONCLUSION_ID = "e7698a83-5ede-42f5-b93f-83cc43977e02"

private val CONTINUITY_CLASS = FillingSpacesClass(
    smartphoneFile = SMARTPHONE_GAME_FILE,
    sectionId = CONTINUITY_SECTION_ID,
    texts = { language ->
        val strings = continuityScreenStringsForLanguage(language)
        FillingSpacesClassTexts(strings.title, strings.wrongAnswerMessage, strings.scoreDoubledMessage)
    },
    figure = { contentId -> ContinuityFigureFor(contentId) }
)

/** Introduction: the empty spaces between the numbers of a path. */
@Composable
fun ContinuityIntroScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = CONTINUITY_CLASS,
        contentId = INTRO_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigateNext = onNavigateNext
    )
}

/** One whole sheet of paper covers the path, but it is longer than each space. */
@Composable
fun ContinuityFirstStepScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = CONTINUITY_CLASS,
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
fun ContinuityFractionatingScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = CONTINUITY_CLASS,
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
fun ContinuitySplittingScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = CONTINUITY_CLASS,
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
fun ContinuityFillingScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = CONTINUITY_CLASS,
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
fun ContinuityTryingScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = CONTINUITY_CLASS,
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
fun ContinuityThinkingScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = CONTINUITY_CLASS,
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
fun ContinuityBetweenScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = CONTINUITY_CLASS,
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
fun ContinuityConclusionScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateToFillingSpaces: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = CONTINUITY_CLASS,
        contentId = CONCLUSION_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateToFillingSpaces = onNavigateToFillingSpaces
    )
}

private val PaperColor = Color(0xFFADD8E6)
private val PaperBorderColor = Color(0xFF1565C0)
private val HighlightedPaperColor = Color(0xFFFFB74D)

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
private fun ContinuityFigureFor(contentId: String) {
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
 * (0 draws no paper). [spaceLabels] are written in the middle of the spaces between the marks, and
 * [highlightedParts] (from 0) have a different color.
 */
@Composable
internal fun PaperOnPath(
    labels: List<String>,
    parts: Int,
    spaceLabels: List<String> = emptyList(),
    highlightedParts: IntRange = IntRange.EMPTY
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
                drawRect(if (part in highlightedParts) HighlightedPaperColor else PaperColor, topLeft, partSize)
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
        // Marks closer than the widest number would overlap their numbers: write every other one.
        val widestLabel = labels.maxOf { textPaint.measureText(it) }
        val labelEvery = if (step < widestLabel * 1.15f) 2 else 1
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
    val xs = continuityScreenStringsForLanguage(LocalAppLanguage.current)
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
