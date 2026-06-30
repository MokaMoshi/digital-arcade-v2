package com.digitalarcadev2.ms_usuarios.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.digitalarcadev2.ms_usuarios.DTO.RolDTO;
import com.digitalarcadev2.ms_usuarios.model.Rol;
import com.digitalarcadev2.ms_usuarios.repository.RolRepository;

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
        Rol r = rolRepository.findById(id_rol).orElseThrow(() -> new RuntimeException("Rol no encontrado"));
        
        return convertirDTO(r);
    }

    public Rol buscarEntidadPorId(Integer id_rol) {
        return rolRepository.findById(id_rol).orElseThrow(() -> new RuntimeException("Rol no encontrado"));
    }

    public RolDTO guardar(Rol nuevoRol) {
        Rol rolGuardado = rolRepository.save(nuevoRol);
        
        return convertirDTO(rolGuardado);
    }

    public RolDTO actualizar(Integer id_rol, RolDTO rolDTO){
        Rol r = rolRepository.findById(id_rol).orElseThrow(() -> new RuntimeException("Rol no encontrado"));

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
        Rol r = rolRepository.findById(id_rol).orElseThrow(() -> new RuntimeException("Rol no encontrado"));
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
