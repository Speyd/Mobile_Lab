package com.example.lab.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.lab.AdventureTrackerApplication
import com.example.lab.data.AdventureRepository
import com.example.lab.model.Adventure
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch


class AdventureViewModel(
    private val repository: AdventureRepository
) : ViewModel() {

    private val _uiState =
        MutableStateFlow(
            AdventureListUiState()
        )

    companion object {

        val Factory: ViewModelProvider.Factory =
            viewModelFactory {
                initializer {
                    val application = this[APPLICATION_KEY] as AdventureTrackerApplication
                    val repository = application.container.adventureRepository

                    AdventureViewModel(
                        repository = repository
                    )
                }
            }
    }


    val uiState: StateFlow<AdventureListUiState> =
        repository
            .observeAdventures()
            .map { adventures ->

                AdventureListUiState(
                    adventures = adventures
                )
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = AdventureListUiState()
            )

    fun addAdventure(
        title: String,
        description: String,
        date: String,
        location: String,
        distance: Double,
        steps: Int,
        duration: Int,
        elevation: Double,
        photoUri: String?
    ) {
        val adventure = Adventure(
            id = 0,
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

        viewModelScope.launch {
            repository
                .addAdventure(adventure)
        }
    }
}