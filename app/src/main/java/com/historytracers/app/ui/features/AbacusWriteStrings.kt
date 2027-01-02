// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class AbacusWriteStrings(
    val writingToSoroban: String,
    val writingToSuanpan: String,
    val writingLargeNumbers: String,
    val largeNumbers: String,
    val sorobanWritingInstruction: String,
    val suanpanWritingInstruction: String,
    val largeNumbersWritingInstruction: String,
    val sorobanAbbr: String,
    val suanpanAbbr: String,
    val sorobanMode: String,
    val suanpanMode: String,
    val schyoty: String,
    val writingToSchyoty: String,
    val schyotyWritingInstruction: String,
)

val EnAbacusWriteStrings = AbacusWriteStrings(
    writingToSoroban = "Writing on the Soroban",
    writingToSuanpan = "Writing on the Suanpan",
    writingLargeNumbers = "Writing Large Numbers",
    largeNumbers = "Large Numbers",
    sorobanWritingInstruction = "Let us write the numbers from 0 to 9 on the Soroban (\u7b97\u76e4). Use only the first column on the right.\n\nThe red marker, above the bar, is worth 5. Each blue marker, below the bar, is worth 1.\n\nMake the number shown in the yellow box.",
    suanpanWritingInstruction = "Let us write the numbers from 0 to 9 on the Suanpan (\u7b97\u76e4). Use only the first column on the right.\n\nEach red marker, above the bar, is worth 5. Each blue marker, below the bar, is worth 1.\n\nMake the number shown in the yellow box.",
    largeNumbersWritingInstruction = "Now you will write large numbers, up to 99,999,999. You can use the Soroban (\u7b97\u76e4), the Suanpan (\u7b97\u76e4), or the Schyoty (\u0441\u0447\u0451\u0442\u044b).\n\nEach place on the abacus is one order: units, tens, hundreds, and so on.\n\nTap Next to start. Then make the number shown in the yellow box.",
    sorobanAbbr = "S",
    suanpanAbbr = "S",
    sorobanMode = "Soroban (1\u00D74)",
    suanpanMode = "Suanpan (2\u00D75)",
    schyoty = "\u0441\u0447\u0451\u0442\u044B",
    writingToSchyoty = "Writing on the Schyoty",
    schyotyWritingInstruction = "On the Schyoty (\u0441\u0447\u0451\u0442\u044b), the bottom row shows the units. The rows above it show the tens, the hundreds, and so on.\n\nMove beads to the left to write a number. The gray beads help you count.",
)

val PtAbacusWriteStrings = AbacusWriteStrings(
    writingToSoroban = "Escrevendo no Soroban",
    writingToSuanpan = "Escrevendo no Suanpan",
    writingLargeNumbers = "Escrevendo n\u00fameros grandes",
    largeNumbers = "N\u00fameros Grandes",
    sorobanWritingInstruction = "Vamos escrever os n\u00fameros de 0 a 9 no Soroban (\u7b97\u76e4). Use apenas a primeira coluna da direita.\n\nO marcador vermelho, acima da barra, vale 5. Cada marcador azul, abaixo da barra, vale 1.\n\nForme o n\u00famero mostrado na caixa amarela.",
    suanpanWritingInstruction = "Vamos escrever os n\u00fameros de 0 a 9 no Suanpan (\u7b97\u76e4). Use apenas a primeira coluna da direita.\n\nCada marcador vermelho, acima da barra, vale 5. Cada marcador azul, abaixo da barra, vale 1.\n\nForme o n\u00famero mostrado na caixa amarela.",
    largeNumbersWritingInstruction = "Agora voc\u00ea vai escrever n\u00fameros grandes, at\u00e9 99.999.999. Voc\u00ea pode usar o Soroban (\u7b97\u76e4), o Suanpan (\u7b97\u76e4) ou o Schyoty (\u0441\u0447\u0451\u0442\u044b).\n\nCada lugar do \u00e1baco \u00e9 uma ordem: unidades, dezenas, centenas e assim por diante.\n\nToque em Pr\u00f3ximo para come\u00e7ar. Depois, forme o n\u00famero mostrado na caixa amarela.",
    sorobanAbbr = "S",
    suanpanAbbr = "S",
    sorobanMode = "Soroban (1\u00D74)",
    suanpanMode = "Suanpan (2\u00D75)",
    schyoty = "\u0441\u0447\u0451\u0442\u044B",
    writingToSchyoty = "Escrevendo no Schyoty",
    schyotyWritingInstruction = "No Schyoty (\u0441\u0447\u0451\u0442\u044b), a linha de baixo mostra as unidades. As linhas acima dela mostram as dezenas, as centenas e assim por diante.\n\nMova contas para a esquerda para escrever um n\u00famero. As contas cinza ajudam a contar.",
)

val EsAbacusWriteStrings = AbacusWriteStrings(
    writingToSoroban = "Escribiendo en el Soroban",
    writingToSuanpan = "Escribiendo en el Suanpan",
    writingLargeNumbers = "Escribiendo n\u00fameros grandes",
    largeNumbers = "N\u00fameros Grandes",
    sorobanWritingInstruction = "Vamos a escribir los n\u00fameros del 0 al 9 en el Soroban (\u7b97\u76e4). Usa solo la primera columna de la derecha.\n\nEl marcador rojo, encima de la barra, vale 5. Cada marcador azul, debajo de la barra, vale 1.\n\nForma el n\u00famero que aparece en el cuadro amarillo.",
    suanpanWritingInstruction = "Vamos a escribir los n\u00fameros del 0 al 9 en el Suanpan (\u7b97\u76e4). Usa solo la primera columna de la derecha.\n\nCada marcador rojo, encima de la barra, vale 5. Cada marcador azul, debajo de la barra, vale 1.\n\nForma el n\u00famero que aparece en el cuadro amarillo.",
    largeNumbersWritingInstruction = "Ahora escribir\u00e1s n\u00fameros grandes, hasta 99.999.999. Puedes usar el Soroban (\u7b97\u76e4), el Suanpan (\u7b97\u76e4) o el Schyoty (\u0441\u0447\u0451\u0442\u044b).\n\nCada lugar del \u00e1baco es un orden: unidades, decenas, centenas y as\u00ed sucesivamente.\n\nToca Siguiente para empezar. Despu\u00e9s, forma el n\u00famero que aparece en el cuadro amarillo.",
    sorobanAbbr = "S",
    suanpanAbbr = "S",
    sorobanMode = "Soroban (1\u00D74)",
    suanpanMode = "Suanpan (2\u00D75)",
    schyoty = "\u0441\u0447\u0451\u0442\u044B",
    writingToSchyoty = "Escribiendo en el Schyoty",
    schyotyWritingInstruction = "En el Schyoty (\u0441\u0447\u0451\u0442\u044b), la fila de abajo muestra las unidades. Las filas de encima muestran las decenas, las centenas y as\u00ed sucesivamente.\n\nMueve cuentas hacia la izquierda para escribir un n\u00famero. Las cuentas grises te ayudan a contar.",
)

val LocalAbacusWriteStrings = staticCompositionLocalOf { EnAbacusWriteStrings }

fun abacusWriteStringsForLanguage(language: String): AbacusWriteStrings = when (language) {
    "pt-BR" -> PtAbacusWriteStrings
    "es-ES" -> EsAbacusWriteStrings
    else -> EnAbacusWriteStrings
}
