// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class OurSurnameScreenStrings(
    val title: String,
)

val EnOurSurnameScreenStrings = OurSurnameScreenStrings(
    title = "Our Surname",
)

val PtOurSurnameScreenStrings = OurSurnameScreenStrings(
    title = "Nosso sobrenome",
)

val EsOurSurnameScreenStrings = OurSurnameScreenStrings(
    title = "Nuestro apellido",
)

val LocalOurSurnameScreenStrings = staticCompositionLocalOf { EnOurSurnameScreenStrings }

fun ourSurnameScreenStringsForLanguage(language: String): OurSurnameScreenStrings = when (language) {
    "pt-BR" -> PtOurSurnameScreenStrings
    "es-ES" -> EsOurSurnameScreenStrings
    else -> EnOurSurnameScreenStrings
}
