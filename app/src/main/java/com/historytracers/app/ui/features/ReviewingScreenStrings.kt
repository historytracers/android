// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.features

import androidx.compose.runtime.staticCompositionLocalOf

data class ReviewingScreenStrings(
    val title: String,
)

val EnReviewingScreenStrings = ReviewingScreenStrings(
    title = "Reviewing",
)

val PtReviewingScreenStrings = ReviewingScreenStrings(
    title = "Revisando",
)

val EsReviewingScreenStrings = ReviewingScreenStrings(
    title = "Repasando",
)

val LocalReviewingScreenStrings = staticCompositionLocalOf { EnReviewingScreenStrings }

fun reviewingScreenStringsForLanguage(language: String): ReviewingScreenStrings = when (language) {
    "pt-BR" -> PtReviewingScreenStrings
    "es-ES" -> EsReviewingScreenStrings
    else -> EnReviewingScreenStrings
}
