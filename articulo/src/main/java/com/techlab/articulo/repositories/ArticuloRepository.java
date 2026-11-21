package com.techlab.articulo.repositories;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.techlab.articulo.entities.Articulo;


@Repository
public interface ArticuloRepository extends JpaRepository<Articulo, Long> {

    List<Articulo> findByTituloContainingIgnoreCase(String titulo);
    List<Articulo> findByActivo(boolean activo);
    Optional<Articulo> findByCodigoUnico(String codigoUnico);
    boolean existsByCodigoUnico(String codigoUnico);
    List<Articulo> findByCategoriaId(Long id);
    boolean existsByCategoriaId(Long id);
    boolean existsByProveedoresId(Long id);
    boolean existsByEtiquetasId(Long id);
    List<Articulo> findByPrecioBetween(BigDecimal minimo, BigDecimal maximo);
    
}