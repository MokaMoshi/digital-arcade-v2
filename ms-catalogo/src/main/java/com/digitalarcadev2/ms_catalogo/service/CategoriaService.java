package com.digitalarcadev2.ms_catalogo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.digitalarcadev2.ms_catalogo.DTO.CategoriaDTO;
import com.digitalarcadev2.ms_catalogo.model.Categoria;
import com.digitalarcadev2.ms_catalogo.repository.CategoriaRepository;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;
    
    public List<CategoriaDTO> obtenerTodos() {
        List<CategoriaDTO> listaDTOs = new ArrayList<>();
        List<Categoria> listaCategorias = categoriaRepository.findAll();

        for (Categoria c : listaCategorias){
            listaDTOs.add(convertirDTO(c));
        }
        
        return listaDTOs;
    }

    public CategoriaDTO buscarPorId(Integer id_categoria) {
        Categoria c = categoriaRepository.findById(id_categoria).orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
        
        return convertirDTO(c);
    }

    public Categoria buscarEntidadPorId(Integer id_categoria) {
        return categoriaRepository.findById(id_categoria).orElseThrow(() -> new RuntimeException("Categoria no encontrada"));
    }

    public CategoriaDTO guardar(Categoria nuevaCategoria) {
        Categoria categoriaGuardada = categoriaRepository.save(nuevaCategoria);
        
        return convertirDTO(categoriaGuardada);
    }

    public CategoriaDTO actualizar(Integer id_categoria, CategoriaDTO categoriaDTO){
        Categoria c = categoriaRepository.findById(id_categoria).orElseThrow(() -> new RuntimeException("Categoría no encontrada"));

        if (categoriaDTO.getNombre() != null) {
            c.setNombre(categoriaDTO.getNombre());
        }

        if (categoriaDTO.getDescripcion() != null) {
            c.setDescripcion(categoriaDTO.getDescripcion());
        }

        Categoria categoriaActualizada = categoriaRepository.save(c);

        return convertirDTO(categoriaActualizada);
    }

    public String eliminar(Integer id_categoria) {
        Categoria c = categoriaRepository.findById(id_categoria).orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
        categoriaRepository.delete(c);

        return "Categoría eliminada exitosamente";
    }

    private CategoriaDTO convertirDTO(Categoria c) {
        CategoriaDTO dto = new CategoriaDTO();
        dto.setId_categoria(c.getId_categoria());
        dto.setNombre(c.getNombre());
        dto.setDescripcion(c.getDescripcion());

        return dto;
    }
}
