package com.example.app_bocado1

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface UsuarioService {
    @GET("users")
    suspend fun obtenerUsuarios(): List<UsuarioApi>

    @GET("users/{id}")
    suspend fun obtenerUsuario(@Path("id") id: Int): UsuarioApi

    @POST("users")
    suspend fun crearUsuario(@Body usuario: UsuarioApi): UsuarioApi

    @PUT("users/{id}")
    suspend fun actualizarUsuario(
        @Path("id") id: Int,
        @Body usuario: UsuarioApi
    ): UsuarioApi

    @DELETE("users/{id}")
    suspend fun eliminarUsuario(@Path("id") id: Int): Response<Void>
}
