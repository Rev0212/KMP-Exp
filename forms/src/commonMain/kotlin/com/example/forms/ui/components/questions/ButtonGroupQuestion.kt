package com.example.forms.ui.components.questions

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.forms.domain.model.Answer
import com.example.forms.domain.model.Question
import com.example.forms.domain.model.ValidationResult
import com.example.forms.ui.components.common.QuestionLabel
import com.example.forms.ui.components.common.ValidationMessage

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ButtonGroupQuestion(
    question: Question.ButtonGroup,
    answer: Answer.ButtonGroupAnswer?,
    error: ValidationResult?,
    onAnswerChanged: (Answer) -> Unit,
    modifier: Modifier = Modifier
) {
    val selectedIds = answer?.selectedOptionIds ?: emptySet()

    Column(modifier = modifier.fillMaxWidth()) {
        QuestionLabel(label = question.label, isRequired = question.isRequired)
        Spacer(modifier = Modifier.height(8.dp))
        FlowRow(modifier = Modifier.fillMaxWidth()) {
            question.options.forEach { option ->
                val selected = option.id in selectedIds
                FilterChip(
                    selected = selected,
                    onClick = {
                        val updated = if (question.allowMultiple) {
                            if (selected) selectedIds - option.id else selectedIds + option.id
                        } else {
                            if (selected) emptySet() else setOf(option.id)
                        }
                        onAnswerChanged(
                            Answer.ButtonGroupAnswer(
                                questionId = question.id,
                                selectedOptionIds = updated
                            )
                        )
                    },
                    label = { Text(option.label) },
                    modifier = Modifier.padding(end = 8.dp, bottom = 4.dp)
                )
            }
        }
        ValidationMessage(result = error)
    }
}
