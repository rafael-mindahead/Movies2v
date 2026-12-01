package com.moviesgraph.catalog.domain.model;

public class Filme {
    private final long id;
    private final String fonte;
    private final String idExterno;
    private final String titulo;
    private final Integer ano;
    private final String sinopse;
    private final String imagem;

    public Filme(long id, String fonte, String idExterno, String titulo, Integer ano, String sinopse, String imagem){
        if (id <= 0){
            throw new IllegalArgumentException("ID invalido");
        }
        if ( titulo == null || titulo.isBlank()){
            throw new IllegalArgumentException("Titulo invalido");
        }
        if (fonte == null || fonte.isBlank()){
            throw new IllegalArgumentException("Fonte invalida");
        }
        if (idExterno == null || idExterno.isBlank()){
            throw new IllegalArgumentException("ID externo invalido");
        }
        this.id = id;
        this.fonte = fonte;
        this.idExterno = idExterno;
        this.titulo = titulo;
        this.ano = ano;
        this.sinopse = sinopse;
        this.imagem = imagem;
    }
    public long getId() {
        return id;
    }

    public String getFonte() {
        return fonte;
    }

    public String getIdExterno() {
        return idExterno;
    }

    public String getTitulo() {
        return titulo;
    }

    public Integer getAno() {
        return ano;
    }

    public String getSinopse() {
        return sinopse;
    }

    public String getImagem() {
        return imagem;
    }
}
