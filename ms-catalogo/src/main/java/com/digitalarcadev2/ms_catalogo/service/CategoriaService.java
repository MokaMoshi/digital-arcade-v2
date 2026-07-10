package com.digitalarcadev2.ms_catalogo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.digitalarcadev2.ms_catalogo.DTO.CategoriaDTO;
import com.digitalarcadev2.ms_catalogo.exception.RecursoNoEncontradoException;
import com.digitalarcadev2.ms_catalogo.model.Categoria;
import com.digitalarcadev2.ms_catalogo.repository.CategoriaRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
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
        Categoria c = categoriaRepository.findById(id_categoria).orElseThrow(() -> new RecursoNoEncontradoException("Categoría no encontrada"));

        return convertirDTO(c);
    }

    public Categoria buscarEntidadPorId(Integer id_categoria) {
        return categoriaRepository.findById(id_categoria).orElseThrow(() -> new RecursoNoEncontradoException("Categoria no encontrada"));
    }

    public CategoriaDTO guardar(Categoria nuevaCategoria) {
        log.info("Creando Categoría con datos: {}", nuevaCategoria);
        Categoria categoriaGuardada = categoriaRepository.save(nuevaCategoria);

        CategoriaDTO dto = convertirDTO(categoriaGuardada);
        log.info("Categoría creada con id {}", dto.getId_categoria());
        return dto;
    }

    public CategoriaDTO actualizar(Integer id_categoria, CategoriaDTO categoriaDTO){
        log.info("Actualizando Categoría con id {}", id_categoria);
        Categoria c = categoriaRepository.findById(id_categoria).orElseThrow(() -> new RecursoNoEncontradoException("Categoría no encontrada"));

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
        log.info("Eliminando Categoría con id {}", id_categoria);
        Categoria c = categoriaRepository.findById(id_categoria).orElseThrow(() -> new RecursoNoEncontradoException("Categoría no encontrada"));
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
