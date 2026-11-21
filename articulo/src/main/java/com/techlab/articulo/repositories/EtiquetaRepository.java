package com.techlab.articulo.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.techlab.articulo.entities.Etiqueta;

@Repository 
public interface EtiquetaRepository extends JpaRepository<Etiqueta,Long>{

    boolean existsByNombre(String nombre);
    Optional<Etiqueta> findByNombre(String nombre);
}
