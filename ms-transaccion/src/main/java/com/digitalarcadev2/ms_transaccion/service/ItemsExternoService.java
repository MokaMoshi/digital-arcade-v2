package com.digitalarcadev2.ms_transaccion.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.digitalarcadev2.ms_transaccion.DTO.ItemsExternoDTO;
import com.digitalarcadev2.ms_transaccion.DTO.ItemsExternoRelacionDTO;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ItemsExternoService {

    @Autowired
    private WebClient.Builder webClientBuilder;

    @Autowired
    private JuegoExternoService juegoExternoService;

    @Autowired
    private ItemExternoService itemExternoService;

    @Value("${ms-catalogo.url}")
    private String catalogoUrl;

    public ItemsExternoDTO buscarPorId(Integer id_items) {
        try{

            ItemsExternoRelacionDTO itemsRelacion = webClientBuilder.build()
                    .get()
                    .uri(catalogoUrl + "/api/v1/juego-items/" + id_items)
                    .retrieve()
                    .bodyToMono(ItemsExternoRelacionDTO.class)
                    .block();
            
            if (itemsRelacion == null) {
                return null;
            }

            ItemsExternoDTO dto = new ItemsExternoDTO();
            dto.setId_items(itemsRelacion.getId_items());
            dto.setJuego(juegoExternoService.buscarPorId(itemsRelacion.getId_juego_fk()));
            dto.setItem(itemExternoService.buscarPorId(itemsRelacion.getId_item_fk()));
            return dto;

        } catch (Exception e) {
            log.error("Error al consultar items externo con id {}: {}", id_items, e.getMessage());
            return null;
        }
    }
}
