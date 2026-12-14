// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.historytracers.app.ui.LocalAppLanguage
import com.historytracers.app.ui.features.hubTitleStringsForLanguage
import com.historytracers.app.ui.features.latestAdditionScreenStringsForLanguage
import com.historytracers.app.ui.features.miscStringsForLanguage
import com.historytracers.app.ui.features.yupanaSharedStringsForLanguage

/**
 * The screen a single-screen game was opened from. The return button is
 * labeled with that screen's localized title and goes back to it.
 */
enum class ReturnHub {
    FirstSteps,
    Workout,
    Abacus,
    Yupana,
    Returning,
    Measuring,
    RunningAndGrowing,
    AnotherWayToCount,
    MultiplicationTable,
    LatestAddition,
}

@Composable
fun returnHubLabel(hub: ReturnHub): String {
    val language = LocalAppLanguage.current
    val hts = hubTitleStringsForLanguage(language)
    return when (hub) {
        ReturnHub.FirstSteps -> hts.firstSteps
        ReturnHub.Workout -> hts.workout
        ReturnHub.Abacus -> hts.abacus
        ReturnHub.Yupana -> yupanaSharedStringsForLanguage(language).yupana
        ReturnHub.Returning -> hts.returning
        ReturnHub.Measuring -> hts.measuring
        ReturnHub.RunningAndGrowing -> hts.runningAndGrowing
        ReturnHub.AnotherWayToCount -> hts.anotherWayToCount
        ReturnHub.MultiplicationTable -> miscStringsForLanguage(language).multiplicationTable
        ReturnHub.LatestAddition -> latestAdditionScreenStringsForLanguage(language).title
    }
}

/**
 * Wraps a single-screen game launched from a hub and adds the return button in a
 * slim bar below it. The game gets the remaining height as its own measured
 * child, so the return button is always visible without scrolling the page and
 * never covers the game's board, buttons or Sources menu.
 */
@Composable
fun GameWithReturnButton(
    hub: ReturnHub,
    onReturn: () -> Unit,
    content: @Composable () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            content()
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.background)
                .padding(horizontal = 8.dp, vertical = 4.dp),
            contentAlignment = Alignment.Center
        ) {
            ReturnToHubButton(hub = hub, onClick = onReturn)
        }
    }
}

/**
 * Green button that returns from a game to the screen the user opened it from
 * (its hub, or the Latest Addition list). Same style as the return-to-hub
 * button at the end of every lesson group.
 */
@Composable
fun ReturnToHubButton(
    hub: ReturnHub,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    FilledTonalButton(
        onClick = onClick,
        modifier = modifier,
        colors = ButtonDefaults.filledTonalButtonColors(
            containerColor = Color(0xFF4CAF50),
            contentColor = Color.White
        )
    ) {
        Text(
            text = returnHubLabel(hub),
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(horizontal = 4.dp)
        )
    }
}
