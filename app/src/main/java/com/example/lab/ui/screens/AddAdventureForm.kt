package com.example.lab.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.lab.R

@Composable
fun AddAdventureForm(
    onAddAdventure: (
        title: String,
        description: String,
        date: String,
        location: String,
        distance: Double,
        steps: Int,
        duration: Int,
        elevation: Double,
        photoUri: String?
    ) -> Unit,
    onCancel: () -> Unit,
    modifier: Modifier = Modifier
) {
    var title by remember {
        mutableStateOf("")
    }

    var description by remember {
        mutableStateOf("")
    }

    var date by remember {
        mutableStateOf("")
    }

    var location by remember {
        mutableStateOf("")
    }

    var distance by remember {
        mutableStateOf("")
    }

    var steps by remember {
        mutableStateOf("")
    }

    var duration by remember {
        mutableStateOf("")
    }

    var elevation by remember {
        mutableStateOf("")
    }

    var photoUri by remember {
        mutableStateOf<String?>(null)
    }

    val isFormValid =
        title.isNotBlank() &&
                description.isNotBlank()
                //&& date.isNotBlank() &&
               // location.isNotBlank() &&
               // distance.toDoubleOrNull() != null &&
                //steps.toIntOrNull() != null &&
               // duration.toIntOrNull() != null &&
               // elevation.toDoubleOrNull() != null


    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = {
                Text(stringResource(R.string.adventure_title))
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = {
                Text(stringResource(R.string.adventure_description))
            },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3,
            maxLines = 4
        )

        OutlinedTextField(
            value = date,
            onValueChange = { date = it },
            label = { Text(stringResource(R.string.adventure_date))},
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = location,
            onValueChange = { location = it },
            label = { Text(stringResource(R.string.adventure_location)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = distance,
            onValueChange = { distance = it },
            label = { Text(stringResource(R.string.adventure_distance)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = steps,
            onValueChange = { steps = it },
            label = { Text(stringResource(R.string.adventure_steps)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = duration,
            onValueChange = { duration = it },
            label = { Text(stringResource(R.string.adventure_duration)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = elevation,
            onValueChange = { elevation = it },
            label = { Text(stringResource(R.string.adventure_elevation)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = photoUri ?: "",
            onValueChange = { photoUri = it },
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
                onClick = {
                    onAddAdventure(
                        title.trim(),
                        description.trim(),
                        date.trim(),
                        location.trim(),
                        distance.toDoubleOrNull() ?: 0.0,
                        steps.toIntOrNull() ?: 0,
                        duration.toIntOrNull() ?: 0,
                        elevation.toDoubleOrNull() ?: 0.0,
                        photoUri
                    )
                },
                enabled = isFormValid
            ) {
                Text(
                    stringResource(R.string.save)
                )
            }
        }
    }
}