package com.example.app_bocado1.datos

import com.example.app_bocado1.modelo.Opinion
import com.example.app_bocado1.modelo.PerfilUsuario
import com.example.app_bocado1.modelo.Restaurante
import com.google.firebase.firestore.DocumentSnapshot


internal fun DocumentSnapshot.aPerfil(): PerfilUsuario? {
    val usuario = getString("nombreUsuario") ?: return null
    return PerfilUsuario(
        uid = id,
        nombreUsuario = usuario,
        nombre = getString("nombre").orEmpty(),
        biografia = getString("biografia").orEmpty()
    )
}

internal fun DocumentSnapshot.aRestaurante(): Restaurante? {
    val nombre = getString("nombre") ?: return null
    return Restaurante(
        id = id,
        nombre = nombre,
        categoria = getString("categoria").orEmpty(),
        descripcion = getString("descripcion").orEmpty(),
        direccion = getString("direccion").orEmpty(),
        telefono = getString("telefono").orEmpty(),
        horario = getString("horario").orEmpty(),
        fotos = (get("fotos") as? List<*>)?.filterIsInstance<String>().orEmpty(),
        destacado = getBoolean("destacado") ?: false,
        esDemo = getBoolean("esDemo") ?: false
    )
}

internal fun DocumentSnapshot.aOpinion(): Opinion? {
    val estrellas = getLong("estrellas")?.toInt() ?: return null
    return Opinion(
        id = id,
        restauranteId = getString("restauranteId").orEmpty(),
        uid = getString("uid").orEmpty(),
        autorNombreUsuario = getString("autorNombreUsuario").orEmpty(),
        estrellas = estrellas,
        comentario = getString("comentario").orEmpty(),
        creadaEn = getTimestamp("creadoEn")?.toDate()?.time ?: 0L,
        actualizadaEn = getTimestamp("actualizadoEn")?.toDate()?.time ?: 0L
    )
}
