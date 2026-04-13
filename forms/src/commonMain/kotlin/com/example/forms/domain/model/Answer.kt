package com.example.forms.domain.model

sealed class Answer(open val questionId: String) {
    data class SingleSelectAnswer(
        override val questionId: String,
        val selectedOptionId: String?
    ) : Answer(questionId)

    data class MultiSelectAnswer(
        override val questionId: String,
        val selectedOptionIds: Set<String>
    ) : Answer(questionId)

    data class TextFieldAnswer(
        override val questionId: String,
        val text: String
    ) : Answer(questionId)

    data class ButtonGroupAnswer(
        override val questionId: String,
        val selectedOptionIds: Set<String>
    ) : Answer(questionId)
}
