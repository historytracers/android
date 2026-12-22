// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import com.historytracers.app.ui.components.lessonImage
import com.historytracers.app.ui.components.LessonFooterSpacer
import com.historytracers.app.ui.components.LessonNavRow
import com.historytracers.app.ui.components.AutoSizeTitleText
import com.historytracers.app.ui.components.LessonFrame
import com.historytracers.app.ui.components.ScreenBackButton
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.historytracers.app.data.ContentRepository
import com.historytracers.app.data.ContentResult
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.LocalUiStrings
import com.historytracers.app.ui.components.MarkdownText
import com.historytracers.app.ui.components.ScreenAudioButton
import com.historytracers.app.ui.components.resolveImageSource
import com.historytracers.app.ui.features.handsOnYupanaScreenStringsForLanguage
import com.historytracers.app.ui.features.yupanaSharedStringsForLanguage
import com.historytracers.app.ui.components.safeOpenUri

private const val HANDS_ON_YUPANA_FILE = "8cd2f9e6-6c86-44d5-8de6-9d86bcb93bfa"
private const val HANDS_ON_YUPANA_CONTENT_ID = "608cbcf1-69e2-4a78-bd30-0353d08ffe61"

private fun stripLeadingMarkdownTitle(text: String): String {
    if (!text.startsWith("#### ")) return text
    return text.substringAfter('\n', "").trimStart()
}
private const val IMAGE_URL = "https://www.historytracers.org/images/Mapswire/mapswire-continent_sa-printable-map-south-america-lambert-az-hemi-271_Tawantsuyu.jpg"
private const val ORIGINAL_TEXT_URL = "https://www.historytracers.org/index.html?page=class_content&arg=ea01ab6c-26af-4c7a-ba06-5c1731c83d4d"

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HandsOnYupanaScreen(
    onNavigateBack: () -> Unit = {},
    onNavigateToDrawingToCount: () -> Unit = {}
) {
    val s = LocalUiStrings.current
    val xs = handsOnYupanaScreenStringsForLanguage(LocalAppLanguage.current)
    val ys = yupanaSharedStringsForLanguage(LocalAppLanguage.current)
    val language = LocalAppLanguage.current
    val context = LocalContext.current
    val repo = remember { ContentRepository(context) }

    var instructionText by remember { mutableStateOf<String?>(null) }
    var contentId by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(language) {
        when (val result = repo.loadAndParse("$language/$HANDS_ON_YUPANA_FILE")) {
            is ContentResult.SMGame -> {
                val content = result.data.content
                    ?.firstOrNull { it.id == HANDS_ON_YUPANA_CONTENT_ID }
                instructionText = content?.text?.firstOrNull()?.text
                contentId = content?.id
            }
            else -> {
                instructionText = null
                contentId = null
            }
        }
    }

    var showSourcesMenu by remember { mutableStateOf(false) }
    var showMainTextSubmenu by remember { mutableStateOf(false) }
    var showMapswireSubmenu by remember { mutableStateOf(false) }
    var imageFailed by remember { mutableStateOf(false) }
    val uriHandler = LocalUriHandler.current

    // Same compact top bar as the other lesson screens, outside LessonFrame so the frame's
    // viewport is the body only (see AGENTS.md, Responsive Layout Rules).
    Column(modifier = Modifier.fillMaxSize()) {
        Surface(tonalElevation = 3.dp, modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ScreenBackButton(onClick = onNavigateBack)
                AutoSizeTitleText(
                    text = ys.handsOnYupana,
                    modifier = Modifier.padding(start = 8.dp).weight(1f)
                )
                contentId?.let { id ->
                    ScreenAudioButton(
                        lessonId = HANDS_ON_YUPANA_FILE,
                        contentId = id
                    )
                }
            }
        }
        LessonFrame {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(lessonScrollState)
                    .heightIn(min = viewportHeight)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = ys.tawantsuyu,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    textAlign = TextAlign.Start,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                )

                val instruction = instructionText
                if (instruction != null) {
                    MarkdownText(
                        text = stripLeadingMarkdownTitle(instruction),
                        modifier = Modifier.padding(bottom = 24.dp)
                    )
                } else {
                    Text(
                        text = xs.handsOnYupanaDescription,
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(bottom = 24.dp)
                    )
                }

                if (imageFailed) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 200.dp)
                                .padding(24.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = xs.handsOnYupanaOfflineMessage,
                                style = MaterialTheme.typography.bodyMedium,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                } else {
                    val configuration = LocalConfiguration.current
                    val maxHeight = with(LocalDensity.current) { (configuration.screenHeightDp * 0.4f).dp }
                    AsyncImage(
                        model = ImageRequest.Builder(context)
                            .data(resolveImageSource(IMAGE_URL))
                            .crossfade(true)
                            .build(),
                        contentDescription = ys.handsOnYupana,
                        modifier = Modifier
                            .fillMaxWidth()
                            // Shrinks (down to the frame's minimum) so the button fits above the
                            // Sources menu instead of being cut by its strip.
                            .lessonImage(maxHeight)
                            .padding(horizontal = 8.dp),
                        contentScale = ContentScale.Fit,
                        onError = { imageFailed = true }
                    )
                }

                Text(
                    text = xs.tawantsuyuFigureCaption,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                )

                Spacer(Modifier.height(16.dp))
                Spacer(Modifier.weight(1f))

                LessonNavRow {
                FilledTonalButton(
                    onClick = onNavigateToDrawingToCount,
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = Color(0xFF4CAF50),
                        contentColor = Color.White
                    )
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = xs.drawToCount,
                        fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
                    )
                }
                }
                LessonFooterSpacer()
            }

            Box(
                modifier = Modifier
                    .lessonFooter(Alignment.BottomStart)
                    .padding(bottom = 8.dp, start = 8.dp)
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
                    expanded = showSourcesMenu && !showMainTextSubmenu && !showMapswireSubmenu,
                    onDismissRequest = { showSourcesMenu = false; showMainTextSubmenu = false; showMapswireSubmenu = false }
                ) {
                    DropdownMenuItem(
                        text = { Text(xs.mapswire) },
                        trailingIcon = { Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null) },
                        onClick = { showMapswireSubmenu = true }
                    )
                    DropdownMenuItem(
                        text = { Text(s.common.originalText) },
                        trailingIcon = { Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null) },
                        onClick = { showMainTextSubmenu = true }
                    )
                }

                DropdownMenu(
                    expanded = showMainTextSubmenu,
                    onDismissRequest = { showMainTextSubmenu = false }
                ) {
                    DropdownMenuItem(
                        text = { Text(s.common.copyUrl) },
                        onClick = {
                            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                            clipboard.setPrimaryClip(ClipData.newPlainText("URL", ORIGINAL_TEXT_URL))
                            Toast.makeText(context, s.common.copyUrl, Toast.LENGTH_SHORT).show()
                            showMainTextSubmenu = false
                        }
                    )
                    DropdownMenuItem(
                        text = { Text(s.common.goToUrl) },
                        onClick = {
                            safeOpenUri(uriHandler, ORIGINAL_TEXT_URL)
                            showMainTextSubmenu = false
                        }
                    )
                }

                DropdownMenu(
                    expanded = showMapswireSubmenu,
                    onDismissRequest = { showMapswireSubmenu = false }
                ) {
                    DropdownMenuItem(
                        text = { Text(s.common.copyUrl) },
                        onClick = {
                            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                            clipboard.setPrimaryClip(ClipData.newPlainText("URL", "https://mapswire.com/"))
                            Toast.makeText(context, s.common.copyUrl, Toast.LENGTH_SHORT).show()
                            showMapswireSubmenu = false
                        }
                    )
                    DropdownMenuItem(
                        text = { Text(s.common.goToUrl) },
                        onClick = {
                            safeOpenUri(uriHandler, "https://mapswire.com/")
                            showMapswireSubmenu = false
                        }
                    )
                }
            }
        }
    }
}
