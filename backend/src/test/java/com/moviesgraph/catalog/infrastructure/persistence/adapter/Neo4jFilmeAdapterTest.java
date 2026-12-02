package com.moviesgraph.catalog.infrastructure.persistence.adapter;
import com.moviesgraph.catalog.domain.model.Filme;
import com.moviesgraph.catalog.infrastructure.persistence.node.FilmeNode;
import com.moviesgraph.catalog.infrastructure.persistence.repository.SpringDataFilmeRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class Neo4jFilmeAdapterTest {

    private SpringDataFilmeRepository repository;
    private Neo4jFilmeAdapter adapter;

    @BeforeEach
    void setUp() {

        repository = mock(
            SpringDataFilmeRepository.class
        );

        adapter = new Neo4jFilmeAdapter(repository);
    }

    @Test
    void deveRetornarFilmeExistente() {

        FilmeNode node = new FilmeNode(
            1L,
            "TESTE",
            "001",
            "Interstellar",
            2014,
            "Filme de ficção científica",
            null
        );

        when(repository.findById(1L))
            .thenReturn(Optional.of(node));

        Optional<Filme> resultado =
            adapter.findById(1L);

        assertTrue(resultado.isPresent());

        Filme filme = resultado.orElseThrow();

        assertEquals(1L, filme.getId());
        assertEquals("Interstellar", filme.getTitulo());
        assertEquals(2014, filme.getAno());
        assertEquals("TESTE", filme.getFonte());
        assertEquals("001", filme.getIdExterno());
        assertEquals(
            "Filme de ficção científica",
            filme.getSinopse()
        );
        assertNull(filme.getImagem());

        verify(repository).findById(1L);
    }

    @Test
    void deveRetornarVazioQuandoNaoEncontrado() {

        when(repository.findById(999L))
            .thenReturn(Optional.empty());

        Optional<Filme> resultado =
            adapter.findById(999L);

        assertTrue(resultado.isEmpty());

        verify(repository).findById(999L);
    }

    @Test
    void deveRejeitarDadosInvalidosDoBanco() {

        FilmeNode node = new FilmeNode(
            1L,
            "TESTE",
            "001",
            "",
            2014,
            null,
            null
        );

        when(repository.findById(1L))
            .thenReturn(Optional.of(node));

        assertThrows(
            IllegalArgumentException.class,
            () -> adapter.findById(1L)
        );
    }
}
