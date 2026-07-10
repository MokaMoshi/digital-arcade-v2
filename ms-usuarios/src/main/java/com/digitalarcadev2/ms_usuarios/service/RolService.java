package com.digitalarcadev2.ms_usuarios.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.digitalarcadev2.ms_usuarios.DTO.RolDTO;
import com.digitalarcadev2.ms_usuarios.exception.RecursoNoEncontradoException;
import com.digitalarcadev2.ms_usuarios.model.Rol;
import com.digitalarcadev2.ms_usuarios.repository.RolRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class RolService {

    @Autowired
    private RolRepository rolRepository;

    public List<RolDTO> obtenerTodos() {
        List<RolDTO> listaDTOs = new ArrayList<>();
        List<Rol> listaRoles = rolRepository.findAll();

        for (Rol r : listaRoles){
            listaDTOs.add(convertirDTO(r));
        }

        return listaDTOs;
    }

    public RolDTO buscarPorId(Integer id_rol) {
        Rol r = rolRepository.findById(id_rol).orElseThrow(() -> new RecursoNoEncontradoException("Rol no encontrado"));

        return convertirDTO(r);
    }

    public Rol buscarEntidadPorId(Integer id_rol) {
        return rolRepository.findById(id_rol).orElseThrow(() -> new RecursoNoEncontradoException("Rol no encontrado"));
    }

    public RolDTO guardar(Rol nuevoRol) {
        log.info("Creando Rol con datos: {}", nuevoRol);
        Rol rolGuardado = rolRepository.save(nuevoRol);
        RolDTO dto = convertirDTO(rolGuardado);
        log.info("Rol creado con id {}", dto.getId_rol());

        return dto;
    }

    public RolDTO actualizar(Integer id_rol, RolDTO rolDTO){
        log.info("Actualizando Rol con id {}", id_rol);
        Rol r = rolRepository.findById(id_rol).orElseThrow(() -> new RecursoNoEncontradoException("Rol no encontrado"));

        if (rolDTO.getNombre() != null) {
            r.setNombre(rolDTO.getNombre());
        }

        if (rolDTO.getDescripcion() != null) {
            r.setDescripcion(rolDTO.getDescripcion());
        }

        Rol rolActualizado = rolRepository.save(r);

        return convertirDTO(rolActualizado);
    }

    public String eliminar(Integer id_rol) {
        log.info("Eliminando Rol con id {}", id_rol);
        Rol r = rolRepository.findById(id_rol).orElseThrow(() -> new RecursoNoEncontradoException("Rol no encontrado"));
        rolRepository.delete(r);

        return "Rol eliminado exitosamente";
    }

    private RolDTO convertirDTO(Rol r) {
        RolDTO dto = new RolDTO();
        dto.setId_rol(r.getId_rol());
        dto.setNombre(r.getNombre());
        dto.setDescripcion(r.getDescripcion());

        return dto;
    }
}
