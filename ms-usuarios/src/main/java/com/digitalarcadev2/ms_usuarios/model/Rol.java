package com.digitalarcadev2.ms_usuarios.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
@Table(name = "rol")
public class Rol {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_rol;

    @NotBlank(message = "El nombre del rol es obligatorio")
    @Size(min = 1, max = 30, message = "El nombre del rol debe tener entre 1 y 30 caracteres")
    @Column(nullable = false, unique = true)
    private String nombre;

    @NotBlank(message = "La descripción del metodo de pago es obligatoria")
    @Size(min = 1, max = 100, message = "La descripción del rol debe tener entre 1 y 100 caracteres")
    @Column(nullable = false)
    private String descripcion;
    
}
