// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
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
import com.historytracers.app.ui.features.SequenceGameDecimalOrderScreenStrings
import com.historytracers.app.ui.features.sequenceGameDecimalOrderScreenStringsForLanguage
import com.historytracers.app.ui.theme.ButtonYellow
import com.historytracers.app.ui.theme.ButtonYellowDark
import com.historytracers.app.ui.theme.OnButtonYellow
import com.historytracers.common.SMGameContent
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.random.Random

/** Section recorded in [com.historytracers.app.data.UserPreferences.completedFillingSpacesSections]. */
const val SEQUENCE_GAME_DECIMAL_ORDER_SECTION_ID = "sequence_game_decimal_order"

private const val SMARTPHONE_GAME_FILE = "32aac9d1-f0ec-491b-9e4d-b32c10be4296"

private const val RULES_ID = "da02d2c2-7d9b-47e8-9072-a2647158f0a1"
private const val TIP_ID = "0e6ac068-21d7-4eaf-95aa-69ef4a77b220"
private const val FAMILIES_ID = "6abecd67-626c-47bf-a2b5-0a0f73061282"
private const val GAME_ID = "2813b1b6-7b06-441d-a7f4-7897caf96bdb"

private const val FIRST_LEVEL = 1
private const val LAST_LEVEL = 3

/** Pairs of each round. */
private const val ROUND_SIZE = 6

/** Points of each level, awarded once per level in a game. */
private const val LEVEL_SCORE = 2

/**
 * Power of ten of each family, in the order of the family names: Quintillion to Units, then Tenths
 * to Trillionths.
 */
private val FAMILY_EXPONENTS = listOf(18, 15, 12, 9, 6, 3, 0, -1, -2, -3, -6, -9, -12)

private val WHOLE_FAMILIES = FAMILY_EXPONENTS.indices.filter { FAMILY_EXPONENTS[it] >= 0 }
private val DECIMAL_FAMILIES = FAMILY_EXPONENTS.indices.filter { FAMILY_EXPONENTS[it] < 0 }

private val SEQUENCE_GAME_DECIMAL_ORDER_CLASS = FillingSpacesClass(
    smartphoneFile = SMARTPHONE_GAME_FILE,
    sectionId = SEQUENCE_GAME_DECIMAL_ORDER_SECTION_ID,
    // No yes/no question in this class, so there are no answer messages.
    texts = { language ->
        FillingSpacesClassTexts(sequenceGameDecimalOrderScreenStringsForLanguage(language).title, "", "")
    },
    figure = { contentId -> if (contentId == FAMILIES_ID) FamiliesTable() }
)

/** Rules of the game and what each level has. */
@Composable
fun SequenceGameDecimalOrderRulesScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = SEQUENCE_GAME_DECIMAL_ORDER_CLASS,
        contentId = RULES_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigateNext = onNavigateNext
    )
}

/** How to find the family of a number. */
@Composable
fun SequenceGameDecimalOrderTipScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = SEQUENCE_GAME_DECIMAL_ORDER_CLASS,
        contentId = TIP_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

/** The table of all the families. */
@Composable
fun SequenceGameDecimalOrderFamiliesScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FillingSpacesClassContent(
        lesson = SEQUENCE_GAME_DECIMAL_ORDER_CLASS,
        contentId = FAMILIES_ID,
        currentScore = currentScore,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

@Composable
private fun FamiliesTable() {
    val language = LocalAppLanguage.current
    val xs = sequenceGameDecimalOrderScreenStringsForLanguage(language)
    NamesTable(
        header = listOf(xs.numberHeader, xs.familyHeader),
        rows = xs.families.mapIndexed { family, name ->
            listOf(formatDigits(smallestOf(family), xs), name)
        },
        numberColumns = setOf(0),
        weights = listOf(1.6f, 1f)
    )
}

/** Families of a round: whole numbers, three of each kind, or decimals. */
private fun drawFamilies(level: Int): List<Int> = when (level) {
    1 -> WHOLE_FAMILIES.shuffled().take(ROUND_SIZE)
    2 -> WHOLE_FAMILIES.shuffled().take(ROUND_SIZE / 2) + DECIMAL_FAMILIES.shuffled().take(ROUND_SIZE / 2)
    else -> DECIMAL_FAMILIES
}

/**
 * Numbers are kept as plain digits ("4000000", "0.004"): the largest ones do not fit in a Long, and
 * no rounding can change the digits of the smallest ones.
 */
private fun decimalDigits(exponent: Int, digit: Int): String = "0." + "0".repeat(-exponent - 1) + digit

private fun smallestOf(family: Int): String {
    val exponent = FAMILY_EXPONENTS[family]
    return if (exponent < 0) decimalDigits(exponent, 1) else "1" + "0".repeat(exponent)
}

private fun largestOf(family: Int): String {
    val exponent = FAMILY_EXPONENTS[family]
    return when {
        exponent < 0 -> decimalDigits(exponent, 9)
        // The two largest families only have numbers with two digits and zeros, as in the website.
        exponent >= 15 -> "99" + "0".repeat(exponent - 1)
        else -> "9".repeat(exponent + 1)
    }
}

private fun randomNumberOf(family: Int): String {
    val exponent = FAMILY_EXPONENTS[family]
    return when {
        exponent < 0 -> decimalDigits(exponent, Random.nextInt(1, 10))
        exponent >= 12 -> "${Random.nextInt(10, 100)}" + "0".repeat(exponent - 1)
        else -> (1..exponent + 1).joinToString("") { place ->
            "${if (place == 1) Random.nextInt(1, 10) else Random.nextInt(10)}"
        }
    }
}

/** Plain digits written with the separators of the language. */
private fun formatDigits(digits: String, xs: SequenceGameDecimalOrderScreenStrings): String =
    if ('.' in digits) digits.replace(".", xs.decimalSeparator)
    else digits.reversed().chunked(3).joinToString(xs.groupSeparator).reversed()

/** The game: pair each number with its family. The class is completed when the last level is won. */
@Composable
fun SequenceGameDecimalOrderGameScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateToFillingSpaces: () -> Unit = {}
) {
    val s = LocalUiStrings.current
    val language = LocalAppLanguage.current
    val xs = sequenceGameDecimalOrderScreenStringsForLanguage(language)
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

    // Saved, so turning the phone keeps the round. Both columns hold families; numbers[i] is the
    // number of leftFamilies[i].
    var level by rememberSaveable { mutableIntStateOf(FIRST_LEVEL) }
    var leftFamilies by rememberSaveable { mutableStateOf(ArrayList(drawFamilies(FIRST_LEVEL).shuffled())) }
    var rightFamilies by rememberSaveable { mutableStateOf(ArrayList(leftFamilies.shuffled())) }
    var numbers by rememberSaveable { mutableStateOf(ArrayList(leftFamilies.map { randomNumberOf(it) })) }
    var matched by rememberSaveable { mutableStateOf(ArrayList<Int>()) }
    var selectedLeft by rememberSaveable { mutableStateOf<Int?>(null) }
    var selectedRight by rememberSaveable { mutableStateOf<Int?>(null) }
    // Hint of the last wrong pair: the family, and whether it explains the number or the name.
    var hintFamily by rememberSaveable { mutableStateOf<Int?>(null) }
    var hintAboutNumber by rememberSaveable { mutableStateOf(false) }
    // Column tapped first in the current pair: it decides which hint is shown.
    var leftTappedFirst by rememberSaveable { mutableStateOf(false) }
    var levelRewarded by rememberSaveable { mutableStateOf(false) }
    var arrivalHandled by rememberSaveable { mutableStateOf(false) }

    val completed = matched.size == leftFamilies.size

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

    fun newRound() {
        leftFamilies = ArrayList(drawFamilies(level).shuffled())
        rightFamilies = ArrayList(leftFamilies.shuffled())
        numbers = ArrayList(leftFamilies.map { randomNumberOf(it) })
        matched = ArrayList()
        selectedLeft = null
        selectedRight = null
        hintFamily = null
    }

    fun startLevel(newLevel: Int) {
        level = newLevel
        levelRewarded = false
        newRound()
    }

    fun levelWon() {
        // Once per level: "New Game" in the same level cannot add more points.
        if (levelRewarded) return
        levelRewarded = true
        award(LEVEL_SCORE)
        if (level == LAST_LEVEL) {
            scope.launch {
                // Leaving right away must not drop the completion or the streak.
                withContext(NonCancellable) {
                    preferences.completeFillingSpacesSection(SEQUENCE_GAME_DECIMAL_ORDER_SECTION_ID)
                }
            }
        }
    }

    fun select(family: Int, isLeft: Boolean) {
        if (family in matched) return
        if (selectedLeft == null && selectedRight == null) {
            leftTappedFirst = isLeft
            hintFamily = null
        }
        if (isLeft) selectedLeft = family else selectedRight = family
        val left = selectedLeft ?: return
        val right = selectedRight ?: return
        selectedLeft = null
        selectedRight = null
        if (left == right) {
            matched = ArrayList(matched + left)
            if (matched.size == leftFamilies.size) levelWon()
        } else {
            hintAboutNumber = leftTappedFirst
            hintFamily = if (leftTappedFirst) left else right
        }
    }

    fun hint(family: Int, aboutNumber: Boolean): String {
        val name = xs.families[family]
        val from = formatDigits(smallestOf(family), xs)
        val to = formatDigits(largestOf(family), xs)
        return if (aboutNumber) {
            xs.numberHint.format(formatDigits(numbers[leftFamilies.indexOf(family)], xs), name, from, to)
        } else {
            xs.familyHint.format(name, from, to)
        }
    }

    val isLastLevel = level == LAST_LEVEL
    val completedMessage = if (isLastLevel) "\uD83C\uDFC5 ${xs.finalMessage}" else "\uD83C\uDFC5 ${xs.levelMessage}"
    val message = if (completed) completedMessage else hintFamily?.let { hint(it, hintAboutNumber) }
    // The longest hint of this round; its space is reserved, so showing a message moves nothing.
    val longestHint = leftFamilies.map { hint(it, aboutNumber = true) }.maxBy { it.length }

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
            // On a page that scrolls, bring the hint or the congratulations into view.
            LaunchedEffect(hintFamily, completed) {
                if (hintFamily != null || completed) lessonScrollState.animateScrollTo(0)
            }
            // Small phones: lower buttons and less space between the parts.
            val compact = viewportHeight < 560.dp
            val gap = if (compact) 4.dp else 10.dp
            val text = node.text?.firstOrNull()?.text ?: ""
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(lessonScrollState)
                    .heightIn(min = viewportHeight)
                    .padding(start = 16.dp, top = if (compact) 4.dp else 16.dp, end = 16.dp, bottom = if (compact) 0.dp else 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Title and level in one line: on a small phone the board needs the height.
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) { MarkdownText(text = text.substringBefore("\n\n")) }
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = xs.level.format(level, LAST_LEVEL),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                // A hint or the congratulations take the place of the instruction, in a slot as
                // tall as the largest of them.
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .then(
                                if (message == null) Modifier
                                else Modifier.alpha(0f).clearAndSetSemantics {}
                            )
                    ) {
                        MarkdownText(text = text.substringAfter("\n\n", ""))
                    }
                    ReservedMessage(
                        text = message,
                        reserved = listOf(longestHint, completedMessage),
                        color = if (completed) GameSuccessColor else MaterialTheme.colorScheme.error,
                        textModifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite }
                    )
                }
                Spacer(Modifier.height(gap))
                PairsBoard(
                    left = leftFamilies.mapIndexed { i, family -> family to formatDigits(numbers[i], xs) },
                    right = rightFamilies.map { it to xs.families[it] },
                    matched = matched,
                    selectedLeft = selectedLeft,
                    selectedRight = selectedRight,
                    buttonHeight = if (compact) 32.dp else 44.dp,
                    spacing = if (compact) 4.dp else 8.dp,
                    onSelect = { family, isLeft -> select(family, isLeft) }
                )
                Spacer(Modifier.height(gap))
                LessonNavRow(spacing = 12.dp) {
                    FillingSpacesGameButton(
                        text = "\uD83C\uDFB2 ${xs.newGame}",
                        containerColor = ButtonYellow,
                        contentColor = OnButtonYellow,
                        onClick = { newRound() }
                    )
                    // Its place is always reserved; it works after the six pairs are matched.
                    FillingSpacesGameButton(
                        text = if (isLastLevel) xs.playAgain else s.common.nextLevel,
                        enabled = completed
                    ) { startLevel(if (isLastLevel) FIRST_LEVEL else level + 1) }
                }
                Spacer(Modifier.height(gap))
                Spacer(Modifier.weight(1f))
                FillingSpacesGameNavRow(
                    onNavigatePrev = onNavigatePrev,
                    onNavigateToFillingSpaces = onNavigateToFillingSpaces
                )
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

private val BOARD_MAX_WIDTH = 560.dp
private val COLUMN_SPACING = 8.dp
private val BUTTON_PADDING = 6.dp

/** Share of the width taken by the numbers, which are longer than the names of the families. */
private const val NUMBERS_WEIGHT = 0.6f

/** Numbers on the left and families on the right, as family to text. */
@Composable
private fun PairsBoard(
    left: List<Pair<Int, String>>,
    right: List<Pair<Int, String>>,
    matched: List<Int>,
    selectedLeft: Int?,
    selectedRight: Int?,
    buttonHeight: Dp,
    spacing: Dp,
    onSelect: (family: Int, isLeft: Boolean) -> Unit
) {
    BoxWithConstraints(modifier = Modifier.widthIn(max = BOARD_MAX_WIDTH).fillMaxWidth()) {
        val columnsWidth = maxWidth - COLUMN_SPACING
        // The same size in both columns: the largest one that keeps every text in one line.
        val normal = MaterialTheme.typography.titleSmall.fontSize
        val fontSize = with(LocalDensity.current) {
            minOf(
                normal.toDp(),
                fittingSize(left.map { it.second }, columnsWidth * NUMBERS_WEIGHT - BUTTON_PADDING * 2),
                fittingSize(right.map { it.second }, columnsWidth * (1f - NUMBERS_WEIGHT) - BUTTON_PADDING * 2)
            ).toSp()
        }
        Column(verticalArrangement = Arrangement.spacedBy(spacing)) {
            left.indices.forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(COLUMN_SPACING)
                ) {
                    val (leftFamily, number) = left[row]
                    val (rightFamily, name) = right[row]
                    PairButton(
                        text = number,
                        fontSize = fontSize,
                        selected = selectedLeft == leftFamily,
                        matched = leftFamily in matched,
                        onClick = { onSelect(leftFamily, true) },
                        modifier = Modifier.weight(NUMBERS_WEIGHT).height(buttonHeight)
                    )
                    PairButton(
                        text = name,
                        fontSize = fontSize,
                        selected = selectedRight == rightFamily,
                        matched = rightFamily in matched,
                        onClick = { onSelect(rightFamily, false) },
                        modifier = Modifier.weight(1f - NUMBERS_WEIGHT).height(buttonHeight)
                    )
                }
            }
        }
    }
}

/** Largest text size that keeps each of [texts] inside [width]; separators are narrower than digits. */
private fun fittingSize(texts: List<String>, width: Dp): Dp {
    val widest = texts.maxOf { text -> text.sumOf { if (it == '.' || it == ',') 0.3 else 0.62 } }
    return width / widest.toFloat()
}

@Composable
private fun PairButton(
    text: String,
    fontSize: TextUnit,
    selected: Boolean,
    matched: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val container = when {
        matched -> ButtonYellowDark
        selected -> MaterialTheme.colorScheme.primary
        else -> MaterialTheme.colorScheme.surfaceVariant
    }
    val contentColor = when {
        matched -> OnButtonYellow
        selected -> MaterialTheme.colorScheme.onPrimary
        else -> MaterialTheme.colorScheme.onSurface
    }
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(container)
            .selectable(selected = selected, enabled = !matched, role = Role.Button, onClick = onClick)
            .padding(horizontal = BUTTON_PADDING),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleSmall,
            fontSize = fontSize,
            fontWeight = FontWeight.Bold,
            color = contentColor,
            textAlign = TextAlign.Center,
            maxLines = 1,
            softWrap = false
        )
    }
}
