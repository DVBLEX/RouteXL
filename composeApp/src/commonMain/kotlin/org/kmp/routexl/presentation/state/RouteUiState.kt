package org.kmp.routexl.presentation.state

import org.kmp.routexl.domain.model.Route
import org.kmp.routexl.domain.model.ValidationResult

/**
 * Data class representing the UI state for the route editing screen.
 * This class holds all state required for rendering the edit route UI
 *
 * @property route the current route being edited
 * @property latitudeInput current value in the latitude input field
 * @property longitudeInput current value in the longitude input field
 * @property latitudeValidation validation result for the latitude input
 * @property longitudeValidation validation result for the longitude input
 * @property isOriginMode true when setting origin, false when adding stops
 * @property savedCoordinates list of saved coordinates for quick selection
 * @property isLoading indicates if a loading operation is in progress
 * @property errorMessage general error message to display
 */
data class RouteUiState(
    val route: Route = Route(),
    val latitudeInput: String = "",
    val longitudeInput: String = "",
    val latitudeValidation: ValidationResult = ValidationResult.Valid,
    val longitudeValidation: ValidationResult = ValidationResult.Valid,
    val isOriginMode: Boolean = false,
    val savedCoordinates: List<SavedCoordinate> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
) {
    /**
     * Returns true if both latitude and longitude inputs are valid and not empty
     */
    val canAddCoordinate: Boolean
        get() = latitudeInput.isNotBlank() && 
                longitudeInput.isNotBlank() && 
                latitudeValidation.isValid && 
                longitudeValidation.isValid
    
    /**
     * Returns the current input mode label
     */
    val inputModeLabel: String
        get() = if (isOriginMode) "Set Origin" else "Add Stop"
}

/**
 * Data class representing a saved coordinate for quick selection
 *
 * @property id unique identifier
 * @property name display name for the saved location
 * @property latitude the latitude value
 * @property longitude the longitude value
 */
data class SavedCoordinate(
    val id: String,
    val name: String,
    val latitude: Double,
    val longitude: Double
)
