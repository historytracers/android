// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.historytracers.app.ui.theme.ButtonYellow
import com.historytracers.app.ui.theme.OnButtonYellow

/**
 * Compact pieces of the step-by-step abacus games (Subtracting, Multiplying), for windows where the
 * normal page does not fit even with the smallest abacus (small phones, large fonts). The page is
 * [CompactAbacusHeader], the abacus and [CompactAbacusControls]: the buttons and the feedback are
 * on screen in every step, and nothing moves when a step is completed.
 */
@Composable
fun isCompactAbacusPage(viewportHeight: Dp): Boolean =
    viewportHeight < 480.dp * LocalDensity.current.fontScale

/** The exercise and the selected abacus' name, with the soroban/suanpan/schyoty selector beside them. */
@Composable
fun CompactAbacusHeader(
    exercise: String,
    mode: String,
    modeName: String,
    modeEnabled: Boolean,
    onModeChange: (String) -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 12.dp, end = 8.dp, bottom = 4.dp)
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = exercise,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = modeName,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        for ((id, label) in listOf("soroban" to "S", "suanpan" to "S", "schyoty" to "Sc")) {
            val selected = mode == id
            FilledIconButton(
                onClick = { onModeChange(id) },
                enabled = modeEnabled,
                modifier = Modifier.size(40.dp),
                shape = RoundedCornerShape(24),
                colors = IconButtonDefaults.filledIconButtonColors(
                    containerColor = if (selected) ButtonYellow else MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (selected) OnButtonYellow else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

/** One button of [CompactAbacusControls]. */
class AbacusGameAction(val label: String, val enabled: Boolean = true, val onClick: () -> Unit)

/**
 * What follows the abacus: the value, the step number (and an optional stored value) in one row,
 * the step instruction, and the buttons.
 *
 * A completed step no longer needs its instruction, so [message] takes its place. The slot is as
 * tall as the largest of [reservedMessages] from the start, so the feedback never moves the abacus
 * or the buttons.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CompactAbacusControls(
    value: String,
    status: String?,
    stored: String?,
    instruction: String?,
    message: String,
    messagePositive: Boolean,
    reservedMessages: List<String>,
    actions: List<AbacusGameAction>
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
        Spacer(Modifier.height(4.dp))
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterHorizontally),
            verticalArrangement = Arrangement.spacedBy(4.dp),
            modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp)
        ) {
            Pill(value, Color(0xFF2E241F), Color(0xFFF2ECD8))
            if (status != null) {
                Pill(status, MaterialTheme.colorScheme.surfaceVariant, MaterialTheme.colorScheme.primary)
            }
            if (stored != null) {
                Pill(
                    stored,
                    MaterialTheme.colorScheme.surfaceVariant,
                    MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        Spacer(Modifier.height(4.dp))
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp)
        ) {
            for (reserved in reservedMessages) {
                StepMessage(reserved, Color.Unspecified, Modifier.alpha(0f).clearAndSetSemantics {})
            }
            if (message.isNotEmpty()) {
                StepMessage(
                    message,
                    if (messagePositive) GameSuccessColor else MaterialTheme.colorScheme.error,
                    Modifier
                )
            }
            if (!instruction.isNullOrEmpty()) {
                // Keeps its space under the message, so the page does not move.
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = if (message.isEmpty()) {
                        Modifier
                    } else {
                        Modifier.alpha(0f).clearAndSetSemantics {}
                    }
                ) {
                    Text(
                        text = instruction,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }
        }
        // Not LessonNavRow: it moves itself below the edge on pages that overflow.
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterHorizontally),
            modifier = Modifier.fillMaxWidth()
        ) {
            for (action in actions) {
                FilledTonalButton(
                    onClick = action.onClick,
                    enabled = action.enabled,
                    shape = RoundedCornerShape(24.dp),
                    contentPadding = PaddingValues(horizontal = 6.dp, vertical = 4.dp),
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = ButtonYellow,
                        contentColor = OnButtonYellow
                    )
                ) {
                    Text(
                        text = action.label,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun Pill(text: String, container: Color, content: Color) {
    Surface(shape = RoundedCornerShape(40.dp), color = container) {
        Text(
            text = text,
            color = content,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

@Composable
private fun StepMessage(text: String, color: Color, modifier: Modifier) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodySmall,
        fontWeight = FontWeight.Bold,
        color = color,
        textAlign = TextAlign.Center,
        modifier = modifier.padding(horizontal = 8.dp, vertical = 4.dp)
    )
}
