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

import com.digitalarcadev2.ms_catalogo.DTO.ItemsDTO;
import com.digitalarcadev2.ms_catalogo.assembler.ItemsModelAssembler;
import com.digitalarcadev2.ms_catalogo.model.Items;
import com.digitalarcadev2.ms_catalogo.service.ItemsService;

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
@RequestMapping("/api/v1/items")
@Tag(
    name = "Relación Juego - Item",
    description = "Endpoints para administrar las relaciones entre juegos e ítems del catálogo."
)
public class ItemsController {

    @Autowired
    private ItemsService itemsService;

    @Autowired
    private ItemsModelAssembler assembler;

    @Operation(
        summary = "Listar relaciones juego - item",
        description = "Obtiene todas las relaciones juego - item registradas en el catálogo."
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
                        "id_items": 1,
                        "id_juego_fk": 1,
                        "id_item_fk": 1
                    },
                    {
                        "id_items": 2,
                        "id_juego_fk": 2,
                        "id_item_fk": 2
                    }
                ]
                """
            )
        )
    )
    @GetMapping(produces = MediaTypes.HAL_JSON_VALUE)
    public ResponseEntity<CollectionModel<EntityModel<ItemsDTO>>> todas() {
        List<EntityModel<ItemsDTO>> items = itemsService.obtenerTodos().stream()
                .map(assembler::toModel)
                .collect(Collectors.toList());

        if (items.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(CollectionModel.of(
                items,
                linkTo(methodOn(ItemsController.class).todas()).withSelfRel()));
    }

    @Operation(
        summary = "Buscar relación juego - item por ID",
        description = "Obtiene una relación juego - item específica según su identificador."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Relación juego - item encontrada correctamente",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    value = """
                    {
                        "id_items": 1,
                        "id_juego_fk": 1,
                        "id_item_fk": 1
                    }
                    """
                )
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Relación juego - item no encontrada"
         )
    })
    @GetMapping(value = "/{id_items}", produces = MediaTypes.HAL_JSON_VALUE)
    public ResponseEntity<EntityModel<ItemsDTO>> porId(@PathVariable Integer id_items) {
        try {
            ItemsDTO dto = itemsService.buscarPorId(id_items);
            return ResponseEntity.ok(assembler.toModel(dto));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(
        summary = "Registrar relación juego - item",
        description = "Crea una nueva relación entre un juego y un ítem del catálogo."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "201",
            description = "Relación juego - item registrada correctamente",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    value = """
                    {
                        "id_items": 6,
                        "id_juego_fk": 6,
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
    public ResponseEntity<EntityModel<ItemsDTO>> registrar(@Valid @RequestBody Items items) {
        try {
            ItemsDTO dto = itemsService.guardar(items);
            return ResponseEntity
                    .created(linkTo(methodOn(ItemsController.class).porId(dto.getId_items())).toUri())
                    .body(assembler.toModel(dto));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(
        summary = "Actualizar relación juego - item",
        description = "Actualiza los datos de una relación juego - item existente."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Relación juego - item actualizada correctamente",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    value = """
                    {
                        "id_items": 1,
                        "id_juego_fk": 2,
                        "id_item_fk": 1
                    }
                    """
                )
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Relación juego - item no encontrada"
        )
    })
    @PutMapping("/{id_items}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id_items, @Valid @RequestBody ItemsDTO itemsDTO) {
        try {
            ItemsDTO dto = itemsService.actualizar(id_items, itemsDTO);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @Operation(
        summary = "Eliminar relación juego - item",
        description = "Elimina una relación juego - item según su identificador del catálogo."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Relación juego - item eliminada correctamente"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Relación juego - item no encontrada"
        )
    })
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
