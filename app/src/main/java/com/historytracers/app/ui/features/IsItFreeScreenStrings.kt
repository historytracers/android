// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class IsItFreeScreenStrings(
    val patreon: String,
    val paypal: String,
    val causevox: String,
)

val EnIsItFreeScreenStrings = IsItFreeScreenStrings(
    patreon = "Patreon",
    paypal = "PayPal",
    causevox = "CauseVox",
)

val PtIsItFreeScreenStrings = IsItFreeScreenStrings(
    patreon = "Patreon",
    paypal = "PayPal",
    causevox = "CauseVox",
)

val EsIsItFreeScreenStrings = IsItFreeScreenStrings(
    patreon = "Patreon",
    paypal = "PayPal",
    causevox = "CauseVox",
)

val LocalIsItFreeScreenStrings = staticCompositionLocalOf { EnIsItFreeScreenStrings }

fun isItFreeScreenStringsForLanguage(language: String): IsItFreeScreenStrings = when (language) {
    "pt-BR" -> PtIsItFreeScreenStrings
    "es-ES" -> EsIsItFreeScreenStrings
    else -> EnIsItFreeScreenStrings
}
