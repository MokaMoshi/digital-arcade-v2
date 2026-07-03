package com.digitalarcadev2.ms_catalogo.service;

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

import com.digitalarcadev2.ms_catalogo.DTO.JuegoDTO;
import com.digitalarcadev2.ms_catalogo.model.Juego;
import com.digitalarcadev2.ms_catalogo.repository.JuegoRepository;

@ExtendWith(MockitoExtension.class)
class JuegoServiceTest {

    @Mock
    private JuegoRepository juegoRepository;

    @InjectMocks
    private JuegoService juegoService;

    private final Faker faker = new Faker();

    @Test
    void testObtenerTodos_Exitoso() {
        Juego juego1 = new Juego();
        juego1.setId_juego(1);
        juego1.setNombre("Counter-Strike 2");
        juego1.setDescripcion(faker.lorem().sentence());
        juego1.setDesarrollador("Valve");
        juego1.setFecha_lanzamiento("27/09/2023");

        Juego juego2 = new Juego();
        juego2.setId_juego(2);
        juego2.setNombre("Dota 2");
        juego2.setDescripcion(faker.lorem().sentence());
        juego2.setDesarrollador("Valve");
        juego2.setFecha_lanzamiento("09/07/2013");

        when(juegoRepository.findAll()).thenReturn(List.of(juego1, juego2));

        List<JuegoDTO> resultado = juegoService.obtenerTodos();

        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        assertEquals("Counter-Strike 2", resultado.get(0).getNombre());

        verify(juegoRepository, times(1)).findAll();
    }

    @Test
    void testObtenerTodos_Vacio() {
        when(juegoRepository.findAll()).thenReturn(List.of());

        List<JuegoDTO> resultado = juegoService.obtenerTodos();

        assertNotNull(resultado);
        assertEquals(0, resultado.size());

        verify(juegoRepository, times(1)).findAll();
    }

    @Test
    void testBuscarPorId_Exitoso() {
        Integer idSimulado = 7;

        Juego juego = new Juego();
        juego.setId_juego(idSimulado);
        juego.setNombre("Apex Legends");
        juego.setDescripcion(faker.lorem().sentence());
        juego.setDesarrollador("Respawn Entertainment");
        juego.setFecha_lanzamiento("04/02/2019");

        when(juegoRepository.findById(idSimulado)).thenReturn(Optional.of(juego));

        JuegoDTO resultado = juegoService.buscarPorId(idSimulado);

        assertNotNull(resultado);
        assertEquals(idSimulado, resultado.getId_juego());
        assertEquals("Apex Legends", resultado.getNombre());
        assertEquals("Respawn Entertainment", resultado.getDesarrollador());

        verify(juegoRepository, times(1)).findById(idSimulado);
    }

    @Test
    void testBuscarPorId_NoEncontrado() {
        Integer idSimulado = 999;

        when(juegoRepository.findById(idSimulado)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> juegoService.buscarPorId(idSimulado));

        assertEquals("Juego no encontrado", exception.getMessage());

        verify(juegoRepository, times(1)).findById(idSimulado);
    }

    @Test
    void testBuscarEntidadPorId_Exitoso() {
        Integer idSimulado = 7;

        Juego juego = new Juego();
        juego.setId_juego(idSimulado);
        juego.setNombre("Apex Legends");

        when(juegoRepository.findById(idSimulado)).thenReturn(Optional.of(juego));

        Juego resultado = juegoService.buscarEntidadPorId(idSimulado);

        assertNotNull(resultado);
        assertEquals(idSimulado, resultado.getId_juego());

        verify(juegoRepository, times(1)).findById(idSimulado);
    }

    @Test
    void testGuardar_Exitoso() {
        Juego juego = new Juego();
        juego.setId_juego(1);
        juego.setNombre("Rust");
        juego.setDescripcion(faker.lorem().sentence());
        juego.setDesarrollador("Facepunch Studios");
        juego.setFecha_lanzamiento("08/02/2018");

        when(juegoRepository.save(juego)).thenReturn(juego);

        JuegoDTO resultado = juegoService.guardar(juego);

        assertNotNull(resultado);
        assertEquals("Rust", resultado.getNombre());
        assertEquals("Facepunch Studios", resultado.getDesarrollador());

        verify(juegoRepository, times(1)).save(juego);
    }

    @Test
    void testActualizar_Exitoso() {
        Integer idSimulado = 7;

        Juego juego = new Juego();
        juego.setId_juego(idSimulado);
        juego.setNombre("Juego Original");
        juego.setDescripcion("Descripción original");
        juego.setDesarrollador("Desarrollador original");
        juego.setFecha_lanzamiento("01/01/2000");

        JuegoDTO dto = new JuegoDTO();
        dto.setNombre("Apex Legends");
        dto.setDescripcion("Battle Royale con personajes únicos");
        dto.setDesarrollador("Respawn Entertainment");
        dto.setFecha_lanzamiento("04/02/2019");

        when(juegoRepository.findById(idSimulado)).thenReturn(Optional.of(juego));
        when(juegoRepository.save(juego)).thenReturn(juego);

        JuegoDTO resultado = juegoService.actualizar(idSimulado, dto);

        assertNotNull(resultado);
        assertEquals(idSimulado, resultado.getId_juego());
        assertEquals("Apex Legends", resultado.getNombre());
        assertEquals("Respawn Entertainment", resultado.getDesarrollador());

        verify(juegoRepository, times(1)).findById(idSimulado);
        verify(juegoRepository, times(1)).save(juego);
    }

    @Test
    void testActualizar_NoEncontrado() {
        Integer idSimulado = 999;

        JuegoDTO dto = new JuegoDTO();
        dto.setNombre("Apex Legends");

        when(juegoRepository.findById(idSimulado)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> juegoService.actualizar(idSimulado, dto));

        assertEquals("Juego no encontrado", exception.getMessage());

        verify(juegoRepository, times(1)).findById(idSimulado);
    }

    @Test
    void testEliminar_Exitoso() {
        Integer idSimulado = 7;

        Juego juego = new Juego();
        juego.setId_juego(idSimulado);
        juego.setNombre("Apex Legends");

        when(juegoRepository.findById(idSimulado)).thenReturn(Optional.of(juego));

        String resultado = juegoService.eliminar(idSimulado);

        assertEquals("Juego eliminado exitosamente", resultado);

        verify(juegoRepository, times(1)).findById(idSimulado);
        verify(juegoRepository, times(1)).delete(juego);
    }

    @Test
    void testEliminar_NoEncontrado() {
        Integer idSimulado = 999;

        when(juegoRepository.findById(idSimulado)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> juegoService.eliminar(idSimulado));

        assertEquals("Juego no encontrado", exception.getMessage());

        verify(juegoRepository, times(1)).findById(idSimulado);
    }

}
