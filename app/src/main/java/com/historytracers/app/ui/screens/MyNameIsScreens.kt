// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.components.lessonImage
import com.historytracers.app.ui.features.myNameIsScreenStringsForLanguage

/** Section recorded in [com.historytracers.app.data.UserPreferences.completedFillingSpacesSections]. */
const val MY_NAME_IS_SECTION_ID = "my_name_is"

/** Written inside the circle of the class: a name that is not complete yet. */
const val MY_NAME_IS_SYMBOL = "M_____"

private const val SMARTPHONE_GAME_FILE = "0b241abe-7801-40ef-868d-78eb4a71993f"

private const val INTRO_ID = "1fc56e4a-ca05-4495-a9f5-5a38071ba040"
private const val WHY_ID = "c0376089-dce5-4095-9b0c-02cbe92db6c7"
private const val KNOWN_ID = "62aa42e7-64a8-4a9a-b5b1-3ac64e354e1a"
private const val NEW_NAMES_ID = "72baa4a7-17e6-4860-b7dd-6a0889030c3d"
private const val TENTH_ID = "8f6b565e-73cc-4c07-abbd-b235c070c5e6"
private const val THINKING_ID = "d352052e-357e-47ba-915c-2b35ff6a3f63"
private const val HUNDREDTH_ID = "549c8d10-84a1-40ca-8414-dd3f12df3886"
private const val CONCLUSION_ID = "eb0a18c5-7850-443a-b64a-f1206d3e5534"

private val MY_NAME_IS_CLASS = FillingSpacesClass(
    smartphoneFile = SMARTPHONE_GAME_FILE,
    sectionId = MY_NAME_IS_SECTION_ID,
    texts = { language ->
        val strings = myNameIsScreenStringsForLanguage(language)
        FillingSpacesClassTexts(strings.title, strings.wrongAnswerMessage, strings.scoreDoubledMessage)
    },
    figure = { contentId -> MyNameIsFigureFor(contentId) }
)

/** Introduction: the new numbers were learned without names. */
@Composable
fun MyNameIsIntroScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = MY_NAME_IS_CLASS,
        contentId = INTRO_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigateNext = onNavigateNext
    )
}

/** Names make people, objects and numbers easier to remember. */
@Composable
fun MyNameIsWhyScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = MY_NAME_IS_CLASS,
        contentId = WHY_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** The names of the numbers we count with. */
@Composable
fun MyNameIsKnownScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = MY_NAME_IS_CLASS,
        contentId = KNOWN_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** The names of the new numbers, beside the integers they come from. */
@Composable
fun MyNameIsNewNamesScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = MY_NAME_IS_CLASS,
        contentId = NEW_NAMES_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** One tenth and three tenths on the path from 0 to 1. */
@Composable
fun MyNameIsTenthScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = MY_NAME_IS_CLASS,
        contentId = TENTH_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** Yes/No question: is one hundredth smaller than one tenth? */
@Composable
fun MyNameIsThinkingScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = MY_NAME_IS_CLASS,
        contentId = THINKING_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** Answer: a tenth and a hundredth of the same square. */
@Composable
fun MyNameIsHundredthScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = MY_NAME_IS_CLASS,
        contentId = HUNDREDTH_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** Conclusion: completes the class and returns to its hub. */
@Composable
fun MyNameIsConclusionScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateToFillingSpaces: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = MY_NAME_IS_CLASS,
        contentId = CONCLUSION_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateToFillingSpaces = onNavigateToFillingSpaces
    )
}

/** Natural height of the square; [lessonImage] shrinks it when the page is too tall. */
private val SQUARE_SIZE = 260.dp

/** Widest figure, so the tables do not become too wide in landscape. */
private val FIGURE_MAX_WIDTH = 480.dp

/** Space around the text of a table cell. */
private val CELL_PADDING = 4.dp

private val FigureTextColor = Color(0xFF212121)
private val TableBorderColor = Color(0xFF9E9E9E)
private val TableHeaderColor = Color(0xFFD3D3D3)
private val TableNumberColor = Color(0xFFADD8E6)
private val SquareColor = Color(0xFFADD8E6)
private val SquareLineColor = Color(0xFF1565C0)
private val TenthColor = Color(0xFFFFB74D)
private val HundredthColor = Color(0xFF2E7D32)

/** Figure of each screen; the question and the conclusion have none. */
@Composable
private fun MyNameIsFigureFor(contentId: String) {
    val xs = myNameIsScreenStringsForLanguage(LocalAppLanguage.current)
    when (contentId) {
        INTRO_ID -> NameTag(greeting = xs.title, name = "______", number = xs.newNumbers.first())
        WHY_ID -> NameTag(greeting = xs.title, name = xs.oneMillion, number = xs.countingNumbers.last())
        KNOWN_ID -> NamesTable(
            header = listOf(xs.numberHeader, xs.nameHeader),
            rows = (listOf("1") + xs.countingNumbers).zip(listOf(xs.one) + xs.countingNames) { number, name ->
                listOf(number, name)
            },
            numberColumns = setOf(0)
        )
        NEW_NAMES_ID -> NamesTable(
            header = listOf(xs.countingHeader, xs.newHeader),
            rows = xs.countingNumbers.indices.map { i ->
                listOf(
                    "${xs.countingNumbers[i]}\n${xs.countingNames[i]}",
                    "${xs.newNumbers[i]}\n${xs.newNames[i]}"
                )
            },
            numberColumns = setOf(0)
        )
        TENTH_ID -> PaperOnPath(
            labels = decimalLabels(0, xs.decimalSeparator),
            parts = 10,
            highlightedParts = 0..2
        )
        HUNDREDTH_ID -> TenthAndHundredthSquare()
    }
}

/** A name tag, as the ones people wear when they meet, for a number. */
@Composable
internal fun NameTag(greeting: String, name: String, number: String) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = Color.White,
        contentColor = FigureTextColor,
        border = BorderStroke(2.dp, SquareLineColor),
        modifier = Modifier.padding(top = 8.dp).widthIn(max = 300.dp).fillMaxWidth()
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = greeting,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().background(SquareLineColor).padding(8.dp)
            )
            Text(
                text = name,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(start = 8.dp, top = 12.dp, end = 8.dp)
            )
            Text(
                text = number,
                style = MaterialTheme.typography.headlineSmall,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(start = 8.dp, top = 4.dp, end = 8.dp, bottom = 12.dp)
            )
        }
    }
}

/** A table whose columns share the width of the screen; [numberColumns] have the color of the paper. */
@Composable
internal fun NamesTable(
    header: List<String>,
    rows: List<List<String>>,
    numberColumns: Set<Int>,
    weights: List<Float> = header.map { 1f }
) {
    BoxWithConstraints(
        modifier = Modifier
            .padding(top = 8.dp)
            .widthIn(max = FIGURE_MAX_WIDTH)
            .fillMaxWidth()
    ) {
        // Large system fonts on a small phone: the text shrinks just enough to keep words whole.
        val style = MaterialTheme.typography.bodyMedium
        val fitting = header.indices.minOf { column ->
            val longestWord = (rows + listOf(header)).maxOf { row ->
                row[column].split(' ', '\n').maxOf { it.length }
            }
            (maxWidth * (weights[column] / weights.sum()) - CELL_PADDING * 2) / (longestWord * 0.62f)
        }
        val fontSize = with(LocalDensity.current) { minOf(style.fontSize.toDp(), fitting).toSp() }
        Column(modifier = Modifier.fillMaxWidth().border(1.dp, TableBorderColor)) {
            NamesTableRow(header, weights, fontSize, bold = true) { TableHeaderColor }
            rows.forEach { row ->
                NamesTableRow(row, weights, fontSize, bold = false) { column ->
                    if (column in numberColumns) TableNumberColor else Color.White
                }
            }
        }
    }
}

@Composable
private fun NamesTableRow(
    cells: List<String>,
    weights: List<Float>,
    fontSize: TextUnit,
    bold: Boolean,
    color: (column: Int) -> Color
) {
    Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
        cells.forEachIndexed { column, cell ->
            Box(
                modifier = Modifier
                    .weight(weights[column])
                    .fillMaxHeight()
                    .background(color(column))
                    .border(0.5.dp, TableBorderColor)
                    .padding(CELL_PADDING),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = cell,
                    style = MaterialTheme.typography.bodyMedium,
                    fontSize = fontSize,
                    fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal,
                    color = FigureTextColor,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

/** A square split into 100 equal parts, with one column (a tenth) and one part (a hundredth) colored. */
@Composable
private fun TenthAndHundredthSquare() {
    Canvas(
        modifier = Modifier
            .padding(top = 8.dp)
            .lessonImage(SQUARE_SIZE)
            .aspectRatio(1f, matchHeightConstraintsFirst = true)
    ) {
        val parts = 10
        val side = size.width / parts
        drawRect(SquareColor)
        drawRect(TenthColor, size = Size(side, size.height))
        drawRect(HundredthColor, topLeft = Offset(side * 5, side * 4), size = Size(side, side))
        for (line in 1 until parts) {
            val at = line * side
            drawLine(SquareLineColor, Offset(at, 0f), Offset(at, size.height), strokeWidth = 1.dp.toPx())
            drawLine(SquareLineColor, Offset(0f, at), Offset(size.width, at), strokeWidth = 1.dp.toPx())
        }
        drawRect(SquareLineColor, style = Stroke(2.5.dp.toPx()))
    }
}
