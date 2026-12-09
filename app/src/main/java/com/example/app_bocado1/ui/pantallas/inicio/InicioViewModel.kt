package com.example.app_bocado1.ui.pantallas.inicio

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.app_bocado1.datos.EventosDatos
import com.example.app_bocado1.datos.opiniones.OpinionesRepositorio
import com.example.app_bocado1.datos.restaurantes.RestaurantesRepositorio
import com.example.app_bocado1.modelo.ResumenCalificacion
import com.example.app_bocado1.modelo.Restaurante
import com.example.app_bocado1.util.sinAcentos
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.launch

class InicioViewModel : ViewModel() {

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
    var busqueda by mutableStateOf("")
        private set
    var categoria by mutableStateOf<String?>(null)
        private set

    val categorias: List<String>
        get() = restaurantes.map { it.categoria }.filter { it.isNotBlank() }.distinct().sorted()

    val recomendados: List<Restaurante>
        get() = restaurantes.filter { it.destacado }

    val filtrados: List<Restaurante>
        get() {
            val texto = busqueda.trim().sinAcentos()
            return restaurantes.filter { restaurante ->
                (categoria == null || restaurante.categoria == categoria) &&
                    (texto.isEmpty() || restaurante.nombre.sinAcentos().contains(texto))
            }
        }

    init {
        cargar()

        // Cuando alguien publica, edita o elimina una opinión, se actualizan los promedios.
        viewModelScope.launch {
            EventosDatos.opiniones.drop(1).collect {
                if (restaurantes.isNotEmpty()) resumenes = cargarResumenes(restaurantes)
            }
        }
    }

    fun cargar() {
        viewModelScope.launch {
            cargando = true
            error = ""
            try {
                val lista = restaurantesRepositorio.obtenerTodos()
                restaurantes = lista
                cargando = false
                // Los promedios llegan después: la lista se muestra sin esperar.
                resumenes = cargarResumenes(lista)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                cargando = false
                if (restaurantes.isEmpty()) {
                    error = "No se pudo cargar el catálogo. Revisa tu conexión e inténtalo de nuevo."
                }
            }
        }
    }

    fun cambiarBusqueda(texto: String) {
        busqueda = texto
    }

    /** Al tocar la categoría que ya estaba seleccionada, se quita el filtro. */
    fun seleccionarCategoria(nueva: String?) {
        categoria = if (nueva == categoria) null else nueva
    }

    private suspend fun cargarResumenes(
        lista: List<Restaurante>
    ): Map<String, ResumenCalificacion> = try {
        opinionesRepositorio.obtenerResumenes(lista.map { it.id })
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        emptyMap()
    }
}
