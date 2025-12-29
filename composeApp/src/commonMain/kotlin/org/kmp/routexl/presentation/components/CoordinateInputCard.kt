package org.kmp.routexl.presentation.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import org.kmp.routexl.domain.model.ValidationResult

/**
 * Composable card component for inputting coordinate values with real-time validation feedback.
 * This component includes latitude and longitude text fields, mode toggle chips and action buttons
 *
 * @param latitudeValue current latitude input value
 * @param longitudeValue current longitude input value
 * @param latitudeValidation validation result for latitude input
 * @param longitudeValidation validation result for longitude input
 * @param isOriginMode true if in origin mode, false if in stop mode
 * @param canAdd true if current inputs are valid and can be added
 * @param onLatitudeChange callback invoked when latitude input changes
 * @param onLongitudeChange callback invoked when longitude input changes
 * @param onOriginModeToggle callback invoked when mode is toggled
 * @param onAddClick callback invoked when add button is clicked
 * @param onClearClick callback invoked when clear button is clicked
 * @param modifier optional modifier for the card
 */
@Composable
fun CoordinateInputCard(
    latitudeValue: String,
    longitudeValue: String,
    latitudeValidation: ValidationResult,
    longitudeValidation: ValidationResult,
    isOriginMode: Boolean,
    canAdd: Boolean,
    onLatitudeChange: (String) -> Unit,
    onLongitudeChange: (String) -> Unit,
    onOriginModeToggle: () -> Unit,
    onAddClick: () -> Unit,
    onClearClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Add Coordinate",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = isOriginMode,
                        onClick = { if (!isOriginMode) onOriginModeToggle() },
                        label = { Text("Origin") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.secondary,
                            selectedLabelColor = MaterialTheme.colorScheme.onSecondary
                        )
                    )
                    FilterChip(
                        selected = !isOriginMode,
                        onClick = { if (isOriginMode) onOriginModeToggle() },
                        label = { Text("Stop") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                        )
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                CoordinateTextField(
                    value = latitudeValue,
                    onValueChange = onLatitudeChange,
                    label = "Latitude",
                    placeholder = "-90 to 90",
                    validation = latitudeValidation,
                    modifier = Modifier.weight(1f),
                    imeAction = ImeAction.Next
                )
                
                CoordinateTextField(
                    value = longitudeValue,
                    onValueChange = onLongitudeChange,
                    label = "Longitude",
                    placeholder = "-180 to 180",
                    validation = longitudeValidation,
                    modifier = Modifier.weight(1f),
                    imeAction = ImeAction.Done,
                    onDone = { if (canAdd) onAddClick() }
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = onClearClick,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Clear")
                }
                
                Button(
                    onClick = onAddClick,
                    enabled = canAdd,
                    modifier = Modifier.weight(2f),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isOriginMode) 
                            MaterialTheme.colorScheme.secondary 
                        else 
                            MaterialTheme.colorScheme.primary
                    )
                ) {
                    Text(
                        text = if (isOriginMode) "Set Origin" else "Add Stop",
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

/**
 * Private composable for coordinate text field with validation feedback
 *
 * @param value current input value
 * @param onValueChange callback invoked when input changes
 * @param label field label text
 * @param placeholder placeholder text
 * @param validation validation result to display
 * @param modifier optional modifier
 * @param imeAction keyboard IME action
 * @param onDone optional callback invoked on done action
 */
@Composable
private fun CoordinateTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    validation: ValidationResult,
    modifier: Modifier = Modifier,
    imeAction: ImeAction = ImeAction.Done,
    onDone: (() -> Unit)? = null
) {
    Column(modifier = modifier) {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            label = { Text(label) },
            placeholder = { Text(placeholder) },
            isError = !validation.isValid,
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal,
                imeAction = imeAction
            ),
            keyboardActions = KeyboardActions(
                onDone = { onDone?.invoke() }
            ),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.outline
            ),
            modifier = Modifier.fillMaxWidth()
        )
        
        AnimatedVisibility(
            visible = !validation.isValid,
            enter = fadeIn() + slideInVertically(),
            exit = fadeOut() + slideOutVertically()
        ) {
            Text(
                text = validation.errorMessage ?: "",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(start = 8.dp, top = 4.dp)
            )
        }
    }
}
