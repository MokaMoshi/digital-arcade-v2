package com.digitalarcadev2.ms_catalogo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.digitalarcadev2.ms_catalogo.DTO.ImagenDTO;
import com.digitalarcadev2.ms_catalogo.exception.RecursoNoEncontradoException;
import com.digitalarcadev2.ms_catalogo.model.Imagen;
import com.digitalarcadev2.ms_catalogo.model.Item;
import com.digitalarcadev2.ms_catalogo.repository.ImagenRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ImagenService {

    @Autowired
    private ImagenRepository imagenRepository;

    @Autowired
    private ItemService itemService;

    public List<ImagenDTO> obtenerTodos() {
        List<ImagenDTO> listaDTOs = new ArrayList<>();
        List<Imagen> listaImagenes = imagenRepository.findAll();

        for (Imagen i : listaImagenes){
            listaDTOs.add(convertirDTO(i));
        }
        
        return listaDTOs;
    }

    public ImagenDTO buscarPorId(Integer id_imagen) {
        Imagen i = imagenRepository.findById(id_imagen).orElseThrow(() -> new RecursoNoEncontradoException("Imagen no encontrada"));

        return convertirDTO(i);
    }

    public ImagenDTO guardar(Imagen nuevaImagen) {
        log.info("Creando Imagen con datos: {}", nuevaImagen);
        Imagen imagenGuardada = imagenRepository.save(nuevaImagen);

        ImagenDTO dto = convertirDTO(imagenGuardada);
        log.info("Imagen creada con id {}", dto.getId_imagen());
        return dto;
    }

    public ImagenDTO actualizar(Integer id_imagen, ImagenDTO imagenDTO){
        log.info("Actualizando Imagen con id {}", id_imagen);
        Imagen i = imagenRepository.findById(id_imagen).orElseThrow(() -> new RecursoNoEncontradoException("Imagen no encontrada"));

        if (imagenDTO.getNombre() != null) {
            i.setNombre(imagenDTO.getNombre());
        }

        if (imagenDTO.getUrl() != null) {
            i.setUrl(imagenDTO.getUrl());
        }

        if (imagenDTO.getDescripcion() != null) {
            i.setDescripcion(imagenDTO.getDescripcion());
        }

        if (imagenDTO.getId_item_fk() != null) {
            Item item = itemService.buscarEntidadPorId(imagenDTO.getId_item_fk());   
            i.setItem(item);
        }
        
        Imagen imagenActualizada = imagenRepository.save(i);    
        
        return convertirDTO(imagenActualizada);        
    }

    public String eliminar(Integer id_imagen) {
        log.info("Eliminando Imagen con id {}", id_imagen);
        Imagen i = imagenRepository.findById(id_imagen).orElseThrow(() -> new RecursoNoEncontradoException("Imagen no encontrada"));
        imagenRepository.delete(i);

        return "Imagen eliminada exitosamente";
    }

    private ImagenDTO convertirDTO(Imagen i) {
        ImagenDTO dto = new ImagenDTO();
        dto.setId_imagen(i.getId_imagen());
        dto.setNombre(i.getNombre());
        dto.setUrl(i.getUrl());
        dto.setDescripcion(i.getDescripcion());

        try {
            dto.setId_item_fk(i.getItem().getId_item());
        } catch(Exception e) {
            dto.setId_item_fk(null);
        }
        
        return dto;
    }
}
