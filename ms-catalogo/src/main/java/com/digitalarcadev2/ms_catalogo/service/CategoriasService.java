package com.digitalarcadev2.ms_catalogo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.digitalarcadev2.ms_catalogo.DTO.CategoriasDTO;
import com.digitalarcadev2.ms_catalogo.exception.RecursoNoEncontradoException;
import com.digitalarcadev2.ms_catalogo.model.Categoria;
import com.digitalarcadev2.ms_catalogo.model.Categorias;
import com.digitalarcadev2.ms_catalogo.model.Item;
import com.digitalarcadev2.ms_catalogo.repository.CategoriasRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class CategoriasService {

    @Autowired
    private CategoriasRepository categoriasRepository;

    @Autowired
    private CategoriaService categoriaService;

    @Autowired
    private ItemService itemService;

    public List<CategoriasDTO> obtenerTodos() {
        List<CategoriasDTO> listaDTOs = new ArrayList<>();
        List<Categorias> listaCategorias = categoriasRepository.findAll();

        for (Categorias c : listaCategorias){
            listaDTOs.add(convertirDTO(c));
        }
        
        return listaDTOs;
    }

    public CategoriasDTO buscarPorId(Integer id_categorias) {
        Categorias c = categoriasRepository.findById(id_categorias).orElseThrow(() -> new RecursoNoEncontradoException("Relación Categoría-Item no encontrada"));

        return convertirDTO(c);
    }

    public CategoriasDTO guardar(Categorias nuevaCategorias) {
        log.info("Creando Relación Categoría-Item con datos: {}", nuevaCategorias);
        Categorias categoriasGuardada = categoriasRepository.save(nuevaCategorias);

        CategoriasDTO dto = convertirDTO(categoriasGuardada);
        log.info("Relación Categoría-Item creada con id {}", dto.getId_categorias());
        return dto;
    }

    public CategoriasDTO actualizar(Integer id_categorias, CategoriasDTO categoriasDTO){
        log.info("Actualizando Relación Categoría-Item con id {}", id_categorias);
        Categorias c = categoriasRepository.findById(id_categorias).orElseThrow(() -> new RecursoNoEncontradoException("Relación Categoría-Item no encontrada"));

        if (categoriasDTO.getId_categoria_fk() != null) {
            
            Categoria categoria = categoriaService.buscarEntidadPorId(categoriasDTO.getId_categoria_fk());
            
            c.setCategoria(categoria);
        }

        if (categoriasDTO.getId_item_fk() != null) {
            Item item = itemService.buscarEntidadPorId(categoriasDTO.getId_item_fk());

            c.setItem(item);
        }
        
        Categorias categoriasActualizada = categoriasRepository.save(c);
        
        return convertirDTO(categoriasActualizada);
    }

    public String eliminar(Integer id_categorias) {
        log.info("Eliminando Relación Categoría-Item con id {}", id_categorias);
        Categorias c = categoriasRepository.findById(id_categorias).orElseThrow(() -> new RecursoNoEncontradoException("Relación Categoría-Item no encontrada"));
        categoriasRepository.delete(c);

        return "Relación Categoría-Item eliminada exitosamente";
    }

    private CategoriasDTO convertirDTO(Categorias c) {
        CategoriasDTO dto = new CategoriasDTO();
        dto.setId_categorias(c.getId_categorias());

        try {
            dto.setId_categoria_fk(c.getCategoria().getId_categoria());
        } catch(Exception e) {
            dto.setId_categoria_fk(null);
        }

        try {
            dto.setId_item_fk(c.getItem().getId_item());
        } catch (Exception e) {
            dto.setId_item_fk(null);
        }
        
        return dto;
    }
}
