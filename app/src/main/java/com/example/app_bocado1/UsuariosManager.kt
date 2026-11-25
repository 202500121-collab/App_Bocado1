package com.example.app_bocado1

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import org.mindrot.jbcrypt.BCrypt

data class Usuario(
    val id: Int,
    val usuario: String,
    val correo: String,
    val password: String
)

object UsuariosJSON {
    private const val ARCHIVO = "usuarios.json"

    fun obtenerUsuarios(context: Context): MutableList<Usuario> {
        val lista = mutableListOf<Usuario>()
        try {
            val contenido = context.openFileInput(ARCHIVO).bufferedReader().use { it.readText() }
            val usuarios = JSONObject(contenido).getJSONArray("usuarios")
            for (i in 0 until usuarios.length()) {
                val objeto = usuarios.getJSONObject(i)
                lista.add(
                    Usuario(
                        id = objeto.getInt("id"),
                        usuario = objeto.getString("usuario"),
                        correo = objeto.optString("correo", ""),
                        password = objeto.getString("password")
                    )
                )
            }
        } catch (e: Exception) {}
        return lista
    }

    fun guardarUsuarios(context: Context, lista: List<Usuario>) {
        val usuariosJSON = JSONArray()
        lista.forEach { usuario ->
            val objeto = JSONObject().apply {
                put("id", usuario.id)
                put("usuario", usuario.usuario)
                put("correo", usuario.correo)
                put("password", usuario.password)
            }
            usuariosJSON.put(objeto)
        }
        val jsonPrincipal = JSONObject().apply { put("usuarios", usuariosJSON) }
        context.openFileOutput(ARCHIVO, Context.MODE_PRIVATE).bufferedWriter().use {
            it.write(jsonPrincipal.toString(4))
        }
    }

    fun registrarUsuario(context: Context, nombre: String, usuario: String, correo: String, password: String): String {
        val lista = obtenerUsuarios(context)
        if (lista.any { it.correo.equals(correo, ignoreCase = true) }) {
            return "Ese correo electrónico ya está registrado"
        }
        val passwordHash = BCrypt.hashpw(password, BCrypt.gensalt(12))
        val nuevoUsuario = Usuario(
            id = (lista.maxOfOrNull { it.id } ?: 0) + 1,
            usuario = usuario,
            correo = correo,
            password = passwordHash
        )
        lista.add(nuevoUsuario)
        guardarUsuarios(context, lista)
        return "REGISTRO_CORRECTO"
    }

    fun obtenerUsuarioPorCorreo(context: Context, correo: String): Usuario? {
        return obtenerUsuarios(context).find { it.correo.equals(correo, ignoreCase = true) }
    }

    fun verificarLogin(context: Context, correo: String, password: String): Boolean {
        val lista = obtenerUsuarios(context)
        val usuarioEncontrado = lista.find { it.correo.equals(correo, ignoreCase = true) } ?: return false
        return try {
            BCrypt.checkpw(password, usuarioEncontrado.password)
        } catch (e: IllegalArgumentException) {
            false
        }
    }
}