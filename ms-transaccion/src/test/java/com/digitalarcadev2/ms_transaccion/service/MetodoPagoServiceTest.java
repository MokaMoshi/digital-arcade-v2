package com.digitalarcadev2.ms_transaccion.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import net.datafaker.Faker;

import com.digitalarcadev2.ms_transaccion.DTO.MetodoPagoDTO;
import com.digitalarcadev2.ms_transaccion.model.MetodoPago;
import com.digitalarcadev2.ms_transaccion.repository.MetodoPagoRepository;

@ExtendWith(MockitoExtension.class)
class MetodoPagoServiceTest {

    @Mock
    private MetodoPagoRepository metodoPagoRepository;

    @InjectMocks
    private MetodoPagoService metodoPagoService;

    private final Faker faker = new Faker();

    @Test
    void testObtenerTodos_Exitoso() {

        MetodoPago metodo1 = new MetodoPago();
        metodo1.setId_metodo_pago(1);
        metodo1.setNombre("Débito");
        metodo1.setDescripcion(faker.lorem().sentence());

        MetodoPago metodo2 = new MetodoPago();
        metodo2.setId_metodo_pago(2);
        metodo2.setNombre("Crédito");
        metodo2.setDescripcion(faker.lorem().sentence());

        when(metodoPagoRepository.findAll()).thenReturn(List.of(metodo1, metodo2));

        List<MetodoPagoDTO> resultado = metodoPagoService.obtenerTodos();

        assertNotNull(resultado, "El resultado no debe ser nulo");
        assertEquals(2, resultado.size(), "El tamaño de la lista no coincide");
        assertEquals("Débito", resultado.get(0).getNombre(), "El nombre del primer método no coincide");

        verify(metodoPagoRepository, times(1)).findAll();
    }

    @Test
    void testObtenerTodos_Vacio() {

        when(metodoPagoRepository.findAll()).thenReturn(List.of());

        List<MetodoPagoDTO> resultado = metodoPagoService.obtenerTodos();

        assertNotNull(resultado, "El resultado no debe ser nulo");
        assertEquals(0, resultado.size(), "La lista debería estar vacía");

        verify(metodoPagoRepository, times(1)).findAll();
    }

    @Test
    void testBuscarPorId_Exitoso() {

        Integer idSimulado = 7;

        MetodoPago metodo = new MetodoPago();
        metodo.setId_metodo_pago(idSimulado);
        metodo.setNombre("Transferencia");
        metodo.setDescripcion(faker.lorem().sentence());

        when(metodoPagoRepository.findById(idSimulado)).thenReturn(Optional.of(metodo));

        MetodoPagoDTO resultado = metodoPagoService.buscarPorId(idSimulado);

        assertNotNull(resultado, "El DTO resultante no debe ser nulo");
        assertEquals(idSimulado, resultado.getId_metodo_pago(), "El ID no coincide");
        assertEquals("Transferencia", resultado.getNombre(), "El nombre no coincide");

        verify(metodoPagoRepository, times(1)).findById(idSimulado);
    }

    @Test
    void testBuscarPorId_NoEncontrado() {

        Integer idSimulado = 999;

        when(metodoPagoRepository.findById(idSimulado)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> metodoPagoService.buscarPorId(idSimulado));

        assertEquals("Metodo de pago no encontrado", exception.getMessage(), "El mensaje de la excepción no coincide");

        verify(metodoPagoRepository, times(1)).findById(idSimulado);
    }

    @Test
    void testGuardar_Exitoso() {

        MetodoPago metodo = new MetodoPago();
        metodo.setId_metodo_pago(1);
        metodo.setNombre("Débito");
        metodo.setDescripcion(faker.lorem().sentence());

        when(metodoPagoRepository.save(metodo)).thenReturn(metodo);

        MetodoPagoDTO resultado = metodoPagoService.guardar(metodo);

        assertNotNull(resultado, "El DTO guardado no debe ser nulo");
        assertEquals(metodo.getId_metodo_pago(), resultado.getId_metodo_pago(), "El ID no coincide");
        assertEquals(metodo.getNombre(), resultado.getNombre(), "El nombre no coincide");
        assertEquals(metodo.getDescripcion(), resultado.getDescripcion(), "La descripción no coincide");

        verify(metodoPagoRepository, times(1)).save(metodo);
    }

    @Test
    void testActualizar_Exitoso() {

        Integer idSimulado = 7;

        MetodoPago metodo = new MetodoPago();
        metodo.setId_metodo_pago(idSimulado);
        metodo.setNombre("Débito");
        metodo.setDescripcion("Pago original");

        MetodoPagoDTO dto = new MetodoPagoDTO();
        dto.setNombre("Crédito");
        dto.setDescripcion("Pago actualizado");

        when(metodoPagoRepository.findById(idSimulado)).thenReturn(Optional.of(metodo));
        when(metodoPagoRepository.save(metodo)).thenReturn(metodo);

        MetodoPagoDTO resultado = metodoPagoService.actualizar(idSimulado, dto);

        assertNotNull(resultado, "El DTO actualizado no debe ser nulo");
        assertEquals(idSimulado, resultado.getId_metodo_pago(), "El ID no coincide");
        assertEquals("Crédito", resultado.getNombre(), "El nombre actualizado no coincide");
        assertEquals("Pago actualizado", resultado.getDescripcion(), "La descripción actualizada no coincide");

        verify(metodoPagoRepository, times(1)).findById(idSimulado);
        verify(metodoPagoRepository, times(1)).save(metodo);
    }

    @Test
    void testActualizar_NoEncontrado() {

        Integer idSimulado = 999;

        MetodoPagoDTO dto = new MetodoPagoDTO();
        dto.setNombre("Crédito");
        dto.setDescripcion("Pago actualizado");

        when(metodoPagoRepository.findById(idSimulado)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> metodoPagoService.actualizar(idSimulado, dto));

        assertEquals("Metodo de pago no encontrado", exception.getMessage(), "El mensaje de la excepción no coincide");

        verify(metodoPagoRepository, times(1)).findById(idSimulado);
    }

    @Test
    void testEliminar_Exitoso() {

        Integer idSimulado = 7;

        MetodoPago metodo = new MetodoPago();
        metodo.setId_metodo_pago(idSimulado);
        metodo.setNombre("Transferencia");
        metodo.setDescripcion("Pago por transferencia");

        when(metodoPagoRepository.findById(idSimulado)).thenReturn(Optional.of(metodo));

        String resultado = metodoPagoService.eliminar(idSimulado);

        assertEquals("Metodo de pago eliminado exitosamente", resultado, "El mensaje de eliminación no coincide");

        verify(metodoPagoRepository, times(1)).findById(idSimulado);
        verify(metodoPagoRepository, times(1)).delete(metodo);
    }

    @Test
    void testEliminar_NoEncontrado() {

        Integer idSimulado = 999;

        when(metodoPagoRepository.findById(idSimulado)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> metodoPagoService.eliminar(idSimulado));

        assertEquals("Metodo de pago no encontrado", exception.getMessage(), "El mensaje de la excepción no coincide");

        verify(metodoPagoRepository, times(1)).findById(idSimulado);
    }

}