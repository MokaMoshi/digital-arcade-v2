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

import com.digitalarcadev2.ms_transaccion.DTO.MetodoPagoDTO;
import com.digitalarcadev2.ms_transaccion.assembler.MetodoPagoModelAssembler;
import com.digitalarcadev2.ms_transaccion.model.MetodoPago;
import com.digitalarcadev2.ms_transaccion.service.MetodoPagoService;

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
@RequestMapping("/api/v1/metodo_pago")
@Tag(
    name = "Metodo de Pago",
    description = "Endpoints para administrar los métodos de pago."
)
public class MetodoPagoController {

    @Autowired
    private MetodoPagoService metodoPagoService;

    @Autowired
    private MetodoPagoModelAssembler assembler;

    @Operation(
        summary = "Listar métodos de pago",
        description = "Obtiene todos los métodos de pago registrados."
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
                        "id_metodo_pago": 1,
                        "nombre": "Tarjeta de crédito",
                        "descripcion": "Pago con tarjeta de crédito"
                    },
                    {
                        "id_metodo_pago": 2,
                        "nombre": "Transferencia bancaria",
                        "descripcion": "Pago mediante transferencia bancaria"
                    }
                ]
                """
            )
        )
    )
    @GetMapping(produces = MediaTypes.HAL_JSON_VALUE)
    public ResponseEntity<CollectionModel<EntityModel<MetodoPagoDTO>>> todas() {
        List<EntityModel<MetodoPagoDTO>> metodosPago = metodoPagoService.obtenerTodos().stream()
                .map(assembler::toModel)
                .collect(Collectors.toList());

        if (metodosPago.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(CollectionModel.of(
                metodosPago,
                linkTo(methodOn(MetodoPagoController.class).todas()).withSelfRel()));
    }

    @Operation(
        summary = "Buscar método de pago por ID",
        description = "Obtiene un método de pago específico según su identificador."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Método de pago encontrado correctamente",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    value = """
                    {
                        "id_metodo_pago": 1,
                        "nombre": "Tarjeta de crédito",
                        "descripcion": "Pago con tarjeta de crédito"
                    }
                    """
                )
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Método de pago no encontrado"
         )
    })
    @GetMapping(value = "/{id_metodo_pago}", produces = MediaTypes.HAL_JSON_VALUE)
    public ResponseEntity<EntityModel<MetodoPagoDTO>> porId(@PathVariable Integer id_metodo_pago) {
        try {
            MetodoPagoDTO dto = metodoPagoService.buscarPorId(id_metodo_pago);
            return ResponseEntity.ok(assembler.toModel(dto));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(
        summary = "Registrar método de pago",
        description = "Crea un nuevo método de pago."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "201",
            description = "Método de pago registrado correctamente",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    value = """
                    {
                        "id_metodo_pago": 3,
                        "nombre": "Billetera digital",
                        "descripcion": "Pago mediante billetera electrónica"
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
    public ResponseEntity<EntityModel<MetodoPagoDTO>> registrar(@Valid @RequestBody MetodoPago metodoPago) {
        try {
            MetodoPagoDTO dto = metodoPagoService.guardar(metodoPago);
            return ResponseEntity
                    .created(linkTo(methodOn(MetodoPagoController.class).porId(dto.getId_metodo_pago())).toUri())
                    .body(assembler.toModel(dto));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(
        summary = "Actualizar método de pago",
        description = "Actualiza los datos de un método de pago existente."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Método de pago actualizado correctamente",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    value = """
                    {
                        "id_metodo_pago": 1,
                        "nombre": "Tarjeta de crédito",
                        "descripcion": "Pago con tarjeta de crédito o débito"
                    }
                    """
                )
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Método de pago no encontrado"
        )
    })
    @PutMapping("/{id_metodo_pago}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id_metodo_pago, @Valid @RequestBody MetodoPagoDTO metodoPagoDTO) {
        try {
            MetodoPagoDTO dto = metodoPagoService.actualizar(id_metodo_pago, metodoPagoDTO);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @Operation(
        summary = "Eliminar método de pago",
        description = "Elimina un método de pago específico según su identificador."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Método de pago eliminado correctamente"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Método de pago no encontrado"
        )
    })
    @DeleteMapping("/{id_metodo_pago}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id_metodo_pago) {
        try {
            String mensaje = metodoPagoService.eliminar(id_metodo_pago);
            return new ResponseEntity<>(mensaje, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
    
}
