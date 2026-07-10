package com.digitalarcadev2.ms_transaccion.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class MetodoPagoDTO {

    private Integer id_metodo_pago;

    @NotBlank(message = "El nombre del metodo de pago es obligatorio")
    @Size(min = 1, max = 50, message = "El nombre del metodo de pago debe tener entre 1 y 50 caracteres")
    private String nombre;

    @NotBlank(message = "La descripción del metodo de pago es obligatoria")
    @Size(min = 1, max = 200, message = "La descripción del metodo de pago debe tener entre 1 y 200 caracteres")
    private String descripcion;

}
