package com.techlab.articulo.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.techlab.articulo.dtos.ItemResponse;
import com.techlab.articulo.dtos.NombreRequest;
import com.techlab.articulo.entities.Proveedor;
import com.techlab.articulo.exceptions.BusinessRuleException;
import com.techlab.articulo.exceptions.DuplicateResourceException;
import com.techlab.articulo.exceptions.ResourceNotFoundException;
import com.techlab.articulo.mappers.NombreMapper;
import com.techlab.articulo.repositories.ArticuloRepository;
import com.techlab.articulo.repositories.ProveedorRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProveedorService {
    private final ProveedorRepository proveedorRepository;
    private final ArticuloRepository articuloRepository;
    private final NombreMapper nombreMapper;

    @Transactional(readOnly = true)
    public List<ItemResponse> listar(){
        return proveedorRepository.findAll().stream().map(p -> nombreMapper.toResponse(p)).toList();
    }

    private Proveedor buscarPorId(Long id){
        return proveedorRepository.findById(id).orElseThrow(()
            -> new ResourceNotFoundException("Proveedor", id));
    }

    @Transactional(readOnly = true)
    public ItemResponse obtenerPorId(Long id){
        return nombreMapper.toResponse(buscarPorId(id));
    }

    @Transactional
    public ItemResponse crear(NombreRequest request){
        if(proveedorRepository.existsByNombre(request.nombre())){
            throw new DuplicateResourceException("Proveedor","nombre",request.nombre());
        }
        Proveedor proveedor = nombreMapper.toProveedor(request);
        Proveedor guardado = proveedorRepository.save(proveedor);
        return nombreMapper.toResponse(guardado);
    }

    @Transactional
    public ItemResponse editar(Long id, NombreRequest request){
        Proveedor actual = buscarPorId(id);
        if(proveedorRepository.findByNombre(request.nombre()).filter(proveedorEncontrado -> !proveedorEncontrado.getId().equals(id)).isPresent()){
            
            throw new DuplicateResourceException("Proveedor","nombre",request.nombre());
        }
        nombreMapper.updateProveedor(actual, request);
        return nombreMapper.toResponse(actual);
    }

    @Transactional
    public void eliminar(Long id){
        Proveedor actual = buscarPorId(id);
        if(articuloRepository.existsByProveedoresId(actual.getId())){
            throw new BusinessRuleException("No se puede eliminar el proveedor porque tiene artículos asociados");
        }
        proveedorRepository.delete(actual);
    }
}
