package com.techlab.articulo.mappers;

import java.util.stream.Collectors;
import java.util.Set;

import org.springframework.stereotype.Component;

import com.techlab.articulo.dtos.ArticuloRequest;
import com.techlab.articulo.dtos.ArticuloResponse;
import com.techlab.articulo.entities.Articulo;
import com.techlab.articulo.entities.Categoria;
import com.techlab.articulo.entities.Etiqueta;
import com.techlab.articulo.entities.Imagen;
import com.techlab.articulo.entities.Proveedor;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ArticuloMapper {
    private final NombreMapper nombreMapper;

    public Articulo toArticulo(ArticuloRequest request, Categoria categoria,
                                Set<Proveedor> proveedores, Set<Etiqueta> etiquetas){
        Articulo articulo = Articulo.builder()
            .titulo(request.titulo())
            .descripcion(request.descripcion())
            .precio(request.precio())
            .codigoUnico(request.codigoUnico())
            .stock(request.stock())
            .categoria(categoria)
            .proveedores(proveedores)
            .etiquetas(etiquetas)
            .build();
        
        if(request.imagenUrl() != null && !request.imagenUrl().isBlank()){
            articulo.setImagen(Imagen.builder().url(request.imagenUrl()).build());
        }
        return articulo;
    }
    public void updateArticulo(Articulo articulo, ArticuloRequest request,Categoria categoria,
                                Set<Proveedor> proveedores, Set<Etiqueta> etiquetas){
        articulo.setTitulo(request.titulo());
        articulo.setDescripcion(request.descripcion());
        articulo.setPrecio(request.precio());
        articulo.setCodigoUnico(request.codigoUnico());
        articulo.setStock(request.stock());
        articulo.setCategoria(categoria);
        articulo.getProveedores().clear();
        articulo.getProveedores().addAll(proveedores);
        articulo.getEtiquetas().clear();
        articulo.getEtiquetas().addAll(etiquetas);
        
        String url = request.imagenUrl();
        if(url == null || url.isBlank()){
            articulo.setImagen(null);
        }else if(articulo.getImagen()!=null){
            articulo.getImagen().setUrl(url);
        }else{
            articulo.setImagen(Imagen.builder().url(url).build());
        }
    }
    public ArticuloResponse toResponse(Articulo articulo){
        return new ArticuloResponse(
            articulo.getId(),
            articulo.getTitulo(),
            articulo.getDescripcion(),
            articulo.getPrecio(),
            articulo.getCodigoUnico(),
            articulo.isActivo(),
            articulo.getStock(),
            nombreMapper.toResponse(articulo.getCategoria()),
            articulo.getProveedores().stream().map(p -> nombreMapper.toResponse(p)).collect(Collectors.toSet()),
            articulo.getEtiquetas().stream().map(p -> nombreMapper.toResponse(p)).collect(Collectors.toSet()),
            articulo.getImagen() !=null ? articulo.getImagen().getUrl() : null
        );
    }

}
