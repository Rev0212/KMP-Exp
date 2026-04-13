package com.example.forms.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.forms.presentation.FormAction
import com.example.forms.presentation.FormUiState

@Composable
fun FormNavigationBar(
    uiState: FormUiState,
    onAction: (FormAction) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (uiState.canNavigateBack) {
            OutlinedButton(onClick = { onAction(FormAction.PreviousPage) }) {
                Text(uiState.previousButtonLabel)
            }
        } else {
            Spacer(modifier = Modifier.weight(1f))
        }

        if (uiState.isLastPage) {
            Button(
                onClick = { onAction(FormAction.SubmitForm) },
                enabled = !uiState.isSubmitting
            ) {
                if (uiState.isSubmitting) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(18.dp),
                        strokeWidth = 2.dp
                    )
                } else {
                    Text(uiState.submitButtonLabel)
                }
            }
        } else {
            Button(onClick = { onAction(FormAction.NextPage) }) {
                Text(uiState.nextButtonLabel)
            }
        }
    }
}
