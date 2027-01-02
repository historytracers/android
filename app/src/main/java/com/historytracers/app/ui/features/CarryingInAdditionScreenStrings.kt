// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class CarryingInAdditionScreenStrings(
    val title: String,
)

val EnCarryingInAdditionScreenStrings = CarryingInAdditionScreenStrings(
    title = "Carrying in Addition",
)

val PtCarryingInAdditionScreenStrings = CarryingInAdditionScreenStrings(
    title = "O Vai-Um na Adi\u00e7\u00e3o",
)

val EsCarryingInAdditionScreenStrings = CarryingInAdditionScreenStrings(
    title = "El Llevar en la Adici\u00f3n",
)

val LocalCarryingInAdditionScreenStrings = staticCompositionLocalOf { EnCarryingInAdditionScreenStrings }

fun carryingInAdditionScreenStringsForLanguage(language: String): CarryingInAdditionScreenStrings = when (language) {
    "pt-BR" -> PtCarryingInAdditionScreenStrings
    "es-ES" -> EsCarryingInAdditionScreenStrings
    else -> EnCarryingInAdditionScreenStrings
}
