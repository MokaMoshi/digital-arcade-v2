package com.digitalarcadev2.ms_catalogo.model;

import org.hibernate.cache.spi.support.AbstractReadWriteAccess.Item;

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
@Table(name = "imagen")
public class Imagen {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_imagen;

    @NotBlank(message = "El nombre de la imagen es obligatorio")
    @Size(min = 1, max = 50, message = "El nombre de la imagen debe tener entre 1 y 50 caracteres")
    @Column(nullable = false, unique = true)
    private String nombre;

    @NotBlank(message = "La URL de la imagen es obligatoria")
    @Size(min = 1, max = 100, message = "La URL de la imagen debe tener entre 1 y 100 caracteres")
    @Column(nullable = false, unique = true)
    private String url;

    @NotBlank(message = "La descripción de la imagen es obligatoria")
    @Size(min = 1, max = 200, message = "La descripción de la imagen debe tener entre 1 y 200 caracteres")
    @Column(nullable = false)
    private String descripcion;

    @ManyToOne
    @JoinColumn(name = "id_item_fk")
    private Item item;
    
}
