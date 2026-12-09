package com.example.app_bocado1.util

import java.text.Normalizer

/** Minúsculas y sin acentos, para buscar sin importar cómo escribió el usuario. */
fun String.sinAcentos(): String =
    Normalizer.normalize(this, Normalizer.Form.NFD)
        .replace(Regex("\\p{Mn}+"), "")
        .lowercase()
