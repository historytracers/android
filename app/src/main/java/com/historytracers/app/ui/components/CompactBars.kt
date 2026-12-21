// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.layout.size
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/** True while the window is wider than tall (phone in landscape, wide split screen). */
@Composable
fun isLandscapeWindow(): Boolean {
    val configuration = LocalConfiguration.current
    return configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
}

/** Main app bar height in landscape, where vertical space is scarce. */
val CompactAppBarHeight: Dp = 40.dp

/**
 * Size of the icon buttons in a screen's top bar (back arrow, audio). In landscape they
 * shrink from the default 48 dp to 36 dp so the title bar takes less of the short height.
 */
@Composable
fun topBarIconButtonSize(): Dp = if (isLandscapeWindow()) 36.dp else 48.dp

/** The back button of a screen's top bar: [BackArrowIcon] in a landscape-aware [IconButton]. */
@Composable
fun ScreenBackButton(onClick: () -> Unit) {
    IconButton(onClick = onClick, modifier = Modifier.size(topBarIconButtonSize())) {
        BackArrowIcon()
    }
}
