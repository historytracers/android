// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import com.historytracers.app.ui.components.LessonFrame
import com.historytracers.app.ui.components.AbacusFit
import com.historytracers.app.ui.components.rememberAbacusFit
import com.historytracers.app.ui.components.abacusContent
import androidx.compose.ui.layout.onSizeChanged
import com.historytracers.app.ui.components.BackArrowIcon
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
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.LocalDensity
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
import com.historytracers.app.ui.features.sequenceGameFamiliesScreenStringsForLanguage
import com.historytracers.app.ui.theme.ButtonYellow
import com.historytracers.app.ui.theme.OnButtonYellow
import kotlinx.coroutines.launch
import kotlin.random.Random
import com.historytracers.app.ui.components.safeOpenUri

private const val SEQUENCE_FAMILIES_FILE = "cd6b22cb-274b-4d9d-87b9-5ec961f1e745"

private const val MAX_LEVEL = 10

private fun rangeForLevel(level: Int): Pair<Int, Int> {
    val min = (level - 1) * 10
    return min to (min + 9)
}

private fun generateRound(level: Int, previousMissingIndex: Int): Pair<List<Int>, Int> {
    val (min, max) = rangeForLevel(level)
    val start = min + Random.nextInt(0, max - min - 1)
    val seq = listOf(start, start + 1, start + 2)
    var missingIndex = Random.nextInt(0, 3)
    while (missingIndex == previousMissingIndex) missingIndex = Random.nextInt(0, 3)
    return Pair(seq, missingIndex)
}

@Composable
fun SequenceGameFamiliesScreen(
    onNavigateBack: () -> Unit = {},
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {}
) {
    val s = LocalUiStrings.current
    val xs = sequenceGameFamiliesScreenStringsForLanguage(LocalAppLanguage.current)
    val context = LocalContext.current
    val preferences = remember { UserPreferences(context) }
    val scope = rememberCoroutineScope()

    val language = LocalAppLanguage.current
    val repo = remember { ContentRepository(context) }
    var contentText by remember { mutableStateOf<String?>(null) }
    var contentId by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(language) {
        when (val result = repo.loadAndParse("$language/$SEQUENCE_FAMILIES_FILE")) {
            is ContentResult.SMGame -> {
                val content = result.data.content?.firstOrNull()
                contentText = content?.text
                    ?.firstOrNull { it.format?.contains("markdown") == true }
                    ?.text
                contentId = content?.id
            }
            else -> {
                contentText = null
                contentId = null
            }
        }
    }

    val initialScore = remember { currentScore }
    var totalAwarded by remember { mutableIntStateOf(0) }
    var level by remember { mutableIntStateOf(1) }
    var sequence by remember { mutableStateOf(listOf(0, 1, 2)) }
    var missingIndex by remember { mutableIntStateOf(1) }
    var guess by remember { mutableStateOf<Int?>(null) }
    var completed by remember { mutableStateOf(false) }
    var showFinalCongratsMessage by remember { mutableStateOf(false) }
    var feedbackMessage by remember { mutableStateOf("") }
    var isFeedbackPositive by remember { mutableStateOf(false) }
    var showSourcesMenu by remember { mutableStateOf(false) }
    var showMainTextSubmenu by remember { mutableStateOf(false) }

    val (rangeMin, rangeMax) = rangeForLevel(level)

    fun startRound(newLevel: Int = level, prevMissing: Int = -1) {
        val (newSeq, newMissing) = generateRound(newLevel, prevMissing)
        sequence = newSeq
        missingIndex = newMissing
        guess = null
        completed = false
        feedbackMessage = ""
        isFeedbackPositive = false
    }

    LaunchedEffect(Unit) {
        startRound()
    }

    fun adjustGuess(delta: Int) {
        if (completed) return
        val base = if (guess == null && delta < 0) rangeMax else (guess ?: rangeMin)
        val newGuess = (base + delta).coerceIn(rangeMin, rangeMax)
        guess = newGuess
        if (newGuess == sequence[missingIndex]) {
            completed = true
            totalAwarded += 2
            onScoreChanged(initialScore + totalAwarded)
            feedbackMessage = xs.completionMessage
            isFeedbackPositive = true
            scope.launch {
                preferences.recordLessonCompletion()
                preferences.markFirstStepsSectionCompleted("sequence_game_families")
            }
        }
    }

    fun toggleLevel() {
        if (!completed) return
        if (level == MAX_LEVEL) {
            if (!showFinalCongratsMessage) {
                showFinalCongratsMessage = true
                feedbackMessage = "${s.common.levelCompleteMax} \uD83C\uDF89"
                isFeedbackPositive = true
                scope.launch {
                    preferences.recordLessonCompletion()
                    preferences.markFirstStepsSectionCompleted("sequence_game_families")
                }
                return
            }
            showFinalCongratsMessage = false
            level = 1
            startRound(1)
        } else {
            level++
            startRound(level)
        }
    }

    LessonFrame {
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
                    IconButton(onClick = onNavigateBack) {
                        BackArrowIcon()
                    }
                    AutoSizeTitleText(
                        text = xs.title,
                        modifier = Modifier.padding(start = 8.dp).weight(1f)
                    )
                    contentId?.let { id ->
                        ScreenAudioButton(
                            lessonId = SEQUENCE_FAMILIES_FILE,
                            contentId = id
                        )
                    }
                }
            }

            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val viewportHeight = maxHeight
                // The number boxes are the flexible part: they take the height the rest of the
                // page leaves free (up to 88 dp), so the intro, the arrows and the New Game /
                // Next Level buttons fit above the Sources menu without scrolling.
                val boardFit = rememberAbacusFit(viewportHeight, minAbacusHeight = 48.dp)
                val boxSize = minOf(88.dp, boardFit.maxAbacusHeight)
                // One page: the intro is always shown whole and the board comes after
                // it. When both fit, nothing scrolls and the board rests above the
                // Sources menu; when they do not, the whole page scrolls instead of
                // letting the board cover (cut) the text.
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .heightIn(min = viewportHeight)
                        .abacusContent(boardFit)
                        .padding(top = 8.dp, bottom = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    FamiliesGameIntro(contentText = contentText)
                    Spacer(Modifier.height(12.dp))
                    Spacer(Modifier.weight(1f))
                    FamiliesGameBoard(
                        level = level,
                        rangeMin = rangeMin,
                        rangeMax = rangeMax,
                        sequence = sequence,
                        missingIndex = missingIndex,
                        guess = guess,
                        completed = completed,
                        feedbackMessage = feedbackMessage,
                        isFeedbackPositive = isFeedbackPositive,
                        boxSize = boxSize,
                        boxFit = boardFit,
                        onAdjustGuess = { adjustGuess(it) },
                        onNewGame = { startRound() },
                        onNextLevel = { toggleLevel() }
                    )
                }
            }
        }

        Box(
            modifier = Modifier
                .lessonFooter(Alignment.BottomStart)
                .padding(bottom = 8.dp, start = 8.dp)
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
                DropdownMenuItem(
                    text = { Text(s.common.copyUrl) },
                    onClick = {
                        showSourcesMenu = false
                        showMainTextSubmenu = false
                        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                        clipboard.setPrimaryClip(ClipData.newPlainText("URL", "https://www.historytracers.org/index.html?page=class_content&arg=9d4c7f85-0e69-4795-a738-0acb54f2011d"))
                        Toast.makeText(context, s.common.copyUrl, Toast.LENGTH_SHORT).show()
                    }
                )
                DropdownMenuItem(
                    text = { Text(s.common.goToUrl) },
                    onClick = {
                        showSourcesMenu = false
                        showMainTextSubmenu = false
                        safeOpenUri(uriHandler, "https://www.historytracers.org/index.html?page=class_content&arg=9d4c7f85-0e69-4795-a738-0acb54f2011d")
                    }
                )
            }
        }
    }
}


@Composable
private fun FamiliesGameIntro(
    contentText: String?,
    modifier: Modifier = Modifier
) {
    val xs = sequenceGameFamiliesScreenStringsForLanguage(LocalAppLanguage.current)
    val intro = contentText
    if (intro != null) {
        MarkdownText(
            text = intro,
            modifier = modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
        )
    } else {
        Text(
            text = xs.instruction,
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = modifier.padding(horizontal = 24.dp, vertical = 2.dp)
        )
    }
}

@Composable
private fun FamiliesGameBoard(
    level: Int,
    rangeMin: Int,
    rangeMax: Int,
    sequence: List<Int>,
    missingIndex: Int,
    guess: Int?,
    completed: Boolean,
    feedbackMessage: String,
    isFeedbackPositive: Boolean,
    boxSize: androidx.compose.ui.unit.Dp,
    boxFit: AbacusFit,
    onAdjustGuess: (Int) -> Unit,
    onNewGame: () -> Unit,
    onNextLevel: () -> Unit,
    modifier: Modifier = Modifier
) {
    val s = LocalUiStrings.current
    val xs = sequenceGameFamiliesScreenStringsForLanguage(LocalAppLanguage.current)
    // A fixed size: tying it to the boxes would change the space the boxes are sized from.
    val arrowSize = 52.dp

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "${s.common.levelPrefix}$level ($rangeMin \u2013 $rangeMax)",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 6.dp)
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.onSizeChanged { boxFit.abacusPx = it.height }
        ) {
            for (i in 0..2) {
                val isMissing = i == missingIndex
                Box(
                    modifier = Modifier
                        .size(boxSize)
                        .clip(RoundedCornerShape(16.dp))
                        .background(
                            if (isMissing) ButtonYellow else MaterialTheme.colorScheme.surfaceVariant
                        )
                        .border(
                            width = if (isMissing) 3.dp else 1.dp,
                            color = if (isMissing) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline,
                            shape = RoundedCornerShape(16.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (isMissing) (guess?.toString() ?: "?") else "${sequence[i]}",
                        style = MaterialTheme.typography.displayLarge,
                        fontSize = (boxSize.value * 0.62f).sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isMissing) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        Spacer(Modifier.height(4.dp))

        Text(
            text = "${s.common.number} ${guess?.toString() ?: "?"}",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(Modifier.height(6.dp))

        // The arrows and the feedback message share one slot that is always as tall
        // as the largest of them, so a message never makes the board grow and cover
        // (cut) the text above it. The arrows are disabled once the round is won.
        val showFeedback = feedbackMessage.isNotEmpty()
        Box(contentAlignment = Alignment.Center) {
            Row(
                modifier = Modifier
                    .alpha(if (showFeedback) 0f else 1f)
                    .then(if (showFeedback) Modifier.clearAndSetSemantics {} else Modifier),
                horizontalArrangement = Arrangement.spacedBy(24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                FilledIconButton(
                    onClick = { onAdjustGuess(-1) },
                    enabled = !completed && (guess == null || guess > rangeMin),
                    modifier = Modifier.size(arrowSize),
                    shape = CircleShape,
                    colors = IconButtonDefaults.filledIconButtonColors(
                        containerColor = ButtonYellow,
                        contentColor = OnButtonYellow
                    )
                ) {
                    Icon(
                        Icons.Filled.KeyboardArrowDown,
                        contentDescription = xs.downArrow,
                        modifier = Modifier.size(36.dp)
                    )
                }
                FilledIconButton(
                    onClick = { onAdjustGuess(1) },
                    enabled = !completed && (guess == null || guess < rangeMax),
                    modifier = Modifier.size(arrowSize),
                    shape = CircleShape,
                    colors = IconButtonDefaults.filledIconButtonColors(
                        containerColor = ButtonYellow,
                        contentColor = OnButtonYellow
                    )
                ) {
                    Icon(
                        Icons.Filled.KeyboardArrowUp,
                        contentDescription = xs.upArrow,
                        modifier = Modifier.size(36.dp)
                    )
                }
            }
            // Invisible copies reserve the height of every possible message.
            for (reserved in listOf(xs.completionMessage, "${s.common.levelCompleteMax} \uD83C\uDF89")) {
                FamiliesFeedbackText(
                    text = reserved,
                    positive = true,
                    modifier = Modifier.alpha(0f).clearAndSetSemantics {}
                )
            }
            if (showFeedback) {
                FamiliesFeedbackText(text = feedbackMessage, positive = isFeedbackPositive)
            }
        }

        Spacer(Modifier.height(6.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            FilledTonalButton(
                onClick = onNewGame,
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.filledTonalButtonColors(
                    containerColor = ButtonYellow,
                    contentColor = OnButtonYellow
                )
            ) {
                Text(
                    text = xs.newGame,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
            }

            FilledTonalButton(
                onClick = onNextLevel,
                enabled = completed,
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
    }
}

@Composable
private fun FamiliesFeedbackText(
    text: String,
    positive: Boolean,
    modifier: Modifier = Modifier
) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyMedium,
        fontWeight = FontWeight.Bold,
        color = if (positive) Color(0xFF2E7D32) else MaterialTheme.colorScheme.error,
        textAlign = TextAlign.Center,
        modifier = modifier.padding(horizontal = 24.dp)
    )
}
