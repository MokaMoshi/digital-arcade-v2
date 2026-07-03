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

import com.digitalarcadev2.ms_usuarios.DTO.RolDTO;
import com.digitalarcadev2.ms_usuarios.model.Rol;
import com.digitalarcadev2.ms_usuarios.service.RolService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/rol")
@Tag(
    name = "Rol",
    description = "Endpoints para administrar los roles de los usuarios."
)
public class RolController {

    @Autowired
    private RolService rolService;

    @Operation(
        summary = "Listar roles",
        description = "Obtiene todos los roles registrados en el sistema."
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
                        "id_rol": 1,
                        "nombre": "Administrador",
                        "descripcion": "Gestiona el sistema y administra usuarios."
                    },
                    {
                        "id_rol": 2,
                        "nombre": "Vendedor",
                        "descripcion": "Publica y administra los ítems en venta."
                    }
                ]
                 """
            )
        )
    )
    @GetMapping
    public ResponseEntity<List<RolDTO>> todas() {
        List<RolDTO> lista = rolService.obtenerTodos();
        return new ResponseEntity<>(lista, HttpStatus.OK);        
    }

    @Operation(
        summary = "Buscar rol por ID",
        description = "Obtiene un rol específico según su identificador."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Rol encontrado correctamente",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    value = """
                    {
                        "id_rol": 1,
                        "nombre": "Administrador",
                        "descripcion": "Gestiona el sistema y administra usuarios."
                    }
                    """
                )
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Rol no encontrado"
         )
    })
    @GetMapping("/{id_rol}")
    public ResponseEntity<?> porId(@PathVariable Integer id_rol) {
        try {
            RolDTO dto = rolService.buscarPorId(id_rol);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @Operation(
        summary = "Registrar rol",
        description = "Crea un nuevo rol en el sistema."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "201",
            description = "Rol registrado correctamente",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    value = """
                    {
                        "id_rol": 4,
                        "nombre": "Moderador",
                        "descripcion": "Supervisa la actividad de los usuarios y el contenido."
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
    public ResponseEntity<?> registrar(@Valid @RequestBody Rol rol) {
        try {
            RolDTO dto = rolService.guardar(rol);
            return new ResponseEntity<>(dto, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al registrar el rol", HttpStatus.BAD_REQUEST);
        }
    }

    @Operation(
        summary = "Actualizar rol",
        description = "Actualiza los datos de un rol existente."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Rol actualizado correctamente",
            content = @Content(
                mediaType = "application/json",
                examples = @ExampleObject(
                    value = """
                    {
                        "id_rol": 1,
                        "nombre": "Administrador",
                        "descripcion": "Tiene acceso completo al sistema y puede gestionar todos los aspectos del mismo."
                    }
                    """
                )
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Rol no encontrado"
        )
    })
    @PutMapping("/{id_rol}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id_rol, @Valid @RequestBody RolDTO rolDTO) {
        try {
            RolDTO dto = rolService.actualizar(id_rol, rolDTO);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @Operation(
        summary = "Eliminar rol",
        description = "Elimina un rol específico del sistema."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Rol eliminado correctamente"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Rol no encontrado"
        )
    })
    @DeleteMapping("/{id_rol}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id_rol) {
        try {
            String mensaje = rolService.eliminar(id_rol);
            return new ResponseEntity<>(mensaje, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
    
}