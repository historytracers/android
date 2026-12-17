// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.components

import androidx.compose.foundation.background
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
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Stable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex

/**
 * Scope of [LessonFrame]: the lesson body and the fixed bottom corners (Sources menu and
 * smile) share it, so the body always knows how much room the bottom row takes.
 */
@Stable
class LessonFrameScope internal constructor(
    private val boxScope: BoxScope,
    /** Height of the area below the top bar; give it to the scrolling body as `heightIn(min = ...)`. */
    val viewportHeight: Dp,
    private val footerHeights: MutableMap<Alignment, Int>,
    private val density: Density
) : BoxScope by boxScope {

    /**
     * Measured height of the bottom row (the tallest of the Sources menu and the smile). The
     * scrolling body ends with [LessonFooterSpacer], which reserves it, so the last button is never
     * covered: the row grows with the font scale, a fixed spacer would not.
     */
    val footerSpace: Dp
        get() {
            val px = footerHeights.values.maxOrNull() ?: 0
            val measured = with(density) { px.toDp() }
            return if (measured < MIN_FOOTER_SPACE) MIN_FOOTER_SPACE else measured
        }

    /**
     * Places one item of the bottom row (Sources menu at [Alignment.BottomStart], smile at
     * [Alignment.BottomEnd]) and records its height for [footerSpace]. It is drawn above the body
     * and the opaque strip, so scrolling text never mixes with it.
     */
    fun Modifier.lessonFooter(alignment: Alignment): Modifier = this
        .align(alignment)
        .zIndex(2f)
        .onSizeChanged { footerHeights[alignment] = it.height }

    private companion object {
        val MIN_FOOTER_SPACE = 16.dp
    }
}

/**
 * Standard frame of every lesson page (sm_game or Kotlin-ported), following the Responsive Layout
 * Rules of AGENTS.md:
 * - the body is one scrolling `Column` (text, figures, answer section, Previous/Next and the
 *   return-to-hub button, in that order), given `heightIn(min = viewportHeight)` and a
 *   `Spacer(Modifier.weight(1f))` above the buttons, so the buttons sit right above the Sources menu;
 * - the Sources menu and the smile stay at the bottom corners ([LessonFrameScope.lessonFooter]),
 *   over a strip with the page background, and the body ends with [LessonFooterSpacer].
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
        val scope = LessonFrameScope(this, maxHeight, footerHeights, density)
        CompositionLocalProvider(LocalLessonFooterSpace provides scope.footerSpace) {
            scope.content()
        }
        if (footerHeights.isNotEmpty()) {
            // Opaque strip behind the bottom row: text and figures scrolling under the Sources
            // icon or the smile are hidden instead of overlapping them.
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .zIndex(1f)
                    .fillMaxWidth()
                    .height(scope.footerSpace)
                    .background(MaterialTheme.colorScheme.background)
            )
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

private val LocalLessonFooterSpace = compositionLocalOf { 48.dp }

/**
 * Last item of a lesson's scrolling body inside [LessonFrame]: as tall as the measured Sources/smile
 * row, so that row never covers the last button at any font scale.
 */
@Composable
fun LessonFooterSpacer() {
    Spacer(Modifier.height(LocalLessonFooterSpace.current))
}
