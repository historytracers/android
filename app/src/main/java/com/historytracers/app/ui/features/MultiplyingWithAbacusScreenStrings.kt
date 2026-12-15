// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class MultiplyingWithAbacusScreenStrings(
    val title: String,
    val instruction: String,
)

val EnMultiplyingWithAbacusScreenStrings = MultiplyingWithAbacusScreenStrings(
    title = "Multiplying with Abacus",
    instruction = "Set the abacus to show each intermediate multiplication result by tapping the beads, following the step-by-step instructions below the abacus. Complete all steps to finish the multiplication.",
)

val PtMultiplyingWithAbacusScreenStrings = MultiplyingWithAbacusScreenStrings(
    title = "Multiplicando com \u00c1baco",
    instruction = "Configure o \u00e1baco para mostrar cada resultado intermedi\u00e1rio da multiplica\u00e7\u00e3o tocando nas contas, seguindo as instru\u00e7\u00f5es passo a passo abaixo do \u00e1baco. Complete todos os passos para finalizar a multiplica\u00e7\u00e3o.",
)

val EsMultiplyingWithAbacusScreenStrings = MultiplyingWithAbacusScreenStrings(
    title = "Multiplicando con \u00c1baco",
    instruction = "Configura el \u00e1baco para mostrar cada resultado intermedio de la multiplicaci\u00f3n tocando las cuentas, siguiendo las instrucciones paso a paso debajo del \u00e1baco. Completa todos los pasos para finalizar la multiplicaci\u00f3n.",
)

val LocalMultiplyingWithAbacusScreenStrings = staticCompositionLocalOf { EnMultiplyingWithAbacusScreenStrings }

fun multiplyingWithAbacusScreenStringsForLanguage(language: String): MultiplyingWithAbacusScreenStrings = when (language) {
    "pt-BR" -> PtMultiplyingWithAbacusScreenStrings
    "es-ES" -> EsMultiplyingWithAbacusScreenStrings
    else -> EnMultiplyingWithAbacusScreenStrings
}
