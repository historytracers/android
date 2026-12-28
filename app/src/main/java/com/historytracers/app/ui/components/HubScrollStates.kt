// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.components

import androidx.compose.foundation.ScrollState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshotFlow
import com.historytracers.app.data.HubScroll
import com.historytracers.app.data.UserPreferences
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.first

/** Pause in the scrolling after which the position is saved. */
private const val HUB_SCROLL_SAVE_DELAY_MS = 300L

/**
 * One [ScrollState] per [HubScroll], restored from [preferences] and saved again when it changes.
 * It must be called above the NavHost: a state kept inside the hub screen is lost when the app
 * restarts on a class, and the hub then opens on its first button.
 */
@Composable
fun rememberHubScrollStates(preferences: UserPreferences): Map<HubScroll, ScrollState> {
    val states = remember { HubScroll.entries.associateWith { ScrollState(0) } }
    states.forEach { (hub, state) ->
        LaunchedEffect(hub) {
            // Restored before collecting: the initial 0 would overwrite the saved position.
            val saved = preferences.hubScroll(hub).first()
            if (saved > 0) state.scrollTo(saved)
            snapshotFlow { state.value }.collectLatest { offset ->
                delay(HUB_SCROLL_SAVE_DELAY_MS)
                preferences.setHubScroll(hub, offset)
            }
        }
    }
    return states
}
