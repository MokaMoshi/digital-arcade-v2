package com.digitalarcadev2.ms_catalogo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.digitalarcadev2.ms_catalogo.DTO.CategoriaDTO;
import com.digitalarcadev2.ms_catalogo.model.Categoria;
import com.digitalarcadev2.ms_catalogo.service.CategoriaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/v1/categoria")
@Tag(
    name = "Categoría",
    description = "Endpoints para administrar las categorías de los ítems del catálogo."
)
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @Operation(
        summary = "Listar categorías",
        description = "Obtiene todas las categorías registradas en el catálogo."
    )
    @ApiResponse(
        responseCode = "200",
        description = "Consulta realizada correctamente",
        content = @Content(
            mediaType = "application/json",
            examples = @ExampleObject(
                value = """
                [
                    {
                        "id_categoria": 1,
                        "nombre": "Skin",
                        "descripcion": "Apariencia cosmética que modifica el aspecto visual de un arma o personaje."
                    },
                    {
                        "id_categoria": 2,
                        "nombre": "Arma",
                        "descripcion": "Objeto utilizado por el jugador durante la partida."
                    }
                ]
                """
            )
        )
    )
    @GetMapping
    public ResponseEntity<List<CategoriaDTO>> todas() {
        List<CategoriaDTO> lista = categoriaService.obtenerTodos();
        return new ResponseEntity<>(lista, HttpStatus.OK);        
    }

    @Operation(
        summary = "Buscar categoría por ID",
        description = "Obtiene una categoría específica según su identificador."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Categoría encontrada correctamente",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    value = """
                    {
                        "id_categoria": 1,
                        "nombre": "Skin",
                        "descripcion": "Apariencia cosmética que modifica el aspecto visual de un arma o personaje."
                    }
                    """
                )
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Categoría no encontrada"
         )
    })
    @GetMapping("/{id_categoria}")
    public ResponseEntity<?> porId(@PathVariable Integer id_categoria) {
        try {
            CategoriaDTO dto = categoriaService.buscarPorId(id_categoria);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @Operation(
        summary = "Registrar categoría",
        description = "Crea una nueva categoría dentro del catálogo."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "201",
            description = "Categoría registrada correctamente",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    value = """
                    {
                        "id_categoria": 6,
                        "nombre": "Llavero",
                        "descripcion": "Elemento decorativo para personalizar armas."
                    }
                    """
                )
            )
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Solicitud inválida o datos incorrectos"
        )
    })
    @PostMapping
    public ResponseEntity<?> registrar(@Valid @RequestBody Categoria categoria) {
        try {
            CategoriaDTO dto = categoriaService.guardar(categoria);
            return new ResponseEntity<>(dto, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al registrar la categoría", HttpStatus.BAD_REQUEST);
        }
    }

    @Operation(
        summary = "Actualizar categoría",
        description = "Actualiza los datos de una categoría existente."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Categoría actualizada correctamente",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    value = """
                    {
                        "id_categoria": 1,
                        "nombre": "Skin",
                        "descripcion": "Apariencia cosmética que modifica el aspecto visual de un personaje."
                    }
                    """
                )
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Categoría no encontrada"
        )
    })
    @PutMapping("/{id_categoria}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id_categoria, @Valid @RequestBody CategoriaDTO categoriaDTO) {
        try {
            CategoriaDTO dto = categoriaService.actualizar(id_categoria, categoriaDTO);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
    
    @Operation(
        summary = "Eliminar categoría",
        description = "Elimina una categoría según su identificador del catálogo."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Categoría eliminada correctamente"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Categoría no encontrada"
        )
    })
    @DeleteMapping("/{id_categoria}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id_categoria) {
        try {
            String mensaje = categoriaService.eliminar(id_categoria);
            return new ResponseEntity<>(mensaje, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
    
}