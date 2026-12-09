package com.example.app_bocado1.datos.usuarios

import com.example.app_bocado1.datos.Colecciones
import com.example.app_bocado1.datos.EventosDatos
import com.example.app_bocado1.datos.aPerfil
import com.example.app_bocado1.datos.esperar
import com.example.app_bocado1.modelo.PerfilUsuario
import com.example.app_bocado1.modelo.UsuarioSesion
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore

class UsuariosRepositorio(
    db: FirebaseFirestore = FirebaseFirestore.getInstance()
) {
    private val coleccion = db.collection(Colecciones.USUARIOS)

    suspend fun asegurarPerfil(sesion: UsuarioSesion) {
        val referencia = coleccion.document(sesion.uid)
        if (referencia.get().esperar().exists()) return

        val nombreUsuario = sesion.nombreUsuario.take(LIMITE_USUARIO).ifBlank { "usuario" }
        referencia.set(
            mapOf(
                "nombreUsuario" to nombreUsuario,
                "nombre" to nombreUsuario,
                "biografia" to "",
                "creadoEn" to FieldValue.serverTimestamp()
            )
        ).esperar()
    }

    suspend fun obtenerPerfil(uid: String): PerfilUsuario? =
        coleccion.document(uid).get().esperar().takeIf { it.exists() }?.aPerfil()

    suspend fun actualizarPerfil(uid: String, nombre: String, biografia: String) {
        coleccion.document(uid).update(
            mapOf(
                "nombre" to nombre.trim().take(LIMITE_NOMBRE),
                "biografia" to biografia.trim().take(LIMITE_BIOGRAFIA)
            )
        ).esperar()
        EventosDatos.perfilCambio()
    }

    companion object {
        const val LIMITE_USUARIO = 30
        const val LIMITE_NOMBRE = 50
        const val LIMITE_BIOGRAFIA = 200
    }
}
