// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.withContext
import kotlinx.coroutines.NonCancellable
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.layout.onSizeChanged
import com.historytracers.app.data.ContentRepository
import com.historytracers.app.data.ContentResult
import com.historytracers.app.data.UserPreferences
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.LocalUiStrings
import com.historytracers.app.ui.components.AutoSizeTitleText
import com.historytracers.app.ui.components.HtmlRenderer
import com.historytracers.app.ui.components.MarkdownText
import com.historytracers.app.ui.components.ScreenAudioButton
import com.historytracers.app.ui.components.safeOpenUri
import com.historytracers.app.ui.features.scientificMethodScreenStringsForLanguage
import com.historytracers.app.ui.features.whichMethodScreenStringsForLanguage
import com.historytracers.common.HTSource
import com.historytracers.common.SMGameContent
import com.historytracers.common.SMGameFile

/** Smartphone lesson JSON: common/src/smartphone/{lang}/<this id>.json. */
private const val WM_SMARTPHONE_FILE = "0f579ca4-58e8-4a03-acd3-13175e4ba6ca"

private const val WM_ORIGIN = "https://www.historytracers.org/"

/** Section recorded in [UserPreferences.completedScientificMethodSections]. */
const val WHICH_METHOD_SECTION_ID = "which_method"

private const val WM_INTRO_ID = "3f1c2251-d2fa-4dd7-9f80-b5e2442bdee1"
private const val WM_WRITTEN_ID = "a10ca1ce-fa86-4a6d-94a5-1828975d9b5e"
private const val WM_THINKING_ID = "bbca1a16-5f08-4920-b2b4-b7ead2e61efe"
private const val WM_RECIPE_ID = "4706c067-f6a4-4a0e-a2b6-1f9ed8a29221"
private const val WM_ANYONE_CAN_CHECK_ID = "6f0bdc5a-4a5a-4a07-8377-eeba426b0753"
private const val WM_CONCLUSION_ID = "8894df9f-d2d7-480f-9460-7c306230c498"

@Composable
fun WhichMethodIntroScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    WhichMethodContent(WM_INTRO_ID, currentScore, onScoreChanged, onNavigateBack, onNavigateNext = onNavigateNext)
}

@Composable
fun WhichMethodWrittenScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    WhichMethodContent(WM_WRITTEN_ID, currentScore, onScoreChanged, onNavigateBack, onNavigatePrev, onNavigateNext)
}

@Composable
fun WhichMethodThinkingScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    WhichMethodContent(WM_THINKING_ID, currentScore, onScoreChanged, onNavigateBack, onNavigatePrev, onNavigateNext)
}

@Composable
fun WhichMethodRecipeScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    WhichMethodContent(WM_RECIPE_ID, currentScore, onScoreChanged, onNavigateBack, onNavigatePrev, onNavigateNext)
}

@Composable
fun WhichMethodAnyoneCanCheckScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    WhichMethodContent(WM_ANYONE_CAN_CHECK_ID, currentScore, onScoreChanged, onNavigateBack, onNavigatePrev, onNavigateNext)
}

@Composable
fun WhichMethodConclusionScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateToScientificMethod: () -> Unit = {}
) {
    WhichMethodContent(
        WM_CONCLUSION_ID,
        currentScore,
        onScoreChanged,
        onNavigateBack,
        onNavigatePrev,
        onNavigateToScientificMethod = onNavigateToScientificMethod
    )
}

@Composable
private fun WhichMethodContent(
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
    val xs = whichMethodScreenStringsForLanguage(language)
    val context = LocalContext.current
    val repo = remember { ContentRepository(context) }
    val preferences = remember { UserPreferences(context) }
    var game by remember { mutableStateOf<SMGameFile?>(null) }
    var error by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(language) {
        game = null
        error = null
        when (val result = repo.loadAndParse("$language/$WM_SMARTPHONE_FILE")) {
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
                    preferences.completeScientificMethodSection(WHICH_METHOD_SECTION_ID)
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
                    lessonId = WM_SMARTPHONE_FILE,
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
                    WhichMethodTexts(content)
                    if (content.answer != null) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            WhichMethodAnswerSection(
                                content = content,
                                onAnswered = { points -> award(points) }
                            )
                        }
                    }

                    Spacer(Modifier.height(24.dp))
                    // Short screens: the free space goes above the buttons, so Previous/Next always
                    // sit right above the Sources menu at the bottom, as in the other lessons.
                    Spacer(Modifier.weight(1f))

                    WhichMethodNavigation(
                        onNavigatePrev = onNavigatePrev,
                        onNavigateNext = onNavigateNext,
                        onNavigateToScientificMethod = onNavigateToScientificMethod
                    )

                    // Room for the Sources menu and the smile, so the end of the page is never
                    // covered by them.
                    Spacer(Modifier.height(footerHeight))
                }

                WhichMethodBottomRow(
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
private fun ColumnScope.WhichMethodTexts(content: SMGameContent) {
    content.text?.forEach { text ->
        if (text == null) return@forEach
        val value = text.text ?: ""
        when {
            text.format?.contains("markdown") == true -> MarkdownText(text = value)
            text.format?.contains("html") == true -> HtmlRenderer(html = value)
            else -> Text(text = value)
        }
        Spacer(Modifier.height(8.dp))
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun WhichMethodNavigation(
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
private fun WhichMethodBottomRow(content: SMGameContent, modifier: Modifier = Modifier) {
    // Opaque like the page, so text scrolling under the fixed Sources/smile row never mixes with it.
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
            .padding(start = 4.dp, end = 4.dp, bottom = 4.dp)
    ) {
        content.sourceMenu?.takeIf { it.isNotEmpty() }?.let { sources ->
            WhichMethodSourcesMenu(
                sources = sources,
                modifier = Modifier.align(Alignment.BottomStart)
            )
        }
        if (content.smile.isNotEmpty()) {
            Text(
                text = wmSmileEmoji(content.smile),
                fontSize = 40.sp,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(bottom = 4.dp, end = 4.dp)
            )
        }
    }
}

@Composable
private fun WhichMethodAnswerSection(
    content: SMGameContent,
    onAnswered: (Int) -> Unit
) {
    val s = LocalUiStrings.current
    val xs = whichMethodScreenStringsForLanguage(LocalAppLanguage.current)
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

private fun wmSmileEmoji(smile: String): String = when (smile) {
    "thinking", "think" -> "🤔"
    "happy" -> "😊"
    "nerd" -> "🤓"
    "shocking", "surprise" -> "😲"
    "party" -> "🥳"
    "inlove", "loving" -> "😍"
    else -> "😊"
}

private fun wmSourceUrl(page: String): String =
    if (page.startsWith("index.html")) WM_ORIGIN + page else page

@Composable
private fun WhichMethodSourcesMenu(sources: List<HTSource>, modifier: Modifier = Modifier) {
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
                val url = wmSourceUrl(source.page)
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
