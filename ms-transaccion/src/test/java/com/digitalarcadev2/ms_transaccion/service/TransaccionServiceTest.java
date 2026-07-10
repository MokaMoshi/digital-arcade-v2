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

import com.digitalarcadev2.ms_transaccion.DTO.TransaccionDTO;
import com.digitalarcadev2.ms_transaccion.model.MetodoPago;
import com.digitalarcadev2.ms_transaccion.model.Transaccion;
import com.digitalarcadev2.ms_transaccion.repository.TransaccionRepository;

@ExtendWith(MockitoExtension.class)
class TransaccionServiceTest {

    @Mock
    private TransaccionRepository transaccionRepository;

    @Mock
    private MetodoPagoService metodoPagoService;

    @Mock
    private UsuarioExternoService usuarioExternoService;

    @Mock
    private ItemsExternoService itemsExternoService;

    @InjectMocks
    private TransaccionService transaccionService;

    private Transaccion crearTransaccion() {
        Transaccion t = new Transaccion();
        t.setId_transaccion(1);
        t.setFecha("2026-07-02");
        t.setHora("10:00:00");
        t.setMonto_total(15000);
        t.setEstado("APROBADA");
        t.setId_usuario(1);
        t.setId_item(1);
        return t;
    }

    @Test
    @DisplayName("Debería listar todas las transacciones registradas")
    void shouldReturnAllTransacciones() {
        // Given
        when(transaccionRepository.findAll()).thenReturn(List.of(crearTransaccion()));

        // When
        List<TransaccionDTO> resultado = transaccionService.obtenerTodos();

        // Then
        assertEquals(1, resultado.size());
        assertEquals("APROBADA", resultado.get(0).getEstado());
        verify(transaccionRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Debería encontrar una transacción existente por su ID")
    void shouldFindTransaccionById() {
        // Given
        Transaccion t = crearTransaccion();
        when(transaccionRepository.findById(1)).thenReturn(Optional.of(t));

        // When
        TransaccionDTO resultado = transaccionService.buscarPorId(1);

        // Then
        assertEquals(1, resultado.getId_transaccion());
        assertEquals(15000, resultado.getMonto_total());
    }

    @Test
    @DisplayName("Debería lanzar una excepción al buscar una transacción que no existe")
    void shouldThrowExceptionWhenTransaccionNotFoundById() {
        // Given
        when(transaccionRepository.findById(99)).thenReturn(Optional.empty());

        // When
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> transaccionService.buscarPorId(99));

        // Then
        assertEquals("Transacción no encontrada", exception.getMessage());
    }

    @Test
    @DisplayName("Debería guardar una nueva transacción")
    void shouldSaveNewTransaccion() {
        // Given
        Transaccion nueva = crearTransaccion();
        when(transaccionRepository.save(nueva)).thenReturn(nueva);

        // When
        TransaccionDTO resultado = transaccionService.guardar(nueva);

        // Then
        assertEquals("APROBADA", resultado.getEstado());
        verify(transaccionRepository, times(1)).save(nueva);
    }

    @Test
    @DisplayName("Debería actualizar los datos de una transacción existente, incluyendo el método de pago")
    void shouldUpdateExistingTransaccionWithMetodoPago() {
        // Given
        Transaccion t = crearTransaccion();
        MetodoPago metodoPago = new MetodoPago();
        metodoPago.setId_metodo_pago(2);
        metodoPago.setNombre("Transferencia");
        metodoPago.setDescripcion("Transferencia bancaria");

        TransaccionDTO cambios = new TransaccionDTO();
        cambios.setEstado("RECHAZADA");
        cambios.setId_metodo_pago_fk(2);

        when(transaccionRepository.findById(1)).thenReturn(Optional.of(t));
        when(metodoPagoService.buscarEntidadPorId(2)).thenReturn(metodoPago);
        when(transaccionRepository.save(any(Transaccion.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // When
        TransaccionDTO resultado = transaccionService.actualizar(1, cambios);

        // Then
        assertEquals("RECHAZADA", resultado.getEstado());
        assertEquals(2, resultado.getId_metodo_pago_fk());
        verify(metodoPagoService, times(1)).buscarEntidadPorId(2);
    }

    @Test
    @DisplayName("Debería lanzar una excepción al actualizar una transacción que no existe")
    void shouldThrowExceptionWhenUpdatingNonExistentTransaccion() {
        // Given
        when(transaccionRepository.findById(99)).thenReturn(Optional.empty());

        // When
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> transaccionService.actualizar(99, new TransaccionDTO()));

        // Then
        assertEquals("Transacción no encontrada", exception.getMessage());
        verify(transaccionRepository, never()).save(any(Transaccion.class));
    }

    @Test
    @DisplayName("Debería eliminar una transacción existente")
    void shouldDeleteExistingTransaccion() {
        // Given
        Transaccion t = crearTransaccion();
        when(transaccionRepository.findById(1)).thenReturn(Optional.of(t));

        // When
        String resultado = transaccionService.eliminar(1);

        // Then
        assertEquals("Transacción eliminada exitosamente", resultado);
        verify(transaccionRepository, times(1)).delete(t);
    }

    @Test
    @DisplayName("Debería lanzar una excepción al eliminar una transacción que no existe")
    void shouldThrowExceptionWhenDeletingNonExistentTransaccion() {
        // Given
        when(transaccionRepository.findById(99)).thenReturn(Optional.empty());

        // When
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> transaccionService.eliminar(99));

        // Then
        assertEquals("Transacción no encontrada", exception.getMessage());
    }
}
