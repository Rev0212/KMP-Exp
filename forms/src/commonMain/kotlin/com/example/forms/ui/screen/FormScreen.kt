package com.example.forms.ui.screen

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.forms.domain.model.Form
import com.example.forms.presentation.FormAction
import com.example.forms.presentation.FormUiState
import com.example.forms.ui.components.FormNavigationBar
import com.example.forms.ui.components.FormPageContainer
import com.example.forms.ui.components.FormProgressIndicator

@Composable
fun FormScreen(
    uiState: FormUiState,
    form: Form,
    scrollToQuestionId: String?,
    onAction: (FormAction) -> Unit,
    modifier: Modifier = Modifier
) {
    val currentPage = form.pages.getOrNull(uiState.currentPageIndex)
    val listState = rememberLazyListState()
    var lastScrollTarget by remember { mutableStateOf<String?>(null) }

    val effectiveScrollTarget = if (scrollToQuestionId != lastScrollTarget) {
        lastScrollTarget = scrollToQuestionId
        scrollToQuestionId
    } else null

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            if (uiState.showProgress) {
                FormProgressIndicator(
                    currentPage = uiState.currentPageIndex,
                    totalPages = uiState.totalPages
                )
            }
        },
        bottomBar = {
            FormNavigationBar(
                uiState = uiState,
                onAction = onAction
            )
        }
    ) { innerPadding ->
        if (currentPage != null) {
            FormPageContainer(
                page = currentPage,
                answers = uiState.answers,
                pageErrors = uiState.pageErrors,
                listState = listState,
                scrollToQuestionId = effectiveScrollTarget,
                onAction = onAction,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )
        }
    }
}
