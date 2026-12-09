package com.example.app_bocado1.ui.pantallas.guardados

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.app_bocado1.datos.EventosDatos
import com.example.app_bocado1.datos.favoritos.FavoritosRepositorio
import com.example.app_bocado1.datos.mensajeFirestore
import com.example.app_bocado1.datos.opiniones.OpinionesRepositorio
import com.example.app_bocado1.datos.restaurantes.RestaurantesRepositorio
import com.example.app_bocado1.modelo.ResumenCalificacion
import com.example.app_bocado1.modelo.Restaurante
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout

class GuardadosViewModel : ViewModel() {

    private val favoritosRepositorio = FavoritosRepositorio()
    private val restaurantesRepositorio = RestaurantesRepositorio()
    private val opinionesRepositorio = OpinionesRepositorio()

    var cargando by mutableStateOf(true)
        private set
    var error by mutableStateOf("")
        private set
    var restaurantes by mutableStateOf<List<Restaurante>>(emptyList())
        private set
    var resumenes by mutableStateOf<Map<String, ResumenCalificacion>>(emptyMap())
        private set
    var mensaje by mutableStateOf("")
        private set

    private var uidCargado: String? = null

    init {
        viewModelScope.launch {
            EventosDatos.favoritos.drop(1).collect {
                uidCargado?.let { recargar(it) }
            }
        }
    }

    fun cargar(uid: String, forzar: Boolean = false) {
        if (uid.isEmpty() || (!forzar && uid == uidCargado)) return
        uidCargado = uid
        viewModelScope.launch {
            cargando = true
            recargar(uid)
        }
    }

    private suspend fun recargar(uid: String) {
        error = ""
        try {
            val ids = favoritosRepositorio.obtenerIds(uid).toSet()
            val guardados = if (ids.isEmpty()) {
                emptyList()
            } else {
                restaurantesRepositorio.obtenerTodos().filter { it.id in ids }
            }
            restaurantes = guardados
            cargando = false
            resumenes = if (guardados.isEmpty()) {
                emptyMap()
            } else {
                opinionesRepositorio.obtenerResumenes(guardados.map { it.id })
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            cargando = false
            if (restaurantes.isEmpty()) {
                error = "No se pudieron cargar tus guardados. Revisa tu conexión e inténtalo de nuevo."
            }
        }
    }

    fun quitar(uid: String, restaurante: Restaurante) {
        val anteriores = restaurantes
        restaurantes = anteriores.filter { it.id != restaurante.id }

        viewModelScope.launch {
            try {
                withTimeout(TIEMPO_ESPERA_MS) { favoritosRepositorio.quitar(uid, restaurante.id) }
            } catch (e: TimeoutCancellationException) {
                restaurantes = anteriores
                mensaje = "La conexión está muy lenta. No se pudo quitar de guardados."
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                restaurantes = anteriores
                mensaje = e.mensajeFirestore()
            }
        }
    }

    fun limpiarMensaje() {
        mensaje = ""
    }

    private companion object {
        const val TIEMPO_ESPERA_MS = 15_000L
    }
}
