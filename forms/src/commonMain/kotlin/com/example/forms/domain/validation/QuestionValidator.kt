package com.example.forms.domain.validation

import com.example.forms.domain.model.Answer
import com.example.forms.domain.model.Question
import com.example.forms.domain.model.ValidationResult
import com.example.forms.domain.model.ValidationRule

object QuestionValidator {

    fun validate(question: Question, answer: Answer?): ValidationResult {
        val errors = mutableListOf<String>()

        val isEmpty = when (answer) {
            is Answer.SingleSelectAnswer -> answer.selectedOptionId == null
            is Answer.MultiSelectAnswer -> answer.selectedOptionIds.isEmpty()
            is Answer.TextFieldAnswer -> answer.text.isBlank()
            is Answer.ButtonGroupAnswer -> answer.selectedOptionIds.isEmpty()
            null -> true
        }

        if (question.isRequired && isEmpty) {
            errors.add("This field is required")
        }

        if (!isEmpty && answer != null) {
            for (rule in question.validationRules) {
                when (rule) {
                    is ValidationRule.Required -> Unit // handled above via isRequired flag
                    is ValidationRule.MinLength -> {
                        if (answer is Answer.TextFieldAnswer && answer.text.length < rule.min) {
                            errors.add("Minimum ${rule.min} characters required")
                        }
                    }
                    is ValidationRule.MaxLength -> {
                        if (answer is Answer.TextFieldAnswer && answer.text.length > rule.max) {
                            errors.add("Maximum ${rule.max} characters allowed")
                        }
                    }
                    is ValidationRule.EmailFormat -> {
                        if (answer is Answer.TextFieldAnswer && !isValidEmail(answer.text)) {
                            errors.add("Please enter a valid email address")
                        }
                    }
                    is ValidationRule.PhoneFormat -> {
                        if (answer is Answer.TextFieldAnswer && !isValidPhone(answer.text)) {
                            errors.add("Please enter a valid phone number")
                        }
                    }
                    is ValidationRule.MinSelections -> {
                        val count = selectionCount(answer)
                        if (count < rule.min) {
                            errors.add("Please select at least ${rule.min} option(s)")
                        }
                    }
                    is ValidationRule.MaxSelections -> {
                        val count = selectionCount(answer)
                        if (count > rule.max) {
                            errors.add("Please select at most ${rule.max} option(s)")
                        }
                    }
                }
            }
        }

        return if (errors.isEmpty()) ValidationResult.Valid else ValidationResult.Invalid(errors)
    }

    private fun selectionCount(answer: Answer): Int = when (answer) {
        is Answer.MultiSelectAnswer -> answer.selectedOptionIds.size
        is Answer.ButtonGroupAnswer -> answer.selectedOptionIds.size
        else -> 0
    }

    private fun isValidEmail(email: String): Boolean =
        Regex("^[a-zA-Z0-9._%+\\-]+@[a-zA-Z0-9.\\-]+\\.[a-zA-Z]{2,}$").matches(email)

    private fun isValidPhone(phone: String): Boolean =
        Regex("^[+]?[0-9\\s\\-()\\.]{7,20}$").matches(phone)
}
