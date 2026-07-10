package com.digitalarcadev2.ms_transaccion.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.digitalarcadev2.ms_transaccion.DTO.ItemExternoDTO;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ItemExternoService {

    @Autowired
    private WebClient.Builder webClientBuilder;

    @Value("${ms-catalogo.url}")
    private String catalogoUrl;

    public ItemExternoDTO buscarPorId(Integer id_item) {
        try {
            return webClientBuilder.build()
                    .get()
                    .uri(catalogoUrl + "/api/v1/items/" + id_item)
                    .retrieve()
                    .bodyToMono(ItemExternoDTO.class)
                    .block();

        } catch (Exception e) {
            log.error("Error al consultar item externo con id {}: {}", id_item, e.getMessage());
            return null;
        }
    }
}

