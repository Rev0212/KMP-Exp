package com.example.sharedforms

import androidx.compose.ui.window.ComposeUIViewController
import com.example.forms.domain.model.FormLoadSource
import com.example.forms.presentation.di.formsModule
import com.example.forms.ui.FormHost
import org.koin.compose.KoinApplication

/**
 * Call this from your existing iOS app to present a form.
 *
 * Swift (UIKit):
 *   let vc = FormsViewControllerKt.FormsViewController(
 *       formId: "onboarding-v2",
 *       baseUrl: "https://api.example.com",
 *       onSubmitted: { submissionId in ... },
 *       onDismissed: { ... }
 *   )
 *   present(vc, animated: true)
 *
 * Swift (SwiftUI):
 *   FormsView(formId: "onboarding-v2", baseUrl: "https://api.example.com")
 */
fun FormsViewController(
    formId: String,
    baseUrl: String,
    onSubmitted: (receiptId: String) -> Unit,
    onDismissed: (() -> Unit)? = null,
) = ComposeUIViewController {
    KoinApplication(application = {
        modules(formsModule(baseUrl = baseUrl, debug = false))
    }) {
        FormHost(
            source = FormLoadSource.Remote(formId),
            onFormSubmitted = { receipt -> onSubmitted(receipt.receiptId) },
            onFormDismissed = onDismissed,
        )
    }
}
