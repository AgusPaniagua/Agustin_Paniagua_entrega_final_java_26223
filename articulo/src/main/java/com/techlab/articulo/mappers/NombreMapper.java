package com.techlab.articulo.mappers;

import org.springframework.stereotype.Component;

import com.techlab.articulo.dtos.ItemResponse;
import com.techlab.articulo.dtos.NombreRequest;
import com.techlab.articulo.entities.Categoria;
import com.techlab.articulo.entities.Etiqueta;
import com.techlab.articulo.entities.Proveedor;

@Component 
public class NombreMapper {
    public Categoria toCategoria(NombreRequest request){
        return Categoria.builder().nombre(request.nombre()).build();
    }
    public ItemResponse toResponse(Categoria categoria){
        return new ItemResponse(categoria.getId(),categoria.getNombre());
    }
    public void updateCategoria(Categoria categoria, NombreRequest request){
        categoria.setNombre(request.nombre());
    }
    public Proveedor toProveedor(NombreRequest request){
        return Proveedor.builder().nombre(request.nombre()).build();
    }
    public ItemResponse toResponse(Proveedor proveedor){
        return new ItemResponse(proveedor.getId(),proveedor.getNombre());
    }
    public void updateProveedor(Proveedor proveedor, NombreRequest request){
        proveedor.setNombre(request.nombre());
    }
    public Etiqueta toEtiqueta(NombreRequest request){
        return Etiqueta.builder().nombre(request.nombre()).build();
    }
    public ItemResponse toResponse(Etiqueta etiqueta){
        return new ItemResponse(etiqueta.getId(),etiqueta.getNombre());
    }
    public void updateEtiqueta(Etiqueta etiqueta, NombreRequest request){
        etiqueta.setNombre(request.nombre());
    }
}
