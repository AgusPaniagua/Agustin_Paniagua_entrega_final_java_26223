package com.techlab.articulo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

import com.techlab.articulo.entities.Proveedor;

@Repository 
public interface ProveedorRepository extends JpaRepository<Proveedor, Long>{

    boolean existsByNombre(String nombre);
    Optional<Proveedor> findByNombre(String nombre);

}
