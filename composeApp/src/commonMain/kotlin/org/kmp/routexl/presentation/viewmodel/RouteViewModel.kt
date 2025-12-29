package org.kmp.routexl.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.kmp.routexl.domain.model.Coordinate
import org.kmp.routexl.domain.model.Route
import org.kmp.routexl.domain.model.ValidationMessages
import org.kmp.routexl.domain.model.ValidationResult
import org.kmp.routexl.presentation.state.RouteUiState
import org.kmp.routexl.presentation.state.SavedCoordinate

/**
 * ViewModel responsible for managing the route editing state and business logic.
 * This class follows MVVM architecture pattern and uses StateFlow for reactive state management
 */
class RouteViewModel : ViewModel() {
    
    private val _uiState = MutableStateFlow(RouteUiState())
    val uiState: StateFlow<RouteUiState> = _uiState.asStateFlow()
    
    init {
        initializeSavedCoordinates()
    }
    
    /**
     * This method updates the latitude input field and performs validation
     *
     * @param value the new latitude input value
     */
    fun onLatitudeChanged(value: String) {
        val validation = validateLatitude(value)
        _uiState.update { currentState ->
            currentState.copy(
                latitudeInput = value,
                latitudeValidation = validation
            )
        }
    }
    
    /**
     * This method updates the longitude input field and performs validation
     *
     * @param value the new longitude input value
     */
    fun onLongitudeChanged(value: String) {
        val validation = validateLongitude(value)
        _uiState.update { currentState ->
            currentState.copy(
                longitudeInput = value,
                longitudeValidation = validation
            )
        }
    }
    
    /**
     * This method toggles between origin mode and stop mode
     */
    fun toggleOriginMode() {
        _uiState.update { currentState ->
            currentState.copy(isOriginMode = !currentState.isOriginMode)
        }
    }
    
    /**
     * This method sets the origin mode explicitly
     *
     * @param isOriginMode true to set origin, false to add stops
     */
    fun setOriginMode(isOriginMode: Boolean) {
        _uiState.update { currentState ->
            currentState.copy(isOriginMode = isOriginMode)
        }
    }
    
    /**
     * This method adds a new coordinate based on current input values.
     * If in origin mode it sets the origin, otherwise it adds a stop
     */
    fun addCoordinate() {
        val currentState = _uiState.value
        
        if (!currentState.canAddCoordinate) return
        
        val latitude = Coordinate.parseCoordinate(currentState.latitudeInput) ?: return
        val longitude = Coordinate.parseCoordinate(currentState.longitudeInput) ?: return
        
        viewModelScope.launch {
            if (currentState.isOriginMode) {
                setOrigin(latitude, longitude)
            } else {
                addStop(latitude, longitude)
            }
            clearInputs()
        }
    }
    
    private fun setOrigin(latitude: Double, longitude: Double) {
        val newOrigin = Coordinate(
            id = "origin",
            latitude = latitude,
            longitude = longitude,
            label = "Origin"
        )
        
        _uiState.update { currentState ->
            currentState.copy(
                route = currentState.route.updateOrigin(newOrigin),
                isOriginMode = false
            )
        }
    }
    
    private fun addStop(latitude: Double, longitude: Double) {
        val stopNumber = _uiState.value.route.stops.size + 1
        val newStop = Coordinate(
            latitude = latitude,
            longitude = longitude,
            label = "Stop $stopNumber"
        )
        
        _uiState.update { currentState ->
            currentState.copy(
                route = currentState.route.addStop(newStop)
            )
        }
    }
    
    /**
     * This method removes a stop from the route by its identifier
     *
     * @param coordinateId the ID of the coordinate to remove
     */
    fun removeStop(coordinateId: String) {
        _uiState.update { currentState ->
            currentState.copy(
                route = currentState.route.removeStop(coordinateId)
            )
        }
    }
    
    /**
     * This method clears all stops from the route
     */
    fun clearAllStops() {
        _uiState.update { currentState ->
            currentState.copy(
                route = currentState.route.clearStops()
            )
        }
    }
    
    /**
     * This method resets the route to its default state
     */
    fun resetRoute() {
        _uiState.update { currentState ->
            currentState.copy(
                route = Route(),
                latitudeInput = "",
                longitudeInput = "",
                latitudeValidation = ValidationResult.Valid,
                longitudeValidation = ValidationResult.Valid,
                isOriginMode = false
            )
        }
    }
    
    /**
     * This method populates input fields with values from a saved coordinate
     *
     * @param savedCoordinate the saved coordinate to use
     */
    fun useSavedCoordinate(savedCoordinate: SavedCoordinate) {
        _uiState.update { currentState ->
            currentState.copy(
                latitudeInput = savedCoordinate.latitude.toString(),
                longitudeInput = savedCoordinate.longitude.toString(),
                latitudeValidation = ValidationResult.Valid,
                longitudeValidation = ValidationResult.Valid
            )
        }
    }
    
    /**
     * This method clears both latitude and longitude input fields
     */
    fun clearInputs() {
        _uiState.update { currentState ->
            currentState.copy(
                latitudeInput = "",
                longitudeInput = "",
                latitudeValidation = ValidationResult.Valid,
                longitudeValidation = ValidationResult.Valid
            )
        }
    }
    
    /**
     * This method clears the current error message
     */
    fun clearError() {
        _uiState.update { currentState ->
            currentState.copy(errorMessage = null)
        }
    }
    
    private fun validateLatitude(value: String): ValidationResult {
        if (value.isBlank()) {
            return ValidationResult.Valid
        }
        
        val latitude = value.toDoubleOrNull()
            ?: return ValidationResult.Invalid(ValidationMessages.LATITUDE_INVALID_FORMAT)
        
        if (!Coordinate.isValidLatitude(latitude)) {
            return ValidationResult.Invalid(ValidationMessages.LATITUDE_OUT_OF_RANGE)
        }
        
        return ValidationResult.Valid
    }
    
    private fun validateLongitude(value: String): ValidationResult {
        if (value.isBlank()) {
            return ValidationResult.Valid
        }
        
        val longitude = value.toDoubleOrNull()
            ?: return ValidationResult.Invalid(ValidationMessages.LONGITUDE_INVALID_FORMAT)
        
        if (!Coordinate.isValidLongitude(longitude)) {
            return ValidationResult.Invalid(ValidationMessages.LONGITUDE_OUT_OF_RANGE)
        }
        
        return ValidationResult.Valid
    }
    
    private fun initializeSavedCoordinates() {
        val savedCoordinates = listOf(
            SavedCoordinate(
                id = "kyiv",
                name = "Kyiv, Ukraine",
                latitude = 50.4501,
                longitude = 30.5234
            ),
            SavedCoordinate(
                id = "lviv",
                name = "Lviv, Ukraine",
                latitude = 49.8397,
                longitude = 24.0297
            ),
            SavedCoordinate(
                id = "odesa",
                name = "Odesa, Ukraine",
                latitude = 46.4825,
                longitude = 30.7233
            ),
            SavedCoordinate(
                id = "kharkiv",
                name = "Kharkiv, Ukraine",
                latitude = 49.9935,
                longitude = 36.2304
            ),
            SavedCoordinate(
                id = "dnipro",
                name = "Dnipro, Ukraine",
                latitude = 48.4647,
                longitude = 35.0462
            )
        )
        
        _uiState.update { currentState ->
            currentState.copy(savedCoordinates = savedCoordinates)
        }
    }
}
