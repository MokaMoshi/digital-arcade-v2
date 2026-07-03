package com.digitalarcadev2.ms_usuarios.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "usuario")
public class Usuario {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_usuario;

    @NotBlank(message = "El nombre del usuario es obligatorio")
    @Size(min = 1, max = 50, message = "El nombre del usuario debe tener entre 1 y 50 caracteres")
    @Column(nullable = false, unique = true)
    private String nombre;

    @NotBlank(message = "El correo del usuario es obligatoria")
    @Size(min = 1, max = 100, message = "El correo del usuario debe tener entre 1 y 100 caracteres")
    @Column(nullable = false, unique = true)
    private String correo;

    @NotBlank(message = "La contraseña del usuario es obligatorio")
    @Size(min = 1, max = 8, message = "La contraseña del usuario debe tener entre 1 y 8 caracteres")
    @Column(nullable = false, unique = true)
    private String contrasena;

    @NotBlank(message = "El nombre de usuario del usuario es obligatorio")
    @Size(min = 1, max = 20, message = "El nombre de usuario del usuario debe tener entre 1 y 20 caracteres")
    @Column(nullable = false, unique = true)
    private String nombre_usuario;

    @NotBlank(message = "El estado del usuario es obligatorio")
    @Size(min = 1, max = 20, message = "El estado del usuario debe tener entre 1 y 20 caracteres")
    @Column(nullable = false)
    private String estado;
    
    @ManyToOne
    @JoinColumn(name = "id_rol_fk")
    private Rol rol;

}
