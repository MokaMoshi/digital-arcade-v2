package com.digitalarcadev2.ms_transaccion.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.digitalarcadev2.ms_transaccion.DTO.UsuarioExternoDTO;

@Service
public class UsuarioExternoService {

    @Autowired
    private WebClient.Builder webClientBuilder;

    @Value("${ms-usuarios.url}")
    private String usuarioUrl;

    public UsuarioExternoDTO buscarPorId(Integer id_usuario) {
        try {
            return webClientBuilder.build()
                    .get()
                    .uri(usuarioUrl + "/api/v1/usuario/" + id_usuario)
                    .retrieve()
                    .bodyToMono(UsuarioExternoDTO.class)
                    .block();

        } catch (Exception e) {
            return null;
        }
    }
}