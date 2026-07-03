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

import com.digitalarcadev2.ms_catalogo.DTO.ItemDTO;
import com.digitalarcadev2.ms_catalogo.model.Item;
import com.digitalarcadev2.ms_catalogo.repository.ItemRepository;

@ExtendWith(MockitoExtension.class)
class ItemServiceTest {

    @Mock
    private ItemRepository itemRepository;

    @InjectMocks
    private ItemService itemService;

    private final Faker faker = new Faker();

    @Test
    void testObtenerTodos_Exitoso() {

        Item item1 = new Item();
        item1.setId_item(1);
        item1.setNombre("AK-47 Redline");
        item1.setDescripcion(faker.lorem().sentence());
        item1.setRareza("Clasificado");
        item1.setPrecio(15000);
        item1.setStock(3);
        item1.setEstado("Disponible");

        Item item2 = new Item();
        item2.setId_item(2);
        item2.setNombre("Phantom Assassin Arcana");
        item2.setDescripcion(faker.lorem().sentence());
        item2.setRareza("Arcana");
        item2.setPrecio(85000);
        item2.setStock(1);
        item2.setEstado("Disponible");

        when(itemRepository.findAll()).thenReturn(List.of(item1, item2));

        List<ItemDTO> resultado = itemService.obtenerTodos();

        assertNotNull(resultado, "El resultado no debe ser nulo");
        assertEquals(2, resultado.size(), "El tamaño de la lista no coincide");
        assertEquals("AK-47 Redline", resultado.get(0).getNombre(), "El nombre del primer ítem no coincide");
        assertEquals(15000, resultado.get(0).getPrecio(), "El precio del primer ítem no coincide");

        verify(itemRepository, times(1)).findAll();

    }

    @Test
    void testObtenerTodos_Vacio() {

        when(itemRepository.findAll()).thenReturn(List.of());

        List<ItemDTO> resultado = itemService.obtenerTodos();

        assertNotNull(resultado, "El resultado no debe ser nulo");
        assertEquals(0, resultado.size(), "La lista debería estar vacía");

        verify(itemRepository, times(1)).findAll();
        
    }

    @Test
    void testBuscarPorId_Exitoso() {

        Integer idSimulado = 7;

        Item itemFalso = new Item();
        itemFalso.setId_item(idSimulado);
        itemFalso.setNombre("R-301 Golden Rampage");
        itemFalso.setDescripcion(faker.lorem().sentence());
        itemFalso.setRareza("Legendario");
        itemFalso.setPrecio(45000);
        itemFalso.setStock(10);
        itemFalso.setEstado("Disponible");

        when(itemRepository.findById(idSimulado)).thenReturn(Optional.of(itemFalso));

        ItemDTO resultado = itemService.buscarPorId(idSimulado);

        assertNotNull(resultado, "El DTO de ítem resultante no debe ser nulo");
        assertEquals(idSimulado, resultado.getId_item(), "El ID del ítem no coincide");
        assertEquals("R-301 Golden Rampage", resultado.getNombre(), "El nombre del ítem no coincide");
        assertEquals("Legendario", resultado.getRareza(), "La rareza del ítem no coincide");
        assertEquals(45000, resultado.getPrecio(), "El precio del ítem no coincide");
        assertEquals(10, resultado.getStock(), "El stock del ítem no coincide");
        assertEquals("Disponible", resultado.getEstado(), "El estado del ítem no coincide");

        verify(itemRepository, times(1)).findById(idSimulado);

    }

    @Test
    void testBuscarPorId_NoEncontrado() {

        Integer idSimulado = 999;

        when(itemRepository.findById(idSimulado)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> itemService.buscarPorId(idSimulado));

        assertEquals("Item no encontrado", exception.getMessage(), "El mensaje de la excepción no coincide");

        verify(itemRepository, times(1)).findById(idSimulado);

    }

    @Test
    void testGuardar_Exitoso() {

        Item itemFalso = new Item();
        itemFalso.setId_item(1);
        itemFalso.setNombre("Metal Facemask Skin");
        itemFalso.setDescripcion(faker.lorem().sentence());
        itemFalso.setRareza("Raro");
        itemFalso.setPrecio(9500);
        itemFalso.setStock(5);
        itemFalso.setEstado("Disponible");

        when(itemRepository.save(itemFalso)).thenReturn(itemFalso);

        ItemDTO resultado = itemService.guardar(itemFalso);

        assertNotNull(resultado, "El DTO guardado no debe ser nulo");
        assertEquals(itemFalso.getId_item(), resultado.getId_item(), "El ID no coincide");
        assertEquals(itemFalso.getNombre(), resultado.getNombre(), "El nombre no coincide");
        assertEquals(itemFalso.getRareza(), resultado.getRareza(), "La rareza no coincide");
        assertEquals(itemFalso.getPrecio(), resultado.getPrecio(), "El precio no coincide");
        assertEquals(itemFalso.getStock(), resultado.getStock(), "El stock no coincide");
        assertEquals(itemFalso.getEstado(), resultado.getEstado(), "El estado no coincide");

        verify(itemRepository, times(1)).save(itemFalso);

    }

    @Test
    void testActualizar_Exitoso() {

        Integer idSimulado = 7;

        Item itemExistente = new Item();
        itemExistente.setId_item(idSimulado);
        itemExistente.setNombre("Item Original");
        itemExistente.setDescripcion("Descripción original");
        itemExistente.setRareza("Común");
        itemExistente.setPrecio(1000);
        itemExistente.setStock(1);
        itemExistente.setEstado("Disponible");

        ItemDTO itemDTO = new ItemDTO();
        itemDTO.setNombre("R-301 Golden Rampage");
        itemDTO.setDescripcion("Aspecto legendario para el fusil de asalto R-301.");
        itemDTO.setRareza("Legendario");
        itemDTO.setPrecio(45000);
        itemDTO.setStock(10);
        itemDTO.setEstado("Disponible");

        when(itemRepository.findById(idSimulado)).thenReturn(Optional.of(itemExistente));
        when(itemRepository.save(itemExistente)).thenReturn(itemExistente);

        ItemDTO resultado = itemService.actualizar(idSimulado, itemDTO);

        assertNotNull(resultado, "El DTO actualizado no debe ser nulo");
        assertEquals(idSimulado, resultado.getId_item(), "El ID no coincide");
        assertEquals("R-301 Golden Rampage", resultado.getNombre(), "El nombre actualizado no coincide");
        assertEquals("Aspecto legendario para el fusil de asalto R-301.", resultado.getDescripcion(), "La descripción actualizada no coincide");
        assertEquals("Legendario", resultado.getRareza(), "La rareza actualizada no coincide");
        assertEquals(45000, resultado.getPrecio(), "El precio actualizado no coincide");
        assertEquals(10, resultado.getStock(), "El stock actualizado no coincide");
        assertEquals("Disponible", resultado.getEstado(), "El estado actualizado no coincide");

        verify(itemRepository, times(1)).findById(idSimulado);
        verify(itemRepository, times(1)).save(itemExistente);
    }

    @Test
    void testActualizar_NoEncontrado() {

        Integer idSimulado = 999;

        ItemDTO itemDTO = new ItemDTO();
        itemDTO.setNombre("R-301 Golden Rampage");
        itemDTO.setDescripcion("Aspecto legendario para el fusil de asalto R-301.");
        itemDTO.setRareza("Legendario");
        itemDTO.setPrecio(45000);
        itemDTO.setStock(10);
        itemDTO.setEstado("Disponible");

        when(itemRepository.findById(idSimulado)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> itemService.actualizar(idSimulado, itemDTO));

        assertEquals("Item no encontrado", exception.getMessage(), "El mensaje de la excepción no coincide");

        verify(itemRepository, times(1)).findById(idSimulado);

    }

    @Test
    void testEliminar_Exitoso() {

        Integer idSimulado = 7;

        Item itemFalso = new Item();
        itemFalso.setId_item(idSimulado);
        itemFalso.setNombre("Blind Rage");
        itemFalso.setDescripcion(faker.lorem().sentence());
        itemFalso.setRareza("Raro");
        itemFalso.setPrecio(18000);
        itemFalso.setStock(4);
        itemFalso.setEstado("Disponible");

        when(itemRepository.findById(idSimulado)).thenReturn(Optional.of(itemFalso));

        String resultado = itemService.eliminar(idSimulado);

        assertEquals("Item eliminado exitosamente", resultado, "El mensaje de eliminación no coincide");

        verify(itemRepository, times(1)).findById(idSimulado);
        verify(itemRepository, times(1)).delete(itemFalso);

    }

    @Test
    void testEliminar_NoEncontrado() {

        Integer idSimulado = 999;

        when(itemRepository.findById(idSimulado)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> itemService.eliminar(idSimulado));

        assertEquals("Item no encontrado", exception.getMessage(), "El mensaje de la excepción no coincide");

        verify(itemRepository, times(1)).findById(idSimulado);

    }

}
