package com.example.app_bocado1.ui.pantallas.detalle

import android.util.Log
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
import com.example.app_bocado1.modelo.Opinion
import com.example.app_bocado1.modelo.ResumenCalificacion
import com.example.app_bocado1.modelo.Restaurante
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout

class DetalleViewModel : ViewModel() {

    private val restaurantesRepositorio = RestaurantesRepositorio()
    private val opinionesRepositorio = OpinionesRepositorio()
    private val favoritosRepositorio = FavoritosRepositorio()

    var cargando by mutableStateOf(true)
        private set
    var error by mutableStateOf("")
        private set
    var restaurante by mutableStateOf<Restaurante?>(null)
        private set
    var resumen by mutableStateOf<ResumenCalificacion?>(null)
        private set
    var opiniones by mutableStateOf<List<Opinion>>(emptyList())
        private set
    var errorOpiniones by mutableStateOf(false)
        private set

    var esFavorito by mutableStateOf(false)
        private set
    var cambiandoFavorito by mutableStateOf(false)
        private set
    var errorFavorito by mutableStateOf("")
        private set

    private var idCargado: String? = null

    init {
        // Si cambian las opiniones (por ejemplo, tú publicaste una), se actualiza el detalle.
        viewModelScope.launch {
            EventosDatos.opiniones.drop(1).collect {
                val actual = restaurante ?: return@collect
                cargarOpinionesYResumen(actual.id)
            }
        }
    }

    fun cargar(restauranteId: String, forzar: Boolean = false) {
        if (!forzar && restauranteId == idCargado) return
        idCargado = restauranteId

        viewModelScope.launch {
            cargando = true
            error = ""
            errorOpiniones = false
            try {
                val encontrado = restaurantesRepositorio.obtener(restauranteId)
                if (encontrado == null) {
                    error = "No encontramos este restaurante."
                    cargando = false
                    return@launch
                }
                restaurante = encontrado
                cargando = false

                cargarOpinionesYResumen(restauranteId)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                cargando = false
                error = "No se pudo cargar el restaurante. Revisa tu conexión e inténtalo de nuevo."
            }
        }
    }

    /** Comprueba si el usuario ya tiene guardado este restaurante. */
    fun cargarFavorito(uid: String, restauranteId: String) {
        if (uid.isEmpty()) return
        viewModelScope.launch {
            try {
                esFavorito = favoritosRepositorio.esFavorito(uid, restauranteId)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.w(ETIQUETA, "No se pudo leer el favorito", e)
            }
        }
    }

    /** Guarda el restaurante en favoritos o lo quita, según su estado actual. */
    fun alternarFavorito(uid: String) {
        val actual = restaurante ?: return
        if (uid.isEmpty() || cambiandoFavorito) return

        viewModelScope.launch {
            cambiandoFavorito = true
            try {
                withTimeout(TIEMPO_ESPERA_MS) {
                    if (esFavorito) {
                        favoritosRepositorio.quitar(uid, actual.id)
                    } else {
                        favoritosRepositorio.agregar(uid, actual.id)
                    }
                }
                esFavorito = !esFavorito
            } catch (e: TimeoutCancellationException) {
                errorFavorito = "La conexión está muy lenta. Inténtalo de nuevo."
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                errorFavorito = e.mensajeFirestore()
            } finally {
                cambiandoFavorito = false
            }
        }
    }

    fun limpiarErrorFavorito() {
        errorFavorito = ""
    }

    /**
     * La lista de opiniones y el promedio se piden por separado: si uno falla, el otro se sigue mostrando.
     * Los errores se escriben en Logcat (etiqueta "Bocado") para poder diagnosticarlos.
     */
    private suspend fun cargarOpinionesYResumen(restauranteId: String) {
        try {
            opiniones = opinionesRepositorio.obtenerDeRestaurante(restauranteId)
            errorOpiniones = false
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            errorOpiniones = true
            Log.w(ETIQUETA, "No se pudieron leer las opiniones", e)
        }

        try {
            resumen = opinionesRepositorio.obtenerResumen(restauranteId)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.w(ETIQUETA, "No se pudo calcular el promedio", e)
        }
    }

    private companion object {
        const val ETIQUETA = "Bocado"
        const val TIEMPO_ESPERA_MS = 15_000L
    }
}
