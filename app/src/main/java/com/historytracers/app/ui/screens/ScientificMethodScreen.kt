// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import com.historytracers.app.ui.components.topBarIconButtonSize
import com.historytracers.app.ui.components.ScreenBackButton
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.historytracers.app.ui.components.HubPreviousButton
import com.historytracers.app.R
import com.historytracers.app.data.LevelGroupController
import com.historytracers.app.data.UserPreferences
import com.historytracers.app.ui.components.observeAllCompleted
import com.historytracers.app.ui.theme.FlagBlueDark
import com.historytracers.app.ui.theme.FlagBlueLight
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.LocalUiStrings
import com.historytracers.app.ui.components.AutoSizeTitleText
import com.historytracers.app.ui.features.scientificMethodScreenStringsForLanguage
import com.historytracers.app.ui.theme.ButtonYellow
import com.historytracers.app.ui.theme.ButtonYellowDark
import com.historytracers.app.ui.theme.OnButtonYellow
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/** Circle size shared with the other hubs (e.g. Who Am I?). */
private val HUB_CIRCLE_SIZE = 96.dp

/** Size of the drawing or symbol inside each circle, as in Who Am I?. */
private val HUB_CIRCLE_CONTENT_SIZE = 52.dp

/** Level claimed by the Scientific Method "Next Level" flag. */
private const val SCIENTIFIC_METHOD_LEVEL_ID = "scientific_method"

/** Bonus awarded once when the Scientific Method level is claimed, as in the other hubs. */
private const val SCIENTIFIC_METHOD_LEVEL_BONUS = 10

/**
 * Every class of the hub that records completion. The "Next Level" flag waits for all of
 * them, and the Scientific Method button of the Physics hub turns dark once they are done.
 */
val SCIENTIFIC_METHOD_LEVEL_SECTION_IDS = listOf(
    WHICH_METHOD_SECTION_ID,
    IBN_AL_HAYTHAM_SECTION_ID,
    THE_METHOD_SECTION_ID,
    PRACTICING_METHOD_SECTION_ID,
    NOTHING_IS_FOREVER_SECTION_ID
)

/** Hub of the Scientific Method classes, opened from the Physics screen. */
@Composable
fun ScientificMethodScreen(
    scrollState: ScrollState = rememberScrollState(),
    currentScore: Int = 0,
    onScoreChanged: (Int) -> Unit = {},
    onNavigateToCongratulation: () -> Unit = {},
    onNavigateBack: () -> Unit = {},
    onNavigateToWhichMethod: () -> Unit = {},
    onNavigateToIbnAlHaytham: () -> Unit = {},
    onNavigateToTheMethod: () -> Unit = {},
    onNavigateToPracticingMethod: () -> Unit = {},
    onNavigateToNothingIsForever: () -> Unit = {}
) {
    val s = LocalUiStrings.current
    val xs = scientificMethodScreenStringsForLanguage(LocalAppLanguage.current)
    val context = LocalContext.current
    val preferences = remember { UserPreferences(context) }
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    var showResetMenu by remember { mutableStateOf(false) }
    var showResetDialog by remember { mutableStateOf(false) }
    val completedSections by preferences.completedScientificMethodSections.collectAsState(initial = emptySet())
    val whichMethodDone = WHICH_METHOD_SECTION_ID in completedSections
    val ibnAlHaythamDone = IBN_AL_HAYTHAM_SECTION_ID in completedSections
    val theMethodDone = THE_METHOD_SECTION_ID in completedSections
    val practicingMethodDone = PRACTICING_METHOD_SECTION_ID in completedSections
    val nothingIsForeverDone = NOTHING_IS_FOREVER_SECTION_ID in completedSections

    // "Next Level" flag: enabled once every class above is completed.
    val levelController = remember {
        LevelGroupController(SCIENTIFIC_METHOD_LEVEL_SECTION_IDS, completedSections)
    }
    LaunchedEffect(completedSections) {
        levelController.syncFromPersisted(completedSections)
    }
    val levelUnlocked = levelController.observeAllCompleted()
    val claimedLevels by preferences.claimedLevels.collectAsState(initial = emptySet())
    val levelClaimed = SCIENTIFIC_METHOD_LEVEL_ID in claimedLevels
    var claiming by remember { mutableStateOf(false) }
    val latestCurrentScore by rememberUpdatedState(currentScore)

    fun claimScientificMethodLevel() {
        if (claiming || levelClaimed) return
        claiming = true
        scope.launch {
            val committed = withContext(NonCancellable) {
                preferences.claimLevel(SCIENTIFIC_METHOD_LEVEL_ID, SCIENTIFIC_METHOD_LEVEL_BONUS, recordCompletion = true)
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
            // Same circle size as the other hubs (e.g. Who Am I?): 96 dp circles with 52 dp
            // content, stacked vertically; the page scrolls only on very short windows.
            val circleSize = HUB_CIRCLE_SIZE
            val itemGap = 24.dp

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(scrollState)
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(itemGap),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                ScientificMethodCircleButton(
                    label = xs.whichMethod,
                    circleSize = circleSize,
                    containerColor = if (whichMethodDone) ButtonYellowDark else ButtonYellow,
                    onClick = onNavigateToWhichMethod
                ) {
                    Text(
                        text = "?",
                        color = OnButtonYellow,
                        fontWeight = FontWeight.Bold,
                        fontSize = with(LocalDensity.current) { HUB_CIRCLE_CONTENT_SIZE.toSp() }
                    )
                }

                // Turns dark once the class conclusion is reached.
                ScientificMethodCircleButton(
                    label = xs.viewOfIbnAlHaytham,
                    circleSize = circleSize,
                    containerColor = if (ibnAlHaythamDone) ButtonYellowDark else ButtonYellow,
                    onClick = onNavigateToIbnAlHaytham
                ) {
                    Image(
                        painter = painterResource(R.drawable.ic_eye),
                        contentDescription = null,
                        modifier = Modifier.size(HUB_CIRCLE_CONTENT_SIZE)
                    )
                }

                // Turns dark once the class conclusion is reached.
                ScientificMethodCircleButton(
                    label = xs.theMethod,
                    circleSize = circleSize,
                    containerColor = if (theMethodDone) ButtonYellowDark else ButtonYellow,
                    onClick = onNavigateToTheMethod
                ) {
                    Image(
                        painter = painterResource(R.drawable.ic_the_method),
                        contentDescription = null,
                        modifier = Modifier.size(HUB_CIRCLE_CONTENT_SIZE)
                    )
                }

                // Turns dark once the class conclusion is reached.
                ScientificMethodCircleButton(
                    label = xs.practicingMethod,
                    circleSize = circleSize,
                    containerColor = if (practicingMethodDone) ButtonYellowDark else ButtonYellow,
                    onClick = onNavigateToPracticingMethod
                ) {
                    Image(
                        painter = painterResource(R.drawable.ic_practicing_method),
                        contentDescription = null,
                        modifier = Modifier.size(HUB_CIRCLE_CONTENT_SIZE)
                    )
                }

                // Turns dark once the class conclusion is reached.
                ScientificMethodCircleButton(
                    label = xs.nothingIsForever,
                    circleSize = circleSize,
                    containerColor = if (nothingIsForeverDone) ButtonYellowDark else ButtonYellow,
                    onClick = onNavigateToNothingIsForever
                ) {
                    Image(
                        painter = painterResource(R.drawable.ic_nothing_is_forever),
                        contentDescription = null,
                        modifier = Modifier.size(HUB_CIRCLE_CONTENT_SIZE)
                    )
                }

                // Next Level: unlocked once all the classes above are completed.
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    FilledIconButton(
                        onClick = {
                            claimScientificMethodLevel()
                            onNavigateToCongratulation()
                        },
                        enabled = levelUnlocked,
                        modifier = Modifier.size(circleSize),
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

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(16.dp)
        )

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
private fun ScientificMethodCircleButton(
    label: String,
    circleSize: Dp,
    containerColor: Color,
    onClick: () -> Unit,
    content: @Composable () -> Unit
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(circleSize)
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
