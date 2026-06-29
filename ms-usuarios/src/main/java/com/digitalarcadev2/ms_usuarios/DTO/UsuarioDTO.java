package com.digitalarcadev2.ms_usuarios.DTO;

import lombok.Data;

@Data
public class UsuarioDTO {

    private Integer id_usuario;
    private String nombre;
    private String correo;
    private String contraseña;
    private String nombre_usuario;
    private String estado;
    private Integer id_rol_fk;
    
}
