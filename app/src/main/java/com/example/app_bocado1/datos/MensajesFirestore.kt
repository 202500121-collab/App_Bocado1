package com.example.app_bocado1.datos

import com.google.firebase.firestore.FirebaseFirestoreException

fun Throwable.mensajeFirestore(): String = when {
    this is FirebaseFirestoreException &&
        (code == FirebaseFirestoreException.Code.UNAVAILABLE ||
            code == FirebaseFirestoreException.Code.DEADLINE_EXCEEDED) ->
        "Sin conexión a internet. Revisa tu red e inténtalo de nuevo."

    this is FirebaseFirestoreException &&
        code == FirebaseFirestoreException.Code.PERMISSION_DENIED ->
        "No tienes permiso para hacer esto. Cierra sesión, vuelve a entrar e inténtalo de nuevo."

    else -> "Ocurrió un error inesperado. Inténtalo de nuevo."
}
