package com.example.nodocivico.models

data class Category(
    val id: Int,
    val name: String,       // Ej: "Alumbrado", "Baches", "Basura"
    val iconRes: Int        // ID del ícono en drawable
)