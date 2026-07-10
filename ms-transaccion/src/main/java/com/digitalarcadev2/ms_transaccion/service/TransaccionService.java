package com.digitalarcadev2.ms_transaccion.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.digitalarcadev2.ms_transaccion.DTO.TransaccionDTO;
import com.digitalarcadev2.ms_transaccion.exception.RecursoNoEncontradoException;
import com.digitalarcadev2.ms_transaccion.model.MetodoPago;
import com.digitalarcadev2.ms_transaccion.model.Transaccion;
import com.digitalarcadev2.ms_transaccion.repository.TransaccionRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class TransaccionService {
    
    @Autowired
    private TransaccionRepository transaccionRepository;

    @Autowired
    private MetodoPagoService metodoPagoService;

    @Autowired
    private UsuarioExternoService usuarioExternoService;

    @Autowired
    private ItemsExternoService itemsExternoService;

    public List<TransaccionDTO> obtenerTodos() {
        List<TransaccionDTO> listaDTOs = new ArrayList<>();
        List<Transaccion> listaTransacciones = transaccionRepository.findAll();

        for (Transaccion t : listaTransacciones){
            listaDTOs.add(convertirDTO(t));
        }
        
        return listaDTOs;
    }

    public TransaccionDTO buscarPorId(Integer id_transaccion) {
        Transaccion t = transaccionRepository.findById(id_transaccion).orElseThrow(() -> new RecursoNoEncontradoException("Transacción no encontrada"));

        return convertirDTO(t);
    }

    public TransaccionDTO guardar(Transaccion nuevaTransaccion) {
        log.info("Creando Transacción con datos: {}", nuevaTransaccion);
        Transaccion transaccionGuardada = transaccionRepository.save(nuevaTransaccion);
        TransaccionDTO dto = convertirDTO(transaccionGuardada);
        log.info("Transacción creada con id {}", dto.getId_transaccion());

        return dto;
    }

    public TransaccionDTO actualizar(Integer id_transaccion, TransaccionDTO transaccionDTO){
        log.info("Actualizando Transacción con id {}", id_transaccion);
        Transaccion t = transaccionRepository.findById(id_transaccion).orElseThrow(() -> new RecursoNoEncontradoException("Transacción no encontrada"));

        if (transaccionDTO.getFecha() != null) {
            t.setFecha(transaccionDTO.getFecha());
        }

        if (transaccionDTO.getHora() != null) {
            t.setHora(transaccionDTO.getHora());
        }

        if (transaccionDTO.getMonto_total() != null) {
            t.setMonto_total(transaccionDTO.getMonto_total());
        }

        if (transaccionDTO.getEstado() != null) {
            t.setEstado(transaccionDTO.getEstado());
        }

        if(transaccionDTO.getId_usuario() != null) {
            t.setId_usuario(transaccionDTO.getId_usuario());
        }

        if(transaccionDTO.getId_item() != null) {
            t.setId_item(transaccionDTO.getId_item());
        }

        if (transaccionDTO.getId_metodo_pago_fk() != null) {
            MetodoPago metodoPago = metodoPagoService.buscarEntidadPorId(transaccionDTO.getId_metodo_pago_fk());
            
            t.setMetodoPago(metodoPago);
        }
        
        Transaccion transaccionActualizada = transaccionRepository.save(t);
        
        return convertirDTO(transaccionActualizada);
        
    }

    public String eliminar(Integer id_transaccion) {
        log.info("Eliminando Transacción con id {}", id_transaccion);
        Transaccion t = transaccionRepository.findById(id_transaccion).orElseThrow(() -> new RecursoNoEncontradoException("Transacción no encontrada"));
        transaccionRepository.delete(t);

        return "Transacción eliminada exitosamente";
    }

    private TransaccionDTO convertirDTO(Transaccion t) {
        TransaccionDTO dto = new TransaccionDTO();
        dto.setId_transaccion(t.getId_transaccion());
        dto.setFecha(t.getFecha());
        dto.setHora(t.getHora());
        dto.setMonto_total(t.getMonto_total());
        dto.setEstado(t.getEstado());
        dto.setId_usuario(t.getId_usuario());
        dto.setId_item(t.getId_item());

        try {
            dto.setId_metodo_pago_fk(t.getMetodoPago().getId_metodo_pago());
        } catch(Exception e) {
            dto.setId_metodo_pago_fk(null);
        }

        dto.setUsuario(usuarioExternoService.buscarPorId(t.getId_usuario()));
        dto.setItems(itemsExternoService.buscarPorId(t.getId_item()));
        
        return dto;
    }
}
