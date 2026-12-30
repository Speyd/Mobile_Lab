package com.example.lab.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AddAdventureScreen(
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
    var title by rememberSaveable {
        mutableStateOf("")
    }

    var description by rememberSaveable {
        mutableStateOf("")
    }

    var date by rememberSaveable {
        mutableStateOf("")
    }

    var location by rememberSaveable {
        mutableStateOf("")
    }

    var distance by rememberSaveable {
        mutableStateOf("")
    }

    var steps by rememberSaveable {
        mutableStateOf("")
    }

    var duration by rememberSaveable {
        mutableStateOf("")
    }

    var elevation by rememberSaveable {
        mutableStateOf("")
    }

    var photoUri by rememberSaveable {
        mutableStateOf<String?>(null)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(
            onClick = {
                title = ""
                description = ""
                date = ""
                location = ""
                distance = ""
                steps = ""
                duration = ""
                elevation = ""
                photoUri = null
            }
        ) {
            Text("Очистити форму")
        }

        AddAdventureForm(
            title = title,
            description = description,
            date = date,
            location = location,
            distance = distance,
            steps = steps,
            duration = duration,
            elevation = elevation,
            photoUri = photoUri,

            onTitleChange = {
                title = it
            },

            onDescriptionChange = {
                description = it
            },

            onDateChange = {
                date = it
            },

            onLocationChange = {
                location = it
            },

            onDistanceChange = {
                distance = it
            },

            onStepsChange = {
                steps = it
            },

            onDurationChange = {
                duration = it
            },

            onElevationChange = {
                elevation = it
            },

            onPhotoUriChange = {
                photoUri = it
            },

            onSave = {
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

            onCancel = onCancel
        )
    }
}