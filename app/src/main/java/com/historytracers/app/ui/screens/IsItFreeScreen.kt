// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.LocalUiStrings
import com.historytracers.app.ui.features.hubTitleStringsForLanguage
import com.historytracers.app.ui.features.isItFreeScreenStringsForLanguage
import com.historytracers.app.ui.components.AutoSizeTitleText
import com.historytracers.app.ui.components.ScreenAudioButton
import com.historytracers.app.ui.components.safeOpenUri

private const val IS_IT_FREE_AUDIO_LESSON = "5356e64c-c329-4f04-a291-4f8c9b69d574"
private const val IS_IT_FREE_AUDIO_CONTENT = "a539b1c4-2b34-4e34-aa8c-0c1b86aefc7b"

@Composable
fun IsItFreeScreen(onNavigateToAbout: () -> Unit) {
    val s = LocalUiStrings.current
    val hts = hubTitleStringsForLanguage(LocalAppLanguage.current)
    val xs = isItFreeScreenStringsForLanguage(LocalAppLanguage.current)
    val uriHandler = LocalUriHandler.current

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
                    contentId = IS_IT_FREE_AUDIO_CONTENT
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
            Spacer(Modifier.height(24.dp))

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

            Button(onClick = {
                safeOpenUri(uriHandler, "https://www.patreon.com/bePatron?u=104667333")
            }) {
                Text(xs.patreon)
            }

            Spacer(Modifier.height(8.dp))

            Button(onClick = {
                safeOpenUri(uriHandler, "https://www.paypal.com/donate/?hosted_button_id=F9SD36K5M3BW6")
            }) {
                Text(xs.paypal)
            }

            Spacer(Modifier.height(24.dp))

            Text(
                text = hts.isItFreeFollowPrefix,
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(12.dp))

            Button(onClick = onNavigateToAbout) {
                Text(hts.aboutUs)
            }

            Spacer(Modifier.height(32.dp))
        }
    }
}
