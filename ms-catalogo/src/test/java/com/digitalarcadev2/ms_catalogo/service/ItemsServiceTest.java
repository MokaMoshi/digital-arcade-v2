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

    private Items crearItems() {
        Items i = new Items();
        i.setId_items(1);

        Item item = new Item();
        item.setId_item(1);
        i.setItem(item);

        Juego juego = new Juego();
        juego.setId_juego(1);
        i.setJuego(juego);

        return i;
    }

    @Test
    @DisplayName("Debería listar todas las relaciones Item-Juego registradas")
    void shouldReturnAllItems() {
        // Given
        when(itemsRepository.findAll()).thenReturn(List.of(crearItems()));

        // When
        List<ItemsDTO> resultado = itemsService.obtenerTodos();

        // Then
        assertEquals(1, resultado.size());
        assertEquals(1, resultado.get(0).getId_juego_fk());
        verify(itemsRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Debería encontrar una relación Item-Juego existente por su ID")
    void shouldFindItemsById() {
        // Given
        Items i = crearItems();
        when(itemsRepository.findById(1)).thenReturn(Optional.of(i));

        // When
        ItemsDTO resultado = itemsService.buscarPorId(1);

        // Then
        assertEquals(1, resultado.getId_items());
        assertEquals(1, resultado.getId_item_fk());
    }

    @Test
    @DisplayName("Debería lanzar una excepción al buscar una relación Item-Juego que no existe")
    void shouldThrowExceptionWhenItemsNotFoundById() {
        // Given
        when(itemsRepository.findById(99)).thenReturn(Optional.empty());

        // When
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> itemsService.buscarPorId(99));

        // Then
        assertEquals("Relación Item-Juego no encontrado", exception.getMessage());
    }

    @Test
    @DisplayName("Debería guardar una nueva relación Item-Juego")
    void shouldSaveNewItems() {
        // Given
        Items nueva = crearItems();
        when(itemsRepository.save(nueva)).thenReturn(nueva);

        // When
        ItemsDTO resultado = itemsService.guardar(nueva);

        // Then
        assertEquals(1, resultado.getId_item_fk());
        verify(itemsRepository, times(1)).save(nueva);
    }

    @Test
    @DisplayName("Debería actualizar el juego y el item de una relación existente")
    void shouldUpdateExistingItems() {
        // Given
        Items i = crearItems();

        Juego nuevoJuego = new Juego();
        nuevoJuego.setId_juego(2);

        Item nuevoItem = new Item();
        nuevoItem.setId_item(3);

        ItemsDTO cambios = new ItemsDTO();
        cambios.setId_juego_fk(2);
        cambios.setId_item_fk(3);

        when(itemsRepository.findById(1)).thenReturn(Optional.of(i));
        when(juegoService.buscarEntidadPorId(2)).thenReturn(nuevoJuego);
        when(itemService.buscarEntidadPorId(3)).thenReturn(nuevoItem);
        when(itemsRepository.save(any(Items.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // When
        ItemsDTO resultado = itemsService.actualizar(1, cambios);

        // Then
        assertEquals(2, resultado.getId_juego_fk());
        assertEquals(3, resultado.getId_item_fk());
    }

    @Test
    @DisplayName("Debería lanzar una excepción al actualizar una relación Item-Juego que no existe")
    void shouldThrowExceptionWhenUpdatingNonExistentItems() {
        // Given
        when(itemsRepository.findById(99)).thenReturn(Optional.empty());

        // When
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> itemsService.actualizar(99, new ItemsDTO()));

        // Then
        assertEquals("Relación Item-Juego no encontrado", exception.getMessage());
        verify(itemsRepository, never()).save(any(Items.class));
    }

    @Test
    @DisplayName("Debería eliminar una relación Item-Juego existente")
    void shouldDeleteExistingItems() {
        // Given
        Items i = crearItems();
        when(itemsRepository.findById(1)).thenReturn(Optional.of(i));

        // When
        String resultado = itemsService.eliminar(1);

        // Then
        assertEquals("Relación Item-Juego eliminado exitosamente", resultado);
        verify(itemsRepository, times(1)).delete(i);
    }

    @Test
    @DisplayName("Debería lanzar una excepción al eliminar una relación Item-Juego que no existe")
    void shouldThrowExceptionWhenDeletingNonExistentItems() {
        // Given
        when(itemsRepository.findById(99)).thenReturn(Optional.empty());

        // When
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> itemsService.eliminar(99));

        // Then
        assertEquals("Relación Item-Juego no encontrado", exception.getMessage());
    }
}
