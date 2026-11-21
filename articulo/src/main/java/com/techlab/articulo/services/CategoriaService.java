package com.techlab.articulo.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.techlab.articulo.dtos.ItemResponse;
import com.techlab.articulo.dtos.NombreRequest;
import com.techlab.articulo.entities.Categoria;
import com.techlab.articulo.exceptions.BusinessRuleException;
import com.techlab.articulo.exceptions.DuplicateResourceException;
import com.techlab.articulo.exceptions.ResourceNotFoundException;
import com.techlab.articulo.mappers.NombreMapper;
import com.techlab.articulo.repositories.ArticuloRepository;
import com.techlab.articulo.repositories.CategoriaRepository;

import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoriaService {
    private final CategoriaRepository categoriaRepository;
    private final ArticuloRepository articuloRepository;
    private final NombreMapper nombreMapper;

    @Transactional(readOnly = true)
    public List<ItemResponse> listarItem(){
        return categoriaRepository.findAll().stream().map(c -> nombreMapper.toResponse(c)).toList();
    }

    private Categoria buscarPorId(Long id){
        return categoriaRepository.findById(id).orElseThrow(()
            -> new ResourceNotFoundException("Categoria", id));
    }

    @Transactional(readOnly = true)
    public ItemResponse obtenerPorId(Long id){
        return nombreMapper.toResponse(buscarPorId(id));
    }

    @Transactional
    public ItemResponse crear(NombreRequest request){
        if(categoriaRepository.existsByNombre(request.nombre())){
            throw new DuplicateResourceException("Categoria","nombre",request.nombre());
        }
        Categoria categoria = nombreMapper.toCategoria(request);
        Categoria guardada = categoriaRepository.save(categoria);
        return nombreMapper.toResponse(guardada);
    }

    @Transactional
    public ItemResponse editar(Long id, NombreRequest request){
        Categoria actual = buscarPorId(id);
        if(categoriaRepository.findByNombre(request.nombre()).filter(categoriaEncontrada -> !categoriaEncontrada.getId().equals(id)).isPresent()){
            
            throw new DuplicateResourceException("Categoria","nombre",request.nombre());
        }
        nombreMapper.updateCategoria(actual, request);
        return nombreMapper.toResponse(actual);
    }

    @Transactional
    public void eliminar(Long id){
        Categoria actual = buscarPorId(id);
        if(articuloRepository.existsByCategoriaId(actual.getId())){
            throw new BusinessRuleException("No se puede eliminar la categoría porque tiene artículos asociados");
        }
        categoriaRepository.delete(actual);
    }
}
