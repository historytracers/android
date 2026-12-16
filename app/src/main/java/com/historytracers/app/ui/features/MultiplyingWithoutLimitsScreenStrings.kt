// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class MultiplyingWithoutLimitsScreenStrings(
    val title: String,
    val instruction: String,
    val resetToZero: String,
)

val EnMultiplyingWithoutLimitsScreenStrings = MultiplyingWithoutLimitsScreenStrings(
    title = "Multiplying without Limits",
    instruction = "Set the abacus to show each intermediate product by tapping the beads. First multiply by the tens digit, then multiply by the ones digit and add to the result.",
    resetToZero = "Reset to 0",
)

val PtMultiplyingWithoutLimitsScreenStrings = MultiplyingWithoutLimitsScreenStrings(
    title = "Multiplicando sem Limites",
    instruction = "Configure o \u00e1baco para mostrar cada produto intermedi\u00e1rio tocando nas contas. Primeiro multiplique pelo d\u00edgito das dezenas, depois multiplique pelo d\u00edgito das unidades e adicione ao resultado.",
    resetToZero = "Reiniciar para 0",
)

val EsMultiplyingWithoutLimitsScreenStrings = MultiplyingWithoutLimitsScreenStrings(
    title = "Multiplicando sin L\u00edmites",
    instruction = "Configura el \u00e1baco para mostrar cada producto intermedio tocando las cuentas. Primero multiplica por el d\u00edgito de las decenas, luego multiplica por el d\u00edgito de las unidades y suma al resultado.",
    resetToZero = "Reiniciar a 0",
)

val LocalMultiplyingWithoutLimitsScreenStrings = staticCompositionLocalOf { EnMultiplyingWithoutLimitsScreenStrings }

fun multiplyingWithoutLimitsScreenStringsForLanguage(language: String): MultiplyingWithoutLimitsScreenStrings = when (language) {
    "pt-BR" -> PtMultiplyingWithoutLimitsScreenStrings
    "es-ES" -> EsMultiplyingWithoutLimitsScreenStrings
    else -> EnMultiplyingWithoutLimitsScreenStrings
}
