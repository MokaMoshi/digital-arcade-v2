package com.digitalarcadev2.ms_transaccion.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Table(name = "transaccion")
public class Transaccion {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_transaccion;

    @NotBlank(message = "La fecha de la transacción es obligatoria")
    @Size(min = 1, max = 10, message = "La fecha de la transaccion debe tener entre 1 y 10 caracteres")
    @Column(nullable = false)
    private String fecha;

    @NotBlank(message = "La hora de la transacción es obligatoria")
    @Size(min = 1, max = 8, message = "La fecha de la transaccion debe tener entre 1 y 8 caracteres")
    @Column(nullable = false)
    private String hora;

    @Min(2500)
    @Max(1000000)
    @NotNull(message = "El monto total de la transacción es obligatorio")
    @Column(nullable = false)
    private Integer monto_total;

    @NotBlank(message = "El estado de la transacción es obligatorio")
    @Size(min = 1, max = 20, message = "El estado de la transaccion debe tener entre 1 y 20 caracteres")
    @Column(nullable = false)
    private String estado;

    @Column(name = "id_usuario")
    private Integer id_usuario;

    @Column(name = "id_item")
    private Integer id_item;

    @ManyToOne
    @JoinColumn(name = "id_metodo_pago_fk")
    private MetodoPago metodoPago;

}
