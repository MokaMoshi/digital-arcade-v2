package com.digitalarcadev2.ms_usuarios.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UsuarioDTO {

    private Integer id_usuario;

    @NotBlank(message = "El nombre del usuario es obligatorio")
    @Size(min = 1, max = 50, message = "El nombre del usuario debe tener entre 1 y 50 caracteres")
    private String nombre;

    @NotBlank(message = "El correo del usuario es obligatoria")
    @Size(min = 1, max = 100, message = "El correo del usuario debe tener entre 1 y 100 caracteres")
    private String correo;

    @NotBlank(message = "La contraseña del usuario es obligatorio")
    @Size(min = 1, max = 8, message = "La contraseña del usuario debe tener entre 1 y 8 caracteres")
    private String contrasena;

    @NotBlank(message = "El nombre de usuario del usuario es obligatorio")
    @Size(min = 1, max = 20, message = "El nombre de usuario del usuario debe tener entre 1 y 20 caracteres")
    private String nombre_usuario;

    @NotBlank(message = "El estado del usuario es obligatorio")
    @Size(min = 1, max = 20, message = "El estado del usuario debe tener entre 1 y 20 caracteres")
    private String estado;

    private Integer id_rol_fk;

}
