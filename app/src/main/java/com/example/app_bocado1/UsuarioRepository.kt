package com.example.app_bocado1

class UsuarioRepository {

    private val api = RetrofitInstance.usuarioService
    suspend fun obtenerUsuarios(): List<UsuarioApi> {
        return api.obtenerUsuarios()
    }
    suspend fun obtenerUsuario(id: Int): UsuarioApi {
        return api.obtenerUsuario(id)
    }
    suspend fun crearUsuario(usuario: UsuarioApi): UsuarioApi {
        return api.crearUsuario(usuario)
    }
    suspend fun actualizarUsuario(
        id: Int,
        usuario: UsuarioApi
    ): UsuarioApi {
        return api.actualizarUsuario(id, usuario)
    }
    suspend fun eliminarUsuario(id: Int) {api.eliminarUsuario(id)}
}
