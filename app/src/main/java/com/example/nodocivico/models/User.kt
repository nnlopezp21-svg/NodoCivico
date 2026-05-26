package com.example.nodocivico.models

data class User(
    val id: Int = 1,
    val name: String,
    val email: String,
    val neighborhood: String  // Barrio o sector
)