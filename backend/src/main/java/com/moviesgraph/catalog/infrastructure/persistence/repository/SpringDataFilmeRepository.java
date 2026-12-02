package com.moviesgraph.catalog.infrastructure.persistence.repository;
import com.moviesgraph.catalog.infrastructure.persistence.node.FilmeNode;
import org.springframework.data.repository.Repository;
import java.util.Optional;
public interface SpringDataFilmeRepository extends Repository<FilmeNode, Long> {
    Optional<FilmeNode> findById(Long id); 
}
