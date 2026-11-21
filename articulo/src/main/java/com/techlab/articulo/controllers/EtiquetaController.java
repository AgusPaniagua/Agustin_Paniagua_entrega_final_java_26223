package com.techlab.articulo.controllers;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.techlab.articulo.dtos.ItemResponse;
import com.techlab.articulo.dtos.NombreRequest;
import com.techlab.articulo.services.EtiquetaService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/etiquetas")
@RequiredArgsConstructor
public class EtiquetaController {
    private final EtiquetaService etiquetaService;

    @GetMapping()
    public List<ItemResponse> listar(){
        return etiquetaService.listar();
    }

    @GetMapping("/{id}")
    public ItemResponse obtenerPorId(@PathVariable Long id){
        return etiquetaService.obtenerPorId(id);
    }

    @PostMapping
    public ResponseEntity<ItemResponse> crear(@RequestBody  @Valid NombreRequest request){
        ItemResponse nuevaEtiqueta = etiquetaService.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaEtiqueta);
    }

    @PutMapping("/{id}")
    public ItemResponse editar(@PathVariable Long id,@RequestBody @Valid NombreRequest request){
        return etiquetaService.editar(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        etiquetaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
