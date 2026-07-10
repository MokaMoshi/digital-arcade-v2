package com.digitalarcadev2.ms_transaccion.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.digitalarcadev2.ms_transaccion.DTO.MetodoPagoDTO;
import com.digitalarcadev2.ms_transaccion.exception.RecursoNoEncontradoException;
import com.digitalarcadev2.ms_transaccion.model.MetodoPago;
import com.digitalarcadev2.ms_transaccion.repository.MetodoPagoRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class MetodoPagoService {

    @Autowired
    private MetodoPagoRepository metodoPagoRepository;
    
    public List<MetodoPagoDTO> obtenerTodos() {
        List<MetodoPagoDTO> listaDTOs = new ArrayList<>();
        List<MetodoPago> listaMetodosPagos = metodoPagoRepository.findAll();

        for (MetodoPago m : listaMetodosPagos){
            listaDTOs.add(convertirDTO(m));
        }
        
        return listaDTOs;
    }

    public MetodoPagoDTO buscarPorId(Integer id_metodo_pago) {
        MetodoPago m = metodoPagoRepository.findById(id_metodo_pago).orElseThrow(() -> new RecursoNoEncontradoException("Metodo de pago no encontrado"));

        return convertirDTO(m);
    }

    public MetodoPago buscarEntidadPorId(Integer id_metodo_pago) {
        return metodoPagoRepository.findById(id_metodo_pago).orElseThrow(() -> new RecursoNoEncontradoException("Metodo de pago no encontrado"));
    }

    public MetodoPagoDTO guardar(MetodoPago nuevoMetodoPago) {
        log.info("Creando Método de pago con datos: {}", nuevoMetodoPago);
        MetodoPago metodoPagoGuardado = metodoPagoRepository.save(nuevoMetodoPago);
        MetodoPagoDTO dto = convertirDTO(metodoPagoGuardado);
        log.info("Método de pago creado con id {}", dto.getId_metodo_pago());

        return dto;
    }

    public MetodoPagoDTO actualizar(Integer id_metodo_pago, MetodoPagoDTO metodoPagoDTO){
        log.info("Actualizando Método de pago con id {}", id_metodo_pago);
        MetodoPago m = metodoPagoRepository.findById(id_metodo_pago).orElseThrow(() -> new RecursoNoEncontradoException("Metodo de pago no encontrado"));

        if (metodoPagoDTO.getNombre() != null) {
            m.setNombre(metodoPagoDTO.getNombre());
        }

        if (metodoPagoDTO.getDescripcion() != null) {
            m.setDescripcion(metodoPagoDTO.getDescripcion());
        }

        MetodoPago metodoPagoActualizado = metodoPagoRepository.save(m);

        return convertirDTO(metodoPagoActualizado);
    }

    public String eliminar(Integer id_metodo_pago) {
        log.info("Eliminando Método de pago con id {}", id_metodo_pago);
        MetodoPago m = metodoPagoRepository.findById(id_metodo_pago).orElseThrow(() -> new RecursoNoEncontradoException("Metodo de pago no encontrado"));
        metodoPagoRepository.delete(m);

        return "Metodo de pago eliminado exitosamente";
    }

    private MetodoPagoDTO convertirDTO(MetodoPago m) {
        MetodoPagoDTO dto = new MetodoPagoDTO();
        dto.setId_metodo_pago(m.getId_metodo_pago());
        dto.setNombre(m.getNombre());
        dto.setDescripcion(m.getDescripcion());

        return dto;
    }
}
