// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.components

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.sp

private const val MIN_WHOLE_WORD_SIZE = 6f

/**
 * Text of a narrow table cell or label that may wrap between words, or after a hyphen, but never
 * inside a word: when the longest word is wider than the space, the font shrinks until it fits.
 */
@Composable
fun WholeWordText(
    text: String,
    style: TextStyle,
    modifier: Modifier = Modifier,
    color: Color = Color.Unspecified
) {
    val measurer = rememberTextMeasurer()
    BoxWithConstraints(modifier = modifier) {
        val room = constraints.maxWidth
        val fontSize = remember(text, style, room, measurer) {
            val words = text.split(Regex("(?<=-)|\\s+")).filter { it.isNotEmpty() }
            var size = style.fontSize.value
            while (size > MIN_WHOLE_WORD_SIZE && words.any { word ->
                    measurer.measure(word, style.copy(fontSize = size.sp), softWrap = false).size.width > room
                }
            ) {
                size -= 0.5f
            }
            size.sp
        }
        Text(
            // Android does not wrap after a hyphen by itself: a zero-width space allows it.
            text = text.replace("-", "-\u200B"),
            style = style.copy(fontSize = fontSize),
            color = color,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
