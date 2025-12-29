package org.kmp.routexl.domain.model

/**
 * Data class representing a route consisting of an origin point and multiple stops.
 * This class provides methods for route manipulation such as adding, removing stops and updating origin
 *
 * @property origin the starting point of the route
 * @property stops list of coordinate stops along the route
 */
data class Route(
    val origin: Coordinate = Coordinate.DEFAULT_ORIGIN,
    val stops: List<Coordinate> = emptyList()
) {
    /**
     * Returns all coordinates in the route including origin and all stops
     */
    val allCoordinates: List<Coordinate>
        get() = listOf(origin) + stops
    
    /**
     * Returns the total number of points in the route including origin
     */
    val totalPoints: Int
        get() = 1 + stops.size
    
    /**
     * Returns true if the route contains at least one stop
     */
    val hasStops: Boolean
        get() = stops.isNotEmpty()
    
    /**
     * This method adds a new stop to the route
     *
     * @param coordinate the coordinate to add as a stop
     * @return new Route instance with the added stop
     */
    fun addStop(coordinate: Coordinate): Route =
        copy(stops = stops + coordinate)
    
    /**
     * This method removes a stop from the route by its identifier
     *
     * @param coordinateId the ID of the coordinate to remove
     * @return new Route instance without the specified stop
     */
    fun removeStop(coordinateId: String): Route =
        copy(stops = stops.filter { it.id != coordinateId })
    
    /**
     * This method updates the origin of the route
     *
     * @param newOrigin the new origin coordinate
     * @return new Route instance with the updated origin
     */
    fun updateOrigin(newOrigin: Coordinate): Route =
        copy(origin = newOrigin.copy(id = "origin", label = "Origin"))
    
    /**
     * This method clears all stops from the route
     *
     * @return new Route instance with no stops
     */
    fun clearStops(): Route =
        copy(stops = emptyList())
}
