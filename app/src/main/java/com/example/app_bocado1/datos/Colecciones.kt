package com.example.app_bocado1.datos

object Colecciones {
    const val USUARIOS = "usuarios"
    const val RESTAURANTES = "restaurantes"
    const val OPINIONES = "opiniones"
    const val FAVORITOS = "favoritos"

    fun idOpinion(restauranteId: String, uid: String) = "${restauranteId}_$uid"

    fun idFavorito(uid: String, restauranteId: String) = "${uid}_$restauranteId"
}
