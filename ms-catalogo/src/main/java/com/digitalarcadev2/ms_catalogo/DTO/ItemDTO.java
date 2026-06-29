package com.digitalarcadev2.ms_catalogo.DTO;

import lombok.Data;

@Data
public class ItemDTO {

    private Integer id_item;
    private String nombre;
    private String descripcion;
    private String rareza;
    private Integer precio;
    private Integer stock;
    private String estado;
    private Integer id_transaccion;
    
}
