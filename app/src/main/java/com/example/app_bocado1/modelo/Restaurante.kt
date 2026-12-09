package com.example.app_bocado1.modelo

data class Restaurante(
    val id: String,
    val nombre: String,
    val categoria: String,
    val descripcion: String,
    val direccion: String,
    val telefono: String,
    val horario: String,
    val fotos: List<String>,
    val destacado: Boolean,
    val esDemo: Boolean
)
