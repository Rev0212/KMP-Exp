package com.example.forms.domain.usecase

import com.example.forms.domain.model.Answer
import com.example.forms.domain.model.FormPage
import com.example.forms.domain.model.ValidationResult
import com.example.forms.domain.validation.QuestionValidator

class ValidatePageUseCase {
    operator fun invoke(
        page: FormPage,
        answers: Map<String, Answer>
    ): Map<String, ValidationResult> {
        return page.questions.associate { question ->
            question.id to QuestionValidator.validate(question, answers[question.id])
        }
    }
}
