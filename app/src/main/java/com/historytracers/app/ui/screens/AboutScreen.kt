// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import android.content.ActivityNotFoundException
import android.content.Intent
import android.os.Build
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import com.historytracers.app.data.ContentRepository
import com.historytracers.app.data.ContentResult
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.LocalUiStrings
import com.historytracers.app.ui.components.AutoSizeTitleText
import com.historytracers.app.ui.components.HubPreviousButton
import com.historytracers.app.ui.components.MarkdownText
import com.historytracers.app.ui.components.ScreenAudioButton
import com.historytracers.app.ui.components.TextRenderer
import com.historytracers.app.ui.components.safeCopyUrl
import com.historytracers.app.ui.components.safeOpenUri
import com.historytracers.app.ui.features.aboutScreenStringsForLanguage
import com.historytracers.app.ui.features.hubTitleStringsForLanguage
import com.historytracers.common.HTText
import com.historytracers.common.SMGameContent
import com.historytracers.app.R

private const val ABOUT_AUDIO_LESSON = "f4d6114d-2de5-40d9-89c9-ab21ddfb732a"
private const val ABOUT_AUDIO_CONTENT = "26c1add1-8fd7-4657-8a9b-87db399f90f4"

private data class SocialLink(
    val url: String,
    val color: Color,
    val drawableRes: Int
)

private val socialLinks = listOf(
    SocialLink("https://twitter.com/historytracers", Color(0xFF000000), R.drawable.ic_twitter),
    SocialLink("https://www.facebook.com/groups/1141076993937832", Color(0xFF1877F2), R.drawable.ic_facebook),
    SocialLink("https://www.instagram.com/historytracers/", Color(0xFFE1306C), R.drawable.ic_instagram),
    SocialLink("https://www.threads.net/@historytracers", Color(0xFF000000), R.drawable.ic_threads),
    SocialLink("https://bsky.app/profile/historytracers.bsky.social", Color(0xFF0085FF), R.drawable.ic_bluesky),
    SocialLink("https://www.youtube.com/@HistoryTracers", Color(0xFFFF0000), R.drawable.ic_youtube),
    SocialLink("https://github.com/historytracers/historytracers", Color(0xFF333333), R.drawable.ic_github),
    SocialLink("https://creators.spotify.com/pod/profile/thiago-marques03/", Color(0xFF1DB954), R.drawable.ic_spotify),
)

/**
 * Removes the leading `#### Title` heading from a lesson body. The screen already shows
 * that title in its top bar, and the heading stays in the JSON for the narration.
 */
internal fun bodyWithoutTitleHeading(text: String): String =
    text.replaceFirst(Regex("^\\s*####\\s+[^\\n]*\\n+"), "")

@Composable
fun AboutScreen(onNavigateBack: () -> Unit) {
    val s = LocalUiStrings.current
    val hts = hubTitleStringsForLanguage(LocalAppLanguage.current)
    val language = LocalAppLanguage.current
    val context = LocalContext.current
    val repo = remember(context) { ContentRepository(context) }

    var content by remember(language) { mutableStateOf<SMGameContent?>(null) }
    var loading by remember(language) { mutableStateOf(true) }

    LaunchedEffect(language) {
        loading = true
        when (val result = repo.loadAndParse("$language/$ABOUT_AUDIO_LESSON")) {
            is ContentResult.SMGame -> {
                content = result.data.content?.firstOrNull { it.id == ABOUT_AUDIO_CONTENT }
                    ?: result.data.content?.firstOrNull()
            }
            else -> content = null
        }
        loading = false
    }

    val texts = content?.text?.filterNotNull().orEmpty()

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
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
                AutoSizeTitleText(
                    text = hts.aboutUs,
                    modifier = Modifier
                        .padding(start = 12.dp)
                        .weight(1f)
                )
                ScreenAudioButton(
                    lessonId = ABOUT_AUDIO_LESSON,
                    contentId = content?.id ?: ABOUT_AUDIO_CONTENT
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(32.dp))

            Icon(
                Icons.Default.Info,
                contentDescription = null,
                modifier = Modifier.size(64.dp),
                tint = MaterialTheme.colorScheme.primary
            )

            Spacer(Modifier.height(24.dp))

            if (loading) {
                CircularProgressIndicator()
            } else if (texts.isEmpty()) {
                Text(
                    text = hts.aboutDescription,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Normal,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 32.dp)
                )
            } else {
                LessonTexts(
                    texts = texts,
                    repo = repo,
                    modifier = Modifier.padding(horizontal = 24.dp)
                )
            }

            Spacer(Modifier.height(32.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                socialLinks.forEach { link ->
                    SocialIconButton(link = link)
                }
            }

            Spacer(Modifier.height(32.dp))

            HubPreviousButton(onClick = onNavigateBack)

            Spacer(Modifier.height(32.dp))
        }
    }
}

/** Renders the lesson text entries the same way the other smartphone screens do. */
@Composable
internal fun LessonTexts(
    texts: List<HTText>,
    repo: ContentRepository,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        texts.forEachIndexed { index, text ->
            if (index > 0) Spacer(Modifier.height(12.dp))
            when (text.format) {
                "markdown" -> MarkdownText(
                    text = bodyWithoutTitleHeading(text.text ?: "")
                )
                else -> TextRenderer(text = text, repo = repo)
            }
        }
    }
}

@Composable
private fun SocialIconButton(link: SocialLink) {
    val s = LocalUiStrings.current
    val xs = aboutScreenStringsForLanguage(LocalAppLanguage.current)
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current
    var showMenu by remember { mutableStateOf(false) }

    Box {
        Box(
            modifier = Modifier
                .size(40.dp)
                .padding(2.dp)
                .clip(CircleShape)
                .background(link.color)
                .clickable { showMenu = true },
            contentAlignment = Alignment.Center
        ) {
            val painter: Painter = painterResource(id = link.drawableRes)
            Icon(
                painter = painter,
                contentDescription = null,
                modifier = Modifier.size(22.dp),
                tint = Color.White
            )
        }

        DropdownMenu(
            expanded = showMenu,
            onDismissRequest = { showMenu = false }
        ) {
            DropdownMenuItem(
                text = { Text(s.common.copyUrl) },
                onClick = {
                    showMenu = false
                    safeCopyUrl(context, link.url, s.common.copyUrl)
                }
            )
            DropdownMenuItem(
                text = { Text(s.common.goToUrl) },
                onClick = {
                    showMenu = false
                    if (!safeOpenUri(uriHandler, link.url)) {
                        Toast.makeText(context, xs.appNotInstalled, Toast.LENGTH_SHORT).show()
                    }
                }
            )
            DropdownMenuItem(
                text = { Text(xs.openApp) },
                onClick = {
                    showMenu = false
                    try {
                        val intent = Intent(Intent.ACTION_VIEW, link.url.toUri()).apply {
                            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                                addFlags(Intent.FLAG_ACTIVITY_REQUIRE_NON_BROWSER)
                            }
                        }
                        context.startActivity(intent)
                    } catch (_: ActivityNotFoundException) {
                        Toast.makeText(context, xs.appNotInstalled, Toast.LENGTH_SHORT).show()
                    }
                }
            )
        }
    }
}
