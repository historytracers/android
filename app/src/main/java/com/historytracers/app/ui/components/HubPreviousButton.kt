// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.historytracers.app.ui.LocalUiStrings

/**
 * "Previous" button shown as the last item of every hub's button list, right
 * after the last hub button. It returns to the parent screen, so users can walk
 * back up to the Knowledge (subject home) screen. Same style as the "Previous"
 * button of the shared Next Level screen ([com.historytracers.app.ui.screens.CongratulationScreen]).
 */
@Composable
fun HubPreviousButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val s = LocalUiStrings.current
    FilledTonalButton(
        onClick = onClick,
        modifier = modifier,
        colors = ButtonDefaults.filledTonalButtonColors(
            containerColor = Color(0xFF4CAF50),
            contentColor = Color.Black
        )
    ) {
        Icon(
            Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = null,
            modifier = Modifier.size(24.dp)
        )
        Spacer(Modifier.width(8.dp))
        Text(s.common.previous, fontWeight = FontWeight.Bold)
    }
}
