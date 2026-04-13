package com.example.sharedforms

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.forms.domain.model.Form
import com.example.forms.domain.model.FormBehavior
import com.example.forms.domain.model.FormLoadSource
import com.example.forms.domain.model.FormPage
import com.example.forms.domain.model.Question
import com.example.forms.domain.model.QuestionOption
import com.example.forms.domain.model.TextInputType
import com.example.forms.domain.model.ValidationRule
import com.example.forms.ui.FormHost

@Composable
fun App() {
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            FormHost(
                source = FormLoadSource.Local(sampleForm),
                onFormSubmitted = { receipt ->
                    println("Form submitted: ${receipt.receiptId}")
                }
            )
        }
    }
}

// ── Local test form — covers every question type across 3 pages ──────────────

private val sampleForm = Form(
    id = "local-test-form",
    version = 1,
    title = "Sample Form",
    description = "Local test form covering all question types",
    behavior = FormBehavior(
        allowBackNavigation = true,
        showProgress = true,
        nextButtonLabel = "Continue",
        previousButtonLabel = "Back",
        submitButtonLabel = "Submit"
    ),
    pages = listOf(
        // ── Page 1: Text fields ──────────────────────────────────────────────
        FormPage(
            id = "page-1",
            pageIndex = 0,
            title = "Your Details",
            questions = listOf(
                Question.TextField(
                    id = "q-name",
                    label = "Full Name",
                    isRequired = true,
                    validationRules = listOf(
                        ValidationRule.Required,
                        ValidationRule.MinLength(2)
                    ),
                    inputType = TextInputType.TEXT,
                    placeholder = "Jane Doe"
                ),
                Question.TextField(
                    id = "q-email",
                    label = "Email Address",
                    isRequired = true,
                    validationRules = listOf(
                        ValidationRule.Required,
                        ValidationRule.EmailFormat
                    ),
                    inputType = TextInputType.EMAIL,
                    placeholder = "jane@example.com"
                ),
                Question.TextField(
                    id = "q-phone",
                    label = "Phone Number",
                    isRequired = false,
                    validationRules = listOf(ValidationRule.PhoneFormat),
                    inputType = TextInputType.PHONE,
                    placeholder = "+1 555 000 0000"
                )
            )
        ),

        // ── Page 2: Single-select and Multi-select ───────────────────────────
        FormPage(
            id = "page-2",
            pageIndex = 1,
            title = "Preferences",
            questions = listOf(
                Question.SingleSelect(
                    id = "q-language",
                    label = "Preferred Language",
                    isRequired = true,
                    validationRules = listOf(ValidationRule.Required),
                    options = listOf(
                        QuestionOption(id = "lang-en", label = "English",  value = "en"),
                        QuestionOption(id = "lang-es", label = "Spanish",  value = "es"),
                        QuestionOption(id = "lang-fr", label = "French",   value = "fr"),
                        QuestionOption(id = "lang-de", label = "German",   value = "de")
                    ),
                    allowDeselect = true
                ),
                Question.MultiSelect(
                    id = "q-interests",
                    label = "Interests (pick up to 3)",
                    isRequired = true,
                    validationRules = listOf(
                        ValidationRule.Required,
                        ValidationRule.MinSelections(1),
                        ValidationRule.MaxSelections(3)
                    ),
                    options = listOf(
                        QuestionOption(id = "int-tech",     label = "Technology",  value = "tech"),
                        QuestionOption(id = "int-sports",   label = "Sports",      value = "sports"),
                        QuestionOption(id = "int-music",    label = "Music",       value = "music"),
                        QuestionOption(id = "int-travel",   label = "Travel",      value = "travel"),
                        QuestionOption(id = "int-cooking",  label = "Cooking",     value = "cooking")
                    ),
                    minSelections = 1,
                    maxSelections = 3
                )
            )
        ),

        // ── Page 3: Button group ─────────────────────────────────────────────
        FormPage(
            id = "page-3",
            pageIndex = 2,
            title = "Notifications",
            questions = listOf(
                Question.ButtonGroup(
                    id = "q-notify",
                    label = "How should we notify you?",
                    isRequired = true,
                    validationRules = listOf(ValidationRule.Required),
                    options = listOf(
                        QuestionOption(id = "notify-email", label = "Email",       value = "email"),
                        QuestionOption(id = "notify-sms",   label = "SMS",         value = "sms"),
                        QuestionOption(id = "notify-push",  label = "Push",        value = "push"),
                        QuestionOption(id = "notify-none",  label = "None",        value = "none")
                    ),
                    allowMultiple = false
                ),
                Question.ButtonGroup(
                    id = "q-frequency",
                    label = "Notification Frequency (select all that apply)",
                    isRequired = false,
                    validationRules = emptyList(),
                    options = listOf(
                        QuestionOption(id = "freq-daily",   label = "Daily",       value = "daily"),
                        QuestionOption(id = "freq-weekly",  label = "Weekly",      value = "weekly"),
                        QuestionOption(id = "freq-monthly", label = "Monthly",     value = "monthly")
                    ),
                    allowMultiple = true
                )
            )
        )
    )
)
