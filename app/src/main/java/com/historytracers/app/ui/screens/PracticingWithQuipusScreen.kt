// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import com.historytracers.app.ui.components.WholeWordText
import com.historytracers.app.ui.components.LessonFrame
import com.historytracers.app.ui.components.ScreenBackButton
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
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
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.gson.Gson
import com.historytracers.app.data.ContentRepository
import com.historytracers.app.data.ContentResult
import com.historytracers.app.data.UserPreferences
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.LocalUiStrings
import com.historytracers.app.ui.components.AutoSizeTitleText
import com.historytracers.app.ui.components.MarkdownText
import com.historytracers.app.ui.components.ScreenAudioButton
import com.historytracers.app.ui.features.PracticingWithQuipusScreenStrings
import com.historytracers.app.ui.features.hubTitleStringsForLanguage
import com.historytracers.app.ui.features.practicingWithQuipusScreenStringsForLanguage
import com.historytracers.app.ui.theme.ButtonYellow
import com.historytracers.app.ui.theme.OnButtonYellow
import kotlinx.coroutines.flow.first
import kotlin.random.Random
import com.historytracers.app.ui.components.keepButtonsWhole
import com.historytracers.app.ui.components.safeOpenUri

private const val HISTORYTRACERS_ORIGIN = "https://www.historytracers.org/"
private const val QUIPU_LESSON_UUID = "7aec6487-c20c-490d-a9af-21e0b8bcc7f7"
private const val PRACTICING_WITH_QUIPUS_FILE = "d59f534a-928a-4c46-8e15-5d4fb0745514"
private const val PRACTICING_WITH_QUIPUS_CONTENT_ID = "c4305281-d35a-45d8-b5cb-62d41cacb665"
private const val PRACTICE_AWARD_ID = "practicing_with_quipus_complete"

private fun stripLeadingMarkdownTitle(text: String): String {
    if (!text.startsWith("#### ")) return text
    return text.substringAfter('\n', "").trimStart()
}

private const val STRING_WIDTH_DP = 120
private const val ORDER_HEIGHT_DP = 120
private const val KNOT_SIZE_DP = 10
private const val KNOT_GAP_DP = 2

private val CORD_COLOR = Color(0xFFA1887F)
private val KNOT_COLOR = Color(0xFF5D4037)
private val ACTIVE_COLOR = Color(0xFF1565C0)
private val DONE_COLOR = Color(0xFF2E7D32)

private data class QuipuLevel(val strings: Int, val positions: Int, val min: Int, val max: Int)

private val QUIPU_LEVELS = listOf(
    QuipuLevel(strings = 1, positions = 1, min = 1, max = 9),
    QuipuLevel(strings = 2, positions = 2, min = 10, max = 99),
    QuipuLevel(strings = 3, positions = 3, min = 100, max = 999),
)

private data class QuipuStringState(
    val target: Int,
    val digits: List<Int>,
    val knots: List<Int>,
    val active: Int,
    val done: Boolean,
)

private fun digitsOf(value: Int, positions: Int): List<Int> {
    var v = value
    return List(positions) { v % 10.also { v /= 10 } }
}

private fun withActive(state: QuipuStringState): QuipuStringState {
    for (i in state.digits.indices) {
        if (state.knots[i] < state.digits[i]) {
            return state.copy(active = i, done = false)
        }
    }
    return state.copy(active = state.digits.size - 1, done = true)
}

private fun generateStates(level: QuipuLevel): List<QuipuStringState> =
    List(level.strings) {
        val value = Random.nextInt(level.min, level.max + 1)
        withActive(
            QuipuStringState(
                target = value,
                digits = digitsOf(value, level.positions),
                knots = List(level.positions) { 0 },
                active = 0,
                done = false,
            )
        )
    }

private fun orderName(position: Int, xs: PracticingWithQuipusScreenStrings): String = when (position) {
    0 -> xs.orderUnits
    1 -> xs.orderTens
    else -> xs.orderHundreds
}

private data class QuipuSavedString(val target: Int, val knots: List<Int>)

private data class QuipuSavedState(
    val levelIndex: Int,
    val strings: List<QuipuSavedString>?,
    val message: String?,
    val showCongrats: Boolean,
    val finalCongratsShown: Boolean,
    val completedLevels: List<Int>?,
)

private val quipuGson = Gson()

private fun encodeQuipuState(
    levelIndex: Int,
    states: List<QuipuStringState>,
    message: String,
    showCongrats: Boolean,
    finalCongratsShown: Boolean,
    completedLevels: Set<Int>,
): String = quipuGson.toJson(
    QuipuSavedState(
        levelIndex = levelIndex,
        strings = states.map { QuipuSavedString(it.target, it.knots) },
        message = message,
        showCongrats = showCongrats,
        finalCongratsShown = finalCongratsShown,
        completedLevels = completedLevels.toList(),
    )
)

private fun decodeQuipuState(raw: String): QuipuSavedState? = try {
    quipuGson.fromJson(raw, QuipuSavedState::class.java)
} catch (e: Exception) {
    null
}

private fun restoreQuipuStates(saved: QuipuSavedState): List<QuipuStringState> {
    val level = QUIPU_LEVELS.getOrNull(saved.levelIndex) ?: return emptyList()
    return (saved.strings ?: emptyList()).map { savedString ->
        val knots = List(level.positions) { index ->
            savedString.knots.getOrElse(index) { 0 }.coerceIn(0, 9)
        }
        withActive(
            QuipuStringState(
                target = savedString.target,
                digits = digitsOf(savedString.target, level.positions),
                knots = knots,
                active = 0,
                done = false,
            )
        )
    }
}

@Composable
fun PracticingWithQuipusIntroScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    val s = LocalUiStrings.current
    val xs = practicingWithQuipusScreenStringsForLanguage(LocalAppLanguage.current)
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
        when (val result = repo.loadAndParse("$language/$PRACTICING_WITH_QUIPUS_FILE")) {
            is ContentResult.SMGame -> {
                val content = result.data.content
                    ?.firstOrNull { it.id == PRACTICING_WITH_QUIPUS_CONTENT_ID }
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
                        lessonId = PRACTICING_WITH_QUIPUS_FILE,
                        contentId = id
                    )
                }
            }
        }

        Box(modifier = Modifier.fillMaxSize()) {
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
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .verticalScroll(rememberScrollState()),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        val text = instructionText
                        if (text != null) {
                            MarkdownText(
                                text = stripLeadingMarkdownTitle(text),
                                modifier = Modifier.fillMaxWidth()
                            )
                        } else {
                            Text(
                                text = xs.instruction,
                                style = MaterialTheme.typography.bodyLarge,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }

                    Spacer(Modifier.height(12.dp))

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

                    Spacer(Modifier.height(12.dp))
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PracticingWithQuipusScreen(
    onNavigateBack: () -> Unit = {},
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    restoreStep: Boolean = false,
    onNavigateToAnotherWayToCount: (() -> Unit)? = null
) {
    val s = LocalUiStrings.current
    val xs = practicingWithQuipusScreenStringsForLanguage(LocalAppLanguage.current)
    val hts = hubTitleStringsForLanguage(LocalAppLanguage.current)
    val context = LocalContext.current
    val preferences = remember { UserPreferences(context) }

    var levelIndex by remember { mutableIntStateOf(0) }
    var states by remember { mutableStateOf(generateStates(QUIPU_LEVELS[0])) }
    var message by remember { mutableStateOf("") }
    var showCongrats by remember { mutableStateOf(false) }
    var finalCongratsShown by remember { mutableStateOf(false) }
    var completedLevels by remember { mutableStateOf(setOf<Int>()) }
    var stateRestored by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        if (restoreStep) {
            val saved = preferences.quipuPracticeState.first()
            if (saved.isNotEmpty()) {
                decodeQuipuState(saved)?.let { decoded ->
                    if (decoded.levelIndex in QUIPU_LEVELS.indices) {
                        val restored = restoreQuipuStates(decoded)
                        if (restored.isNotEmpty()) {
                            levelIndex = decoded.levelIndex
                            states = restored
                            message = decoded.message ?: ""
                            showCongrats = decoded.showCongrats
                            finalCongratsShown = decoded.finalCongratsShown
                            completedLevels = (decoded.completedLevels ?: emptyList()).toSet()
                        }
                    }
                }
            }
        }
        stateRestored = true
    }

    LaunchedEffect(
        levelIndex, states, message, showCongrats, finalCongratsShown, completedLevels, stateRestored
    ) {
        if (!stateRestored) return@LaunchedEffect
        preferences.setQuipuPracticeState(
            encodeQuipuState(
                levelIndex, states, message, showCongrats, finalCongratsShown, completedLevels
            )
        )
    }

    LaunchedEffect(finalCongratsShown, completedLevels) {
        if (finalCongratsShown && completedLevels.size == QUIPU_LEVELS.size) {
            preferences.markAnotherWayToCountSectionCompleted("practicing_with_quipus")
            preferences.recordLessonCompletion()
            preferences.markScreenAwarded(PRACTICE_AWARD_ID)
            onScoreChanged(currentScore + 2)
        }
    }

    if (!stateRestored) return

    val level = QUIPU_LEVELS[levelIndex]
    val activeIndex = states.indexOfFirst { !it.done }
    val canAdd = activeIndex >= 0
    val canRemove = states.any { st -> st.knots.any { it > 0 } }

    fun generateFor(levelIdx: Int) {
        states = generateStates(QUIPU_LEVELS[levelIdx])
        message = ""
        showCongrats = false
    }

    fun newNumber() {
        completedLevels = completedLevels - levelIndex
        generateFor(levelIndex)
    }

    fun nextLevel() {
        if (!states.all { it.done }) return
        val newIndex = (levelIndex + 1) % QUIPU_LEVELS.size
        levelIndex = newIndex
        generateFor(newIndex)
    }

    fun addKnot() {
        val sIdx = states.indexOfFirst { !it.done }
        if (sIdx < 0) return
        val state = states[sIdx]
        val position = state.active
        if (state.knots[position] >= state.digits[position]) return
        val newKnots = state.knots.toMutableList().also { it[position]++ }
        val previousActive = state.active
        val updated = withActive(state.copy(knots = newKnots))
        val filled = newKnots[position] == state.digits[position]
        states = states.toMutableList().also { it[sIdx] = updated }

        if (states.all { it.done }) {
            message = ""
            showCongrats = true
            val updatedCompleted = completedLevels + levelIndex
            completedLevels = updatedCompleted
            if (updatedCompleted.size == QUIPU_LEVELS.size) finalCongratsShown = true
        } else if (updated.done) {
            message = xs.feedbackString
        } else if (filled && updated.active > previousActive) {
            message = xs.feedbackOrder
        } else {
            message = ""
        }
    }

    fun removeKnot() {
        var sIdx = -1
        for (i in states.indices.reversed()) {
            if (states[i].knots.any { it > 0 }) {
                sIdx = i
                break
            }
        }
        if (activeIndex >= 0 && states[activeIndex].knots.any { it > 0 }) {
            sIdx = activeIndex
        }
        if (sIdx < 0) return
        val state = states[sIdx]
        val newKnots = state.knots.toMutableList()
        for (i in newKnots.indices.reversed()) {
            if (newKnots[i] > 0) {
                newKnots[i]--
                break
            }
        }
        states = states.toMutableList().also { it[sIdx] = withActive(state.copy(knots = newKnots)) }
        showCongrats = false
        message = ""
    }

    val currentLevelDone = states.all { it.done }
    val allLevelsCompleted = completedLevels.size == QUIPU_LEVELS.size
    val congratsText = if (allLevelsCompleted) xs.feedbackAllLevels else xs.feedbackLevel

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
            val fontScale = LocalDensity.current.fontScale
            val compact = viewportHeight < 480.dp || fontScale > 1.3f
            Column(
                modifier = if (compact) {
                    Modifier
                        .fillMaxSize()
                        .verticalScroll(this@LessonFrame.lessonScrollState)
                        .padding(16.dp)
                } else {
                    Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                },
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "${s.common.levelPrefix}${levelIndex + 1}",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(Modifier.height(12.dp))

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilledTonalButton(
                        onClick = { removeKnot() },
                        enabled = canRemove,
                        shape = RoundedCornerShape(24.dp),
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = ButtonYellow,
                            contentColor = OnButtonYellow
                        )
                    ) {
                        Icon(
                            Icons.Filled.KeyboardArrowDown,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(
                            text = xs.removeKnot,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    FilledTonalButton(
                        onClick = { addKnot() },
                        enabled = canAdd,
                        shape = RoundedCornerShape(24.dp),
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = ButtonYellow,
                            contentColor = OnButtonYellow
                        )
                    ) {
                        Icon(
                            Icons.Filled.KeyboardArrowUp,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(
                            text = xs.addKnot,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(Modifier.height(8.dp))

                if (compact) {
                    BoxWithConstraints(Modifier.fillMaxWidth()) {
                        val hSpacing = if (states.size > 2) 10.dp else 20.dp
                        QuipuBoard(
                            states = states,
                            positions = level.positions,
                            activeIndex = activeIndex,
                            xs = xs,
                            stringWidth = quipuStringWidth(maxWidth, hSpacing, states.size),
                            horizontalSpacing = hSpacing
                        )
                    }
                } else {
                    BoxWithConstraints(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        val positions = level.positions
                        val stringsCount = states.size
                        val hSpacing = if (stringsCount > 2) 10.dp else 16.dp
                        val orderHeight = ((maxHeight - 80.dp) / positions.toFloat()).coerceIn(48.dp, 110.dp)
                        val stringWidth = quipuStringWidth(maxWidth, hSpacing, stringsCount)
                        val knotSize = (orderHeight.value / 12f).dp.coerceIn(4.dp, 10.dp)
                        QuipuBoard(
                            states = states,
                            positions = positions,
                            activeIndex = activeIndex,
                            xs = xs,
                            stringWidth = stringWidth,
                            orderHeight = orderHeight,
                            knotSize = knotSize,
                            horizontalSpacing = hSpacing,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }

                Spacer(Modifier.height(8.dp))

                if (message.isNotEmpty()) {
                    Text(
                        text = message,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        color = ACTIVE_COLOR,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                    Spacer(Modifier.height(8.dp))
                }

                if (showCongrats) {
                    Text(
                        text = congratsText,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        color = DONE_COLOR,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                    Spacer(Modifier.height(8.dp))
                }

                Spacer(Modifier.height(8.dp))

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilledTonalButton(
                        onClick = { newNumber() },
                        shape = RoundedCornerShape(24.dp),
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = ButtonYellow,
                            contentColor = OnButtonYellow
                        )
                    ) {
                        Text(
                            text = s.common.newExercise,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 4.dp)
                        )
                    }
                    FilledTonalButton(
                        onClick = { nextLevel() },
                        enabled = currentLevelDone,
                        shape = RoundedCornerShape(24.dp),
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = ButtonYellow,
                            contentColor = OnButtonYellow
                        )
                    ) {
                        Text(
                            text = s.common.nextLevel,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 4.dp)
                        )
                    }
                }

                if (onNavigateToAnotherWayToCount != null) {
                    Spacer(Modifier.height(8.dp))
                    FilledTonalButton(
                        onClick = onNavigateToAnotherWayToCount,
                        modifier = Modifier.keepButtonsWhole(),
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = Color(0xFF4CAF50),
                            contentColor = Color.White
                        )
                    ) {
                        Text(
                            text = hts.anotherWayToCount,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                if (compact) Spacer(Modifier.height(24.dp))
            }

            PracticingWithQuipusSourcesMenu(
                modifier = Modifier.lessonFooter(Alignment.BottomStart)
            )
        }
    }
}

/** Width of each of the [count] strings that share [room]. */
private fun quipuStringWidth(room: Dp, spacing: Dp, count: Int): Dp =
    ((room - spacing * (count + 1)) / count.toFloat()).coerceIn(44.dp, STRING_WIDTH_DP.dp)

@Composable
private fun QuipuBoard(
    states: List<QuipuStringState>,
    positions: Int,
    activeIndex: Int,
    xs: PracticingWithQuipusScreenStrings,
    stringWidth: Dp = STRING_WIDTH_DP.dp,
    orderHeight: Dp = ORDER_HEIGHT_DP.dp,
    knotSize: Dp = KNOT_SIZE_DP.dp,
    knotGap: Dp = KNOT_GAP_DP.dp,
    horizontalSpacing: Dp = 20.dp,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .background(CORD_COLOR, RoundedCornerShape(3.dp))
        )

        Spacer(Modifier.height(10.dp))

        // A full order can hold nine knots. Use a tighter gap on short orders and
        // cap the knot size so 9 knots + 8 gaps always fit inside orderHeight.
        val fittedGap = if (orderHeight < 70.dp) 1.dp else knotGap
        val maxKnotSize = ((orderHeight.value - 8f * fittedGap.value) / 9f).dp
        val fittedKnotSize = minOf(knotSize, maxKnotSize).coerceAtLeast(1.dp)

        Row(
            horizontalArrangement = Arrangement.spacedBy(horizontalSpacing),
            verticalAlignment = Alignment.Top
        ) {
            states.forEachIndexed { index, state ->
                val isActive = index == activeIndex && !state.done
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .width(stringWidth)
                        .then(
                            if (isActive) {
                                Modifier
                                    .border(2.dp, ACTIVE_COLOR, RoundedCornerShape(8.dp))
                                    .padding(6.dp)
                            } else {
                                Modifier.padding(8.dp)
                            }
                        )
                ) {
                    Text(
                        text = state.target.toString(),
                        style = if (stringWidth < 60.dp) {
                            MaterialTheme.typography.titleMedium
                        } else {
                            MaterialTheme.typography.titleLarge
                        },
                        fontWeight = FontWeight.Bold,
                        color = if (state.done) DONE_COLOR else MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(Modifier.height(6.dp))

                    val cordHeight = (orderHeight.value * positions).dp
                    Box(
                        modifier = Modifier.height(cordHeight),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        Box(
                            modifier = Modifier
                                .width(4.dp)
                                .height(cordHeight)
                                .background(CORD_COLOR, RoundedCornerShape(2.dp))
                                .align(Alignment.TopCenter)
                        )
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            for (p in positions - 1 downTo 0) {
                                QuipuOrder(
                                    knots = state.knots[p],
                                    active = isActive && p == state.active,
                                    done = state.knots[p] == state.digits[p],
                                    label = orderName(p, xs),
                                    orderHeight = orderHeight,
                                    stringWidth = stringWidth,
                                    knotSize = fittedKnotSize,
                                    knotGap = fittedGap,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun QuipuOrder(
    knots: Int,
    active: Boolean,
    done: Boolean,
    label: String,
    orderHeight: Dp,
    stringWidth: Dp,
    knotSize: Dp,
    knotGap: Dp,
) {
    Box(
        modifier = Modifier
            .height(orderHeight)
            .width(stringWidth),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(knotGap)
        ) {
            repeat(knots) {
                Box(
                    modifier = Modifier
                        .size(knotSize)
                        .background(KNOT_COLOR, CircleShape)
                )
            }
        }

        // The label takes the whole space at the right of the knots, and its font shrinks
        // when a word ("Hundreds") does not fit, so no word is broken in the middle.
        WholeWordText(
            text = label,
            style = LocalTextStyle.current.copy(
                fontSize = if (orderHeight < 70.dp) 7.sp else 9.sp,
                textAlign = TextAlign.Start
            ),
            color = when {
                active -> ACTIVE_COLOR
                done -> DONE_COLOR
                else -> Color(0xFF757575)
            },
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .fillMaxWidth(0.5f)
                .padding(start = knotSize / 2 + 1.dp)
        )
    }
}

private data class QuipuSource(val label: String, val url: String)

@Composable
private fun PracticingWithQuipusSourcesMenu(modifier: Modifier = Modifier) {
    val s = LocalUiStrings.current
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current
    var showSourcesMenu by remember { mutableStateOf(false) }
    var activeSource by remember { mutableStateOf<QuipuSource?>(null) }

    val sources = listOf(
        QuipuSource(
            "Ascher, M., & Ascher, R.",
            "https://books.google.com.uy/books?hl=en&lr=&id=h169R-sN0toC"
        ),
        QuipuSource(
            s.common.originalText,
            HISTORYTRACERS_ORIGIN + "index.html?page=class_content&arg=" + QUIPU_LESSON_UUID
        ),
    )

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
                    text = { Text(source.label) },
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
                DropdownMenuItem(
                    text = { Text(s.common.copyUrl) },
                    onClick = {
                        showSourcesMenu = false
                        activeSource = null
                        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                        clipboard.setPrimaryClip(ClipData.newPlainText("URL", source.url))
                        Toast.makeText(context, s.common.copyUrl, Toast.LENGTH_SHORT).show()
                    }
                )
                DropdownMenuItem(
                    text = { Text(s.common.goToUrl) },
                    onClick = {
                        showSourcesMenu = false
                        activeSource = null
                        safeOpenUri(uriHandler, source.url)
                    }
                )
            }
        }
    }
}
