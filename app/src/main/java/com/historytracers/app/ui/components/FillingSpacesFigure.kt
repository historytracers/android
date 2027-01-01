// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import com.historytracers.app.ui.theme.OnButtonYellow

private val RectangleFill = Color(0xFF90CAF9)
private val RectangleBorder = Color(0xFF1565C0)

private const val BAR_COUNT = 4

/**
 * One continuous rectangle divided by [BAR_COUNT] vertical bars. The bars go from its top border to
 * its bottom border without leaving it, and every space has the same width.
 */
@Composable
fun FillingSpacesFigure(modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val stroke = size.width * 0.05f
        val height = size.width * 0.55f
        val topLeft = Offset(stroke / 2f, (size.height - height) / 2f)
        val rectangle = Size(size.width - stroke, height)
        drawRect(RectangleFill, topLeft, rectangle)

        val space = rectangle.width / (BAR_COUNT + 1)
        for (bar in 1..BAR_COUNT) {
            val x = topLeft.x + bar * space
            drawLine(
                color = OnButtonYellow,
                start = Offset(x, topLeft.y),
                end = Offset(x, topLeft.y + rectangle.height),
                strokeWidth = stroke
            )
        }
        // Drawn last, so the ends of the bars stay under the border.
        drawRect(RectangleBorder, topLeft, rectangle, style = Stroke(stroke))
    }
}
