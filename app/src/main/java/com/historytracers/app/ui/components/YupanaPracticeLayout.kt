// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onPlaced
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.layout.positionInParent
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt

/** Width / height of the yupana board drawn by the practice games. */
const val YUPANA_BOARD_RATIO = 860f / 480f

/**
 * Page of the yupana practice games (addition, subtraction, multiplication), inside [LessonFrame].
 *
 * - Tall windows: one scrolling column (level and exercise, board, step, buttons, message,
 *   instruction). The board takes the height the rest leaves free ([rememberAbacusFit]); the
 *   message has its space reserved from the start ([reservedMessages]), so it never makes the
 *   board change size.
 * - Wide, short windows (landscape): the board fills the body height on the left; the exercise,
 *   step, buttons, message and instruction are on the right, so the active row and the buttons are
 *   on screen together. Only that right column scrolls, and only when it is too tall.
 *
 * On windows too short for everything (small phones, large fonts) the page scrolls just enough to
 * keep the buttons, or the message once one is shown, fully visible.
 *
 * [board] receives the modifier that sizes the board; the screen adds its own size and tap
 * handling after it.
 */
@Composable
fun LessonFrameScope.YupanaPracticeLayout(
    topBar: @Composable () -> Unit,
    instruction: String,
    levelText: String,
    exerciseText: String,
    step: String?,
    message: String?,
    messageColor: Color,
    reservedMessages: List<String>,
    board: @Composable (Modifier) -> Unit,
    buttons: @Composable () -> Unit,
) {
    val density = LocalDensity.current
    var barHeight by remember { mutableStateOf(0.dp) }
    val bodyHeight = (viewportHeight - barHeight).coerceAtLeast(0.dp)
    val scrollState = rememberScrollState()
    val shownMessage = message?.takeIf { it.isNotEmpty() }
    val shownStep = step?.takeIf { it.isNotEmpty() }

    // Scroll position that puts the bottom of the shown message (or, with no message, of the
    // buttons) at the bottom of the scrolling area: 0 whenever it already fits. Aligning to the
    // bottom edge, and recomputing when the content above moves (e.g. the step disappears at the
    // end), keeps the text below (the instruction) out of view instead of showing it cut by the edge.
    var viewportPx by remember { mutableIntStateOf(0) }
    var navBottomPx by remember { mutableIntStateOf(0) }
    var slotTopPx by remember { mutableIntStateOf(0) }
    var messageHeightPx by remember { mutableIntStateOf(0) }
    val gapPx = with(density) { 4.dp.roundToPx() }
    LaunchedEffect(shownMessage, navBottomPx, slotTopPx, messageHeightPx, viewportPx) {
        if (viewportPx == 0) return@LaunchedEffect
        val focusBottom = if (shownMessage == null) navBottomPx else slotTopPx + messageHeightPx
        scrollState.animateScrollTo((focusBottom + gapPx - viewportPx).coerceAtLeast(0))
    }
    val navModifier = Modifier.onPlaced {
        navBottomPx = it.positionInParent().y.roundToInt() + it.size.height
    }

    @Composable
    fun Message() {
        ReservedMessage(
            text = shownMessage,
            reserved = reservedMessages + listOfNotNull(shownMessage),
            modifier = Modifier.onPlaced { slotTopPx = it.positionInParent().y.roundToInt() },
            color = messageColor,
            contentAlignment = Alignment.TopCenter,
            textModifier = Modifier.onSizeChanged { messageHeightPx = it.height }
        )
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .onSizeChanged { barHeight = with(density) { it.height.toDp() } }
        ) {
            topBar()
        }
        BoxWithConstraints(modifier = Modifier.fillMaxWidth().height(bodyHeight)) {
            // Side by side only when the board next to the text leaves the text a wide column.
            val bodyWidth = maxWidth
            val sideBySide = bodyWidth >= maxHeight * 2.4f
            if (sideBySide) {
                Row(modifier = Modifier.fillMaxSize()) {
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .widthIn(max = bodyWidth * 0.5f)
                            .padding(8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        board(Modifier.fillMaxHeight().aspectRatio(YUPANA_BOARD_RATIO, matchHeightConstraintsFirst = true))
                    }
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .onSizeChanged { viewportPx = it.height }
                            .verticalScroll(scrollState)
                            .padding(end = 8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            LevelText(levelText, Modifier)
                            ExerciseChip(exerciseText, verticalPadding = 2.dp)
                        }
                        if (shownStep != null) StepCard(shownStep, Modifier)
                        LessonNavRow(modifier = navModifier, spacing = 8.dp) { buttons() }
                        Message()
                        InstructionText(instruction)
                        LessonFooterSpacer()
                    }
                }
            } else {
                val fit = rememberAbacusFit(bodyHeight, minAbacusHeight = 120.dp)
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .onSizeChanged { viewportPx = it.height }
                        .verticalScroll(scrollState)
                        .abacusContent(fit),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(Modifier.height(8.dp))
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        LevelText(levelText, Modifier)
                        ExerciseChip(exerciseText, verticalPadding = 6.dp)
                    }
                    Spacer(Modifier.height(8.dp))
                    board(
                        Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp)
                            .abacusCanvas(fit, YUPANA_BOARD_RATIO)
                    )
                    Spacer(Modifier.height(12.dp))
                    if (shownStep != null) StepCard(shownStep, Modifier.padding(horizontal = 16.dp))
                    Spacer(Modifier.height(8.dp))
                    LessonNavRow(modifier = navModifier.padding(horizontal = 16.dp), spacing = 8.dp) { buttons() }
                    Spacer(Modifier.height(4.dp))
                    Message()
                    InstructionText(instruction)
                    LessonFooterSpacer()
                }
            }
        }
    }
}

@Composable
private fun InstructionText(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        textAlign = TextAlign.Center,
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
    )
}

@Composable
private fun LevelText(text: String, modifier: Modifier) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary,
        modifier = modifier
    )
}

@Composable
private fun ExerciseChip(text: String, verticalPadding: Dp) {
    Surface(shape = RoundedCornerShape(16.dp), color = Color(0xFF2E241F)) {
        Text(
            text = text,
            color = Color(0xFFF2ECD8),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 24.dp, vertical = verticalPadding)
        )
    }
}

@Composable
private fun StepCard(text: String, modifier: Modifier) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceVariant,
        modifier = modifier
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
        )
    }
}
