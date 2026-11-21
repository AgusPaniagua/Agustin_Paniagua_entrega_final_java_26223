package com.techlab.articulo.dtos;

import java.math.BigDecimal;
import java.util.Set;

public record ArticuloResponse(
    Long id,
    String titulo,
    String descripcion,
    BigDecimal precio,
    String codigoUnico,
    boolean activo,
    int stock,
    ItemResponse itemCategoria,
    Set<ItemResponse> itemProveedor,
    Set<ItemResponse> itemEtiqueta,
    String imagenUrl
) {}
