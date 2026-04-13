package com.example.forms.data.mapper

import com.example.forms.data.remote.dto.AnswerDto
import com.example.forms.domain.model.Answer

object AnswerMapper {
    fun Answer.toDto(): AnswerDto = when (this) {
        is Answer.SingleSelectAnswer -> AnswerDto(
            questionId = questionId,
            type = "SINGLE_SELECT",
            selectedOptionId = selectedOptionId
        )
        is Answer.MultiSelectAnswer -> AnswerDto(
            questionId = questionId,
            type = "MULTI_SELECT",
            selectedOptionIds = selectedOptionIds.toList()
        )
        is Answer.TextFieldAnswer -> AnswerDto(
            questionId = questionId,
            type = "TEXT_FIELD",
            value = text
        )
        is Answer.ButtonGroupAnswer -> AnswerDto(
            questionId = questionId,
            type = "BUTTON_GROUP",
            selectedOptionIds = selectedOptionIds.toList()
        )
    }
}
