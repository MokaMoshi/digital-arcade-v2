package com.digitalarcadev2.ms_catalogo.service;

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

import com.digitalarcadev2.ms_catalogo.DTO.JuegoDTO;
import com.digitalarcadev2.ms_catalogo.model.Juego;
import com.digitalarcadev2.ms_catalogo.repository.JuegoRepository;

@ExtendWith(MockitoExtension.class)
class JuegoServiceTest {

    @Mock
    private JuegoRepository juegoRepository;

    @InjectMocks
    private JuegoService juegoService;

    private Juego crearJuego() {
        Juego j = new Juego();
        j.setId_juego(1);
        j.setNombre("Ruinas del Vacío");
        j.setDescripcion("Un RPG de exploración");
        j.setDesarrollador("Digital Arcade Studios");
        j.setFecha_lanzamiento("2025-10-01");
        return j;
    }

    @Test
    @DisplayName("Debería listar todos los juegos registrados")
    void shouldReturnAllJuegos() {
        // Given
        when(juegoRepository.findAll()).thenReturn(List.of(crearJuego()));

        // When
        List<JuegoDTO> resultado = juegoService.obtenerTodos();

        // Then
        assertEquals(1, resultado.size());
        assertEquals("Ruinas del Vacío", resultado.get(0).getNombre());
        verify(juegoRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Debería obtener la entidad Juego directamente por su ID")
    void shouldFindJuegoEntityById() {
        // Given
        Juego j = crearJuego();
        when(juegoRepository.findById(1)).thenReturn(Optional.of(j));

        // When
        Juego resultado = juegoService.buscarEntidadPorId(1);

        // Then
        assertEquals(j, resultado);
    }

    @Test
    @DisplayName("Debería encontrar un juego existente por su ID")
    void shouldFindJuegoById() {
        // Given
        Juego j = crearJuego();
        when(juegoRepository.findById(1)).thenReturn(Optional.of(j));

        // When
        JuegoDTO resultado = juegoService.buscarPorId(1);

        // Then
        assertEquals(1, resultado.getId_juego());
        assertEquals("Digital Arcade Studios", resultado.getDesarrollador());
    }

    @Test
    @DisplayName("Debería lanzar una excepción al buscar un juego que no existe")
    void shouldThrowExceptionWhenJuegoNotFoundById() {
        // Given
        when(juegoRepository.findById(99)).thenReturn(Optional.empty());

        // When
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> juegoService.buscarPorId(99));

        // Then
        assertEquals("Juego no encontrado", exception.getMessage());
    }

    @Test
    @DisplayName("Debería guardar un nuevo juego")
    void shouldSaveNewJuego() {
        // Given
        Juego nuevo = crearJuego();
        when(juegoRepository.save(nuevo)).thenReturn(nuevo);

        // When
        JuegoDTO resultado = juegoService.guardar(nuevo);

        // Then
        assertEquals("Ruinas del Vacío", resultado.getNombre());
        verify(juegoRepository, times(1)).save(nuevo);
    }

    @Test
    @DisplayName("Debería actualizar los datos de un juego existente")
    void shouldUpdateExistingJuego() {
        // Given
        Juego j = crearJuego();
        JuegoDTO cambios = new JuegoDTO();
        cambios.setDescripcion("Edición Definitiva");

        when(juegoRepository.findById(1)).thenReturn(Optional.of(j));
        when(juegoRepository.save(any(Juego.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // When
        JuegoDTO resultado = juegoService.actualizar(1, cambios);

        // Then
        assertEquals("Edición Definitiva", resultado.getDescripcion());
        assertEquals("Ruinas del Vacío", resultado.getNombre());
    }

    @Test
    @DisplayName("Debería lanzar una excepción al actualizar un juego que no existe")
    void shouldThrowExceptionWhenUpdatingNonExistentJuego() {
        // Given
        when(juegoRepository.findById(99)).thenReturn(Optional.empty());

        // When
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> juegoService.actualizar(99, new JuegoDTO()));

        // Then
        assertEquals("Juego no encontrado", exception.getMessage());
        verify(juegoRepository, never()).save(any(Juego.class));
    }

    @Test
    @DisplayName("Debería eliminar un juego existente")
    void shouldDeleteExistingJuego() {
        // Given
        Juego j = crearJuego();
        when(juegoRepository.findById(1)).thenReturn(Optional.of(j));

        // When
        String resultado = juegoService.eliminar(1);

        // Then
        assertEquals("Juego eliminado exitosamente", resultado);
        verify(juegoRepository, times(1)).delete(j);
    }

    @Test
    @DisplayName("Debería lanzar una excepción al eliminar un juego que no existe")
    void shouldThrowExceptionWhenDeletingNonExistentJuego() {
        // Given
        when(juegoRepository.findById(99)).thenReturn(Optional.empty());

        // When
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> juegoService.eliminar(99));

        // Then
        assertEquals("Juego no encontrado", exception.getMessage());
    }
}
