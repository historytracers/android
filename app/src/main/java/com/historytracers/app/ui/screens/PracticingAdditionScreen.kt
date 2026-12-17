// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import com.historytracers.app.ui.components.BackArrowIcon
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.historytracers.app.data.UserPreferences
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.LocalUiStrings
import com.historytracers.app.ui.components.AutoSizeTitleText
import com.historytracers.app.ui.components.GameIntroScreen
import com.historytracers.app.ui.features.practicingAdditionScreenStringsForLanguage
import com.historytracers.app.ui.features.PlaceValueStrings
import com.historytracers.app.ui.features.PracticingAdditionStrings
import com.historytracers.app.ui.features.abacusWriteStringsForLanguage
import com.historytracers.app.ui.features.hubTitleStringsForLanguage
import com.historytracers.app.ui.features.placeValueStringsForLanguage
import com.historytracers.app.ui.features.practicingAdditionStringsForLanguage
import com.historytracers.app.ui.theme.ButtonYellow
import com.historytracers.app.ui.theme.OnButtonYellow
import kotlin.math.abs
import kotlin.math.sqrt
import kotlin.random.Random
import com.historytracers.app.ui.components.safeOpenUri
import com.historytracers.app.ui.components.LessonFrame
import com.historytracers.app.ui.components.LessonFooterSpacer
import androidx.compose.foundation.layout.heightIn
import com.historytracers.app.ui.components.LessonNavRow

private const val PRACTICING_ADDITION_SMARTPHONE_FILE = "c56578e8-a850-4404-96b9-b6689898f035"
private const val PRACTICING_ADDITION_CONTENT_ID = "d02aad3c-741f-44d6-a406-816c3e8f1a04"

private const val COLUMNS = 9
private const val SOROBAN_UPPER = 1
private const val SOROBAN_LOWER = 4
private const val SUANPAN_UPPER = 2
private const val SUANPAN_LOWER = 5

private data class PaColumnState(val upper: Int = 0, val lower: Int = 0) {
    val value: Int get() = (upper * 5 + lower).coerceIn(0, 9)
    fun normalize(): PaColumnState {
        val d = (upper * 5 + lower).coerceIn(0, 9)
        return PaColumnState(upper = d / 5, lower = d % 5)
    }
}

private fun PaValue(state: List<PaColumnState>): Long {
    var result = 0L
    for (col in state) {
        result = result * 10 + col.value
    }
    return result
}

private data class Exercise(val a: Long, val b: Long) {
    val expected: Long get() = a + b
}

private data class StepInfo(val instruction: String, val targetValue: Long)

private sealed class Level(val maxDigits: Int) {
    data object Units : Level(1)
    data object Tens : Level(2)
    data object Hundreds : Level(3)
    data object Thousands : Level(4)
    data object TenThousands : Level(5)
    data object HundredThousands : Level(6)
    data object Millions : Level(7)
    data object TenMillions : Level(8)
}

private fun levelName(level: Level, ps: PlaceValueStrings): String = when (level) {
    Level.Units -> ps.levelUnits
    Level.Tens -> ps.levelTens
    Level.Hundreds -> ps.levelHundreds
    Level.Thousands -> ps.levelThousands
    Level.TenThousands -> ps.levelTenThousands
    Level.HundredThousands -> ps.levelHundredThousands
    Level.Millions -> ps.levelMillions
    Level.TenMillions -> ps.levelTenMillions
}

private fun placeNames(level: Level, ps: PlaceValueStrings): List<String> = when (level) {
    Level.Units -> listOf(ps.placeUnits)
    Level.Tens -> listOf(ps.placeUnits, ps.placeTens)
    Level.Hundreds -> listOf(ps.placeUnits, ps.placeTens, ps.placeHundreds)
    Level.Thousands -> listOf(ps.placeUnits, ps.placeTens, ps.placeHundreds, ps.placeThousands)
    Level.TenThousands -> listOf(ps.placeUnits, ps.placeTens, ps.placeHundreds, ps.placeThousands, ps.placeTenThousands)
    Level.HundredThousands -> listOf(ps.placeUnits, ps.placeTens, ps.placeHundreds, ps.placeThousands, ps.placeTenThousands, ps.placeHundredThousands)
    Level.Millions -> listOf(ps.placeUnits, ps.placeTens, ps.placeHundreds, ps.placeThousands, ps.placeTenThousands, ps.placeHundredThousands, ps.placeMillions)
    Level.TenMillions -> listOf(ps.placeUnits, ps.placeTens, ps.placeHundreds, ps.placeThousands, ps.placeTenThousands, ps.placeHundredThousands, ps.placeMillions, ps.placeTenMillions)
}

private val levels = listOf(
    Level.Units, Level.Tens, Level.Hundreds, Level.Thousands,
    Level.TenThousands, Level.HundredThousands, Level.Millions,
    Level.TenMillions
)

private fun generateNumbers(level: Level): Exercise {
    val (min, max) = when (level) {
        Level.Units -> 0L to 9L
        Level.Tens -> 1L to 99L
        Level.Hundreds -> 100L to 999L
        Level.Thousands -> 1000L to 9999L
        Level.TenThousands -> 10000L to 99999L
        Level.HundredThousands -> 100000L to 999999L
        Level.Millions -> 1000000L to 9999999L
        Level.TenMillions -> 10000000L to 99999999L
    }
    return Exercise(Random.nextLong(min, max + 1), Random.nextLong(min, max + 1))
}

private fun buildSteps(exercise: Exercise, level: Level, pas: PracticingAdditionStrings, ps: PlaceValueStrings): List<StepInfo> {
    val steps = mutableListOf<StepInfo>()
    val multiplier = when (level) {
        Level.Units -> listOf(1L)
        Level.Tens -> listOf(1L, 10L)
        Level.Hundreds -> listOf(1L, 10L, 100L)
        Level.Thousands -> listOf(1L, 10L, 100L, 1000L)
        Level.TenThousands -> listOf(1L, 10L, 100L, 1000L, 10000L)
        Level.HundredThousands -> listOf(1L, 10L, 100L, 1000L, 10000L, 100000L)
        Level.Millions -> listOf(1L, 10L, 100L, 1000L, 10000L, 100000L, 1000000L)
        Level.TenMillions -> listOf(1L, 10L, 100L, 1000L, 10000L, 100000L, 1000000L, 10000000L)
    }
    val pn = placeNames(level, ps)
    val placeDescription = pn.reversed().joinToString(", ")

    steps.add(StepInfo(pas.stepWriteFirst.format(exercise.a, placeDescription), exercise.a))

    var currentValue = exercise.a

    for (p in 0 until level.maxDigits) {
        val digitB = ((exercise.b / multiplier[p]) % 10).toInt()
        if (digitB == 0) continue

        val digitA = ((currentValue / multiplier[p]) % 10).toInt()
        val total = digitA + digitB

        if (total < 10) {
            currentValue += digitB * multiplier[p]
            steps.add(StepInfo(pas.stepAddTo.format(pn[p], digitB, pn[p], currentValue), currentValue))
        } else {
            val complement = 10 - digitB
            val newValue = currentValue + (multiplier[p] * 10) - (complement * multiplier[p])
            val nextPlace = if (p + 1 < pn.size) pn[p + 1] else ps.placeNext
            steps.add(StepInfo(pas.stepCarrying.format(digitB, pn[p], digitA, digitB, total, complement, pn[p], nextPlace, newValue), newValue))
            currentValue = newValue
        }
    }

    steps.add(StepInfo(pas.stepFinal.format(exercise.a, exercise.b, exercise.expected), exercise.expected))
    return steps
}

@Composable
fun PracticingAdditionScreen(
    onNavigateBack: () -> Unit = {},
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {}
) {
    val s = LocalUiStrings.current
    val ps = placeValueStringsForLanguage(LocalAppLanguage.current)
    val pas = practicingAdditionStringsForLanguage(LocalAppLanguage.current)
    val aws = abacusWriteStringsForLanguage(LocalAppLanguage.current)
    val hts = hubTitleStringsForLanguage(LocalAppLanguage.current)
    var abacusMode by remember { mutableStateOf("soroban") }
    val schyotyBeads = remember { mutableStateOf(List(9) { 0 }) }
    val upperMax = if (abacusMode == "soroban") SOROBAN_UPPER else SUANPAN_UPPER
    val lowerMax = if (abacusMode == "soroban") SOROBAN_LOWER else SUANPAN_LOWER

    val state = remember { mutableStateOf(List(COLUMNS) { PaColumnState() }) }
    var currentLevelIdx by remember { mutableIntStateOf(0) }
    var exercise by remember { mutableStateOf(generateNumbers(levels[0])) }
    var steps by remember { mutableStateOf(buildSteps(exercise, levels[0], pas, ps)) }
    var isFeedbackPositive by remember { mutableStateOf(false) }
    var currentStepIdx by remember { mutableIntStateOf(0) }
    var stepCompleted by remember { mutableStateOf(false) }
    var feedbackMessage by remember { mutableStateOf("") }
    var exerciseStarted by remember { mutableStateOf(false) }
    var finalCongratsShown by remember { mutableStateOf(false) }
    var showFinalCongratsMessage by remember { mutableStateOf(false) }
    var showSourcesMenu by remember { mutableStateOf(false) }
    var showMainTextSubmenu by remember { mutableStateOf(false) }
    var showJessicaSubmenu by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val preferences = remember { UserPreferences(context) }

    LaunchedEffect(finalCongratsShown) {
        if (finalCongratsShown) {
            preferences.recordLessonCompletion()
            preferences.markAbacusSectionCompleted("practicing_addition")
            onScoreChanged(currentScore + 2)
        }
    }

    fun resetExercise() {
        state.value = List(COLUMNS) { PaColumnState() }
        schyotyBeads.value = List(9) { 0 }
        exercise = generateNumbers(levels[currentLevelIdx])
        steps = buildSteps(exercise, levels[currentLevelIdx], pas, ps)
        currentStepIdx = 0
        stepCompleted = false
        feedbackMessage = ""
        isFeedbackPositive = false
        exerciseStarted = false
        finalCongratsShown = false
        showFinalCongratsMessage = false
    }

    fun currentPaValue(): Long = if (abacusMode == "schyoty") {
        var v = 0L
        for (r in 0 until 9) {
            v += schyotyBeads.value[r] * Math.pow(10.0, r.toDouble()).toLong()
        }
        v
    } else {
        PaValue(state.value)
    }

    fun checkStep() {
        if (currentStepIdx >= steps.size) return
        val currentVal = currentPaValue()
        val step = steps[currentStepIdx]

        if (currentVal == step.targetValue) {
            if (!stepCompleted) {
                stepCompleted = true
                if (currentStepIdx == steps.size - 1) {
                    feedbackMessage = pas.feedbackPerfect.format(exercise.a, exercise.b, exercise.expected)
                    isFeedbackPositive = true
                } else {
                    feedbackMessage = pas.feedbackCorrect
                    isFeedbackPositive = true
                }
            }
        } else {
            stepCompleted = false
            if (feedbackMessage.isNotEmpty() && !isFeedbackPositive) {
                feedbackMessage = ""
            }
        }
    }

    fun advanceStep() {
        val currentVal = currentPaValue()
        val currentStepTarget = steps.getOrNull(currentStepIdx)?.targetValue
        if (currentVal != currentStepTarget) return
        val isLastStep = currentStepIdx == steps.size - 1

        if (isLastStep) {
            if (!finalCongratsShown) {
                finalCongratsShown = true
            }
            feedbackMessage = pas.feedbackCongratulations.format(exercise.a, exercise.b, exercise.expected)
            isFeedbackPositive = true
        } else {
            currentStepIdx++
            stepCompleted = false
            feedbackMessage = ""
            isFeedbackPositive = false
        }
    }

    fun toggleLevel() {
        val wasLastLevel = currentLevelIdx == levels.size - 1
        val completed = wasLastLevel && finalCongratsShown
        if (completed && !showFinalCongratsMessage) {
            showFinalCongratsMessage = true
            feedbackMessage = "${s.common.levelCompleteMax} \uD83C\uDF89"
            isFeedbackPositive = true
            return
        }
        showFinalCongratsMessage = false
        currentLevelIdx = (currentLevelIdx + 1) % levels.size
        resetExercise()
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
                IconButton(onClick = onNavigateBack) {
                    BackArrowIcon()
                }
                AutoSizeTitleText(
                    text = pas.practicingAddition,
                    modifier = Modifier.padding(start = 8.dp).weight(1f)
                )
            }
        }

    LessonFrame {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(12.dp))

            Text(
                text = "${s.common.levelPrefix}${levelName(levels[currentLevelIdx], ps)}",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 4.dp)
            )

            Text(
                text = "${exercise.a} + ${exercise.b} = ?",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            // Each mode keeps its button and label together; the options wrap on narrow phones.
            LessonNavRow(modifier = Modifier.padding(bottom = 8.dp)) {
                val modeEnabled = !exerciseStarted || finalCongratsShown
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilledIconButton(
                        onClick = {
                            abacusMode = "soroban"
                            state.value = List(COLUMNS) { PaColumnState() }
                        },
                        enabled = modeEnabled,
                        modifier = Modifier.size(48.dp),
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
                    Text(
                        text = aws.sorobanMode,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilledIconButton(
                        onClick = {
                            abacusMode = "suanpan"
                            state.value = List(COLUMNS) { PaColumnState() }
                        },
                        enabled = modeEnabled,
                        modifier = Modifier.size(48.dp),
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
                    Text(
                        text = aws.suanpanMode,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilledIconButton(
                        onClick = {
                            abacusMode = "schyoty"
                            schyotyBeads.value = List(9) { 0 }
                        },
                        enabled = modeEnabled,
                        modifier = Modifier.size(48.dp),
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
                        text = aws.schyoty,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            if (abacusMode in listOf("soroban", "suanpan")) {
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp)
                        .aspectRatio(860f / 400f)
                        .pointerInput(upperMax, lowerMax, stepCompleted) {
                            detectTapGestures { offset ->
                                if (stepCompleted) return@detectTapGestures
                                val cw = size.width.toFloat()
                                val ch = size.height.toFloat()
                                handlePaAbacusTap(
                                    offset.x, offset.y, cw, ch, state,
                                    COLUMNS, upperMax, lowerMax
                                )
                                if (!exerciseStarted) exerciseStarted = true
                                checkStep()
                            }
                        }
                ) {
                    drawPaAbacusBackground(size)
                    drawPaAbacusFrame(size)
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
                        drawPaAbacusRod(
                            cx = startX + col * colWidth,
                            canvasWidth = size.width,
                            canvasHeight = size.height
                        )
                        drawPaColumnBeads(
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
                        .aspectRatio(640f / 360f)
                        .pointerInput(stepCompleted) {
                            detectTapGestures { offset ->
                                if (stepCompleted) return@detectTapGestures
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
                                            if (!exerciseStarted) exerciseStarted = true
                                            checkStep()
                                            return@detectTapGestures
                                        }
                                    }

                                    for (p in 0 until 10 - cnt) {
                                        val x = inactiveX0 - p * beadStep
                                        if (abs(offset.x - x) < beadR + 5f / 480f * cw) {
                                            schyotyBeads.value = schyotyBeads.value.toMutableList().also { it[r] = 10 - p }
                                            if (!exerciseStarted) exerciseStarted = true
                                            checkStep()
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
                            drawPaSchyotyBead(x, y, beadR, active = true, idx = p)
                        }

                        for (p in 0 until 10 - cnt) {
                            val x = inactiveX0 - p * beadStep
                            drawPaSchyotyBead(x, y, beadR, active = false, idx = 9 - p)
                        }
                    }
                }
            }

            Spacer(Modifier.height(8.dp))

            Surface(
                shape = RoundedCornerShape(40.dp),
                color = Color(0xFF2E241F),
            ) {
                Text(
                    text = "${s.common.valuePrefix}${currentPaValue()}",
                    color = Color(0xFFF2ECD8),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp)
                )
            }

            Spacer(Modifier.height(12.dp))

            if (steps.isNotEmpty() && currentStepIdx < steps.size && !showFinalCongratsMessage) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.padding(horizontal = 16.dp)
                ) {
                    Text(
                        text = "🧮 ${steps[currentStepIdx].instruction}",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }

            Spacer(Modifier.height(4.dp))

            if (steps.isNotEmpty()) {
                Text(
                    text = "${s.common.stepPrefix}${currentStepIdx + 1}/${steps.size}",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(Modifier.height(12.dp))

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    FilledTonalButton(
                        onClick = { resetExercise() },
                        enabled = !exerciseStarted || finalCongratsShown,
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

                    if (!finalCongratsShown) {
                        FilledTonalButton(
                            onClick = { advanceStep() },
                            shape = RoundedCornerShape(24.dp),
                            colors = ButtonDefaults.filledTonalButtonColors(
                                containerColor = ButtonYellow,
                                contentColor = OnButtonYellow
                            )
                        ) {
                            Text(
                                text = s.common.nextStep,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 4.dp)
                            )
                        }
                    }
                }

                FilledTonalButton(
                    onClick = { toggleLevel() },
                    enabled = !exerciseStarted || finalCongratsShown,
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

            if (feedbackMessage.isNotEmpty()) {
                Text(
                    text = feedbackMessage,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (isFeedbackPositive) Color(0xFF2E7D32) else MaterialTheme.colorScheme.error,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 4.dp)
                )
            }

            LessonFooterSpacer()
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
                    expanded = showSourcesMenu && !showMainTextSubmenu && !showJessicaSubmenu,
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
                            clipboard.setPrimaryClip(ClipData.newPlainText("URL", "https://www.historytracers.org/index.html?page=class_content&arg=f91d9720-3085-4e71-ae5d-7e7cf6b7b7b2"))
                            Toast.makeText(context, s.common.copyUrl, Toast.LENGTH_SHORT).show()
                        }
                    )
                    DropdownMenuItem(
                        text = { Text(s.common.goToUrl) },
                        onClick = {
                            showSourcesMenu = false
                            showMainTextSubmenu = false
                            safeOpenUri(uriHandler, "https://www.historytracers.org/index.html?page=class_content&arg=f91d9720-3085-4e71-ae5d-7e7cf6b7b7b2")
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

private fun handlePaAbacusTap(
    x: Float, y: Float,
    cw: Float, ch: Float,
    state: MutableState<List<PaColumnState>>,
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

private fun DrawScope.drawPaAbacusBackground(size: androidx.compose.ui.geometry.Size) {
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

private fun DrawScope.drawPaAbacusFrame(size: androidx.compose.ui.geometry.Size) {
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

private fun DrawScope.drawPaAbacusRod(cx: Float, canvasWidth: Float, canvasHeight: Float) {
    drawLine(
        color = Color(0xFFB08054),
        start = Offset(cx, 8f / 860f * canvasWidth),
        end = Offset(cx, canvasHeight - 10f / 400f * canvasHeight),
        strokeWidth = 3f / 400f * canvasHeight
    )
}

private fun DrawScope.drawPaColumnBeads(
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

private fun DrawScope.drawPaSchyotyBead(x: Float, y: Float, r: Float, active: Boolean, idx: Int) {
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

/** Instructions shown before the PracticingAddition game, so the game screen shows the abacus without scrolling. */
@Composable
fun PracticingAdditionIntroScreen(
    onNavigateBack: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    val language = LocalAppLanguage.current
    val xs = practicingAdditionScreenStringsForLanguage(language)
    GameIntroScreen(
        title = xs.title,
        body = xs.instruction,
        lessonId = PRACTICING_ADDITION_SMARTPHONE_FILE,
        contentId = PRACTICING_ADDITION_CONTENT_ID,
        onNavigateBack = onNavigateBack,
        onNavigateNext = onNavigateNext
    )
}
