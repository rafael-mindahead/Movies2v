package com.moviesgraph.catalog.infrastructure.persistence.mapper;
import com.moviesgraph.catalog.domain.model.Filme;
import com.moviesgraph.catalog.infrastructure.persistence.node.FilmeNode;
public final class FilmeMapper {

    private FilmeMapper() {}

    public static Filme toDomain(FilmeNode node) {

        return new Filme(
            node.id(),
            node.fonte(),
            node.idExterno(),
            node.titulo(),
            node.ano(),
            node.sinopse(),
            node.imagem()
        );
    }
}
