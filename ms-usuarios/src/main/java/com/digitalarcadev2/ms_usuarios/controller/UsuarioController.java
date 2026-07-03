package com.digitalarcadev2.ms_usuarios.controller;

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

import com.digitalarcadev2.ms_usuarios.DTO.UsuarioDTO;
import com.digitalarcadev2.ms_usuarios.assembler.UsuarioModelAssembler;
import com.digitalarcadev2.ms_usuarios.model.Usuario;
import com.digitalarcadev2.ms_usuarios.service.UsuarioService;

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
@RequestMapping("/api/v1/usuario")
@Tag(
    name = "Usuario",
    description = "Endpoints para administrar los usuarios del sistema."
)
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private UsuarioModelAssembler assembler;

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
                        "nombre": "Ana Pérez",
                        "correo": "ana@digitalarcade.cl",
                        "contrasena": "********",
                        "nombre_usuario": "anap",
                        "estado": "ACTIVO",
                        "id_rol_fk": 1
                    },
                    {
                        "id_usuario": 2,
                        "nombre": "Luis Soto",
                        "correo": "luis@digitalarcade.cl",
                        "contrasena": "********",
                        "nombre_usuario": "luiss",
                        "estado": "ACTIVO",
                        "id_rol_fk": 2
                    }
                ]
                """
            )
        )
    )
    @GetMapping(produces = MediaTypes.HAL_JSON_VALUE)
    public ResponseEntity<CollectionModel<EntityModel<UsuarioDTO>>> todas() {
        List<EntityModel<UsuarioDTO>> usuarios = usuarioService.obtenerTodos().stream()
                .map(assembler::toModel)
                .collect(Collectors.toList());

        if (usuarios.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(CollectionModel.of(
                usuarios,
                linkTo(methodOn(UsuarioController.class).todas()).withSelfRel()));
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
                        "nombre": "Ana Pérez",
                        "correo": "ana@digitalarcade.cl",
                        "contrasena": "********",
                        "nombre_usuario": "anap",
                        "estado": "ACTIVO",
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
    @GetMapping(value = "/{id_usuario}", produces = MediaTypes.HAL_JSON_VALUE)
    public ResponseEntity<EntityModel<UsuarioDTO>> porId(@PathVariable Integer id_usuario) {
        try {
            UsuarioDTO dto = usuarioService.buscarPorId(id_usuario);
            return ResponseEntity.ok(assembler.toModel(dto));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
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
                        "nombre": "Camila Rojas",
                        "correo": "camila@digitalarcade.cl",
                        "contrasena": "********",
                        "nombre_usuario": "camilar",
                        "estado": "ACTIVO",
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
    @PostMapping(produces = MediaTypes.HAL_JSON_VALUE)
    public ResponseEntity<EntityModel<UsuarioDTO>> registrar(@Valid @RequestBody Usuario usuario) {
        try {
            UsuarioDTO dto = usuarioService.guardar(usuario);
            return ResponseEntity
                    .created(linkTo(methodOn(UsuarioController.class).porId(dto.getId_usuario())).toUri())
                    .body(assembler.toModel(dto));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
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
                        "nombre": "Ana Pérez",
                        "correo": "ana.perez@digitalarcade.cl",
                        "contrasena": "********",
                        "nombre_usuario": "anap",
                        "estado": "INACTIVO",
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
