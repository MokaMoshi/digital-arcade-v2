package com.digitalarcadev2.ms_catalogo.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CategoriaDTO {

    private Integer id_categoria;

    @NotBlank(message = "El nombre de la categoría es obligatorio")
    @Size(min = 1, max = 50, message = "El nombre de la categoría debe tener entre 1 y 50 caracteres")
    private String nombre;

    @NotBlank(message = "La descripción de la categoría es obligatoria")
    @Size(min = 1, max = 200, message = "La descripción de la categoría debe tener entre 1 y 200 caracteres")
    private String descripcion;

}
