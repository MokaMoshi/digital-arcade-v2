package com.digitalarcadev2.ms_usuarios.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.digitalarcadev2.ms_usuarios.DTO.UsuarioDTO;
import com.digitalarcadev2.ms_usuarios.exception.RecursoNoEncontradoException;
import com.digitalarcadev2.ms_usuarios.model.Rol;
import com.digitalarcadev2.ms_usuarios.model.Usuario;
import com.digitalarcadev2.ms_usuarios.repository.UsuarioRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private RolService rolService;

    public List<UsuarioDTO> obtenerTodos() {
        List<UsuarioDTO> listaDTOs = new ArrayList<>();
        List<Usuario> listaUsuarios = usuarioRepository.findAll();

        for (Usuario u : listaUsuarios){
            listaDTOs.add(convertirDTO(u));
        }

        return listaDTOs;
    }

    public UsuarioDTO buscarPorId(Integer id_usuario) {
        Usuario u = usuarioRepository.findById(id_usuario).orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado"));

        return convertirDTO(u);
    }

    public UsuarioDTO guardar(Usuario nuevoUsuario) {
        log.info("Creando Usuario con datos: nombre={}, correo={}, nombre_usuario={}, estado={}",
                nuevoUsuario.getNombre(), nuevoUsuario.getCorreo(), nuevoUsuario.getNombre_usuario(), nuevoUsuario.getEstado());
        Usuario usuarioGuardado = usuarioRepository.save(nuevoUsuario);
        UsuarioDTO dto = convertirDTO(usuarioGuardado);
        log.info("Usuario creado con id {}", dto.getId_usuario());

        return dto;
    }

    public UsuarioDTO actualizar(Integer id_usuario, UsuarioDTO usuarioDTO){
        log.info("Actualizando Usuario con id {}", id_usuario);
        Usuario u = usuarioRepository.findById(id_usuario).orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado"));

        if (usuarioDTO.getNombre() != null) {
            u.setNombre(usuarioDTO.getNombre());
        }

        if (usuarioDTO.getCorreo() != null) {
            u.setCorreo(usuarioDTO.getCorreo());
        }

        if (usuarioDTO.getContrasena() != null) {
            u.setContrasena(usuarioDTO.getContrasena());
        }

        if (usuarioDTO.getNombre_usuario() != null) {
            u.setNombre_usuario(usuarioDTO.getNombre_usuario());
        }

        if (usuarioDTO.getEstado() != null) {
            u.setEstado(usuarioDTO.getEstado());
        }

        if (usuarioDTO.getId_rol_fk() != null) {
            Rol rol = rolService.buscarEntidadPorId(usuarioDTO.getId_rol_fk());

            u.setRol(rol);
        }

        Usuario usuarioActualizado = usuarioRepository.save(u);

        return convertirDTO(usuarioActualizado);

    }

    public String eliminar(Integer id_usuario) {
        log.info("Eliminando Usuario con id {}", id_usuario);
        Usuario u = usuarioRepository.findById(id_usuario).orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado"));
        usuarioRepository.delete(u);

        return "Usuario eliminado exitosamente";
    }

    private UsuarioDTO convertirDTO(Usuario u) {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setId_usuario(u.getId_usuario());
        dto.setNombre(u.getNombre());
        dto.setCorreo(u.getCorreo());
        dto.setContrasena(u.getContrasena());
        dto.setNombre_usuario(u.getNombre_usuario());
        dto.setEstado(u.getEstado());

        try {
            dto.setId_rol_fk(u.getRol().getId_rol());
        } catch(Exception e) {
            dto.setId_rol_fk(null);
        }

        return dto;
    }
}
