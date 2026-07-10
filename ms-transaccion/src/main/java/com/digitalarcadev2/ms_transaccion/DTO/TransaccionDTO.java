package com.digitalarcadev2.ms_transaccion.DTO;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class TransaccionDTO {

    private Integer id_transaccion;

    @NotBlank(message = "La fecha de la transacción es obligatoria")
    @Size(min = 1, max = 10, message = "La fecha de la transaccion debe tener entre 1 y 10 caracteres")
    private String fecha;

    @NotBlank(message = "La hora de la transacción es obligatoria")
    @Size(min = 1, max = 8, message = "La fecha de la transaccion debe tener entre 1 y 8 caracteres")
    private String hora;

    @Min(2500)
    @Max(1000000)
    @NotNull(message = "El monto total de la transacción es obligatorio")
    private Integer monto_total;

    @NotBlank(message = "El estado de la transacción es obligatorio")
    @Size(min = 1, max = 20, message = "El estado de la transaccion debe tener entre 1 y 20 caracteres")
    private String estado;

    private Integer id_usuario;
    private UsuarioExternoDTO usuario;
    private Integer id_item;
    private ItemsExternoDTO items;
    private Integer id_metodo_pago_fk;

}
