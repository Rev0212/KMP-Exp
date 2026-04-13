package com.example.forms.presentation

import com.example.forms.domain.model.Answer
import com.example.forms.domain.model.FormLoadSource

sealed class FormAction {
    data class LoadForm(val source: FormLoadSource) : FormAction()
    data class AnswerChanged(val answer: Answer) : FormAction()
    object NextPage : FormAction()
    object PreviousPage : FormAction()
    object SubmitForm : FormAction()
    object RetryLoad : FormAction()
}
