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

import com.digitalarcadev2.ms_catalogo.DTO.ItemDTO;
import com.digitalarcadev2.ms_catalogo.model.Item;
import com.digitalarcadev2.ms_catalogo.repository.ItemRepository;

@ExtendWith(MockitoExtension.class)
class ItemServiceTest {

    @Mock
    private ItemRepository itemRepository;

    @InjectMocks
    private ItemService itemService;

    private Item crearItem() {
        Item i = new Item();
        i.setId_item(1);
        i.setNombre("Espada Legendaria");
        i.setDescripcion("Espada de gran poder");
        i.setRareza("Legendario");
        i.setPrecio(50000);
        i.setStock(10);
        i.setEstado("DISPONIBLE");
        return i;
    }

    @Test
    @DisplayName("Debería listar todos los items registrados")
    void shouldReturnAllItems() {
        // Given
        when(itemRepository.findAll()).thenReturn(List.of(crearItem()));

        // When
        List<ItemDTO> resultado = itemService.obtenerTodos();

        // Then
        assertEquals(1, resultado.size());
        assertEquals("Espada Legendaria", resultado.get(0).getNombre());
        verify(itemRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Debería encontrar un item existente por su ID")
    void shouldFindItemById() {
        // Given
        Item i = crearItem();
        when(itemRepository.findById(1)).thenReturn(Optional.of(i));

        // When
        ItemDTO resultado = itemService.buscarPorId(1);

        // Then
        assertEquals(1, resultado.getId_item());
        assertEquals(50000, resultado.getPrecio());
    }

    @Test
    @DisplayName("Debería lanzar una excepción al buscar un item que no existe")
    void shouldThrowExceptionWhenItemNotFoundById() {
        // Given
        when(itemRepository.findById(99)).thenReturn(Optional.empty());

        // When
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> itemService.buscarPorId(99));

        // Then
        assertEquals("Item no encontrado", exception.getMessage());
    }

    @Test
    @DisplayName("Debería obtener la entidad Item directamente por su ID")
    void shouldFindItemEntityById() {
        // Given
        Item i = crearItem();
        when(itemRepository.findById(1)).thenReturn(Optional.of(i));

        // When
        Item resultado = itemService.buscarEntidadPorId(1);

        // Then
        assertEquals(i, resultado);
    }

    @Test
    @DisplayName("Debería guardar un nuevo item")
    void shouldSaveNewItem() {
        // Given
        Item nuevo = crearItem();
        when(itemRepository.save(nuevo)).thenReturn(nuevo);

        // When
        ItemDTO resultado = itemService.guardar(nuevo);

        // Then
        assertEquals("Legendario", resultado.getRareza());
        verify(itemRepository, times(1)).save(nuevo);
    }

    @Test
    @DisplayName("Debería actualizar los datos de un item existente")
    void shouldUpdateExistingItem() {
        // Given
        Item i = crearItem();
        ItemDTO cambios = new ItemDTO();
        cambios.setPrecio(60000);
        cambios.setStock(5);

        when(itemRepository.findById(1)).thenReturn(Optional.of(i));
        when(itemRepository.save(any(Item.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // When
        ItemDTO resultado = itemService.actualizar(1, cambios);

        // Then
        assertEquals(60000, resultado.getPrecio());
        assertEquals(5, resultado.getStock());
        assertEquals("Espada Legendaria", resultado.getNombre());
    }

    @Test
    @DisplayName("Debería lanzar una excepción al actualizar un item que no existe")
    void shouldThrowExceptionWhenUpdatingNonExistentItem() {
        // Given
        when(itemRepository.findById(99)).thenReturn(Optional.empty());

        // When
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> itemService.actualizar(99, new ItemDTO()));

        // Then
        assertEquals("Item no encontrado", exception.getMessage());
        verify(itemRepository, never()).save(any(Item.class));
    }

    @Test
    @DisplayName("Debería eliminar un item existente")
    void shouldDeleteExistingItem() {
        // Given
        Item i = crearItem();
        when(itemRepository.findById(1)).thenReturn(Optional.of(i));

        // When
        String resultado = itemService.eliminar(1);

        // Then
        assertEquals("Item eliminado exitosamente", resultado);
        verify(itemRepository, times(1)).delete(i);
    }

    @Test
    @DisplayName("Debería lanzar una excepción al eliminar un item que no existe")
    void shouldThrowExceptionWhenDeletingNonExistentItem() {
        // Given
        when(itemRepository.findById(99)).thenReturn(Optional.empty());

        // When
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> itemService.eliminar(99));

        // Then
        assertEquals("Item no encontrado", exception.getMessage());
    }
}
