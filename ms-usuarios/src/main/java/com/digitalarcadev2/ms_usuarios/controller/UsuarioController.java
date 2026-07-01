package com.digitalarcadev2.ms_usuarios.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.digitalarcadev2.ms_usuarios.DTO.UsuarioDTO;
import com.digitalarcadev2.ms_usuarios.model.Usuario;
import com.digitalarcadev2.ms_usuarios.service.UsuarioService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/usuario")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    public ResponseEntity<List<UsuarioDTO>> todas() {
        List<UsuarioDTO> lista = usuarioService.obtenerTodos();
        return new ResponseEntity<>(lista, HttpStatus.OK);        
    }

    @GetMapping("/{id_usuario}")
    public ResponseEntity<?> porId(@PathVariable Integer id_usuario) {
        try {
            UsuarioDTO dto = usuarioService.buscarPorId(id_usuario);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<?> registrar(@Valid @RequestBody Usuario usuario) {
        try {
            UsuarioDTO dto = usuarioService.guardar(usuario);
            return new ResponseEntity<>(dto, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al registrar el rol", HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/{id_usuario}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id_usuario, @Valid @RequestBody UsuarioDTO usuarioDTO) {
        try {
            UsuarioDTO dto = usuarioService.actualizar(id_usuario, usuarioDTO);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id_usuario}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id_usuario) {
        try {
            String mensaje = usuarioService.eliminar(id_usuario);
            return new ResponseEntity<>(mensaje, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

}
