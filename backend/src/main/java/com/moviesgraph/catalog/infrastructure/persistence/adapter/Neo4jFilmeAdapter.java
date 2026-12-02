package com.moviesgraph.catalog.infrastructure.persistence.adapter;

import com.moviesgraph.catalog.domain.model.Filme;
import com.moviesgraph.catalog.domain.repository.FilmeRepository;
import com.moviesgraph.catalog.infrastructure.persistence.mapper.FilmeMapper;
import com.moviesgraph.catalog.infrastructure.persistence.repository.SpringDataFilmeRepository;

import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class Neo4jFilmeAdapter
        implements FilmeRepository {

    private final SpringDataFilmeRepository repository;

    public Neo4jFilmeAdapter(
        SpringDataFilmeRepository repository
    ) {
        this.repository = repository;
    }

    @Override
    public Optional<Filme> findById(long id) {

        return repository.findById(id)
                .map(FilmeMapper::toDomain);
    }
}
