package com.example.lab.ui

import com.example.lab.model.Adventure

data class AdventureListUiState(
    val adventures: List<Adventure> =
        emptyList()
)
