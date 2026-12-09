package com.example.app_bocado1.ui.pantallas.perfil

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.app_bocado1.datos.EventosDatos
import com.example.app_bocado1.datos.opiniones.OpinionesRepositorio
import com.example.app_bocado1.datos.restaurantes.RestaurantesRepositorio
import com.example.app_bocado1.datos.usuarios.UsuariosRepositorio
import com.example.app_bocado1.modelo.Opinion
import com.example.app_bocado1.modelo.PerfilUsuario
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.launch

class PerfilViewModel : ViewModel() {

    private val usuariosRepositorio = UsuariosRepositorio()
    private val opinionesRepositorio = OpinionesRepositorio()
    private val restaurantesRepositorio = RestaurantesRepositorio()

    var cargando by mutableStateOf(true)
        private set
    var perfil by mutableStateOf<PerfilUsuario?>(null)
        private set
    var opiniones by mutableStateOf<List<Opinion>>(emptyList())
        private set
    var nombresRestaurantes by mutableStateOf<Map<String, String>>(emptyMap())
        private set
    var errorOpiniones by mutableStateOf(false)
        private set

    private var uidCargado: String? = null

    init {
        viewModelScope.launch {
            EventosDatos.opiniones.drop(1).collect { uidCargado?.let { cargarOpiniones(it) } }
        }
        viewModelScope.launch {
            EventosDatos.perfil.drop(1).collect { uidCargado?.let { cargarPerfil(it) } }
        }
    }

    fun cargar(uid: String, forzar: Boolean = false) {
        if (uid.isEmpty() || (!forzar && uid == uidCargado)) return
        uidCargado = uid
        viewModelScope.launch {
            cargando = true
            cargarPerfil(uid)
            cargarOpiniones(uid)
            cargando = false
        }
    }

    private suspend fun cargarPerfil(uid: String) {
        try {
            perfil = usuariosRepositorio.obtenerPerfil(uid)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            // Si falla, la pantalla muestra los datos de la sesión.
            Log.w("Bocado", "No se pudo leer el perfil", e)
        }
    }

    private suspend fun cargarOpiniones(uid: String) {
        try {
            opiniones = opinionesRepositorio.obtenerDeUsuario(uid)
            // Para mostrar el nombre de cada restaurante se lee el catálogo una sola vez.
            if (opiniones.isNotEmpty() && nombresRestaurantes.isEmpty()) {
                nombresRestaurantes = restaurantesRepositorio.obtenerTodos().associate { it.id to it.nombre }
            }
            errorOpiniones = false
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            errorOpiniones = true
            Log.w("Bocado", "No se pudieron leer tus opiniones", e)
        }
    }
}
