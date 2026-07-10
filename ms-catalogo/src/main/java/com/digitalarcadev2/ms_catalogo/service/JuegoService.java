package com.digitalarcadev2.ms_catalogo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.digitalarcadev2.ms_catalogo.DTO.JuegoDTO;
import com.digitalarcadev2.ms_catalogo.exception.RecursoNoEncontradoException;
import com.digitalarcadev2.ms_catalogo.model.Juego;
import com.digitalarcadev2.ms_catalogo.repository.JuegoRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class JuegoService {

    @Autowired
    private JuegoRepository juegoRepository;
    
    public List<JuegoDTO> obtenerTodos() {
        List<JuegoDTO> listaDTOs = new ArrayList<>();
        List<Juego> listaJuegos = juegoRepository.findAll();

        for (Juego j : listaJuegos){
            listaDTOs.add(convertirDTO(j));
        }
        
        return listaDTOs;
    }

    public Juego buscarEntidadPorId(Integer id_juego){
        return juegoRepository.findById(id_juego).orElseThrow(() -> new RecursoNoEncontradoException("Juego no encontrado"));
    }

    public JuegoDTO buscarPorId(Integer id_juego) {
        Juego j = juegoRepository.findById(id_juego).orElseThrow(() -> new RecursoNoEncontradoException("Juego no encontrado"));

        return convertirDTO(j);
    }

    public JuegoDTO guardar(Juego nuevoJuego) {
        log.info("Creando Juego con datos: {}", nuevoJuego);
        Juego juegoGuardado = juegoRepository.save(nuevoJuego);

        JuegoDTO dto = convertirDTO(juegoGuardado);
        log.info("Juego creado con id {}", dto.getId_juego());
        return dto;
    }

    public JuegoDTO actualizar(Integer id_juego, JuegoDTO juegoDTO){
        log.info("Actualizando Juego con id {}", id_juego);
        Juego j = juegoRepository.findById(id_juego).orElseThrow(() -> new RecursoNoEncontradoException("Juego no encontrado"));

        if (juegoDTO.getNombre() != null) {
            j.setNombre(juegoDTO.getNombre());
        }

        if (juegoDTO.getDescripcion() != null) {
            j.setDescripcion(juegoDTO.getDescripcion());
        }

        if (juegoDTO.getDesarrollador() != null) {
            j.setDesarrollador(juegoDTO.getDesarrollador());
        }

        if (juegoDTO.getFecha_lanzamiento() != null) {
            j.setFecha_lanzamiento(juegoDTO.getFecha_lanzamiento());
        }
        
        Juego juegoActualizado = juegoRepository.save(j);
        
        return convertirDTO(juegoActualizado);
    }

    public String eliminar(Integer id_juego) {
        log.info("Eliminando Juego con id {}", id_juego);
        Juego j = juegoRepository.findById(id_juego).orElseThrow(() -> new RecursoNoEncontradoException("Juego no encontrado"));
        juegoRepository.delete(j);

        return "Juego eliminado exitosamente";
    }

    private JuegoDTO convertirDTO(Juego j) {
        JuegoDTO dto = new JuegoDTO();
        dto.setId_juego(j.getId_juego());
        dto.setNombre(j.getNombre());
        dto.setDescripcion(j.getDescripcion());
        dto.setDesarrollador(j.getDesarrollador());
        dto.setFecha_lanzamiento(j.getFecha_lanzamiento());

        return dto;
    }
}
