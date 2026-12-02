package com.moviesgraph.catalog.domain.repository;

import com.moviesgraph.catalog.domain.model.Filme;

import java.util.Optional;;

public interface FilmeRepository {
    Optional<Filme> findById(long id);
}
