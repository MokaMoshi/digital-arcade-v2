package com.digitalarcadev2.ms_transaccion.DTO;

import lombok.Data;

@Data
public class TransaccionDTO {

    private Integer id_transaccion;
    private String fecha;
    private String hora;
    private Integer monto_total;
    private String estado;
    private Integer id_metodo_pago_fk;
    
}
