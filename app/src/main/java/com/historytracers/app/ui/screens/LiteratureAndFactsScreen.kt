// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.historytracers.app.R
import com.historytracers.app.data.LevelGroupController
import com.historytracers.app.data.UserPreferences
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.LocalUiStrings
import com.historytracers.app.ui.components.AutoSizeTitleText
import com.historytracers.app.ui.components.HubPreviousButton
import com.historytracers.app.ui.components.ScreenBackButton
import com.historytracers.app.ui.components.observeAllCompleted
import com.historytracers.app.ui.components.topBarIconButtonSize
import com.historytracers.app.ui.features.literatureAndFactsScreenStringsForLanguage
import com.historytracers.app.ui.theme.ButtonYellow
import com.historytracers.app.ui.theme.ButtonYellowDark
import com.historytracers.app.ui.theme.FlagBlueDark
import com.historytracers.app.ui.theme.FlagBlueLight
import com.historytracers.app.ui.theme.OnButtonYellow
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/** Circle size shared with the other hubs (e.g. Who Am I?). */
private val HUB_CIRCLE_SIZE = 96.dp

/** Size of the symbol inside each circle, as in Who Am I?. */
private val HUB_CIRCLE_CONTENT_SIZE = 52.dp

/** Level claimed by the Literature and Facts "Next Level" flag. */
private const val LITERATURE_AND_FACTS_LEVEL_ID = "literature_and_facts"

/** Bonus awarded once when the Literature and Facts level is claimed, as in the other hubs. */
private const val LITERATURE_AND_FACTS_LEVEL_BONUS = 10

/**
 * Every class of the hub that records completion. The "Next Level" flag waits for all of
 * them, and the Literature and Facts button of the Human History hub turns dark once they
 * are done.
 */
val LITERATURE_AND_FACTS_LEVEL_SECTION_IDS = listOf(
    WHICH_SOURCE_SECTION_ID,
    FIRST_HUMANS_SECTION_ID,
    MIDDLE_EAST_ARCHAEOLOGY_SECTION_ID,
    MESOAMERICAN_ARCHAEOLOGY_SECTION_ID,
    ARE_YOU_MY_FATHER_SECTION_ID,
    OUR_SURNAME_SECTION_ID,
    REVIEWING_SECTION_ID
)

/** Hub of the Literature and Facts classes, opened from the Human History screen. */
@Composable
fun LiteratureAndFactsScreen(
    scrollState: ScrollState = rememberScrollState(),
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateToCongratulation: () -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigateToWhichSource: () -> Unit = {},
    onNavigateToFirstHumans: () -> Unit = {},
    onNavigateToMiddleEastArchaeology: () -> Unit = {},
    onNavigateToMesoamericanArchaeology: () -> Unit = {},
    onNavigateToAreYouMyFather: () -> Unit = {},
    onNavigateToOurSurname: () -> Unit = {},
    onNavigateToReviewing: () -> Unit = {}
) {
    val s = LocalUiStrings.current
    val xs = literatureAndFactsScreenStringsForLanguage(LocalAppLanguage.current)
    val context = LocalContext.current
    val preferences = remember { UserPreferences(context) }
    val scope = rememberCoroutineScope()
    var showResetMenu by remember { mutableStateOf(false) }
    var showResetDialog by remember { mutableStateOf(false) }

    val completedSections by preferences.completedLiteratureAndFactsSections.collectAsState(initial = emptySet())
    val whichSourceDone = WHICH_SOURCE_SECTION_ID in completedSections
    val firstHumansDone = FIRST_HUMANS_SECTION_ID in completedSections
    val middleEastArchaeologyDone = MIDDLE_EAST_ARCHAEOLOGY_SECTION_ID in completedSections
    val mesoamericanArchaeologyDone = MESOAMERICAN_ARCHAEOLOGY_SECTION_ID in completedSections
    val areYouMyFatherDone = ARE_YOU_MY_FATHER_SECTION_ID in completedSections
    val ourSurnameDone = OUR_SURNAME_SECTION_ID in completedSections
    val reviewingDone = REVIEWING_SECTION_ID in completedSections

    // "Next Level" flag: enabled once every class above is completed.
    val levelController = remember {
        LevelGroupController(LITERATURE_AND_FACTS_LEVEL_SECTION_IDS, completedSections)
    }
    LaunchedEffect(completedSections) {
        levelController.syncFromPersisted(completedSections)
    }
    val levelUnlocked = levelController.observeAllCompleted()
    val claimedLevels by preferences.claimedLevels.collectAsState(initial = emptySet())
    val levelClaimed = LITERATURE_AND_FACTS_LEVEL_ID in claimedLevels
    var claiming by remember { mutableStateOf(false) }
    val latestCurrentScore by rememberUpdatedState(currentScore)

    fun claimLiteratureAndFactsLevel() {
        if (claiming || levelClaimed) return
        claiming = true
        scope.launch {
            val committed = withContext(NonCancellable) {
                preferences.claimLevel(LITERATURE_AND_FACTS_LEVEL_ID, LITERATURE_AND_FACTS_LEVEL_BONUS, recordCompletion = true)
            }
            claiming = false
            if (committed != null) {
                onScoreChanged(maxOf(committed, latestCurrentScore))
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 64.dp),
            contentAlignment = Alignment.Center
        ) {
            // Scrolls only when a very short window or a large font scale cannot hold
            // every button.
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(scrollState)
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Turns dark once the class conclusion is reached.
                LiteratureAndFactsCircleButton(
                    label = xs.whichSource,
                    containerColor = if (whichSourceDone) ButtonYellowDark else ButtonYellow,
                    onClick = onNavigateToWhichSource
                ) {
                    Text(
                        text = "?",
                        color = OnButtonYellow,
                        fontWeight = FontWeight.Bold,
                        fontSize = with(LocalDensity.current) { HUB_CIRCLE_CONTENT_SIZE.toSp() }
                    )
                }

                // Turns dark once the class conclusion is reached.
                LiteratureAndFactsCircleButton(
                    label = xs.firstHumans,
                    containerColor = if (firstHumansDone) ButtonYellowDark else ButtonYellow,
                    onClick = onNavigateToFirstHumans
                ) {
                    Text(
                        text = "\uD83D\uDC80",
                        fontSize = with(LocalDensity.current) { HUB_CIRCLE_CONTENT_SIZE.toSp() }
                    )
                }

                // Turns dark once a game is finished.
                LiteratureAndFactsCircleButton(
                    label = xs.middleEastArchaeology,
                    containerColor = if (middleEastArchaeologyDone) ButtonYellowDark else ButtonYellow,
                    onClick = onNavigateToMiddleEastArchaeology
                ) {
                    Image(
                        painter = painterResource(R.drawable.ic_cuneiform),
                        contentDescription = null,
                        modifier = Modifier.size(HUB_CIRCLE_CONTENT_SIZE)
                    )
                }

                // Turns dark once a game is finished.
                LiteratureAndFactsCircleButton(
                    label = xs.mesoamericanArchaeology,
                    containerColor = if (mesoamericanArchaeologyDone) ButtonYellowDark else ButtonYellow,
                    onClick = onNavigateToMesoamericanArchaeology
                ) {
                    Image(
                        painter = painterResource(R.drawable.ic_mesoamerican_vase),
                        contentDescription = null,
                        modifier = Modifier.size(HUB_CIRCLE_CONTENT_SIZE)
                    )
                }

                // Turns dark once a game is finished.
                LiteratureAndFactsCircleButton(
                    label = xs.areYouMyFather,
                    containerColor = if (areYouMyFatherDone) ButtonYellowDark else ButtonYellow,
                    onClick = onNavigateToAreYouMyFather
                ) {
                    Image(
                        painter = painterResource(R.drawable.ic_king_crown),
                        contentDescription = null,
                        modifier = Modifier.size(HUB_CIRCLE_CONTENT_SIZE)
                    )
                }

                // Turns dark once a game is finished.
                LiteratureAndFactsCircleButton(
                    label = xs.ourSurname,
                    containerColor = if (ourSurnameDone) ButtonYellowDark else ButtonYellow,
                    onClick = onNavigateToOurSurname
                ) {
                    Image(
                        painter = painterResource(R.drawable.ic_family),
                        contentDescription = null,
                        modifier = Modifier.size(HUB_CIRCLE_CONTENT_SIZE)
                    )
                }

                // Turns dark once the class conclusion is reached.
                LiteratureAndFactsCircleButton(
                    label = xs.reviewing,
                    containerColor = if (reviewingDone) ButtonYellowDark else ButtonYellow,
                    onClick = onNavigateToReviewing
                ) {
                    Text(
                        text = "\uD83E\uDD14",
                        fontSize = with(LocalDensity.current) { HUB_CIRCLE_CONTENT_SIZE.toSp() }
                    )
                }

                // Next Level: unlocked once all the classes above are completed.
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    FilledIconButton(
                        onClick = {
                            claimLiteratureAndFactsLevel()
                            onNavigateToCongratulation()
                        },
                        enabled = levelUnlocked,
                        modifier = Modifier.size(HUB_CIRCLE_SIZE),
                        shape = CircleShape,
                        colors = IconButtonDefaults.filledIconButtonColors(
                            containerColor = if (levelClaimed) FlagBlueDark else FlagBlueLight,
                            disabledContainerColor = FlagBlueLight
                        )
                    ) {
                        Icon(
                            painterResource(R.drawable.ic_flag),
                            contentDescription = s.common.nextLevel,
                            modifier = Modifier.size(HUB_CIRCLE_CONTENT_SIZE),
                            tint = Color.Unspecified
                        )
                    }

                    Spacer(Modifier.height(12.dp))

                    Text(
                        text = s.common.nextLevel,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.widthIn(max = 280.dp)
                    )
                }

                // Returns to the parent screen, up to the Knowledge (subject home) screen.
                HubPreviousButton(onClick = onNavigateBack)
            }
        }

        Surface(
            tonalElevation = 3.dp,
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.TopCenter)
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
                Box {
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
            }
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
private fun LiteratureAndFactsCircleButton(
    label: String,
    containerColor: Color,
    onClick: () -> Unit,
    content: @Composable () -> Unit
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(HUB_CIRCLE_SIZE)
                .shadow(4.dp, CircleShape)
                .clip(CircleShape)
                .background(containerColor)
                .clickable(role = Role.Button, onClick = onClick)
                .semantics { contentDescription = label },
            contentAlignment = Alignment.Center
        ) {
            content()
        }

        Spacer(Modifier.height(12.dp))

        Text(
            text = label,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.widthIn(max = 280.dp)
        )
    }
}
