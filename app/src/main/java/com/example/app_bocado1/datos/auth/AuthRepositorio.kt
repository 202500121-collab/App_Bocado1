package com.example.app_bocado1.datos.auth

import com.example.app_bocado1.datos.esperar
import com.example.app_bocado1.modelo.UsuarioSesion
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.UserProfileChangeRequest
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class AuthRepositorio(
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
) {

    fun sesionActual(): UsuarioSesion? = auth.currentUser?.aUsuarioSesion()

    fun observarSesion(): Flow<UsuarioSesion?> = callbackFlow {
        val oyente = FirebaseAuth.AuthStateListener { firebaseAuth ->
            trySend(firebaseAuth.currentUser?.aUsuarioSesion())
        }
        auth.addAuthStateListener(oyente)
        awaitClose { auth.removeAuthStateListener(oyente) }
    }

    suspend fun iniciarSesion(correo: String, password: String) {
        auth.signInWithEmailAndPassword(correo, password).esperar()
    }

    suspend fun registrar(nombreUsuario: String, correo: String, password: String) {
        val resultado = auth.createUserWithEmailAndPassword(correo, password).esperar()
        val usuario = resultado.user ?: return
        try {
            val cambios = UserProfileChangeRequest.Builder()
                .setDisplayName(nombreUsuario)
                .build()
            usuario.updateProfile(cambios).esperar()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {

        }
    }

    fun cerrarSesion() {
        auth.signOut()
    }
}

private fun FirebaseUser.aUsuarioSesion(): UsuarioSesion {
    val correoUsuario = email.orEmpty()
    val nombre = displayName?.takeIf { it.isNotBlank() } ?: correoUsuario.substringBefore("@")
    return UsuarioSesion(uid = uid, nombreUsuario = nombre, correo = correoUsuario)
}
