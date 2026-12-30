package com.example.lab.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.lab.model.Adventure

@Composable
fun AdventureCard(
    adventure: Adventure,
    onclick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onclick,
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                adventure.title,
                style = MaterialTheme.typography.titleLarge)
            Text(adventure.description,
                style = MaterialTheme.typography.bodySmall,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Text(adventure.date)
            Text(adventure.location)
            Text(adventure.distance.toString())
            Text(adventure.steps.toString())
            Text(adventure.duration.toString())
            Text(adventure.elevation.toString())
            adventure.photoUri?.let { Text(it) }
        }
    }
}
