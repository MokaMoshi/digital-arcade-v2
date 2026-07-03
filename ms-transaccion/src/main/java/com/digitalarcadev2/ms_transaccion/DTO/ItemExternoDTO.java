package com.digitalarcadev2.ms_transaccion.DTO;

import lombok.Data;

@Data
public class ItemExternoDTO {

    private Integer id_item;
    private String nombre;
    private String descripcion;
    private String rareza;
    private Integer precio;

}
