package com.example.lab.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lab.R
import com.example.lab.model.Adventure
import com.example.lab.ui.AdventureTrackerApp
import com.example.lab.ui.components.AdventureCard
import com.example.lab.ui.theme.LabTheme

@Composable
fun AdventureList(
    adventures: List<Adventure>,
    modifier: Modifier = Modifier
) {
    if (adventures.isEmpty()) {
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = stringResource(id = R.string.empty_adventures)
            )
        }
    } else {
        LazyColumn(
            modifier = modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            items(
                items = adventures,
                key = { adventure -> adventure.id }
            ) { adventure ->
                AdventureCard(adventure)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AdventureListEmptyPreview() {
    LabTheme {
        AdventureList(
            adventures = emptyList(),
            modifier = Modifier.padding(8.dp),
        )
    }
}
