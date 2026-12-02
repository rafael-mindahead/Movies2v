package com.moviesgraph.catalog.domain.model;

public class Pessoa {
    private final long id;
    private final String nome;
    public Pessoa(long id, String nome){
        if (id <= 0){
            throw new IllegalArgumentException("ID invalido");
        }
        if ( nome == null || nome.isBlank()){
            throw new IllegalArgumentException("Nome da pessoa obrigatorio");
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
