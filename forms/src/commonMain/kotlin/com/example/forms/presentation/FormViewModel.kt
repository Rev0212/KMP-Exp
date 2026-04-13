package com.example.forms.presentation

import com.example.forms.domain.model.Answer
import com.example.forms.domain.model.FormError
import com.example.forms.domain.model.FormException
import com.example.forms.domain.model.FormLoadSource
import com.example.forms.domain.model.ValidationResult
import com.example.forms.domain.usecase.GetFormUseCase
import com.example.forms.domain.usecase.SubmitFormUseCase
import com.example.forms.domain.usecase.ValidatePageUseCase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FormViewModel(
    private val getFormUseCase: GetFormUseCase,
    private val submitFormUseCase: SubmitFormUseCase,
    private val validatePageUseCase: ValidatePageUseCase
) {
    // Plain coroutine scope — no Android ViewModel dependency.
    // FormHost calls clear() via DisposableEffect when it leaves composition.
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)

    private val _uiState = MutableStateFlow(FormUiState())
    val uiState: StateFlow<FormUiState> = _uiState.asStateFlow()

    private val _events = Channel<FormEvent>(Channel.BUFFERED)
    val events: Flow<FormEvent> = _events.receiveAsFlow()

    private var lastLoadSource: FormLoadSource? = null

    fun onAction(action: FormAction) {
        when (action) {
            is FormAction.LoadForm -> loadForm(action.source)
            is FormAction.AnswerChanged -> updateAnswer(action.answer)
            FormAction.NextPage -> navigateNext()
            FormAction.PreviousPage -> navigatePrevious()
            FormAction.SubmitForm -> submitForm()
            FormAction.RetryLoad -> lastLoadSource?.let { loadForm(it) }
        }
    }

    private fun loadForm(source: FormLoadSource) {
        lastLoadSource = source
        _uiState.update { it.copy(loadState = FormLoadState.Loading) }
        scope.launch {
            getFormUseCase(source)
                .onSuccess { form ->
                    _uiState.update {
                        it.copy(
                            loadState = FormLoadState.Success(form),
                            form = form,
                            totalPages = form.pages.size,
                            currentPageIndex = 0,
                            answers = emptyMap(),
                            pageErrors = emptyMap(),
                            submitState = SubmitState.Idle
                        )
                    }
                }
                .onFailure { throwable ->
                    val error = (throwable as? FormException)?.error
                        ?: FormError.Unknown(throwable.message ?: "Unknown error")
                    _uiState.update { it.copy(loadState = FormLoadState.Error(error)) }
                }
        }
    }

    private fun updateAnswer(answer: Answer) {
        _uiState.update { state ->
            state.copy(
                answers = state.answers + (answer.questionId to answer),
                pageErrors = state.pageErrors - answer.questionId
            )
        }
    }

    private fun navigateNext() {
        val state = _uiState.value
        val form = state.form ?: return
        val currentPage = form.pages.getOrNull(state.currentPageIndex) ?: return

        val validationResults = validatePageUseCase(currentPage, state.answers)
        val hasErrors = validationResults.values.any { it is ValidationResult.Invalid }

        if (hasErrors) {
            _uiState.update { it.copy(pageErrors = validationResults) }
            emitScrollToFirstError(validationResults)
        } else if (state.currentPageIndex < state.totalPages - 1) {
            _uiState.update {
                it.copy(
                    currentPageIndex = it.currentPageIndex + 1,
                    pageErrors = emptyMap()
                )
            }
        }
    }

    private fun navigatePrevious() {
        val state = _uiState.value
        if (!state.canNavigateBack) return
        _uiState.update {
            it.copy(
                currentPageIndex = it.currentPageIndex - 1,
                pageErrors = emptyMap()
            )
        }
    }

    private fun submitForm() {
        val state = _uiState.value
        val form = state.form ?: return
        val currentPage = form.pages.getOrNull(state.currentPageIndex) ?: return

        val validationResults = validatePageUseCase(currentPage, state.answers)
        val hasErrors = validationResults.values.any { it is ValidationResult.Invalid }

        if (hasErrors) {
            _uiState.update { it.copy(pageErrors = validationResults) }
            emitScrollToFirstError(validationResults)
            return
        }

        _uiState.update { it.copy(isSubmitting = true, submitState = SubmitState.Submitting) }
        scope.launch {
            submitFormUseCase(form, state.answers.values.toList())
                .onSuccess { receipt ->
                    _uiState.update {
                        it.copy(
                            isSubmitting = false,
                            submitState = SubmitState.Success(receipt)
                        )
                    }
                    _events.send(FormEvent.FormSubmittedSuccessfully(receipt))
                }
                .onFailure { throwable ->
                    val error = (throwable as? FormException)?.error
                        ?: FormError.Unknown(throwable.message ?: "Submit failed")
                    _uiState.update {
                        it.copy(
                            isSubmitting = false,
                            submitState = SubmitState.Error(error)
                        )
                    }
                    _events.send(FormEvent.ShowError(error.toString()))
                }
        }
    }

    private fun emitScrollToFirstError(validationResults: Map<String, ValidationResult>) {
        val firstErrorId = validationResults.entries
            .firstOrNull { it.value is ValidationResult.Invalid }?.key ?: return
        scope.launch {
            _events.send(FormEvent.ScrollToFirstError(firstErrorId))
        }
    }

    /** Cancels all in-flight coroutines. Called by FormHost's DisposableEffect on disposal. */
    fun clear() = scope.cancel()
}
