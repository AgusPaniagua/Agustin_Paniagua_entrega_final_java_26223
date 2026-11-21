package com.techlab.articulo.dtos;

import java.math.BigDecimal;
import java.util.Set;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ArticuloRequest(
    @NotBlank(message = "El titulo es obligatorio")
    @Size(max = 80, message = "El titulo no puede superar los 80 caracteres")
    String titulo,

    @NotBlank(message = "La descripcion es obligatoria")
    @Size(max = 120, message = "La descripcion no puede superar los 120 caracteres")
    String descripcion,

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.01", message = "El precio debe ser mayor a 0")
    @Digits(integer = 8, fraction = 2, message = "Formato de precio invalido")
    BigDecimal precio,

    @NotBlank(message = "El codigo unico es obligatorio")
    @Size(max = 10, message = "El codigo unico no puede superar los 10 caracteres")
    String codigoUnico,
    
    @NotNull(message = "El stock es obligatorio")
    @Min(value = 0, message = "El stock no puede ser negativo")
    Integer stock,

    @NotNull(message = "La categoria es obligatoria")
    Long categoriaId,

    @NotNull(message = "El proveedor es obligatorio") 
    Set<Long> proveedorIds,

    @NotNull(message = "La etiqueta es obligatoria")
    Set<Long> etiquetaIds,

    @Size(max=255,message = "La url no puede superar los 255 caracteres")
    String imagenUrl
) {}
