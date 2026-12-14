// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import kotlin.math.roundToInt
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Book
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.withContext
import kotlinx.coroutines.NonCancellable
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.layout.onSizeChanged
import coil.compose.SubcomposeAsyncImage
import com.historytracers.app.data.ContentRepository
import com.historytracers.app.data.ContentResult
import com.historytracers.app.data.UserPreferences
import com.historytracers.app.ui.LocalAppCalendar
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.LocalUiStrings
import com.historytracers.app.ui.components.AutoSizeTitleText
import com.historytracers.app.ui.components.DateUtils
import com.historytracers.app.ui.components.HtmlRenderer
import com.historytracers.app.ui.components.MarkdownText
import com.historytracers.app.ui.components.ScreenAudioButton
import com.historytracers.app.ui.components.resolveImageSource
import com.historytracers.app.ui.components.safeOpenUri
import com.historytracers.app.ui.features.scientificMethodScreenStringsForLanguage
import com.historytracers.app.ui.features.nothingIsForeverScreenStringsForLanguage
import com.historytracers.common.HTDate
import com.historytracers.common.HTSource
import com.historytracers.common.SMGameContent
import com.historytracers.common.SMGameFile

/**
 * "Nothing Is Forever" class (Physics > Scientific Method): knowledge can change over time.
 * Socrates' growing circle of knowledge, the square becoming a circle (homeomorphism) and an
 * interactive screen where the user turns a square into a circle.
 * Smartphone lesson JSON: common/src/smartphone/{lang}/<this id>.json.
 */
private const val NF_SMARTPHONE_FILE = "966ba5ce-9f7d-4a74-87fc-167a0014acc5"

private const val NF_ORIGIN = "https://www.historytracers.org/"

/** Section recorded in [UserPreferences.completedScientificMethodSections]. */
const val NOTHING_IS_FOREVER_SECTION_ID = "nothing_is_forever"

private const val NF_INTRO_ID = "77b784bb-f082-4484-b4d5-55bfb859877e"
private const val NF_REMEMBER_ID = "9fbd7eb7-4511-4240-995c-9d03e60de51d"
private const val NF_NEW_WAY_ID = "1b9565c4-a161-41ab-b685-6f889b12a038"
private const val NF_TRANSFORM_ID = "e7a746e7-430e-4439-ae26-f5fc3e886791"
private const val NF_HOMEOMORPHISM_ID = "41ba1e19-a851-46e3-82c1-2a5c0e4b7753"
private const val NF_THINKING_ID = "ec70ddaf-ccfb-4fcc-9353-c90718bb8b3b"
private const val NF_BOTH_ID = "ab1ece06-6faa-43e7-bf51-d5a9a27a938a"
private const val NF_CONCLUSION_ID = "4de3d966-abc9-4c6a-9144-e4997e58b37c"

private val NF_IMG_SRC_REGEX = Regex("""<img[^>]*src\s*=\s*"([^"]+)"""")

@Composable
fun NothingIsForeverIntroScreen(
    currentScore: Int,
    onScoreChanged: (Int) -> Unit,
    onNavigateBack: () -> Unit,
    onNavigateNext: () -> Unit
) {
    NothingIsForeverContent(NF_INTRO_ID, currentScore, onScoreChanged, onNavigateBack, onNavigateNext = onNavigateNext)
}

@Composable
fun NothingIsForeverRememberScreen(
    currentScore: Int,
    onScoreChanged: (Int) -> Unit,
    onNavigateBack: () -> Unit,
    onNavigatePrev: () -> Unit,
    onNavigateNext: () -> Unit
) {
    NothingIsForeverContent(NF_REMEMBER_ID, currentScore, onScoreChanged, onNavigateBack, onNavigatePrev, onNavigateNext)
}

@Composable
fun NothingIsForeverNewWayScreen(
    currentScore: Int,
    onScoreChanged: (Int) -> Unit,
    onNavigateBack: () -> Unit,
    onNavigatePrev: () -> Unit,
    onNavigateNext: () -> Unit
) {
    NothingIsForeverContent(NF_NEW_WAY_ID, currentScore, onScoreChanged, onNavigateBack, onNavigatePrev, onNavigateNext)
}

@Composable
fun NothingIsForeverTransformScreen(
    currentScore: Int,
    onScoreChanged: (Int) -> Unit,
    onNavigateBack: () -> Unit,
    onNavigatePrev: () -> Unit,
    onNavigateNext: () -> Unit
) {
    NothingIsForeverContent(NF_TRANSFORM_ID, currentScore, onScoreChanged, onNavigateBack, onNavigatePrev, onNavigateNext)
}

@Composable
fun NothingIsForeverHomeomorphismScreen(
    currentScore: Int,
    onScoreChanged: (Int) -> Unit,
    onNavigateBack: () -> Unit,
    onNavigatePrev: () -> Unit,
    onNavigateNext: () -> Unit
) {
    NothingIsForeverContent(NF_HOMEOMORPHISM_ID, currentScore, onScoreChanged, onNavigateBack, onNavigatePrev, onNavigateNext)
}

@Composable
fun NothingIsForeverThinkingScreen(
    currentScore: Int,
    onScoreChanged: (Int) -> Unit,
    onNavigateBack: () -> Unit,
    onNavigatePrev: () -> Unit,
    onNavigateNext: () -> Unit
) {
    NothingIsForeverContent(NF_THINKING_ID, currentScore, onScoreChanged, onNavigateBack, onNavigatePrev, onNavigateNext)
}

@Composable
fun NothingIsForeverBothAreRightScreen(
    currentScore: Int,
    onScoreChanged: (Int) -> Unit,
    onNavigateBack: () -> Unit,
    onNavigatePrev: () -> Unit,
    onNavigateNext: () -> Unit
) {
    NothingIsForeverContent(NF_BOTH_ID, currentScore, onScoreChanged, onNavigateBack, onNavigatePrev, onNavigateNext)
}

@Composable
fun NothingIsForeverConclusionScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateToScientificMethod: () -> Unit = {}
) {
    NothingIsForeverContent(
        NF_CONCLUSION_ID,
        currentScore,
        onScoreChanged,
        onNavigateBack,
        onNavigatePrev,
        onNavigateToScientificMethod = onNavigateToScientificMethod
    )
}

@Composable
private fun NothingIsForeverContent(
    contentId: String,
    currentScore: Int,
    onScoreChanged: (Int) -> Unit,
    onNavigateBack: () -> Unit,
    onNavigatePrev: (() -> Unit)? = null,
    onNavigateNext: (() -> Unit)? = null,
    onNavigateToScientificMethod: (() -> Unit)? = null
) {
    BackHandler { onNavigateBack() }
    val s = LocalUiStrings.current
    val language = LocalAppLanguage.current
    val xs = nothingIsForeverScreenStringsForLanguage(language)
    val context = LocalContext.current
    val repo = remember { ContentRepository(context) }
    val preferences = remember { UserPreferences(context) }
    var game by remember { mutableStateOf<SMGameFile?>(null) }
    var error by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(language) {
        game = null
        error = null
        when (val result = repo.loadAndParse("$language/$NF_SMARTPHONE_FILE")) {
            is ContentResult.SMGame -> game = result.data
            is ContentResult.Error -> error = result.message
            else -> error = s.common.unsupportedContentType
        }
    }

    val content = game?.content?.firstOrNull { it.id == contentId }

    val latestScore by rememberUpdatedState(currentScore)
    // Last total this screen emitted: two awards in a row (before a recomposition
    // updates latestScore) still add up, and an external score increase is kept.
    var lastEmittedScore by remember { mutableIntStateOf(currentScore) }

    fun award(points: Int) {
        if (points <= 0) return
        val total = maxOf(latestScore, lastEmittedScore) + points
        lastEmittedScore = total
        onScoreChanged(total)
    }

    // Local one-shot guard: a later visit awards the points again.
    var arrivalHandled by remember(contentId) { mutableStateOf(false) }

    LaunchedEffect(content) {
        val node = content
        if (node != null && !arrivalHandled) {
            arrivalHandled = true
            award(node.score)
            if (onNavigateToScientificMethod != null) {
                // NonCancellable: leaving the conclusion right away must not drop the
                // completion or the streak; both are written in one edit.
                withContext(NonCancellable) {
                    preferences.completeScientificMethodSection(NOTHING_IS_FOREVER_SECTION_ID)
                }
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
                IconButton(onClick = onNavigateBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = s.common.back)
                }
                AutoSizeTitleText(
                    text = xs.title,
                    modifier = Modifier.padding(start = 8.dp).weight(1f)
                )
                ScreenAudioButton(
                    lessonId = NF_SMARTPHONE_FILE,
                    contentId = contentId
                )
            }
        }

        when {
            game == null && error == null -> Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
            error != null -> Text(
                text = "${s.common.error}: $error",
                modifier = Modifier.padding(16.dp)
            )
            content == null -> Text(
                text = "${s.common.error}: ${s.common.unsupportedContentType}",
                modifier = Modifier.padding(16.dp)
            )
            // Same layout as the other lessons: the text, the answer and the buttons share one
            // scrolling body (the buttons always come after the text and never cover it), and
            // the Sources menu and the smile stay fixed at the bottom corners. Previous/Next sit
            // just above the Sources menu.
            else -> BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val viewportHeight = maxHeight
                val density = LocalDensity.current
                // Measured height of the fixed Sources/smile row (it grows with the font
                // scale), kept free at the end of the page so it never covers the buttons.
                var footerHeight by remember { mutableStateOf(0.dp) }
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .heightIn(min = viewportHeight)
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    NothingIsForeverTexts(content)
                    if (contentId == NF_TRANSFORM_ID) {
                        Spacer(Modifier.height(8.dp))
                        SquareToCircleTransformer()
                    }
                    if (content.answer != null) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            NothingIsForeverAnswerSection(
                                content = content,
                                onAnswered = { points -> award(points) }
                            )
                        }
                    }

                    Spacer(Modifier.height(24.dp))
                    // Short screens: the free space goes above the buttons, so Previous/Next always
                    // sit right above the Sources menu at the bottom, as in the other lessons.
                    Spacer(Modifier.weight(1f))

                    NothingIsForeverNavigation(
                        onNavigatePrev = onNavigatePrev,
                        onNavigateNext = onNavigateNext,
                        onNavigateToScientificMethod = onNavigateToScientificMethod
                    )

                    // Room for the Sources menu and the smile, so the end of the page is never
                    // covered by them.
                    Spacer(Modifier.height(footerHeight))
                }

                NothingIsForeverBottomRow(
                    content = content,
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .onSizeChanged { footerHeight = with(density) { it.height.toDp() } }
                )
            }
        }
    }
}

@Composable
private fun ColumnScope.NothingIsForeverTexts(content: SMGameContent) {
    content.text?.forEach { text ->
        if (text == null) return@forEach
        val value = nfResolveDates(text.text ?: "", text.fillDates)
        val imageUrl = NF_IMG_SRC_REGEX.find(value)?.groupValues?.get(1)
        when {
            text.format?.contains("markdown") == true -> MarkdownText(text = value)
            imageUrl != null -> NothingIsForeverImage(url = imageUrl, imgDesc = text.imgdesc)
            text.format?.contains("html") == true -> HtmlRenderer(html = value)
            else -> Text(text = value)
        }
        Spacer(Modifier.height(8.dp))
    }
}

/** Replaces every `<htdateN>` with the date converted to the calendar selected in settings. */
@Composable
private fun nfResolveDates(text: String, dates: List<HTDate>?): String {
    if (!text.contains("<htdate")) return text
    val common = LocalUiStrings.current.common
    val calendar = LocalAppCalendar.current
    var result = text
    DateUtils.formatDate(dates, calendar, common)?.forEachIndexed { index, formatted ->
        result = result.replace("<htdate$index>", formatted)
    }
    return result
}

/** The image never takes more than 40% of the screen height, so the buttons stay visible. */
@Composable
private fun NothingIsForeverImage(url: String, imgDesc: String?) {
    val s = LocalUiStrings.current
    val maxHeight = (LocalConfiguration.current.screenHeightDp * 0.4f).dp
    SubcomposeAsyncImage(
        model = resolveImageSource(url),
        contentDescription = imgDesc?.trim('*'),
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(max = maxHeight)
            .padding(vertical = 8.dp),
        contentScale = ContentScale.Fit,
        loading = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 96.dp),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        },
        error = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 96.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = s.common.imageOfflineMessage,
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center
                )
            }
        }
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun NothingIsForeverNavigation(
    onNavigatePrev: (() -> Unit)?,
    onNavigateNext: (() -> Unit)?,
    onNavigateToScientificMethod: (() -> Unit)?
) {
    val s = LocalUiStrings.current
    val hub = scientificMethodScreenStringsForLanguage(LocalAppLanguage.current)
    val green = ButtonDefaults.filledTonalButtonColors(
        containerColor = Color(0xFF4CAF50),
        contentColor = Color.White
    )
    // FlowRow wraps the buttons onto a second line on narrow phones or large fonts.
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        if (onNavigatePrev != null) {
            FilledTonalButton(onClick = onNavigatePrev, colors = green) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text(s.common.previous, fontWeight = FontWeight.Bold)
            }
        }
        if (onNavigateNext != null) {
            FilledTonalButton(onClick = onNavigateNext, colors = green) {
                Text(s.common.next, fontWeight = FontWeight.Bold)
                Spacer(Modifier.width(8.dp))
                Icon(
                    Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
    if (onNavigateToScientificMethod != null) {
        Spacer(Modifier.height(12.dp))
        FilledTonalButton(onClick = onNavigateToScientificMethod, colors = green) {
            Text(hub.title, fontWeight = FontWeight.Bold)
        }
    }
}

/** Sources menu on the left and the smile on the right, below the buttons. */
@Composable
private fun NothingIsForeverBottomRow(content: SMGameContent, modifier: Modifier = Modifier) {
    // Opaque like the page, so text scrolling under the fixed Sources/smile row never mixes with it.
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
            .padding(start = 4.dp, end = 4.dp, bottom = 4.dp)
    ) {
        content.sourceMenu?.takeIf { it.isNotEmpty() }?.let { sources ->
            NothingIsForeverSourcesMenu(
                sources = sources,
                modifier = Modifier.align(Alignment.BottomStart)
            )
        }
        if (content.smile.isNotEmpty()) {
            Text(
                text = nfSmileEmoji(content.smile),
                fontSize = 40.sp,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(bottom = 4.dp, end = 4.dp)
            )
        }
    }
}

@Composable
private fun NothingIsForeverAnswerSection(
    content: SMGameContent,
    onAnswered: (Int) -> Unit
) {
    val s = LocalUiStrings.current
    val xs = nothingIsForeverScreenStringsForLanguage(LocalAppLanguage.current)
    var selected by remember { mutableStateOf<String?>(null) }
    var awarded by remember { mutableStateOf(false) }
    val correctAnswer = content.answer?.toString()?.lowercase()

    fun submit(answer: String) {
        if (awarded) return
        selected = answer
        awarded = true
        onAnswered(if (answer == correctAnswer) content.score else content.score / 2)
    }

    Spacer(Modifier.height(12.dp))

    val answer = selected
    if (answer == null) {
        val green = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF4CAF50),
            contentColor = Color.White
        )
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = { submit("yes") }, colors = green) { Text(s.common.yes) }
            Button(onClick = { submit("no") }, colors = green) { Text(s.common.no) }
        }
    } else {
        val isCorrect = answer == correctAnswer
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            Text(
                text = if (isCorrect) "🎉 ${s.common.correct} 🎉" else xs.wrongAnswerMessage,
                color = if (isCorrect) Color(0xFF2E7D32) else MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            if (isCorrect) {
                Spacer(Modifier.height(4.dp))
                Text(
                    text = xs.scoreDoubledMessage,
                    color = Color(0xFF2E7D32),
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

private fun nfSmileEmoji(smile: String): String = when (smile) {
    "thinking", "think" -> "🤔"
    "happy" -> "😊"
    "nerd" -> "🤓"
    "shocking", "surprise" -> "😲"
    "party" -> "🥳"
    "inlove", "loving" -> "😍"
    else -> "😊"
}

private fun nfSourceUrl(page: String): String =
    if (page.startsWith("index.html")) NF_ORIGIN + page else page

@Composable
private fun NothingIsForeverSourcesMenu(sources: List<HTSource>, modifier: Modifier = Modifier) {
    val s = LocalUiStrings.current
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current
    var showSourcesMenu by remember { mutableStateOf(false) }
    var activeSource by remember { mutableStateOf<HTSource?>(null) }

    Box(modifier = modifier) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .clickable { showSourcesMenu = true }
                .padding(4.dp)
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
                    text = { Text(source.text) },
                    trailingIcon = {
                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null)
                    },
                    onClick = { activeSource = source }
                )
            }
        }

        DropdownMenu(
            expanded = showSourcesMenu && activeSource != null,
            onDismissRequest = {
                activeSource = null
                showSourcesMenu = false
            }
        ) {
            activeSource?.let { source ->
                val url = nfSourceUrl(source.page)
                DropdownMenuItem(
                    text = { Text(s.common.copyUrl) },
                    onClick = {
                        showSourcesMenu = false
                        activeSource = null
                        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                        clipboard.setPrimaryClip(ClipData.newPlainText("URL", url))
                        Toast.makeText(context, s.common.copyUrl, Toast.LENGTH_SHORT).show()
                    }
                )
                DropdownMenuItem(
                    text = { Text(s.common.goToUrl) },
                    onClick = {
                        showSourcesMenu = false
                        activeSource = null
                        safeOpenUri(uriHandler, url)
                    }
                )
            }
        }
    }
}

/**
 * Interactive square-to-circle transformation (homeomorphism), like the slider of the website
 * class ffffd208-eb09-4da3-b516-f8bc695758dd: the bar rounds the corners from 0% (square) to
 * 50% (circle). The shape is sized from the available width and the screen height, so it fits
 * every phone.
 */
@Composable
private fun SquareToCircleTransformer() {
    val xs = nothingIsForeverScreenStringsForLanguage(LocalAppLanguage.current)
    var roundness by rememberSaveable { mutableFloatStateOf(0f) }
    val screenHeight = LocalConfiguration.current.screenHeightDp.dp
    BoxWithConstraints(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        val side = minOf(maxWidth * 0.6f, screenHeight * 0.22f).coerceIn(96.dp, 200.dp)
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(side)
                    .clip(RoundedCornerShape(percent = roundness.roundToInt()))
                    .background(Color(0xFF8EC9E8))
                    .border(3.dp, Color(0xFF2E4A62), RoundedCornerShape(percent = roundness.roundToInt()))
                    .semantics { contentDescription = xs.transformerDescription }
            )
            Spacer(Modifier.height(12.dp))
            Row(
                modifier = Modifier.widthIn(max = 420.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(xs.square, fontWeight = FontWeight.Bold)
                Slider(
                    value = roundness,
                    onValueChange = { roundness = it },
                    valueRange = 0f..50f,
                    colors = SliderDefaults.colors(
                        thumbColor = Color(0xFF4CAF50),
                        activeTrackColor = Color(0xFF4CAF50)
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 8.dp)
                )
                Text(xs.circle, fontWeight = FontWeight.Bold)
            }
        }
    }
}
