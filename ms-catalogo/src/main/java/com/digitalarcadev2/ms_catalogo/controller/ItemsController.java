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

import com.digitalarcadev2.ms_catalogo.DTO.ItemsDTO;
import com.digitalarcadev2.ms_catalogo.model.Items;
import com.digitalarcadev2.ms_catalogo.service.ItemsService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/items")
public class ItemsController {

    @Autowired
    private ItemsService itemsService;

    @GetMapping
    public ResponseEntity<List<ItemsDTO>> todas() {
        List<ItemsDTO> lista = itemsService.obtenerTodos();
        return new ResponseEntity<>(lista, HttpStatus.OK);        
    }

    @GetMapping("/{id_items}")
    public ResponseEntity<?> porId(@PathVariable Integer id_items) {
        try {
            ItemsDTO dto = itemsService.buscarPorId(id_items);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<?> registrar(@Valid @RequestBody Items items) {
        try {
            ItemsDTO dto = itemsService.guardar(items);
            return new ResponseEntity<>(dto, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al registrar la relación Juego-Item", HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/{id_items}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id_items, @Valid @RequestBody ItemsDTO itemsDTO) {
        try {
            ItemsDTO dto = itemsService.actualizar(id_items, itemsDTO);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id_items}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id_items) {
        try {
            String mensaje = itemsService.eliminar(id_items);
            return new ResponseEntity<>(mensaje, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

}
