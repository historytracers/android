// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import com.historytracers.app.ui.components.topBarIconButtonSize
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.historytracers.app.data.UserPreferences
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.LocalUiStrings
import com.historytracers.app.ui.components.ContinuityFigure
import com.historytracers.app.ui.components.FirstRunTour
import com.historytracers.app.ui.components.FirstRunTourStep
import com.historytracers.app.ui.features.subjectsScreenStringsForLanguage
import com.historytracers.app.ui.theme.ButtonYellow
import kotlinx.coroutines.launch

private const val KNOWLEDGE_TOUR_HINT = "knowledge_tour"

/** Circular button size shared by every hub (see AGENTS.md, Circular Hub Buttons). */
private val SUBJECT_CIRCLE_SIZE = 96.dp

private data class SubjectItem(
    val title: String,
    val tagline: String,
    val icons: List<String> = emptyList(),
    /** Drawing shown inside the circle instead of [icons]. */
    val figure: (@Composable () -> Unit)? = null,
    val onClick: () -> Unit,
)

@Composable
fun SubjectsScreen(
    onNavigateToFundamentals: () -> Unit = {},
    onNavigateToPhysics: () -> Unit = {},
    onNavigateToChemistry: () -> Unit = {},
    onNavigateToHumanHistory: () -> Unit = {}
) {
    val s = LocalUiStrings.current
    val ss = subjectsScreenStringsForLanguage(LocalAppLanguage.current)
    val context = LocalContext.current
    val preferences = remember { UserPreferences(context) }
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    var showResetMenu by remember { mutableStateOf(false) }
    var showResetDialog by remember { mutableStateOf(false) }

    // null while the saved hints are loading, so the tour never flashes for returning users.
    val seenHints by preferences.seenUiHints.collectAsState(initial = null)
    val showTour = seenHints != null && KNOWLEDGE_TOUR_HINT !in seenHints!!

    Box(modifier = Modifier.fillMaxSize()) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            // A very short window (landscape, split screen) cannot hold the subject
            // button plus the card, so the whole page scrolls instead.
            val shortWindow = maxHeight < 480.dp

            // The card grows with the font scale; capping it keeps the subject button on
            // screen instead of letting the text push it out of the window.
            val cardMaxHeight = (maxHeight * 0.35f).coerceIn(96.dp, 240.dp)

            val subjects = listOf(
                SubjectItem(
                    title = ss.fundamentals,
                    tagline = ss.fundamentalsTagline,
                    icons = listOf("\u2B50", "\uD83E\uDDEC", "\u2795"),
                    onClick = onNavigateToFundamentals
                ),
                // No hub yet: the button only announces the coming classes.
                SubjectItem(
                    title = ss.continuity,
                    tagline = ss.continuity,
                    figure = { ContinuityFigure() },
                    onClick = {
                        scope.launch { snackbarHostState.showSnackbar(ss.comingSoon) }
                    }
                ),
                SubjectItem(
                    title = ss.physics,
                    tagline = ss.physicsTagline,
                    icons = listOf("⚛️", "⭐"),
                    onClick = onNavigateToPhysics
                ),
                SubjectItem(
                    title = ss.humanHistory,
                    tagline = ss.humanHistory,
                    icons = listOf("\uD83E\uDDD1"),
                    onClick = onNavigateToHumanHistory
                )
            )

            Column(
                modifier = if (shortWindow) {
                    Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                } else {
                    Modifier.fillMaxSize()
                }
            ) {
                SubjectGrid(
                    subjects = subjects,
                    modifier = if (shortWindow) Modifier.fillMaxWidth() else Modifier.weight(1f),
                    scrollable = !shortWindow
                )

                NewContentCard(
                    text = ss.newContentCard,
                    maxCardHeight = cardMaxHeight,
                    modifier = Modifier.padding(start = 24.dp, end = 24.dp, bottom = 24.dp)
                )
            }
        }

        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(8.dp)
        ) {
            IconButton(
                        onClick = { showResetMenu = true },
                        modifier = Modifier.size(topBarIconButtonSize())
                    ) {
                Icon(
                    Icons.Default.MoreVert,
                    contentDescription = s.common.menu,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            DropdownMenu(
                expanded = showResetMenu,
                onDismissRequest = { showResetMenu = false }
            ) {
                DropdownMenuItem(
                    text = { Text(s.common.resetClasses) },
                    onClick = {
                        showResetMenu = false
                        showResetDialog = true
                    }
                )
            }
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier.align(Alignment.BottomCenter)
        )

        if (showTour) {
            FirstRunTour(
                steps = listOf(
                    FirstRunTourStep(
                        text = ss.tourMenu,
                        alignment = Alignment.TopStart,
                        padding = PaddingValues(start = 12.dp, top = 72.dp, end = 96.dp)
                    ),
                    FirstRunTourStep(
                        text = ss.tourOptions,
                        alignment = Alignment.TopEnd,
                        padding = PaddingValues(end = 12.dp, top = 72.dp, start = 96.dp)
                    ),
                    FirstRunTourStep(
                        text = ss.tourSubject,
                        alignment = Alignment.Center,
                        padding = PaddingValues(24.dp)
                    )
                ),
                nextLabel = s.common.next,
                finishLabel = s.common.gotIt,
                onFinish = { scope.launch { preferences.markUiHintSeen(KNOWLEDGE_TOUR_HINT) } }
            )
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text(s.common.resetClasses) },
            text = { Text(s.common.resetClassesMessage) },
            confirmButton = {
                TextButton(
                    onClick = {
                        showResetDialog = false
                        scope.launch { preferences.resetAllClasses() }
                    }
                ) {
                    Text(s.common.ok)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text(s.common.cancel)
                }
            }
        )
    }
}

@Composable
private fun SubjectGrid(
    subjects: List<SubjectItem>,
    modifier: Modifier = Modifier,
    scrollable: Boolean = true
) {
    Box(modifier = modifier) {
        val horizontalPadding = 24.dp
        val itemGap = 28.dp
        // Same fixed size as every circular hub button (AGENTS.md: 96 dp, never derived from
        // the screen); the buttons stay stacked vertically, one per line.
        val circleSize = SUBJECT_CIRCLE_SIZE

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = if (scrollable) {
                    Modifier
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = horizontalPadding, vertical = 24.dp)
                } else {
                    Modifier.padding(horizontal = horizontalPadding, vertical = 24.dp)
                },
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                subjects.forEachIndexed { index, subject ->
                    if (index > 0) {
                        Spacer(Modifier.height(itemGap))
                    }
                    SubjectButton(
                        subject = subject,
                        circleSize = circleSize,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                Spacer(Modifier.height(8.dp))
            }
        }
    }
}

/** Rounded card that invites the user to ask for new content from the About Us screen. */
@Composable
private fun NewContentCard(
    text: String,
    maxCardHeight: Dp,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(16.dp)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(max = maxCardHeight)
            .clip(shape)
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
            .border(2.dp, MaterialTheme.colorScheme.primary, shape)
    ) {
        // The text scrolls inside the card, so a larger font scale never pushes the
        // subject button out of the window.
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 14.dp)
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun SubjectButton(
    subject: SubjectItem,
    circleSize: Dp,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .size(circleSize)
                .shadow(4.dp, CircleShape)
                .clip(CircleShape)
                .background(ButtonYellow)
                .clickable(role = Role.Button, onClick = subject.onClick)
                .semantics {
                    contentDescription = if (subject.title == subject.tagline) {
                        subject.title
                    } else {
                        "${subject.title}. ${subject.tagline}"
                    }
                },
            contentAlignment = Alignment.Center
        ) {
            if (subject.figure != null) {
                subject.figure.invoke()
            } else {
                val baseSize = when {
                    subject.icons.size >= 3 -> 24.dp
                    subject.icons.size == 2 -> 30.dp
                    else -> 52.dp
                }
                val iconCount = subject.icons.size.coerceAtLeast(1)
                val iconGap = 2.dp * (iconCount - 1)
                // Emoji glyphs are wider than their font size and the circle narrows off-center,
                // so they get 75% of the width to stay inside the circle on small phones.
                val availablePerIcon = ((maxWidth * 0.75f - iconGap) / iconCount).coerceAtMost(maxHeight)
                val fittedEmojiSize = with(LocalDensity.current) {
                    minOf(availablePerIcon, baseSize).toSp()
                }
                Row(
                    horizontalArrangement = Arrangement.spacedBy(2.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    subject.icons.forEach { icon ->
                        Text(text = icon, fontSize = fittedEmojiSize)
                    }
                }
            }
        }

        Spacer(Modifier.height(12.dp))

        Text(
            text = subject.tagline,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.widthIn(max = 280.dp)
        )
    }
}
