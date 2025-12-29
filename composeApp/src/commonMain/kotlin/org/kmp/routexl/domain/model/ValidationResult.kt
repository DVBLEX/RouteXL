package org.kmp.routexl.domain.model

/**
 * Sealed class representing the result of a coordinate validation operation.
 * Can be either Valid or Invalid with an error message
 */
sealed class ValidationResult {
    /**
     * Represents a successful validation
     */
    data object Valid : ValidationResult()
    
    /**
     * Represents a failed validation with an error message
     *
     * @property message description of the validation error
     */
    data class Invalid(val message: String) : ValidationResult()
    
    /**
     * Returns true if the validation was successful
     */
    val isValid: Boolean
        get() = this is Valid
    
    /**
     * Returns the error message if validation failed, null otherwise
     */
    val errorMessage: String?
        get() = (this as? Invalid)?.message
}

/**
 * Object containing predefined error messages for coordinate validation
 */
object ValidationMessages {
    const val LATITUDE_EMPTY = "Latitude is required"
    const val LONGITUDE_EMPTY = "Longitude is required"
    const val LATITUDE_INVALID_FORMAT = "Invalid latitude format. Enter a number."
    const val LONGITUDE_INVALID_FORMAT = "Invalid longitude format. Enter a number."
    const val LATITUDE_OUT_OF_RANGE = "Latitude must be between -90 and 90"
    const val LONGITUDE_OUT_OF_RANGE = "Longitude must be between -180 and 180"
}
