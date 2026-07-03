package com.digitalarcadev2.ms_transaccion.controller;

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

import com.digitalarcadev2.ms_transaccion.DTO.TransaccionDTO;
import com.digitalarcadev2.ms_transaccion.assembler.TransaccionModelAssembler;
import com.digitalarcadev2.ms_transaccion.model.Transaccion;
import com.digitalarcadev2.ms_transaccion.service.TransaccionService;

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
@RequestMapping("/api/v1/transaccion")
@Tag(
    name = "Transacción",
    description = "Endpoints para administrar las transacciones del sistema."
)
public class TransaccionController {

    @Autowired
    private TransaccionService transaccionService;

    @Autowired
    private TransaccionModelAssembler assembler;

    @Operation(
        summary = "Listar transacciones",
        description = "Obtiene todas las transacciones registradas en el sistema."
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
                        "id_transaccion": 1,
                        "fecha": "2026-07-02",
                        "hora": "10:00:00",
                        "monto_total": 45000,
                        "estado": "APROBADA",
                        "id_usuario": 1,
                        "usuario": {
                            "id_usuario": 1,
                            "nombre_usuario": "anap"
                        },
                        "id_item": 1,
                        "items": {
                            "id_items": 1,
                            "juego": {
                                "id_juego": 1,
                                "nombre": "Ruinas del Vacío",
                                "descripcion": "Un RPG de exploración."
                            },
                            "item": {
                                "id_item": 1,
                                "nombre": "AK-47 Redline",
                                "descripcion": "Skin de rareza clasificada para el AK-47.",
                                "rareza": "Clasificada",
                                "precio": 45000
                            }
                        },
                        "id_metodo_pago_fk": 1
                    }
                ]
                """
            )
        )
    )
    @GetMapping(produces = MediaTypes.HAL_JSON_VALUE)
    public ResponseEntity<CollectionModel<EntityModel<TransaccionDTO>>> todas() {
        List<EntityModel<TransaccionDTO>> transacciones = transaccionService.obtenerTodos().stream()
                .map(assembler::toModel)
                .collect(Collectors.toList());

        if (transacciones.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(CollectionModel.of(
                transacciones,
                linkTo(methodOn(TransaccionController.class).todas()).withSelfRel()));
    }

    @Operation(
        summary = "Buscar transacción por ID",
        description = "Obtiene una transacción específica según su identificador."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Transacción encontrada correctamente",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    value = """
                    {
                        "id_transaccion": 1,
                        "fecha": "2026-07-02",
                        "hora": "10:00:00",
                        "monto_total": 45000,
                        "estado": "APROBADA",
                        "id_usuario": 1,
                        "usuario": {
                            "id_usuario": 1,
                            "nombre_usuario": "anap"
                        },
                        "id_item": 1,
                        "items": {
                            "id_items": 1,
                            "juego": {
                                "id_juego": 1,
                                "nombre": "Ruinas del Vacío",
                                "descripcion": "Un RPG de exploración."
                            },
                            "item": {
                                "id_item": 1,
                                "nombre": "AK-47 Redline",
                                "descripcion": "Skin de rareza clasificada para el AK-47.",
                                "rareza": "Clasificada",
                                "precio": 45000
                            }
                        },
                        "id_metodo_pago_fk": 1
                    }
                    """
                )
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Transacción no encontrada"
         )
    })
    @GetMapping(value = "/{id_transaccion}", produces = MediaTypes.HAL_JSON_VALUE)
    public ResponseEntity<EntityModel<TransaccionDTO>> porId(@PathVariable Integer id_transaccion) {
        try {
            TransaccionDTO dto = transaccionService.buscarPorId(id_transaccion);
            return ResponseEntity.ok(assembler.toModel(dto));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(
        summary = "Registrar transacción",
        description = "Crea una nueva transacción dentro del sistema."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "201",
            description = "Transacción registrada correctamente",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    value = """
                    {
                        "id_transaccion": 6,
                        "fecha": "2026-07-02",
                        "hora": "15:30:00",
                        "monto_total": 80000,
                        "estado": "PENDIENTE",
                        "id_usuario": 2,
                        "usuario": {
                            "id_usuario": 2,
                            "nombre_usuario": "luiss"
                        },
                        "id_item": 2,
                        "items": {
                            "id_items": 2,
                            "juego": {
                                "id_juego": 2,
                                "nombre": "Legado de Acero",
                                "descripcion": "Shooter táctico multijugador."
                            },
                            "item": {
                                "id_item": 2,
                                "nombre": "Phantom Assassin Arcana",
                                "descripcion": "Aspecto Arcana para el héroe Phantom Assassin.",
                                "rareza": "Arcana",
                                "precio": 80000
                            }
                        },
                        "id_metodo_pago_fk": 2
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
    public ResponseEntity<EntityModel<TransaccionDTO>> registrar(@Valid @RequestBody Transaccion transaccion) {
        try {
            TransaccionDTO dto = transaccionService.guardar(transaccion);
            return ResponseEntity
                    .created(linkTo(methodOn(TransaccionController.class).porId(dto.getId_transaccion())).toUri())
                    .body(assembler.toModel(dto));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(
        summary = "Actualizar transacción",
        description = "Actualiza los datos de una transacción existente."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Transacción actualizada correctamente",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    value = """
                    {
                        "id_transaccion": 1,
                        "fecha": "2026-07-02",
                        "hora": "10:00:00",
                        "monto_total": 45000,
                        "estado": "RECHAZADA",
                        "id_usuario": 1,
                        "usuario": {
                            "id_usuario": 1,
                            "nombre_usuario": "anap"
                        },
                        "id_item": 1,
                        "items": {
                            "id_items": 1,
                            "juego": {
                                "id_juego": 1,
                                "nombre": "Ruinas del Vacío",
                                "descripcion": "Un RPG de exploración."
                            },
                            "item": {
                                "id_item": 1,
                                "nombre": "AK-47 Redline",
                                "descripcion": "Skin de rareza clasificada para el AK-47.",
                                "rareza": "Clasificada",
                                "precio": 45000
                            }
                        },
                        "id_metodo_pago_fk": 2
                    }
                    """
                )
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Transacción no encontrada"
        )
    })
    @PutMapping("/{id_transaccion}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id_transaccion, @Valid @RequestBody TransaccionDTO transaccionDTO) {
        try {
            TransaccionDTO dto = transaccionService.actualizar(id_transaccion, transaccionDTO);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @Operation(
        summary = "Eliminar transacción",
        description = "Elimina una transacción según su identificador del sistema."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Transacción eliminada correctamente"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Transacción no encontrada"
        )
    })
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
