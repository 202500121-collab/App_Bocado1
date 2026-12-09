package com.example.app_bocado1.datos.restaurantes

import com.example.app_bocado1.datos.Colecciones
import com.example.app_bocado1.datos.aRestaurante
import com.example.app_bocado1.datos.esperar
import com.example.app_bocado1.modelo.Restaurante
import com.google.firebase.firestore.FirebaseFirestore

class RestaurantesRepositorio(
    db: FirebaseFirestore = FirebaseFirestore.getInstance()
) {
    private val coleccion = db.collection(Colecciones.RESTAURANTES)

    suspend fun obtenerTodos(): List<Restaurante> =
        coleccion.get().esperar().documents
            .mapNotNull { it.aRestaurante() }
            .sortedBy { it.nombre }

    suspend fun obtener(id: String): Restaurante? =
        coleccion.document(id).get().esperar().takeIf { it.exists() }?.aRestaurante()
}
