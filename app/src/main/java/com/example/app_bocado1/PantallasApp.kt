package com.example.app_bocado1

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun WelcomeScreen(usuario: String, onLogout: () -> Unit, irAPantalla2: () -> Unit) {
    var userText by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = if (userText.isEmpty()) "¡Hola, $usuario! El Sr. Pibble está mimido" else userText,
            fontSize = 20.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        Image(
            painter = painterResource(id = R.drawable.mi_imagen),
            contentDescription = "Imagen personalizada",
            modifier = Modifier.size(150.dp).padding(bottom = 24.dp)
        )
        OutlinedTextField(
            value = userText,
            onValueChange = { userText = it },
            label = { Text("Escribe algo bot") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        }
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedButton(onClick = onLogout, modifier = Modifier.fillMaxWidth()) {
            Text("Cerrar sesión")
        }
    }


