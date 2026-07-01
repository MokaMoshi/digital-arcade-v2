package com.digitalarcadev2.ms_catalogo.controller;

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

import com.digitalarcadev2.ms_catalogo.DTO.JuegoDTO;
import com.digitalarcadev2.ms_catalogo.model.Juego;
import com.digitalarcadev2.ms_catalogo.service.JuegoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/juego")
public class JuegoController {

    @Autowired
    private JuegoService juegoService;

    @GetMapping
    public ResponseEntity<List<JuegoDTO>> todas() {
        List<JuegoDTO> lista = juegoService.obtenerTodos();
        return new ResponseEntity<>(lista, HttpStatus.OK);        
    }

    @GetMapping("/{id_juego}")
    public ResponseEntity<?> porId(@PathVariable Integer id_juego) {
        try {
            JuegoDTO dto = juegoService.buscarPorId(id_juego);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<?> registrar(@Valid @RequestBody Juego juego) {
        try {
            JuegoDTO dto = juegoService.guardar(juego);
            return new ResponseEntity<>(dto, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al registrar el juego", HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/{id_juego}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id_juego, @Valid @RequestBody JuegoDTO juegoDTO) {
        try {
            JuegoDTO dto = juegoService.actualizar(id_juego, juegoDTO);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id_juego}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id_juego) {
        try {
            String mensaje = juegoService.eliminar(id_juego);
            return new ResponseEntity<>(mensaje, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

}
