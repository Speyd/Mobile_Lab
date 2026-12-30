package com.example.lab.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.lab.navigation.AddAdventureRoute
import com.example.lab.navigation.AdventureDetailsRoute
import com.example.lab.navigation.AdventureListRoute
import com.example.lab.ui.screens.AddAdventureScreen
import com.example.lab.ui.screens.AdventureDetailsScreen
import com.example.lab.ui.screens.AdventureListScreen

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun AdventureTrackerApp(
    adventureViewModel: AdventureViewModel = viewModel(factory =
        AdventureViewModel.Factory)
) {
    val uiState by adventureViewModel
        .uiState
        .collectAsStateWithLifecycle()

    val adventures = uiState.adventures

    val backStack =
        rememberNavBackStack(
            AdventureListRoute
        )

    NavDisplay(
        modifier = Modifier.fillMaxSize(),
        backStack = backStack,

        onBack = {
            backStack.removeLastOrNull()
        },

        entryProvider = entryProvider {
            entry<AdventureListRoute> {
                AdventureListScreen(
                    adventures = adventures,
                    onAdventureClick = { adventureId ->
                        backStack.add(
                            AdventureDetailsRoute(
                                adventureId = adventureId
                            )
                        )
                    },
                    onAddAdventure = {
                        backStack.add(
                            AddAdventureRoute
                        )
                    }
                )
            }
            entry<AddAdventureRoute> {
                AddAdventureScreen(
                    onCancel = {
                        backStack.removeLastOrNull()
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
                        adventureViewModel.addAdventure(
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

                        backStack.removeLastOrNull()
                    }
                )
            }
            entry<AdventureDetailsRoute> { route ->

                val adventure = adventures.find {
                    it.id == route.adventureId
                }

                AdventureDetailsScreen(
                    adventure = adventure,
                    onBack = {
                        backStack.removeLastOrNull()
                    }
                )
            }
        }
    )
}
