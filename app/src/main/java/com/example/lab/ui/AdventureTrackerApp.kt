package com.example.lab.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.FloatingActionButton
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.lab.model.Adventure
import com.example.lab.ui.screens.AddAdventureForm
import com.example.lab.ui.screens.AdventureList

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun AdventureTrackerApp() {

    var adventures by remember {
        mutableStateOf(
            listOf(
                Adventure(
                    id = 1,
                    title = "Mountain Hiking",
                    description = "A beautiful hike through the mountains.",
                    date = "2026-05-10",
                    location = "Alps, Germany",
                    distance = 12.5,
                    steps = 18500,
                    duration = 240,
                    elevation = 850.0,
                    photoUri = "mountain.jpg"
                ),
                Adventure(
                    id = 2,
                    title = "Forest Walk",
                    description = "A peaceful walk through a green forest.",
                    date = "2026-05-15",
                    location = "Black Forest, Germany",
                    distance = 5.2,
                    steps = 7200,
                    duration = 90,
                    elevation = 150.0,
                    photoUri = null
                ),
                Adventure(
                    id = 3,
                    title = "Lake Adventure",
                    description = "A scenic route around a beautiful lake.",
                    date = "2026-05-20",
                    location = "Lake Constance, Germany",
                    distance = 8.7,
                    steps = 12300,
                    duration = 150,
                    elevation = 320.0,
                    photoUri = "lake.jpg"
                )
            )
        )
    }

    var showAddForm by remember {
        mutableStateOf(false)
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (showAddForm) {
                            "Додати Пригоду"
                        } else {
                            "Мої Пригоди"
                        }
                    )
                }
            )
        },
        floatingActionButton = {
            if (!showAddForm) {
                FloatingActionButton(
                    onClick = {
                        showAddForm = true
                    }
                ) {
                    Text("+")
                }
            }
        }
    ) { innerPadding ->
        if (showAddForm) {
            AddAdventureForm(
                modifier = Modifier.padding(innerPadding),
                onCancel = {
                    showAddForm = false
                },
                onAddAdventure = { title,
                                   description,
                                   date,
                                   location,
                                   distance,
                                   steps,
                                   duration,
                                   elevation,
                                   photoUri ->

                    val nextId =
                        (adventures.maxOfOrNull {
                            it.id
                        } ?: 0) + 1

                    val newAdventure = Adventure(
                        id = nextId,
                        title = title,
                        description = description,
                        date = date,
                        location = location,
                        distance = distance,
                        steps = steps,
                        duration = duration,
                        elevation = elevation,
                        photoUri = photoUri
                    )

                    adventures = adventures + newAdventure

                    showAddForm = false
                }
            )
        }else{
            AdventureList(
                adventures = adventures,
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}
