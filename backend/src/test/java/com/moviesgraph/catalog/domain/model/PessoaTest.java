package com.moviesgraph.catalog.domain.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PessoaTest {

    @Test
    void deveCriarPessoaValida() {
        Pessoa pessoa = new Pessoa(
            1L, "Christopher Nolan"
        );

        assertEquals(1L, pessoa.getId());
        assertEquals(
            "Christopher Nolan",
            pessoa.getNome()
        );
    }

    @Test
    void deveRejeitarIdInvalido() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Pessoa(-1L, "Nolan")
        );
    }

    @Test
    void deveRejeitarNomeVazio() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Pessoa(1L, "")
        );
    }

    @Test
    void deveRejeitarNomeNulo() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Pessoa(1L, null)
        );
    }

    @Test
    void deveNormalizarNome() {
        Pessoa pessoa = new Pessoa(
            1L, "  Christopher Nolan  "
        );

        assertEquals(
            "Christopher Nolan",
            pessoa.getNome()
        );
    }
}
