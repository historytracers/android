// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class CopyingNatureScreenStrings(
    val title: String,
    val paper: String,
    val tula: String,
    val athens: String,
)

val EnCopyingNatureScreenStrings = CopyingNatureScreenStrings(
    title = "Copying Nature",
    paper = "Paper",
    tula = "Tula",
    athens = "Athens",
)

val PtCopyingNatureScreenStrings = CopyingNatureScreenStrings(
    title = "Copiando a natureza",
    paper = "Papel",
    tula = "Tula",
    athens = "Atenas",
)

val EsCopyingNatureScreenStrings = CopyingNatureScreenStrings(
    title = "Copiando la naturaleza",
    paper = "Papel",
    tula = "Tula",
    athens = "Atenas",
)

val LocalCopyingNatureScreenStrings = staticCompositionLocalOf { EnCopyingNatureScreenStrings }

fun copyingNatureScreenStringsForLanguage(language: String): CopyingNatureScreenStrings = when (language) {
    "pt-BR" -> PtCopyingNatureScreenStrings
    "es-ES" -> EsCopyingNatureScreenStrings
    else -> EnCopyingNatureScreenStrings
}
