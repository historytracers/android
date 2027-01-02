// SPDX-License-Identifier: GPL-3.0-or-later
package com.historytracers.app.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.historytracers.app.ui.LocalUiStrings
import com.historytracers.common.SMGameContent

/**
 * The Yes/No buttons and the result message of a lesson question, shared by every class.
 *
 * [onAnswered] receives the points to award, once per visit: the screen's full score for a correct
 * answer, and half of it for a wrong one (at least 1, because the message promises a point).
 * Pass [wrongAnswerMessage] only when a question needs its own explanation.
 */
@Composable
fun AnswerSection(
    content: SMGameContent,
    onAnswered: (Int) -> Unit,
    wrongAnswerMessage: String = LocalUiStrings.current.common.wrongAnswerMessage
) {
    YesNoQuestion(
        correctAnswer = content.answer?.toString().equals("yes", ignoreCase = true),
        onAnswered = { isCorrect ->
            onAnswered(if (isCorrect) content.score else maxOf(content.score / 2, 1))
        },
        wrongAnswerMessage = wrongAnswerMessage
    )
}

/**
 * The same buttons and messages for a question that does not come from a lesson JSON.
 * [correctAnswer] is true when the right answer is "Yes"; [onAnswered] is called once per visit.
 */
@Composable
fun YesNoQuestion(
    correctAnswer: Boolean,
    onAnswered: (isCorrect: Boolean) -> Unit,
    wrongAnswerMessage: String = LocalUiStrings.current.common.wrongAnswerMessage
) {
    val common = LocalUiStrings.current.common
    var selected by remember { mutableStateOf<Boolean?>(null) }

    fun submit(answer: Boolean) {
        if (selected != null) return
        selected = answer
        onAnswered(answer == correctAnswer)
    }

    Spacer(Modifier.height(16.dp))

    val answer = selected
    if (answer == null) {
        val green = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF4CAF50),
            contentColor = Color.White
        )
        Row(
            modifier = Modifier.keepButtonsWhole(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(onClick = { submit(true) }, colors = green) { Text(common.yes) }
            Button(onClick = { submit(false) }, colors = green) { Text(common.no) }
        }
    } else {
        val isCorrect = answer == correctAnswer
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            Text(
                text = if (isCorrect) "\uD83C\uDF89 ${common.correct} \uD83C\uDF89" else wrongAnswerMessage,
                color = if (isCorrect) GameSuccessColor else MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            if (isCorrect) {
                Spacer(Modifier.height(4.dp))
                Text(
                    text = common.scoreDoubledMessage,
                    color = GameSuccessColor,
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
