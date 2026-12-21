// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

/** Green used by the games for "Correct!" / "Congratulations!" messages. */
val GameSuccessColor = Color(0xFF2E7D32)

/**
 * A game feedback message whose space is reserved from the start.
 *
 * Every text in [reserved] is laid out invisibly, so the slot is always as tall as the largest
 * message the game can show, and [text] is drawn on top of it only when non-null. Showing or
 * changing the message therefore never makes the page grow, never squeezes (cuts) the text above
 * it and never covers the board or the buttons (see AGENTS.md, "No game may ever cover, overlap
 * or cut text or buttons"). Put it in the page's own layout, never in an overlay.
 */
@Composable
fun ReservedMessage(
    text: String?,
    reserved: List<String>,
    modifier: Modifier = Modifier,
    color: Color = GameSuccessColor,
    /** Where the shown message sits inside the reserved slot. */
    contentAlignment: Alignment = Alignment.Center,
    /** Applied to the shown message only (e.g. a `bringIntoViewRequester`). */
    textModifier: Modifier = Modifier
) {
    Box(modifier = modifier.fillMaxWidth(), contentAlignment = contentAlignment) {
        for (r in reserved) {
            MessageText(r, color, Modifier.alpha(0f).clearAndSetSemantics {})
        }
        if (text != null) {
            MessageText(text, color, textModifier)
        }
    }
}

/**
 * Like [ReservedMessage], for feedback made of several elements (e.g. a title and a hint): [content]
 * is always laid out, so its space is reserved from the start, and drawn only when [visible].
 */
@Composable
fun ReservedSlot(
    visible: Boolean,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = modifier
            .alpha(if (visible) 1f else 0f)
            .then(if (visible) Modifier else Modifier.clearAndSetSemantics {}),
        horizontalAlignment = Alignment.CenterHorizontally,
        content = content
    )
}

@Composable
private fun MessageText(text: String, color: Color, modifier: Modifier) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyMedium,
        fontWeight = FontWeight.Bold,
        color = color,
        textAlign = TextAlign.Center,
        modifier = modifier.padding(horizontal = 24.dp, vertical = 4.dp)
    )
}
