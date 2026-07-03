package com.digitalarcadev2.ms_usuarios.controller;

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

import com.digitalarcadev2.ms_usuarios.DTO.UsuarioDTO;
import com.digitalarcadev2.ms_usuarios.model.Usuario;
import com.digitalarcadev2.ms_usuarios.service.UsuarioService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/usuario")
@Tag(
    name = "Usuario",
    description = "Endpoints para administrar los usuarios del sistema."
)
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @Operation(
        summary = "Listar usuarios",
        description = "Obtiene todos los usuarios registrados en el sistema."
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
                        "id_usuario": 1,
                        "nombre": "Lucas Romero",
                        "email": "lucas.romero@email.com",
                        "contrasena": "lucas123",
                        "nombre_usuario": "LucasR",
                        "Estado": "Activo",
                        "id_rol_fk": 1
                    },
                    {
                        "id_usuario": 2,
                        "nombre": "Valentina Ríos",
                        "email": "valentina.rios@email.com",
                        "contrasena": "vale2026",
                        "nombre_usuario": "ValeR",
                        "Estado": "Activo",
                        "id_rol_fk": 3
                    }
                ]
                """
            )
        )
    )
    @GetMapping
    public ResponseEntity<List<UsuarioDTO>> todas() {
        List<UsuarioDTO> lista = usuarioService.obtenerTodos();
        return new ResponseEntity<>(lista, HttpStatus.OK);        
    }

    @Operation(
        summary = "Buscar usuario por ID",
        description = "Obtiene un usuario específico según su identificador."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Usuario encontrado correctamente",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    value = """
                    {
                        "id_usuario": 1,
                        "nombre": "Lucas Romero",
                        "email": "lucas.romero@email.com",
                        "contrasena": "lucas123",
                        "nombre_usuario": "LucasR",
                        "estado": "Activo",
                        "id_rol_fk": 1
                    }
                    """
                )
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Usuario no encontrado"
         )
    })
    @GetMapping("/{id_usuario}")
    public ResponseEntity<?> porId(@PathVariable Integer id_usuario) {
        try {
            UsuarioDTO dto = usuarioService.buscarPorId(id_usuario);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @Operation(
        summary = "Registrar usuario",
        description = "Crea un nuevo usuario en el sistema."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "201",
            description = "Usuario registrado correctamente",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    value = """
                    {
                        "id_usuario": 6,
                        "nombre": "Sofía Martínez",
                        "email": "sofia.martinez@email.com",
                        "contrasena": "sofia123",
                        "nombre_usuario": "SofíaM",
                        "estado": "Activo",
                        "id_rol_fk": 2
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
    public ResponseEntity<?> registrar(@Valid @RequestBody Usuario usuario) {
        try {
            UsuarioDTO dto = usuarioService.guardar(usuario);
            return new ResponseEntity<>(dto, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al registrar el usuario", HttpStatus.BAD_REQUEST);
        }
    }

    @Operation(
        summary = "Actualizar usuario",
        description = "Actualiza los datos de un usuario existente."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Usuario actualizado correctamente",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    value = """
                    {
                        "id_usuario": 1,
                        "nombre": "Lucas Romero",
                        "email": "lucas.romero@email.com",
                        "contrasena": "lucas123",
                        "nombre_usuario": "LucasR",
                        "estado": "Activo",
                        "id_rol_fk": 2
                    }
                    """
                )
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Usuario no encontrado"
        )
    })
    @PutMapping("/{id_usuario}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id_usuario, @Valid @RequestBody UsuarioDTO usuarioDTO) {
        try {
            UsuarioDTO dto = usuarioService.actualizar(id_usuario, usuarioDTO);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @Operation(
        summary = "Eliminar usuario",
        description = "Elimina un usuario según su identificador del sistema."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Usuario eliminado correctamente"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Usuario no encontrado"
        )
    })
    @DeleteMapping("/{id_usuario}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id_usuario) {
        try {
            String mensaje = usuarioService.eliminar(id_usuario);
            return new ResponseEntity<>(mensaje, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

}
