// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Book
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.SubcomposeAsyncImage
import com.historytracers.app.data.ContentRepository
import com.historytracers.app.data.ContentResult
import com.historytracers.app.data.UserPreferences
import com.historytracers.app.ui.LocalAppCalendar
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.LocalUiStrings
import com.historytracers.app.ui.components.AutoSizeTitleText
import com.historytracers.app.ui.components.DateUtils
import com.historytracers.app.ui.components.HtmlRenderer
import com.historytracers.app.ui.components.LessonFooterSpacer
import com.historytracers.app.ui.components.LessonFrame
import com.historytracers.app.ui.components.LessonNavRow
import com.historytracers.app.ui.components.MarkdownText
import com.historytracers.app.ui.components.ScreenAudioButton
import com.historytracers.app.ui.components.ScreenBackButton
import com.historytracers.app.ui.components.keepButtonsWhole
import com.historytracers.app.ui.components.lessonImage
import com.historytracers.app.ui.components.resolveImageSource
import com.historytracers.app.ui.components.safeOpenUri
import com.historytracers.app.ui.features.SourceLevel
import com.historytracers.app.ui.features.SourceStep
import com.historytracers.app.ui.features.literatureAndFactsScreenStringsForLanguage
import com.historytracers.app.ui.features.sourcesGameStringsForLanguage
import com.historytracers.app.ui.theme.ButtonYellow
import com.historytracers.app.ui.theme.OnButtonYellow
import com.historytracers.common.HTDate
import com.historytracers.common.HTSource
import com.historytracers.common.SMGameContent
import com.historytracers.common.SMGameFile
import kotlin.random.Random
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.withContext

/**
 * One game that compares sources. [smartphoneFile] is the lesson JSON
 * (common/src/smartphone/{lang}/<id>.json) with the introduction, the rules, what the sources say
 * in each level and the last screen ([endId]); [levels] has the questions. [sectionId] is
 * recorded in [UserPreferences.completedLiteratureAndFactsSections] when a game is finished.
 * [minKinds] is the minimum number of levels of each kind in one game. A class made only of text
 * screens has no levels, and [endId] is its conclusion.
 */
internal class SourcesGame(
    val smartphoneFile: String,
    val endId: String,
    val sectionId: String,
    val title: (language: String) -> String,
    val levels: (language: String) -> List<SourceLevel>,
    val minKinds: List<Pair<String, Int>> = SG_MIN_KINDS
)

private const val SG_ORIGIN = "https://www.historytracers.org/"

private val SG_IMG_SRC_REGEX = Regex("""<img[^>]*src\s*=\s*"([^"]+)"""")

/** Levels drawn in each game, as in the web game (ht_sources_game.js). */
private const val SG_LEVELS_PER_GAME = 5

/** Points of a question answered on the first try; half of it after a wrong answer. */
private const val SG_QUESTION_SCORE = 2

/** Points for reaching the end of a game, as in the last screen of a lesson. */
private const val SG_END_SCORE = 1

/**
 * Minimum number of levels of each kind in one game. "primary": two primary sources disagree;
 * "book": a later book is compared with the primary sources; "validate": the reader decides
 * whether a source is primary for a fact; "wish": the reader looks for the wishes of the author.
 * A game only uses the kinds that exist in its pool.
 */
private val SG_MIN_KINDS = listOf("primary" to 1, "book" to 2, "validate" to 2, "wish" to 2)

/** One game: the drawn levels (indexes of the pool) and the option order of every question. */
private class SourcesGameDraw(val levels: List<Int>, val optionOrders: List<List<List<Int>>>)

/**
 * Draws one game from [pool], like the web game: first the minimum of every kind, then the rest
 * at random, keeping the order of the pool. The positions of the right answers come from
 * balanced bags, so in one game the right answer is shown about the same number of times in each
 * place. The same [seed] always gives the same game, so rotating the phone keeps it.
 */
private fun sgDrawGame(pool: List<SourceLevel>, minKinds: List<Pair<String, Int>>, seed: Long): SourcesGameDraw {
    val random = Random(seed)
    val chosen = mutableSetOf<Int>()
    for ((kind, minimum) in minKinds) {
        chosen += pool.indices.filter { pool[it].kind == kind }.shuffled(random).take(minimum)
    }
    chosen += (pool.indices - chosen).shuffled(random).take((SG_LEVELS_PER_GAME - chosen.size).coerceAtLeast(0))
    val levels = chosen.sorted()

    val bags = mutableMapOf<Int, MutableList<Int>>()
    val orders = levels.map { level ->
        pool[level].steps.map { step ->
            val total = step.options.size
            val bag = bags.getOrPut(total) { mutableListOf() }
            if (bag.isEmpty()) bag += (0 until total).shuffled(random)
            val position = bag.removeAt(bag.lastIndex)
            val order = (0 until total).filter { it != step.answer }.shuffled(random).toMutableList()
            order.add(position, step.answer)
            order.toList()
        }
    }
    return SourcesGameDraw(levels, orders)
}

/** Text with *italic* names, as written in the level strings. */
private fun sgStyled(text: String): AnnotatedString = buildAnnotatedString {
    text.split("*").forEachIndexed { index, part ->
        if (index % 2 == 1) withStyle(SpanStyle(fontStyle = FontStyle.Italic)) { append(part) } else append(part)
    }
}

/** The levels and the last screen of one game. */
@Composable
internal fun SourcesGamePlayScreen(
    lesson: SourcesGame,
    currentScore: Int,
    onScoreChanged: (Int) -> Unit,
    onNavigateBack: () -> Unit,
    onNavigatePrev: () -> Unit,
    onNavigateToLiteratureAndFacts: () -> Unit
) {
    BackHandler { onNavigateBack() }
    val s = LocalUiStrings.current
    val language = LocalAppLanguage.current
    val xs = sourcesGameStringsForLanguage(language)
    val pool = lesson.levels(language)
    val context = LocalContext.current
    val repo = remember { ContentRepository(context) }
    val preferences = remember { UserPreferences(context) }
    var file by remember { mutableStateOf<SMGameFile?>(null) }
    var error by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(language) {
        file = null
        error = null
        when (val result = repo.loadAndParse("$language/${lesson.smartphoneFile}")) {
            is ContentResult.SMGame -> file = result.data
            is ContentResult.Error -> error = result.message
            else -> error = s.common.unsupportedContentType
        }
    }

    var seed by rememberSaveable { mutableLongStateOf(System.nanoTime()) }
    var levelIndex by rememberSaveable { mutableIntStateOf(0) }
    var stepIndex by rememberSaveable { mutableIntStateOf(0) }
    var firstTryCount by rememberSaveable { mutableIntStateOf(0) }
    // Options tapped in the current question, in order; the last one is explained.
    var tapped by rememberSaveable { mutableStateOf(listOf<Int>()) }
    var finished by rememberSaveable { mutableStateOf(false) }

    // The draw depends only on the structure of the levels, which is the same in every language.
    val game = remember(seed) { sgDrawGame(pool, lesson.minKinds, seed) }
    val level = pool[game.levels[levelIndex]]
    val step = level.steps[stepIndex]
    val solved = step.answer in tapped
    val totalQuestions = game.levels.sumOf { pool[it].steps.size }
    val contentId = if (finished) lesson.endId else level.contentId
    val content = file?.content?.firstOrNull { it.id == contentId }

    val latestScore by rememberUpdatedState(currentScore)
    var lastEmittedScore by remember { mutableIntStateOf(currentScore) }

    fun award(points: Int) {
        if (points <= 0) return
        val total = maxOf(latestScore, lastEmittedScore) + points
        lastEmittedScore = total
        onScoreChanged(total)
    }

    fun answer(option: Int) {
        if (solved || option in tapped) return
        if (option == step.answer) {
            if (tapped.isEmpty()) firstTryCount++
            award(if (tapped.isEmpty()) SG_QUESTION_SCORE else SG_QUESTION_SCORE / 2)
        }
        tapped = tapped + option
    }

    fun next() {
        if (!solved) return
        when {
            stepIndex < level.steps.lastIndex -> stepIndex++
            levelIndex < game.levels.lastIndex -> {
                stepIndex = 0
                levelIndex++
            }
            else -> {
                finished = true
                award(SG_END_SCORE)
            }
        }
        tapped = emptyList()
    }

    fun playAgain() {
        seed = System.nanoTime()
        levelIndex = 0
        stepIndex = 0
        firstTryCount = 0
        tapped = emptyList()
        finished = false
    }

    LaunchedEffect(finished) {
        if (finished) {
            // NonCancellable: leaving right away must not drop the completion or the streak.
            withContext(NonCancellable) {
                preferences.completeLiteratureAndFactsSection(lesson.sectionId)
            }
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        SourcesGameTopBar(lesson = lesson, contentId = contentId, onNavigateBack = onNavigateBack)

        when {
            file == null && error == null -> Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
            content == null -> Text(
                text = "${s.common.error}: ${error ?: s.common.unsupportedContentType}",
                modifier = Modifier.padding(16.dp)
            )
            else -> LessonFrame {
                // Every question starts at the top; an answer brings its explanation into view.
                LaunchedEffect(levelIndex, stepIndex, finished) { lessonScrollState.scrollTo(0) }
                LaunchedEffect(tapped) {
                    if (tapped.isNotEmpty()) lessonScrollState.animateScrollTo(lessonScrollState.maxValue)
                }
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(lessonScrollState)
                        .heightIn(min = viewportHeight)
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    if (finished) {
                        Text(text = "🏅", fontSize = 64.sp)
                        SourcesGameTexts(content)
                        Text(
                            text = xs.firstTryScore.format(firstTryCount, totalQuestions),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(24.dp))
                        Spacer(Modifier.weight(1f))
                        LessonNavRow {
                            FilledTonalButton(onClick = { playAgain() }, colors = sgGreenButtonColors()) {
                                Text(xs.playAgain, fontWeight = FontWeight.Bold)
                            }
                            FilledTonalButton(onClick = onNavigateToLiteratureAndFacts, colors = sgGreenButtonColors()) {
                                Text(
                                    literatureAndFactsScreenStringsForLanguage(language).title,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    } else {
                        Text(
                            text = xs.levelProgress.format(levelIndex + 1, game.levels.size) + " - " +
                                xs.questionProgress.format(stepIndex + 1, level.steps.size),
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(8.dp))
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                            border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
                                SourcesGameTexts(content)
                            }
                        }
                        Spacer(Modifier.height(12.dp))
                        // The question, the answers and the explanations use the same dates as the
                        // clues, in the selected calendar.
                        val dates = content.text?.firstOrNull()?.fillDates
                        Text(
                            text = sgStyled(sgResolveDates(step.question, dates)),
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(Modifier.height(8.dp))
                        game.optionOrders[levelIndex][stepIndex].forEach { option ->
                            SourcesGameOption(
                                text = sgResolveDates(step.options[option].text, dates),
                                right = option == step.answer && solved,
                                wrong = option != step.answer && option in tapped,
                                enabled = !solved && option !in tapped,
                                onClick = { answer(option) }
                            )
                            Spacer(Modifier.height(8.dp))
                        }
                        SourcesGameFeedback(
                            step = step,
                            shown = tapped.lastOrNull(),
                            dates = dates
                        )
                        Spacer(Modifier.height(16.dp))
                        Spacer(Modifier.weight(1f))
                        LessonNavRow {
                            if (levelIndex == 0 && stepIndex == 0) {
                                FilledTonalButton(onClick = onNavigatePrev, colors = sgGreenButtonColors()) {
                                    Icon(
                                        Icons.AutoMirrored.Filled.ArrowBack,
                                        contentDescription = null,
                                        modifier = Modifier.size(24.dp)
                                    )
                                    Spacer(Modifier.width(8.dp))
                                    Text(s.common.previous, fontWeight = FontWeight.Bold)
                                }
                            }
                            // Its place is always reserved; it works after the right answer.
                            FilledTonalButton(
                                onClick = { next() },
                                enabled = solved,
                                colors = sgGreenButtonColors()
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
                    LessonFooterSpacer()
                }

                SourcesGameBottomRow(
                    content = content,
                    modifier = Modifier.lessonFooter(Alignment.BottomStart)
                )
            }
        }
    }
}

@Composable
private fun sgGreenButtonColors() = ButtonDefaults.filledTonalButtonColors(
    containerColor = Color(0xFF4CAF50),
    contentColor = Color.White
)

/** One answer: green once it is the right one, red and disabled after a wrong tap. */
@Composable
private fun SourcesGameOption(
    text: String,
    right: Boolean,
    wrong: Boolean,
    enabled: Boolean,
    onClick: () -> Unit
) {
    val container = when {
        right -> Color(0xFF4CAF50)
        wrong -> Color(0xFFF8D7DA)
        else -> ButtonYellow
    }
    val contentColor = when {
        right -> Color.White
        wrong -> Color(0xFF842029)
        else -> OnButtonYellow
    }
    Button(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = container,
            contentColor = contentColor,
            disabledContainerColor = container,
            disabledContentColor = contentColor
        ),
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = sgStyled(text),
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

/**
 * Explanation of the last tapped option ([shown]). Every explanation of the question is laid out
 * invisibly, so the slot is always as tall as the longest one and showing it never moves the page.
 */
@Composable
private fun SourcesGameFeedback(step: SourceStep, shown: Int?, dates: List<HTDate>?) {
    Box(modifier = Modifier.fillMaxWidth()) {
        step.options.forEach { option ->
            SourcesGameFeedbackText(sgResolveDates(option.why, dates), true, Modifier.alpha(0f).clearAndSetSemantics {})
        }
        if (shown != null) {
            SourcesGameFeedbackText(
                text = sgResolveDates(step.options[shown].why, dates),
                right = shown == step.answer,
                modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite }
            )
        }
    }
}

@Composable
private fun SourcesGameFeedbackText(text: String, right: Boolean, modifier: Modifier = Modifier) {
    Text(
        text = sgStyled(text),
        style = MaterialTheme.typography.bodyMedium,
        fontWeight = FontWeight.Bold,
        color = if (right) Color(0xFF155724) else Color(0xFF7A4A00),
        modifier = modifier
            .fillMaxWidth()
            .background(if (right) Color(0xFFD4EDDA) else Color(0xFFFFF3CD), RoundedCornerShape(8.dp))
            .padding(horizontal = 12.dp, vertical = 8.dp)
    )
}

/**
 * A text screen of the lesson: the introduction (image or yes/no question), the rules, or the
 * conclusion of a class without a game, which records the class and returns to the hub when
 * [onNavigateToLiteratureAndFacts] is set.
 */
@Composable
internal fun SourcesGameTextScreen(
    lesson: SourcesGame,
    contentId: String,
    currentScore: Int,
    onScoreChanged: (Int) -> Unit,
    onNavigateBack: () -> Unit,
    onNavigatePrev: (() -> Unit)? = null,
    onNavigateNext: (() -> Unit)? = null,
    onNavigateToLiteratureAndFacts: (() -> Unit)? = null
) {
    BackHandler { onNavigateBack() }
    val s = LocalUiStrings.current
    val language = LocalAppLanguage.current
    val context = LocalContext.current
    val repo = remember { ContentRepository(context) }
    val preferences = remember { UserPreferences(context) }
    var game by remember { mutableStateOf<SMGameFile?>(null) }
    var error by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(language) {
        game = null
        error = null
        when (val result = repo.loadAndParse("$language/${lesson.smartphoneFile}")) {
            is ContentResult.SMGame -> game = result.data
            is ContentResult.Error -> error = result.message
            else -> error = s.common.unsupportedContentType
        }
    }

    val content = game?.content?.firstOrNull { it.id == contentId }

    val latestScore by rememberUpdatedState(currentScore)
    // Last total this screen emitted: two awards in a row (before a recomposition
    // updates latestScore) still add up, and an external score increase is kept.
    var lastEmittedScore by remember { mutableIntStateOf(currentScore) }

    fun award(points: Int) {
        if (points <= 0) return
        val total = maxOf(latestScore, lastEmittedScore) + points
        lastEmittedScore = total
        onScoreChanged(total)
    }

    // Local one-shot guard: a later visit awards the points again.
    var arrivalHandled by remember(contentId) { mutableStateOf(false) }

    LaunchedEffect(content) {
        val node = content
        if (node != null && !arrivalHandled) {
            arrivalHandled = true
            award(node.score)
            if (onNavigateToLiteratureAndFacts != null) {
                // NonCancellable: leaving right away must not drop the completion or the streak.
                withContext(NonCancellable) {
                    preferences.completeLiteratureAndFactsSection(lesson.sectionId)
                }
            }
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        SourcesGameTopBar(lesson = lesson, contentId = contentId, onNavigateBack = onNavigateBack)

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
            // The page scrolls in the area above the Sources/smile row; that row has its own
            // strip below it, so it never covers any text or button, scrolled or not.
            else -> LessonFrame {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(lessonScrollState)
                        .heightIn(min = viewportHeight)
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    SourcesGameTexts(content)
                    if (content.answer != null) {
                        SourcesGameAnswerSection(
                            content = content,
                            onAnswered = { points -> award(points) }
                        )
                    }
                    Spacer(Modifier.height(24.dp))
                    // Short screens: the free space goes above the buttons, so Previous/Next always
                    // sit right above the Sources menu at the bottom, as in the other lessons.
                    Spacer(Modifier.weight(1f))

                    SourcesGameNavigation(
                        onNavigatePrev = onNavigatePrev,
                        onNavigateNext = onNavigateNext,
                        onNavigateToLiteratureAndFacts = onNavigateToLiteratureAndFacts
                    )

                    Spacer(Modifier.height(8.dp))
                }

                SourcesGameBottomRow(
                    content = content,
                    modifier = Modifier.lessonFooter(Alignment.BottomStart)
                )
            }
        }
    }
}

/** Yes/No buttons of a question screen; the result is shown once, below the question. */
@Composable
private fun SourcesGameAnswerSection(
    content: SMGameContent,
    onAnswered: (Int) -> Unit
) {
    val s = LocalUiStrings.current
    val xs = sourcesGameStringsForLanguage(LocalAppLanguage.current)
    var selected by remember { mutableStateOf<String?>(null) }
    var awarded by remember { mutableStateOf(false) }
    val correctAnswer = content.answer?.toString()?.lowercase()

    fun submit(answer: String) {
        if (awarded) return
        selected = answer
        awarded = true
        onAnswered(if (answer == correctAnswer) content.score else content.score / 2)
    }

    Spacer(Modifier.height(12.dp))

    val answer = selected
    if (answer == null) {
        val green = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF4CAF50),
            contentColor = Color.White
        )
        Row(
            modifier = Modifier.keepButtonsWhole(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(onClick = { submit("yes") }, colors = green) { Text(s.common.yes) }
            Button(onClick = { submit("no") }, colors = green) { Text(s.common.no) }
        }
    } else {
        val isCorrect = answer == correctAnswer
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            Text(
                text = if (isCorrect) "🎉 ${s.common.correct} 🎉" else xs.wrongAnswerMessage,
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

@Composable
private fun SourcesGameTopBar(lesson: SourcesGame, contentId: String, onNavigateBack: () -> Unit) {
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
                text = lesson.title(LocalAppLanguage.current),
                modifier = Modifier.padding(start = 8.dp).weight(1f)
            )
            ScreenAudioButton(
                lessonId = lesson.smartphoneFile,
                contentId = contentId
            )
        }
    }
}

@Composable
private fun ColumnScope.SourcesGameTexts(content: SMGameContent) {
    content.text?.forEach { text ->
        if (text == null) return@forEach
        val value = sgResolveDates(text.text ?: "", text.fillDates)
        val imageUrl = SG_IMG_SRC_REGEX.find(value)?.groupValues?.get(1)
        when {
            text.format?.contains("markdown") == true -> MarkdownText(text = value, modifier = Modifier.fillMaxWidth())
            imageUrl != null -> SourcesGameImage(url = imageUrl, imgDesc = text.imgdesc)
            text.format?.contains("html") == true -> HtmlRenderer(html = value)
            else -> Text(text = value)
        }
        Spacer(Modifier.height(8.dp))
    }
}

/** Replaces every `<htdateN>` with the date converted to the calendar selected in settings. */
@Composable
private fun sgResolveDates(text: String, dates: List<HTDate>?): String {
    if (!text.contains("<htdate")) return text
    val common = LocalUiStrings.current.common
    val calendar = LocalAppCalendar.current
    var result = text
    DateUtils.formatDate(dates, calendar, common)?.forEachIndexed { index, formatted ->
        result = result.replace("<htdate$index>", formatted)
    }
    return result
}

/** The image never takes more than 40% of the screen height, so the buttons stay visible. */
@Composable
private fun SourcesGameImage(url: String, imgDesc: String?) {
    val s = LocalUiStrings.current
    val maxHeight = (LocalConfiguration.current.screenHeightDp * 0.4f).dp
    SubcomposeAsyncImage(
        model = resolveImageSource(url),
        contentDescription = imgDesc?.trim('*'),
        modifier = Modifier
            .fillMaxWidth()
            .lessonImage(maxHeight)
            .padding(vertical = 8.dp),
        contentScale = ContentScale.Fit,
        loading = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 96.dp),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        },
        error = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 96.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = s.common.imageOfflineMessage,
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center
                )
            }
        }
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SourcesGameNavigation(
    onNavigatePrev: (() -> Unit)?,
    onNavigateNext: (() -> Unit)?,
    onNavigateToLiteratureAndFacts: (() -> Unit)?
) {
    val s = LocalUiStrings.current
    val hub = literatureAndFactsScreenStringsForLanguage(LocalAppLanguage.current)
    val green = ButtonDefaults.filledTonalButtonColors(
        containerColor = Color(0xFF4CAF50),
        contentColor = Color.White
    )
    LessonNavRow {
        if (onNavigatePrev != null) {
            FilledTonalButton(onClick = onNavigatePrev, colors = green) {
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
            FilledTonalButton(onClick = onNavigateNext, colors = green) {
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
    if (onNavigateToLiteratureAndFacts != null) {
        Spacer(Modifier.height(12.dp))
        FilledTonalButton(
            onClick = onNavigateToLiteratureAndFacts,
            modifier = Modifier.keepButtonsWhole(),
            colors = green
        ) {
            Text(hub.title, fontWeight = FontWeight.Bold)
        }
    }
}

/** Sources menu on the left and the smile on the right, below the buttons. */
@Composable
private fun SourcesGameBottomRow(content: SMGameContent, modifier: Modifier = Modifier) {
    // Opaque like the page, so text scrolling under the fixed Sources/smile row never mixes with it.
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
            .padding(start = 4.dp, end = 4.dp, bottom = 4.dp)
    ) {
        content.sourceMenu?.takeIf { it.isNotEmpty() }?.let { sources ->
            SourcesGameSourcesMenu(
                sources = sources,
                modifier = Modifier.align(Alignment.BottomStart)
            )
        }
        if (content.smile.isNotEmpty()) {
            Text(
                text = sgSmileEmoji(content.smile),
                fontSize = 40.sp,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(bottom = 4.dp, end = 4.dp)
            )
        }
    }
}

private fun sgSmileEmoji(smile: String): String = when (smile) {
    "thinking", "think" -> "🤔"
    "happy" -> "😊"
    "nerd" -> "🤓"
    "shocking", "surprise" -> "😲"
    "party" -> "🥳"
    "inlove", "loving" -> "😍"
    else -> "😊"
}

private fun sgSourceUrl(page: String): String =
    if (page.startsWith("index.html")) SG_ORIGIN + page else page

@Composable
private fun SourcesGameSourcesMenu(sources: List<HTSource>, modifier: Modifier = Modifier) {
    val s = LocalUiStrings.current
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current
    var showSourcesMenu by remember { mutableStateOf(false) }
    var activeSource by remember { mutableStateOf<HTSource?>(null) }

    Box(modifier = modifier) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .clickable { showSourcesMenu = true }
                .padding(4.dp)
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
            onDismissRequest = {
                activeSource = null
                showSourcesMenu = false
            }
        ) {
            activeSource?.let { source ->
                val url = sgSourceUrl(source.page)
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
