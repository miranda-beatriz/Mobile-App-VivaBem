package com.example.vivabem.data

import com.example.vivabem.model.Therapist

object TherapistRepository {

    fun getAll(): List<Therapist> = listOf(
        Therapist(
            id = 1,
            name = "Dra. Ana Souza",
            specialty = "Psicóloga",
            city = "São Paulo",
            distanceKm = 2.3,
            phone = "(11) 99999-0001"
        ),
        Therapist(
            id = 2,
            name = "Dr. João Lima",
            specialty = "Terapeuta Holístico",
            city = "São Paulo",
            distanceKm = 5.1,
            phone = "(11) 99999-0002"
        ),
        Therapist(
            id = 3,
            name = "Carla Ribeiro",
            specialty = "Reiki",
            city = "Santo André",
            distanceKm = 10.5,
            phone = "(11) 99999-0003"
        )
    )
}
