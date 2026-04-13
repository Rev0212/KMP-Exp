package com.example.forms.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.forms.domain.model.FormLoadSource
import com.example.forms.domain.model.FormSubmissionReceipt
import com.example.forms.presentation.FormAction
import com.example.forms.presentation.FormEvent
import com.example.forms.presentation.FormLoadState
import com.example.forms.presentation.FormViewModel
import com.example.forms.ui.screen.FormErrorScreen
import com.example.forms.ui.screen.FormLoadingScreen
import com.example.forms.ui.screen.FormScreen
import org.koin.compose.getKoin

/**
 * Public entry point for the Forms feature.
 *
 * Usage:
 * ```kotlin
 * // Remote — load form by ID from API
 * FormHost(
 *     source = FormLoadSource.Remote("onboarding-v2"),
 *     onFormSubmitted = { receipt -> /* navigate away */ }
 * )
 *
 * // Local — inject a pre-built Form object (no network call)
 * FormHost(
 *     source = FormLoadSource.Local(myForm),
 *     onFormSubmitted = { receipt -> /* navigate away */ }
 * )
 * ```
 */
@Composable
fun FormHost(
    source: FormLoadSource,
    onFormSubmitted: (FormSubmissionReceipt) -> Unit,
    modifier: Modifier = Modifier,
    onFormDismissed: (() -> Unit)? = null,
) {
    val koin = getKoin()
    val viewModel = remember(koin) { koin.get<FormViewModel>() }

    DisposableEffect(viewModel) {
        onDispose { viewModel.clear() }
    }

    var scrollToQuestionId by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(source) {
        viewModel.onAction(FormAction.LoadForm(source))
    }

    LaunchedEffect(viewModel) {
        viewModel.events.collect { event ->
            when (event) {
                is FormEvent.FormSubmittedSuccessfully -> onFormSubmitted(event.receipt)
                is FormEvent.ScrollToFirstError -> scrollToQuestionId = event.questionId
                is FormEvent.ShowError -> { /* Toast / Snackbar handled at host level if needed */ }
            }
        }
    }

    val uiState by viewModel.uiState.collectAsState()

    when (val loadState = uiState.loadState) {
        is FormLoadState.Idle,
        is FormLoadState.Loading -> FormLoadingScreen(modifier = modifier)

        is FormLoadState.Error -> FormErrorScreen(
            error = loadState.error,
            onRetry = { viewModel.onAction(FormAction.RetryLoad) },
            modifier = modifier
        )

        is FormLoadState.Success -> FormScreen(
            uiState = uiState,
            form = loadState.form,
            scrollToQuestionId = scrollToQuestionId,
            onAction = { action ->
                if (action == FormAction.NextPage || action == FormAction.SubmitForm) {
                    scrollToQuestionId = null
                }
                viewModel.onAction(action)
            },
            modifier = modifier
        )
    }
}
