package com.example.lab.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object AdventureListRoute : NavKey

@Serializable
data object AddAdventureRoute : NavKey

@Serializable
data class AdventureDetailsRoute(
    val adventureId: Int
) : NavKey