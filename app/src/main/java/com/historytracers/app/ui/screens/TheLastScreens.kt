// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import com.historytracers.app.ui.components.BackArrowIcon
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.historytracers.app.data.ContentRepository
import com.historytracers.app.data.ContentResult
import com.historytracers.app.data.UserPreferences
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.LocalUiStrings
import com.historytracers.app.ui.components.AutoSizeTitleText
import com.historytracers.app.ui.components.HtmlRenderer
import com.historytracers.app.ui.components.MarkdownText
import com.historytracers.app.ui.components.MultiplicationTableVisualizer
import com.historytracers.app.ui.components.ScreenAudioButton
import com.historytracers.app.ui.components.multiplicationTableFitsOnScreen
import com.historytracers.app.ui.components.safeOpenUri
import com.historytracers.app.ui.features.miscStringsForLanguage
import com.historytracers.app.ui.features.theLastScreenStringsForLanguage
import com.historytracers.common.HTSource
import com.historytracers.common.SMGameFile
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.withContext
import com.historytracers.app.ui.components.LessonFooterSpacer
import com.historytracers.app.ui.components.LessonFrame
import com.historytracers.app.ui.components.abacusContent
import com.historytracers.app.ui.components.rememberAbacusFit
import com.historytracers.app.ui.components.LessonNavRow
import androidx.compose.foundation.layout.heightIn

private const val SMARTPHONE_GAME_FILE = "cdfda275-6943-4364-aadc-8b1cc8b6818a"
private const val HISTORYTRACERS_ORIGIN = "https://www.historytracers.org/"

private const val INTRODUCTION_ID = "fd21d8c2-b724-4a21-a7f3-b187d90e2055"
private const val NONAGON_ID = "ea30fdca-8904-46d6-8070-4cbdb9ff7687"
private const val VISUALIZING_ID = "1e9fb994-cdf8-4afd-af33-2f1398adf209"
private const val A_RULE_ID = "b9a8d76a-46a4-4395-a723-2dd775ecd165"
private const val FROM_THREE_ID = "63942ae0-c5d0-4e51-b2ea-3e555a23ab3a"
private const val READING_THE_RULE_ID = "033677df-7475-4040-94fe-1ae9353b6983"
private const val CONCLUSION_ID = "53d947aa-5cf1-4f2d-892f-85d2c5f1dbe6"

private const val TABLE_OF_NINE = 9

private const val SECTION_ID = "the_last"

@Composable
fun TheLastIntroductionScreen(
    currentScoreReader: () -> Int = { 0 },
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    TheLastGameContent(
        contentId = INTRODUCTION_ID,
        currentScoreReader = currentScoreReader,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigateNext = onNavigateNext
    )
}

@Composable
fun TheLastNonagonScreen(
    currentScoreReader: () -> Int = { 0 },
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    TheLastGameContent(
        contentId = NONAGON_ID,
        currentScoreReader = currentScoreReader,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

@Composable
fun TheLastVisualizingScreen(
    currentScoreReader: () -> Int = { 0 },
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    TheLastGameContent(
        contentId = VISUALIZING_ID,
        currentScoreReader = currentScoreReader,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext,
        showVisualizer = true
    )
}

@Composable
fun TheLastRuleScreen(
    currentScoreReader: () -> Int = { 0 },
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    TheLastGameContent(
        contentId = A_RULE_ID,
        currentScoreReader = currentScoreReader,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

@Composable
fun TheLastFromThreeScreen(
    currentScoreReader: () -> Int = { 0 },
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    TheLastGameContent(
        contentId = FROM_THREE_ID,
        currentScoreReader = currentScoreReader,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

@Composable
fun TheLastReadingRuleScreen(
    currentScoreReader: () -> Int = { 0 },
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    TheLastGameContent(
        contentId = READING_THE_RULE_ID,
        currentScoreReader = currentScoreReader,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateNext = onNavigateNext
    )
}

@Composable
fun TheLastConclusionScreen(
    currentScoreReader: () -> Int = { 0 },
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateToMultiplicationTableHub: () -> Unit = {}
) {
    TheLastGameContent(
        contentId = CONCLUSION_ID,
        currentScoreReader = currentScoreReader,
        onScoreChanged = onScoreChanged,
        onNavigateBack = onNavigateBack,
        onNavigatePrev = onNavigatePrev,
        onNavigateToMultiplicationTableHub = onNavigateToMultiplicationTableHub
    )
}

private fun smileEmoji(smile: String): String = when (smile) {
    "thinking", "think" -> "\uD83E\uDD14"
    "happy", "smile" -> "\uD83D\uDE0A"
    "nerd" -> "\uD83E\uDD13"
    "shocking", "surprise", "surprising" -> "\uD83D\uDE32"
    "party" -> "\uD83E\uDD73"
    "inlove", "loving" -> "\uD83D\uDE0D"
    else -> "\uD83D\uDE0A"
}

private fun sourceUrl(page: String): String =
    if (page.startsWith("index.html")) HISTORYTRACERS_ORIGIN + page else page

@Composable
private fun TheLastGameContent(
    contentId: String,
    currentScoreReader: () -> Int = { 0 },
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: (() -> Unit)? = null,
    onNavigateNext: (() -> Unit)? = null,
    showVisualizer: Boolean = false,
    onNavigateToMultiplicationTableHub: (() -> Unit)? = null
) {
    val s = LocalUiStrings.current
    val xs = theLastScreenStringsForLanguage(LocalAppLanguage.current)
    val mcs = miscStringsForLanguage(LocalAppLanguage.current)
    val language = LocalAppLanguage.current
    val context = LocalContext.current
    val repo = remember { ContentRepository(context) }
    val preferences = remember { UserPreferences(context) }
    var game by remember { mutableStateOf<SMGameFile?>(null) }
    var error by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(language) {
        game = null
        error = null
        when (val result = repo.loadAndParse("$language/$SMARTPHONE_GAME_FILE")) {
            is ContentResult.SMGame -> game = result.data
            is ContentResult.Error -> error = result.message
            else -> error = s.common.unsupportedContentType
        }
    }

    val contentList = game?.content ?: emptyList()
    val content = contentList.firstOrNull { it.id == contentId }

    val showTable = showVisualizer && contentId == VISUALIZING_ID

    // Every screen keeps its navigation buttons visible: only the lesson text
    // scrolls, and only when the screen is too short to hold it. On very short
    // windows (for example in landscape) the whole page scrolls instead of
    // clipping the content.
    val fitsOnScreen = multiplicationTableFitsOnScreen()

    fun award(points: Int) {
        if (points <= 0) return
        // Read the shared score at execution time instead of the composition-time
        // snapshot, so a score raised meanwhile is never overwritten.
        onScoreChanged(currentScoreReader() + points)
    }

    // Visit-local arrival guard: switching the app language reloads the content
    // object, which would re-run this effect and award the same visit again.
    val arrivalAwarded = remember { mutableSetOf<String>() }

    LaunchedEffect(content) {
        val node = content
        if (node != null && node.id !in arrivalAwarded) {
            arrivalAwarded.add(node.id)
            award(node.score)
            // Finish the persistence writes even if the screen leaves
            // composition right after arriving.
            withContext(NonCancellable) {
                preferences.markArrivalAwarded(node.id)
                if (onNavigateToMultiplicationTableHub != null) {
                    preferences.markMultiplicationTableSectionCompleted(SECTION_ID)
                    preferences.recordLessonCompletion()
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
                    BackArrowIcon()
                }
                AutoSizeTitleText(
                    text = xs.title,
                    modifier = Modifier.padding(start = 8.dp).weight(1f)
                )
                ScreenAudioButton(
                    lessonId = SMARTPHONE_GAME_FILE,
                    contentId = content?.id
                )
            }
        }

        LessonFrame {
            // The table screen sizes the table from the height the text leaves free, so
            // the table never squeezes (cuts) the lesson text; below the minimum the page
            // scrolls (AGENTS.md: no game may cover, overlap or cut text or buttons).
            val tableFit = rememberAbacusFit(viewportHeight, minAbacusHeight = 190.dp)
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
                else -> Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .then(
                            if (showTable) Modifier.verticalScroll(rememberScrollState()).abacusContent(tableFit)
                            else if (fitsOnScreen) Modifier.heightIn(min = viewportHeight)
                            else Modifier.verticalScroll(rememberScrollState()).heightIn(min = viewportHeight)
                        )
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // The lesson text is the only part that may scroll, and only
                    // on screens too short to hold it, so the navigation buttons
                    // always stay visible.
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .then(
                                if (fitsOnScreen && !showTable) {
                                    Modifier
                                        .weight(1f)
                                        .verticalScroll(rememberScrollState())
                                } else {
                                    Modifier
                                }
                            ),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        content.text?.forEach { text ->
                            if (text == null) return@forEach
                            val html = text.text ?: ""
                            if (text.format?.contains("html") == true) {
                                HtmlRenderer(html = html)
                            } else {
                                MarkdownText(text = html)
                            }
                            Spacer(Modifier.height(8.dp))
                        }
                    }

                    if (showTable) {
                        MultiplicationTableVisualizer(
                            factor = TABLE_OF_NINE,
                            modifier = Modifier.fillMaxWidth(),
                            fit = tableFit
                        )
                    }

                    Spacer(Modifier.height(if (fitsOnScreen) 12.dp else 24.dp))

                    LessonNavRow {
                        if (onNavigatePrev != null) {
                            FilledTonalButton(
                                onClick = onNavigatePrev,
                                colors = ButtonDefaults.filledTonalButtonColors(
                                    containerColor = Color(0xFF4CAF50),
                                    contentColor = Color.White
                                )
                            ) {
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
                            FilledTonalButton(
                                onClick = onNavigateNext,
                                colors = ButtonDefaults.filledTonalButtonColors(
                                    containerColor = Color(0xFF4CAF50),
                                    contentColor = Color.White
                                )
                            ) {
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

                    if (onNavigateToMultiplicationTableHub != null) {
                        Spacer(Modifier.height(16.dp))
                        FilledTonalButton(
                            onClick = onNavigateToMultiplicationTableHub,
                            colors = ButtonDefaults.filledTonalButtonColors(
                                containerColor = Color(0xFF4CAF50),
                                contentColor = Color.White
                            )
                        ) {
                            Text(mcs.multiplicationTable, fontWeight = FontWeight.Bold)
                        }
                    }

                    LessonFooterSpacer()
                }
            }

            content?.takeIf { it.smile.isNotEmpty() }?.let { node ->
                Text(
                    text = smileEmoji(node.smile),
                    fontSize = 40.sp,
                    modifier = Modifier
                        .lessonFooter(Alignment.BottomEnd)
                        .padding(bottom = 8.dp, end = 8.dp)
                )
            }

            content?.sourceMenu?.takeIf { it.isNotEmpty() }?.let { sources ->
                TheLastSourcesMenu(
                    sources = sources,
                    modifier = Modifier.lessonFooter(Alignment.BottomStart)
                )
            }
        }
    }
}

@Composable
private fun TheLastSourcesMenu(
    sources: List<HTSource>,
    modifier: Modifier = Modifier
) {
    val s = LocalUiStrings.current
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current
    var showSourcesMenu by remember { mutableStateOf(false) }
    var activeSource by remember { mutableStateOf<HTSource?>(null) }

    Box(
        modifier = modifier.padding(bottom = 8.dp, start = 8.dp)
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
            onDismissRequest = { activeSource = null; showSourcesMenu = false }
        ) {
            activeSource?.let { source ->
                val url = sourceUrl(source.page)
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
