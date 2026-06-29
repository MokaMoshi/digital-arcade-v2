package com.digitalarcadev2.ms_transaccion.DTO;

import java.util.List;

import lombok.Data;

@Data
public class BoletaDTO {

    private TransaccionDTO transaccion;
    private UsuarioExternoDTO usuario;
    private MetodoPagoDTO metodoPago;
    private List<ItemsExternoDTO> items;
    
}
