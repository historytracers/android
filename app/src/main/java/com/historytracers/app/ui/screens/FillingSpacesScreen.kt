// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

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
import com.historytracers.app.ui.components.FillingSpacesFigure
import com.historytracers.app.ui.components.HubPreviousButton
import com.historytracers.app.ui.components.HubSymbol
import com.historytracers.app.ui.components.MountainAndPyramidFigure
import com.historytracers.app.ui.components.ScreenBackButton
import com.historytracers.app.ui.components.observeAllCompleted
import com.historytracers.app.ui.components.topBarIconButtonSize
import com.historytracers.app.ui.features.fillingSpacesScreenStringsForLanguage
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

/** Level claimed by the Filling Spaces "Next Level" flag. */
private const val FILLING_SPACES_LEVEL_ID = "filling_spaces"

/** Bonus awarded once when the Filling Spaces level is claimed, as in the other hubs. */
private const val FILLING_SPACES_LEVEL_BONUS = 10

/**
 * Every class of the hub that records completion. The "Next Level" flag waits for all of
 * them, and the Filling Spaces button of the The Language Is Continuous hub turns dark once they
 * are done.
 */
val FILLING_SPACES_LEVEL_SECTION_IDS = listOf(
    CONTINUITY_SECTION_ID,
    COPYING_NATURE_SECTION_ID,
    NEW_FRONTIERS_SECTION_ID,
    GREATER_OR_SMALLER_REAL_SECTION_ID,
    MY_NAME_IS_SECTION_ID,
    MY_NICKNAME_IS_SECTION_ID,
    SEQUENCE_GAME_DECIMAL_ORDER_SECTION_ID
)

/** Hub of the Filling Spaces classes, opened from The Language Is Continuous screen. */
@Composable
fun FillingSpacesScreen(
    scrollState: ScrollState = rememberScrollState(),
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateToCongratulation: () -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigateToContinuity: () -> Unit = {},
    onNavigateToCopyingNature: () -> Unit = {},
    onNavigateToNewFrontiers: () -> Unit = {},
    onNavigateToGreaterOrSmallerReal: () -> Unit = {},
    onNavigateToMyNameIs: () -> Unit = {},
    onNavigateToMyNicknameIs: () -> Unit = {},
    onNavigateToSequenceGameDecimalOrder: () -> Unit = {}
) {
    val s = LocalUiStrings.current
    val xs = fillingSpacesScreenStringsForLanguage(LocalAppLanguage.current)
    val context = LocalContext.current
    val preferences = remember { UserPreferences(context) }
    val scope = rememberCoroutineScope()
    var showResetMenu by remember { mutableStateOf(false) }
    var showResetDialog by remember { mutableStateOf(false) }

    val completedSections by preferences.completedFillingSpacesSections.collectAsState(initial = emptySet())
    val continuityDone = CONTINUITY_SECTION_ID in completedSections
    val copyingNatureDone = COPYING_NATURE_SECTION_ID in completedSections
    val newFrontiersDone = NEW_FRONTIERS_SECTION_ID in completedSections
    val greaterOrSmallerRealDone = GREATER_OR_SMALLER_REAL_SECTION_ID in completedSections
    val myNameIsDone = MY_NAME_IS_SECTION_ID in completedSections
    val myNicknameIsDone = MY_NICKNAME_IS_SECTION_ID in completedSections
    val sequenceGameDecimalOrderDone = SEQUENCE_GAME_DECIMAL_ORDER_SECTION_ID in completedSections

    // "Next Level" flag: enabled once every class above is completed.
    val levelController = remember {
        LevelGroupController(FILLING_SPACES_LEVEL_SECTION_IDS, completedSections)
    }
    LaunchedEffect(completedSections) {
        levelController.syncFromPersisted(completedSections)
    }
    val levelUnlocked = levelController.observeAllCompleted()
    val claimedLevels by preferences.claimedLevels.collectAsState(initial = emptySet())
    val levelClaimed = FILLING_SPACES_LEVEL_ID in claimedLevels
    var claiming by remember { mutableStateOf(false) }
    val latestCurrentScore by rememberUpdatedState(currentScore)

    fun claimFillingSpacesLevel() {
        if (claiming || levelClaimed) return
        claiming = true
        scope.launch {
            val committed = withContext(NonCancellable) {
                preferences.claimLevel(FILLING_SPACES_LEVEL_ID, FILLING_SPACES_LEVEL_BONUS, recordCompletion = true)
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
                FillingSpacesCircleButton(
                    label = xs.continuity,
                    containerColor = if (continuityDone) ButtonYellowDark else ButtonYellow,
                    onClick = onNavigateToContinuity
                ) {
                    FillingSpacesFigure(Modifier.size(HUB_CIRCLE_CONTENT_SIZE))
                }

                // Turns dark once the class conclusion is reached.
                FillingSpacesCircleButton(
                    label = xs.copyingNature,
                    containerColor = if (copyingNatureDone) ButtonYellowDark else ButtonYellow,
                    onClick = onNavigateToCopyingNature
                ) {
                    MountainAndPyramidFigure(Modifier.size(HUB_CIRCLE_CONTENT_SIZE))
                }

                // Turns dark once the class conclusion is reached.
                FillingSpacesCircleButton(
                    label = xs.newFrontiers,
                    containerColor = if (newFrontiersDone) ButtonYellowDark else ButtonYellow,
                    onClick = onNavigateToNewFrontiers
                ) {
                    Icon(
                        painterResource(R.drawable.ic_ruler),
                        contentDescription = null,
                        modifier = Modifier.size(HUB_CIRCLE_CONTENT_SIZE),
                        tint = Color.Unspecified
                    )
                }

                // Turns dark once the last level of the game is won.
                FillingSpacesCircleButton(
                    label = xs.greaterOrSmallerReal,
                    containerColor = if (greaterOrSmallerRealDone) ButtonYellowDark else ButtonYellow,
                    onClick = onNavigateToGreaterOrSmallerReal
                ) {
                    HubSymbol {
                        Text(
                            text = xs.greaterOrSmallerRealSymbol,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = OnButtonYellow
                        )
                    }
                }

                // Turns dark once the class conclusion is reached.
                FillingSpacesCircleButton(
                    label = xs.myNameIs,
                    containerColor = if (myNameIsDone) ButtonYellowDark else ButtonYellow,
                    onClick = onNavigateToMyNameIs
                ) {
                    HubSymbol {
                        Text(
                            text = MY_NAME_IS_SYMBOL,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = OnButtonYellow
                        )
                    }
                }

                // Turns dark once the class conclusion is reached.
                FillingSpacesCircleButton(
                    label = xs.myNicknameIs,
                    containerColor = if (myNicknameIsDone) ButtonYellowDark else ButtonYellow,
                    onClick = onNavigateToMyNicknameIs
                ) {
                    HubSymbol {
                        Text(
                            text = MY_NICKNAME_IS_SYMBOL,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = OnButtonYellow
                        )
                    }
                }

                // Turns dark once the last level of the game is won.
                FillingSpacesCircleButton(
                    label = xs.sequenceGameDecimalOrder,
                    containerColor = if (sequenceGameDecimalOrderDone) ButtonYellowDark else ButtonYellow,
                    onClick = onNavigateToSequenceGameDecimalOrder
                ) {
                    HubSymbol {
                        Text(
                            text = xs.sequenceGameDecimalOrderSymbol,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = OnButtonYellow
                        )
                    }
                }

                // Next Level: unlocked once all the classes above are completed.
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    FilledIconButton(
                        onClick = {
                            claimFillingSpacesLevel()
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
private fun FillingSpacesCircleButton(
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
