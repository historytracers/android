// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.historytracers.app.data.UserPreferences
import com.historytracers.app.ui.LocalUiStrings
import kotlinx.coroutines.launch

/** Id persisted in `UserPreferences.seenUiHints` once the back-arrow tip was dismissed. */
internal const val BACK_ARROW_HINT_ID = "back_arrow"

/**
 * Tracks how many [BackArrowIcon]s are on screen, so other one-time tips (the audio
 * button's) wait until the back-arrow tip is dismissed instead of opening on top of it.
 */
internal object BackArrowHintState {
    var mounted by mutableIntStateOf(0)
}

/**
 * The top-bar "return to the previous screen" arrow. Place it inside the screen's back
 * [androidx.compose.material3.IconButton]. The first time the user meets it, a box explains
 * what it does; after "Got it" (or a tap outside) the flag is saved in DataStore, so the
 * box is never shown again on this phone.
 */
@Composable
fun BackArrowIcon(
    contentDescription: String? = LocalUiStrings.current.common.back
) {
    val context = LocalContext.current
    val s = LocalUiStrings.current
    val scope = rememberCoroutineScope()
    val preferences = remember(context) { UserPreferences(context) }
    // null while the saved hints load, so the tip never flashes for returning users.
    val seenHints by preferences.seenUiHints.collectAsState(initial = null)
    var dismissed by remember { mutableStateOf(false) }
    val showHint = !dismissed && seenHints?.let { BACK_ARROW_HINT_ID !in it } == true

    DisposableEffect(Unit) {
        BackArrowHintState.mounted += 1
        onDispose { BackArrowHintState.mounted -= 1 }
    }

    fun dismissHint() {
        dismissed = true
        scope.launch { preferences.markUiHintSeen(BACK_ARROW_HINT_ID) }
    }

    Box {
        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = contentDescription)

        if (showHint) {
            DropdownMenu(
                expanded = true,
                onDismissRequest = { dismissHint() }
            ) {
                Column(
                    modifier = Modifier
                        .widthIn(max = 280.dp)
                        .padding(start = 12.dp, end = 12.dp, top = 8.dp, bottom = 4.dp)
                ) {
                    Text(
                        text = s.common.backHint,
                        style = MaterialTheme.typography.bodySmall
                    )
                    TextButton(
                        onClick = { dismissHint() },
                        modifier = Modifier.align(Alignment.End)
                    ) {
                        Text(
                            text = s.common.gotIt,
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }
        }
    }
}
