package com.digitalarcadev2.ms_transaccion.model;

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
@Table(name = "metodo_pago")
public class MetodoPago {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_metodo_pago;

    @NotBlank(message = "El nombre del metodo de pago es obligatorio")
    @Size(min = 1, max = 50, message = "El nombre del metodo de pago debe tener entre 1 y 50 caracteres")
    @Column(nullable = false, unique = true)
    private String nombre;

    @NotBlank(message = "La descripción del metodo de pago es obligatoria")
    @Size(min = 1, max = 200, message = "La descripción del metodo de pago debe tener entre 1 y 200 caracteres")
    @Column(nullable = false)
    private String descripcion;

}
