package com.digitalarcadev2.ms_transaccion.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.digitalarcadev2.ms_transaccion.DTO.JuegoExternoDTO;

@Service
public class JuegoExternoService {

    @Autowired
    private WebClient.Builder webClientBuilder;

    @Value("${ms-catalogo.url}")
    private String catalogoUrl;

    public JuegoExternoDTO buscarPorId(Integer id_juego) {
        try{
            return webClientBuilder.build()
                    .get()
                    .uri(catalogoUrl + "/api/v1/juegos/" + id_juego)
                    .retrieve()
                    .bodyToMono(JuegoExternoDTO.class)
                    .block();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
            
        }
    }
}
