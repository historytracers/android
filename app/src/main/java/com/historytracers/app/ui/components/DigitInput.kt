// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.components

/**
 * Returns the digit the reader just entered in a single-digit field.
 *
 * Text fields deliver the whole new text, so appending after the existing digit
 * ("5" -> "53") and typing before it ("5" -> "35") must both yield the new digit
 * ("3"). The edit is isolated with the longest common prefix and suffix; only when
 * nothing was inserted (for example after deleting a digit) does it fall back to the
 * last digit.
 */
fun newestDigit(previous: String, value: String): String {
    val digits = value.filter { it.isDigit() }
    if (digits.length <= 1) return digits
    val previousDigits = previous.filter { it.isDigit() }

    val prefix = digits.zip(previousDigits).takeWhile { (new, old) -> new == old }.size
    val maxSuffix = minOf(digits.length, previousDigits.length) - prefix
    var suffix = 0
    while (suffix < maxSuffix &&
        digits[digits.length - 1 - suffix] == previousDigits[previousDigits.length - 1 - suffix]
    ) {
        suffix++
    }

    val inserted = digits.substring(prefix, digits.length - suffix)
    return inserted.lastOrNull()?.toString() ?: digits.takeLast(1)
}
