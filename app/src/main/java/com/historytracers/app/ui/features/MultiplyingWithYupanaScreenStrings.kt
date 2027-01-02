// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class MultiplyingWithYupanaScreenStrings(
    val title: String,
)

val EnMultiplyingWithYupanaScreenStrings = MultiplyingWithYupanaScreenStrings(
    title = "Multiplying with Yupana",
)

val PtMultiplyingWithYupanaScreenStrings = MultiplyingWithYupanaScreenStrings(
    title = "Multiplicando com a Yupana",
)

val EsMultiplyingWithYupanaScreenStrings = MultiplyingWithYupanaScreenStrings(
    title = "Multiplicando con la Yupana",
)

val LocalMultiplyingWithYupanaScreenStrings = staticCompositionLocalOf { EnMultiplyingWithYupanaScreenStrings }

fun multiplyingWithYupanaScreenStringsForLanguage(language: String): MultiplyingWithYupanaScreenStrings = when (language) {
    "pt-BR" -> PtMultiplyingWithYupanaScreenStrings
    "es-ES" -> EsMultiplyingWithYupanaScreenStrings
    else -> EnMultiplyingWithYupanaScreenStrings
}
