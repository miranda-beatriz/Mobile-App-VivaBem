package com.example.vivabem.model

data class Therapist(
    val id: Int,
    val name: String,
    val specialty: String,
    val city: String,
    val distanceKm: Double? = null,
    val phone: String,
    val isFavorite: Boolean = false
)
