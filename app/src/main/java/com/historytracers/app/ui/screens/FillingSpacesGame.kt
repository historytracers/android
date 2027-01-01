// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.screens

import androidx.compose.foundation.layout.PaddingValues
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
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.LocalUiStrings
import com.historytracers.app.ui.components.LessonNavRow
import com.historytracers.app.ui.features.fillingSpacesScreenStringsForLanguage

/** Button of a game of the Filling Spaces hub, narrower than a lesson button to fit small phones. */
@Composable
internal fun FillingSpacesGameButton(
    text: String,
    enabled: Boolean = true,
    containerColor: Color = Color(0xFF4CAF50),
    contentColor: Color = Color.White,
    onClick: () -> Unit
) {
    FilledTonalButton(
        onClick = onClick,
        enabled = enabled,
        colors = ButtonDefaults.filledTonalButtonColors(
            containerColor = containerColor,
            contentColor = contentColor
        ),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(text, fontWeight = FontWeight.Bold)
    }
}

/** Last row of a game: Previous (the screen before the game) and the button back to the hub. */
@Composable
internal fun FillingSpacesGameNavRow(
    onNavigatePrev: () -> Unit,
    onNavigateToFillingSpaces: () -> Unit
) {
    LessonNavRow(spacing = 12.dp) {
        FilledTonalButton(
            onClick = onNavigatePrev,
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            colors = ButtonDefaults.filledTonalButtonColors(
                containerColor = Color(0xFF4CAF50),
                contentColor = Color.White
            )
        ) {
            Icon(
                Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )
            Spacer(Modifier.width(8.dp))
            Text(LocalUiStrings.current.common.previous, fontWeight = FontWeight.Bold)
        }
        FillingSpacesGameButton(
            text = fillingSpacesScreenStringsForLanguage(LocalAppLanguage.current).title,
            onClick = onNavigateToFillingSpaces
        )
    }
}
