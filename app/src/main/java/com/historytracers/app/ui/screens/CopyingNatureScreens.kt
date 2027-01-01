// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.historytracers.app.data.UserPreferences
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.components.MountainAndPyramidFigure
import com.historytracers.app.ui.components.lessonImage
import com.historytracers.app.ui.features.copyingNatureScreenStringsForLanguage

/** Section recorded in [com.historytracers.app.data.UserPreferences.completedFillingSpacesSections]. */
const val COPYING_NATURE_SECTION_ID = "copying_nature"

private const val SMARTPHONE_GAME_FILE = "04dc2bd7-3655-4933-a74f-8d051d67e03e"

private const val INTRO_ID = "c0f81014-f12d-4e52-b9fb-ce9a9a6de243"
private const val SMALL_ID = "58a0ca97-0a58-4bbf-8050-a5fd6d539aea"
private const val PIECES_ID = "d0c98046-f3f1-4221-af7f-c144df110388"
private const val TULA_ID = "2e96234c-d3a1-4f47-ac8b-9773f00771cc"
private const val ATHENS_ID = "75c96b83-557a-4c61-9c18-432ab6b816b1"
private const val THINKING_ID = "5c8e93aa-a895-430e-bb47-f683552c669f"
private const val COMPARING_ID = "2538aa6a-7a0c-49b3-9631-d511111578af"
private const val CONCLUSION_ID = "b57f2d1a-d816-482e-8a0c-1372c28825ce"

private val COPYING_NATURE_CLASS = FillingSpacesClass(
    smartphoneFile = SMARTPHONE_GAME_FILE,
    sectionId = COPYING_NATURE_SECTION_ID,
    texts = { language ->
        val strings = copyingNatureScreenStringsForLanguage(language)
        FillingSpacesClassTexts(strings.title, strings.wrongAnswerMessage, strings.scoreDoubledMessage)
    },
    figure = { contentId -> CopyingNatureFigureFor(contentId) }
)

/** Introduction: nature also builds large things from small parts. */
@Composable
fun CopyingNatureIntroScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = COPYING_NATURE_CLASS,
        contentId = INTRO_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigateNext = onNavigateNext
    )
}

/** Everything begins small and grows: the universe, a tree, ourselves. */
@Composable
fun CopyingNatureSmallScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = COPYING_NATURE_CLASS,
        contentId = SMALL_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** First example: two column pieces of Tula that fit together. */
@Composable
fun CopyingNaturePiecesScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = COPYING_NATURE_CLASS,
        contentId = PIECES_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** Second example: the columns of the city of Tula. */
@Composable
fun CopyingNatureTulaScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = COPYING_NATURE_CLASS,
        contentId = TULA_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** Third example: the column pieces of the Parthenon. */
@Composable
fun CopyingNatureAthensScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = COPYING_NATURE_CLASS,
        contentId = ATHENS_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** Yes/No question: could both peoples reach the same idea on their own? */
@Composable
fun CopyingNatureThinkingScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = COPYING_NATURE_CLASS,
        contentId = THINKING_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** The paper of the Continuity class beside both columns. */
@Composable
fun CopyingNatureComparingScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = COPYING_NATURE_CLASS,
        contentId = COMPARING_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** Conclusion: completes the class and returns to its hub. */
@Composable
fun CopyingNatureConclusionScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateToFillingSpaces: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = COPYING_NATURE_CLASS,
        contentId = CONCLUSION_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateToFillingSpaces = onNavigateToFillingSpaces
    )
}

/** Natural height of the figures; [lessonImage] shrinks them when the page is too tall. */
private val FIGURE_HEIGHT = 190.dp

/** Widest figure, so the drawings stay together in landscape. */
private val FIGURE_MAX_WIDTH = 420.dp

private val PaperColor = Color(0xFFADD8E6)
private val PaperBorderColor = Color(0xFF1565C0)
private val TulaStone = Color(0xFFB0A79A)
private val TulaEdge = Color(0xFF5F574C)
private val AthensStone = Color(0xFFF0E2C0)
private val AthensEdge = Color(0xFF9A7B45)
private val GroundColor = Color(0xFF8D6E63)
private val LeafColor = Color(0xFF43A047)
private val LeafShade = Color(0xFF2E7D32)
private val TrunkColor = Color(0xFF6D4C41)

/** Figure of each screen; the examples show photos and the other screens have none. */
@Composable
private fun CopyingNatureFigureFor(contentId: String) {
    when (contentId) {
        INTRO_ID -> MountainAndPyramidFigure(Modifier.lessonImage(FIGURE_HEIGHT).size(FIGURE_HEIGHT))
        SMALL_ID -> GrowingTreeFigure()
        COMPARING_ID -> PaperAndColumnsFigure()
    }
}

@Composable
private fun figureModifier(): Modifier = Modifier
    .widthIn(max = FIGURE_MAX_WIDTH)
    .lessonImage(FIGURE_HEIGHT)
    .fillMaxWidth()
    .height(FIGURE_HEIGHT)

/** The same plant four times: a seed, a sprout, a small tree and a big tree. */
@Composable
private fun GrowingTreeFigure() {
    Canvas(figureModifier()) {
        val ground = size.height * 0.9f
        val unit = minOf(size.height, size.width * 0.55f)
        drawLine(
            color = GroundColor,
            start = Offset(0f, ground),
            end = Offset(size.width, ground),
            strokeWidth = 4.dp.toPx(),
            cap = StrokeCap.Round
        )
        // Seed, lying on the ground.
        drawOval(
            color = TrunkColor,
            topLeft = Offset(size.width * 0.08f - unit * 0.035f, ground - unit * 0.05f),
            size = Size(unit * 0.07f, unit * 0.05f)
        )
        // Sprout with two leaves.
        val sproutX = size.width * 0.24f
        val sproutTop = ground - unit * 0.14f
        drawLine(LeafShade, Offset(sproutX, ground), Offset(sproutX, sproutTop), strokeWidth = unit * 0.02f)
        drawOval(LeafColor, Offset(sproutX - unit * 0.1f, sproutTop - unit * 0.03f), Size(unit * 0.1f, unit * 0.05f))
        drawOval(LeafColor, Offset(sproutX, sproutTop - unit * 0.03f), Size(unit * 0.1f, unit * 0.05f))

        drawTree(size.width * 0.45f, ground, unit * 0.42f)
        drawTree(size.width * 0.78f, ground, unit * 0.86f)
    }
}

private fun DrawScope.drawTree(x: Float, ground: Float, height: Float) {
    val trunkWidth = height * 0.12f
    drawRect(
        color = TrunkColor,
        topLeft = Offset(x - trunkWidth / 2f, ground - height * 0.5f),
        size = Size(trunkWidth, height * 0.5f)
    )
    drawCircle(LeafShade, height * 0.2f, Offset(x - height * 0.17f, ground - height * 0.52f))
    drawCircle(LeafShade, height * 0.2f, Offset(x + height * 0.17f, ground - height * 0.52f))
    drawCircle(LeafColor, height * 0.25f, Offset(x, ground - height * 0.72f))
}

/** The divided paper of the Continuity class, standing beside a column of Tula and one of Athens. */
@Composable
private fun PaperAndColumnsFigure() {
    val xs = copyingNatureScreenStringsForLanguage(LocalAppLanguage.current)
    Column(
        modifier = Modifier.widthIn(max = FIGURE_MAX_WIDTH).fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Canvas(figureModifier()) {
            val ground = size.height - 3.dp.toPx()
            val top = 4.dp.toPx()
            drawStandingPaper(size.width / 6f, top, ground)
            drawTulaColumn(size.width / 2f, top, ground)
            drawAthensColumn(size.width * 5f / 6f, top, ground)
            drawLine(
                color = GroundColor,
                start = Offset(0f, ground),
                end = Offset(size.width, ground),
                strokeWidth = 4.dp.toPx(),
                cap = StrokeCap.Round
            )
        }
        Row(Modifier.fillMaxWidth()) {
            listOf(xs.paper, xs.tula, xs.athens).forEach { label ->
                Text(
                    text = label,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

private fun DrawScope.drawStandingPaper(x: Float, top: Float, ground: Float) {
    val parts = 10
    val width = minOf(52.dp.toPx(), size.width / 5f)
    val partHeight = (ground - top) / parts
    for (part in 0 until parts) {
        val topLeft = Offset(x - width / 2f, top + part * partHeight)
        drawRect(PaperColor, topLeft, Size(width, partHeight))
        drawRect(PaperBorderColor, topLeft, Size(width, partHeight), style = Stroke(1.5.dp.toPx()))
    }
}

/** Cylindrical pieces; the part that sticks out on top would fit into the next piece. */
private fun DrawScope.drawTulaColumn(x: Float, top: Float, ground: Float) {
    val pieces = 4
    val width = minOf(56.dp.toPx(), size.width / 5f)
    val tenonHeight = (ground - top) * 0.07f
    val pieceHeight = (ground - top - tenonHeight) / pieces
    val stroke = Stroke(1.5.dp.toPx())
    val tenon = Offset(x - width * 0.18f, top)
    drawRect(TulaStone, tenon, Size(width * 0.36f, tenonHeight))
    drawRect(TulaEdge, tenon, Size(width * 0.36f, tenonHeight), style = stroke)
    for (piece in 0 until pieces) {
        val topLeft = Offset(x - width / 2f, top + tenonHeight + piece * pieceHeight)
        drawRect(TulaStone, topLeft, Size(width, pieceHeight))
        drawRect(TulaEdge, topLeft, Size(width, pieceHeight), style = stroke)
        // Carved band near the top of each piece.
        val bandY = topLeft.y + pieceHeight * 0.22f
        drawLine(TulaEdge, Offset(topLeft.x, bandY), Offset(topLeft.x + width, bandY), strokeWidth = 1.dp.toPx())
    }
}

/** Fluted pieces below a wider top. */
private fun DrawScope.drawAthensColumn(x: Float, top: Float, ground: Float) {
    val pieces = 6
    val flutes = 5
    val width = minOf(46.dp.toPx(), size.width / 6f)
    val capitalHeight = (ground - top) * 0.08f
    val pieceHeight = (ground - top - capitalHeight) / pieces
    val stroke = Stroke(1.5.dp.toPx())
    val capital = Offset(x - width * 0.65f, top)
    drawRect(AthensStone, capital, Size(width * 1.3f, capitalHeight))
    drawRect(AthensEdge, capital, Size(width * 1.3f, capitalHeight), style = stroke)
    for (piece in 0 until pieces) {
        val topLeft = Offset(x - width / 2f, top + capitalHeight + piece * pieceHeight)
        drawRect(AthensStone, topLeft, Size(width, pieceHeight))
        for (flute in 1..flutes) {
            val fluteX = topLeft.x + flute * width / (flutes + 1)
            drawLine(
                color = AthensEdge.copy(alpha = 0.45f),
                start = Offset(fluteX, topLeft.y),
                end = Offset(fluteX, topLeft.y + pieceHeight),
                strokeWidth = 1.dp.toPx()
            )
        }
        drawRect(AthensEdge, topLeft, Size(width, pieceHeight), style = stroke)
    }
}
