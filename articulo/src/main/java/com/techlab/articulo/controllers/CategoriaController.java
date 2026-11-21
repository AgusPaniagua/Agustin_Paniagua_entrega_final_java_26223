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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.techlab.articulo.dtos.ItemResponse;
import com.techlab.articulo.dtos.NombreRequest;
import com.techlab.articulo.services.CategoriaService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/categorias")
@RequiredArgsConstructor
public class CategoriaController {
    private final CategoriaService categoriaService;

    @GetMapping()
    public List<ItemResponse> listar(){
        return categoriaService.listarItem();
    }

    @GetMapping("/{id}")
    public ItemResponse obtenerPorId(@PathVariable Long id){
        return categoriaService.obtenerPorId(id);
    }

    @PostMapping
    public ResponseEntity<ItemResponse> crear(@RequestBody  @Valid NombreRequest request){
        ItemResponse nuevaCategoria = categoriaService.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaCategoria);
    }

    @PutMapping("/{id}")
    public ItemResponse editar(@PathVariable Long id,@RequestBody @Valid NombreRequest request){
        return categoriaService.editar(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        categoriaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
