// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class WalkingBackwardsScreenStrings(
    val title: String,
)

val EnWalkingBackwardsScreenStrings = WalkingBackwardsScreenStrings(
    title = "Walking Backwards",
)

val PtWalkingBackwardsScreenStrings = WalkingBackwardsScreenStrings(
    title = "Andando para Tr\u00e1s",
)

val EsWalkingBackwardsScreenStrings = WalkingBackwardsScreenStrings(
    title = "Caminando Hacia Atr\u00e1s",
)

val LocalWalkingBackwardsScreenStrings = staticCompositionLocalOf { EnWalkingBackwardsScreenStrings }

fun walkingBackwardsScreenStringsForLanguage(language: String): WalkingBackwardsScreenStrings = when (language) {
    "pt-BR" -> PtWalkingBackwardsScreenStrings
    "es-ES" -> EsWalkingBackwardsScreenStrings
    else -> EnWalkingBackwardsScreenStrings
}
