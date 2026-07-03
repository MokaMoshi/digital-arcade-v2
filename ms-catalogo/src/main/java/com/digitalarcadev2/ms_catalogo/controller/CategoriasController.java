package com.digitalarcadev2.ms_catalogo.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.MediaTypes;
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
import com.digitalarcadev2.ms_catalogo.assembler.CategoriasModelAssembler;
import com.digitalarcadev2.ms_catalogo.model.Categorias;
import com.digitalarcadev2.ms_catalogo.service.CategoriasService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/api/v1/categorias")
@Tag(
    name = "Relación Categoría - Item",
    description = "Endpoints para administrar las relaciones entre categorías e ítems del catálogo."
)
public class CategoriasController {

    @Autowired
    private CategoriasService categoriasService;

    @Autowired
    private CategoriasModelAssembler assembler;

    @Operation(
        summary = "Listar relaciones categoría - item",
        description = "Obtiene todas las relaciones categoría - item registradas en el catálogo."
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
                        "id_categorias": 1,
                        "id_item_fk": 1,
                        "id_categoria_fk": 1
                    },
                    {
                        "id_categorias": 2,
                        "id_item_fk": 2,
                        "id_categoria_fk": 2
                    }
                ]
                """
            )
        )
    )
    @GetMapping(produces = MediaTypes.HAL_JSON_VALUE)
    public ResponseEntity<CollectionModel<EntityModel<CategoriasDTO>>> todas() {
        List<EntityModel<CategoriasDTO>> categorias = categoriasService.obtenerTodos().stream()
                .map(assembler::toModel)
                .collect(Collectors.toList());

        if (categorias.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(CollectionModel.of(
                categorias,
                linkTo(methodOn(CategoriasController.class).todas()).withSelfRel()));
    }

    @Operation(
        summary = "Buscar relación categoría - item por ID",
        description = "Obtiene una relación categoría - item específica según su identificador."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Relación categoría - item encontrada correctamente",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    value = """
                    {
                        "id_categorias": 1,
                        "id_item_fk": 1,
                        "id_categoria_fk": 1
                    }
                    """
                    )
                )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Relación categoría - item no encontrada"
         )
    })
    @GetMapping(value = "/{id_categorias}", produces = MediaTypes.HAL_JSON_VALUE)
    public ResponseEntity<EntityModel<CategoriasDTO>> porId(@PathVariable Integer id_categorias) {
        try {
            CategoriasDTO dto = categoriasService.buscarPorId(id_categorias);
            return ResponseEntity.ok(assembler.toModel(dto));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(
        summary = "Registrar relación categoría - item",
        description = "Crea una nueva relación entre una categoría y un ítem del catálogo."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "201",
            description = "Relación categoría - item registrada correctamente",
                        content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    value = """
                    {
                        "id_categorias": 6,
                        "id_item_fk": 6,
                        "id_categoria_fk": 6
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
    @PostMapping(produces = MediaTypes.HAL_JSON_VALUE)
    public ResponseEntity<EntityModel<CategoriasDTO>> registrar(@Valid @RequestBody Categorias categorias) {
        try {
            CategoriasDTO dto = categoriasService.guardar(categorias);
            return ResponseEntity
                    .created(linkTo(methodOn(CategoriasController.class).porId(dto.getId_categorias())).toUri())
                    .body(assembler.toModel(dto));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(
        summary = "Actualizar relación categoría - item",
        description = "Actualiza los datos de una relación categoría - item existente."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Relación categoría - item actualizada correctamente",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    value = """
                    {
                        "id_categorias": 1,
                        "id_item_fk": 2,
                        "id_categoria_fk": 1
                    }
                    """
                    )
                )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Relación categoría - item no encontrada"
        )
    })
    @PutMapping("/{id_categorias}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id_categorias, @Valid @RequestBody CategoriasDTO categoriasDTO) {
        try {
            CategoriasDTO dto = categoriasService.actualizar(id_categorias, categoriasDTO);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @Operation(
        summary = "Eliminar relación categoría - item",
        description = "Elimina una relación categoría - item según su identificador del catálogo."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Relación categoría - item eliminada correctamente"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Relación categoría - item no encontrada"
        )
    })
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
