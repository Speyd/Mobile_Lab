package com.example.lab.model

data class Adventure(
    val id: Int,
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
