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

import com.digitalarcadev2.ms_catalogo.DTO.ItemDTO;
import com.digitalarcadev2.ms_catalogo.assembler.ItemModelAssembler;
import com.digitalarcadev2.ms_catalogo.model.Item;
import com.digitalarcadev2.ms_catalogo.service.ItemService;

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
@RequestMapping("/api/v1/item")
@Tag(
    name = "Ítem",
    description = "Endpoints para administrar los ítems del catálogo."
)
public class ItemController {

    @Autowired
    private ItemService itemService;

    @Autowired
    private ItemModelAssembler assembler;

    @Operation(
        summary = "Listar ítems",
        description = "Obtiene todos los ítems registrados en el catálogo."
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
                        "id_item": 1,
                        "nombre": "AK-47 Redline",
                        "descripcion": "Skin para el rifle AK-47 con diseño rojo y negro.",
                        "rareza": "Clasificado",
                        "precio": 15000,
                        "stock": 3,
                        "estado": "Disponible"
                    },
                    {
                        "id_item": 2,
                        "nombre": "Phantom Assassin Arcana",
                        "descripcion": "Aspecto exclusivo para Phantom Assassin con efectos especiales.",
                        "rareza": "Arcana",
                        "precio": 85000,
                        "stock": 1,
                        "estado": "Disponible"
                    }
                ]
                """
            )
        )
    )
    @GetMapping(produces = MediaTypes.HAL_JSON_VALUE)
    public ResponseEntity<CollectionModel<EntityModel<ItemDTO>>> todas() {
        List<EntityModel<ItemDTO>> items = itemService.obtenerTodos().stream()
                .map(assembler::toModel)
                .collect(Collectors.toList());

        if (items.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(CollectionModel.of(
                items,
                linkTo(methodOn(ItemController.class).todas()).withSelfRel()));
    }

    @Operation(
        summary = "Buscar ítem por ID",
        description = "Obtiene un ítem específico según su identificador."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Ítem encontrado correctamente",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    value = """
                    {
                        "id_item": 1,
                        "nombre": "AK-47 Redline",
                        "descripcion": "Skin para el rifle AK-47 con diseño rojo y negro.",
                        "rareza": "Clasificado",
                        "precio": 15000,
                        "stock": 3,
                        "estado": "Disponible"
                    }
                    """
                )
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Ítem no encontrado"
         )
    })
    @GetMapping(value = "/{id_item}", produces = MediaTypes.HAL_JSON_VALUE)
    public ResponseEntity<EntityModel<ItemDTO>> porId(@PathVariable Integer id_item) {
        try {
            ItemDTO dto = itemService.buscarPorId(id_item);
            return ResponseEntity.ok(assembler.toModel(dto));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(
        summary = "Registrar ítem",
        description = "Crea un nuevo ítem dentro del catálogo."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "201",
            description = "Ítem registrado correctamente",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    value = """
                    {
                        "id_item": 6,
                        "nombre": "R-301 Golden Rampage",
                        "descripcion": "Aspecto legendario para el fusil de asalto R-301.",
                        "rareza": "Legendario",
                        "precio": 45000,
                        "stock": 10,
                        "estado": "Disponible"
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
    public ResponseEntity<EntityModel<ItemDTO>> registrar(@Valid @RequestBody Item item) {
        try {
            ItemDTO dto = itemService.guardar(item);
            return ResponseEntity
                    .created(linkTo(methodOn(ItemController.class).porId(dto.getId_item())).toUri())
                    .body(assembler.toModel(dto));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(
        summary = "Actualizar ítem",
        description = "Actualiza los datos de un ítem existente."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Ítem actualizado correctamente",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    value = """
                    {
                        "id_item": 1,
                        "nombre": "AK-47 Redline",
                        "descripcion": "Skin para el rifle AK-47 con diseño rojo y negro.",
                        "rareza": "Clasificado",
                        "precio": 15000,
                        "stock": 1,
                        "estado": "Disponible"
                    }
                    """
                )
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Ítem no encontrado"
        )
    })
    @PutMapping("/{id_item}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id_item, @Valid @RequestBody ItemDTO itemDTO) {
        try {
            ItemDTO dto = itemService.actualizar(id_item, itemDTO);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @Operation(
        summary = "Eliminar ítem",
        description = "Elimina un ítem según su identificador del catálogo."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Ítem eliminado correctamente"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Ítem no encontrado"
        )
    })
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
