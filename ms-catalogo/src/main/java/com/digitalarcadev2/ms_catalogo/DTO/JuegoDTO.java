package com.digitalarcadev2.ms_catalogo.DTO;

import lombok.Data;

@Data
public class JuegoDTO {

    private Integer id_juego;
    private String nombre;
    private String descripcion;
    private String desarrollador;
    private String fecha_lanzamiento;
    
}
