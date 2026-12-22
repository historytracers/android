// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Width of a read-only `OutlinedTextField` used as a dropdown anchor, so its longest option is
 * shown whole: the text measured in [style] (it follows the language and the font scale) plus the
 * field's start padding and the trailing arrow. Never narrower than [minWidth].
 *
 * When it shares a line with a label, put both in a `FlowRow`, so on a narrow phone the field
 * wraps under the label instead of being squeezed (cutting its text).
 */
@Composable
fun rememberDropdownFieldWidth(options: List<String>, style: TextStyle, minWidth: Dp = 120.dp): Dp {
    val measurer = rememberTextMeasurer()
    val density = LocalDensity.current
    return remember(options, style, density) {
        val textPx = options.maxOfOrNull { measurer.measure(it, style).size.width } ?: 0
        // 16 dp start padding + 12 dp before the icon + 48 dp trailing icon + 4 dp slack.
        val width = with(density) { textPx.toDp() } + 80.dp
        if (width < minWidth) minWidth else width
    }
}
