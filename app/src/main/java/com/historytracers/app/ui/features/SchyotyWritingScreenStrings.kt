// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class SchyotyWritingScreenStrings(
    val schyotyWritingInstruction: String,
)

val EnSchyotyWritingScreenStrings = SchyotyWritingScreenStrings(
    schyotyWritingInstruction = "On the Schyoty (\u0441\u0447\u0451\u0442\u044b), the bottom row shows the units. The rows above it show the tens, the hundreds, and so on.\n\nMove beads to the left to write a number. The gray beads help you count.",
)

val PtSchyotyWritingScreenStrings = SchyotyWritingScreenStrings(
    schyotyWritingInstruction = "No Schyoty (\u0441\u0447\u0451\u0442\u044b), a linha de baixo mostra as unidades. As linhas acima dela mostram as dezenas, as centenas e assim por diante.\n\nMova contas para a esquerda para escrever um n\u00famero. As contas cinza ajudam a contar.",
)

val EsSchyotyWritingScreenStrings = SchyotyWritingScreenStrings(
    schyotyWritingInstruction = "En el Schyoty (\u0441\u0447\u0451\u0442\u044b), la fila de abajo muestra las unidades. Las filas de encima muestran las decenas, las centenas y as\u00ed sucesivamente.\n\nMueve cuentas hacia la izquierda para escribir un n\u00famero. Las cuentas grises te ayudan a contar.",
)

val LocalSchyotyWritingScreenStrings = staticCompositionLocalOf { EnSchyotyWritingScreenStrings }

fun schyotyWritingScreenStringsForLanguage(language: String): SchyotyWritingScreenStrings = when (language) {
    "pt-BR" -> PtSchyotyWritingScreenStrings
    "es-ES" -> EsSchyotyWritingScreenStrings
    else -> EnSchyotyWritingScreenStrings
}
