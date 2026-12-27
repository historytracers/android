// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import com.historytracers.app.ui.components.LessonFrame
import com.historytracers.app.ui.components.LessonNavRow
import com.historytracers.app.ui.components.ScreenBackButton
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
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
import com.historytracers.app.ui.components.keepButtonsWhole
import com.historytracers.app.ui.components.lessonImage
import com.historytracers.app.ui.components.resolveImageSource
import com.historytracers.app.ui.components.safeOpenUri
import com.historytracers.app.ui.features.literatureAndFactsScreenStringsForLanguage
import com.historytracers.app.ui.features.firstHumansScreenStringsForLanguage
import com.historytracers.common.HTDate
import com.historytracers.common.HTSource
import com.historytracers.common.SMGameContent
import com.historytracers.common.SMGameFile

/** Smartphone lesson JSON: common/src/smartphone/{lang}/<this id>.json. */
private const val FH_SMARTPHONE_FILE = "b3f19d74-6c2e-4f85-9a0b-51d7e8c4362f"

private const val FH_ORIGIN = "https://www.historytracers.org/"

/** Section recorded in [UserPreferences.completedLiteratureAndFactsSections]. */
const val FIRST_HUMANS_SECTION_ID = "first_humans"

private const val FH_INTRO_ID = "76e8a1e7-dd51-445b-8129-d99a92593d02"
private const val FH_LAYERS_ID = "835f43cf-45fb-4289-8df1-c3c85fed2169"
private const val FH_DIGGING_ID = "2477637e-b441-4e05-bdf1-b475cabff54e"
private const val FH_SAPIENS_ID = "808d2e58-f484-4aa1-a7e3-6ea3c342093d"
private const val FH_NEANDERTHALS_ID = "5a109974-6658-40f7-b383-6f04a8a47593"
private const val FH_DENISOVANS_ID = "799583fb-a11f-481f-8d97-6143df7f131c"
private const val FH_FLORESIENSIS_ID = "99e19514-b5dc-4a3e-8f76-2380fb633c7d"
private const val FH_THINKING_ID = "d19c85a6-94ea-46aa-b9a3-f859739e2222"
private const val FH_ERECTUS_ID = "568cdc07-2c5b-4265-abea-e1e23eaec855"
private const val FH_HABILIS_ID = "6715fd10-2c2b-44bd-ba64-b2293f1a344e"
private const val FH_RUDOLFENSIS_ID = "188b6fd6-5bed-4668-826e-69d6e384c818"
private const val FH_CONCLUSION_ID = "945667f0-ca4b-4630-b747-c7db2d132239"

private val FH_IMG_SRC_REGEX = Regex("""<img[^>]*src\s*=\s*"([^"]+)"""")

@Composable
fun FirstHumansIntroScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FirstHumansContent(FH_INTRO_ID, currentScore, onScoreChanged, onNavigateBack, onNavigateNext = onNavigateNext)
}

@Composable
fun FirstHumansLayersScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FirstHumansContent(FH_LAYERS_ID, currentScore, onScoreChanged, onNavigateBack, onNavigatePrev, onNavigateNext)
}

@Composable
fun FirstHumansDiggingScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FirstHumansContent(FH_DIGGING_ID, currentScore, onScoreChanged, onNavigateBack, onNavigatePrev, onNavigateNext)
}

@Composable
fun FirstHumansSapiensScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FirstHumansContent(FH_SAPIENS_ID, currentScore, onScoreChanged, onNavigateBack, onNavigatePrev, onNavigateNext)
}

@Composable
fun FirstHumansNeanderthalsScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FirstHumansContent(FH_NEANDERTHALS_ID, currentScore, onScoreChanged, onNavigateBack, onNavigatePrev, onNavigateNext)
}

@Composable
fun FirstHumansDenisovansScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FirstHumansContent(FH_DENISOVANS_ID, currentScore, onScoreChanged, onNavigateBack, onNavigatePrev, onNavigateNext)
}

@Composable
fun FirstHumansFloresiensisScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FirstHumansContent(FH_FLORESIENSIS_ID, currentScore, onScoreChanged, onNavigateBack, onNavigatePrev, onNavigateNext)
}

@Composable
fun FirstHumansThinkingScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FirstHumansContent(FH_THINKING_ID, currentScore, onScoreChanged, onNavigateBack, onNavigatePrev, onNavigateNext)
}

@Composable
fun FirstHumansErectusScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FirstHumansContent(FH_ERECTUS_ID, currentScore, onScoreChanged, onNavigateBack, onNavigatePrev, onNavigateNext)
}

@Composable
fun FirstHumansHabilisScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FirstHumansContent(FH_HABILIS_ID, currentScore, onScoreChanged, onNavigateBack, onNavigatePrev, onNavigateNext)
}

@Composable
fun FirstHumansRudolfensisScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateNext: () -> Unit = {}
) {
    FirstHumansContent(FH_RUDOLFENSIS_ID, currentScore, onScoreChanged, onNavigateBack, onNavigatePrev, onNavigateNext)
}

@Composable
fun FirstHumansConclusionScreen(
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigatePrev: () -> Unit = {},
    onNavigateToLiteratureAndFacts: () -> Unit = {}
) {
    FirstHumansContent(
        FH_CONCLUSION_ID,
        currentScore,
        onScoreChanged,
        onNavigateBack,
        onNavigatePrev,
        onNavigateToLiteratureAndFacts = onNavigateToLiteratureAndFacts
    )
}

@Composable
private fun FirstHumansContent(
    contentId: String,
    currentScore: Int,
    onScoreChanged: (Int) -> Unit,
    onNavigateBack: () -> Unit,
    onNavigatePrev: (() -> Unit)? = null,
    onNavigateNext: (() -> Unit)? = null,
    onNavigateToLiteratureAndFacts: (() -> Unit)? = null
) {
    BackHandler { onNavigateBack() }
    val s = LocalUiStrings.current
    val language = LocalAppLanguage.current
    val xs = firstHumansScreenStringsForLanguage(language)
    val context = LocalContext.current
    val repo = remember { ContentRepository(context) }
    val preferences = remember { UserPreferences(context) }
    var game by remember { mutableStateOf<SMGameFile?>(null) }
    var error by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(language) {
        game = null
        error = null
        when (val result = repo.loadAndParse("$language/$FH_SMARTPHONE_FILE")) {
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
            if (onNavigateToLiteratureAndFacts != null) {
                // NonCancellable: leaving the conclusion right away must not drop the
                // completion or the streak; both are written in one edit.
                withContext(NonCancellable) {
                    preferences.completeLiteratureAndFactsSection(FIRST_HUMANS_SECTION_ID)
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
                ScreenBackButton(onClick = onNavigateBack)
                AutoSizeTitleText(
                    text = xs.title,
                    modifier = Modifier.padding(start = 8.dp).weight(1f)
                )
                ScreenAudioButton(
                    lessonId = FH_SMARTPHONE_FILE,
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
            // The page scrolls in the area above the Sources/smile row; that row has its own
            // strip below it, so it never covers any text or button, scrolled or not.
            else -> LessonFrame {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(lessonScrollState)
                        .heightIn(min = viewportHeight)
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    FirstHumansTexts(content)
                    if (content.answer != null) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            FirstHumansAnswerSection(
                                content = content,
                                onAnswered = { points -> award(points) }
                            )
                        }
                    }

                    Spacer(Modifier.height(24.dp))
                    // Short screens: the free space goes above the buttons, so Previous/Next always
                    // sit right above the Sources menu at the bottom, as in the other lessons.
                    Spacer(Modifier.weight(1f))

                    FirstHumansNavigation(
                        onNavigatePrev = onNavigatePrev,
                        onNavigateNext = onNavigateNext,
                        onNavigateToLiteratureAndFacts = onNavigateToLiteratureAndFacts
                    )

                    Spacer(Modifier.height(8.dp))
                }

                FirstHumansBottomRow(
                    content = content,
                    modifier = Modifier.lessonFooter(Alignment.BottomStart)
                )
            }
        }
    }
}

@Composable
private fun ColumnScope.FirstHumansTexts(content: SMGameContent) {
    content.text?.forEach { text ->
        if (text == null) return@forEach
        val value = fhResolveDates(text.text ?: "", text.fillDates)
        val imageUrl = FH_IMG_SRC_REGEX.find(value)?.groupValues?.get(1)
        when {
            text.format?.contains("markdown") == true -> MarkdownText(text = value, modifier = Modifier.fillMaxWidth())
            imageUrl != null -> FirstHumansImage(url = imageUrl, imgDesc = text.imgdesc)
            text.format?.contains("html") == true -> HtmlRenderer(html = value)
            else -> Text(text = value)
        }
        Spacer(Modifier.height(8.dp))
    }
}

/** Replaces every `<htdateN>` with the date converted to the calendar selected in settings. */
@Composable
private fun fhResolveDates(text: String, dates: List<HTDate>?): String {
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
private fun FirstHumansImage(url: String, imgDesc: String?) {
    val s = LocalUiStrings.current
    val maxHeight = (LocalConfiguration.current.screenHeightDp * 0.4f).dp
    SubcomposeAsyncImage(
        model = resolveImageSource(url),
        contentDescription = imgDesc?.trim('*'),
        modifier = Modifier
            .fillMaxWidth()
            .lessonImage(maxHeight)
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
private fun FirstHumansNavigation(
    onNavigatePrev: (() -> Unit)?,
    onNavigateNext: (() -> Unit)?,
    onNavigateToLiteratureAndFacts: (() -> Unit)?
) {
    val s = LocalUiStrings.current
    val hub = literatureAndFactsScreenStringsForLanguage(LocalAppLanguage.current)
    val green = ButtonDefaults.filledTonalButtonColors(
        containerColor = Color(0xFF4CAF50),
        contentColor = Color.White
    )
    LessonNavRow {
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
    if (onNavigateToLiteratureAndFacts != null) {
        Spacer(Modifier.height(12.dp))
        FilledTonalButton(
            onClick = onNavigateToLiteratureAndFacts,
            modifier = Modifier.keepButtonsWhole(),
            colors = green
        ) {
            Text(hub.title, fontWeight = FontWeight.Bold)
        }
    }
}

/** Sources menu on the left and the smile on the right, below the buttons. */
@Composable
private fun FirstHumansBottomRow(content: SMGameContent, modifier: Modifier = Modifier) {
    // Opaque like the page, so text scrolling under the fixed Sources/smile row never mixes with it.
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
            .padding(start = 4.dp, end = 4.dp, bottom = 4.dp)
    ) {
        content.sourceMenu?.takeIf { it.isNotEmpty() }?.let { sources ->
            FirstHumansSourcesMenu(
                sources = sources,
                modifier = Modifier.align(Alignment.BottomStart)
            )
        }
        if (content.smile.isNotEmpty()) {
            Text(
                text = fhSmileEmoji(content.smile),
                fontSize = 40.sp,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(bottom = 4.dp, end = 4.dp)
            )
        }
    }
}

@Composable
private fun FirstHumansAnswerSection(
    content: SMGameContent,
    onAnswered: (Int) -> Unit
) {
    val s = LocalUiStrings.current
    val xs = firstHumansScreenStringsForLanguage(LocalAppLanguage.current)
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
        Row(
            modifier = Modifier.keepButtonsWhole(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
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

private fun fhSmileEmoji(smile: String): String = when (smile) {
    "thinking", "think" -> "🤔"
    "happy" -> "😊"
    "nerd" -> "🤓"
    "shocking", "surprise" -> "😲"
    "party" -> "🥳"
    "inlove", "loving" -> "😍"
    else -> "😊"
}

private fun fhSourceUrl(page: String): String =
    if (page.startsWith("index.html")) FH_ORIGIN + page else page

@Composable
private fun FirstHumansSourcesMenu(sources: List<HTSource>, modifier: Modifier = Modifier) {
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
                val url = fhSourceUrl(source.page)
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
