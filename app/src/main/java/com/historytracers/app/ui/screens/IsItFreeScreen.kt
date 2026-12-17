// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.historytracers.app.data.ContentRepository
import com.historytracers.app.data.ContentResult
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.LocalUiStrings
import com.historytracers.app.ui.features.hubTitleStringsForLanguage
import com.historytracers.app.ui.features.isItFreeScreenStringsForLanguage
import com.historytracers.app.ui.components.AutoSizeTitleText
import com.historytracers.app.ui.components.HubPreviousButton
import com.historytracers.app.ui.components.ScreenAudioButton
import com.historytracers.app.ui.components.safeOpenUri
import com.historytracers.common.SMGameContent

private const val IS_IT_FREE_AUDIO_LESSON = "5356e64c-c329-4f04-a291-4f8c9b69d574"
private const val IS_IT_FREE_AUDIO_CONTENT = "a539b1c4-2b34-4e34-aa8c-0c1b86aefc7b"

@Composable
fun IsItFreeScreen(onNavigateToAbout: () -> Unit, onNavigateBack: () -> Unit) {
    val s = LocalUiStrings.current
    val hts = hubTitleStringsForLanguage(LocalAppLanguage.current)
    val xs = isItFreeScreenStringsForLanguage(LocalAppLanguage.current)
    val language = LocalAppLanguage.current
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current
    val repo = remember(context) { ContentRepository(context) }

    var content by remember(language) { mutableStateOf<SMGameContent?>(null) }
    var loading by remember(language) { mutableStateOf(true) }

    LaunchedEffect(language) {
        loading = true
        when (val result = repo.loadAndParse("$language/$IS_IT_FREE_AUDIO_LESSON")) {
            is ContentResult.SMGame -> {
                content = result.data.content?.firstOrNull { it.id == IS_IT_FREE_AUDIO_CONTENT }
                    ?: result.data.content?.firstOrNull()
            }
            else -> content = null
        }
        loading = false
    }

    val texts = content?.text?.filterNotNull().orEmpty()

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
                AutoSizeTitleText(
                    text = hts.isItFree,
                    modifier = Modifier
                        .padding(start = 12.dp)
                        .weight(1f)
                )
                ScreenAudioButton(
                    lessonId = IS_IT_FREE_AUDIO_LESSON,
                    contentId = content?.id ?: IS_IT_FREE_AUDIO_CONTENT
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 32.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(16.dp))

            if (loading) {
                CircularProgressIndicator()

                Spacer(Modifier.height(24.dp))
            } else if (texts.isEmpty()) {
                // Fallback if the lesson asset is missing.
                Text(
                    text = hts.isItFreeContent,
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(Modifier.height(16.dp))

                Text(
                    text = hts.isItFreeDonateCall,
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(Modifier.height(16.dp))
            } else {
                // The donation buttons sit between the second and the third paragraph:
                // the JSON keeps the opening paragraphs in the first text entry and the
                // closing paragraph in the following ones.
                LessonTexts(
                    texts = listOf(texts.first()),
                    repo = repo,
                    modifier = Modifier.padding(horizontal = 0.dp)
                )

                Spacer(Modifier.height(16.dp))
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = {
                        safeOpenUri(uriHandler, "https://www.patreon.com/bePatron?u=104667333")
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(xs.patreon)
                }

                Button(
                    onClick = {
                        safeOpenUri(uriHandler, "https://www.paypal.com/donate/?hosted_button_id=F9SD36K5M3BW6")
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(xs.paypal)
                }
            }

            Spacer(Modifier.height(12.dp))

            Button(
                onClick = {
                    safeOpenUri(uriHandler, "https://historytracers.causevox.com/")
                },
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text(xs.causevox)
            }

            if (!loading && texts.size > 1) {
                Spacer(Modifier.height(16.dp))

                LessonTexts(
                    texts = texts.drop(1),
                    repo = repo,
                    modifier = Modifier.padding(horizontal = 0.dp)
                )
            }

            if (!loading && texts.isEmpty()) {
                Spacer(Modifier.height(24.dp))

                Text(
                    text = hts.isItFreeFollowPrefix,
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(Modifier.height(16.dp))

            Button(onClick = onNavigateToAbout) {
                Text(hts.aboutUs)
            }

            Spacer(Modifier.height(32.dp))

            HubPreviousButton(onClick = onNavigateBack)

            Spacer(Modifier.height(32.dp))
        }
    }
}
