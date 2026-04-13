package com.example.forms.ui.components.questions

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.forms.domain.model.Answer
import com.example.forms.domain.model.Question
import com.example.forms.domain.model.ValidationResult
import com.example.forms.ui.components.common.QuestionLabel
import com.example.forms.ui.components.common.ValidationMessage

@Composable
fun SingleSelectQuestion(
    question: Question.SingleSelect,
    answer: Answer.SingleSelectAnswer?,
    error: ValidationResult?,
    onAnswerChanged: (Answer) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        QuestionLabel(label = question.label, isRequired = question.isRequired)
        Spacer(modifier = Modifier.height(8.dp))
        Column(modifier = Modifier.selectableGroup()) {
            question.options.forEach { option ->
                val selected = answer?.selectedOptionId == option.id
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .selectable(
                            selected = selected,
                            onClick = {
                                val newSelection = if (question.allowDeselect && selected) null else option.id
                                onAnswerChanged(
                                    Answer.SingleSelectAnswer(
                                        questionId = question.id,
                                        selectedOptionId = newSelection
                                    )
                                )
                            },
                            role = Role.RadioButton
                        )
                        .padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(selected = selected, onClick = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = option.label,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
        ValidationMessage(result = error)
    }
}
