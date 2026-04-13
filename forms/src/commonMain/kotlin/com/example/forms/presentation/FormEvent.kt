package com.example.forms.presentation

import com.example.forms.domain.model.FormSubmissionReceipt

sealed class FormEvent {
    data class FormSubmittedSuccessfully(val receipt: FormSubmissionReceipt) : FormEvent()
    data class ShowError(val message: String) : FormEvent()
    data class ScrollToFirstError(val questionId: String) : FormEvent()
}
