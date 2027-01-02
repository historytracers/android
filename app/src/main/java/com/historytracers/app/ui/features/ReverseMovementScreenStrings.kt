// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class ReverseMovementScreenStrings(
    val title: String,
    val before: String,
    val after: String,
    val pichanaEquation32: String,
    val pichanaEquation21: String,
    val cancellationEquation5: String,
    val cancellationEquation3: String,
    val cancellationEquation2: String,
    val cancellationEquation1: String,
)

val EnReverseMovementScreenStrings = ReverseMovementScreenStrings(
    title = "Reverse Movements",
    before = "Before",
    after = "After",
    pichanaEquation32 = "3 \u2212 2 = 1",
    pichanaEquation21 = "2 \u2212 1 = 1",
    cancellationEquation5 = "5 \u2212 5 = 0",
    cancellationEquation3 = "3 \u2212 3 = 0",
    cancellationEquation2 = "2 \u2212 2 = 0",
    cancellationEquation1 = "1 \u2212 1 = 0",
)

val PtReverseMovementScreenStrings = ReverseMovementScreenStrings(
    title = "Movimentos Reversos",
    before = "Antes",
    after = "Depois",
    pichanaEquation32 = "3 \u2212 2 = 1",
    pichanaEquation21 = "2 \u2212 1 = 1",
    cancellationEquation5 = "5 \u2212 5 = 0",
    cancellationEquation3 = "3 \u2212 3 = 0",
    cancellationEquation2 = "2 \u2212 2 = 0",
    cancellationEquation1 = "1 \u2212 1 = 0",
)

val EsReverseMovementScreenStrings = ReverseMovementScreenStrings(
    title = "Movimientos Inversos",
    before = "Antes",
    after = "Despu\u00e9s",
    pichanaEquation32 = "3 \u2212 2 = 1",
    pichanaEquation21 = "2 \u2212 1 = 1",
    cancellationEquation5 = "5 \u2212 5 = 0",
    cancellationEquation3 = "3 \u2212 3 = 0",
    cancellationEquation2 = "2 \u2212 2 = 0",
    cancellationEquation1 = "1 \u2212 1 = 0",
)

val LocalReverseMovementScreenStrings = staticCompositionLocalOf { EnReverseMovementScreenStrings }

fun reverseMovementScreenStringsForLanguage(language: String): ReverseMovementScreenStrings = when (language) {
    "pt-BR" -> PtReverseMovementScreenStrings
    "es-ES" -> EsReverseMovementScreenStrings
    else -> EnReverseMovementScreenStrings
}
