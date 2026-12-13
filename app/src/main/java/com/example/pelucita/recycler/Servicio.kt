package com.example.pelucita.recycler

data class Servicio(
    val id: Int,
    val nombre: String,
    val descripcion: String,
    val precio: Int,
    val duracionMin: Int,
    val isFavorite: Boolean = false
)