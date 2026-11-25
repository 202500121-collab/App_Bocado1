
package com.example.app_bocado1

import android.content.Context

/**
 * Guarda qué usuario tiene la sesión iniciada para no pedir credenciales
 * cada vez que se abre la app. Solo se guarda el id del usuario, nunca la contraseña.
 */
object SesionManager {

    private const val PREFS = "sesion_bocado"
    private const val CLAVE_USUARIO_ID = "usuario_id"

    fun guardarSesion(context: Context, usuario: Usuario) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putInt(CLAVE_USUARIO_ID, usuario.id)
            .apply()
    }

    /** Devuelve el usuario con sesión iniciada, o null si no hay sesión válida. */
    fun obtenerUsuarioActivo(context: Context): Usuario? {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val id = prefs.getInt(CLAVE_USUARIO_ID, -1)

        if (id == -1) return null

        val usuario = UsuariosJSON.obtenerUsuarios(context).find { it.id == id }

        if (usuario == null) {
            cerrarSesion(context)
        }

        return usuario
    }

    fun cerrarSesion(context: Context) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .remove(CLAVE_USUARIO_ID)
            .apply()
    }
}
