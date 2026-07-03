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

import com.digitalarcadev2.ms_transaccion.DTO.ItemsExternoDTO;
import com.digitalarcadev2.ms_transaccion.DTO.TransaccionDTO;
import com.digitalarcadev2.ms_transaccion.DTO.UsuarioExternoDTO;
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

    private final Faker faker = new Faker();

    @Test
    void testObtenerTodos_Exitoso() {

        Transaccion transaccion1 = new Transaccion();
        transaccion1.setId_transaccion(1);
        transaccion1.setFecha("12/01/2026");
        transaccion1.setHora("14:35:20");
        transaccion1.setMonto_total(15000);
        transaccion1.setEstado("Completada");
        transaccion1.setId_usuario(1);
        transaccion1.setId_item(1);

        MetodoPago metodo1 = new MetodoPago();
        metodo1.setId_metodo_pago(1);
        metodo1.setNombre("Débito");
        metodo1.setDescripcion(faker.lorem().sentence());
        transaccion1.setMetodoPago(metodo1);

        Transaccion transaccion2 = new Transaccion();
        transaccion2.setId_transaccion(2);
        transaccion2.setFecha("28/02/2026");
        transaccion2.setHora("18:10:45");
        transaccion2.setMonto_total(85000);
        transaccion2.setEstado("Completada");
        transaccion2.setId_usuario(2);
        transaccion2.setId_item(2);

        MetodoPago metodo2 = new MetodoPago();
        metodo2.setId_metodo_pago(2);
        metodo2.setNombre("Crédito");
        metodo2.setDescripcion(faker.lorem().sentence());
        transaccion2.setMetodoPago(metodo2);

        UsuarioExternoDTO usuario1 = new UsuarioExternoDTO();
        UsuarioExternoDTO usuario2 = new UsuarioExternoDTO();

        ItemsExternoDTO items1 = new ItemsExternoDTO();
        items1.setId_items(1);

        ItemsExternoDTO items2 = new ItemsExternoDTO();
        items2.setId_items(2);

        when(transaccionRepository.findAll()).thenReturn(List.of(transaccion1, transaccion2));
        when(usuarioExternoService.buscarPorId(1)).thenReturn(usuario1);
        when(usuarioExternoService.buscarPorId(2)).thenReturn(usuario2);
        when(itemsExternoService.buscarPorId(1)).thenReturn(items1);
        when(itemsExternoService.buscarPorId(2)).thenReturn(items2);

        List<TransaccionDTO> resultado = transaccionService.obtenerTodos();

        assertNotNull(resultado, "El resultado no debe ser nulo");
        assertEquals(2, resultado.size(), "El tamaño de la lista no coincide");
        assertEquals(1, resultado.get(0).getId_transaccion(), "El ID de la primera transacción no coincide");
        assertEquals(15000, resultado.get(0).getMonto_total(), "El monto de la primera transacción no coincide");

        verify(transaccionRepository, times(1)).findAll();
        verify(usuarioExternoService, times(1)).buscarPorId(1);
        verify(usuarioExternoService, times(1)).buscarPorId(2);
        verify(itemsExternoService, times(1)).buscarPorId(1);
        verify(itemsExternoService, times(1)).buscarPorId(2);
    }

    @Test
    void testObtenerTodos_Vacio() {

        when(transaccionRepository.findAll()).thenReturn(List.of());

        List<TransaccionDTO> resultado = transaccionService.obtenerTodos();

        assertNotNull(resultado, "El resultado no debe ser nulo");
        assertEquals(0, resultado.size(), "La lista debería estar vacía");

        verify(transaccionRepository, times(1)).findAll();
    }

    @Test
    void testBuscarPorId_Exitoso() {

        Integer idSimulado = 7;

        Transaccion transaccion = new Transaccion();
        transaccion.setId_transaccion(idSimulado);
        transaccion.setFecha("10/06/2026");
        transaccion.setHora("16:20:30");
        transaccion.setMonto_total(45000);
        transaccion.setEstado("Completada");
        transaccion.setId_usuario(1);
        transaccion.setId_item(6);

        MetodoPago metodo = new MetodoPago();
        metodo.setId_metodo_pago(1);
        metodo.setNombre("Débito");
        metodo.setDescripcion(faker.lorem().sentence());
        transaccion.setMetodoPago(metodo);

        UsuarioExternoDTO usuario = new UsuarioExternoDTO();

        ItemsExternoDTO items = new ItemsExternoDTO();
        items.setId_items(6);

        when(transaccionRepository.findById(idSimulado)).thenReturn(Optional.of(transaccion));
        when(usuarioExternoService.buscarPorId(1)).thenReturn(usuario);
        when(itemsExternoService.buscarPorId(6)).thenReturn(items);

        TransaccionDTO resultado = transaccionService.buscarPorId(idSimulado);

        assertNotNull(resultado, "El DTO resultante no debe ser nulo");
        assertEquals(idSimulado, resultado.getId_transaccion(), "El ID no coincide");
        assertEquals("10/06/2026", resultado.getFecha(), "La fecha no coincide");
        assertEquals(45000, resultado.getMonto_total(), "El monto no coincide");
        assertEquals(1, resultado.getId_metodo_pago_fk(), "El método de pago no coincide");

        verify(transaccionRepository, times(1)).findById(idSimulado);
        verify(usuarioExternoService, times(1)).buscarPorId(1);
        verify(itemsExternoService, times(1)).buscarPorId(6);
    }

    @Test
    void testBuscarPorId_NoEncontrado() {

        Integer idSimulado = 999;

        when(transaccionRepository.findById(idSimulado)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> transaccionService.buscarPorId(idSimulado));

        assertEquals("Transacción no encontrada", exception.getMessage(), "El mensaje de la excepción no coincide");

        verify(transaccionRepository, times(1)).findById(idSimulado);
    }

    @Test
    void testGuardar_Exitoso() {

        Transaccion transaccion = new Transaccion();
        transaccion.setId_transaccion(1);
        transaccion.setFecha("12/01/2026");
        transaccion.setHora("14:00:00");
        transaccion.setMonto_total(15000);
        transaccion.setEstado("Completada");
        transaccion.setId_usuario(1);
        transaccion.setId_item(1);

        MetodoPago metodo = new MetodoPago();
        metodo.setId_metodo_pago(1);
        metodo.setNombre("Débito");
        metodo.setDescripcion(faker.lorem().sentence());
        transaccion.setMetodoPago(metodo);

        UsuarioExternoDTO usuario = new UsuarioExternoDTO();

        ItemsExternoDTO items = new ItemsExternoDTO();
        items.setId_items(1);

        when(transaccionRepository.save(transaccion)).thenReturn(transaccion);
        when(usuarioExternoService.buscarPorId(1)).thenReturn(usuario);
        when(itemsExternoService.buscarPorId(1)).thenReturn(items);

        TransaccionDTO resultado = transaccionService.guardar(transaccion);

        assertNotNull(resultado, "El DTO guardado no debe ser nulo");
        assertEquals(transaccion.getId_transaccion(), resultado.getId_transaccion(), "El ID no coincide");
        assertEquals(transaccion.getFecha(), resultado.getFecha(), "La fecha no coincide");
        assertEquals(transaccion.getMonto_total(), resultado.getMonto_total(), "El monto no coincide");

        verify(transaccionRepository, times(1)).save(transaccion);
        verify(usuarioExternoService, times(1)).buscarPorId(1);
        verify(itemsExternoService, times(1)).buscarPorId(1);
    }

    @Test
    void testActualizar_Exitoso() {

        Integer idSimulado = 7;

        Transaccion transaccion = new Transaccion();
        transaccion.setId_transaccion(idSimulado);
        transaccion.setFecha("12/01/2026");
        transaccion.setHora("14:35:20");
        transaccion.setMonto_total(15000);
        transaccion.setEstado("Pendiente");
        transaccion.setId_usuario(1);
        transaccion.setId_item(1);

        MetodoPago metodoOriginal = new MetodoPago();
        metodoOriginal.setId_metodo_pago(1);
        transaccion.setMetodoPago(metodoOriginal);

        MetodoPago metodoActualizado = new MetodoPago();
        metodoActualizado.setId_metodo_pago(2);
        metodoActualizado.setNombre("Crédito");

        TransaccionDTO dto = new TransaccionDTO();
        dto.setFecha("10/06/2026");
        dto.setHora("16:20:30");
        dto.setMonto_total(45000);
        dto.setEstado("Completada");
        dto.setId_usuario(2);
        dto.setId_item(6);
        dto.setId_metodo_pago_fk(2);

        UsuarioExternoDTO usuario = new UsuarioExternoDTO();

        ItemsExternoDTO items = new ItemsExternoDTO();
        items.setId_items(6);

        when(transaccionRepository.findById(idSimulado)).thenReturn(Optional.of(transaccion));
        when(metodoPagoService.buscarEntidadPorId(2)).thenReturn(metodoActualizado);
        when(transaccionRepository.save(transaccion)).thenReturn(transaccion);
        when(usuarioExternoService.buscarPorId(2)).thenReturn(usuario);
        when(itemsExternoService.buscarPorId(6)).thenReturn(items);

        TransaccionDTO resultado = transaccionService.actualizar(idSimulado, dto);

        assertNotNull(resultado, "El DTO actualizado no debe ser nulo");
        assertEquals(idSimulado, resultado.getId_transaccion(), "El ID no coincide");
        assertEquals("10/06/2026", resultado.getFecha(), "La fecha actualizada no coincide");
        assertEquals("Completada", resultado.getEstado(), "El estado actualizado no coincide");
        assertEquals(45000, resultado.getMonto_total(), "El monto actualizado no coincide");
        assertEquals(2, resultado.getId_metodo_pago_fk(), "El método de pago actualizado no coincide");

        verify(transaccionRepository, times(1)).findById(idSimulado);
        verify(metodoPagoService, times(1)).buscarEntidadPorId(2);
        verify(transaccionRepository, times(1)).save(transaccion);
        verify(usuarioExternoService, times(1)).buscarPorId(2);
        verify(itemsExternoService, times(1)).buscarPorId(6);
    }

    @Test
    void testActualizar_NoEncontrado() {

        Integer idSimulado = 999;

        TransaccionDTO dto = new TransaccionDTO();
        dto.setFecha("10/06/2026");

        when(transaccionRepository.findById(idSimulado)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> transaccionService.actualizar(idSimulado, dto));

        assertEquals("Transacción no encontrada", exception.getMessage(), "El mensaje de la excepción no coincide");

        verify(transaccionRepository, times(1)).findById(idSimulado);
    }

    @Test
    void testEliminar_Exitoso() {

        Integer idSimulado = 7;

        Transaccion transaccion = new Transaccion();
        transaccion.setId_transaccion(idSimulado);
        transaccion.setFecha("12/01/2026");
        transaccion.setHora("14:35:20");
        transaccion.setMonto_total(15000);
        transaccion.setEstado("Completada");

        when(transaccionRepository.findById(idSimulado)).thenReturn(Optional.of(transaccion));

        String resultado = transaccionService.eliminar(idSimulado);

        assertEquals("Transacción eliminada exitosamente", resultado, "El mensaje de eliminación no coincide");

        verify(transaccionRepository, times(1)).findById(idSimulado);
        verify(transaccionRepository, times(1)).delete(transaccion);
    }

    @Test
    void testEliminar_NoEncontrado() {

        Integer idSimulado = 999;

        when(transaccionRepository.findById(idSimulado)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> transaccionService.eliminar(idSimulado));

        assertEquals("Transacción no encontrada", exception.getMessage(), "El mensaje de la excepción no coincide");

        verify(transaccionRepository, times(1)).findById(idSimulado);
    }

}
