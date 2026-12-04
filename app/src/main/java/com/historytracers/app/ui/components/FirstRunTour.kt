// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp

/**
 * One explanation card of a first-run tour. [alignment] places the card next to the
 * component it describes; [padding] keeps it clear of the screen edges and top bar.
 */
data class FirstRunTourStep(
    val text: String,
    val alignment: Alignment,
    val padding: PaddingValues = PaddingValues(24.dp)
)

/**
 * Overlay that explains the screen components one at a time. It is shown only while the
 * caller still has the hint id unset; [onFinish] is where that id gets persisted, so the
 * tour never appears again on the same phone.
 */
@Composable
fun FirstRunTour(
    steps: List<FirstRunTourStep>,
    nextLabel: String,
    finishLabel: String,
    onFinish: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (steps.isEmpty()) return

    var index by remember(steps) { mutableIntStateOf(0) }
    val step = steps[index.coerceIn(0, steps.lastIndex)]
    val maxWidth = (LocalConfiguration.current.screenWidthDp.dp - 48.dp)
        .coerceIn(180.dp, 340.dp)
    val interaction = remember { MutableInteractionSource() }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.6f))
            // Swallows taps so the user cannot interact with the screen behind the tour.
            .clickable(interactionSource = interaction, indication = null) { }
    ) {
        Card(
            modifier = Modifier
                .align(step.alignment)
                .padding(step.padding)
                .widthIn(max = maxWidth),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = step.text,
                    style = MaterialTheme.typography.bodyMedium
                )

                Spacer(Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${index + 1}/${steps.size}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(Modifier.weight(1f))

                    TextButton(
                        onClick = {
                            if (index >= steps.lastIndex) onFinish() else index += 1
                        }
                    ) {
                        Text(if (index >= steps.lastIndex) finishLabel else nextLabel)
                    }
                }
            }
        }
    }
}
