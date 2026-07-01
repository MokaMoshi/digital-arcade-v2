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

import com.digitalarcadev2.ms_catalogo.DTO.CategoriasDTO;
import com.digitalarcadev2.ms_catalogo.model.Categorias;
import com.digitalarcadev2.ms_catalogo.service.CategoriasService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/categorias")
public class CategoriasController {

    @Autowired
    private CategoriasService categoriasService;

    @GetMapping
    public ResponseEntity<List<CategoriasDTO>> todas() {
        List<CategoriasDTO> lista = categoriasService.obtenerTodos();
        return new ResponseEntity<>(lista, HttpStatus.OK);        
    }

    @GetMapping("/{id_categorias}")
    public ResponseEntity<?> porId(@PathVariable Integer id_categorias) {
        try {
            CategoriasDTO dto = categoriasService.buscarPorId(id_categorias);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<?> registrar(@Valid @RequestBody Categorias categorias) {
        try {
            CategoriasDTO dto = categoriasService.guardar(categorias);
            return new ResponseEntity<>(dto, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al registrar la relación categoría-item", HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/{id_categorias}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id_categorias, @Valid @RequestBody CategoriasDTO categoriasDTO) {
        try {
            CategoriasDTO dto = categoriasService.actualizar(id_categorias, categoriasDTO);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id_categorias}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id_categorias) {
        try {
            String mensaje = categoriasService.eliminar(id_categorias);
            return new ResponseEntity<>(mensaje, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
    
}
