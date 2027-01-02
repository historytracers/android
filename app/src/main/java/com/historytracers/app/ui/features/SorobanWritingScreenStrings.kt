// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class SorobanWritingScreenStrings(
    val sorobanWritingInstruction: String,
)

val EnSorobanWritingScreenStrings = SorobanWritingScreenStrings(
    sorobanWritingInstruction = "Let us write the numbers from 0 to 9 on the Soroban (\u7b97\u76e4). Use only the first column on the right.\n\nThe red marker, above the bar, is worth 5. Each blue marker, below the bar, is worth 1.\n\nMake the number shown in the yellow box.",
)

val PtSorobanWritingScreenStrings = SorobanWritingScreenStrings(
    sorobanWritingInstruction = "Vamos escrever os n\u00fameros de 0 a 9 no Soroban (\u7b97\u76e4). Use apenas a primeira coluna da direita.\n\nO marcador vermelho, acima da barra, vale 5. Cada marcador azul, abaixo da barra, vale 1.\n\nForme o n\u00famero mostrado na caixa amarela.",
)

val EsSorobanWritingScreenStrings = SorobanWritingScreenStrings(
    sorobanWritingInstruction = "Vamos a escribir los n\u00fameros del 0 al 9 en el Soroban (\u7b97\u76e4). Usa solo la primera columna de la derecha.\n\nEl marcador rojo, encima de la barra, vale 5. Cada marcador azul, debajo de la barra, vale 1.\n\nForma el n\u00famero que aparece en el cuadro amarillo.",
)

val LocalSorobanWritingScreenStrings = staticCompositionLocalOf { EnSorobanWritingScreenStrings }

fun sorobanWritingScreenStringsForLanguage(language: String): SorobanWritingScreenStrings = when (language) {
    "pt-BR" -> PtSorobanWritingScreenStrings
    "es-ES" -> EsSorobanWritingScreenStrings
    else -> EnSorobanWritingScreenStrings
}
