package com.digitalarcadev2.ms_transaccion.DTO;

import lombok.Data;

@Data
public class ItemsExternoDTO {

    private Integer id_Items;
    private ItemExternoDTO item;
    private Integer id_transaccion;

}
