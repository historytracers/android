// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import com.historytracers.app.ui.components.ScreenBackButton
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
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
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.historytracers.app.data.ContentRepository
import com.historytracers.app.data.ContentResult
import com.historytracers.app.data.UserPreferences
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.LocalUiStrings
import com.historytracers.app.ui.components.AutoSizeTitleText
import com.historytracers.app.ui.components.MarkdownText
import com.historytracers.app.ui.components.ScreenAudioButton
import com.historytracers.app.ui.features.abacusWriteStringsForLanguage
import com.historytracers.app.ui.features.hubTitleStringsForLanguage
import com.historytracers.app.ui.features.mwStringsForLanguage
import com.historytracers.app.ui.theme.ButtonYellow
import com.historytracers.app.ui.theme.OnButtonYellow
import kotlin.math.abs
import kotlin.math.sqrt
import com.historytracers.app.ui.components.keepButtonsWhole
import com.historytracers.app.ui.components.safeOpenUri
import com.historytracers.app.ui.components.LessonNavRow
import com.historytracers.app.ui.components.LessonFrame
import com.historytracers.app.ui.components.LessonFooterSpacer
import androidx.compose.foundation.layout.heightIn
import androidx.compose.ui.text.style.TextOverflow
import com.historytracers.app.ui.components.rememberAbacusFit
import com.historytracers.app.ui.components.abacusContent
import com.historytracers.app.ui.components.abacusCanvas

private const val COLUMNS = 9
private const val SOROBAN_UPPER = 1
private const val SOROBAN_LOWER = 4
private const val SUANPAN_UPPER = 2
private const val SUANPAN_LOWER = 5
private const val LARGE_NUMBERS_WRITING_FILE = "ad1d299d-9917-4fb6-b53a-dcad6da3b578"
private const val LARGE_NUMBERS_WRITING_CONTENT_ID = "844670df-0f83-4ab0-826e-4e30889e03d1"

private data class LnColumnState(val upper: Int = 0, val lower: Int = 0) {
    val value: Int get() = (upper * 5 + lower).coerceIn(0, 9)
    fun normalize(): LnColumnState {
        val d = (upper * 5 + lower).coerceIn(0, 9)
        return LnColumnState(upper = d / 5, lower = d % 5)
    }
}

private fun LnValue(state: List<LnColumnState>): Long {
    var result = 0L
    for (col in state) {
        result = result * 10 + col.value
    }
    return result
}

private fun getLevelRange(level: Int): LongRange {
    var start = 1L
    repeat(level) { start *= 10L }
    return start..(start * 10L - 1L)
}

@Composable
fun LargeNumbersWritingIntroScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    val s = LocalUiStrings.current
    val aws = abacusWriteStringsForLanguage(LocalAppLanguage.current)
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
        when (val result = repo.loadAndParse("$language/$LARGE_NUMBERS_WRITING_FILE")) {
            is ContentResult.SMGame -> {
                val content = result.data.content
                    ?.firstOrNull { it.id == LARGE_NUMBERS_WRITING_CONTENT_ID }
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
                    text = aws.writingLargeNumbers,
                    modifier = Modifier.padding(start = 8.dp).weight(1f)
                )
                contentId?.let { id ->
                    ScreenAudioButton(
                        lessonId = LARGE_NUMBERS_WRITING_FILE,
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
                                text = aws.largeNumbersWritingInstruction,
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

@Composable
fun LargeNumbersWritingScreen(
    onNavigateBack: () -> Unit = {},
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateToAnotherWayToCount: (() -> Unit)? = null
) {
    val s = LocalUiStrings.current
    val aws = abacusWriteStringsForLanguage(LocalAppLanguage.current)
    val hts = hubTitleStringsForLanguage(LocalAppLanguage.current)
    val ms = mwStringsForLanguage(LocalAppLanguage.current)
    var currentLevel by remember { mutableIntStateOf(1) }
    val state = remember { mutableStateOf(List(COLUMNS) { LnColumnState() }) }
    val targetValue = remember { mutableLongStateOf(getLevelRange(1).random()) }
    val showCongrats = remember { mutableStateOf(false) }
    var completedLevel by remember { mutableIntStateOf(0) }
    var abacusMode by remember { mutableStateOf("soroban") }
    val schyotyBeads = remember { mutableStateOf(List(9) { 0 }) }
    val currentValue = if (abacusMode == "schyoty") {
        var v = 0L
        for (r in 0 until 9) {
            v += schyotyBeads.value[r] * Math.pow(10.0, r.toDouble()).toLong()
        }
        v
    } else {
        LnValue(state.value)
    }
    var stepCompleted by remember { mutableStateOf(false) }
    var feedbackMessage by remember { mutableStateOf("") }
    var isFeedbackPositive by remember { mutableStateOf(false) }
    var showLastLevelMessage by remember { mutableStateOf(false) }
    var hasInteracted by remember { mutableStateOf(false) }
    var showSourcesMenu by remember { mutableStateOf(false) }
    var showMainTextSubmenu by remember { mutableStateOf(false) }
    var showAPalSubmenu by remember { mutableStateOf(false) }
    var showTomokoSubmenu by remember { mutableStateOf(false) }
    var showJessicaSubmenu by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    val preferences = remember { UserPreferences(context) }

    fun advanceLevel() {
        if (currentLevel == 8 && !showLastLevelMessage) {
            showLastLevelMessage = true
            feedbackMessage = ms.mw2LastLevelMessage
            isFeedbackPositive = true
            return
        }
        showLastLevelMessage = false
        currentLevel = if (currentLevel >= 8) 1 else currentLevel + 1
        state.value = List(COLUMNS) { LnColumnState() }
        schyotyBeads.value = List(9) { 0 }
        targetValue.longValue = getLevelRange(currentLevel).random()
        showCongrats.value = false
        completedLevel = 0
        stepCompleted = false
        feedbackMessage = ""
        isFeedbackPositive = false
        hasInteracted = false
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
                    text = aws.writingLargeNumbers,
                    modifier = Modifier.padding(start = 8.dp).weight(1f)
                )
            }
        }

        LessonFrame {
            // Sizes the abacus from the free height, so the buttons fit without scrolling.
            val abacusFit = rememberAbacusFit(viewportHeight)
            // Small phones use the compact value boxes and buttons (as the schyoty mode does).
            val compactControls = viewportHeight < 640.dp
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(lessonScrollState)
                    .abacusContent(abacusFit),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Top
            ) {
            Spacer(Modifier.height(4.dp))

            Column(
                modifier = Modifier,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "${s.common.level}: $currentLevel/8",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                // Compact mode selector: the buttons in one row, followed by the name of the selected abacus.
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.padding(bottom = 6.dp)
                ) {
                    val modeEnabled = !hasInteracted || showCongrats.value
                    FilledIconButton(
                        onClick = {
                            abacusMode = "soroban"
                            state.value = List(COLUMNS) { LnColumnState() }
                        },
                        enabled = modeEnabled,
                        modifier = Modifier.size(40.dp),
                        shape = RoundedCornerShape(24),
                        colors = IconButtonDefaults.filledIconButtonColors(
                            containerColor = if (abacusMode == "soroban") ButtonYellow else MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Text(
                            text = "S",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = if (abacusMode == "soroban") OnButtonYellow else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    FilledIconButton(
                        onClick = {
                            abacusMode = "suanpan"
                            state.value = List(COLUMNS) { LnColumnState() }
                        },
                        enabled = modeEnabled,
                        modifier = Modifier.size(40.dp),
                        shape = RoundedCornerShape(24),
                        colors = IconButtonDefaults.filledIconButtonColors(
                            containerColor = if (abacusMode == "suanpan") ButtonYellow else MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Text(
                            text = "S",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = if (abacusMode == "suanpan") OnButtonYellow else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    FilledIconButton(
                        onClick = {
                            abacusMode = "schyoty"
                            schyotyBeads.value = List(9) { 0 }
                        },
                        enabled = modeEnabled,
                        modifier = Modifier.size(40.dp),
                        shape = RoundedCornerShape(24),
                        colors = IconButtonDefaults.filledIconButtonColors(
                            containerColor = if (abacusMode == "schyoty") ButtonYellow else MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Text(
                            text = "Sc",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = if (abacusMode == "schyoty") OnButtonYellow else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Text(
                        text = when (abacusMode) {
                            "soroban" -> aws.sorobanMode
                            "suanpan" -> aws.suanpanMode
                            else -> aws.schyoty
                        },
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(start = 4.dp)
                    )
                }

                if (abacusMode in listOf("soroban", "suanpan")) {
                    val upperMax = if (abacusMode == "soroban") SOROBAN_UPPER else SUANPAN_UPPER
                    val lowerMax = if (abacusMode == "soroban") SOROBAN_LOWER else SUANPAN_LOWER

                    Canvas(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp)
                            .abacusCanvas(abacusFit, 860f / 400f)
                            .pointerInput(upperMax, lowerMax, stepCompleted) {
                                detectTapGestures { offset ->
                                    if (stepCompleted) return@detectTapGestures
                                    hasInteracted = true
                                    val cw = size.width.toFloat()
                                    val ch = size.height.toFloat()
                                    handleAbacusTap(
                                        offset.x, offset.y, cw, ch, state,
                                        COLUMNS, upperMax, lowerMax
                                    )
                                }
                            }
                    ) {
                        drawAbacusBackground(size)
                        drawAbacusFrame(size)
                        val margin = 28f / 860f * size.width
                        val usableWidth = size.width - 2f * margin
                        val colWidth = usableWidth / COLUMNS
                        val startX = margin + colWidth / 2f
                        val beamY = size.height / 2f - 30f / 400f * size.height
                    val ballRadius = minOf(
                        colWidth * 0.38f,
                        14f / 400f * size.height,
                        14f / 860f * size.width
                    )
                        val dtt = beamY - 28f / 400f * size.height
                        val dtb = beamY + 28f / 400f * size.height
                        for (col in 0 until COLUMNS) {
                            drawAbacusRod(
                                cx = startX + col * colWidth,
                                canvasWidth = size.width,
                                canvasHeight = size.height
                            )
                            drawColumnBeads(
                                cx = startX + col * colWidth,
                                canvasWidth = size.width,
                                canvasHeight = size.height,
                                ballRadius = ballRadius,
                                decimalTrackTop = dtt,
                                decimalTrackBottom = dtb,
                                upperCount = state.value[col].upper,
                                lowerCount = state.value[col].lower,
                                upperMax = upperMax,
                                lowerMax = lowerMax
                            )
                        }
                    }
                } else {
                    Canvas(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp)
                            .abacusCanvas(abacusFit, 640f / 360f)
                            .pointerInput(stepCompleted) {
                                detectTapGestures { offset ->
                                    if (stepCompleted) return@detectTapGestures
                                    hasInteracted = true
                                    val cw = size.width.toFloat()
                                    val ch = size.height.toFloat()
                                    val M = 14f
                                    val wireL = M / 480f * cw
                                    val wireR = (cw - M / 480f * cw)
                                    val areaH = ch - 2f * M / 480f * cw
                                    val rowSp = areaH / (9 + 1)
                                    val beadR = minOf((wireR - wireL) / (10 * 2.6f), rowSp * 0.38f, 14f / 480f * cw)
                                    val beadStep = beadR * 2f + beadR * 0.3f
                                    val activeX0 = wireL + beadR
                                    val inactiveX0 = wireR - beadR

                                    for (r in 0 until 9) {
                                        val y = M / 480f * cw + rowSp * (9 - r)
                                        if (abs(offset.y - y) > beadR + 10f / 480f * cw) continue

                                        val cnt = schyotyBeads.value[r]

                                        for (p in 0 until cnt) {
                                            val x = activeX0 + p * beadStep
                                            if (abs(offset.x - x) < beadR + 5f / 480f * cw) {
                                                schyotyBeads.value = schyotyBeads.value.toMutableList().also { it[r] = p }
                                                return@detectTapGestures
                                            }
                                        }

                                        for (p in 0 until 10 - cnt) {
                                            val x = inactiveX0 - p * beadStep
                                            if (abs(offset.x - x) < beadR + 5f / 480f * cw) {
                                                schyotyBeads.value = schyotyBeads.value.toMutableList().also { it[r] = 10 - p }
                                                return@detectTapGestures
                                            }
                                        }
                                    }
                                }
                            }
                    ) {
                        val cw = size.width
                        val ch = size.height
                        val M = 14f / 480f * cw
                        val wireL = M
                        val wireR = cw - M
                        val areaH = ch - 2f * M
                        val rowSp = areaH / (9 + 1)
                        val beadR = minOf((wireR - wireL) / (10 * 2.6f), rowSp * 0.38f, 14f / 480f * cw)
                        val beadGap = beadR * 0.3f
                        val beadStep = beadR * 2f + beadGap
                        val activeX0 = wireL + beadR
                        val inactiveX0 = wireR - beadR

                        drawRect(color = Color(0xFFFEF5E0), size = size)

                        drawRect(
                            color = Color(0xFFB48B5A),
                            topLeft = Offset(2f, 2f),
                            size = androidx.compose.ui.geometry.Size(cw - 4f, ch - 4f),
                            style = Stroke(width = 2f)
                        )
                        drawRect(
                            color = Color(0xFFF9EEC7),
                            topLeft = Offset(5f, 5f),
                            size = androidx.compose.ui.geometry.Size(cw - 10f, ch - 10f),
                            style = Stroke(width = 1.5f)
                        )

                        for (r in 0 until 9) {
                            val y = M + rowSp * (9 - r)
                            drawLine(color = Color(0xFFB08054), start = Offset(wireL, y), end = Offset(wireR, y), strokeWidth = 2f)
                            drawLine(color = Color(0xFFE9C48B), start = Offset(wireL, y), end = Offset(wireR, y), strokeWidth = 1f)

                            val cnt = schyotyBeads.value[r]

                            for (p in 0 until cnt) {
                                val x = activeX0 + p * beadStep
                                drawSchyotyBead(x, y, beadR, active = true, idx = p)
                            }

                            for (p in 0 until 10 - cnt) {
                                val x = inactiveX0 - p * beadStep
                                drawSchyotyBead(x, y, beadR, active = false, idx = 9 - p)
                            }
                        }
                    }
                }

                val isSchyoty = abacusMode == "schyoty"
                val compact = isSchyoty || compactControls

                Spacer(Modifier.height(if (compact) 8.dp else 16.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(if (compact) 8.dp else 16.dp),
                    verticalAlignment = Alignment.Top,
                    modifier = Modifier.padding(horizontal = if (compact) 16.dp else 24.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(if (compact) 24.dp else 40.dp),
                        color = Color(0xFF2E241F),
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = s.common.value,
                                color = Color(0xFFF2ECD8),
                                style = if (compact) MaterialTheme.typography.labelSmall else MaterialTheme.typography.titleSmall,
                                modifier = Modifier.padding(start = if (compact) 12.dp else 24.dp, end = if (compact) 12.dp else 24.dp, top = if (compact) 4.dp else 8.dp)
                            )
                            Text(
                                text = "$currentValue",
                                color = Color(0xFFF2ECD8),
                                style = if (compact) MaterialTheme.typography.titleMedium else MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(start = if (compact) 12.dp else 24.dp, end = if (compact) 12.dp else 24.dp, bottom = if (compact) 4.dp else 8.dp)
                            )
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(if (compact) 24.dp else 40.dp),
                        color = Color(0xFFFFF9E6),
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = s.common.write,
                                color = Color(0xFF2E241F),
                                style = if (compact) MaterialTheme.typography.labelSmall else MaterialTheme.typography.titleSmall,
                                modifier = Modifier.padding(start = if (compact) 12.dp else 24.dp, end = if (compact) 12.dp else 24.dp, top = if (compact) 4.dp else 8.dp)
                            )
                            Text(
                                text = "${targetValue.longValue}",
                                color = Color(0xFF2E241F),
                                style = if (compact) MaterialTheme.typography.titleMedium else MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(start = if (compact) 12.dp else 24.dp, end = if (compact) 12.dp else 24.dp, bottom = if (compact) 4.dp else 8.dp)
                            )
                        }
                    }
                }

                Spacer(Modifier.height(if (compact) 6.dp else 12.dp))
                val btnTextStyle = if (compact) MaterialTheme.typography.titleSmall else MaterialTheme.typography.titleMedium
                val btnPadding = if (compact) Modifier.padding(horizontal = 2.dp) else Modifier.padding(horizontal = 4.dp)

                // Reset, New Exercise and Next Level in one wrapping row.
                LessonNavRow(spacing = 8.dp) {
                    FilledTonalButton(
                        onClick = {
                            state.value = List(COLUMNS) { LnColumnState() }
                            schyotyBeads.value = List(9) { 0 }
                            showCongrats.value = false
                            completedLevel = 0
                            stepCompleted = false
                            feedbackMessage = ""
                            isFeedbackPositive = false
                            showLastLevelMessage = false
                            hasInteracted = false
                        },
                        shape = RoundedCornerShape(24.dp),
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = ButtonYellow,
                            contentColor = OnButtonYellow
                        )
                    ) {
                        Text(
                            text = s.common.reset,
                            style = btnTextStyle,
                            fontWeight = FontWeight.Bold,
                            modifier = btnPadding
                        )
                    }

                    FilledTonalButton(
                        onClick = {
                            state.value = List(COLUMNS) { LnColumnState() }
                            schyotyBeads.value = List(9) { 0 }
                            targetValue.longValue = getLevelRange(currentLevel).random()
                            showCongrats.value = false
                            completedLevel = 0
                            stepCompleted = false
                            feedbackMessage = ""
                            isFeedbackPositive = false
                            showLastLevelMessage = false
                            hasInteracted = false
                        },
                        shape = RoundedCornerShape(24.dp),
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = ButtonYellow,
                            contentColor = OnButtonYellow
                        )
                    ) {
                        Text(
                            text = s.common.newExercise,
                            style = btnTextStyle,
                            fontWeight = FontWeight.Bold,
                            modifier = btnPadding
                        )
                    }

                    if (!hasInteracted || stepCompleted) {
                        FilledTonalButton(
                            onClick = { advanceLevel() },
                            shape = RoundedCornerShape(24.dp),
                            colors = ButtonDefaults.filledTonalButtonColors(
                                containerColor = ButtonYellow,
                                contentColor = OnButtonYellow
                            )
                        ) {
                            Text(
                                text = s.common.nextLevel,
                                style = btnTextStyle,
                                fontWeight = FontWeight.Bold,
                                modifier = btnPadding
                            )
                        }
                    }
                }

                if (showCongrats.value && completedLevel > 0 && !showLastLevelMessage || feedbackMessage.isNotEmpty()) {
                    if (showCongrats.value && completedLevel > 0 && !showLastLevelMessage) {
                        Text(
                            text = "\uD83C\uDF89\uD83C\uDF89\uD83C\uDF89 ${hts.congratulationTitle} \uD83C\uDF89\uD83C\uDF89\uD83C\uDF89",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF2E7D32),
                            modifier = Modifier.padding(horizontal = 32.dp)
                        )
                        Spacer(Modifier.height(8.dp))
                        val levelText = if (completedLevel == 8) {
                            s.common.levelCompleteMax
                        } else {
                            s.common.levelComplete.format(completedLevel)
                        }
                        Text(
                            text = levelText,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF2E7D32),
                            modifier = Modifier.padding(horizontal = 32.dp)
                        )
                    }
                    if (feedbackMessage.isNotEmpty()) {
                        Text(
                            text = feedbackMessage,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = if (isFeedbackPositive) Color(0xFF2E7D32) else Color(0xFFC62828),
                            modifier = Modifier.padding(horizontal = 32.dp)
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

                Spacer(Modifier.height(4.dp))
            }

            LessonFooterSpacer()
        }

        LaunchedEffect(currentValue, targetValue.longValue) {
            if (currentValue == targetValue.longValue && !showCongrats.value) {
                showCongrats.value = true
                completedLevel = currentLevel
                onScoreChanged(currentScore + 2)
                preferences.recordLessonCompletion()
                preferences.markAnotherWayToCountSectionCompleted("large_numbers_writing")
                stepCompleted = true
                isFeedbackPositive = true
            }
        }

            Box(
                modifier = Modifier
                    .lessonFooter(Alignment.BottomStart)
                    .padding(bottom = 8.dp, start = 8.dp)
            ) {
                val uriHandler = LocalUriHandler.current
                val context = LocalContext.current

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
                    expanded = showSourcesMenu && !showMainTextSubmenu && !showAPalSubmenu && !showTomokoSubmenu && !showJessicaSubmenu,
                    onDismissRequest = { showSourcesMenu = false }
                ) {
                    DropdownMenuItem(
                        text = { Text(hts.jessicaAmarteifio) },
                        trailingIcon = {
                            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null)
                        },
                        onClick = { showJessicaSubmenu = true }
                    )
                    DropdownMenuItem(
                        text = { Text(hts.aPal) },
                        trailingIcon = {
                            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null)
                        },
                        onClick = { showAPalSubmenu = true }
                    )
                    DropdownMenuItem(
                        text = { Text(hts.tomokoHoult) },
                        trailingIcon = {
                            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null)
                        },
                        onClick = { showTomokoSubmenu = true }
                    )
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
                            clipboard.setPrimaryClip(ClipData.newPlainText("URL", "https://www.historytracers.org/index.html?page=class_content&arg=4dc32200-392c-4d20-ae2d-0089b3c288bb"))
                            Toast.makeText(context, s.common.copyUrl, Toast.LENGTH_SHORT).show()
                        }
                    )
                    DropdownMenuItem(
                        text = { Text(s.common.goToUrl) },
                        onClick = {
                            showSourcesMenu = false
                            showMainTextSubmenu = false
                            safeOpenUri(uriHandler, "https://www.historytracers.org/index.html?page=class_content&arg=4dc32200-392c-4d20-ae2d-0089b3c288bb")
                        }
                    )
                }

                DropdownMenu(
                    expanded = showSourcesMenu && showAPalSubmenu,
                    onDismissRequest = { showAPalSubmenu = false }
                ) {
                    DropdownMenuItem(
                        text = { Text(s.common.copyUrl) },
                        onClick = {
                            showSourcesMenu = false
                            showAPalSubmenu = false
                            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                            clipboard.setPrimaryClip(ClipData.newPlainText("URL", "https://www.apalconnect.org/wp-content/uploads/2018/12/Chinese-Abacus-Introduction.pdf"))
                            Toast.makeText(context, s.common.copyUrl, Toast.LENGTH_SHORT).show()
                        }
                    )
                    DropdownMenuItem(
                        text = { Text(s.common.goToUrl) },
                        onClick = {
                            showSourcesMenu = false
                            showAPalSubmenu = false
                            safeOpenUri(uriHandler, "https://www.apalconnect.org/wp-content/uploads/2018/12/Chinese-Abacus-Introduction.pdf")
                        }
                    )
                }

                DropdownMenu(
                    expanded = showSourcesMenu && showTomokoSubmenu,
                    onDismissRequest = { showTomokoSubmenu = false }
                ) {
                    DropdownMenuItem(
                        text = { Text(s.common.copyUrl) },
                        onClick = {
                            showSourcesMenu = false
                            showTomokoSubmenu = false
                            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                            clipboard.setPrimaryClip(ClipData.newPlainText("URL", "https://www.youtube.com/watch?v=-br2yp3tQ1M"))
                            Toast.makeText(context, s.common.copyUrl, Toast.LENGTH_SHORT).show()
                        }
                    )
                    DropdownMenuItem(
                        text = { Text(s.common.goToUrl) },
                        onClick = {
                            showSourcesMenu = false
                            showTomokoSubmenu = false
                            safeOpenUri(uriHandler, "https://www.youtube.com/watch?v=-br2yp3tQ1M")
                        }
                    )
                }

                DropdownMenu(
                    expanded = showSourcesMenu && showJessicaSubmenu,
                    onDismissRequest = { showJessicaSubmenu = false }
                ) {
                    DropdownMenuItem(
                        text = { Text(s.common.copyUrl) },
                        onClick = {
                            showSourcesMenu = false
                            showJessicaSubmenu = false
                            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                            clipboard.setPrimaryClip(ClipData.newPlainText("URL", "https://www.researchgate.net/publication/373989506_FACILITATORS'_GUIDE_TO_THE_MS_II_A_MODIFIED_S'CHYOTY_ABACUS"))
                            Toast.makeText(context, s.common.copyUrl, Toast.LENGTH_SHORT).show()
                        }
                    )
                    DropdownMenuItem(
                        text = { Text(s.common.goToUrl) },
                        onClick = {
                            showSourcesMenu = false
                            showJessicaSubmenu = false
                            safeOpenUri(uriHandler, "https://www.researchgate.net/publication/373989506_FACILITATORS'_GUIDE_TO_THE_MS_II_A_MODIFIED_S'CHYOTY_ABACUS")
                        }
                    )
                }
            }
        }
    }
}

private fun handleAbacusTap(
    x: Float, y: Float,
    cw: Float, ch: Float,
    state: MutableState<List<LnColumnState>>,
    columns: Int,
    upperMax: Int,
    lowerMax: Int
) {
    val margin = 28f / 860f * cw
    val usableWidth = cw - 2f * margin
    val colW = usableWidth / columns
    val startX = margin + colW / 2f
    val beamY = ch / 2f - 30f / 400f * ch
    val bR = minOf(colW * 0.38f, 14f / 400f * ch, 14f / 860f * cw)
    val dtt = beamY - 28f / 400f * ch
    val dtb = beamY + 28f / 400f * ch

    var colHit = -1
    for (i in 0 until columns) {
        if (abs(x - (startX + i * colW)) < colW * 0.45f) {
            colHit = i
            break
        }
    }

    if (colHit < 0) return

    val cx = startX + colHit * colW
    var handled = false

    for (bi in 0 until upperMax) {
        val activeY = dtt - 6f / 400f * ch - bi * 22f / 400f * ch
        val inactiveY = dtt - 100f / 400f * ch - bi * 22f / 400f * ch
        val beadY = if (bi < state.value[colHit].upper) activeY else inactiveY
        if (sqrt((x - cx) * (x - cx) + (y - beadY) * (y - beadY)) < bR + 8f / 400f * ch && y < dtt - 2f / 400f * ch) {
            val cur = state.value[colHit].upper
            val newUpper = if (bi < cur) bi else bi + 1
            state.value = state.value.toMutableList().also {
                it[colHit] = it[colHit].copy(upper = newUpper.coerceIn(0, upperMax)).normalize()
            }
            handled = true
            break
        }
    }

    if (!handled) {
        for (bi in 0 until lowerMax) {
            val activeY = dtb + 8f / 400f * ch + bi * 22f / 400f * ch
            val inactiveY = activeY + 87f / 400f * ch
            val beadY = if (bi < state.value[colHit].lower) activeY else inactiveY
            if (sqrt((x - cx) * (x - cx) + (y - beadY) * (y - beadY)) < bR + 8f / 400f * ch && y > dtb + 2f / 400f * ch) {
                val cur = state.value[colHit].lower
                val newLower = if (bi < cur) bi else bi + 1
                state.value = state.value.toMutableList().also {
                    it[colHit] = it[colHit].copy(
                        lower = newLower.coerceIn(0, lowerMax)
                    ).normalize()
                }
                break
            }
        }
    }
}

private fun DrawScope.drawAbacusBackground(size: androidx.compose.ui.geometry.Size) {
    drawRect(color = Color(0xFFFEF5E0), size = size)
    val beamY = size.height / 2f - 30f / 400f * size.height
    val decimalTrackTop = beamY - 28f / 400f * size.height
    val decimalTrackBottom = beamY + 28f / 400f * size.height

    drawRect(
        color = Color(0xFFDAC894).copy(alpha = 0.4f),
        topLeft = Offset(5f / 860f * size.width, decimalTrackTop),
        size = androidx.compose.ui.geometry.Size(
            size.width - 10f / 860f * size.width,
            decimalTrackBottom - decimalTrackTop
        )
    )
    drawRect(
        color = Color(0xFFB59762),
        topLeft = Offset(6f / 860f * size.width, decimalTrackTop + 2f / 400f * size.height),
        size = androidx.compose.ui.geometry.Size(
            size.width - 12f / 860f * size.width,
            decimalTrackBottom - decimalTrackTop - 4f / 400f * size.height
        ),
        style = Stroke(width = 2f / 400f * size.height)
    )

    drawLine(
        color = Color(0xFFC9A05A),
        start = Offset(8f / 860f * size.width, beamY),
        end = Offset(size.width - 8f / 860f * size.width, beamY),
        strokeWidth = 3f / 400f * size.height
    )

    drawRect(
        color = Color(0xFFC9A86B),
        topLeft = Offset(5f / 860f * size.width, beamY - 6f / 400f * size.height),
        size = androidx.compose.ui.geometry.Size(
            size.width - 10f / 860f * size.width,
            12f / 400f * size.height
        )
    )
    drawRect(
        color = Color(0xFFE5C28E),
        topLeft = Offset(5f / 860f * size.width, beamY - 4f / 400f * size.height),
        size = androidx.compose.ui.geometry.Size(
            size.width - 10f / 860f * size.width,
            8f / 400f * size.height
        )
    )
    drawRect(
        color = Color(0xFFF5E2B0),
        topLeft = Offset(5f / 860f * size.width, beamY - 2f / 400f * size.height),
        size = androidx.compose.ui.geometry.Size(
            size.width - 10f / 860f * size.width,
            4f / 400f * size.height
        )
    )
}

private fun DrawScope.drawAbacusFrame(size: androidx.compose.ui.geometry.Size) {
    drawRect(
        color = Color(0xFFF9EEC7),
        topLeft = Offset(5f / 860f * size.width, 5f / 400f * size.height),
        size = androidx.compose.ui.geometry.Size(
            size.width - 10f / 860f * size.width,
            size.height - 30f / 400f * size.height
        ),
        style = Stroke(width = 2.5f / 400f * size.height)
    )
    drawRect(
        color = Color(0xFFB48B5A),
        topLeft = Offset(3f / 860f * size.width, 3f / 400f * size.height),
        size = androidx.compose.ui.geometry.Size(
            size.width - 6f / 860f * size.width,
            size.height - 6f / 400f * size.height
        ),
        style = Stroke(width = 1.8f / 400f * size.height)
    )
}

private fun DrawScope.drawAbacusRod(cx: Float, canvasWidth: Float, canvasHeight: Float) {
    drawLine(
        color = Color(0xFFB08054),
        start = Offset(cx, 8f / 860f * canvasWidth),
        end = Offset(cx, canvasHeight - 10f / 400f * canvasHeight),
        strokeWidth = 3f / 400f * canvasHeight
    )
}

private fun DrawScope.drawColumnBeads(
    cx: Float,
    canvasWidth: Float,
    canvasHeight: Float,
    ballRadius: Float,
    decimalTrackTop: Float,
    decimalTrackBottom: Float,
    upperCount: Int,
    lowerCount: Int,
    upperMax: Int,
    lowerMax: Int
) {
    for (i in 0 until upperMax) {
        val activeY = decimalTrackTop - 6f / 400f * canvasHeight - i * 22f / 400f * canvasHeight
        val inactiveY = decimalTrackTop - 100f / 400f * canvasHeight - i * 22f / 400f * canvasHeight
        val beadActive = i < upperCount
        val by = if (beadActive) activeY else inactiveY

        drawCircle(color = Color(0xFFC03A28), radius = ballRadius, center = Offset(cx, by))
        drawCircle(color = Color(0xFFF06A50), radius = ballRadius * 0.85f, center = Offset(cx, by))
        drawCircle(color = Color(0xFF4A2018), radius = ballRadius, center = Offset(cx, by), style = Stroke(width = 1.5f / 400f * canvasHeight))
        drawCircle(color = Color(0xFFFFEAD4), radius = 3f / 860f * canvasWidth, center = Offset(cx - 3f / 860f * canvasWidth, by - 3f / 400f * canvasHeight))
    }

    for (i in 0 until lowerMax) {
        val activeY = decimalTrackBottom + 8f / 400f * canvasHeight + i * 22f / 400f * canvasHeight
        val inactiveY = activeY + 87f / 400f * canvasHeight
        val beadActive = i < lowerCount
        val by = if (beadActive) activeY else inactiveY

        drawCircle(color = Color(0xFF3A6068), radius = ballRadius - 0.5f / 400f * canvasHeight, center = Offset(cx, by))
        drawCircle(color = Color(0xFF7DA0AE), radius = (ballRadius - 0.5f / 400f * canvasHeight) * 0.85f, center = Offset(cx, by))
        drawCircle(color = Color(0xFF1A3A3A), radius = ballRadius - 0.5f / 400f * canvasHeight, center = Offset(cx, by), style = Stroke(width = 1.2f / 400f * canvasHeight))
        drawCircle(color = Color(0xFFC8E2EC), radius = 2.5f / 860f * canvasWidth, center = Offset(cx - 2.5f / 860f * canvasWidth, by - 2.5f / 400f * canvasHeight))
    }
}

private fun DrawScope.drawSchyotyBead(x: Float, y: Float, r: Float, active: Boolean, idx: Int) {
    val isSpecial = idx == 4 || idx == 5
    val baseColor = if (isSpecial) {
        if (active) Color(0xFF808080) else Color(0xFF606060)
    } else {
        if (active) Color(0xFFB08030) else Color(0xFF8A7050)
    }
    val highlightColor = if (isSpecial) {
        if (active) Color(0xFFD0D0D0) else Color(0xFFA0A0A0)
    } else {
        if (active) Color(0xFFF5C860) else Color(0xFFD4BC98)
    }
    val strokeColor = if (isSpecial) {
        if (active) Color(0xFF3A3A3A) else Color(0xFF2A2A2A)
    } else {
        if (active) Color(0xFF6A4A1A) else Color(0xFF5A4030)
    }

    drawCircle(color = baseColor, radius = r, center = Offset(x, y))
    drawCircle(color = highlightColor, radius = r * 0.85f, center = Offset(x, y))
    drawCircle(color = strokeColor, radius = r, center = Offset(x, y), style = Stroke(width = if (active) 1.5f else 1f))
    drawCircle(
        color = if (isSpecial) Color(0x99E6E6E6) else Color(0x99FFEBBE),
        radius = r * 0.25f,
        center = Offset(x - r * 0.25f, y - r * 0.25f)
    )
}
