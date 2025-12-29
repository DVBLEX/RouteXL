package org.kmp.routexl.presentation.map

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.LatLngBounds
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.Polyline
import com.google.maps.android.compose.rememberCameraPositionState
import org.kmp.routexl.domain.model.Coordinate

/**
 * Android implementation of GoogleMapView using Google Maps SDK with Maps Compose library.
 * This composable displays origin marker, stop markers, and a polyline connecting all points
 *
 * @param coordinates list of stop coordinates to display as markers
 * @param origin the origin coordinate to display as the starting marker
 * @param modifier optional modifier for the map view
 */
@Composable
actual fun GoogleMapView(
    coordinates: List<Coordinate>,
    origin: Coordinate,
    modifier: Modifier
) {
    val originLatLng = remember(origin) { 
        LatLng(origin.latitude, origin.longitude) 
    }
    
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(originLatLng, 10f)
    }
    
    val allPoints = remember(coordinates, origin) {
        listOf(origin) + coordinates
    }
    
    LaunchedEffect(allPoints) {
        if (allPoints.size > 1) {
            val boundsBuilder = LatLngBounds.builder()
            allPoints.forEach { coord ->
                boundsBuilder.include(LatLng(coord.latitude, coord.longitude))
            }
            try {
                val bounds = boundsBuilder.build()
                cameraPositionState.animate(
                    CameraUpdateFactory.newLatLngBounds(bounds, 100)
                )
            } catch (e: Exception) {
                cameraPositionState.animate(
                    CameraUpdateFactory.newLatLngZoom(originLatLng, 10f)
                )
            }
        } else {
            cameraPositionState.animate(
                CameraUpdateFactory.newLatLngZoom(originLatLng, 12f)
            )
        }
    }
    
    GoogleMap(
        modifier = modifier.fillMaxSize(),
        cameraPositionState = cameraPositionState
    ) {
        Marker(
            state = MarkerState(position = originLatLng),
            title = origin.label ?: "Origin",
            snippet = origin.formattedString,
            icon = BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_ORANGE)
        )
        
        coordinates.forEachIndexed { index, coordinate ->
            val position = LatLng(coordinate.latitude, coordinate.longitude)
            Marker(
                state = MarkerState(position = position),
                title = coordinate.label ?: "Stop ${index + 1}",
                snippet = coordinate.formattedString,
                icon = BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN)
            )
        }
        
        if (coordinates.isNotEmpty()) {
            val routePoints = listOf(originLatLng) + coordinates.map { 
                LatLng(it.latitude, it.longitude) 
            }
            Polyline(
                points = routePoints,
                color = Color(0xFF2D5A27),
                width = 8f
            )
        }
    }
}
