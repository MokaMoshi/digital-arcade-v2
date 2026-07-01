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

import com.digitalarcadev2.ms_usuarios.DTO.RolDTO;
import com.digitalarcadev2.ms_usuarios.model.Rol;
import com.digitalarcadev2.ms_usuarios.service.RolService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/rol")
public class RolController {

    @Autowired
    private RolService rolService;

    @GetMapping
    public ResponseEntity<List<RolDTO>> todas() {
        List<RolDTO> lista = rolService.obtenerTodos();
        return new ResponseEntity<>(lista, HttpStatus.OK);        
    }

    @GetMapping("/{id_rol}")
    public ResponseEntity<?> porId(@PathVariable Integer id_rol) {
        try {
            RolDTO dto = rolService.buscarPorId(id_rol);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<?> registrar(@Valid @RequestBody Rol rol) {
        try {
            RolDTO dto = rolService.guardar(rol);
            return new ResponseEntity<>(dto, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al registrar el rol", HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/{id_rol}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id_rol, @Valid @RequestBody RolDTO rolDTO) {
        try {
            RolDTO dto = rolService.actualizar(id_rol, rolDTO);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id_rol}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id_rol) {
        try {
            String mensaje = rolService.eliminar(id_rol);
            return new ResponseEntity<>(mensaje, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
    
}