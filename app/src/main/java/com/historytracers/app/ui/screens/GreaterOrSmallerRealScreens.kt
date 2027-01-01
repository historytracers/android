// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.historytracers.app.data.ContentRepository
import com.historytracers.app.data.ContentResult
import com.historytracers.app.data.UserPreferences
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.LocalUiStrings
import com.historytracers.app.ui.components.GameSuccessColor
import com.historytracers.app.ui.components.LessonFooterSpacer
import com.historytracers.app.ui.components.LessonFrame
import com.historytracers.app.ui.components.LessonNavRow
import com.historytracers.app.ui.components.MarkdownText
import com.historytracers.app.ui.components.ReservedMessage
import com.historytracers.app.ui.features.fillingSpacesScreenStringsForLanguage
import com.historytracers.app.ui.features.greaterOrSmallerRealScreenStringsForLanguage
import com.historytracers.app.ui.theme.ButtonYellow
import com.historytracers.app.ui.theme.OnButtonYellow
import com.historytracers.common.SMGameContent
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.DecimalFormatSymbols
import java.text.NumberFormat
import java.util.Locale
import kotlin.random.Random

/** Section recorded in [com.historytracers.app.data.UserPreferences.completedFillingSpacesSections]. */
const val GREATER_OR_SMALLER_REAL_SECTION_ID = "greater_or_smaller_real"

private const val SMARTPHONE_GAME_FILE = "c13b96c3-525c-42ac-8958-4c1bca1d40c1"

private const val RULES_ID = "e76dc60d-b5c1-4974-84db-a845a536c843"
private const val GAME_ID = "ac4338de-f461-4736-9b76-be4c6915c257"

private const val FIRST_LEVEL = 1
private const val LAST_LEVEL = 4

/** Points of each level, awarded once per level in a game. */
private const val LEVEL_SCORE = 2

private val GREATER_OR_SMALLER_REAL_CLASS = FillingSpacesClass(
    smartphoneFile = SMARTPHONE_GAME_FILE,
    sectionId = GREATER_OR_SMALLER_REAL_SECTION_ID,
    // No yes/no question in this class, so there are no answer messages.
    texts = { language ->
        FillingSpacesClassTexts(greaterOrSmallerRealScreenStringsForLanguage(language).title, "", "")
    },
    figure = {}
)

/** Rules of the game and what each level compares. */
@Composable
fun GreaterOrSmallerRealRulesScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = GREATER_OR_SMALLER_REAL_CLASS,
        contentId = RULES_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigateNext = onNavigateNext
    )
}

/**
 * Two different numbers for [level], stored in tenths: comparing integers, no rounding can change
 * an answer. Level 1 has integers from 0 to 9; level 2, the same integer part with different
 * decimals; level 3, any numbers below 100; level 4, a number below 10 and another above 1 million.
 */
private fun randomPair(level: Int): Pair<Int, Int> = when (level) {
    1 -> differentPair { Random.nextInt(10) * 10 }
    2 -> {
        val whole = Random.nextInt(10) * 10
        differentPair { whole + Random.nextInt(10) }
    }
    3 -> differentPair { Random.nextInt(1_000) }
    else -> {
        val small = Random.nextInt(100)
        val big = Random.nextInt(10_000_000, 100_000_000)
        if (Random.nextBoolean()) small to big else big to small
    }
}

private fun differentPair(draw: () -> Int): Pair<Int, Int> {
    val first = draw()
    var second = draw()
    while (second == first) second = draw()
    return first to second
}

/** [tenths] written with the separators of [language]; level 1 shows integers, without decimals. */
private fun formatTenths(tenths: Int, level: Int, language: String): String {
    val locale = Locale.forLanguageTag(language)
    val whole = NumberFormat.getIntegerInstance(locale).format(tenths / 10)
    if (level == FIRST_LEVEL) return whole
    return "$whole${DecimalFormatSymbols.getInstance(locale).decimalSeparator}${tenths % 10}"
}

/** The game: are A and B in order? The class is completed when the last level is won. */
@Composable
fun GreaterOrSmallerRealGameScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateToFillingSpaces: () -> Unit = {}
) {
    val s = LocalUiStrings.current
    val language = LocalAppLanguage.current
    val xs = greaterOrSmallerRealScreenStringsForLanguage(language)
    val hub = fillingSpacesScreenStringsForLanguage(language)
    val context = LocalContext.current
    val repo = remember { ContentRepository(context) }
    val preferences = remember { UserPreferences(context) }
    val scope = rememberCoroutineScope()
    var content by remember { mutableStateOf<SMGameContent?>(null) }
    var error by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(language) {
        content = null
        error = null
        when (val result = repo.loadAndParse("$language/$SMARTPHONE_GAME_FILE")) {
            is ContentResult.SMGame -> {
                content = result.data.content?.firstOrNull { it.id == GAME_ID }
                if (content == null) error = s.common.unsupportedContentType
            }
            is ContentResult.Error -> error = result.message
            else -> error = s.common.unsupportedContentType
        }
    }

    // Saved, so turning the phone keeps the exercise.
    var level by rememberSaveable { mutableIntStateOf(FIRST_LEVEL) }
    var pair by rememberSaveable { mutableStateOf(randomPair(FIRST_LEVEL)) }
    var answered by rememberSaveable { mutableStateOf(false) }
    var wasCorrect by rememberSaveable { mutableStateOf(false) }
    var levelRewarded by rememberSaveable { mutableStateOf(false) }
    var arrivalHandled by rememberSaveable { mutableStateOf(false) }

    val latestScore by rememberUpdatedState(currentScore)
    var lastEmittedScore by remember { mutableIntStateOf(currentScore) }

    fun award(points: Int) {
        if (points <= 0) return
        val total = maxOf(latestScore, lastEmittedScore) + points
        lastEmittedScore = total
        onScoreChanged(total)
    }

    LaunchedEffect(content) {
        val node = content
        if (node != null && !arrivalHandled) {
            arrivalHandled = true
            award(node.score)
        }
    }

    fun newExercise() {
        pair = randomPair(level)
        answered = false
        wasCorrect = false
    }

    fun startLevel(newLevel: Int) {
        level = newLevel
        levelRewarded = false
        newExercise()
    }

    fun answer(inOrder: Boolean) {
        if (answered) return
        answered = true
        wasCorrect = inOrder == (pair.second > pair.first)
        // Once per level: "New Exercise" in the same level cannot add more points.
        if (wasCorrect && !levelRewarded) {
            levelRewarded = true
            award(LEVEL_SCORE)
            if (level == LAST_LEVEL) {
                scope.launch {
                    // Leaving right away must not drop the completion or the streak.
                    withContext(NonCancellable) {
                        preferences.completeFillingSpacesSection(GREATER_OR_SMALLER_REAL_SECTION_ID)
                    }
                }
            }
        }
    }

    val isLastLevel = level == LAST_LEVEL
    val big = formatTenths(maxOf(pair.first, pair.second), level, language)
    val small = formatTenths(minOf(pair.first, pair.second), level, language)
    val correctMessage =
        if (isLastLevel) xs.correctMuch.format(big, small) + "\n" + xs.finalCongratulations
        else xs.correct.format(big, small)
    val wrongMessage = (if (isLastLevel) xs.wrongMuch else xs.wrong).format(big, small)

    Column(modifier = Modifier.fillMaxSize()) {
        FillingSpacesClassTopBar(
            title = xs.title,
            lessonId = SMARTPHONE_GAME_FILE,
            contentId = GAME_ID,
            onNavigateBack = onNavigateBack
        )

        LessonFrame {
            val node = content
            if (node == null) {
                if (error == null) {
                    CircularProgressIndicator(Modifier.align(Alignment.Center))
                } else {
                    Text(text = "${s.common.error}: $error", modifier = Modifier.padding(16.dp))
                }
                return@LessonFrame
            }
            // Small phones: less space between the parts, so the whole game fits.
            val compact = viewportHeight < 520.dp
            val gap = if (compact) 4.dp else 16.dp
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(lessonScrollState)
                    .heightIn(min = viewportHeight)
                    .padding(start = 16.dp, top = if (compact) 8.dp else 16.dp, end = 16.dp, bottom = if (compact) 0.dp else 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Full width, so a short text also starts at the left margin.
                Column(Modifier.fillMaxWidth()) {
                    node.text?.forEach { MarkdownText(text = it.text ?: "") }
                }
                Spacer(Modifier.height(gap))
                Text(
                    text = xs.level.format(level, LAST_LEVEL),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(Modifier.height(gap))
                ComparedNumbers(
                    left = formatTenths(pair.first, level, language),
                    right = formatTenths(pair.second, level, language),
                    symbol = if (isLastLevel) "\u226A" else "<"
                )
                Spacer(Modifier.height(gap))
                // After the answer, the explanation takes the place of the two answer buttons. The
                // slot is always as tall as the largest of them, so nothing moves.
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    ReservedMessage(
                        text = if (!answered) null else if (wasCorrect) correctMessage else wrongMessage,
                        reserved = listOf(correctMessage, wrongMessage),
                        modifier = Modifier.heightIn(min = 48.dp),
                        color = if (wasCorrect) GameSuccessColor else MaterialTheme.colorScheme.error,
                        textModifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite }
                    )
                    if (!answered) {
                        LessonNavRow(spacing = 12.dp) {
                            GameButton(xs.inOrder) { answer(true) }
                            GameButton(xs.notInOrder) { answer(false) }
                        }
                    }
                }
                Spacer(Modifier.height(gap))
                LessonNavRow(spacing = 12.dp) {
                    GameButton(
                        text = "\uD83C\uDFB2 ${s.common.newExercise}",
                        containerColor = ButtonYellow,
                        contentColor = OnButtonYellow,
                        onClick = { newExercise() }
                    )
                    // Its place is always reserved; it works after a correct answer.
                    GameButton(
                        text = if (isLastLevel) xs.playAgain else s.common.nextLevel,
                        enabled = answered && wasCorrect
                    ) { startLevel(if (isLastLevel) FIRST_LEVEL else level + 1) }
                }
                Spacer(Modifier.height(gap))
                Spacer(Modifier.weight(1f))
                LessonNavRow(spacing = 12.dp) {
                    FilledTonalButton(
                        onClick = onNavigatePrev,
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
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
                    GameButton(hub.title, onClick = onNavigateToFillingSpaces)
                }
                LessonFooterSpacer()
            }

            node.sourceMenu?.takeIf { it.isNotEmpty() }?.let { sources ->
                FillingSpacesSourcesMenu(
                    sources = sources,
                    modifier = Modifier.lessonFooter(Alignment.BottomStart)
                )
            }
        }
    }
}

@Composable
private fun GameButton(
    text: String,
    enabled: Boolean = true,
    containerColor: Color = Color(0xFF4CAF50),
    contentColor: Color = Color.White,
    onClick: () -> Unit
) {
    FilledTonalButton(
        onClick = onClick,
        enabled = enabled,
        colors = ButtonDefaults.filledTonalButtonColors(
            containerColor = containerColor,
            contentColor = contentColor
        ),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(text, fontWeight = FontWeight.Bold)
    }
}

private val CARD_PADDING = 12.dp
private val SYMBOL_WIDTH = 44.dp

/** Cards A and B with the symbol between them, in one line: long numbers use smaller digits. */
@Composable
private fun ComparedNumbers(left: String, right: String, symbol: String) {
    BoxWithConstraints(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
        // A bold digit is a little narrower than 0.62 of its height.
        val fitting = (maxWidth - CARD_PADDING * 4 - SYMBOL_WIDTH) / ((left.length + right.length) * 0.62f)
        Row(verticalAlignment = Alignment.CenterVertically) {
            NumberCard(label = "A", value = left, largestText = fitting)
            Box(modifier = Modifier.width(SYMBOL_WIDTH), contentAlignment = Alignment.Center) {
                Text(
                    text = symbol,
                    fontSize = with(LocalDensity.current) { 28.dp.toSp() },
                    fontWeight = FontWeight.Bold
                )
            }
            NumberCard(label = "B", value = right, largestText = fitting)
        }
    }
}

@Composable
private fun NumberCard(label: String, value: String, largestText: Dp) {
    val style = MaterialTheme.typography.headlineMedium
    val fontSize = with(LocalDensity.current) { minOf(style.fontSize.toDp(), largestText).toSp() }
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.secondaryContainer,
        tonalElevation = 2.dp
    ) {
        Column(
            modifier = Modifier
                .widthIn(min = 72.dp)
                .padding(horizontal = CARD_PADDING, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
            Text(
                text = value,
                style = style,
                fontSize = fontSize,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                softWrap = false,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
        }
    }
}
