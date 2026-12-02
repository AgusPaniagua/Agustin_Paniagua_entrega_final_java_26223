package com.techlab.articulo.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.techlab.articulo.dtos.ArticuloRequest;
import com.techlab.articulo.dtos.ArticuloResponse;
import com.techlab.articulo.services.ArticuloService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/articulos")
@RequiredArgsConstructor
public class ArticuloController {
    private final ArticuloService articuloService;

    @GetMapping
    public List<ArticuloResponse> listarTodos(){
        return articuloService.listar();
    }

    @GetMapping("/activos")
    public List<ArticuloResponse> listarActivos(){
        return articuloService.listarArticulosActivos();
    }

    @GetMapping("/dados-de-baja")
    public List<ArticuloResponse> listarDadosDeBaja(){
        return articuloService.listarArticulosDadoDeBaja();
    }

    @GetMapping("/{id}")
    public ArticuloResponse obtenerPorId(@PathVariable Long id){
        return articuloService.obtenerPorId(id);
    }
    
    @PostMapping
    public ResponseEntity<ArticuloResponse> crear(@RequestBody  @Valid ArticuloRequest request){
        ArticuloResponse nuevoArticulo = articuloService.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoArticulo);
    }

    @PutMapping("/{id}")
    public ArticuloResponse editar(@PathVariable Long id,@RequestBody @Valid ArticuloRequest request){
        return articuloService.editar(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        articuloService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/reactivar")
    public ResponseEntity<Void> reactivar(@PathVariable Long id){
        articuloService.reactivar(id);
        return ResponseEntity.noContent().build();
    }

}
