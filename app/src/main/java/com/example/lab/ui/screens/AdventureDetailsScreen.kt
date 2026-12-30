package com.example.lab.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lab.model.Adventure

@Composable
fun AdventureDetailsScreen(
    adventure: Adventure?,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (adventure == null) {
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("Подорож не знайдено")
        }
        return
    }
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement =
            Arrangement.spacedBy(12.dp)
    ) {
        TextButton(
            onClick = onBack
        ) {
            Text("Назад")
        }


        Text(
            text = adventure.title,
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = adventure.description,
            style = MaterialTheme.typography.bodyLarge
        )

        Text(
            text = "Дата: ${adventure.date}",
            style = MaterialTheme.typography.bodyMedium
        )

        Text(
            text = "Місце: ${adventure.location}",
            style = MaterialTheme.typography.bodyMedium
        )

        Text(
            text = "Відстань: ${adventure.distance} км",
            style = MaterialTheme.typography.bodyMedium
        )

        Text(
            text = "Кроки: ${adventure.steps}",
            style = MaterialTheme.typography.bodyMedium
        )

        Text(
            text = "Тривалість: ${adventure.duration} хв",
            style = MaterialTheme.typography.bodyMedium
        )

        Text(
            text = "Набір висоти: ${adventure.elevation} м",
            style = MaterialTheme.typography.bodyMedium
        )
    }


}
