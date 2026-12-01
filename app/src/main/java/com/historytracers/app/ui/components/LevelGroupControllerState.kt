// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.historytracers.app.data.LevelGroupController

/**
 * Compose-observed variant of [LevelGroupController.allCompleted]: reading the plain
 * property does not recompose when the persisted sections are synced in afterwards.
 */
@Composable
fun LevelGroupController.observeAllCompleted(): Boolean {
    val current by completed.collectAsState()
    return allCompletedIn(current)
}
