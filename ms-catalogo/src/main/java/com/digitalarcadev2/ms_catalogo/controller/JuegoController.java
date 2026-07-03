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

import com.digitalarcadev2.ms_catalogo.DTO.JuegoDTO;
import com.digitalarcadev2.ms_catalogo.model.Juego;
import com.digitalarcadev2.ms_catalogo.service.JuegoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/juego")
@Tag(
    name = "Juego",
    description = "Endpoints para administrar los juegos del catálogo."
)
public class JuegoController {

    @Autowired
    private JuegoService juegoService;

    @Operation(
        summary = "Listar juegos",
        description = "Obtiene todos los juegos registrados en el catálogo."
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
                        "id_juego": 1,
                        "nombre": "Counter-Strike 2",
                        "descripcion": "Shooter competitivo con mercado de skins.",
                        "desarrollador": "Valve",
                        "fecha_lanzamiento": "27/09/2023"
                    },
                    {
                        "id_juego": 2,
                        "nombre": "DOTA 2",
                        "descripcion": "MOBA con objetos cosméticos intercambiables.",
                        "desarrollador": "Valve",
                        "fecha_lanzamiento": "09/07/2013"
                    }   
                ]
                """
            )
        )
    )
    @GetMapping
    public ResponseEntity<List<JuegoDTO>> todas() {
        List<JuegoDTO> lista = juegoService.obtenerTodos();
        return new ResponseEntity<>(lista, HttpStatus.OK);        
    }

    @Operation(
        summary = "Buscar juego por ID",
        description = "Obtiene un juego específico según su identificador."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Juego encontrado correctamente",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    value = """
                    {
                        "id_juego": 1,
                        "nombre": "Counter-Strike 2",
                        "descripcion": "Shooter competitivo con mercado de skins.",
                        "desarrollador": "Valve",
                        "fecha_lanzamiento": "27/09/2023"
                    }
                    """
                )
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Juego no encontrado"
         )
    })
    @GetMapping("/{id_juego}")
    public ResponseEntity<?> porId(@PathVariable Integer id_juego) {
        try {
            JuegoDTO dto = juegoService.buscarPorId(id_juego);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @Operation(
        summary = "Registrar juego",
        description = "Crea un nuevo juego dentro del catálogo."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "201",
            description = "Juego registrado correctamente",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    value = """
                    {
                        "id_juego": 6,
                        "nombre": "Apex Legends",
                        "descripcion": "Battle royale con personajes únicos y objetos cosméticos intercambiables.",
                        "desarrollador": "Respawn Entertainment",
                        "fecha_lanzamiento": "04/02/2019"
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
    public ResponseEntity<?> registrar(@Valid @RequestBody Juego juego) {
        try {
            JuegoDTO dto = juegoService.guardar(juego);
            return new ResponseEntity<>(dto, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al registrar el juego", HttpStatus.BAD_REQUEST);
        }
    }

    @Operation(
        summary = "Actualizar juego",
        description = "Actualiza los datos de un juego existente."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Juego actualizado correctamente",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    value = """
                    {
                        "id_juego": 1,
                        "nombre": "Counter-Strike 2",
                        "descripcion": "Shooter competitivo con mercado de skins intercambiables.",
                        "desarrollador": "Valve",
                        "fecha_lanzamiento": "27/09/2023"
                    }
                    """
                )
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Juego no encontrado"
        )
    })
    @PutMapping("/{id_juego}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id_juego, @Valid @RequestBody JuegoDTO juegoDTO) {
        try {
            JuegoDTO dto = juegoService.actualizar(id_juego, juegoDTO);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @Operation(
        summary = "Eliminar juego",
        description = "Elimina un juego según su identificador del catálogo."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Juego eliminado correctamente"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Juego no encontrado"
        )
    })
    @DeleteMapping("/{id_juego}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id_juego) {
        try {
            String mensaje = juegoService.eliminar(id_juego);
            return new ResponseEntity<>(mensaje, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

}
