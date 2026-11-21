package com.techlab.articulo.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.techlab.articulo.dtos.ItemResponse;
import com.techlab.articulo.dtos.NombreRequest;
import com.techlab.articulo.entities.Etiqueta;
import com.techlab.articulo.exceptions.BusinessRuleException;
import com.techlab.articulo.exceptions.DuplicateResourceException;
import com.techlab.articulo.exceptions.ResourceNotFoundException;
import com.techlab.articulo.mappers.NombreMapper;
import com.techlab.articulo.repositories.ArticuloRepository;
import com.techlab.articulo.repositories.EtiquetaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EtiquetaService {
    private final EtiquetaRepository etiquetaRepository;
    private final ArticuloRepository articuloRepository;
    private final NombreMapper nombreMapper;

    @Transactional(readOnly = true)
    public List<ItemResponse> listar(){
        return etiquetaRepository.findAll().stream().map(p -> nombreMapper.toResponse(p)).toList();
    }

    private Etiqueta buscarPorId(Long id){
        return etiquetaRepository.findById(id).orElseThrow(()
            -> new ResourceNotFoundException("Etiqueta", id));
    }

    @Transactional(readOnly = true)
    public ItemResponse obtenerPorId(Long id){
        return nombreMapper.toResponse(buscarPorId(id));
    }

    @Transactional
    public ItemResponse crear(NombreRequest request){
        if(etiquetaRepository.existsByNombre(request.nombre())){
            throw new DuplicateResourceException("Etiqueta","nombre",request.nombre());
        }
        Etiqueta etiqueta = nombreMapper.toEtiqueta(request);
        Etiqueta guardada = etiquetaRepository.save(etiqueta);
        return nombreMapper.toResponse(guardada);
    }

    @Transactional
    public ItemResponse editar(Long id, NombreRequest request){
        Etiqueta actual = buscarPorId(id);
        if(etiquetaRepository.findByNombre(request.nombre()).filter(etiquetaEncontrada -> !etiquetaEncontrada.getId().equals(id)).isPresent()){
            
            throw new DuplicateResourceException("Etiqueta","nombre",request.nombre());
        }
        nombreMapper.updateEtiqueta(actual, request);
        return nombreMapper.toResponse(actual);
    }

    @Transactional
    public void eliminar(Long id){
        Etiqueta actual = buscarPorId(id);
        if(articuloRepository.existsByEtiquetasId(actual.getId())){
            throw new BusinessRuleException("No se puede eliminar la etiqueta porque tiene artículos asociados");
        }
        etiquetaRepository.delete(actual);
    }
}
