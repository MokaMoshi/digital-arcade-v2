package com.digitalarcadev2.ms_catalogo.DTO;

import lombok.Data;

@Data
public class ItemsDTO {

    private Integer id_items;
    private Integer id_juego_fk;
    private Integer id_item_fk;
    private Integer id_transaccion;
    
}
