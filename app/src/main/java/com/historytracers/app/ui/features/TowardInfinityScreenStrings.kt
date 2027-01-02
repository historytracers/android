// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class TowardInfinityScreenStrings(
    val title: String,
)

val EnTowardInfinityScreenStrings = TowardInfinityScreenStrings(
    title = "Toward Infinity",
)

val PtTowardInfinityScreenStrings = TowardInfinityScreenStrings(
    title = "Em dire\u00e7\u00e3o ao infinito",
)

val EsTowardInfinityScreenStrings = TowardInfinityScreenStrings(
    title = "Hacia el infinito",
)

val LocalTowardInfinityScreenStrings = staticCompositionLocalOf { EnTowardInfinityScreenStrings }

fun towardInfinityScreenStringsForLanguage(language: String): TowardInfinityScreenStrings = when (language) {
    "pt-BR" -> PtTowardInfinityScreenStrings
    "es-ES" -> EsTowardInfinityScreenStrings
    else -> EnTowardInfinityScreenStrings
}
