// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope

private val MountainColor = Color(0xFF6D7F8B)
private val MountainShade = Color(0xFF4F5E68)
private val SnowColor = Color(0xFFD3E3EE)
private val StoneColor = Color(0xFFD9A648)
private val StoneShade = Color(0xFFB07F2C)
private val GroundColor = Color(0xFF558B2F)

private const val PYRAMID_STEPS = 4

/** A snowy mountain (nature) and, beside it, a stepped pyramid that copies its shape. */
@Composable
fun MountainAndPyramidFigure(modifier: Modifier = Modifier) {
    Canvas(modifier) {
        drawMountain()
        drawSteppedPyramid()
        drawLine(
            color = GroundColor,
            start = Offset(size.width * 0.02f, size.height * 0.84f),
            end = Offset(size.width * 0.98f, size.height * 0.84f),
            strokeWidth = size.height * 0.05f,
            cap = StrokeCap.Round
        )
    }
}

/** Closed shape through [points], given in fractions of the canvas. */
private fun DrawScope.shape(color: Color, vararg points: Pair<Float, Float>) {
    val path = Path().apply {
        points.forEachIndexed { index, (x, y) ->
            if (index == 0) moveTo(x * size.width, y * size.height)
            else lineTo(x * size.width, y * size.height)
        }
        close()
    }
    drawPath(path, color)
}

private fun DrawScope.drawMountain() {
    shape(MountainColor, 0.0f to 0.83f, 0.16f to 0.5f, 0.22f to 0.53f, 0.36f to 0.14f, 0.49f to 0.46f, 0.54f to 0.44f, 0.72f to 0.83f)
    shape(MountainShade, 0.36f to 0.14f, 0.49f to 0.46f, 0.54f to 0.44f, 0.72f to 0.83f, 0.44f to 0.83f, 0.38f to 0.5f)
    shape(SnowColor, 0.36f to 0.14f, 0.443f to 0.345f, 0.40f to 0.31f, 0.36f to 0.38f, 0.32f to 0.31f, 0.285f to 0.35f)
}

private fun DrawScope.drawSteppedPyramid() {
    val center = 0.72f
    val base = 0.83f
    val stepHeight = 0.1f
    for (step in 0 until PYRAMID_STEPS) {
        val halfWidth = 0.27f - step * 0.06f
        val top = base - (step + 1) * stepHeight
        drawRect(
            color = StoneColor,
            topLeft = Offset((center - halfWidth) * size.width, top * size.height),
            size = Size(2 * halfWidth * size.width, stepHeight * size.height)
        )
        // Shaded edge under each step, so the steps stay visible at this small size.
        drawRect(
            color = StoneShade,
            topLeft = Offset((center - halfWidth) * size.width, top * size.height),
            size = Size(2 * halfWidth * size.width, stepHeight * 0.25f * size.height)
        )
    }
    // Stairs in the middle of the pyramid.
    shape(
        StoneShade,
        (center - 0.035f) to (base - PYRAMID_STEPS * stepHeight),
        (center + 0.035f) to (base - PYRAMID_STEPS * stepHeight),
        (center + 0.06f) to base,
        (center - 0.06f) to base
    )
}
