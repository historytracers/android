// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui

data class AppCommonStrings(
    val home: String, val settings: String, val menu: String, val back: String,
    val open: String, val error: String, val language: String,
    val breakTime: String, val breakTimeDesc: String, val minutes: String,
    val all: String, val exercises: String, val yes: String, val no: String,
    val correct: String, val incorrect: String, val retry: String,
    // Results of the Yes/No questions, shown by components/AnswerSection.kt.
    val wrongAnswerMessage: String, val scoreDoubledMessage: String,
    val tryAgain: String, val score: String,
    val step: String, val previous: String, val next: String, val jump: String,
    val selectLevel: String, val answer: String, val unknown: String,
    val copyUrl: String, val goToUrl: String,
    val close: String, val streak: String, val days: String,
    val breakReminderTitle: String, val breakMessage: String, val imBack: String,
    val evaluateOn: String, val reminder: String,
    val reminderTime: String, val reminderTitle: String, val reminderMessage: String,
    val ok: String, val cancel: String, val selectTime: String,
    val previousMonth: String, val nextMonth: String, val skinColor: String,
    val value: String, val reset: String, val resetDesc: String,
    val write: String, val level: String, val levelComplete: String,
    val levelCompleteMax: String, val resetHint: String,
    val nextLevel: String,
    val unsupportedContentType: String,
    val levelPrefix: String, val valuePrefix: String,
    val stepPrefix: String, val newExercise: String,
    val nextStep: String, val nextExercise: String, val number: String, val auto: String, val stop: String,
    val complete: String,
    val sources: String,
    val originalText: String,
    val imageOfflineMessage: String,
    val audio: String,
    val audioOfflineMessage: String,
    val audioErrorMessage: String,
    // One-time explanation shown next to the speaker button the first time it appears.
    val audioHint: String,
    // One-time explanation shown below the top-bar back arrow the first time it appears.
    val backHint: String,
    val gotIt: String,
    val resetClasses: String,
    val resetClassesMessage: String,
    val calendar: String,
    /** Month names used inside dates, January first (Gregorian and Hispanic calendars). */
    val dateMonths: List<String>,
    /** Day, month name and year, e.g. "18 October 2016". */
    val dateFormat: String,
    /** Same as [dateFormat], for a calendar whose months have only a number (Chinese). */
    val dateNumberedMonthFormat: String,
    val dateLeapMonth: String,
    val dateJulianDays: String,
    val bce: String,
)
