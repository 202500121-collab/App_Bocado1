package com.example.app_bocado1.datos

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

object EventosDatos {
    private val _opiniones = MutableStateFlow(0)
    val opiniones: StateFlow<Int> = _opiniones.asStateFlow()

    private val _favoritos = MutableStateFlow(0)
    val favoritos: StateFlow<Int> = _favoritos.asStateFlow()

    private val _perfil = MutableStateFlow(0)
    val perfil: StateFlow<Int> = _perfil.asStateFlow()

    fun opinionesCambiaron() {
        _opiniones.value += 1
    }

    fun favoritosCambiaron() {
        _favoritos.value += 1
    }

    fun perfilCambio() {
        _perfil.value += 1
    }
}
