package com.digitalarcadev2.ms_transaccion.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfig {
    
    @Bean
    public OpenAPI digitalArcadeAPI() {

    return new OpenAPI()
            .info(new Info()
                    .title("Digital Arcade - Microservicio Transacción")
                    .description("API REST encargada de administrar las transacciones de los usuarios.")
                    .version("1.0"));           
    }
    
}
