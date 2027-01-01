// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.historytracers.app.ui.theme.OnButtonYellow
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.sin

private val MathBlue = Color(0xFF1565C0)
private val PhysicsRed = Color(0xFFC62828)
private val BiologyGreen = Color(0xFF2E7D32)
private val BiologyPurple = Color(0xFF6A1B9A)

private const val CURVE_STEPS = 48

/**
 * Three small drawings of continuity: an unbroken curve on its axes (Math), a traveling wave
 * (Physics) and the DNA double helix (Biology). They form a triangle, which fits a circular
 * button better than a row does. The default size keeps the triangle inside the 52 dp of a hub icon.
 */
@Composable
fun ContinuityFigure(modifier: Modifier = Modifier, imageSize: Dp = 23.dp) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            Canvas(Modifier.size(imageSize)) { drawContinuousFunction() }
            Canvas(Modifier.size(imageSize)) { drawContinuousWave() }
        }
        Canvas(Modifier.size(imageSize)) { drawDoubleHelix() }
    }
}

/** Path through [point] for a parameter going from 0 to 1, in fractions of the canvas. */
private fun DrawScope.curve(point: (Float) -> Offset): Path = Path().apply {
    for (i in 0..CURVE_STEPS) {
        val p = point(i / CURVE_STEPS.toFloat())
        if (i == 0) moveTo(p.x * size.width, p.y * size.height)
        else lineTo(p.x * size.width, p.y * size.height)
    }
}

private fun DrawScope.drawCurve(color: Color, point: (Float) -> Offset) {
    drawPath(
        path = curve(point),
        color = color,
        style = Stroke(width = size.width * 0.09f, cap = StrokeCap.Round, join = StrokeJoin.Round)
    )
}

private fun DrawScope.drawSegment(color: Color, from: Offset, to: Offset) {
    drawLine(
        color = color,
        start = Offset(from.x * size.width, from.y * size.height),
        end = Offset(to.x * size.width, to.y * size.height),
        strokeWidth = size.width * 0.05f,
        cap = StrokeCap.Round
    )
}

private fun DrawScope.drawContinuousFunction() {
    drawSegment(OnButtonYellow, Offset(0.1f, 0.05f), Offset(0.1f, 0.9f))
    drawSegment(OnButtonYellow, Offset(0.1f, 0.9f), Offset(0.95f, 0.9f))
    // A cubic: it rises, falls and rises again without a single break.
    drawCurve(MathBlue) { t ->
        val u = 2f * t - 1f
        Offset(0.2f + 0.72f * t, 0.46f - 0.9f * (u * u * u - 0.62f * u))
    }
}

private fun DrawScope.drawContinuousWave() {
    drawSegment(OnButtonYellow, Offset(0.03f, 0.5f), Offset(0.97f, 0.5f))
    drawCurve(PhysicsRed) { t ->
        Offset(0.05f + 0.9f * t, 0.5f - 0.33f * sin(4f * PI.toFloat() * t))
    }
}

private fun DrawScope.drawDoubleHelix() {
    fun strand(t: Float) = 0.3f * sin(3f * PI.toFloat() * t + PI.toFloat() / 4f)
    for (i in 0..8) {
        val t = i / 8f
        val y = 0.05f + 0.9f * t
        val x = strand(t)
        // No rung where the strands cross.
        if (abs(x) > 0.1f) {
            drawSegment(OnButtonYellow, Offset(0.5f - x, y), Offset(0.5f + x, y))
        }
    }
    drawCurve(BiologyGreen) { t -> Offset(0.5f + strand(t), 0.05f + 0.9f * t) }
    drawCurve(BiologyPurple) { t -> Offset(0.5f - strand(t), 0.05f + 0.9f * t) }
}
