// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class LimitsMinMaxScreenStrings(
    val title: String,
)

val EnLimitsMinMaxScreenStrings = LimitsMinMaxScreenStrings(
    title = "Limits (Min and Max)",
)

val PtLimitsMinMaxScreenStrings = LimitsMinMaxScreenStrings(
    title = "Limites (m\u00edn e m\u00e1x)",
)

val EsLimitsMinMaxScreenStrings = LimitsMinMaxScreenStrings(
    title = "L\u00edmites (m\u00edn y m\u00e1x)",
)

val LocalLimitsMinMaxScreenStrings = staticCompositionLocalOf { EnLimitsMinMaxScreenStrings }

fun limitsMinMaxScreenStringsForLanguage(language: String): LimitsMinMaxScreenStrings = when (language) {
    "pt-BR" -> PtLimitsMinMaxScreenStrings
    "es-ES" -> EsLimitsMinMaxScreenStrings
    else -> EnLimitsMinMaxScreenStrings
}
