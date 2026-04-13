package com.example.forms.ui.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.forms.domain.model.Answer
import com.example.forms.domain.model.FormPage
import com.example.forms.domain.model.Question
import com.example.forms.domain.model.ValidationResult
import com.example.forms.presentation.FormAction
import com.example.forms.ui.components.questions.ButtonGroupQuestion
import com.example.forms.ui.components.questions.MultiSelectQuestion
import com.example.forms.ui.components.questions.SingleSelectQuestion
import com.example.forms.ui.components.questions.TextFieldQuestion

@Composable
fun FormPageContainer(
    page: FormPage,
    answers: Map<String, Answer>,
    pageErrors: Map<String, ValidationResult>,
    listState: LazyListState,
    scrollToQuestionId: String?,
    onAction: (FormAction) -> Unit,
    modifier: Modifier = Modifier
) {
    LaunchedEffect(scrollToQuestionId) {
        if (scrollToQuestionId != null) {
            val index = page.questions.indexOfFirst { it.id == scrollToQuestionId }
            if (index >= 0) listState.animateScrollToItem(index)
        }
    }

    LazyColumn(
        state = listState,
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        page.title?.let { title ->
            item {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)
                )
                HorizontalDivider(modifier = Modifier.padding(bottom = 8.dp))
            }
        }

        items(page.questions, key = { it.id }) { question ->
            QuestionItem(
                question = question,
                answer = answers[question.id],
                error = pageErrors[question.id],
                onAction = onAction,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            )
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

@Composable
private fun QuestionItem(
    question: Question,
    answer: Answer?,
    error: ValidationResult?,
    onAction: (FormAction) -> Unit,
    modifier: Modifier = Modifier
) {
    when (question) {
        is Question.SingleSelect -> SingleSelectQuestion(
            question = question,
            answer = answer as? Answer.SingleSelectAnswer,
            error = error,
            onAnswerChanged = { onAction(FormAction.AnswerChanged(it)) },
            modifier = modifier
        )
        is Question.MultiSelect -> MultiSelectQuestion(
            question = question,
            answer = answer as? Answer.MultiSelectAnswer,
            error = error,
            onAnswerChanged = { onAction(FormAction.AnswerChanged(it)) },
            modifier = modifier
        )
        is Question.TextField -> TextFieldQuestion(
            question = question,
            answer = answer as? Answer.TextFieldAnswer,
            error = error,
            onAnswerChanged = { onAction(FormAction.AnswerChanged(it)) },
            modifier = modifier
        )
        is Question.ButtonGroup -> ButtonGroupQuestion(
            question = question,
            answer = answer as? Answer.ButtonGroupAnswer,
            error = error,
            onAnswerChanged = { onAction(FormAction.AnswerChanged(it)) },
            modifier = modifier
        )
    }
}
