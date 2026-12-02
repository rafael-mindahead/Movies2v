package com.moviesgraph.catalog.domain.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GeneroTest {

    @Test
    void deveCriarGeneroValido() {
        Genero genero = new Genero(1L, "Ação");

        assertEquals(1L, genero.getId());
        assertEquals("Ação", genero.getNome());
    }

    @Test
    void deveRejeitarIdInvalido() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Genero(0L, "Ação")
        );
    }

    @Test
    void deveRejeitarNomeVazio() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Genero(1L, "")
        );
    }

    @Test
    void deveRejeitarNomeNulo() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Genero(1L, null)
        );
    }

    @Test
    void deveNormalizarNome() {
        Genero genero = new Genero(1L, "  Ação  ");

        assertEquals("Ação", genero.getNome());
    }
}
