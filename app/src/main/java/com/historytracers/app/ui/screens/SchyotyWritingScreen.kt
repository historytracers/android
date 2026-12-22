// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.ExperimentalFoundationApi
import com.historytracers.app.ui.components.boardMaxHeight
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
import com.historytracers.app.data.ContentRepository
import com.historytracers.app.data.ContentResult
import com.historytracers.app.data.UserPreferences
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.LocalUiStrings
import com.historytracers.app.ui.components.AutoSizeTitleText
import com.historytracers.app.ui.components.MarkdownText
import com.historytracers.app.ui.components.ScreenAudioButton
import com.historytracers.app.ui.features.abacusWriteStringsForLanguage
import com.historytracers.app.ui.features.schyotyWritingScreenStringsForLanguage
import com.historytracers.app.ui.theme.ButtonYellow
import com.historytracers.app.ui.theme.OnButtonYellow
import kotlin.math.abs
import kotlin.random.Random
import com.historytracers.app.ui.components.safeOpenUri
import com.historytracers.app.ui.components.LessonFrame
import com.historytracers.app.ui.components.ReservedSlot
import com.historytracers.app.ui.components.LessonFooterSpacer
import androidx.compose.foundation.layout.heightIn

private const val ROWS = 9
private const val BEADS_PER_ROW = 10
private const val SCHYOTY_WRITING_FILE = "709bba96-80e1-4983-ab97-6a37d1efa2ee"
private const val SCHYOTY_WRITING_CONTENT_ID = "17ecb7d5-a726-4d73-8b6a-4b5a46781a51"

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun SchyotyWritingScreen(
    onNavigateBack: () -> Unit = {},
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {}
) {
    val s = LocalUiStrings.current
    val aws = abacusWriteStringsForLanguage(LocalAppLanguage.current)
    val xs = schyotyWritingScreenStringsForLanguage(LocalAppLanguage.current)
    val language = LocalAppLanguage.current
    var value by remember { mutableLongStateOf(0L) }
    var exerciseKey by remember { mutableIntStateOf(0) }
    val targetValue = remember { mutableIntStateOf(Random.nextInt(1, 10)) }
    val showCongrats = remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    val repo = remember { ContentRepository(context) }
    val preferences = remember { UserPreferences(context) }
    var instructionText by remember { mutableStateOf<String?>(null) }
    var contentId by remember { mutableStateOf<String?>(null) }
    var showSourcesMenu by remember { mutableStateOf(false) }
    var showMainTextSubmenu by remember { mutableStateOf(false) }
    var showJessicaSubmenu by remember { mutableStateOf(false) }

    LaunchedEffect(language) {
        when (val result = repo.loadAndParse("$language/$SCHYOTY_WRITING_FILE")) {
            is ContentResult.SMGame -> {
                val content = result.data.content
                    ?.firstOrNull { it.id == SCHYOTY_WRITING_CONTENT_ID }
                instructionText = content?.text?.firstOrNull()?.text
                contentId = content?.id
            }
            else -> {
                instructionText = null
                contentId = null
            }
        }
    }

    fun newExercise() {
        exerciseKey++
        targetValue.intValue = Random.nextInt(1, 10)
        value = 0L
        showCongrats.value = false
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
                    text = aws.writingToSchyoty,
                    modifier = Modifier.padding(start = 8.dp).weight(1f)
                )
                contentId?.let { id ->
                    ScreenAudioButton(
                        lessonId = SCHYOTY_WRITING_FILE,
                        contentId = id
                    )
                }
            }
        }

        LessonFrame {
            // The instruction is always shown whole: when the page does not fit, the whole page
            // scrolls instead of squeezing (cutting) the text. The congratulation has a slot
            // reserved from the start, so showing it never moves or covers anything.
            val abacusMaxHeight = viewportHeight * 0.34f
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val bodyHeight = maxHeight
            if (maxWidth >= bodyHeight * 2f) {
                // Wide, short window (landscape): the instruction, the values, New Exercise and
                // the congratulation on the left; the board on the right at the full body height,
                // instead of a tiny board under the text.
                val wideBoardHeight = bodyHeight - 16.dp
                // The number to write, New Exercise and the congratulation come first, so they stay
                // on screen next to the board; the instruction follows (the top bar has the title).
                val congratsRequester = remember { BringIntoViewRequester() }
                LaunchedEffect(showCongrats.value) {
                    if (showCongrats.value) {
                        withFrameNanos { }
                        congratsRequester.bringIntoView()
                    }
                }
                Row(modifier = Modifier.fillMaxSize()) {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .verticalScroll(this@LessonFrame.lessonScrollState),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                Spacer(Modifier.height(8.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Surface(
                        shape = RoundedCornerShape(40.dp),
                        color = Color(0xFF2E241F),
                    ) {
                        Text(
                            text = "${s.common.value}: $value",
                            color = Color(0xFFF2ECD8),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(40.dp),
                        color = Color(0xFFFFF9E6),
                    ) {
                        Text(
                            text = "${s.common.write}: ${targetValue.intValue}",
                            color = Color(0xFF2E241F),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                        )
                    }
                }

                Spacer(Modifier.height(12.dp))

                FilledTonalButton(
                    onClick = { newExercise() },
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

                ReservedSlot(
                    visible = showCongrats.value,
                    modifier = Modifier.bringIntoViewRequester(congratsRequester)
                ) {
                    Spacer(Modifier.height(16.dp))
                    Text(
                        text = "\u2705 ${s.common.correct}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF2E7D32),
                        modifier = Modifier.padding(horizontal = 32.dp)
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = s.common.resetHint,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF2E7D32),
                        modifier = Modifier.padding(horizontal = 32.dp)
                    )
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                val instruction = instructionText
                if (instruction != null) {
                    MarkdownText(
                        text = instruction,
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 4.dp)
                    )
                } else {
                    Text(
                        text = xs.schyotyWritingInstruction,
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 4.dp)
                    )
                }
                }

                        LessonFooterSpacer()
                    }
                    Box(
                        // Exactly the board's width, so the text column gets the rest.
                        modifier = Modifier
                            .width(wideBoardHeight * (640f / 360f) + 16.dp)
                            .fillMaxHeight(),
                        contentAlignment = Alignment.Center
                    ) {
                SchyotyAbacus(
                    modifier = Modifier.heightIn(max = wideBoardHeight),
                    frozen = showCongrats.value,
                    resetKey = exerciseKey,
                    onValueChange = { value = it }
                )

                    }
                }
            } else {
            // On small phones the congratulation is below the visible area: scroll to it.
            val congratsRequester = remember { BringIntoViewRequester() }
            LaunchedEffect(showCongrats.value) {
                if (showCongrats.value) {
                    withFrameNanos { }
                    congratsRequester.bringIntoView()
                }
            }
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                val instruction = instructionText
                if (instruction != null) {
                    MarkdownText(
                        text = instruction,
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 4.dp)
                    )
                } else {
                    Text(
                        text = xs.schyotyWritingInstruction,
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 4.dp)
                    )
                }
                }

                SchyotyAbacus(
                    modifier = Modifier.heightIn(max = abacusMaxHeight),
                    frozen = showCongrats.value,
                    resetKey = exerciseKey,
                    onValueChange = { value = it }
                )

                Spacer(Modifier.height(8.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Surface(
                        shape = RoundedCornerShape(40.dp),
                        color = Color(0xFF2E241F),
                    ) {
                        Text(
                            text = "${s.common.value}: $value",
                            color = Color(0xFFF2ECD8),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(40.dp),
                        color = Color(0xFFFFF9E6),
                    ) {
                        Text(
                            text = "${s.common.write}: ${targetValue.intValue}",
                            color = Color(0xFF2E241F),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                        )
                    }
                }

                Spacer(Modifier.height(12.dp))

                FilledTonalButton(
                    onClick = { newExercise() },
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

                ReservedSlot(
                    visible = showCongrats.value,
                    modifier = Modifier.bringIntoViewRequester(congratsRequester)
                ) {
                    Spacer(Modifier.height(16.dp))
                    Text(
                        text = "\u2705 ${s.common.correct}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF2E7D32),
                        modifier = Modifier.padding(horizontal = 32.dp)
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = s.common.resetHint,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF2E7D32),
                        modifier = Modifier.padding(horizontal = 32.dp)
                    )
                }

                LessonFooterSpacer()
            }
            }
            }

            Box(
                modifier = Modifier
                    .lessonFooter(Alignment.BottomStart)
                    .padding(bottom = 8.dp, start = 8.dp)
            ) {
            val uriHandler = LocalUriHandler.current
            val ctx = LocalContext.current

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
                    text = { Text("Jessica Amarteifio") },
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
                        val clipboard = ctx.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                        clipboard.setPrimaryClip(ClipData.newPlainText("URL", "https://www.historytracers.org/index.html?page=class_content&arg=1aad8822-1ace-45fd-954e-833799836d1a"))
                        Toast.makeText(ctx, s.common.copyUrl, Toast.LENGTH_SHORT).show()
                    }
                )
                DropdownMenuItem(
                    text = { Text(s.common.goToUrl) },
                    onClick = {
                        showSourcesMenu = false
                        showMainTextSubmenu = false
                        safeOpenUri(uriHandler, "https://www.historytracers.org/index.html?page=class_content&arg=1aad8822-1ace-45fd-954e-833799836d1a")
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
                        val clipboard = ctx.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                        clipboard.setPrimaryClip(ClipData.newPlainText("URL", "https://www.researchgate.net/publication/373989506_FACILITATORS'_GUIDE_TO_THE_MS_II_A_MODIFIED_S'CHYOTY_ABACUS"))
                        Toast.makeText(ctx, s.common.copyUrl, Toast.LENGTH_SHORT).show()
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

    LaunchedEffect(value, targetValue.intValue) {
        if (value == targetValue.intValue.toLong() && !showCongrats.value) {
            showCongrats.value = true
            onScoreChanged(currentScore + 2)
            preferences.recordLessonCompletion()
            preferences.markAnotherWayToCountSectionCompleted("schyoty_writing")
        }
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

@Composable
internal fun SchyotyAbacus(
    modifier: Modifier = Modifier,
    frozen: Boolean = false,
    resetKey: Any? = null,
    onValueChange: ((Long) -> Unit)? = null
) {
    var beads by remember(resetKey) { mutableStateOf(List(ROWS) { 0 }) }

    val total: Long = remember(beads) {
        var v = 0L
        for (r in 0 until ROWS) {
            v += beads[r] * Math.pow(10.0, r.toDouble()).toLong()
        }
        v
    }

    LaunchedEffect(total) {
        onValueChange?.invoke(total)
    }

    Canvas(
        modifier = modifier
            // Never taller than its share of the screen (landscape), whatever the caller passes.
            .heightIn(max = boardMaxHeight())
            .fillMaxWidth()
            .padding(horizontal = 8.dp)
            // A height-limited abacus gets narrower (centered) and keeps its proportions.
            .wrapContentWidth()
            .aspectRatio(640f / 360f)
            .pointerInput(frozen, resetKey) {
                detectTapGestures { offset ->
                    if (frozen) return@detectTapGestures
                    val cw = size.width.toFloat()
                    val ch = size.height.toFloat()
                    val M = 14f
                    val wireL = M / 480f * cw
                    val wireR = (cw - M / 480f * cw)
                    val areaH = ch - 2f * M / 480f * cw
                    val rowSp = areaH / (ROWS + 1)
                    val beadR = minOf((wireR - wireL) / (BEADS_PER_ROW * 2.6f), rowSp * 0.38f, 14f / 480f * cw)
                    val beadStep = beadR * 2f + beadR * 0.3f
                    val activeX0 = wireL + beadR
                    val inactiveX0 = wireR - beadR

                    for (r in 0 until ROWS) {
                        val y = M / 480f * cw + rowSp * (ROWS - r)
                        if (abs(offset.y - y) > beadR + 10f / 480f * cw) continue

                        val cnt = beads[r]

                        for (p in 0 until cnt) {
                            val x = activeX0 + p * beadStep
                            if (abs(offset.x - x) < beadR + 5f / 480f * cw) {
                                beads = beads.toMutableList().also { it[r] = p }
                                return@detectTapGestures
                            }
                        }

                        for (p in 0 until BEADS_PER_ROW - cnt) {
                            val x = inactiveX0 - p * beadStep
                            if (abs(offset.x - x) < beadR + 5f / 480f * cw) {
                                beads = beads.toMutableList().also { it[r] = BEADS_PER_ROW - p }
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
        val rowSp = areaH / (ROWS + 1)
        val beadR = minOf((wireR - wireL) / (BEADS_PER_ROW * 2.6f), rowSp * 0.38f, 14f / 480f * cw)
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

        for (r in 0 until ROWS) {
            val y = M + rowSp * (ROWS - r)
            drawLine(color = Color(0xFFB08054), start = Offset(wireL, y), end = Offset(wireR, y), strokeWidth = 2f)
            drawLine(color = Color(0xFFE9C48B), start = Offset(wireL, y), end = Offset(wireR, y), strokeWidth = 1f)

            val cnt = beads[r]

            for (p in 0 until cnt) {
                val x = activeX0 + p * beadStep
                drawSchyotyBead(x, y, beadR, active = true, idx = p)
            }

            for (p in 0 until BEADS_PER_ROW - cnt) {
                val x = inactiveX0 - p * beadStep
                drawSchyotyBead(x, y, beadR, active = false, idx = 9 - p)
            }
        }
    }
}
