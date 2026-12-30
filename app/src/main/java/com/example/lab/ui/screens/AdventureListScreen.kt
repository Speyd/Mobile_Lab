package com.example.lab.ui.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.lab.model.Adventure

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdventureListScreen(
    adventures: List<Adventure>,
    onAdventureClick: (Int) -> Unit,
    onAddAdventure: () -> Unit
){

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text("Мої Пригоди")
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    onAddAdventure()
                }
            ) {
                Text("+")
            }
        }
    ) { innerPadding ->
        AdventureList(
            adventures = adventures,
            onAdventureClick = onAdventureClick,
            modifier = Modifier.padding(innerPadding)
        )
    }
}