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

import com.digitalarcadev2.ms_usuarios.DTO.RolDTO;
import com.digitalarcadev2.ms_usuarios.model.Rol;
import com.digitalarcadev2.ms_usuarios.repository.RolRepository;

@ExtendWith(MockitoExtension.class)
class RolServiceTest {

    @Mock
    private RolRepository rolRepository;

    @InjectMocks
    private RolService rolService;

    private Rol crearRol() {
        Rol r = new Rol();
        r.setId_rol(1);
        r.setNombre("Administrador");
        r.setDescripcion("Acceso total al sistema");
        return r;
    }

    @Test
    @DisplayName("Debería listar todos los roles registrados")
    void shouldReturnAllRoles() {
        // Given
        when(rolRepository.findAll()).thenReturn(List.of(crearRol()));

        // When
        List<RolDTO> resultado = rolService.obtenerTodos();

        // Then
        assertEquals(1, resultado.size());
        assertEquals("Administrador", resultado.get(0).getNombre());
        verify(rolRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Debería encontrar un rol existente por su ID")
    void shouldFindRolById() {
        // Given
        Rol r = crearRol();
        when(rolRepository.findById(1)).thenReturn(Optional.of(r));

        // When
        RolDTO resultado = rolService.buscarPorId(1);

        // Then
        assertEquals(1, resultado.getId_rol());
        assertEquals("Acceso total al sistema", resultado.getDescripcion());
    }

    @Test
    @DisplayName("Debería lanzar una excepción al buscar un rol que no existe")
    void shouldThrowExceptionWhenRolNotFoundById() {
        // Given
        when(rolRepository.findById(99)).thenReturn(Optional.empty());

        // When
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> rolService.buscarPorId(99));

        // Then
        assertEquals("Rol no encontrado", exception.getMessage());
    }

    @Test
    @DisplayName("Debería obtener la entidad Rol directamente por su ID")
    void shouldFindRolEntityById() {
        // Given
        Rol r = crearRol();
        when(rolRepository.findById(1)).thenReturn(Optional.of(r));

        // When
        Rol resultado = rolService.buscarEntidadPorId(1);

        // Then
        assertEquals(r, resultado);
    }

    @Test
    @DisplayName("Debería guardar un nuevo rol")
    void shouldSaveNewRol() {
        // Given
        Rol nuevo = crearRol();
        when(rolRepository.save(nuevo)).thenReturn(nuevo);

        // When
        RolDTO resultado = rolService.guardar(nuevo);

        // Then
        assertEquals("Administrador", resultado.getNombre());
        verify(rolRepository, times(1)).save(nuevo);
    }

    @Test
    @DisplayName("Debería actualizar los datos de un rol existente")
    void shouldUpdateExistingRol() {
        // Given
        Rol r = crearRol();
        RolDTO cambios = new RolDTO();
        cambios.setNombre("Soporte");

        when(rolRepository.findById(1)).thenReturn(Optional.of(r));
        when(rolRepository.save(any(Rol.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // When
        RolDTO resultado = rolService.actualizar(1, cambios);

        // Then
        assertEquals("Soporte", resultado.getNombre());
        assertEquals("Acceso total al sistema", resultado.getDescripcion());
    }

    @Test
    @DisplayName("Debería lanzar una excepción al actualizar un rol que no existe")
    void shouldThrowExceptionWhenUpdatingNonExistentRol() {
        // Given
        when(rolRepository.findById(99)).thenReturn(Optional.empty());

        // When
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> rolService.actualizar(99, new RolDTO()));

        // Then
        assertEquals("Rol no encontrado", exception.getMessage());
        verify(rolRepository, never()).save(any(Rol.class));
    }

    @Test
    @DisplayName("Debería eliminar un rol existente")
    void shouldDeleteExistingRol() {
        // Given
        Rol r = crearRol();
        when(rolRepository.findById(1)).thenReturn(Optional.of(r));

        // When
        String resultado = rolService.eliminar(1);

        // Then
        assertEquals("Rol eliminado exitosamente", resultado);
        verify(rolRepository, times(1)).delete(r);
    }

    @Test
    @DisplayName("Debería lanzar una excepción al eliminar un rol que no existe")
    void shouldThrowExceptionWhenDeletingNonExistentRol() {
        // Given
        when(rolRepository.findById(99)).thenReturn(Optional.empty());

        // When
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> rolService.eliminar(99));

        // Then
        assertEquals("Rol no encontrado", exception.getMessage());
    }
}
