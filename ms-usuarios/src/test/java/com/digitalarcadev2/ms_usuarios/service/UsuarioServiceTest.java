package com.digitalarcadev2.ms_usuarios.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.digitalarcadev2.ms_usuarios.DTO.UsuarioDTO;
import com.digitalarcadev2.ms_usuarios.model.Rol;
import com.digitalarcadev2.ms_usuarios.model.Usuario;
import com.digitalarcadev2.ms_usuarios.repository.UsuarioRepository;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private RolService rolService;

    @InjectMocks
    private UsuarioService usuarioService;

    private Usuario crearUsuario() {
        Usuario u = new Usuario();
        u.setId_usuario(1);
        u.setNombre("Ana Pérez");
        u.setCorreo("ana@digitalarcade.cl");
        u.setContrasena("clave123");
        u.setNombre_usuario("anap");
        u.setEstado("ACTIVO");

        Rol rol = new Rol();
        rol.setId_rol(1);
        u.setRol(rol);

        return u;
    }

    @Test
    @DisplayName("Debería listar todos los usuarios registrados")
    void shouldReturnAllUsuarios() {
        // Given
        when(usuarioRepository.findAll()).thenReturn(List.of(crearUsuario()));

        // When
        List<UsuarioDTO> resultado = usuarioService.obtenerTodos();

        // Then
        assertEquals(1, resultado.size());
        assertEquals("anap", resultado.get(0).getNombre_usuario());
        verify(usuarioRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Debería encontrar un usuario existente por su ID")
    void shouldFindUsuarioById() {
        // Given
        Usuario u = crearUsuario();
        when(usuarioRepository.findById(1)).thenReturn(Optional.of(u));

        // When
        UsuarioDTO resultado = usuarioService.buscarPorId(1);

        // Then
        assertEquals(1, resultado.getId_usuario());
        assertEquals(1, resultado.getId_rol_fk());
    }

    @Test
    @DisplayName("Debería lanzar una excepción al buscar un usuario que no existe")
    void shouldThrowExceptionWhenUsuarioNotFoundById() {
        // Given
        when(usuarioRepository.findById(99)).thenReturn(Optional.empty());

        // When
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> usuarioService.buscarPorId(99));

        // Then
        assertEquals("Usuario no encontrado", exception.getMessage());
    }

    @Test
    @DisplayName("Debería guardar un nuevo usuario")
    void shouldSaveNewUsuario() {
        // Given
        Usuario nuevo = crearUsuario();
        when(usuarioRepository.save(nuevo)).thenReturn(nuevo);

        // When
        UsuarioDTO resultado = usuarioService.guardar(nuevo);

        // Then
        assertEquals("ana@digitalarcade.cl", resultado.getCorreo());
        verify(usuarioRepository, times(1)).save(nuevo);
    }

    @Test
    @DisplayName("Debería actualizar los datos de un usuario existente, incluyendo su rol")
    void shouldUpdateExistingUsuarioWithRol() {
        // Given
        Usuario u = crearUsuario();
        Rol nuevoRol = new Rol();
        nuevoRol.setId_rol(2);

        UsuarioDTO cambios = new UsuarioDTO();
        cambios.setEstado("INACTIVO");
        cambios.setId_rol_fk(2);

        when(usuarioRepository.findById(1)).thenReturn(Optional.of(u));
        when(rolService.buscarEntidadPorId(2)).thenReturn(nuevoRol);
        when(usuarioRepository.save(any(Usuario.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // When
        UsuarioDTO resultado = usuarioService.actualizar(1, cambios);

        // Then
        assertEquals("INACTIVO", resultado.getEstado());
        assertEquals(2, resultado.getId_rol_fk());
        verify(rolService, times(1)).buscarEntidadPorId(2);
    }

    @Test
    @DisplayName("Debería lanzar una excepción al actualizar un usuario que no existe")
    void shouldThrowExceptionWhenUpdatingNonExistentUsuario() {
        // Given
        when(usuarioRepository.findById(99)).thenReturn(Optional.empty());

        // When
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> usuarioService.actualizar(99, new UsuarioDTO()));

        // Then
        assertEquals("Usuario no encontrado", exception.getMessage());
        verify(usuarioRepository, never()).save(any(Usuario.class));
    }

    @Test
    @DisplayName("Debería eliminar un usuario existente")
    void shouldDeleteExistingUsuario() {
        // Given
        Usuario u = crearUsuario();
        when(usuarioRepository.findById(1)).thenReturn(Optional.of(u));

        // When
        String resultado = usuarioService.eliminar(1);

        // Then
        assertEquals("Usuario eliminado exitosamente", resultado);
        verify(usuarioRepository, times(1)).delete(u);
    }

    @Test
    @DisplayName("Debería lanzar una excepción al eliminar un usuario que no existe")
    void shouldThrowExceptionWhenDeletingNonExistentUsuario() {
        // Given
        when(usuarioRepository.findById(99)).thenReturn(Optional.empty());

        // When
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> usuarioService.eliminar(99));

        // Then
        assertEquals("Usuario no encontrado", exception.getMessage());
    }
}
