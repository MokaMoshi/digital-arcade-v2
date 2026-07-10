package com.digitalarcadev2.ms_catalogo.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class JuegoDTO {

    private Integer id_juego;

    @NotBlank(message = "El nombre del juego es obligatorio")
    @Size(min = 1, max = 50, message = "El nombre de la categoría debe tener entre 1 y 50 caracteres")
    private String nombre;

    @NotBlank(message = "La descripción del juego es obligatorio")
    @Size(min = 1, max = 200, message = "La descripción del juego debe tener entre 1 y 200 caracteres")
    private String descripcion;

    @NotBlank(message = "El desarrollador del juego es obligatorio")
    @Size(min = 1, max = 50, message = "El desarrollador del juego debe tener entre 1 y 50 caracteres")
    private String desarrollador;

    @NotBlank(message = "La fecha de lanzamiento del juego es obligatorio")
    @Size(min = 1, max = 10, message = "La fecha de lanzamiento del juego debe tener entre 1 y 10 caracteres")
    private String fecha_lanzamiento;

}
