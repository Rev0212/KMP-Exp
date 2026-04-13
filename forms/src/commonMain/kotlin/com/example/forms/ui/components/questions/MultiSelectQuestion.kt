package com.example.forms.ui.components.questions

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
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
fun MultiSelectQuestion(
    question: Question.MultiSelect,
    answer: Answer.MultiSelectAnswer?,
    error: ValidationResult?,
    onAnswerChanged: (Answer) -> Unit,
    modifier: Modifier = Modifier
) {
    val selectedIds = answer?.selectedOptionIds ?: emptySet()

    Column(modifier = modifier.fillMaxWidth()) {
        QuestionLabel(label = question.label, isRequired = question.isRequired)
        Spacer(modifier = Modifier.height(8.dp))
        question.options.forEach { option ->
            val checked = option.id in selectedIds
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .toggleable(
                        value = checked,
                        onValueChange = { isChecked ->
                            val updated = if (isChecked) {
                                selectedIds + option.id
                            } else {
                                selectedIds - option.id
                            }
                            onAnswerChanged(
                                Answer.MultiSelectAnswer(
                                    questionId = question.id,
                                    selectedOptionIds = updated
                                )
                            )
                        },
                        role = Role.Checkbox
                    )
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(checked = checked, onCheckedChange = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = option.label,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
        ValidationMessage(result = error)
    }
}
