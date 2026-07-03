package com.digitalarcadev2.ms_transaccion.DTO;

import lombok.Data;

@Data
public class ItemsExternoRelacionDTO {

    private Integer id_items;
    private Integer id_juego_fk;
    private Integer id_item_fk;
    
}
