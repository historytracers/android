// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class HalfPieceScreenStrings(
    val title: String,
)

val EnHalfPieceScreenStrings = HalfPieceScreenStrings(
    title = "Half Piece",
)

val PtHalfPieceScreenStrings = HalfPieceScreenStrings(
    title = "Meio Peda\u00e7o",
)

val EsHalfPieceScreenStrings = HalfPieceScreenStrings(
    title = "Medio Pedazo",
)

val LocalHalfPieceScreenStrings = staticCompositionLocalOf { EnHalfPieceScreenStrings }

fun halfPieceScreenStringsForLanguage(language: String): HalfPieceScreenStrings = when (language) {
    "pt-BR" -> PtHalfPieceScreenStrings
    "es-ES" -> EsHalfPieceScreenStrings
    else -> EnHalfPieceScreenStrings
}
