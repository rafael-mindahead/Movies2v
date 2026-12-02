package com.moviesgraph.catalog.domain.model;

public class Genero {
    private final long id;
    private final String nome;

    public Genero(long id, String nome){
        if (id <= 0){
            throw new IllegalArgumentException("ID invalido");
        }
        if ( nome == null || nome.isBlank()){
            throw new IllegalArgumentException("Nome do genero obrigatorio");
        }
        this.id = id;
        this.nome = nome.strip();
    }
    public long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }
}
