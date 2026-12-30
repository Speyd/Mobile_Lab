package com.example.lab.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.lab.R

@Composable
fun AddAdventureForm(
    title: String,
    description: String,
    date: String,
    location: String,
    distance: String,
    steps: String,
    duration: String,
    elevation: String,
    photoUri: String?,

    onTitleChange: (String) -> Unit,
    onDescriptionChange: (String) -> Unit,
    onDateChange: (String) -> Unit,
    onLocationChange: (String) -> Unit,
    onDistanceChange: (String) -> Unit,
    onStepsChange: (String) -> Unit,
    onDurationChange: (String) -> Unit,
    onElevationChange: (String) -> Unit,
    onPhotoUriChange: (String?) -> Unit,

    onSave: () -> Unit,
    onCancel: () -> Unit,

    modifier: Modifier = Modifier
) {
    val isFormValid =
        title.isNotBlank() &&
        description.isNotBlank() &&
        date.isNotBlank() &&
        location.isNotBlank() &&
        distance.toDoubleOrNull() != null &&
        steps.toIntOrNull() != null &&
        duration.toIntOrNull() != null &&
        elevation.toDoubleOrNull() != null

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(
            value = title,
            onValueChange = onTitleChange,
            label = {
                Text(stringResource(R.string.adventure_title))
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = description,
            onValueChange = onDescriptionChange,
            label = {
                Text(stringResource(R.string.adventure_description))
            },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3,
            maxLines = 4
        )

        OutlinedTextField(
            value = date,
            onValueChange = onDateChange,
            label = { Text(stringResource(R.string.adventure_date)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = location,
            onValueChange = onLocationChange,
            label = { Text(stringResource(R.string.adventure_location)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = distance,
            onValueChange = onDistanceChange,
            label = { Text(stringResource(R.string.adventure_distance)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = steps,
            onValueChange = onStepsChange,
            label = { Text(stringResource(R.string.adventure_steps)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = duration,
            onValueChange = onDurationChange,
            label = { Text(stringResource(R.string.adventure_duration)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = elevation,
            onValueChange = onElevationChange,
            label = { Text(stringResource(R.string.adventure_elevation)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = photoUri ?: "",
            onValueChange = onPhotoUriChange,
            label = { Text(stringResource(R.string.adventure_photo)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedButton(
                onClick = onCancel
            ) {
                Text(
                    stringResource(R.string.cancel)
                )
            }
            Button(
                onClick = onSave,
                enabled = isFormValid
            ) {
                Text(
                    stringResource(R.string.save)
                )
            }
        }
    }
}