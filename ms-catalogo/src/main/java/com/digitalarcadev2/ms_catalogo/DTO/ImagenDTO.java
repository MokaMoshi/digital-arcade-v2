package com.digitalarcadev2.ms_catalogo.DTO;

import lombok.Data;

@Data
public class ImagenDTO {

    private Integer id_imagen;
    private String nombre;
    private String url;
    private String descripcion;
    private Integer id_item_fk;

}
