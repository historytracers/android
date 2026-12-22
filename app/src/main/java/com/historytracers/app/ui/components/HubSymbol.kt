// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density

/**
 * Wraps the text symbol of a circular hub button (e.g. "6 \u00D7 N + N = 7 \u00D7 N"). The circle always
 * measures 96 dp, so its symbol must not grow with the system font size either, just as the icons
 * of the other buttons do not: otherwise the circle clips it. The label below the button still
 * grows normally.
 */
@Composable
fun HubSymbol(content: @Composable () -> Unit) {
    val density = LocalDensity.current
    CompositionLocalProvider(
        LocalDensity provides Density(density.density, density.fontScale.coerceAtMost(1f)),
        content = content
    )
}
