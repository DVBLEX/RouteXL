package org.kmp.routexl.presentation.map

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.UIKitView
import kotlinx.cinterop.ExperimentalForeignApi
import org.kmp.routexl.domain.model.Coordinate
import platform.CoreLocation.CLLocationCoordinate2DMake
import platform.MapKit.MKCoordinateRegionMakeWithDistance
import platform.MapKit.MKMapView
import platform.MapKit.MKPointAnnotation

/**
 * iOS implementation of GoogleMapView using Apple's MapKit framework.
 * This composable displays origin marker and stop markers on a native iOS map.
 * For production Google Maps SDK integration, add GoogleMaps pod and create Swift bridge
 *
 * @param coordinates list of stop coordinates to display as markers
 * @param origin the origin coordinate to display as the starting marker
 * @param modifier optional modifier for the map view
 */
@OptIn(ExperimentalForeignApi::class)
@Composable
actual fun GoogleMapView(
    coordinates: List<Coordinate>,
    origin: Coordinate,
    modifier: Modifier
) {
    val allCoordinates = remember(origin, coordinates) {
        listOf(origin) + coordinates
    }
    
    UIKitView(
        factory = {
            MKMapView().apply {
                val originLocation = CLLocationCoordinate2DMake(
                    origin.latitude,
                    origin.longitude
                )
                
                val distance = if (coordinates.isEmpty()) {
                    50000.0
                } else {
                    calculateSpan(allCoordinates) * 2.0
                }
                
                val region = MKCoordinateRegionMakeWithDistance(
                    originLocation,
                    distance,
                    distance
                )
                setRegion(region, animated = false)
                
                val originAnnotation = MKPointAnnotation().apply {
                    setCoordinate(originLocation)
                    setTitle(origin.label ?: "Origin")
                    setSubtitle("${origin.latitude}, ${origin.longitude}")
                }
                addAnnotation(originAnnotation)
                
                coordinates.forEachIndexed { index, coord ->
                    val annotation = MKPointAnnotation().apply {
                        setCoordinate(CLLocationCoordinate2DMake(coord.latitude, coord.longitude))
                        setTitle(coord.label ?: "Stop ${index + 1}")
                        setSubtitle("${coord.latitude}, ${coord.longitude}")
                    }
                    addAnnotation(annotation)
                }
            }
        },
        modifier = modifier.fillMaxSize(),
        update = { mapView ->
            mapView.removeAnnotations(mapView.annotations)
            
            val originLocation = CLLocationCoordinate2DMake(
                origin.latitude,
                origin.longitude
            )
            val originAnnotation = MKPointAnnotation().apply {
                setCoordinate(originLocation)
                setTitle(origin.label ?: "Origin")
                setSubtitle("${origin.latitude}, ${origin.longitude}")
            }
            mapView.addAnnotation(originAnnotation)
            
            coordinates.forEachIndexed { index, coord ->
                val annotation = MKPointAnnotation().apply {
                    setCoordinate(CLLocationCoordinate2DMake(coord.latitude, coord.longitude))
                    setTitle(coord.label ?: "Stop ${index + 1}")
                    setSubtitle("${coord.latitude}, ${coord.longitude}")
                }
                mapView.addAnnotation(annotation)
            }
            
            if (allCoordinates.isNotEmpty()) {
                val distance = if (coordinates.isEmpty()) {
                    50000.0
                } else {
                    calculateSpan(allCoordinates) * 2.0
                }
                
                val centerLat = allCoordinates.map { it.latitude }.average()
                val centerLon = allCoordinates.map { it.longitude }.average()
                
                val region = MKCoordinateRegionMakeWithDistance(
                    CLLocationCoordinate2DMake(centerLat, centerLon),
                    distance,
                    distance
                )
                mapView.setRegion(region, animated = true)
            }
        }
    )
}

/**
 * Calculates the span in meters needed to fit all coordinates on the map
 *
 * @param coordinates list of coordinates to calculate span for
 * @return span distance in meters
 */
private fun calculateSpan(coordinates: List<Coordinate>): Double {
    if (coordinates.size <= 1) return 50000.0
    
    val latitudes = coordinates.map { it.latitude }
    val longitudes = coordinates.map { it.longitude }
    
    val latSpan = (latitudes.maxOrNull()!! - latitudes.minOrNull()!!) * 111000
    val lonSpan = (longitudes.maxOrNull()!! - longitudes.minOrNull()!!) * 111000 * 0.7
    
    return maxOf(latSpan, lonSpan, 20000.0)
}
