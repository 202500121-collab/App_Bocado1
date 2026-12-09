package com.example.app_bocado1.datos.opiniones

import android.util.Log
import com.example.app_bocado1.datos.Colecciones
import com.example.app_bocado1.datos.EventosDatos
import com.example.app_bocado1.datos.aOpinion
import com.example.app_bocado1.datos.esperar
import com.example.app_bocado1.modelo.Opinion
import com.example.app_bocado1.modelo.ResumenCalificacion
import com.google.firebase.firestore.AggregateField
import com.google.firebase.firestore.AggregateSource
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope

class OpinionesRepositorio(
    db: FirebaseFirestore = FirebaseFirestore.getInstance()
) {
    private val coleccion = db.collection(Colecciones.OPINIONES)

    private val campoPromedio = AggregateField.average("estrellas")
    private val campoCantidad = AggregateField.count()

    suspend fun guardar(
        restauranteId: String,
        uid: String,
        autorNombreUsuario: String,
        estrellas: Int,
        comentario: String
    ) {
        require(estrellas in 1..5) { "Las estrellas deben estar entre 1 y 5" }
        val texto = comentario.trim()
        require(texto.length <= LIMITE_COMENTARIO) { "El comentario es demasiado largo" }

        val referencia = coleccion.document(Colecciones.idOpinion(restauranteId, uid))
        if (referencia.get().esperar().exists()) {
            referencia.update(
                mapOf(
                    "estrellas" to estrellas,
                    "comentario" to texto,
                    "actualizadoEn" to FieldValue.serverTimestamp()
                )
            ).esperar()
        } else {
            referencia.set(
                mapOf(
                    "restauranteId" to restauranteId,
                    "uid" to uid,
                    "autorNombreUsuario" to autorNombreUsuario,
                    "estrellas" to estrellas,
                    "comentario" to texto,
                    "creadoEn" to FieldValue.serverTimestamp(),
                    "actualizadoEn" to FieldValue.serverTimestamp()
                )
            ).esperar()
        }
        EventosDatos.opinionesCambiaron()
    }

    suspend fun eliminar(restauranteId: String, uid: String) {
        coleccion.document(Colecciones.idOpinion(restauranteId, uid)).delete().esperar()
        EventosDatos.opinionesCambiaron()
    }

    suspend fun obtener(restauranteId: String, uid: String): Opinion? =
        coleccion.document(Colecciones.idOpinion(restauranteId, uid)).get().esperar()
            .takeIf { it.exists() }?.aOpinion()


    suspend fun obtenerDeRestaurante(restauranteId: String): List<Opinion> =
        coleccion.whereEqualTo("restauranteId", restauranteId)
            .limit(LIMITE_CONSULTA)
            .get().esperar().documents
            .mapNotNull { it.aOpinion() }
            .sortedByDescending { it.actualizadaEn }

    suspend fun obtenerDeUsuario(uid: String): List<Opinion> =
        coleccion.whereEqualTo("uid", uid)
            .limit(LIMITE_CONSULTA)
            .get().esperar().documents
            .mapNotNull { it.aOpinion() }
            .sortedByDescending { it.actualizadaEn }

    suspend fun obtenerResumen(restauranteId: String): ResumenCalificacion {
        val resultado = coleccion.whereEqualTo("restauranteId", restauranteId)
            .aggregate(campoPromedio, campoCantidad)
            .get(AggregateSource.SERVER).esperar()
        return ResumenCalificacion(
            promedio = resultado.getDouble(campoPromedio) ?: 0.0,
            cantidad = resultado.getLong(campoCantidad) ?: 0L
        )
    }

    suspend fun obtenerResumenes(restauranteIds: List<String>): Map<String, ResumenCalificacion> =
        coroutineScope {
            restauranteIds.map { id ->
                async {
                    try {
                        id to obtenerResumen(id)
                    } catch (e: CancellationException) {
                        throw e
                    } catch (e: Exception) {
                        Log.w("Bocado", "No se pudo calcular el promedio de $id", e)
                        null
                    }
                }
            }.awaitAll().filterNotNull().toMap()
        }

    companion object {
        const val LIMITE_COMENTARIO = 500
        private const val LIMITE_CONSULTA = 100L
    }
}
