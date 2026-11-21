package com.techlab.articulo.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record NombreRequest(
    @NotBlank(message = "El nombre es obligatorio")
    @Size(max=80)
    String nombre
) {}
