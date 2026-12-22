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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.runtime.withFrameNanos
import com.historytracers.app.ui.LocalAppLanguage
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInWindow
import androidx.compose.foundation.layout.padding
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

/** Images never shrink below this to make a lesson page fit; past it the page scrolls. */
private val LESSON_IMAGE_MIN_HEIGHT = 140.dp

/**
 * Shared height limit for the images of one lesson page. A lesson page whose text and image
 * are a little taller than the screen would otherwise show Previous/Next cut at the edge of the
 * body, right above the Sources menu, as if the Sources strip covered them. The images are the
 * flexible part: they shrink until the page fits (or reach [LESSON_IMAGE_MIN_HEIGHT]).
 */
@Stable
class LessonImageFit internal constructor() {
    /** Height limit in px for each image, or null while the page fits at the natural size. */
    internal var capPx by mutableStateOf<Int?>(null)

    /** Current height (px) of every image on the page, keyed by image. */
    internal val heights = mutableStateMapOf<Any, Int>()

    /** Measured button rows of the page (Yes/No, Previous/Next), keyed by row; see [keepButtonsWhole]. */
    internal val rows = mutableStateMapOf<Any, LessonButtonRow>()

    /** Extra space (px) requested above each row to move it fully below the edge. */
    internal val pushes = mutableStateMapOf<Any, Int>()

    /**
     * The push the last layout actually used. The page height ([ScrollState.maxValue]) comes from
     * that layout, so the overflow must subtract this value, not [pushes]: a push that was just
     * requested is not laid out yet, and subtracting it made the page look like it fit, which
     * removed the push, which made it overflow again, in an endless loop that froze the app.
     */
    internal val laidOutPushPx: Int
        get() = rows.values.sumOf { it.laidOutPushPx }

    /**
     * How far (px) the page is taller than the body area, without the pushes. 0 when the page does
     * not scroll with the frame's state: an unused [ScrollState] reports [Int.MAX_VALUE].
     */
    internal val overflowPx: Int
        get() = scrollState?.maxValue?.takeIf { it != Int.MAX_VALUE }?.minus(laidOutPushPx) ?: 0

    /** Window y (px) of the top of the body area. */
    internal var bodyTopPx by mutableStateOf(0f)

    /** Height (px) of the body area. */
    internal var bodyHeightPx by mutableStateOf(0)

    internal var scrollState: ScrollState? = null
}

/** Window top (px, at scroll 0), height without its push, and laid-out push of a button row. */
internal data class LessonButtonRow(val topPx: Int, val heightPx: Int, val laidOutPushPx: Int)

/** Provided by [LessonFrame]; null outside a lesson page. */
val LocalLessonImageFit = compositionLocalOf<LessonImageFit?> { null }

/**
 * For an image of a lesson page: limits it to [maxHeight] and to the page's shared limit, and
 * reports its height to [LessonFrame].
 */
@Composable
fun Modifier.lessonImage(maxHeight: Dp): Modifier {
    val fit = LocalLessonImageFit.current ?: return this.heightIn(max = maxHeight)
    val key = remember { Any() }
    DisposableEffect(fit, key) { onDispose { fit.heights.remove(key) } }
    val capPx = fit.capPx
    val limit = if (capPx == null) maxHeight else {
        val cap = with(LocalDensity.current) { capPx.toDp() }
        if (cap < maxHeight) cap else maxHeight
    }
    return this
        .onSizeChanged { fit.heights[key] = it.height }
        .heightIn(max = limit)
}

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
    private val density: Density,
    /**
     * Scroll state of the page body: pass it to the body's `verticalScroll(...)`. The frame reads
     * how far the page overflows and shrinks its images ([ResponsiveImage], images of
     * `TextRenderer`) until Previous/Next fit above the Sources menu (see [LessonImageFit]).
     */
    val lessonScrollState: ScrollState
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
    val scrollState = rememberScrollState()
    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val footerSpace = footerSpaceOf(footerHeights, density)
        val bodyHeight = (maxHeight - footerSpace).coerceAtLeast(0.dp)
        val language = LocalAppLanguage.current
        // One instance for the whole life of the page: its values come from layout callbacks,
        // which do not run again when only the instance changes. Recreating it for each new body
        // height (the footer is measured after the first frame) lost the position of Previous/Next,
        // so they stayed cut at the edge of the body.
        val imageFit = remember { LessonImageFit() }
        imageFit.scrollState = scrollState
        LaunchedEffect(bodyHeight, language) {
            val minPx = with(density) { LESSON_IMAGE_MIN_HEIGHT.roundToPx() }
            // A new size or language starts again from the images' natural size: wait until they
            // are laid out with it before comparing them with the page.
            imageFit.capPx = null
            if (imageFit.heights.isNotEmpty()) repeat(2) { withFrameNanos { } }
            snapshotFlow { imageFit.overflowPx to imageFit.heights.values.toList() }
                .collect { (overflow, heights) ->
                    if (overflow <= 0 || heights.isEmpty()) return@collect
                    // Take the overflow from the images, shared equally, never below the minimum:
                    // past that the page scrolls as before.
                    val target = (heights.max() - (overflow + heights.size - 1) / heights.size)
                        .coerceAtLeast(minPx)
                    val current = imageFit.capPx
                    if (current == null || target < current) imageFit.capPx = target
                }
        }
        LaunchedEffect(imageFit) {
            val gapPx = with(density) { 16.dp.roundToPx() }
            val minImagePx = with(density) { LESSON_IMAGE_MIN_HEIGHT.roundToPx() }
            snapshotFlow {
                val rows = imageFit.rows.toMap()
                val viewport = imageFit.bodyHeightPx
                val overflow = imageFit.overflowPx
                // The images go first: no push while they can still shrink.
                val imagesCanShrink = imageFit.heights.values.any { it > minImagePx + 1 }
                if (viewport <= 0 || overflow <= 0 || imagesCanShrink) emptyMap()
                else rows.mapNotNull { (key, row) ->
                    val pushAbove = rows.values.filter { it.topPx < row.topPx }.sumOf { it.laidOutPushPx }
                    val top = row.topPx - pushAbove - imageFit.bodyTopPx.toInt()
                    if (top < viewport && top + row.heightPx > viewport) key to viewport - top + gapPx
                    else null
                }.toMap()
            }.collect { pushes ->
                (imageFit.pushes.keys - pushes.keys).forEach { imageFit.pushes.remove(it) }
                pushes.forEach { (key, push) -> if (imageFit.pushes[key] != push) imageFit.pushes[key] = push }
            }
        }
        // The body area stops where the Sources/smile strip begins. The footer items are
        // emitted inside it (so screens keep one content lambda) and moved down into the strip
        // by lessonFooter(); nothing clips here, so they stay visible and tappable.
        Box(
            modifier = Modifier
                .align(Alignment.TopStart)
                .fillMaxWidth()
                .height(bodyHeight)
                .onGloballyPositioned {
                    imageFit.bodyTopPx = it.positionInWindow().y
                    imageFit.bodyHeightPx = it.size.height
                }
        ) {
            val scope = LessonFrameScope(this, bodyHeight, footerHeights, density, scrollState)
            CompositionLocalProvider(LocalLessonImageFit provides imageFit) {
                scope.content()
            }
        }
    }
}

/**
 * For a row of buttons in a lesson's scrolling body (Yes/No, Previous/Next). A page that is still
 * too tall once its images reached their minimum (long text, tables or figures drawn by a WebView)
 * scrolls. If the edge of the body would then fall across the buttons, they would look cut by the
 * Sources strip: this moves them fully below the edge instead, so they appear whole once the user
 * scrolls. It does nothing outside [LessonFrame].
 */
@Composable
fun Modifier.keepButtonsWhole(): Modifier {
    val fit = LocalLessonImageFit.current ?: return this
    val key = remember { Any() }
    DisposableEffect(fit, key) {
        onDispose {
            fit.rows.remove(key)
            fit.pushes.remove(key)
        }
    }
    // The push this composition lays out; the callback reports it, so the frame compares the
    // page height with the push that produced it (see LessonImageFit.laidOutPushPx).
    val appliedPushPx = fit.pushes[key] ?: 0
    val pushDp = with(LocalDensity.current) { appliedPushPx.toDp() }
    return this
        .onGloballyPositioned { coords ->
            val scroll = fit.scrollState ?: return@onGloballyPositioned
            // Window top of the row at scroll 0; the push is padding inside it.
            val row = LessonButtonRow(
                topPx = (coords.positionInWindow().y + scroll.value).toInt(),
                heightPx = coords.size.height - appliedPushPx,
                laidOutPushPx = appliedPushPx
            )
            if (fit.rows[key] != row) fit.rows[key] = row
        }
        .padding(top = pushDp)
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
        modifier = modifier.keepButtonsWhole().fillMaxWidth(),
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
