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

import com.digitalarcadev2.ms_catalogo.DTO.ItemDTO;
import com.digitalarcadev2.ms_catalogo.model.Item;
import com.digitalarcadev2.ms_catalogo.service.ItemService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/item")
public class ItemController {

    @Autowired
    private ItemService itemService;

    @GetMapping
    public ResponseEntity<List<ItemDTO>> todas() {
        List<ItemDTO> lista = itemService.obtenerTodos();
        return new ResponseEntity<>(lista, HttpStatus.OK);        
    }

    @GetMapping("/{id_item}")
    public ResponseEntity<?> porId(@PathVariable Integer id_item) {
        try {
            ItemDTO dto = itemService.buscarPorId(id_item);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<?> registrar(@Valid @RequestBody Item item) {
        try {
            ItemDTO dto = itemService.guardar(item);
            return new ResponseEntity<>(dto, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al registrar el item", HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/{id_item}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id_item, @Valid @RequestBody ItemDTO itemDTO) {
        try {
            ItemDTO dto = itemService.actualizar(id_item, itemDTO);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id_item}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id_item) {
        try {
            String mensaje = itemService.eliminar(id_item);
            return new ResponseEntity<>(mensaje, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
    
}
