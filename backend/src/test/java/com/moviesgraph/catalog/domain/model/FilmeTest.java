package com.moviesgraph.catalog.domain.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FilmeTest {

    @Test
    void deveCriarFilmeValido() {

        Filme filme = new Filme(
            1L,
            "TESTE",
            "001",
            "Interstellar",
            2014,
            null,
            null
        );

        assertEquals(1L, filme.getId());
        assertEquals("Interstellar", filme.getTitulo());
        assertEquals(2014, filme.getAno());
    }

    @Test
    void deveRejeitarIdInvalido() {

        assertThrows(
            IllegalArgumentException.class,
            () -> new Filme(
                -1L, "TESTE", "001",
                "Interstellar", 2014, null, null
            )
        );
    }

    @Test
    void deveRejeitarTituloVazio() {

        assertThrows(
            IllegalArgumentException.class,
            () -> new Filme(
                1L, "TESTE", "001",
                "", 2014, null, null
            )
        );
    }

    @Test
    void deveRejeitarFonteVazia() {

        assertThrows(
            IllegalArgumentException.class,
            () -> new Filme(
                1L, "", "001",
                "Interstellar", 2014, null, null
            )
        );
    }

    @Test
    void deveRejeitarIdExternoVazio() {

        assertThrows(
            IllegalArgumentException.class,
            () -> new Filme(
                1L, "TESTE", "",
                "Interstellar", 2014, null, null
            )
        );
    }

    @Test
    void deveAceitarAnoDesconhecido() {

        Filme filme = new Filme(
            1L, "TESTE", "001",
            "Filme Teste", null, null, null
        );

        assertNull(filme.getAno());
    }
}
