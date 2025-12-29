package org.kmp.routexl.presentation.components

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.kmp.routexl.presentation.state.SavedCoordinate

/**
 * Composable section displaying saved coordinates as horizontally scrollable chips for quick selection.
 * This component allows users to quickly populate coordinate inputs from predefined locations
 *
 * @param savedCoordinates list of saved coordinates to display
 * @param onCoordinateClick callback invoked when a saved coordinate is selected
 * @param modifier optional modifier for the section
 */
@Composable
fun SavedCoordinatesSection(
    savedCoordinates: List<SavedCoordinate>,
    onCoordinateClick: (SavedCoordinate) -> Unit,
    modifier: Modifier = Modifier
) {
    if (savedCoordinates.isEmpty()) return
    
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = "Quick Select",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 4.dp)
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            savedCoordinates.forEach { coordinate ->
                AssistChip(
                    onClick = { onCoordinateClick(coordinate) },
                    label = { 
                        Text(
                            text = coordinate.name,
                            style = MaterialTheme.typography.bodySmall
                        )
                    },
                    shape = RoundedCornerShape(20.dp),
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                        labelColor = MaterialTheme.colorScheme.onTertiaryContainer
                    ),
                    border = null
                )
            }
        }
    }
}
