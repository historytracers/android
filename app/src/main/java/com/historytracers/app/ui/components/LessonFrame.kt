// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.coerceAtLeast
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex

/**
 * Measured height of the bottom row (the tallest of the Sources menu and the smile), never below
 * [MIN_FOOTER_SPACE]. The row grows with the font scale, so it is measured instead of fixed.
 */
private fun footerSpaceOf(footerHeights: Map<Alignment, Int>, density: Density): Dp {
    val px = footerHeights.values.maxOrNull() ?: 0
    val measured = with(density) { px.toDp() }
    return if (measured < MIN_FOOTER_SPACE) MIN_FOOTER_SPACE else measured
}

private val MIN_FOOTER_SPACE = 16.dp

/**
 * Scope of [LessonFrame]. The lesson body is laid out in the area **above** the bottom row
 * (Sources menu and smile): that row has its own strip below the body, so text, figures and
 * buttons never go under it, whether the page is scrolled or not.
 */
@Stable
class LessonFrameScope internal constructor(
    private val boxScope: BoxScope,
    /**
     * Height of the body area (below the top bar and above the Sources/smile row); give it to the
     * scrolling body as `heightIn(min = ...)`.
     */
    val viewportHeight: Dp,
    private val footerHeights: MutableMap<Alignment, Int>,
    private val density: Density
) : BoxScope by boxScope {

    /** Height of the strip reserved below the body for the Sources menu and the smile. */
    val footerSpace: Dp
        get() = footerSpaceOf(footerHeights, density)

    /**
     * Places one item of the bottom row (Sources menu at [Alignment.BottomStart], smile at
     * [Alignment.BottomEnd]) in the strip reserved below the body, and records its height so
     * the strip always fits it.
     */
    fun Modifier.lessonFooter(alignment: Alignment): Modifier = this
        .align(alignment)
        .offset { IntOffset(0, footerSpace.roundToPx()) }
        .zIndex(2f)
        .onSizeChanged { footerHeights[alignment] = it.height }
}

/**
 * Standard frame of every lesson page (sm_game or Kotlin-ported), following the Responsive Layout
 * Rules of AGENTS.md:
 * - the body is one scrolling `Column` (text, figures, answer section, Previous/Next and the
 *   return-to-hub button, in that order), given `heightIn(min = viewportHeight)` and a
 *   `Spacer(Modifier.weight(1f))` above the buttons, so the buttons sit right above the Sources menu;
 * - the Sources menu and the smile stay at the bottom corners ([LessonFrameScope.lessonFooter]) in
 *   a strip of their own: the body area ends above it, so the row never covers any content, not
 *   even while the page is scrolled.
 *
 * It replaces the plain `Box(Modifier.fillMaxSize())` that holds the body and the corners.
 */
@Composable
fun LessonFrame(
    modifier: Modifier = Modifier,
    content: @Composable LessonFrameScope.() -> Unit
) {
    val footerHeights = remember { mutableStateMapOf<Alignment, Int>() }
    val density = LocalDensity.current
    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val footerSpace = footerSpaceOf(footerHeights, density)
        val bodyHeight = (maxHeight - footerSpace).coerceAtLeast(0.dp)
        // The body area stops where the Sources/smile strip begins. The footer items are
        // emitted inside it (so screens keep one content lambda) and moved down into the strip
        // by lessonFooter(); nothing clips here, so they stay visible and tappable.
        Box(
            modifier = Modifier
                .align(Alignment.TopStart)
                .fillMaxWidth()
                .height(bodyHeight)
        ) {
            val scope = LessonFrameScope(this, bodyHeight, footerHeights, density)
            scope.content()
        }
    }
}

/**
 * Row of lesson navigation buttons (Previous/Next). It wraps the buttons onto a second line on
 * narrow phones or at large font scales instead of pushing them off the screen.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LessonNavRow(
    modifier: Modifier = Modifier,
    spacing: Dp = 16.dp,
    content: @Composable () -> Unit
) {
    FlowRow(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(spacing, Alignment.CenterHorizontally),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        content()
    }
}

/**
 * Last item of a lesson's scrolling body inside [LessonFrame]. The Sources/smile row now has its
 * own strip below the body, so no room has to be reserved for it any more: this only keeps a small
 * gap between the last button and the bottom edge of the body.
 */
@Composable
fun LessonFooterSpacer() {
    Spacer(Modifier.height(8.dp))
}
