package com.example.forms.ui.components.questions

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.forms.domain.model.Answer
import com.example.forms.domain.model.Question
import com.example.forms.domain.model.TextInputType
import com.example.forms.domain.model.ValidationResult
import com.example.forms.ui.components.common.QuestionLabel
import com.example.forms.ui.components.common.ValidationMessage

@Composable
fun TextFieldQuestion(
    question: Question.TextField,
    answer: Answer.TextFieldAnswer?,
    error: ValidationResult?,
    onAnswerChanged: (Answer) -> Unit,
    modifier: Modifier = Modifier
) {
    val text = answer?.text ?: ""
    val isError = error is ValidationResult.Invalid

    Column(modifier = modifier.fillMaxWidth()) {
        QuestionLabel(label = question.label, isRequired = question.isRequired)
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = text,
            onValueChange = { newValue ->
                onAnswerChanged(
                    Answer.TextFieldAnswer(
                        questionId = question.id,
                        text = newValue
                    )
                )
            },
            modifier = Modifier.fillMaxWidth(),
            placeholder = question.placeholder?.let { { Text(it) } },
            isError = isError,
            singleLine = question.inputType != TextInputType.TEXT,
            keyboardOptions = KeyboardOptions(keyboardType = question.inputType.toKeyboardType()),
            supportingText = if (question.maxLength != null) {
                { Text("${text.length} / ${question.maxLength}") }
            } else null
        )
        ValidationMessage(result = error)
    }
}

private fun TextInputType.toKeyboardType(): KeyboardType = when (this) {
    TextInputType.TEXT -> KeyboardType.Text
    TextInputType.EMAIL -> KeyboardType.Email
    TextInputType.PHONE -> KeyboardType.Phone
    TextInputType.NUMBER -> KeyboardType.Number
    TextInputType.NUMERIC_DECIMAL -> KeyboardType.Decimal
}
