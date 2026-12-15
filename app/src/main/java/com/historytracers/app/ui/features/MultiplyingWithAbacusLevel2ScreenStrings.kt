// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class MultiplyingWithAbacusLevel2ScreenStrings(
    val instruction: String,
)

val EnMultiplyingWithAbacusLevel2ScreenStrings = MultiplyingWithAbacusLevel2ScreenStrings(
    instruction = "Set the abacus to show each intermediate multiplication result by tapping the beads, following the step-by-step instructions below the abacus. Complete all steps to finish the multiplication.",
)

val PtMultiplyingWithAbacusLevel2ScreenStrings = MultiplyingWithAbacusLevel2ScreenStrings(
    instruction = "Configure o \u00e1baco para mostrar cada resultado intermedi\u00e1rio da multiplica\u00e7\u00e3o tocando nas contas, seguindo as instru\u00e7\u00f5es passo a passo abaixo do \u00e1baco. Complete todos os passos para finalizar a multiplica\u00e7\u00e3o.",
)

val EsMultiplyingWithAbacusLevel2ScreenStrings = MultiplyingWithAbacusLevel2ScreenStrings(
    instruction = "Configura el \u00e1baco para mostrar cada resultado intermedio de la multiplicaci\u00f3n tocando las cuentas, siguiendo las instrucciones paso a paso debajo del \u00e1baco. Completa todos los pasos para finalizar la multiplicaci\u00f3n.",
)

val LocalMultiplyingWithAbacusLevel2ScreenStrings = staticCompositionLocalOf { EnMultiplyingWithAbacusLevel2ScreenStrings }

fun multiplyingWithAbacusLevel2ScreenStringsForLanguage(language: String): MultiplyingWithAbacusLevel2ScreenStrings = when (language) {
    "pt-BR" -> PtMultiplyingWithAbacusLevel2ScreenStrings
    "es-ES" -> EsMultiplyingWithAbacusLevel2ScreenStrings
    else -> EnMultiplyingWithAbacusLevel2ScreenStrings
}
