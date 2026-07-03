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

import com.digitalarcadev2.ms_catalogo.DTO.ImagenDTO;
import com.digitalarcadev2.ms_catalogo.assembler.ImagenModelAssembler;
import com.digitalarcadev2.ms_catalogo.model.Imagen;
import com.digitalarcadev2.ms_catalogo.service.ImagenService;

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
@RequestMapping("/api/v1/imagen")
@Tag(
    name = "Imagen",
    description = "Endpoints para administrar las imágenes de los ítems del catálogo."
)
public class ImagenController {

    @Autowired
    private ImagenService imagenService;

    @Autowired
    private ImagenModelAssembler assembler;

    @Operation(
        summary = "Listar imágenes",
        description = "Obtiene todas las imágenes de items registradas en el catálogo."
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
                        "id_imagen": 1,
                        "nombre": "AK-47 Redline Principal",
                        "url": "https://example.com/imagenes/ak47_redline_principal.jpg",
                        "descripcion": "Imagen principal de la skin AK-47 Redline.",
                        "id_item_fk": 1
                    },
                    {
                        "id_imagen": 2,
                        "nombre": "Phantom Assassin Arcana",
                        "url": "https://example.com/imagenes/phantom_assassin_arcana.jpg",
                        "descripcion": "Imagen promocional del aspecto Arcana de Phantom Assassin.",
                        "id_item_fk": 2
                    }
                ]
                """
            )
        )
    )
    @GetMapping(produces = MediaTypes.HAL_JSON_VALUE)
    public ResponseEntity<CollectionModel<EntityModel<ImagenDTO>>> todas() {
        List<EntityModel<ImagenDTO>> imagenes = imagenService.obtenerTodos().stream()
                .map(assembler::toModel)
                .collect(Collectors.toList());

        if (imagenes.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(CollectionModel.of(
                imagenes,
                linkTo(methodOn(ImagenController.class).todas()).withSelfRel()));
    }

    @Operation(
        summary = "Buscar imagen por ID",
        description = "Obtiene una imagen específica según su identificador."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Imagen encontrada correctamente",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    value = """
                    {
                        "id_imagen": 1,
                        "nombre": "AK-47 Redline Principal",
                        "url": "https://example.com/imagenes/ak47_redline_principal.jpg",
                        "descripcion": "Imagen principal de la skin AK-47 Redline.",
                        "id_item_fk": 1
                    }
                    """
                )
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Imagen no encontrada"
         )
    })
    @GetMapping(value = "/{id_imagen}", produces = MediaTypes.HAL_JSON_VALUE)
    public ResponseEntity<EntityModel<ImagenDTO>> porId(@PathVariable Integer id_imagen) {
        try {
            ImagenDTO dto = imagenService.buscarPorId(id_imagen);
            return ResponseEntity.ok(assembler.toModel(dto));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(
        summary = "Registrar imagen",
        description = "Crea una nueva imagen dentro del catálogo."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "201",
            description = "Imagen registrada correctamente",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    value = """
                    {
                        "id_imagen": 6,
                        "nombre": "R-301 Golden Rampage",
                        "url": "https://example.com/imagenes/R301_Golden_Rampage.jpg",
                        "descripcion": "Imagen del aspecto legendario R-301 Golden Rampage.",
                        "id_item_fk": 6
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
    public ResponseEntity<EntityModel<ImagenDTO>> registrar(@Valid @RequestBody Imagen imagen) {
        try {
            ImagenDTO dto = imagenService.guardar(imagen);
            return ResponseEntity
                    .created(linkTo(methodOn(ImagenController.class).porId(dto.getId_imagen())).toUri())
                    .body(assembler.toModel(dto));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(
        summary = "Actualizar imagen",
        description = "Actualiza los datos de una imagen existente."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Imagen actualizada correctamente"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Imagen no encontrada"
        )
    })
    @PutMapping("/{id_imagen}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id_imagen, @Valid @RequestBody ImagenDTO imagenDTO) {
        try {
            ImagenDTO dto = imagenService.actualizar(id_imagen, imagenDTO);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
    
    @Operation(
        summary = "Eliminar imagen",
        description = "Elimina una imagen según su identificador del catálogo."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Imagen eliminada correctamente"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Imagen no encontrada"
        )
    })
    @DeleteMapping("/{id_imagen}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id_imagen) {
        try {
            String mensaje = imagenService.eliminar(id_imagen);
            return new ResponseEntity<>(mensaje, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
    
}