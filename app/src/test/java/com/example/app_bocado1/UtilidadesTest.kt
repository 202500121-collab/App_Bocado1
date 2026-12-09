package com.example.app_bocado1

import com.example.app_bocado1.datos.Colecciones
import com.example.app_bocado1.navegacion.Rutas
import com.example.app_bocado1.util.sinAcentos
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class UtilidadesTest {

    @Test
    fun buscador_ignoraAcentosYMayusculas() {
        assertEquals("la pergola", "La Pérgola".sinAcentos())
        assertEquals("cafeteria", "CAFETERÍA".sinAcentos())
        assertTrue("Taquería El Gordo".sinAcentos().contains("taqueria"))
    }

    @Test
    fun idDeOpinion_unicoPorRestauranteYUsuario() {
        assertEquals("el_patio_abc123", Colecciones.idOpinion("el_patio", "abc123"))
        assertEquals(
            Colecciones.idOpinion("el_patio", "abc123"),
            Colecciones.idOpinion("el_patio", "abc123")
        )
        assertFalse(
            Colecciones.idOpinion("el_patio", "abc123") == Colecciones.idOpinion("el_patio", "xyz789")
        )
    }

    @Test
    fun idDeFavorito_empiezaConElUidDelUsuario() {
        // Las reglas de seguridad exigen que el ID empiece con el uid de quien guarda.
        assertEquals("abc123_el_patio", Colecciones.idFavorito("abc123", "el_patio"))
        assertTrue(Colecciones.idFavorito("abc123", "el_patio").startsWith("abc123_"))
    }

    @Test
    fun rutas_seArmanCorrectamente() {
        assertEquals("detalle/el_patio", Rutas.detalle("el_patio"))
        assertEquals("opinar?restauranteId=el_patio", Rutas.opinar("el_patio"))
    }

    @Test
    fun menuInferior_tieneLasCuatroPestanas() {
        assertEquals(
            setOf(Rutas.INICIO, Rutas.GUARDADOS, Rutas.OPINAR, Rutas.PERFIL),
            Rutas.conMenuInferior
        )
        assertFalse(Rutas.EDITAR_PERFIL in Rutas.conMenuInferior)
    }
}
