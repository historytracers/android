// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import com.historytracers.app.ui.components.ReservedMessage
import com.historytracers.app.ui.components.abacusContent
import com.historytracers.app.ui.components.boardMaxHeight
import com.historytracers.app.ui.components.rememberAbacusFit
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.ExperimentalFoundationApi
import com.historytracers.app.ui.components.LessonFrame
import com.historytracers.app.ui.components.ScreenBackButton
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.graphics.Paint
import android.widget.Toast
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.historytracers.app.data.ContentRepository
import com.historytracers.app.data.ContentResult
import com.historytracers.app.data.UserPreferences
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.LocalUiStrings
import com.historytracers.app.ui.components.AutoSizeTitleText
import com.historytracers.app.ui.components.MarkdownText
import com.historytracers.app.ui.components.ScreenAudioButton
import com.historytracers.app.ui.components.drawYupanaBackground
import com.historytracers.app.ui.components.drawYupanaFrame
import com.historytracers.app.ui.components.drawYupanaRow
import com.historytracers.app.ui.features.hubTitleStringsForLanguage
import com.historytracers.app.ui.features.quipuOnTheYupanaScreenStringsForLanguage
import com.historytracers.app.ui.theme.ButtonYellow
import com.historytracers.app.ui.theme.OnButtonYellow
import kotlinx.coroutines.launch
import kotlin.random.Random

private const val ROWS = 4
private const val COLS = 4
private val COL_VALUES = intArrayOf(5, 3, 2, 1)
private val LEVEL_POSITIONS = intArrayOf(1, 2, 3)
private val LEVEL_MIN = intArrayOf(1, 10, 100)
private val LEVEL_MAX = intArrayOf(9, 99, 999)
private const val QUIPU_RATIO = 1.1f
// Shorter than this, the nine knots of a digit are hard to count on the three-digit level.
private val MIN_QUIPU_HEIGHT: Dp = 180.dp
private const val QUIPU_ON_THE_YUPANA_FILE = "e483f23a-9bfb-4d0e-a446-775166fb4be9"
private const val QUIPU_ON_THE_YUPANA_INTRO_CONTENT_ID = "e570c29b-f5da-4c77-83da-4107e5632e94"
private const val ORIGINAL_TEXT_URL = "https://www.historytracers.org/index.html?page=class_content&arg=0b6ac947-9ec3-4406-a329-54ca128b5e90"

private fun pow10(exp: Int): Int = when (exp) {
    0 -> 1
    1 -> 10
    2 -> 100
    else -> 1000
}

private fun emptyRed(): List<List<Boolean>> = List(ROWS) { List(COLS) { false } }

private fun randomTarget(level: Int): Int =
    Random.nextInt(LEVEL_MIN[level], LEVEL_MAX[level] + 1)

@Composable
fun QuipuOnTheYupanaIntroScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    val s = LocalUiStrings.current
    val xs = quipuOnTheYupanaScreenStringsForLanguage(LocalAppLanguage.current)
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
        when (val result = repo.loadAndParse("$language/$QUIPU_ON_THE_YUPANA_FILE")) {
            is ContentResult.SMGame -> {
                val content = result.data.content
                    ?.firstOrNull { it.id == QUIPU_ON_THE_YUPANA_INTRO_CONTENT_ID }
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
                        lessonId = QUIPU_ON_THE_YUPANA_FILE,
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
                                text = text,
                                modifier = Modifier.fillMaxWidth()
                            )
                        } else {
                            Text(
                                text = xs.intro,
                                style = MaterialTheme.typography.bodyLarge,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Spacer(Modifier.height(12.dp))
                            Text(
                                text = xs.instructions,
                                style = MaterialTheme.typography.bodyMedium,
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

@OptIn(ExperimentalFoundationApi::class, ExperimentalLayoutApi::class)
@Composable
fun QuipuOnTheYupanaScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigateToAnotherWayToCount: (() -> Unit)? = null
) {
    val s = LocalUiStrings.current
    val xs = quipuOnTheYupanaScreenStringsForLanguage(LocalAppLanguage.current)
    val hts = hubTitleStringsForLanguage(LocalAppLanguage.current)
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current
    val preferences = remember { UserPreferences(context) }
    val scope = rememberCoroutineScope()

    val initialScore = remember { currentScore }
    var totalAwarded by remember { mutableIntStateOf(0) }

    fun award(points: Int) {
        if (points <= 0) return
        totalAwarded += points
        onScoreChanged(initialScore + totalAwarded)
    }

    var level by remember { mutableIntStateOf(0) }
    var target by remember { mutableIntStateOf(randomTarget(0)) }
    var red by remember { mutableStateOf(emptyRed()) }
    var message by remember { mutableStateOf("") }
    var levelDone by remember { mutableStateOf(false) }
    var overflowCount by remember { mutableIntStateOf(0) }
    var solvedLevels by remember { mutableStateOf(emptySet<Int>()) }
    var sectionMarked by remember { mutableStateOf(false) }
    var showSourcesMenu by remember { mutableStateOf(false) }

    fun orderName(row: Int): String = when (row) {
        0 -> xs.orderUnits
        1 -> xs.orderTens
        2 -> xs.orderHundreds
        else -> xs.orderThousands
    }

    fun rowDigit(row: Int): Int {
        var value = 0
        for (c in 0 until COLS) if (red[row][c]) value += COL_VALUES[c]
        return value
    }

    fun totalValue(): Int {
        var total = 0
        for (r in 0 until ROWS) total += rowDigit(r) * pow10(r)
        return total
    }

    fun startLevel(newLevel: Int) {
        level = newLevel
        target = randomTarget(newLevel)
        red = emptyRed()
        levelDone = false
        message = xs.msgStart
    }

    fun toggle(row: Int, col: Int) {
        if (levelDone) return
        val candidate = red.map { it.toMutableList() }.toMutableList()
        candidate[row][col] = !candidate[row][col]

        val overflowRow = (0 until ROWS).firstOrNull { r ->
            var value = 0
            for (c in 0 until COLS) if (candidate[r][c]) value += COL_VALUES[c]
            value > 9
        }
        if (overflowRow != null) {
            message = xs.msgOverflow.format(orderName(overflowRow))
            overflowCount++
            return
        }

        red = candidate

        if (totalValue() == target) {
            levelDone = true
            val isNewSolve = level !in solvedLevels
            solvedLevels = solvedLevels + level
            val isLastLevel = level >= LEVEL_POSITIONS.size - 1
            val allSolved = LEVEL_POSITIONS.indices.all { it in solvedLevels }
            message = if (isLastLevel) xs.msgAllLevels else xs.msgLevelComplete
            if (isNewSolve) {
                award(1)
            }
            if (allSolved && !sectionMarked) {
                sectionMarked = true
                scope.launch {                 preferences.markAnotherWayToCountSectionCompleted("quipu_on_the_yupana") }
                scope.launch { preferences.recordLessonCompletion() }
            }
        } else {
            message = xs.msgReading
        }
    }

    LaunchedEffect(Unit) {
        award(1)
        message = xs.msgStart
    }

    // Feedback can be below the visible area (landscape, large fonts): scroll just enough to show
    // the message, and the New number / Next level buttons when a level is solved.
    val messageRequester = remember { BringIntoViewRequester() }
    val doneRequester = remember { BringIntoViewRequester() }
    LaunchedEffect(levelDone) {
        if (levelDone) {
            withFrameNanos { }
            messageRequester.bringIntoView()
            // No-op on short portrait windows, where the buttons are next to the quipu.
            doneRequester.bringIntoView()
        }
    }
    LaunchedEffect(overflowCount) {
        if (overflowCount > 0) {
            withFrameNanos { }
            messageRequester.bringIntoView()
        }
    }

    val positions = LEVEL_POSITIONS[level]
    val targetDigits = (0 until positions).map { (target / pow10(it)) % 10 }
    val markedDigits = (0 until positions).map { rowDigit(it) }
    val orderLabels = (0 until positions).map { orderName(it) }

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
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }

        LessonFrame {
            // A new number starts at the top, where the quipu and the yupana are (the page was
            // scrolled down to the buttons when the previous level was solved).
            val pageScroll = rememberScrollState()
            LaunchedEffect(level, target) { pageScroll.animateScrollTo(0) }
            val fontScale = LocalDensity.current.fontScale
            val bodyHeight = viewportHeight
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val pageWidth = maxWidth - 32.dp
            val yupanaHeight = (pageWidth - 16.dp) * (480f / 860f)
            // Wide, short windows (landscape): the quipu to read and the yupana to mark side by
            // side, with the message and the buttons below.
            val wide = pageWidth >= bodyHeight * 2f
            // Stacked boards need a tall window: a quipu whose knots can be counted, the yupana,
            // the longest message and the buttons (the last two grow with the font).
            val stacked = !wide && bodyHeight >=
                yupanaHeight + MIN_QUIPU_HEIGHT + 56.dp + 96.dp * fontScale +
                88.dp * (fontScale * fontScale)
            val fit = rememberAbacusFit(
                bodyHeight,
                minAbacusHeight = yupanaHeight + 8.dp + MIN_QUIPU_HEIGHT
            )

            val messageSlot: @Composable () -> Unit = {
                // As tall as the longest message from the start, so feedback never moves the page.
                ReservedMessage(
                    text = message.ifEmpty { null },
                    reserved = listOf(xs.msgStart, xs.msgReading, xs.msgLevelComplete, xs.msgAllLevels) +
                        LEVEL_POSITIONS.indices.map { xs.msgOverflow.format(orderName(it)) },
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    contentAlignment = Alignment.TopCenter,
                    textModifier = Modifier.bringIntoViewRequester(messageRequester)
                )
            }
            val newNumberButton: @Composable (Modifier) -> Unit = { buttonModifier ->
                FilledTonalButton(
                    onClick = { startLevel(level) },
                    modifier = buttonModifier,
                    shape = RoundedCornerShape(24.dp),
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = ButtonYellow,
                        contentColor = OnButtonYellow
                    )
                ) {
                    Text(xs.newNumber, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                }
            }
            val nextLevelButton: @Composable (Modifier) -> Unit = { buttonModifier ->
                FilledTonalButton(
                    onClick = {
                        val next = if (level >= LEVEL_POSITIONS.size - 1) 0 else level + 1
                        startLevel(next)
                    },
                    modifier = buttonModifier,
                    enabled = levelDone,
                    shape = RoundedCornerShape(24.dp),
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = ButtonYellow,
                        contentColor = OnButtonYellow
                    )
                ) {
                    Text(xs.nextLevel, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                }
            }
            val quipu: @Composable (Modifier) -> Unit = { boardModifier ->
                QuipuBoard(
                    targetDigits = targetDigits,
                    markedDigits = markedDigits,
                    orderLabels = orderLabels,
                    done = levelDone,
                    modifier = boardModifier
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(pageScroll)
                    .abacusContent(fit)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (!wide && !stacked) {
                    // Short portrait windows (small phones, large fonts): the quipu is as tall as
                    // the yupana and the buttons next to it, so its knots stay easy to count.
                    Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
                        quipu(Modifier.weight(0.3f).fillMaxHeight())
                        Spacer(Modifier.width(8.dp))
                        Column(modifier = Modifier.weight(0.7f)) {
                            YupanaBoard(
                                red = red,
                                onToggle = ::toggle,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Spacer(Modifier.height(8.dp))
                            newNumberButton(Modifier.fillMaxWidth())
                            nextLevelButton(Modifier.fillMaxWidth())
                        }
                    }
                    Spacer(Modifier.height(4.dp))
                    messageSlot()
                } else {
                    if (wide) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            quipu(
                                Modifier
                                    .weight(1f)
                                    // Never taller than its share of the screen; same shape.
                                    .heightIn(max = boardMaxHeight())
                                    .fillMaxWidth(0.78f)
                                    .wrapContentWidth()
                                    .aspectRatio(QUIPU_RATIO)
                            )
                            Spacer(Modifier.width(16.dp))
                            YupanaBoard(
                                red = red,
                                onToggle = ::toggle,
                                modifier = Modifier
                                    .weight(1.6f)
                                    .heightIn(max = boardMaxHeight())
                                    .fillMaxWidth()
                                    .padding(horizontal = 8.dp)
                                    .wrapContentWidth()
                            )
                        }
                    } else {
                        // The quipu takes the height the rest of the page leaves free.
                        val naturalQuipu = pageWidth * 0.78f / QUIPU_RATIO
                        val freeQuipu = fit.maxAbacusHeight - yupanaHeight - 8.dp
                        Column(
                            modifier = Modifier.onSizeChanged { fit.abacusPx = it.height },
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            quipu(
                                Modifier
                                    .height(if (freeQuipu < naturalQuipu) freeQuipu else naturalQuipu)
                                    .aspectRatio(QUIPU_RATIO, matchHeightConstraintsFirst = true)
                            )
                            Spacer(Modifier.height(8.dp))
                            YupanaBoard(
                                red = red,
                                onToggle = ::toggle,
                                modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp)
                            )
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    Column(
                        modifier = Modifier.fillMaxWidth().bringIntoViewRequester(doneRequester),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        messageSlot()
                        Spacer(Modifier.height(4.dp))
                        // Wraps to a second line instead of breaking a label (large fonts).
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(
                                12.dp,
                                Alignment.CenterHorizontally
                            )
                        ) {
                            newNumberButton(Modifier)
                            nextLevelButton(Modifier)
                        }
                    }
                }

                if (onNavigateToAnotherWayToCount != null) {
                    Spacer(Modifier.height(8.dp))
                    FilledTonalButton(
                        onClick = onNavigateToAnotherWayToCount,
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

            }
            }

            Box(
                modifier = Modifier
                    .lessonFooter(Alignment.BottomStart)
                    .padding(bottom = 8.dp, start = 8.dp)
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
                    expanded = showSourcesMenu,
                    onDismissRequest = { showSourcesMenu = false }
                ) {
                    DropdownMenuItem(
                        text = { Text(s.common.originalText) },
                        trailingIcon = {
                            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null)
                        },
                        onClick = {
                            showSourcesMenu = false
                            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                            clipboard.setPrimaryClip(ClipData.newPlainText("URL", ORIGINAL_TEXT_URL))
                            Toast.makeText(context, s.common.copyUrl, Toast.LENGTH_SHORT).show()
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun QuipuBoard(
    targetDigits: List<Int>,
    markedDigits: List<Int>,
    orderLabels: List<String>,
    done: Boolean,
    modifier: Modifier = Modifier
) {
    val labelColor = MaterialTheme.colorScheme.onSurfaceVariant.toArgb()
    Canvas(
        modifier = modifier
    ) {
        val w = size.width
        val h = size.height
        val mainY = h * 0.07f
        val cx = w * 0.72f
        val cordTop = mainY + h * 0.02f
        val cordBottom = h * 0.96f
        val positions = targetDigits.size

        val cordColor = Color(0xFF8B5E3C)
        val knotDefault = Color(0xFF8B5E3C)
        val knotMarked = Color(0xFFE67E22)
        val knotMatch = Color(0xFF27AE60)
        val knotOver = Color(0xFFC0392B)

        drawLine(
            color = cordColor,
            start = Offset(w * 0.08f, mainY),
            end = Offset(w * 0.92f, mainY),
            strokeWidth = h * 0.02f
        )
        drawLine(
            color = cordColor,
            start = Offset(cx, cordTop),
            end = Offset(cx, cordBottom),
            strokeWidth = h * 0.008f
        )

        val labelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = labelColor
            textAlign = Paint.Align.RIGHT
            textSize = 12.sp.toPx()
        }
        // Readable at any font size, but never wider than the space left of the cord.
        val labelRight = cx - h * 0.02f * 1.5f - 4.dp.toPx()
        val widestLabel = orderLabels.maxOfOrNull { labelPaint.measureText(it) } ?: 0f
        if (widestLabel > labelRight) labelPaint.textSize *= labelRight / widestLabel

        val bandHeight = (cordBottom - cordTop) / positions
        for (p in positions - 1 downTo 0) {
            val bandFromTop = positions - 1 - p
            val bandTop = cordTop + bandFromTop * bandHeight
            val digit = targetDigits[p]
            val marked = if (done) digit else markedDigits.getOrElse(p) { 0 }
            val gap = bandHeight / (digit + 1)
            val radius = minOf(gap * 0.36f, h * 0.02f)

            for (k in 0 until digit) {
                val cy = bandTop + gap * (k + 1)
                val color = when {
                    done || (marked > 0 && marked == digit) -> knotMatch
                    marked > digit -> knotOver
                    k < marked -> knotMarked
                    else -> knotDefault
                }
                drawCircle(color = color, radius = radius, center = Offset(cx, cy))
                drawCircle(
                    color = Color.Black.copy(alpha = 0.2f),
                    radius = radius,
                    center = Offset(cx, cy),
                    style = Stroke(width = h * 0.002f)
                )
            }

            drawContext.canvas.nativeCanvas.drawText(
                orderLabels.getOrElse(p) { "" },
                labelRight,
                bandTop + bandHeight / 2f + labelPaint.textSize * 0.35f,
                labelPaint
            )
        }
    }
}

@Composable
private fun YupanaBoard(
    red: List<List<Boolean>>,
    onToggle: (Int, Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Canvas(
        modifier = modifier
            .aspectRatio(860f / 480f)
            .pointerInput(red) {
                detectTapGestures { offset ->
                    val margin = 3f / 860f * size.width
                    val usableWidth = size.width - 2f * margin
                    val colWidth = usableWidth / 4f
                    val rowHeight = (size.height - 6f / 480f * size.height) / ROWS
                    val startX = margin
                    val startY = 3f / 480f * size.height

                    if (offset.x in startX..(startX + 4f * colWidth) &&
                        offset.y in startY..(startY + ROWS * rowHeight)
                    ) {
                        val col = ((offset.x - startX) / colWidth).toInt().coerceIn(0, COLS - 1)
                        val displayRow = ((offset.y - startY) / rowHeight).toInt().coerceIn(0, ROWS - 1)
                        val stateRow = ROWS - 1 - displayRow
                        onToggle(stateRow, col)
                    }
                }
            }
    ) {
        drawYupanaBackground(size)
        drawYupanaFrame(size)

        val margin = 3f / 860f * size.width
        val usableWidth = size.width - 2f * margin
        val colWidth = usableWidth / 4f
        val rowHeight = (size.height - 6f / 480f * size.height) / ROWS
        val startX = margin
        val startY = 3f / 480f * size.height

        for (displayRow in 0 until ROWS) {
            val stateRow = ROWS - 1 - displayRow
            val markedCols = (0 until COLS)
                .filter { red[stateRow][it] }
                .map { it + 1 }
                .toSet()
            drawYupanaRow(
                cellOriginX = startX,
                cellOriginY = startY + displayRow * rowHeight,
                cellWidth = colWidth,
                cellHeight = rowHeight,
                canvasSize = size,
                leftMarkers = markedCols
            )
        }
    }
}
