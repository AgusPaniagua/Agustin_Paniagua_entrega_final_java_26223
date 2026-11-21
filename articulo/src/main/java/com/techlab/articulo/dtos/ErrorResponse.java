package com.techlab.articulo.dtos;

import java.time.LocalDateTime;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ErrorResponse(
    LocalDateTime timestamp,
	int status,
	String error,
	String message,
	String path,
	Map<String, String> fieldErrors
) {}
