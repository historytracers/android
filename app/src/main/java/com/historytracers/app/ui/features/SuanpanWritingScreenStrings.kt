// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class SuanpanWritingScreenStrings(
    val suanpanWritingInstruction: String,
)

val EnSuanpanWritingScreenStrings = SuanpanWritingScreenStrings(
    suanpanWritingInstruction = "Let us write the numbers from 0 to 9 on the Suanpan (\u7b97\u76e4). Use only the first column on the right.\n\nEach red marker, above the bar, is worth 5. Each blue marker, below the bar, is worth 1.\n\nMake the number shown in the yellow box.",
)

val PtSuanpanWritingScreenStrings = SuanpanWritingScreenStrings(
    suanpanWritingInstruction = "Vamos escrever os n\u00fameros de 0 a 9 no Suanpan (\u7b97\u76e4). Use apenas a primeira coluna da direita.\n\nCada marcador vermelho, acima da barra, vale 5. Cada marcador azul, abaixo da barra, vale 1.\n\nForme o n\u00famero mostrado na caixa amarela.",
)

val EsSuanpanWritingScreenStrings = SuanpanWritingScreenStrings(
    suanpanWritingInstruction = "Vamos a escribir los n\u00fameros del 0 al 9 en el Suanpan (\u7b97\u76e4). Usa solo la primera columna de la derecha.\n\nCada marcador rojo, encima de la barra, vale 5. Cada marcador azul, debajo de la barra, vale 1.\n\nForma el n\u00famero que aparece en el cuadro amarillo.",
)

val LocalSuanpanWritingScreenStrings = staticCompositionLocalOf { EnSuanpanWritingScreenStrings }

fun suanpanWritingScreenStringsForLanguage(language: String): SuanpanWritingScreenStrings = when (language) {
    "pt-BR" -> PtSuanpanWritingScreenStrings
    "es-ES" -> EsSuanpanWritingScreenStrings
    else -> EnSuanpanWritingScreenStrings
}
