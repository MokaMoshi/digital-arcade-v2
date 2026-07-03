package com.digitalarcadev2.ms_catalogo.model;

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
@Table(name = "juego")
public class Juego {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_juego;

    @NotBlank(message = "El nombre del juego es obligatorio")
    @Size(min = 1, max = 50, message = "El nombre de la categoría debe tener entre 1 y 50 caracteres")
    @Column(nullable = false, unique = true)
    private String nombre;

    @NotBlank(message = "La descripción del juego es obligatorio")
    @Size(min = 1, max = 200, message = "La descripción del juego debe tener entre 1 y 200 caracteres")
    @Column(nullable = false)
    private String descripcion;

    @NotBlank(message = "El desarrollador del juego es obligatorio")
    @Size(min = 1, max = 50, message = "El desarrollador del juego debe tener entre 1 y 50 caracteres")
    @Column(nullable = false)
    private String desarrollador;

    @NotBlank(message = "La fecha de lanzamiento del juego es obligatorio")
    @Size(min = 1, max = 10, message = "La fecha de lanzamiento del juego debe tener entre 1 y 10 caracteres")
    @Column(nullable = false)
    private String fecha_lanzamiento;
    
}
