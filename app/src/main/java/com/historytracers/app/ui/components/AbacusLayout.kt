// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.components

import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Sizes the abacus of an abacus game from the height the rest of the page leaves free, so the
 * exercise, the mode selector, the step instruction and the buttons are visible without scrolling
 * on any phone (Responsive Layout Rules, interactive screens).
 *
 * The page's scrolling `Column` gets [abacusContent] and the abacus `Canvas` gets [abacusCanvas].
 * The abacus shrinks (keeping its proportions) until everything fits, down to [minAbacusHeight];
 * below that (landscape, split screen, very large fonts) the page simply scrolls.
 */
@Stable
class AbacusFit internal constructor(
    private val viewportHeight: Dp,
    private val density: Density,
    private val minAbacusHeight: Dp
) {
    internal var contentPx by mutableIntStateOf(0)
    internal var abacusPx by mutableIntStateOf(0)

    /** Tallest the abacus may be: the viewport minus everything else on the page. */
    val maxAbacusHeight: Dp
        get() {
            if (contentPx == 0) return minAbacusHeight
            val others = with(density) { (contentPx - abacusPx).coerceAtLeast(0).toDp() }
            val free = viewportHeight - others
            return if (free < minAbacusHeight) minAbacusHeight else free
        }
}

@Composable
fun rememberAbacusFit(viewportHeight: Dp, minAbacusHeight: Dp = 96.dp): AbacusFit {
    val density = LocalDensity.current
    return remember(viewportHeight, density, minAbacusHeight) {
        AbacusFit(viewportHeight, density, minAbacusHeight)
    }
}

/** On the page's scrolling `Column` (after `verticalScroll`): records the content height. */
fun Modifier.abacusContent(fit: AbacusFit): Modifier = this
    // Measures the natural content height (a fillMaxSize page would otherwise always report at
    // least the viewport height, and the abacus could never grow).
    .wrapContentHeight(Alignment.Top)
    .onSizeChanged { fit.contentPx = it.height }

/** On the abacus `Canvas`, in place of `aspectRatio(ratio)`. */
fun Modifier.abacusCanvas(fit: AbacusFit, ratio: Float): Modifier = this
    .heightIn(max = fit.maxAbacusHeight)
    // Lets a height-limited abacus get narrower (centered) instead of losing its proportions.
    .wrapContentWidth()
    .aspectRatio(ratio)
    .onSizeChanged { fit.abacusPx = it.height }

/**
 * Tallest a bead board inside a scrolling lesson page may be: a share of the screen height, so in
 * landscape the whole board (and the text right above it) fits on screen instead of a full-width
 * board taller than the window. In portrait it is larger than a full-width board, so it changes
 * nothing there. Apply it with `heightIn(max = ...)` before the board's `aspectRatio`.
 */
@Composable
fun boardMaxHeight(): Dp {
    val h = (LocalConfiguration.current.screenHeightDp * 0.4f).dp
    return if (h < 120.dp) 120.dp else h
}
