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

import com.digitalarcadev2.ms_transaccion.DTO.TransaccionDTO;
import com.digitalarcadev2.ms_transaccion.model.Transaccion;
import com.digitalarcadev2.ms_transaccion.service.TransaccionService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/transaccion")
@Tag(
    name = "Transacción",
    description = "Endpoints para administrar las transacciones del sistema."
)
public class TransaccionController {

    @Autowired
    private TransaccionService transaccionService;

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
                        "fecha": "12/01/2026",
                        "hora": "14:35:20",
                        "monto_total": 15000,
                        "estado": "Completada",
                        "id_usuario": 1,
                        "usuario": {
                            "id_usuario": 1,
                            "nombre_usuario": "LucasR"
                        },
                        "id_item": 1,
                        "items": {
                            "id_items": 1,
                            "juego": {
                                "id_juego": 1,
                                "nombre": "Counter-Strike 2",
                                "descripcion": "Shooter competitivo con mercado de skins"
                            },
                            "item": {
                                "id_item": 1,
                                "nombre": "AK-47 | Redline",
                                "descripcion": "Skin para el rifle AK-47 con diseño rojo y negro.",
                                "rareza": "Clasificado",
                                "precio": 15000
                            }
                        },
                        "id_metodo_pago_fk": 1
                    },
                    {
                        "id_transaccion": 2,
                        "fecha": "28/02/2026",
                        "hora": "18:10:45",
                        "monto_total": 85000,
                        "estado": "Completada",
                        "id_usuario": 2,
                        "usuario": {
                            "id_usuario": 2,
                            "nombre_usuario": "ValeR"
                        },
                        "id_item": 2,
                        "items": {
                            "id_items": 2,
                            "juego": {
                                "id_juego": 2,
                                "nombre": "Dota 2",
                                "descripcion": "MOBA con objetos cosméticos intercambiables"
                            },
                            "item": {
                                "id_item": 2,
                                "nombre": "Phantom Assassin Arcana",
                                "descripcion": "Aspecto exclusivo para Phantom Assassin con efectos especiales.",
                                "rareza": "Arcana",
                                "precio": 85000
                            }
                        },
                        "id_metodo_pago_fk": 2
                    }
                ]
                """
            )
        )
    )
    @GetMapping
    public ResponseEntity<List<TransaccionDTO>> todas() {
        List<TransaccionDTO> lista = transaccionService.obtenerTodos();
        return new ResponseEntity<>(lista, HttpStatus.OK);        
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
                        "fecha": "12/01/2026",
                        "hora": "14:35:20",
                        "monto_total": 15000,
                        "estado": "Completada",
                        "id_usuario": 1,
                        "usuario": {
                            "id_usuario": 1,
                            "nombre_usuario": "LucasR"
                        },
                        "id_item": 1,
                        "items": {
                            "id_items": 1,
                            "juego": {
                                "id_juego": 1,
                                "nombre": "Counter-Strike 2",
                                "descripcion": "Shooter competitivo con mercado de skins"
                            },
                            "item": {
                                "id_item": 1,
                                "nombre": "AK-47 | Redline",
                                "descripcion": "Skin para el rifle AK-47 con diseño rojo y negro.",
                                "rareza": "Clasificado",
                                "precio": 15000
                                }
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
    @GetMapping("/{id_transaccion}")
    public ResponseEntity<?> porId(@PathVariable Integer id_transaccion) {
        try {
            TransaccionDTO dto = transaccionService.buscarPorId(id_transaccion);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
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
                        "fecha": "12/01/2026",
                        "hora": "14:00:00",
                        "monto_total": 15000,
                        "estado": "Completada",
                        "id_usuario": 1,
                        "usuario": {
                            "id_usuario": 1,
                            "nombre_usuario": "LucasR"
                        },
                        "id_item": 6,
                        "items": {
                            "id_items": 6,
                            "juego": {
                                "id_juego": 6,
                                "nombre": "Apex Legends",
                                "descripcion": "Battle royale con personajes únicos y objetos cosméticos intercambiables."
                            },
                            "item": {
                                "id_item": 6,
                                "nombre": "R-301 Golden Rampage",
                                "descripcion": "Aspecto legendario para el fusil de asalto R-301.",
                                "rareza": "Legendario",
                                "precio": 45000
                                }
                            }
                        },
                        "id_metodo_pago_fk": 1
                    },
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
    public ResponseEntity<?> registrar(@Valid @RequestBody Transaccion transaccion) {
        try {
            TransaccionDTO dto = transaccionService.guardar(transaccion);
            return new ResponseEntity<>(dto, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al registrar la transacción", HttpStatus.BAD_REQUEST);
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
                        "fecha": "12/01/2026",
                        "hora": "14:35:20",
                        "monto_total": 15000,
                        "estado": "Completada",
                        "id_usuario": 1,
                        "usuario": {
                            "id_usuario": 1,
                            "nombre_usuario": "LucasR"
                        },
                        "id_item": 1,
                        "items": {
                            "id_items": 1,
                            "juego": {
                                "id_juego": 1,
                                "nombre": "Counter-Strike 2",
                                "descripcion": "Shooter competitivo con mercado de skins"
                            },
                            "item": {
                                "id_item": 1,
                                "nombre": "AK-47 | Redline",
                                "descripcion": "Skin para el rifle AK-47 con diseño rojo y negro.",
                                "rareza": "Clasificado",
                                "precio": 15000
                                }
                            }
                        },
                        "id_metodo_pago_fk": 2
                    },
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
