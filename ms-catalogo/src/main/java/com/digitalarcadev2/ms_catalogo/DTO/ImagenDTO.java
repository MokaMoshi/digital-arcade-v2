package com.digitalarcadev2.ms_catalogo.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ImagenDTO {

    private Integer id_imagen;

    @NotBlank(message = "El nombre de la imagen es obligatorio")
    @Size(min = 1, max = 50, message = "El nombre de la imagen debe tener entre 1 y 50 caracteres")
    private String nombre;

    @NotBlank(message = "La URL de la imagen es obligatoria")
    @Size(min = 1, max = 100, message = "La URL de la imagen debe tener entre 1 y 100 caracteres")
    private String url;

    @NotBlank(message = "La descripción de la imagen es obligatoria")
    @Size(min = 1, max = 200, message = "La descripción de la imagen debe tener entre 1 y 200 caracteres")
    private String descripcion;

    private Integer id_item_fk;

}
