package org.kmp.routexl.presentation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.kmp.routexl.presentation.components.CoordinateInputCard
import org.kmp.routexl.presentation.components.CoordinateListItem
import org.kmp.routexl.presentation.components.SavedCoordinatesSection
import org.kmp.routexl.presentation.state.RouteUiState
import org.kmp.routexl.presentation.state.SavedCoordinate

/**
 * Composable function that displays the route editing screen content.
 * This screen allows users to set origin, add multiple stops and navigate to map preview
 *
 * @param uiState current UI state containing route data and input values
 * @param onLatitudeChange callback invoked when latitude input changes
 * @param onLongitudeChange callback invoked when longitude input changes
 * @param onOriginModeToggle callback invoked when origin/stop mode is toggled
 * @param onAddClick callback invoked when add coordinate button is clicked
 * @param onClearClick callback invoked when clear button is clicked
 * @param onSavedCoordinateClick callback invoked when a saved coordinate is selected
 * @param onRemoveStop callback invoked when a stop is removed
 * @param onViewMapClick callback invoked when view map button is clicked
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditRouteContent(
    uiState: RouteUiState,
    onLatitudeChange: (String) -> Unit,
    onLongitudeChange: (String) -> Unit,
    onOriginModeToggle: () -> Unit,
    onAddClick: () -> Unit,
    onClearClick: () -> Unit,
    onSavedCoordinateClick: (SavedCoordinate) -> Unit,
    onRemoveStop: (String) -> Unit,
    onViewMapClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Route XL",
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            CoordinateInputCard(
                latitudeValue = uiState.latitudeInput,
                longitudeValue = uiState.longitudeInput,
                latitudeValidation = uiState.latitudeValidation,
                longitudeValidation = uiState.longitudeValidation,
                isOriginMode = uiState.isOriginMode,
                canAdd = uiState.canAddCoordinate,
                onLatitudeChange = onLatitudeChange,
                onLongitudeChange = onLongitudeChange,
                onOriginModeToggle = onOriginModeToggle,
                onAddClick = onAddClick,
                onClearClick = onClearClick
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            SavedCoordinatesSection(
                savedCoordinates = uiState.savedCoordinates,
                onCoordinateClick = onSavedCoordinateClick
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = "Route Points (${uiState.route.totalPoints})",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(vertical = 4.dp)
            ) {
                item {
                    CoordinateListItem(
                        coordinate = uiState.route.origin,
                        index = 0,
                        isOrigin = true,
                        onDeleteClick = null
                    )
                }
                
                itemsIndexed(
                    items = uiState.route.stops,
                    key = { _, stop -> stop.id }
                ) { index, stop ->
                    CoordinateListItem(
                        coordinate = stop,
                        index = index + 1,
                        isOrigin = false,
                        onDeleteClick = { onRemoveStop(stop.id) }
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Button(
                onClick = onViewMapClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.tertiary
                )
            ) {
                Text(
                    text = "View on Map",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
