package com.digitalarcadev2.ms_usuarios.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RolDTO {

    private Integer id_rol;

    @NotBlank(message = "El nombre del rol es obligatorio")
    @Size(min = 1, max = 30, message = "El nombre del rol debe tener entre 1 y 30 caracteres")
    private String nombre;

    @NotBlank(message = "La descripción del metodo de pago es obligatoria")
    @Size(min = 1, max = 100, message = "La descripción del rol debe tener entre 1 y 100 caracteres")
    private String descripcion;

}
