package com.example.forms.domain.repository

import com.example.forms.domain.model.Answer
import com.example.forms.domain.model.Form
import com.example.forms.domain.model.FormSubmissionReceipt

interface FormRepository {
    suspend fun getForm(formId: String): Result<Form>
    suspend fun submitForm(
        formId: String,
        formVersion: Int,
        answers: List<Answer>
    ): Result<FormSubmissionReceipt>
}
