package com.example.forms.ui.components.common

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.forms.domain.model.ValidationResult

@Composable
fun ValidationMessage(
    result: ValidationResult?,
    modifier: Modifier = Modifier
) {
    val errors = (result as? ValidationResult.Invalid)?.errors ?: emptyList()
    AnimatedVisibility(visible = errors.isNotEmpty(), modifier = modifier) {
        Text(
            text = errors.first(),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.error,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}
