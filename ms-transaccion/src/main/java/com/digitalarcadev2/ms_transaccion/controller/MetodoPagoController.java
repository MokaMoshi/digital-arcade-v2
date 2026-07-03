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

import com.digitalarcadev2.ms_transaccion.DTO.MetodoPagoDTO;
import com.digitalarcadev2.ms_transaccion.model.MetodoPago;
import com.digitalarcadev2.ms_transaccion.service.MetodoPagoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/metodo_pago")
@Tag(
    name = "Metodo de Pago",
    description = "Endpoints para administrar los métodos de pago."
)
public class MetodoPagoController {

    @Autowired
    private MetodoPagoService metodoPagoService;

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
                        "nombre": "Tarjeta de Debito",
                        "descripcion": "Pago realizaco mediante tarjeta de débito."
                    },
                    {
                        "id_metodo_pago": 2,
                        "nombre": "Tarjeta de Credito",
                        "descripcion": "Pago realizaco mediante tarjeta de crédito."
                    }
                ]
                """
            )
        ) 
    )
    @GetMapping
    public ResponseEntity<List<MetodoPagoDTO>> todas() {
        List<MetodoPagoDTO> lista = metodoPagoService.obtenerTodos();
        return new ResponseEntity<>(lista, HttpStatus.OK);        
    }

    @Operation(
        summary = "Buscar método de pago por ID",
        description = "Obtiene un método de pago específico según su identificador."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Método de pago encontrado correctamente"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Método de pago no encontrado"
         )
    })
    @GetMapping("/{id_metodo_pago}")
    public ResponseEntity<?> porId(@PathVariable Integer id_metodo_pago) {
        try {
            MetodoPagoDTO dto = metodoPagoService.buscarPorId(id_metodo_pago);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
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
                        "id_metodo_pago": 4,
                        "nombre": "PayPal",
                        "descripcion": "Pago realizado mediante la plataforma PayPal."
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
    public ResponseEntity<?> registrar(@Valid @RequestBody MetodoPago metodoPago) {
        try {
            MetodoPagoDTO dto = metodoPagoService.guardar(metodoPago);
            return new ResponseEntity<>(dto, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al registrar el método de pago", HttpStatus.BAD_REQUEST);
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
                        "nombre": "Tarjeta de Debito",
                        "descripcion": "Pago realizado con tarjeta de débito."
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
