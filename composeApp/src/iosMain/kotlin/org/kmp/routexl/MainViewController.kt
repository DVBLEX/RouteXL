package org.kmp.routexl

import androidx.compose.ui.window.ComposeUIViewController
import org.kmp.routexl.di.initKoin

/**
 * Creates the main UIViewController for the iOS application.
 * This function initializes Koin dependency injection before creating the Compose UI
 *
 * @return UIViewController hosting the Compose application
 */
fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) { 
    App() 
}
