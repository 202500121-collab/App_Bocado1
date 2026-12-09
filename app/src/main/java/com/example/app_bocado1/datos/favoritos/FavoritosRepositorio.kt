package com.example.app_bocado1.datos.favoritos

import com.example.app_bocado1.datos.Colecciones
import com.example.app_bocado1.datos.EventosDatos
import com.example.app_bocado1.datos.esperar
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore

class FavoritosRepositorio(
    db: FirebaseFirestore = FirebaseFirestore.getInstance()
) {
    private val coleccion = db.collection(Colecciones.FAVORITOS)

    suspend fun agregar(uid: String, restauranteId: String) {
        coleccion.document(Colecciones.idFavorito(uid, restauranteId)).set(
            mapOf(
                "uid" to uid,
                "restauranteId" to restauranteId,
                "creadoEn" to FieldValue.serverTimestamp()
            )
        ).esperar()
        EventosDatos.favoritosCambiaron()
    }

    suspend fun quitar(uid: String, restauranteId: String) {
        coleccion.document(Colecciones.idFavorito(uid, restauranteId)).delete().esperar()
        EventosDatos.favoritosCambiaron()
    }

    suspend fun esFavorito(uid: String, restauranteId: String): Boolean =
        coleccion.document(Colecciones.idFavorito(uid, restauranteId)).get().esperar().exists()

    suspend fun obtenerIds(uid: String): List<String> =
        coleccion.whereEqualTo("uid", uid).get().esperar().documents
            .mapNotNull { it.getString("restauranteId") }
}
