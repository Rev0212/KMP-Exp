package com.example.forms.presentation

import com.example.forms.domain.model.Answer
import com.example.forms.domain.model.Form
import com.example.forms.domain.model.FormError
import com.example.forms.domain.model.FormSubmissionReceipt
import com.example.forms.domain.model.ValidationResult

data class FormUiState(
    val loadState: FormLoadState = FormLoadState.Idle,
    val form: Form? = null,
    val currentPageIndex: Int = 0,
    val totalPages: Int = 0,
    val answers: Map<String, Answer> = emptyMap(),
    val pageErrors: Map<String, ValidationResult> = emptyMap(),
    val isSubmitting: Boolean = false,
    val submitState: SubmitState = SubmitState.Idle
) {
    val canNavigateBack: Boolean
        get() = currentPageIndex > 0 && (form?.behavior?.allowBackNavigation ?: true)

    val isLastPage: Boolean
        get() = totalPages > 0 && currentPageIndex == totalPages - 1

    val showProgress: Boolean
        get() = form?.behavior?.showProgress ?: true

    val nextButtonLabel: String
        get() = form?.behavior?.nextButtonLabel ?: "Next"

    val previousButtonLabel: String
        get() = form?.behavior?.previousButtonLabel ?: "Back"

    val submitButtonLabel: String
        get() = form?.behavior?.submitButtonLabel ?: "Submit"
}

sealed class FormLoadState {
    object Idle : FormLoadState()
    object Loading : FormLoadState()
    data class Success(val form: Form) : FormLoadState()
    data class Error(val error: FormError) : FormLoadState()
}

sealed class SubmitState {
    object Idle : SubmitState()
    object Submitting : SubmitState()
    data class Success(val receipt: FormSubmissionReceipt) : SubmitState()
    data class Error(val error: FormError) : SubmitState()
}
