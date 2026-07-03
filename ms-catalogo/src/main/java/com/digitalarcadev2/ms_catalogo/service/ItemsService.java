package com.digitalarcadev2.ms_catalogo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.digitalarcadev2.ms_catalogo.DTO.ItemsDTO;
import com.digitalarcadev2.ms_catalogo.model.Items;
import com.digitalarcadev2.ms_catalogo.model.Juego;
import com.digitalarcadev2.ms_catalogo.model.Item;
import com.digitalarcadev2.ms_catalogo.repository.ItemsRepository;

@Service
public class ItemsService {

    @Autowired
    private ItemsRepository itemsRepository;

    @Autowired
    private JuegoService juegoService;

    @Autowired
    private ItemService itemService;

    public List<ItemsDTO> obtenerTodos() {
        List<ItemsDTO> listaDTOs = new ArrayList<>();
        List<Items> listaItems = itemsRepository.findAll();

        for (Items i : listaItems){
            listaDTOs.add(convertirDTO(i));
        }
        
        return listaDTOs;
    }

    public ItemsDTO buscarPorId(Integer id_items) {
        Items i = itemsRepository.findById(id_items).orElseThrow(() -> new RuntimeException("Relación Item-Juego no encontrado"));
        
        return convertirDTO(i);
    }

    public ItemsDTO guardar(Items nuevoItems) {
        Items itemsGuardado = itemsRepository.save(nuevoItems);
        
        return convertirDTO(itemsGuardado);
    }

    public ItemsDTO actualizar(Integer id_items, ItemsDTO itemsDTO){
        Items i = itemsRepository.findById(id_items).orElseThrow(() -> new RuntimeException("Relación Item-Juego no encontrado"));

        if (itemsDTO.getId_juego_fk() != null) {
            Juego juego = juegoService.buscarEntidadPorId(itemsDTO.getId_juego_fk());
            
            i.setJuego(juego);
        }

        if (itemsDTO.getId_item_fk() != null) {
            Item item = itemService.buscarEntidadPorId(itemsDTO.getId_item_fk());

            i.setItem(item);
        }
        
        Items itemsActualizado = itemsRepository.save(i);
        
        return convertirDTO(itemsActualizado);
        
    }

    public String eliminar(Integer id_items) {
        Items i = itemsRepository.findById(id_items).orElseThrow(() -> new RuntimeException("Relación Item-Juego no encontrado"));
        itemsRepository.delete(i);

        return "Relación Item-Juego eliminado exitosamente";
    }

    private ItemsDTO convertirDTO(Items i) {
        ItemsDTO dto = new ItemsDTO();
        dto.setId_items(i.getId_items());

        try {
            dto.setId_juego_fk(i.getJuego().getId_juego());
        } catch(Exception e) {
            dto.setId_juego_fk(null);
        }

        try {
            dto.setId_item_fk(i.getItem().getId_item());
        } catch (Exception e) {
            dto.setId_item_fk(null);
        }
        
        return dto;
    }
}
