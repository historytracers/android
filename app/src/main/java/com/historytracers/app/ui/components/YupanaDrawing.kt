// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.components

import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.Path
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.unit.dp

internal val yupanaSelectors = listOf(
    -1, 4, 3, 2, 4, 1, 1, 1, 1, 1,
    -1, -1, -1, -1, 2, -1, 4, 3, 2, 2,
    -1, -1, -1, -1, -1, -1, -1, -1, -1, 4
)

internal val fingerTips = listOf(
    Offset(-240f, 243f),
    Offset(-170f, 233f),
    Offset(-100f, 228f),
    Offset(-35f, 233f),
    Offset(50f, 258f),
)

internal fun getMarkersForDigit(digit: Int): Set<Int> {
    val cols = mutableSetOf<Int>()
    for (offset in 0..2) {
        val idx = digit + offset * 10
        if (idx >= yupanaSelectors.size) break
        val col = yupanaSelectors[idx]
        if (col > 0) cols.add(col)
    }
    return cols
}

internal fun buildHandPath(): Path {
    return Path().apply {
        moveTo(-268.1f, 338f)
        rLineTo(21.7f, -21.7f)
        rCubicTo(2.3f, -2.3f, 3.5f, -5.3f, 3.5f, -8.5f)
        rLineTo(0f, -55.7f)
        rCubicTo(0f, -5.6f, 2.2f, -10.9f, 6.2f, -14.9f)
        rLineTo(32.4f, -32.4f)
        rCubicTo(2.1f, -2.1f, 5.8f, -1.8f, 7.4f, 0.8f)
        rCubicTo(2.8f, 4.4f, 5f, 11.4f, -1.4f, 18.9f)
        rCubicTo(-5.1f, 5.9f, -10.3f, 10.9f, -13.7f, 14.1f)
        rCubicTo(-2.2f, 2f, -2.2f, 5.4f, -0.1f, 7.5f)
        rCubicTo(2f, 2f, 5.3f, 2f, 7.3f, 0f)
        rLineTo(87.6f, -87.6f)
        rCubicTo(4.6f, -4.6f, 12.2f, -4.6f, 16.8f, 0f)
        rCubicTo(4.6f, 4.6f, 4.6f, 12.2f, 0f, 16.8f)
        rLineTo(-66.2f, 66.2f)
        rCubicTo(-2.4f, 2.4f, -2.4f, 6.4f, 0f, 8.8f)
        rCubicTo(2.4f, 2.4f, 6.4f, 2.4f, 8.8f, 0f)
        rLineTo(74.5f, -75.3f)
        rCubicTo(4.6f, -4.7f, 12.2f, -4.7f, 16.9f, 0f)
        rLineTo(1.8f, 1.8f)
        rCubicTo(4.6f, 4.6f, 4.6f, 12.1f, 0.1f, 16.8f)
        rLineTo(-70.4f, 71.3f)
        rCubicTo(-2.2f, 2.3f, -2.2f, 5.9f, 0f, 8.2f)
        rCubicTo(2.3f, 2.3f, 5.9f, 2.3f, 8.2f, 0f)
        rLineTo(61.2f, -61.2f)
        rCubicTo(4.6f, -4.6f, 12.2f, -4.6f, 16.8f, 0f)
        rLineTo(0.2f, 0.2f)
        rCubicTo(4.6f, 4.6f, 4.6f, 12.2f, 0f, 16.8f)
        rLineTo(-67.1f, 67.1f)
        rCubicTo(-1.7f, 1.7f, -1.7f, 4.6f, 0f, 6.3f)
        rCubicTo(1.7f, 1.7f, 4.6f, 1.7f, 6.3f, 0f)
        rLineTo(50.7f, -50.7f)
        rCubicTo(3.9f, -3.9f, 10.1f, -3.9f, 13.9f, 0f)
        rCubicTo(3.9f, 3.9f, 3.9f, 10.1f, 0f, 13.9f)
        rLineTo(-98.2f, 98.2f)
        close()
    }
}

/** Width the counting hands are designed for; a wider screen centers the same drawing. */
internal val HANDS_MAX_WIDTH = 380.dp

/** Room above the fingertips for the numbers, whose offsets do not grow with the hands. */
internal val HANDS_NUMBERS_ROOM = 36.dp

/** `cy` of [drawOneHand] that leaves [room] above the fingertips (y = 155 of the hand path). */
internal fun handsCenterY(room: Float, scale: Float): Float = room - scale * 0.7f * 155f

/** Height of a hand, from the fingertips to the wrist (y = 338), for a [drawOneHand] scale of 1. */
internal const val HAND_HEIGHT_UNITS = 0.7f * (338f - 155f)

internal fun DrawScope.drawOneHand(
    cx: Float, cy: Float, scale: Float,
    isLeft: Boolean, fillPaint: Paint, handPath: Path
) {
    val mirror = if (isLeft) -1f else 1f
    val m = Matrix()
    m.setTranslate(cx, cy)
    if (isLeft) {
        m.preScale(-scale * 0.7f, scale * 0.7f)
    } else {
        m.preScale(scale * 0.7f, scale * 0.7f)
    }
    val hp = Path()
    hp.addPath(handPath, m)
    drawContext.canvas.nativeCanvas.drawPath(hp, fillPaint)
}

internal fun DrawScope.drawHandNumbers(
    numbers: List<Pair<Int, Int>>,
    cx: Float, cy: Float, handScale: Float,
    isLeft: Boolean,
    textPaint: Paint, strokePaint: Paint,
    extraOffsets: Map<Int, Offset> = emptyMap(),
) {
    val s = handScale * 0.7f
    val textSize = 28f * handScale
    textPaint.textSize = textSize
    strokePaint.textSize = textSize
    val numberOffsets = mapOf(
        1 to Offset(-24f, 0f),
        2 to Offset(-5f, -15f),
        3 to Offset(7f, -28f),
        4 to Offset(14f, -31f),
        5 to Offset(11f, -19f),
        6 to Offset(-10f, -18f),
        7 to Offset(-20f, -30f),
        8 to Offset(-9f, -25f),
        9 to Offset(0f, -15f),
    )
    for ((num, fi) in numbers) {
        val f = fingerTips[fi]
        val off = numberOffsets[num]
        val dx = if (off != null) with(density) { off.x.dp.toPx() } else 0f
        val dy = if (off != null) with(density) { off.y.dp.toPx() } else 0f
        val extra = extraOffsets[num]
        val ex = if (extra != null) with(density) { extra.x.dp.toPx() } else 0f
        val ey = if (extra != null) with(density) { extra.y.dp.toPx() } else 0f
        val x = cx + (if (isLeft) -f.x else f.x) * s + dx + ex
        val y = cy + f.y * s + textSize * 0.35f + dy + ey
        drawContext.canvas.nativeCanvas.drawText(num.toString(), x, y, strokePaint)
        drawContext.canvas.nativeCanvas.drawText(num.toString(), x, y, textPaint)
    }
}

internal fun DrawScope.drawYupanaBackground(size: Size) {
    drawRect(color = Color(0xFFFEF5E0), size = size)
}

internal fun DrawScope.drawYupanaFrame(size: Size) {
    drawRect(
        color = Color(0xFFB48B5A),
        topLeft = Offset(3f / 860f * size.width, 3f / 480f * size.height),
        size = Size(size.width - 6f / 860f * size.width, size.height - 6f / 480f * size.height),
        style = Stroke(width = 2f / 480f * size.height)
    )
}

internal fun DrawScope.drawYupanaRow(
    cellOriginX: Float,
    cellOriginY: Float,
    cellWidth: Float,
    cellHeight: Float,
    canvasSize: Size,
    leftMarkers: Set<Int>,
    rightMarkers: Set<Int> = emptySet(),
    resultMarkers: Set<Int> = emptySet(),
    carryMarker: Boolean = false,
) {
    val cw = canvasSize.width
    val ch = canvasSize.height

    val cornerRadius = CornerRadius(6f / 860f * cw)
    val borderWidth = 1.2f / 480f * ch
    val shadowOffset = 2f / 480f * ch

    for (col in 0..3) {
        val cellLeft = cellOriginX + col * cellWidth
        val cellTop = cellOriginY

        drawRoundRect(
            color = Color(0xFF000000).copy(alpha = 0.1f),
            topLeft = Offset(cellLeft + shadowOffset, cellTop + shadowOffset),
            size = Size(cellWidth, cellHeight),
            cornerRadius = cornerRadius
        )

        drawRoundRect(
            color = Color(0xFFFEF8E8),
            topLeft = Offset(cellLeft, cellTop),
            size = Size(cellWidth, cellHeight),
            cornerRadius = cornerRadius
        )

        drawRoundRect(
            color = Color(0xFFB48B5A),
            topLeft = Offset(cellLeft, cellTop),
            size = Size(cellWidth, cellHeight),
            cornerRadius = cornerRadius,
            style = Stroke(width = borderWidth)
        )
    }

    val dotRadius = minOf(cellWidth * 0.18f, cellHeight * 0.18f, 9f / 860f * cw)
    val markerRadius = dotRadius * 0.9f
    val markerGap = cellHeight * 0.12f
    val extraPx = with(density) { 3.dp.toPx() }

    val dotPositionsByCol = listOf(
        listOf(
            Offset(-dotRadius * 1.5f, -dotRadius * 2f),
            Offset(-dotRadius * 1.5f, 0f),
            Offset(-dotRadius * 1.5f, dotRadius * 2f),
            Offset(dotRadius * 1.5f, -dotRadius * 0.8f - extraPx / 2f),
            Offset(dotRadius * 1.5f, dotRadius * 0.8f + extraPx / 2f),
        ),
        listOf(
            Offset(-dotRadius * 1.5f, -dotRadius * 1.8f),
            Offset(-dotRadius * 1.5f, dotRadius * 1.8f),
            Offset(dotRadius * 1.5f, 0f),
        ),
        listOf(
            Offset(0f, -dotRadius * 1.2f),
            Offset(0f, dotRadius * 1.2f),
        ),
        listOf(
            Offset(0f, 0f),
        ),
    )

    for (col in 0..3) {
        val cx = cellOriginX + col * cellWidth + cellWidth / 2f
        val cy = cellOriginY + cellHeight / 2f
        val colNum = col + 1
        val dotPositions = dotPositionsByCol[col]

        val hasLeftMarker = colNum in leftMarkers
        val hasRightMarker = colNum in rightMarkers
        val hasResultMarker = colNum in resultMarkers

        val topEdge = cellOriginY + cellHeight * 0.08f
        val bottomEdge = cellOriginY + cellHeight * 0.92f

        val topMarkerY = topEdge + markerGap
        val bottomMarkerY = bottomEdge - markerGap

        val leftActive = hasLeftMarker
        val rightActive = hasRightMarker
        val resultActive = hasResultMarker

        if (leftActive) {
            val my = topMarkerY - extraPx
            drawCircle(
                color = Color(0xFFC0392B),
                radius = markerRadius,
                center = Offset(cx, my)
            )
            drawCircle(
                color = Color(0xFF000000).copy(alpha = 0.2f),
                radius = markerRadius,
                center = Offset(cx, my),
                style = Stroke(width = 0.8f / 480f * ch)
            )
        }

        if (rightActive) {
            val my = bottomMarkerY + extraPx
            drawCircle(
                color = Color(0xFF2980B9),
                radius = markerRadius,
                center = Offset(cx, my)
            )
            drawCircle(
                color = Color(0xFF000000).copy(alpha = 0.2f),
                radius = markerRadius,
                center = Offset(cx, my),
                style = Stroke(width = 0.8f / 480f * ch)
            )
        }

        if (resultActive) {
            val my = topMarkerY - extraPx
            drawCircle(
                color = Color(0xFF27AE60),
                radius = markerRadius,
                center = Offset(cx, my)
            )
            drawCircle(
                color = Color(0xFFA8E6C1).copy(alpha = 0.4f),
                radius = markerRadius * 0.7f,
                center = Offset(cx, my)
            )
            drawCircle(
                color = Color(0xFF000000).copy(alpha = 0.2f),
                radius = markerRadius,
                center = Offset(cx, my),
                style = Stroke(width = 0.8f / 480f * ch)
            )
        }

        if (carryMarker && colNum == 4) {
            val carryY = bottomMarkerY + extraPx
            val carryX = if (rightActive) cx + markerRadius + with(density) { 5.dp.toPx() } + markerRadius * 1.1f else cx
            drawCircle(
                color = Color(0xFF808080),
                radius = markerRadius * 1.1f,
                center = Offset(carryX, carryY)
            )
            drawCircle(
                color = Color(0xFF000000).copy(alpha = 0.2f),
                radius = markerRadius * 1.1f,
                center = Offset(carryX, carryY),
                style = Stroke(width = 0.8f / 480f * ch)
            )
        }

        val dotColor = when (col) {
            0 -> Color(0xFF6B3A1A)
            1 -> Color(0xFF5B2E12)
            2 -> Color(0xFF4A2210)
            3 -> Color(0xFF3A1808)
            else -> Color.Gray
        }

        for (pos in dotPositions) {
            val dotCenter = Offset(cx + pos.x, cy + pos.y)
            drawCircle(
                color = dotColor,
                radius = dotRadius * 0.8f,
                center = dotCenter
            )
            drawCircle(
                color = Color(0xFF000000).copy(alpha = 0.15f),
                radius = dotRadius * 0.8f,
                center = dotCenter,
                style = Stroke(width = 0.6f / 440f * ch)
            )
        }
    }
}
