package com.example.app_bocado1.modelo

data class Opinion(
    val id: String,
    val restauranteId: String,
    val uid: String,
    val autorNombreUsuario: String,
    val estrellas: Int,
    val comentario: String,
    val creadaEn: Long,
    val actualizadaEn: Long
)

data class ResumenCalificacion(
    val promedio: Double,
    val cantidad: Long
)
