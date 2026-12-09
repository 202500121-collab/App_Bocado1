package com.example.app_bocado1.navegacion

object Rutas {
    const val LOGIN = "login"
    const val REGISTRO = "registro"

    const val INICIO = "inicio"
    const val GUARDADOS = "guardados"
    const val OPINAR = "opinar"
    const val PERFIL = "perfil"
    const val EDITAR_PERFIL = "editarPerfil"

    const val ARGUMENTO_RESTAURANTE = "restauranteId"
    const val DETALLE = "detalle/{$ARGUMENTO_RESTAURANTE}"

    const val OPINAR_CON_ARGUMENTO = "opinar?$ARGUMENTO_RESTAURANTE={$ARGUMENTO_RESTAURANTE}"

    fun detalle(restauranteId: String) = "detalle/$restauranteId"

    fun opinar(restauranteId: String) = "opinar?$ARGUMENTO_RESTAURANTE=$restauranteId"

    val conMenuInferior = setOf(INICIO, GUARDADOS, OPINAR, PERFIL)
}
