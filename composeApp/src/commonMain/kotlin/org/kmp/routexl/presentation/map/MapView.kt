package org.kmp.routexl.presentation.map

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import org.kmp.routexl.domain.model.Coordinate

/**
 * Expected composable function for displaying a map with markers.
 * This function uses expect/actual pattern for cross-platform Google Maps integration.
 * Android implementation uses Google Maps SDK, iOS implementation uses Apple MapKit
 *
 * @param coordinates list of stop coordinates to display as markers
 * @param origin the origin coordinate to display as the starting marker
 * @param modifier optional modifier for the map view
 */
@Composable
expect fun GoogleMapView(
    coordinates: List<Coordinate>,
    origin: Coordinate,
    modifier: Modifier = Modifier
)
