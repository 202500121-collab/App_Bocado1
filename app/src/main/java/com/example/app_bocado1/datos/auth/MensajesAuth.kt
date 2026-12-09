package com.example.app_bocado1.datos.auth

import com.google.firebase.FirebaseNetworkException
import com.google.firebase.FirebaseTooManyRequestsException
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException

fun Throwable.mensajeAuth(enRegistro: Boolean): String = when (this) {

    is FirebaseAuthWeakPasswordException ->
        "La contraseña es muy débil. Usa al menos 6 caracteres."

    is FirebaseAuthUserCollisionException ->
        "Ese correo electrónico ya está registrado"

    is FirebaseAuthInvalidUserException,
    is FirebaseAuthInvalidCredentialsException ->
        if (enRegistro) "Ingresa un correo electrónico válido" else "Correo o contraseña incorrectos"

    is FirebaseNetworkException ->
        "Sin conexión a internet. Revisa tu red e inténtalo de nuevo."

    is FirebaseTooManyRequestsException ->
        "Demasiados intentos. Espera un momento e inténtalo de nuevo."

    else -> "Ocurrió un error inesperado. Inténtalo de nuevo."
}
