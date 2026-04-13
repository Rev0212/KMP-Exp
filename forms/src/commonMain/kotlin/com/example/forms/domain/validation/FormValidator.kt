package com.example.forms.domain.validation

import com.example.forms.domain.model.Answer
import com.example.forms.domain.model.Form
import com.example.forms.domain.model.ValidationResult

object FormValidator {
    fun validate(form: Form, answers: Map<String, Answer>): Map<String, ValidationResult> {
        return form.pages
            .flatMap { page -> page.questions }
            .associate { question ->
                question.id to QuestionValidator.validate(question, answers[question.id])
            }
    }

    fun hasErrors(results: Map<String, ValidationResult>): Boolean =
        results.values.any { it is ValidationResult.Invalid }
}
