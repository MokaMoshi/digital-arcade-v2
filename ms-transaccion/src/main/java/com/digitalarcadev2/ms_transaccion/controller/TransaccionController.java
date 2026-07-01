package com.digitalarcadev2.ms_transaccion.controller;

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

import com.digitalarcadev2.ms_transaccion.DTO.TransaccionDTO;
import com.digitalarcadev2.ms_transaccion.model.Transaccion;
import com.digitalarcadev2.ms_transaccion.service.TransaccionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/transaccion")
public class TransaccionController {

    @Autowired
    private TransaccionService transaccionService;

    @GetMapping
    public ResponseEntity<List<TransaccionDTO>> todas() {
        List<TransaccionDTO> lista = transaccionService.obtenerTodos();
        return new ResponseEntity<>(lista, HttpStatus.OK);        
    }

    @GetMapping("/{id_transaccion}")
    public ResponseEntity<?> porId(@PathVariable Integer id_transaccion) {
        try {
            TransaccionDTO dto = transaccionService.buscarPorId(id_transaccion);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<?> registrar(@Valid @RequestBody Transaccion transaccion) {
        try {
            TransaccionDTO dto = transaccionService.guardar(transaccion);
            return new ResponseEntity<>(dto, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al registrar la transacción", HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/{id_transaccion}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id_transaccion, @Valid @RequestBody TransaccionDTO transaccionDTO) {
        try {
            TransaccionDTO dto = transaccionService.actualizar(id_transaccion, transaccionDTO);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id_transaccion}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id_transaccion) {
        try {
            String mensaje = transaccionService.eliminar(id_transaccion);
            return new ResponseEntity<>(mensaje, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

}
