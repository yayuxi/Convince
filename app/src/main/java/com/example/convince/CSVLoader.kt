package com.example.convince

import android.content.Context

data class DebateQuestion(
    val question: String,
    val choices: List<String>
)

fun loadQuestions(context: Context): List<DebateQuestion> {
    val questions = mutableListOf<DebateQuestion>()

    try {
        context.assets.open("questions.csv").bufferedReader().useLines { lines ->
            lines.forEachIndexed { index, line ->
                // Skip header row
                if (index == 0) return@forEachIndexed

                val parts = line.split(",").map { it.trim() }

                if (parts.size >= 2) {
                    val questionText = parts[0]
                    val choices = parts.drop(1)

                    if (choices.size >= 2) {
                        questions.add(DebateQuestion(questionText, choices))
                    }
                }
            }
        }
    } catch (e: Exception) {
        e.printStackTrace()
    }

    return questions
}

fun generatePrompt(question: DebateQuestion): String {
    return question.question + "\n\n " + question.choices.joinToString("\n")
}
