package org.kmp.routexl

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel
import org.kmp.routexl.domain.model.Route
import org.kmp.routexl.presentation.screens.EditRouteContent
import org.kmp.routexl.presentation.screens.MapPreviewContent
import org.kmp.routexl.presentation.theme.RouteXLTheme
import org.kmp.routexl.presentation.viewmodel.RouteViewModel

/**
 * Sealed class representing navigation destinations within the application
 */
sealed class Screen {
    data object EditRoute : Screen()
    data class MapPreview(val route: Route) : Screen()
}

/**
 * Main application composable that serves as the entry point for the UI.
 * This composable sets up theming and handles navigation between screens using state-based approach
 */
@Composable
@Preview
fun App() {
    RouteXLTheme {
        val viewModel: RouteViewModel = koinViewModel()
        val uiState by viewModel.uiState.collectAsState()
        
        var currentScreen: Screen by remember { mutableStateOf(Screen.EditRoute) }
        
        AnimatedContent(
            targetState = currentScreen,
            transitionSpec = {
                if (targetState is Screen.MapPreview) {
                    slideInHorizontally { it } togetherWith slideOutHorizontally { -it }
                } else {
                    slideInHorizontally { -it } togetherWith slideOutHorizontally { it }
                }
            }
        ) { screen ->
            when (screen) {
                is Screen.EditRoute -> {
                    EditRouteContent(
                        uiState = uiState,
                        onLatitudeChange = viewModel::onLatitudeChanged,
                        onLongitudeChange = viewModel::onLongitudeChanged,
                        onOriginModeToggle = viewModel::toggleOriginMode,
                        onAddClick = viewModel::addCoordinate,
                        onClearClick = viewModel::clearInputs,
                        onSavedCoordinateClick = viewModel::useSavedCoordinate,
                        onRemoveStop = viewModel::removeStop,
                        onViewMapClick = { currentScreen = Screen.MapPreview(uiState.route) }
                    )
                }
                is Screen.MapPreview -> {
                    MapPreviewContent(
                        route = screen.route,
                        onBackClick = { currentScreen = Screen.EditRoute }
                    )
                }
            }
        }
    }
}
