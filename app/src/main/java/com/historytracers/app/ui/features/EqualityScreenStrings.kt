// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class EqualityScreenStrings(
    val title: String,
)

val EnEqualityScreenStrings = EqualityScreenStrings(
    title = "To Be or Not to Be",
)

val PtEqualityScreenStrings = EqualityScreenStrings(
    title = "Ser ou n\u00e3o ser",
)

val EsEqualityScreenStrings = EqualityScreenStrings(
    title = "Ser o no ser",
)

val LocalEqualityScreenStrings = staticCompositionLocalOf { EnEqualityScreenStrings }

fun equalityScreenStringsForLanguage(language: String): EqualityScreenStrings = when (language) {
    "pt-BR" -> PtEqualityScreenStrings
    "es-ES" -> EsEqualityScreenStrings
    else -> EnEqualityScreenStrings
}
