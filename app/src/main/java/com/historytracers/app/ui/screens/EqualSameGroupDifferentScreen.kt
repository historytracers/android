// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import com.historytracers.app.ui.components.ScreenBackButton
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.historytracers.app.R
import com.historytracers.app.data.ContentRepository
import com.historytracers.app.data.ContentResult
import com.historytracers.app.data.UserPreferences
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.LocalUiStrings
import com.historytracers.app.ui.components.AutoSizeTitleText
import com.historytracers.app.ui.components.MarkdownText
import com.historytracers.app.ui.components.ScreenAudioButton
import com.historytracers.app.ui.features.equalSameGroupDifferentScreenStringsForLanguage
import com.historytracers.app.ui.features.hubTitleStringsForLanguage
import com.historytracers.app.ui.theme.ButtonYellow
import com.historytracers.app.ui.theme.OnButtonYellow
import kotlinx.coroutines.launch
import kotlin.random.Random
import com.historytracers.app.ui.components.keepButtonsWhole
import com.historytracers.app.ui.components.safeOpenUri
import com.historytracers.app.ui.components.LessonFrame
import com.historytracers.app.ui.components.LessonFooterSpacer
import androidx.compose.foundation.layout.heightIn
import com.historytracers.app.ui.components.LessonNavRow
import com.historytracers.app.ui.components.GameSuccessColor
import com.historytracers.app.ui.components.ReservedMessage
import com.historytracers.app.ui.features.EqualSameGroupDifferentScreenStrings

private const val TOTAL_LEVELS = 7
private const val QUESTIONS_PER_LEVEL = 3
private const val EQUAL_SAME_GROUP_FILE = "efa51ad9-1093-490f-be3b-90055ceb4024"
private const val EQUAL_SAME_GROUP_CONTENT_ID = "4aaa94e6-1118-44e4-9189-08871a3b83b3"

private val compColors = listOf(
    Color(0xFF66cc90),
    Color(0xFF87ceeb),
    Color(0xFFFFB6C1),
    Color(0xFFFFD700),
    Color(0xFFDDA0DD),
    Color(0xFFFFA500),
    Color(0xFF98FB98),
)

private enum class Answer { EQUAL, GROUP, NEITHER }

private sealed class GameItem {
    data class Number(val value: Int) : GameItem()
    data class Maya(val value: Int) : GameItem()
    data class Circle(val color: Color) : GameItem()
    data class Square(val color: Color) : GameItem()
    data object Egypt : GameItem()
    data object Meso : GameItem()
    data object Pyramid : GameItem()
}

private data class Question(
    val left: GameItem,
    val right: GameItem,
    val answer: Answer,
)

private fun randomColor(): Color = compColors[Random.nextInt(compColors.size)]

private fun randomValue(level: Int): Int = when {
    level <= 1 -> Random.nextInt(0, 10)
    level == 2 -> Random.nextInt(10, 1000001)
    else -> Random.nextInt(1, 20)
}

private fun makeItem(level: Int, value: Int): GameItem =
    if (level <= 2) GameItem.Number(value) else GameItem.Maya(value)

private fun makeMixedItem(type: String): GameItem {
    if (type == "number") return GameItem.Number(Random.nextInt(0, 10))
    val color = randomColor()
    return if (type == "circle") GameItem.Circle(color) else GameItem.Square(color)
}

private fun buildMixedPair(answer: Answer): Pair<GameItem, GameItem> {
    val shapes = listOf("circle", "square")
    return when (answer) {
        Answer.NEITHER -> {
            val r = shapes[Random.nextInt(shapes.size)]
            makeMixedItem("number") to makeMixedItem(r)
        }
        Answer.GROUP -> {
            if (Random.nextInt(0, 3) == 2) {
                val s = randomColor()
                GameItem.Circle(s) to GameItem.Square(s)
            } else {
                val o = shapes[Random.nextInt(shapes.size)]
                val i = makeMixedItem(o)
                val baseColor = when (i) {
                    is GameItem.Circle -> i.color
                    is GameItem.Square -> i.color
                    else -> Color.Unspecified
                }
                var n = randomColor()
                while (n == baseColor) n = randomColor()
                val right = if (o == "circle") GameItem.Circle(n) else GameItem.Square(n)
                i to right
            }
        }
        Answer.EQUAL -> {
            val c = shapes[Random.nextInt(shapes.size)]
            val a = makeMixedItem(c)
            val clone = when (a) {
                is GameItem.Circle -> GameItem.Circle(a.color)
                is GameItem.Square -> GameItem.Square(a.color)
                else -> a
            }
            a to clone
        }
    }
}

private fun buildPair(level: Int, answer: Answer): Question {
    if (level <= 3) {
        return if (answer == Answer.EQUAL) {
            val v = randomValue(level)
            Question(makeItem(level, v), makeItem(level, v), answer)
        } else {
            val n = randomValue(level)
            var s = randomValue(level)
            while (s == n) s = randomValue(level)
            Question(makeItem(level, n), makeItem(level, s), answer)
        }
    }
    val pair = buildMixedPair(answer)
    return Question(pair.first, pair.second, answer)
}

private fun answerOptions(level: Int): List<Answer> = when {
    level <= 3 -> listOf(Answer.EQUAL, Answer.NEITHER)
    level <= 6 -> listOf(Answer.EQUAL, Answer.GROUP, Answer.NEITHER)
    else -> listOf(Answer.GROUP, Answer.NEITHER)
}

private fun isValidSequence(seq: List<Answer>): Boolean {
    for (i in 2 until seq.size) {
        if (seq[i] == seq[i - 1] && seq[i] == seq[i - 2]) return false
    }
    return true
}

private fun generateSequence(level: Int): List<Answer> {
    val s = answerOptions(level)
    val r = QUESTIONS_PER_LEVEL
    var n = emptyList<Answer>()
    var attempts = 0
    do {
        val t = s.toMutableList()
        while (t.size < r) t.add(s[Random.nextInt(s.size)])
        t.shuffle()
        n = t
        attempts++
    } while (!isValidSequence(n) && attempts < 200)
    if (!isValidSequence(n)) {
        n = (0 until r).map { s[it % s.size] }
    }
    return n
}

private fun buildPyramidScenario(scenario: String): Question = when (scenario) {
    "egypt_pyramid" -> Question(GameItem.Egypt, GameItem.Pyramid, Answer.GROUP)
    "meso_pyramid" -> Question(GameItem.Meso, GameItem.Pyramid, Answer.NEITHER)
    else -> Question(GameItem.Meso, GameItem.Egypt, Answer.NEITHER)
}

private fun maybeSwap(q: Question): Question =
    if (Random.nextInt(0, 2) == 0) q else q.copy(left = q.right, right = q.left)

private fun buildLevelQuestions(level: Int): List<Question> {
    if (level >= 7) {
        val scenarios = listOf("egypt_pyramid", "meso_pyramid", "meso_egypt").shuffled()
        return scenarios.map { maybeSwap(buildPyramidScenario(it)) }
    }
    return generateSequence(level).map { answer ->
        maybeSwap(buildPair(level, answer))
    }
}

/** Tells why the answer of the question is right, so the player learns from every comparison. */
private fun reasonFor(q: Question, xs: EqualSameGroupDifferentScreenStrings): String {
    val items = listOf(q.left, q.right)
    return when {
        q.answer == Answer.EQUAL -> xs.equalReason
        GameItem.Meso in items && GameItem.Egypt in items -> xs.witzEgyptReason
        GameItem.Meso in items -> xs.witzPyramidReason
        GameItem.Egypt in items -> xs.egyptPyramidReason
        q.answer == Answer.GROUP ->
            if (q.left::class == q.right::class) xs.sameShapeReason else xs.circleSquareReason
        items.any { it is GameItem.Circle || it is GameItem.Square } -> xs.numberFigureReason
        else -> xs.numbersReason
    }
}

@Composable
private fun CompFigure(item: GameItem, height: Dp, modifier: Modifier = Modifier) {
    val inner = (height - 12.dp).coerceAtMost(64.dp)
    Box(
        modifier = modifier
            .size(width = 110.dp, height = height)
            .background(Color.White, RoundedCornerShape(12.dp))
            .border(2.dp, Color(0xFF444444), RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center
    ) {
        when (item) {
            is GameItem.Number -> Text(
                text = item.value.toString(),
                fontSize = if (item.value >= 100000) 18.sp else 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF5A3F2C),
                textAlign = TextAlign.Center
            )
            is GameItem.Maya -> MayaNumber(item.value, Modifier.size(inner))
            is GameItem.Circle -> Box(
                Modifier
                    .size(inner)
                    .background(item.color, CircleShape)
            )
            is GameItem.Square -> Box(
                Modifier
                    .size(inner)
                    .background(item.color, RoundedCornerShape(8.dp))
            )
            GameItem.Egypt -> Icon(
                painterResource(R.drawable.ic_egypt_pyramid),
                contentDescription = null,
                modifier = Modifier.size(inner),
                tint = Color.Unspecified
            )
            GameItem.Meso -> Icon(
                painterResource(R.drawable.ic_meso_witz),
                contentDescription = null,
                modifier = Modifier.size(inner),
                tint = Color.Unspecified
            )
            GameItem.Pyramid -> Icon(
                painterResource(R.drawable.ic_pyramid),
                contentDescription = null,
                modifier = Modifier.size(inner),
                tint = Color.Unspecified
            )
        }
    }
}

@Composable
private fun MayaNumber(value: Int, modifier: Modifier = Modifier) {
    val ink = Color(0xFF5A3F2C)
    if (value == 0) {
        Image(
            painter = painterResource(R.drawable.ic_maya_zero_shell),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            colorFilter = ColorFilter.tint(ink),
            modifier = modifier
        )
        return
    }
    Canvas(modifier = modifier) {
        val dotRadius = size.minDimension * 0.07f
        val gap = size.height * 0.06f
        val barWidth = 4 * dotRadius * 2f + 3 * gap
        val barHeight = size.height * 0.14f
        val bars = value / 5
        val dots = value % 5
        val barsHeight = if (bars > 0) bars * barHeight + (bars - 1) * gap else 0f
        val dotsHeight = if (dots > 0) dotRadius * 2f + gap else 0f
        val contentHeight = barsHeight + dotsHeight
        var y = size.height - size.height * 0.05f - contentHeight
        if (dots > 0) {
            val totalWidth = dots * dotRadius * 2f + (dots - 1) * gap
            var x = center.x - totalWidth / 2f + dotRadius
            repeat(dots) {
                drawCircle(color = ink, radius = dotRadius, center = Offset(x, y + dotRadius))
                x += dotRadius * 2f + gap
            }
            y += dotRadius * 2f + gap
        }
        repeat(bars) {
            drawRoundRect(
                color = ink,
                topLeft = Offset(center.x - barWidth / 2f, y),
                size = Size(barWidth, barHeight),
                cornerRadius = androidx.compose.ui.geometry.CornerRadius(barHeight / 2f)
            )
            y += barHeight + gap
        }
    }
}

@Composable
fun EqualSameGroupDifferentIntroScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    val s = LocalUiStrings.current
    val xs = equalSameGroupDifferentScreenStringsForLanguage(LocalAppLanguage.current)
    val language = LocalAppLanguage.current
    val context = LocalContext.current
    val repo = remember { ContentRepository(context) }

    var instructionText by remember { mutableStateOf<String?>(null) }
    var contentId by remember { mutableStateOf<String?>(null) }
    var contentScore by remember { mutableIntStateOf(0) }
    var error by remember { mutableStateOf<String?>(null) }
    var loading by remember { mutableStateOf(true) }
    var arrivalHandled by remember { mutableStateOf(false) }
    val latestCurrentScore by rememberUpdatedState(currentScore)

    LaunchedEffect(language) {
        loading = true
        error = null
        instructionText = null
        contentId = null
        contentScore = 0
        when (val result = repo.loadAndParse("$language/$EQUAL_SAME_GROUP_FILE")) {
            is ContentResult.SMGame -> {
                val content = result.data.content
                    ?.firstOrNull { it.id == EQUAL_SAME_GROUP_CONTENT_ID }
                instructionText = content?.text?.firstOrNull()?.text
                contentId = content?.id
                contentScore = content?.score ?: 0
            }
            is ContentResult.Error -> error = result.message
            else -> error = s.common.unsupportedContentType
        }
        loading = false
    }

    LaunchedEffect(contentId) {
        if (contentId != null && !arrivalHandled) {
            arrivalHandled = true
            if (contentScore > 0) {
                onScoreChanged(latestCurrentScore + contentScore)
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
                contentId?.let { id ->
                    ScreenAudioButton(
                        lessonId = EQUAL_SAME_GROUP_FILE,
                        contentId = id
                    )
                }
            }
        }

        LessonFrame {
            when {
                loading -> Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
                error != null -> Text(
                    text = "${s.common.error}: $error",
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
                    MarkdownText(
                        text = instructionText.orEmpty(),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.height(24.dp))

                    Spacer(Modifier.weight(1f))
                    LessonNavRow {
                        FilledTonalButton(
                            onClick = onNavigateNext,
                            colors = ButtonDefaults.filledTonalButtonColors(
                                containerColor = Color(0xFF4CAF50),
                                contentColor = Color.White
                            )
                        ) {
                            Text(
                                text = s.common.next,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.width(8.dp))
                            Icon(
                                Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }

                    LessonFooterSpacer()
                }
            }

            Text(
                text = "\uD83E\uDD13",
                fontSize = 40.sp,
                modifier = Modifier
                    .lessonFooter(Alignment.BottomEnd)
                    .padding(bottom = 8.dp, end = 8.dp)
            )

            GameSourcesMenu(Modifier.lessonFooter(Alignment.BottomStart))
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun EqualSameGroupDifferentScreen(
    onNavigateBack: () -> Unit = {},
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateToIAmNotLikeYou: (() -> Unit)? = null
) {
    val s = LocalUiStrings.current
    val xs = equalSameGroupDifferentScreenStringsForLanguage(LocalAppLanguage.current)
    val hts = hubTitleStringsForLanguage(LocalAppLanguage.current)
    val context = LocalContext.current
    val preferences = remember { UserPreferences(context) }
    val scope = rememberCoroutineScope()

    var level by remember { mutableIntStateOf(1) }
    var questions by remember { mutableStateOf(buildLevelQuestions(1)) }
    var qIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var answering by remember { mutableStateOf(false) }
    var showCorrect by remember { mutableStateOf(false) }
    var showWrong by remember { mutableStateOf(false) }
    var levelFinished by remember { mutableStateOf(false) }
    var gameFinished by remember { mutableStateOf(false) }

    fun loadLevel(newLevel: Int) {
        level = newLevel
        questions = buildLevelQuestions(newLevel)
        qIndex = 0
        score = 0
        answering = false
        showCorrect = false
        showWrong = false
        levelFinished = false
        gameFinished = false
    }

    fun nextQuestion() {
        showCorrect = false
        showWrong = false
        if (qIndex < questions.lastIndex) {
            qIndex++
            answering = false
        } else if (level >= TOTAL_LEVELS) {
            gameFinished = true
        } else {
            levelFinished = true
        }
    }

    fun answer(choice: Answer) {
        if (answering) return
        if (choice == questions[qIndex].answer) {
            answering = true
            score++
            onScoreChanged(currentScore + 2)
            showWrong = false
            showCorrect = true
            if (level >= TOTAL_LEVELS && qIndex == questions.lastIndex) {
                scope.launch {
                    preferences.recordLessonCompletion()
                    preferences.markIAmNotLikeYouSectionCompleted("equal_same_group_or_different")
                }
            }
        } else {
            // The hint stays on the screen until the player chooses again.
            showWrong = true
        }
    }

    val levelOptions = answerOptions(level)
    val currentQuestion = questions[qIndex]
    val buttonsEnabled = !answering
    val correctMessages = questions.map { "${s.common.correct} ${reasonFor(it, xs)}" }
    val hint = if (level <= 3) xs.wrongNumbersMessage else xs.wrongMessage
    val finishedMessage = if (level >= TOTAL_LEVELS) xs.gameCompleteMessage else xs.levelCompleteMessage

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
            }
        }

        LessonFrame {
            // On short screens the figures and the gaps shrink, so the buttons stay visible.
            val compact = viewportHeight < 520.dp
            val figureHeight = if (compact) 56.dp else 110.dp
            val gap = if (compact) 4.dp else 16.dp
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(lessonScrollState)
                    .heightIn(min = viewportHeight),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Top
            ) {
                Spacer(Modifier.height(8.dp))

                Text(
                    text = xs.levelProgressFormat.format(s.common.level, level, xs.levelNames[level - 1]),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF5A3F2C),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 24.dp)
                )

                Spacer(Modifier.height(gap))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(24.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CompFigure(currentQuestion.left, figureHeight)
                    CompFigure(currentQuestion.right, figureHeight)
                }

                Spacer(Modifier.height(gap))

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = xs.questionProgressFormat.format(xs.questionWord, qIndex + 1, xs.ofWord, questions.size),
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF5A3F2C)
                    )
                    Text(
                        text = xs.scoreProgressFormat.format(s.common.score, score, questions.size),
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF5A3F2C)
                    )
                }

                Spacer(Modifier.height(gap))

                LessonNavRow {
                    if (Answer.EQUAL in levelOptions) {
                        Button(
                            onClick = { answer(Answer.EQUAL) },
                            enabled = buttonsEnabled,
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFFB9F6CA),
                                contentColor = Color(0xFF2E241F),
                                disabledContainerColor = Color(0xFFB9F6CA).copy(alpha = 0.55f),
                                disabledContentColor = Color(0xFF2E241F).copy(alpha = 0.55f)
                            )
                        ) {
                            Text(xs.equal, fontWeight = FontWeight.Bold)
                        }
                    }
                    if (Answer.GROUP in levelOptions) {
                        Button(
                            onClick = { answer(Answer.GROUP) },
                            enabled = buttonsEnabled,
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFFFFF9C4),
                                contentColor = Color(0xFF2E241F),
                                disabledContainerColor = Color(0xFFFFF9C4).copy(alpha = 0.55f),
                                disabledContentColor = Color(0xFF2E241F).copy(alpha = 0.55f)
                            )
                        ) {
                            Text(xs.sameGroup, fontWeight = FontWeight.Bold)
                        }
                    }
                    if (Answer.NEITHER in levelOptions) {
                        Button(
                            onClick = { answer(Answer.NEITHER) },
                            enabled = buttonsEnabled,
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFFFFCDD2),
                                contentColor = Color(0xFF2E241F),
                                disabledContainerColor = Color(0xFFFFCDD2).copy(alpha = 0.55f),
                                disabledContentColor = Color(0xFF2E241F).copy(alpha = 0.55f)
                            )
                        ) {
                            Text(xs.neither, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                Spacer(Modifier.height(gap))

                ReservedMessage(
                    text = when {
                        showCorrect -> correctMessages[qIndex]
                        showWrong -> hint
                        levelFinished || gameFinished -> finishedMessage
                        else -> null
                    },
                    reserved = correctMessages + hint + finishedMessage,
                    color = when {
                        showWrong -> Color(0xFFC62828)
                        levelFinished || gameFinished -> Color(0xFF8A6500)
                        else -> GameSuccessColor
                    },
                    contentAlignment = Alignment.TopCenter
                )

                Spacer(Modifier.height(gap))
                Spacer(Modifier.weight(1f))

                LessonNavRow {
                    FilledTonalButton(
                        onClick = { loadLevel(level) },
                        shape = RoundedCornerShape(24.dp),
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = ButtonYellow,
                            contentColor = OnButtonYellow
                        )
                    ) {
                        Text(xs.restart, fontWeight = FontWeight.Bold)
                    }

                    FilledTonalButton(
                        onClick = {
                            when {
                                gameFinished -> loadLevel(1)
                                levelFinished -> loadLevel(level + 1)
                                else -> nextQuestion()
                            }
                        },
                        enabled = showCorrect || levelFinished || gameFinished,
                        shape = RoundedCornerShape(24.dp),
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = Color(0xFF4CAF50),
                            contentColor = Color.White
                        )
                    ) {
                        Text(
                            text = when {
                                gameFinished -> xs.playAgain
                                levelFinished -> s.common.nextLevel
                                else -> s.common.next
                            },
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                if (onNavigateToIAmNotLikeYou != null) {
                    Spacer(Modifier.height(8.dp))
                    FilledTonalButton(
                        onClick = onNavigateToIAmNotLikeYou,
                        modifier = Modifier.keepButtonsWhole(),
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = Color(0xFF4CAF50),
                            contentColor = Color.White
                        )
                    ) {
                        Text(
                            text = hts.iAmNotLikeYou,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                LessonFooterSpacer()
            }

            GameSourcesMenu(Modifier.lessonFooter(Alignment.BottomStart))
        }
    }
}

@Composable
private fun GameSourcesMenu(modifier: Modifier = Modifier) {
    val s = LocalUiStrings.current
    val context = LocalContext.current
    var showSourcesMenu by remember { mutableStateOf(false) }
    var showMainTextSubmenu by remember { mutableStateOf(false) }

    Box(
        modifier = modifier.padding(bottom = 8.dp, start = 8.dp)
    ) {
        val uriHandler = LocalUriHandler.current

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
            val url = "https://www.historytracers.org/index.html?page=class_content&arg=00513774-3f13-422c-8d4a-de9001df335f"
            DropdownMenuItem(
                text = { Text(s.common.copyUrl) },
                onClick = {
                    showSourcesMenu = false
                    showMainTextSubmenu = false
                    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                    clipboard.setPrimaryClip(ClipData.newPlainText("URL", url))
                    Toast.makeText(context, s.common.copyUrl, Toast.LENGTH_SHORT).show()
                }
            )
            DropdownMenuItem(
                text = { Text(s.common.goToUrl) },
                onClick = {
                    showSourcesMenu = false
                    showMainTextSubmenu = false
                    safeOpenUri(uriHandler, url)
                }
            )
        }
    }
}
