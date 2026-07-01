package com.digitalarcadev2.ms_transaccion.DTO;

import lombok.Data;

@Data
public class ItemsExternoDTO {

    private Integer id_items;
    private JuegoExternoDTO juego;
    private ItemExternoDTO item;

}