package com.example.app_bocado1.datos

import com.google.android.gms.tasks.Task
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlinx.coroutines.suspendCancellableCoroutine

suspend fun <T> Task<T>.esperar(): T = suspendCancellableCoroutine { continuacion ->
    addOnSuccessListener { resultado -> continuacion.resume(resultado) }
    addOnFailureListener { error -> continuacion.resumeWithException(error) }
    addOnCanceledListener { continuacion.cancel() }
}
