
package com.example.app_bocado1

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@Composable
fun UsuariosAPI(onVolver: () -> Unit) {

    var usuarios by remember { mutableStateOf<List<UsuarioApi>>(emptyList()) }
    var cargando by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf("") }
    var nombre by remember { mutableStateOf("") }
    var username by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }
    var idEditar by remember { mutableStateOf<Int?>(null) }
    val scope = rememberCoroutineScope()
    val repository = remember { UsuarioRepository() }

    LaunchedEffect(Unit) {
        try {
            usuarios = repository.obtenerUsuarios()
                .map { usuario ->
                    usuario.copy(
                        name = usuario.name + " --Hernandez--"
                    )
                }
        } catch (e: Exception) {
            error = "Error al obtener usuarios: ${e.message}"
        } finally {
            cargando = false
        }
    }
    fun limpiarFormulario() {
        nombre = ""
        username = ""
        correo = ""
        telefono = ""
        idEditar = null
    }
    suspend fun registrarUsuario() {
        try {
            val nuevoUsuario = UsuarioApi(
                name = nombre + "--Hernandez--",
                username = username,
                email = correo,
                phone = telefono
            )
            val respuesta = repository.crearUsuario(nuevoUsuario)
            usuarios = usuarios + respuesta
            mensaje = "Usuario creado correctamente"
            limpiarFormulario()
        } catch (e: Exception) {
            mensaje = "Error al crear: ${e.message}"
        }
    }
    suspend fun actualizarUsuario() {
        try {
            val id = idEditar ?: return
            val usuarioActualizado = UsuarioApi(
                id = id,
                name = nombre,
                username = username,
                email = correo,
                phone = telefono
            )

            val respuesta = repository.actualizarUsuario(id, usuarioActualizado)
            usuarios = usuarios.map {
                if (it.id == id) respuesta else it
            }
            mensaje = "Usuario actualizado correctamente"
            limpiarFormulario()

        } catch (e: Exception) {
            mensaje = "Error al actualizar: ${e.message}"
        }
    }
    suspend fun eliminarUsuario(id: Int) {
        try {
            repository.eliminarUsuario(id)
            usuarios = usuarios.filter {
                it.id != id
            }
            mensaje = "Usuario eliminado correctamente"

        } catch (e: Exception) {
            mensaje = "Error al eliminar: ${e.message}"
        }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Usuarios de la API",
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = onVolver) {
            Text("Volver")
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = if (idEditar == null)
                "Registrar nuevo usuario"
            else
                "Editar usuario",
            style = MaterialTheme.typography.titleLarge
        )
        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            label = { Text("Usuario") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = correo,
            onValueChange = { correo = it },
            label = { Text("Correo") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = telefono,
            onValueChange = { telefono = it },
            label = { Text("Teléfono") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                if (
                    nombre.isNotBlank() &&
                    username.isNotBlank() &&
                    correo.isNotBlank() &&
                    telefono.isNotBlank()
                ) {
                    scope.launch {
                        if (idEditar == null) {
                            registrarUsuario()
                        } else {
                            actualizarUsuario()
                        }
                    }
                } else {
                    mensaje = "Completa todos los campos"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                if (idEditar == null)
                    "Registrar usuario"
                else
                    "Guardar cambios"
            )
        }
        if (idEditar != null) {
            TextButton(
                onClick = { limpiarFormulario() }
            ) {
                Text("Cancelar edición")
            }
        }
        Text(text = mensaje)
        Spacer(modifier = Modifier.height(8.dp))
        if (cargando) {
            CircularProgressIndicator()
        } else if (error.isNotEmpty()) {
            Text(error)
        } else {

            Text(
                text = "Lista de usuarios",
                style = MaterialTheme.typography.titleLarge
            )
            LazyColumn {
                items(usuarios) { usuario ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text("ID: ${usuario.id}")
                            Text("Nombre: ${usuario.name}")
                            Text("Usuario: ${usuario.username}")
                            Text("Correo: ${usuario.email}")
                            Text("Teléfono: ${usuario.phone}")

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement =
                                    Arrangement.SpaceBetween
                            ) {

                                Button(
                                    onClick = {
                                        idEditar = usuario.id
                                        nombre = usuario.name
                                        username = usuario.username
                                        correo = usuario.email
                                        telefono = usuario.phone
                                    }
                                ) {
                                    Text("Editar")
                                }

                                Button(
                                    onClick = {
                                        val id = usuario.id
                                        if (id != null) {
                                            scope.launch {
                                                eliminarUsuario(id)
                                            }
                                        }
                                    }
                                ) {
                                    Text("Eliminar")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
