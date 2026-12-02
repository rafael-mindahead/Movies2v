package com.moviesgraph.catalog.infrastructure.persistence.node;

import org.springframework.data.annotation.Id;
import org.springframework.data.neo4j.core.schema.Node;
@Node("Filme")
public record FilmeNode(
    @Id
    Long id,
    String fonte,
    String idExterno,
    String titulo,
    Integer ano,
    String sinopse,
    String imagem
){}
