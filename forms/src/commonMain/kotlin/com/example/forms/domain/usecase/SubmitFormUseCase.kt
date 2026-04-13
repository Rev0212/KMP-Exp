package com.example.forms.domain.usecase

import com.example.forms.domain.model.Answer
import com.example.forms.domain.model.Form
import com.example.forms.domain.model.FormSubmissionReceipt
import com.example.forms.domain.repository.FormRepository

class SubmitFormUseCase(private val repository: FormRepository) {
    suspend operator fun invoke(form: Form, answers: List<Answer>): Result<FormSubmissionReceipt> {
        return repository.submitForm(form.id, form.version, answers)
    }
}
