package com.techlab.articulo.repositories;

import com.techlab.articulo.entities.Categoria;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository 
public interface CategoriaRepository extends JpaRepository<Categoria, Long>{

    boolean existsByNombre(String nombre);
    Optional<Categoria> findByNombre(String nombre);
}
