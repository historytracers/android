// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class SharedOriginScreenStrings(
    val title: String,
)

val EnSharedOriginScreenStrings = SharedOriginScreenStrings(
    title = "Shared Origin",
)

val PtSharedOriginScreenStrings = SharedOriginScreenStrings(
    title = "Origem Compartilhada",
)

val EsSharedOriginScreenStrings = SharedOriginScreenStrings(
    title = "Origen Compartido",
)

val LocalSharedOriginScreenStrings = staticCompositionLocalOf { EnSharedOriginScreenStrings }

fun sharedOriginScreenStringsForLanguage(language: String): SharedOriginScreenStrings = when (language) {
    "pt-BR" -> PtSharedOriginScreenStrings
    "es-ES" -> EsSharedOriginScreenStrings
    else -> EnSharedOriginScreenStrings
}
