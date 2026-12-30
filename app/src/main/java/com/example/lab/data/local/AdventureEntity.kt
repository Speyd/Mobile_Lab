package com.example.lab.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(
    tableName = "adventures"
)
data class AdventureEntity(
    @PrimaryKey(
        autoGenerate = true
    )

    val id: Int = 0,

    val title: String,

    val description: String,

    val date: String,

    val location: String,

    val distance: Double,

    val steps: Int,

    val duration: Int,

    val elevation: Double,

    val photoUri: String?
)
