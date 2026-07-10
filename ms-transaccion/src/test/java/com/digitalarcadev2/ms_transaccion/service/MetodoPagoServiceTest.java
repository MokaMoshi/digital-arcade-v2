package com.digitalarcadev2.ms_transaccion.service;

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

import com.digitalarcadev2.ms_transaccion.DTO.MetodoPagoDTO;
import com.digitalarcadev2.ms_transaccion.model.MetodoPago;
import com.digitalarcadev2.ms_transaccion.repository.MetodoPagoRepository;

@ExtendWith(MockitoExtension.class)
class MetodoPagoServiceTest {

    @Mock
    private MetodoPagoRepository metodoPagoRepository;

    @InjectMocks
    private MetodoPagoService metodoPagoService;

    private MetodoPago metodoPago;

    private MetodoPago crearMetodoPago() {
        MetodoPago m = new MetodoPago();
        m.setId_metodo_pago(1);
        m.setNombre("Tarjeta de crédito");
        m.setDescripcion("Pago con tarjeta de crédito");
        return m;
    }

    @Test
    @DisplayName("Debería listar todos los métodos de pago registrados")
    void shouldReturnAllMetodosPago() {
        // Given
        metodoPago = crearMetodoPago();
        when(metodoPagoRepository.findAll()).thenReturn(List.of(metodoPago));

        // When
        List<MetodoPagoDTO> resultado = metodoPagoService.obtenerTodos();

        // Then
        assertEquals(1, resultado.size());
        assertEquals("Tarjeta de crédito", resultado.get(0).getNombre());
        verify(metodoPagoRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Debería encontrar un método de pago existente por su ID")
    void shouldFindMetodoPagoById() {
        // Given
        metodoPago = crearMetodoPago();
        when(metodoPagoRepository.findById(1)).thenReturn(Optional.of(metodoPago));

        // When
        MetodoPagoDTO resultado = metodoPagoService.buscarPorId(1);

        // Then
        assertEquals(1, resultado.getId_metodo_pago());
        assertEquals("Pago con tarjeta de crédito", resultado.getDescripcion());
    }

    @Test
    @DisplayName("Debería lanzar una excepción al buscar un método de pago que no existe")
    void shouldThrowExceptionWhenMetodoPagoNotFoundById() {
        // Given
        when(metodoPagoRepository.findById(99)).thenReturn(Optional.empty());

        // When
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> metodoPagoService.buscarPorId(99));

        // Then
        assertEquals("Metodo de pago no encontrado", exception.getMessage());
    }

    @Test
    @DisplayName("Debería guardar un nuevo método de pago")
    void shouldSaveNewMetodoPago() {
        // Given
        MetodoPago nuevo = crearMetodoPago();
        when(metodoPagoRepository.save(nuevo)).thenReturn(nuevo);

        // When
        MetodoPagoDTO resultado = metodoPagoService.guardar(nuevo);

        // Then
        assertEquals("Tarjeta de crédito", resultado.getNombre());
        verify(metodoPagoRepository, times(1)).save(nuevo);
    }

    @Test
    @DisplayName("Debería actualizar los datos de un método de pago existente")
    void shouldUpdateExistingMetodoPago() {
        // Given
        metodoPago = crearMetodoPago();
        MetodoPagoDTO cambios = new MetodoPagoDTO();
        cambios.setNombre("Transferencia bancaria");

        when(metodoPagoRepository.findById(1)).thenReturn(Optional.of(metodoPago));
        when(metodoPagoRepository.save(any(MetodoPago.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // When
        MetodoPagoDTO resultado = metodoPagoService.actualizar(1, cambios);

        // Then
        assertEquals("Transferencia bancaria", resultado.getNombre());
        assertEquals("Pago con tarjeta de crédito", resultado.getDescripcion());
    }

    @Test
    @DisplayName("Debería lanzar una excepción al actualizar un método de pago que no existe")
    void shouldThrowExceptionWhenUpdatingNonExistentMetodoPago() {
        // Given
        when(metodoPagoRepository.findById(99)).thenReturn(Optional.empty());

        // When
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> metodoPagoService.actualizar(99, new MetodoPagoDTO()));

        // Then
        assertEquals("Metodo de pago no encontrado", exception.getMessage());
        verify(metodoPagoRepository, never()).save(any(MetodoPago.class));
    }

    @Test
    @DisplayName("Debería eliminar un método de pago existente")
    void shouldDeleteExistingMetodoPago() {
        // Given
        metodoPago = crearMetodoPago();
        when(metodoPagoRepository.findById(1)).thenReturn(Optional.of(metodoPago));

        // When
        String resultado = metodoPagoService.eliminar(1);

        // Then
        assertEquals("Metodo de pago eliminado exitosamente", resultado);
        verify(metodoPagoRepository, times(1)).delete(metodoPago);
    }

    @Test
    @DisplayName("Debería lanzar una excepción al eliminar un método de pago que no existe")
    void shouldThrowExceptionWhenDeletingNonExistentMetodoPago() {
        // Given
        when(metodoPagoRepository.findById(99)).thenReturn(Optional.empty());

        // When
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> metodoPagoService.eliminar(99));

        // Then
        assertEquals("Metodo de pago no encontrado", exception.getMessage());
    }
}