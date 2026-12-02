package com.techlab.articulo.services;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.techlab.articulo.dtos.ArticuloRequest;
import com.techlab.articulo.dtos.ArticuloResponse;
import com.techlab.articulo.entities.Articulo;
import com.techlab.articulo.entities.Categoria;
import com.techlab.articulo.entities.Etiqueta;
import com.techlab.articulo.entities.Proveedor;
import com.techlab.articulo.exceptions.DuplicateResourceException;
import com.techlab.articulo.exceptions.ResourceNotFoundException;
import com.techlab.articulo.mappers.ArticuloMapper;
import com.techlab.articulo.repositories.ArticuloRepository;
import com.techlab.articulo.repositories.CategoriaRepository;
import com.techlab.articulo.repositories.EtiquetaRepository;
import com.techlab.articulo.repositories.ProveedorRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ArticuloService {

    private final ArticuloRepository articuloRepository;
    private final CategoriaRepository categoriaRepository;
    private final ProveedorRepository proveedorRepository;
    private final EtiquetaRepository etiquetaRepository;
    private final ArticuloMapper articuloMapper;

    private Articulo buscarPorId(Long id){
        return articuloRepository.findById(id).orElseThrow(()
    -> new ResourceNotFoundException("Articulo", id));
    }

    @Transactional(readOnly = true)
    public List<ArticuloResponse> listar(){
        return articuloRepository.findAll().stream().map(a -> articuloMapper.toResponse(a)).toList();
    }

    @Transactional(readOnly = true)
    public List<ArticuloResponse> listarArticulosActivos(){
        return articuloRepository.findByActivo(true).stream().map(a -> articuloMapper.toResponse(a)).toList();
    }

    @Transactional(readOnly = true)
    public List<ArticuloResponse> listarArticulosDadoDeBaja(){
        return articuloRepository.findByActivo(false).stream().map(a -> articuloMapper.toResponse(a)).toList();
    }

    @Transactional(readOnly = true)
    public ArticuloResponse obtenerPorId(Long id){
        return articuloMapper.toResponse(buscarPorId(id));
    }

    @Transactional
    public ArticuloResponse crear(ArticuloRequest request){
        if (articuloRepository.existsByCodigoUnico(request.codigoUnico())) {
            throw new DuplicateResourceException("Articulo", "codigoUnico", request.codigoUnico());
        }
        Categoria categoria = categoriaRepository.findById(request.categoriaId()).orElseThrow(() -> new ResourceNotFoundException("Categoria", request.categoriaId()));
        
        Set<Long> etiquetasId = 
        request.etiquetaIds() == null ? new HashSet<>() : request.etiquetaIds();
        Set<Etiqueta> etiquetas  = new  HashSet<>(etiquetaRepository.findAllById(etiquetasId));
        if(etiquetas.size()<etiquetasId.size()){
            throw new ResourceNotFoundException("Etiqueta", etiquetasId);
        }
        Set<Long> proveedoresId =
        request.proveedorIds() == null ? new HashSet<>() : request.proveedorIds();
        Set<Proveedor> proveedores = new HashSet<>(proveedorRepository.findAllById(proveedoresId));
        if(proveedores.size()<proveedoresId.size()){
            throw new ResourceNotFoundException("Proveedor", proveedoresId);
        }
        Articulo articulo = articuloMapper.toArticulo(request, categoria, proveedores, etiquetas);
        Articulo guardado = articuloRepository.save(articulo);
        return articuloMapper.toResponse(guardado);
    }

    @Transactional
    public ArticuloResponse editar(Long id,ArticuloRequest request){
        Articulo articulo = buscarPorId(id);
        if(articuloRepository.findByCodigoUnico(request.codigoUnico()).filter(codigoEncontrado -> !codigoEncontrado.getId().equals(id)).isPresent()){
            throw new DuplicateResourceException("Articulo", "codigoUnico", request.codigoUnico());
        }
        Set<Long> etiquetasId = 
        request.etiquetaIds() == null ? new HashSet<>() : request.etiquetaIds();
        Categoria categoria = categoriaRepository.findById(request.categoriaId()).orElseThrow(() -> new ResourceNotFoundException("Categoria", request.categoriaId()));
        Set<Etiqueta> etiquetas  = new  HashSet<>(etiquetaRepository.findAllById(etiquetasId));
        if(etiquetas.size()<etiquetasId.size()){
            throw new ResourceNotFoundException("Etiqueta", etiquetasId);
        }
        Set<Long> proveedoresId =
        request.proveedorIds() == null ? new HashSet<>() : request.proveedorIds();
        Set<Proveedor> proveedores = new HashSet<>(proveedorRepository.findAllById(proveedoresId));
        if(proveedores.size()<proveedoresId.size()){
            throw new ResourceNotFoundException("Proveedor", proveedoresId);
        }
        articuloMapper.updateArticulo(articulo, request, categoria, proveedores, etiquetas);
        return articuloMapper.toResponse(articulo); 
    }

    @Transactional
    public void eliminar(Long id){
        Articulo articulo = buscarPorId(id);
        articulo.setActivo(false);
    }

    @Transactional
    public void reactivar(Long id){
        Articulo articulo = buscarPorId(id);
        articulo.setActivo(true);
    }
}
