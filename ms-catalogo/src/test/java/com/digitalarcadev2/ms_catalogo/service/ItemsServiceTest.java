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

import com.digitalarcadev2.ms_catalogo.DTO.ItemsDTO;
import com.digitalarcadev2.ms_catalogo.model.Item;
import com.digitalarcadev2.ms_catalogo.model.Items;
import com.digitalarcadev2.ms_catalogo.model.Juego;
import com.digitalarcadev2.ms_catalogo.repository.ItemsRepository;

@ExtendWith(MockitoExtension.class)
class ItemsServiceTest {

    @Mock
    private ItemsRepository itemsRepository;

    @Mock
    private JuegoService juegoService;

    @Mock
    private ItemService itemService;

    @InjectMocks
    private ItemsService itemsService;

    @Test
    void testObtenerTodos_Exitoso() {

        Items relacion1 = new Items();
        relacion1.setId_items(1);

        Juego juego1 = new Juego();
        juego1.setId_juego(1);

        Item item1 = new Item();
        item1.setId_item(1);

        relacion1.setJuego(juego1);
        relacion1.setItem(item1);

        Items relacion2 = new Items();
        relacion2.setId_items(2);

        Juego juego2 = new Juego();
        juego2.setId_juego(2);

        Item item2 = new Item();
        item2.setId_item(2);

        relacion2.setJuego(juego2);
        relacion2.setItem(item2);

        when(itemsRepository.findAll()).thenReturn(List.of(relacion1, relacion2));

        List<ItemsDTO> resultado = itemsService.obtenerTodos();

        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        assertEquals(1, resultado.get(0).getId_juego_fk());
        assertEquals(1, resultado.get(0).getId_item_fk());

        verify(itemsRepository, times(1)).findAll();

    }

    @Test
    void testObtenerTodos_Vacio() {

        when(itemsRepository.findAll()).thenReturn(List.of());

        List<ItemsDTO> resultado = itemsService.obtenerTodos();

        assertNotNull(resultado);
        assertEquals(0, resultado.size());

        verify(itemsRepository, times(1)).findAll();

    }

    @Test
    void testBuscarPorId_Exitoso() {

        Integer idSimulado = 7;

        Items relacion = new Items();
        relacion.setId_items(idSimulado);

        Juego juego = new Juego();
        juego.setId_juego(1);

        Item item = new Item();
        item.setId_item(1);

        relacion.setJuego(juego);
        relacion.setItem(item);

        when(itemsRepository.findById(idSimulado)).thenReturn(Optional.of(relacion));

        ItemsDTO resultado = itemsService.buscarPorId(idSimulado);

        assertNotNull(resultado);
        assertEquals(idSimulado, resultado.getId_items());
        assertEquals(1, resultado.getId_juego_fk());
        assertEquals(1, resultado.getId_item_fk());

        verify(itemsRepository, times(1)).findById(idSimulado);

    }

    @Test
    void testBuscarPorId_NoEncontrado() {

        Integer idSimulado = 999;

        when(itemsRepository.findById(idSimulado)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> itemsService.buscarPorId(idSimulado));

        assertEquals("Relación Item-Juego no encontrado", exception.getMessage());

        verify(itemsRepository, times(1)).findById(idSimulado);

    }

    @Test
    void testGuardar_Exitoso() {

        Items relacion = new Items();
        relacion.setId_items(1);

        Juego juego = new Juego();
        juego.setId_juego(1);

        Item item = new Item();
        item.setId_item(1);

        relacion.setJuego(juego);
        relacion.setItem(item);

        when(itemsRepository.save(relacion)).thenReturn(relacion);

        ItemsDTO resultado = itemsService.guardar(relacion);

        assertNotNull(resultado);
        assertEquals(1, resultado.getId_items());
        assertEquals(1, resultado.getId_juego_fk());
        assertEquals(1, resultado.getId_item_fk());

        verify(itemsRepository, times(1)).save(relacion);

    }

    @Test
    void testActualizar_Exitoso() {

        Integer idSimulado = 7;

        Items relacion = new Items();
        relacion.setId_items(idSimulado);

        Juego juegoActualizado = new Juego();
        juegoActualizado.setId_juego(2);

        Item itemActualizado = new Item();
        itemActualizado.setId_item(3);

        ItemsDTO dto = new ItemsDTO();
        dto.setId_juego_fk(2);
        dto.setId_item_fk(3);

        when(itemsRepository.findById(idSimulado)).thenReturn(Optional.of(relacion));
        when(juegoService.buscarEntidadPorId(2)).thenReturn(juegoActualizado);
        when(itemService.buscarEntidadPorId(3)).thenReturn(itemActualizado);
        when(itemsRepository.save(relacion)).thenReturn(relacion);

        ItemsDTO resultado = itemsService.actualizar(idSimulado, dto);

        assertNotNull(resultado);
        assertEquals(idSimulado, resultado.getId_items());
        assertEquals(2, resultado.getId_juego_fk());
        assertEquals(3, resultado.getId_item_fk());

        verify(itemsRepository, times(1)).findById(idSimulado);
        verify(juegoService, times(1)).buscarEntidadPorId(2);
        verify(itemService, times(1)).buscarEntidadPorId(3);
        verify(itemsRepository, times(1)).save(relacion);

    }

    @Test
    void testActualizar_NoEncontrado() {

        Integer idSimulado = 999;

        ItemsDTO dto = new ItemsDTO();
        dto.setId_juego_fk(2);
        dto.setId_item_fk(3);

        when(itemsRepository.findById(idSimulado)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> itemsService.actualizar(idSimulado, dto));

        assertEquals("Relación Item-Juego no encontrado", exception.getMessage());

        verify(itemsRepository, times(1)).findById(idSimulado);

    }

    @Test
    void testEliminar_Exitoso() {

        Integer idSimulado = 7;

        Items relacion = new Items();
        relacion.setId_items(idSimulado);

        when(itemsRepository.findById(idSimulado)).thenReturn(Optional.of(relacion));

        String resultado = itemsService.eliminar(idSimulado);

        assertEquals("Relación Item-Juego eliminado exitosamente", resultado);

        verify(itemsRepository, times(1)).findById(idSimulado);
        verify(itemsRepository, times(1)).delete(relacion);

    }

    @Test
    void testEliminar_NoEncontrado() {

        Integer idSimulado = 999;

        when(itemsRepository.findById(idSimulado)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> itemsService.eliminar(idSimulado));

        assertEquals("Relación Item-Juego no encontrado", exception.getMessage());

        verify(itemsRepository, times(1)).findById(idSimulado);

    }
}
