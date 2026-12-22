// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.LocalUiStrings
import com.historytracers.app.ui.components.LessonNavRow
import com.historytracers.app.ui.components.ReservedMessage
import com.historytracers.app.ui.components.ReservedSlot
import com.historytracers.app.ui.components.rememberDropdownFieldWidth
import com.historytracers.app.ui.features.bodyExerciseStringsForLanguage
import com.historytracers.app.ui.features.miscStringsForLanguage
import com.historytracers.app.ui.theme.ButtonYellow
import com.historytracers.app.ui.theme.OnButtonYellow

/**
 * Body shared by the Exercising Multiplication levels, below the top bar: the instructions, the
 * written multiplication next to the animated [figure], the controls and the completion message.
 *
 * In portrait everything is one scrolling page. In landscape the multiplication and the figure
 * stay on the left, always visible, and the controls scroll on the right with the buttons first.
 */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class, ExperimentalFoundationApi::class)
@Composable
internal fun ExercisingMultiplicationBody(
    description: String,
    topValue: Int,
    bottomValue: Int,
    result: Int,
    /** Font size of the written multiplication. */
    numberSize: TextUnit,
    /** Multiplication tables offered besides "Randomly" (-1). */
    tables: List<Int>,
    selectedTable: Int,
    onTableSelected: (Int) -> Unit,
    speed: Float,
    onSpeedChange: (Float) -> Unit,
    isPlaying: Boolean,
    finished: Boolean,
    onNewExercise: () -> Unit,
    onDoExercise: () -> Unit,
    /** Share of the body height the figure takes in portrait, kept inside [figureHeights]. */
    figureFraction: Float,
    figureHeights: ClosedRange<Dp>,
    figure: @Composable (Modifier) -> Unit
) {
    val s = LocalUiStrings.current
    val bs = bodyExerciseStringsForLanguage(LocalAppLanguage.current)
    val mcs = miscStringsForLanguage(LocalAppLanguage.current)
    val density = LocalDensity.current

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val wide = maxWidth >= maxHeight * 2f

        val instructions: @Composable () -> Unit = {
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp, bottom = 8.dp)
            )
        }

        val messageRequester = remember { BringIntoViewRequester() }
        val controlsScroll = rememberScrollState()
        LaunchedEffect(finished) {
            // The message can be below the visible area on small phones.
            withFrameNanos { }
            if (finished) messageRequester.bringIntoView() else controlsScroll.animateScrollTo(0)
        }

        // The written multiplication; [lineHeight] is the height of each of its three lines.
        val multiplication: @Composable (Dp) -> Unit = { lineHeight ->
            // A line is 40 sp high for a number of [numberSize]: the same proportion at any size.
            val numberStyle = with(density) {
                MaterialTheme.typography.headlineLarge.copy(
                    fontSize = (lineHeight * (numberSize.value / 40f)).toSp(),
                    lineHeight = lineHeight.toSp()
                )
            }
            // Room for two digits, whatever the size.
            val cell = maxOf(35.dp, lineHeight * 0.9f)
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.width(cell))
                    Text(
                        text = "$topValue",
                        style = numberStyle,
                        modifier = Modifier.width(cell),
                        textAlign = TextAlign.Center
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.width(cell), contentAlignment = Alignment.Center) {
                        Text("×", style = numberStyle)
                    }
                    Text(
                        text = "$bottomValue",
                        style = numberStyle,
                        modifier = Modifier.width(cell),
                        textAlign = TextAlign.Center
                    )
                }
                Box(Modifier.width(120.dp)) { Divider(thickness = 4.dp) }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.width(cell))
                    Text(
                        text = "$result",
                        style = numberStyle,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.width(cell),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        // In landscape the completion message covers its place.
        val tableEnabled = !isPlaying && !(wide && finished)
        val tableSelector: @Composable () -> Unit = {
            // Wraps the field under the label when both do not fit (small phones, large fonts),
            // so the field always keeps the width of its longest option.
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text("${mcs.multiplicationTable}:", style = MaterialTheme.typography.bodySmall, modifier = Modifier.align(Alignment.CenterVertically))

                var expanded by remember { mutableStateOf(false) }
                // Wide enough for the longest option ("Randomly" in each language).
                val tableFieldWidth = rememberDropdownFieldWidth(listOf(bs.randomly), MaterialTheme.typography.bodyMedium)
                ExposedDropdownMenuBox(
                    expanded = expanded,
                    onExpandedChange = { if (tableEnabled) expanded = !expanded }
                ) {
                    OutlinedTextField(
                        value = if (selectedTable == -1) bs.randomly else "$selectedTable",
                        onValueChange = {},
                        readOnly = true,
                        enabled = tableEnabled,
                        textStyle = MaterialTheme.typography.bodyMedium,
                        singleLine = true,
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                        modifier = Modifier.menuAnchor().width(tableFieldWidth)
                    )
                    ExposedDropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text(bs.randomly) },
                            onClick = { expanded = false; onTableSelected(-1) }
                        )
                        for (table in tables) {
                            DropdownMenuItem(
                                text = { Text("$table") },
                                onClick = { expanded = false; onTableSelected(table) }
                            )
                        }
                    }
                }
            }
        }

        val speedSlider: @Composable () -> Unit = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth().widthIn(max = 360.dp)
            ) {
                Text(bs.slowly, style = MaterialTheme.typography.bodySmall)
                Slider(
                    value = speed,
                    onValueChange = { if (!isPlaying) onSpeedChange(it) },
                    valueRange = 600f..1600f,
                    modifier = Modifier.weight(1f),
                    enabled = !isPlaying
                )
                Text(bs.fast, style = MaterialTheme.typography.bodySmall)
            }
        }

        // Compact in landscape, where both must fit next to the hands on small phones.
        val buttonStyle = if (wide) MaterialTheme.typography.titleSmall else MaterialTheme.typography.titleMedium
        val buttonPadding = if (wide) {
            PaddingValues(horizontal = 10.dp, vertical = 8.dp)
        } else {
            ButtonDefaults.ContentPadding
        }
        val exerciseButtons: @Composable () -> Unit = {
            FilledTonalButton(
                onClick = { onNewExercise() },
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.filledTonalButtonColors(
                    containerColor = ButtonYellow,
                    contentColor = OnButtonYellow
                ),
                contentPadding = buttonPadding,
                enabled = !isPlaying
            ) {
                Text(
                    text = s.common.newExercise,
                    style = buttonStyle,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
            }

            FilledTonalButton(
                onClick = { onDoExercise() },
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.filledTonalButtonColors(
                    containerColor = ButtonYellow,
                    contentColor = OnButtonYellow
                ),
                contentPadding = buttonPadding,
                enabled = !isPlaying
            ) {
                Text(
                    text = bs.doExercise,
                    style = buttonStyle,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
            }
        }

        val completionMessage: @Composable () -> Unit = {
            ReservedMessage(
                text = if (finished) bs.exercisingAdditionCompletionMessage else null,
                reserved = listOf(bs.exercisingAdditionCompletionMessage),
                modifier = Modifier.padding(top = 8.dp),
                textModifier = Modifier.bringIntoViewRequester(messageRequester)
            )
        }

        val normalLine = with(density) { 40.sp.toDp() }
        if (wide) {
            // Wide, short window (landscape): the multiplication and the hands stay on the left at
            // the full body height; on the right, the buttons and the completion message come first,
            // so they are on screen together with the hands, and the rest follows by scrolling.
            // Never negative: the window can be almost flat (split screen, or while it is resizing).
            val availableLine = ((maxHeight - 12.dp) / 3).coerceAtLeast(12.dp)
            Row(
                modifier = Modifier.fillMaxSize().padding(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                multiplication(if (availableLine < normalLine) availableLine else normalLine)
                figure(Modifier.weight(0.45f).fillMaxHeight())
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .verticalScroll(controlsScroll)
                        .padding(vertical = 4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Not LessonNavRow: it moves itself below the edge on pages that overflow.
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
                    ) { exerciseButtons() }
                    // The message takes the table selector's place until New Exercise is pressed: no
                    // empty gap, and it shows up right below the buttons.
                    Box(contentAlignment = Alignment.TopCenter) {
                        ReservedSlot(visible = !finished) { tableSelector() }
                        completionMessage()
                    }
                    speedSlider()
                    instructions()
                }
            }
        } else {
            // The instructions are always shown whole: when the page does not fit, the whole page
            // scrolls instead of squeezing (cutting) the text. The completion message has a slot
            // reserved below the controls, so it never covers them.
            val figureHeight = (maxHeight * figureFraction).coerceIn(figureHeights)
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                instructions()

                // The multiplication and the hands side by side, so both fit on small phones.
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    multiplication(normalLine)
                    figure(Modifier.weight(1f).height(figureHeight))
                }

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 4.dp)
                ) {
                    tableSelector()
                    speedSlider()
                    LessonNavRow { exerciseButtons() }
                    completionMessage()
                }
            }
        }
    }
}
