package org.kmp.routexl.domain.model

import kotlin.math.pow
import kotlin.math.round
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

/**
 * Data class representing a geographic coordinate with latitude and longitude values.
 * This class provides validation methods and formatting utilities for coordinate handling
 *
 * @property id unique identifier for the coordinate
 * @property latitude the latitude value, must be between -90.0 and 90.0
 * @property longitude the longitude value, must be between -180.0 and 180.0
 * @property label optional display label for the coordinate
 */
data class Coordinate @OptIn(ExperimentalUuidApi::class) constructor(
    val id: String = Uuid.random().toString(),
    val latitude: Double,
    val longitude: Double,
    val label: String? = null
) {
    companion object {
        /**
         * This method validates if the given latitude value is within valid geographic range
         *
         * @param latitude the latitude value to validate
         * @return true if latitude is between -90.0 and 90.0, false otherwise
         */
        fun isValidLatitude(latitude: Double): Boolean = 
            latitude in -90.0..90.0

        /**
         * This method validates if the given longitude value is within valid geographic range
         *
         * @param longitude the longitude value to validate
         * @return true if longitude is between -180.0 and 180.0, false otherwise
         */
        fun isValidLongitude(longitude: Double): Boolean = 
            longitude in -180.0..180.0

        /**
         * This method validates both latitude and longitude values
         *
         * @param latitude the latitude value to validate
         * @param longitude the longitude value to validate
         * @return true if both values are within valid ranges, false otherwise
         */
        fun isValid(latitude: Double, longitude: Double): Boolean =
            isValidLatitude(latitude) && isValidLongitude(longitude)
        
        /**
         * This method attempts to parse a string to a Double coordinate value
         *
         * @param value the string to parse
         * @return parsed Double value or null if parsing fails
         */
        fun parseCoordinate(value: String): Double? =
            value.trim().toDoubleOrNull()
        
        /**
         * Default origin coordinate set to Kyiv, Ukraine
         */
        val DEFAULT_ORIGIN = Coordinate(
            id = "origin",
            latitude = 50.4501,
            longitude = 30.5234,
            label = "Origin"
        )
    }
    
    /**
     * Returns true if this coordinate has valid latitude and longitude values
     */
    val isValid: Boolean
        get() = isValid(latitude, longitude)
    
    /**
     * Returns a formatted string representation of the coordinate
     */
    val formattedString: String
        get() = "${latitude.format(6)}, ${longitude.format(6)}"
}

/**
 * Extension function to format Double with specified number of decimal places
 *
 * @param decimals number of decimal places to include
 * @return formatted string representation
 */
private fun Double.format(decimals: Int): String {
    val factor = 10.0.pow(decimals)
    return (round(this * factor) / factor).toString()
}
