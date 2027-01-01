// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import android.graphics.Paint
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import androidx.compose.material3.MaterialTheme
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.components.lessonImage
import com.historytracers.app.ui.features.myNicknameIsScreenStringsForLanguage

/** Section recorded in [com.historytracers.app.data.UserPreferences.completedFillingSpacesSections]. */
const val MY_NICKNAME_IS_SECTION_ID = "my_nickname_is"

/** Written inside the circle of the class: the symbols of kilo, centi and milli. */
const val MY_NICKNAME_IS_SYMBOL = "k, c, m"

private const val SMARTPHONE_GAME_FILE = "1086bfa3-0856-4996-a953-5d891b442cdb"

private const val INTRO_ID = "c2886aee-d1cd-44da-824d-dcd7c48b8be5"
private const val TOGETHER_ID = "a5c5cfb6-cd80-4c31-8d6a-414cbe3b69ff"
private const val LARGE_ID = "490fbe3f-4199-453f-8170-3ed7b257ac92"
private const val SMALL_ID = "3daf4125-fb9f-4b9d-867e-909902ee7bf0"
private const val RULER_ID = "12ecbaff-6054-43d7-9565-731bd5174e3b"
private const val THINKING_ID = "4180547a-71cb-41d7-ba75-cf747d115883"
private const val KITCHEN_ID = "a8e4ffef-1a1f-4e50-8c8b-033baaf4df73"
private const val ALONE_ID = "03718835-88bd-4900-ad55-c315363d31ff"
private const val CONCLUSION_ID = "25153dc3-16f2-478a-ab6f-ea76b632c46b"

private val MY_NICKNAME_IS_CLASS = FillingSpacesClass(
    smartphoneFile = SMARTPHONE_GAME_FILE,
    sectionId = MY_NICKNAME_IS_SECTION_ID,
    texts = { language ->
        val strings = myNicknameIsScreenStringsForLanguage(language)
        FillingSpacesClassTexts(strings.title, strings.wrongAnswerMessage, strings.scoreDoubledMessage)
    },
    figure = { contentId -> MyNicknameIsFigureFor(contentId) }
)

/** Introduction: some numbers have a nickname too. */
@Composable
fun MyNicknameIsIntroScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = MY_NICKNAME_IS_CLASS,
        contentId = INTRO_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigateNext = onNavigateNext
    )
}

/** A nickname goes before another word: kilo and gram make kilogram. */
@Composable
fun MyNicknameIsTogetherScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = MY_NICKNAME_IS_CLASS,
        contentId = TOGETHER_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** Kilo and mega. */
@Composable
fun MyNicknameIsLargeScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = MY_NICKNAME_IS_CLASS,
        contentId = LARGE_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** Deci, centi, milli and micro. */
@Composable
fun MyNicknameIsSmallScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = MY_NICKNAME_IS_CLASS,
        contentId = SMALL_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** Centimeters and millimeters on a ruler. */
@Composable
fun MyNicknameIsRulerScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = MY_NICKNAME_IS_CLASS,
        contentId = RULER_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** Yes/No question: are 500 milliliters half of a liter? */
@Composable
fun MyNicknameIsThinkingScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = MY_NICKNAME_IS_CLASS,
        contentId = THINKING_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** Answer: a jar of 1 liter filled up to the middle. */
@Composable
fun MyNicknameIsKitchenScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = MY_NICKNAME_IS_CLASS,
        contentId = KITCHEN_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** "One kilo": the nickname used without the other word. */
@Composable
fun MyNicknameIsAloneScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = MY_NICKNAME_IS_CLASS,
        contentId = ALONE_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** Conclusion: completes the class and returns to its hub. */
@Composable
fun MyNicknameIsConclusionScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateToFillingSpaces: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = MY_NICKNAME_IS_CLASS,
        contentId = CONCLUSION_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateToFillingSpaces = onNavigateToFillingSpaces
    )
}

/** Natural heights of the figures; [lessonImage] shrinks the jar when the page is too tall. */
private val RULER_HEIGHT = 110.dp
private val JAR_HEIGHT = 220.dp

private val RULER_MAX_WIDTH = 480.dp
private val JAR_MAX_WIDTH = 320.dp

private const val RULER_CENTIMETERS = 5
private const val MILLIMETERS_PER_CENTIMETER = 10

private val RulerColor = Color(0xFFFFF3C4)
private val RulerEdgeColor = Color(0xFF8D6E63)
private val RulerTextColor = Color(0xFF212121)
private val CentimeterColor = Color(0xFFFFB74D)
private val MillimeterColor = Color(0xFF2E7D32)
private val WaterColor = Color(0xFF90CAF9)
private val JarEdgeColor = Color(0xFF1565C0)

/** Figure of each screen; the question and the conclusion have none. */
@Composable
private fun MyNicknameIsFigureFor(contentId: String) {
    val xs = myNicknameIsScreenStringsForLanguage(LocalAppLanguage.current)
    val nicknamesHeader = listOf(xs.numberHeader, xs.nameHeader, xs.nicknameHeader)
    val nicknamesWeights = listOf(1.1f, 1.3f, 0.9f)
    when (contentId) {
        INTRO_ID -> NameTag(greeting = xs.title, name = "______", number = xs.oneThousand)
        TOGETHER_ID -> NamesTable(
            header = listOf(xs.nicknameHeader, xs.wordHeader, xs.togetherHeader),
            rows = xs.joinedWords,
            numberColumns = setOf(0),
            weights = listOf(1f, 1f, 1.3f)
        )
        LARGE_ID -> NamesTable(nicknamesHeader, xs.largeNicknames, setOf(0), nicknamesWeights)
        SMALL_ID -> NamesTable(nicknamesHeader, xs.smallNicknames, setOf(0), nicknamesWeights)
        RULER_ID -> RulerFigure()
        KITCHEN_ID -> JarFigure(full = xs.fullJar, half = xs.halfJar)
        ALONE_ID -> NamesTable(
            header = listOf(xs.wordHeader, xs.meaningHeader),
            rows = xs.kiloMeanings,
            numberColumns = setOf(0)
        )
    }
}

/** A piece of ruler with one centimeter (from 0 to 1) and one millimeter (after 3) colored. */
@Composable
private fun RulerFigure() {
    val textPaint = remember {
        Paint().apply {
            textAlign = Paint.Align.CENTER
            isAntiAlias = true
        }
    }
    Canvas(
        modifier = Modifier
            .padding(top = 8.dp)
            .widthIn(max = RULER_MAX_WIDTH)
            .fillMaxWidth()
            .height(RULER_HEIGHT)
    ) {
        val margin = 14.dp.toPx()
        val centimeter = (size.width - 2 * margin) / RULER_CENTIMETERS
        val millimeter = centimeter / MILLIMETERS_PER_CENTIMETER
        val markHeight = size.height * 0.5f

        drawRoundRect(RulerColor, cornerRadius = CornerRadius(6.dp.toPx()))
        drawRect(CentimeterColor, Offset(margin, 0f), Size(centimeter, markHeight))
        drawRect(MillimeterColor, Offset(margin + 3 * centimeter, 0f), Size(millimeter, markHeight))
        drawRoundRect(
            RulerEdgeColor,
            cornerRadius = CornerRadius(6.dp.toPx()),
            style = Stroke(2.dp.toPx())
        )

        textPaint.color = RulerTextColor.toArgb()
        textPaint.textSize = 18.dp.toPx()
        for (mark in 0..RULER_CENTIMETERS * MILLIMETERS_PER_CENTIMETER) {
            val x = margin + mark * millimeter
            val wholeCentimeter = mark % MILLIMETERS_PER_CENTIMETER == 0
            val length = when {
                wholeCentimeter -> markHeight
                mark % (MILLIMETERS_PER_CENTIMETER / 2) == 0 -> markHeight * 0.75f
                else -> markHeight * 0.5f
            }
            drawLine(
                color = RulerTextColor,
                start = Offset(x, 0f),
                end = Offset(x, length),
                strokeWidth = (if (wholeCentimeter) 2.dp else 1.dp).toPx()
            )
            if (wholeCentimeter) {
                drawContext.canvas.nativeCanvas.drawText(
                    "${mark / MILLIMETERS_PER_CENTIMETER}", x, markHeight + 24.dp.toPx(), textPaint
                )
            }
        }
        textPaint.textSize = 14.dp.toPx()
        drawContext.canvas.nativeCanvas.drawText(
            "cm", margin + centimeter / 2, markHeight + 24.dp.toPx(), textPaint
        )
    }
}

/** A jar of 1 liter with water up to the middle; [full] and [half] are written beside their marks. */
@Composable
private fun JarFigure(full: String, half: String) {
    val textColor = MaterialTheme.colorScheme.onSurface
    val textPaint = remember { Paint().apply { isAntiAlias = true } }
    Canvas(
        modifier = Modifier
            .padding(top = 8.dp)
            .widthIn(max = JAR_MAX_WIDTH)
            .lessonImage(JAR_HEIGHT)
            .fillMaxWidth()
            .height(JAR_HEIGHT)
    ) {
        val stroke = 3.dp.toPx()
        val left = size.width * 0.12f
        val jarWidth = size.width * 0.42f
        val right = left + jarWidth
        val bottom = size.height - stroke
        val top = size.height * 0.12f
        val middle = (top + bottom) / 2

        drawRect(WaterColor, Offset(left, middle), Size(jarWidth, bottom - middle))
        // Open at the top.
        drawLine(JarEdgeColor, Offset(left, 0f), Offset(left, bottom), stroke)
        drawLine(JarEdgeColor, Offset(right, 0f), Offset(right, bottom), stroke)
        drawLine(JarEdgeColor, Offset(left - stroke / 2, bottom), Offset(right + stroke / 2, bottom), stroke)

        textPaint.color = textColor.toArgb()
        textPaint.textSize = 18.dp.toPx()
        val center = (textPaint.ascent() + textPaint.descent()) / 2
        listOf(top to full, middle to half).forEach { (y, label) ->
            drawLine(textColor, Offset(right - jarWidth * 0.3f, y), Offset(right + 10.dp.toPx(), y), 2.dp.toPx())
            drawContext.canvas.nativeCanvas.drawText(label, right + 16.dp.toPx(), y - center, textPaint)
        }
    }
}
