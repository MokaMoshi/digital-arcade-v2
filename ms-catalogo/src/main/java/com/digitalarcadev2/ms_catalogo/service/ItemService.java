package com.digitalarcadev2.ms_catalogo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.digitalarcadev2.ms_catalogo.DTO.ItemDTO;
import com.digitalarcadev2.ms_catalogo.exception.RecursoNoEncontradoException;
import com.digitalarcadev2.ms_catalogo.model.Item;
import com.digitalarcadev2.ms_catalogo.repository.ItemRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ItemService {
    @Autowired
    private ItemRepository itemRepository;

    public List<ItemDTO> obtenerTodos() {
        List<ItemDTO> listaDTOs = new ArrayList<>();
        List<Item> listaItems = itemRepository.findAll();

        for (Item i : listaItems){
            listaDTOs.add(convertirDTO(i));
        }
        
        return listaDTOs;
    }

    public ItemDTO buscarPorId(Integer id_item) {
        Item i = itemRepository.findById(id_item).orElseThrow(() -> new RecursoNoEncontradoException("Item no encontrado"));

        return convertirDTO(i);
    }

    public Item buscarEntidadPorId(Integer id_item) {
        return itemRepository.findById(id_item).orElseThrow(() -> new RecursoNoEncontradoException("Item no encontrado"));
    }

    public ItemDTO guardar(Item nuevoItem) {
        log.info("Creando Ítem con datos: {}", nuevoItem);
        Item itemGuardado = itemRepository.save(nuevoItem);

        ItemDTO dto = convertirDTO(itemGuardado);
        log.info("Ítem creado con id {}", dto.getId_item());
        return dto;
    }

    public ItemDTO actualizar(Integer id_item, ItemDTO itemDTO){
        log.info("Actualizando Ítem con id {}", id_item);
        Item i = itemRepository.findById(id_item).orElseThrow(() -> new RecursoNoEncontradoException("Item no encontrado"));

        if (itemDTO.getNombre() != null) {
            i.setNombre(itemDTO.getNombre());
        }

        if (itemDTO.getDescripcion() != null) {
            i.setDescripcion(itemDTO.getDescripcion());
        }

        if (itemDTO.getRareza() != null) {
            i.setRareza(itemDTO.getRareza());
        }

        if (itemDTO.getPrecio() != null) {
            i.setPrecio(itemDTO.getPrecio());
        }

        if (itemDTO.getStock() != null) {
            i.setStock(itemDTO.getStock());
        }

        if (itemDTO.getEstado() != null) {
            i.setEstado(itemDTO.getEstado());
        }
        
        Item itemActualizado = itemRepository.save(i);
        
        return convertirDTO(itemActualizado);
    }

    public String eliminar(Integer id_item) {
        log.info("Eliminando Ítem con id {}", id_item);
        Item i = itemRepository.findById(id_item).orElseThrow(() -> new RecursoNoEncontradoException("Item no encontrado"));
        itemRepository.delete(i);

        return "Item eliminado exitosamente";
    }

    private ItemDTO convertirDTO(Item i) {
        ItemDTO dto = new ItemDTO();
        dto.setId_item(i.getId_item());
        dto.setNombre(i.getNombre());
        dto.setDescripcion(i.getDescripcion());
        dto.setRareza(i.getRareza());
        dto.setPrecio(i.getPrecio());
        dto.setStock(i.getStock());
        dto.setEstado(i.getEstado());

        return dto;
    }
}
