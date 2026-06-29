package com.digitalarcadev2.ms_catalogo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "item")
public class Item {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_item;   

    @NotBlank(message = "El nombre del item es obligatorio")
    @Size(min = 1, max = 50, message = "El nombre de la imagen debe tener entre 1 y 50 caracteres")
    @Column(nullable = false, unique = true)
    private String nombre;

    @NotBlank(message = "La descripcion del item es obligatorio")
    @Size(min = 1, max = 200, message = "La descripción del item debe tener entre 1 y 200 caracteres")
    @Column(nullable = false)
    private String descripcion;

    @NotBlank(message = "La rareza del item es obligatoria")
    @Size(min = 1, max = 20, message = "La rareza del item debe tener entre 1 y 20 caracteres")
    @Column(nullable = false)
    private String rareza;   
    
    @Min(2500)
    @Max(200000)
    @NotNull(message = "El precio del item es obligatorio")
    @Column(nullable = false)
    private Integer precio;

    @Min(1)
    @Max(100)
    @NotNull(message = "El stock del item es obligatorio")
    @Column(nullable = false)
    private Integer stock;

    @NotBlank(message = "El estado del item es obligatorio")
    @Size(min = 1, max = 20, message = "El estado del item debe tener entre 1 y 20 caracteres")
    @Column(nullable = false)
    private String estado;
    
}
