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

import com.digitalarcadev2.ms_transaccion.DTO.MetodoPagoDTO;
import com.digitalarcadev2.ms_transaccion.model.MetodoPago;
import com.digitalarcadev2.ms_transaccion.service.MetodoPagoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/metodo_pago")
public class MetodoPagoController {

    @Autowired
    private MetodoPagoService metodoPagoService;

    @GetMapping
    public ResponseEntity<List<MetodoPagoDTO>> todas() {
        List<MetodoPagoDTO> lista = metodoPagoService.obtenerTodos();
        return new ResponseEntity<>(lista, HttpStatus.OK);        
    }

    @GetMapping("/{id_metodo_pago}")
    public ResponseEntity<?> porId(@PathVariable Integer id_metodo_pago) {
        try {
            MetodoPagoDTO dto = metodoPagoService.buscarPorId(id_metodo_pago);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<?> registrar(@Valid @RequestBody MetodoPago metodoPago) {
        try {
            MetodoPagoDTO dto = metodoPagoService.guardar(metodoPago);
            return new ResponseEntity<>(dto, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al registrar el metodo de pago", HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/{id_metodo_pago}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id_metodo_pago, @Valid @RequestBody MetodoPagoDTO metodoPagoDTO) {
        try {
            MetodoPagoDTO dto = metodoPagoService.actualizar(id_metodo_pago, metodoPagoDTO);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id_metodo_pago}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id_metodo_pago) {
        try {
            String mensaje = metodoPagoService.eliminar(id_metodo_pago);
            return new ResponseEntity<>(mensaje, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
    
}
