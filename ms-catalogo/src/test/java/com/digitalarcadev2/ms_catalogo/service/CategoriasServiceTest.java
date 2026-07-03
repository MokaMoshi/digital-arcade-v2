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

import com.digitalarcadev2.ms_catalogo.DTO.CategoriasDTO;
import com.digitalarcadev2.ms_catalogo.model.Categoria;
import com.digitalarcadev2.ms_catalogo.model.Categorias;
import com.digitalarcadev2.ms_catalogo.model.Item;
import com.digitalarcadev2.ms_catalogo.repository.CategoriasRepository;

@ExtendWith(MockitoExtension.class)
class CategoriasServiceTest {

    @Mock
    private CategoriasRepository categoriasRepository;

    @Mock
    private CategoriaService categoriaService;

    @Mock
    private ItemService itemService;

    @InjectMocks
    private CategoriasService categoriasService;

    @Test
    void testObtenerTodos_Exitoso() {

        Categorias relacion1 = new Categorias();
        relacion1.setId_categorias(1);

        Categoria categoria1 = new Categoria();
        categoria1.setId_categoria(1);

        Item item1 = new Item();
        item1.setId_item(1);

        relacion1.setCategoria(categoria1);
        relacion1.setItem(item1);

        Categorias relacion2 = new Categorias();
        relacion2.setId_categorias(2);

        Categoria categoria2 = new Categoria();
        categoria2.setId_categoria(2);

        Item item2 = new Item();
        item2.setId_item(2);

        relacion2.setCategoria(categoria2);
        relacion2.setItem(item2);

        when(categoriasRepository.findAll()).thenReturn(List.of(relacion1, relacion2));

        List<CategoriasDTO> resultado = categoriasService.obtenerTodos();

        assertNotNull(resultado, "El resultado no debe ser nulo");
        assertEquals(2, resultado.size(), "El tamaño de la lista no coincide");
        assertEquals(1, resultado.get(0).getId_categoria_fk(), "El ID de la primera categoría no coincide");
        assertEquals(1, resultado.get(0).getId_item_fk(), "El ID del primer ítem no coincide");

        verify(categoriasRepository, times(1)).findAll();

    }

    @Test
    void testObtenerTodos_Vacio() {

        when(categoriasRepository.findAll()).thenReturn(List.of());

        List<CategoriasDTO> resultado = categoriasService.obtenerTodos();

        assertNotNull(resultado, "El resultado no debe ser nulo");
        assertEquals(0, resultado.size(), "La lista debería estar vacía");

        verify(categoriasRepository, times(1)).findAll();

    }

    @Test
    void testBuscarPorId_Exitoso() {

        Integer idSimulado = 7;

        Categorias relacionFalsa = new Categorias();
        relacionFalsa.setId_categorias(idSimulado);

        Categoria categoria = new Categoria();
        categoria.setId_categoria(1);

        Item item = new Item();
        item.setId_item(1);

        relacionFalsa.setCategoria(categoria);
        relacionFalsa.setItem(item);

        when(categoriasRepository.findById(idSimulado)).thenReturn(Optional.of(relacionFalsa));

        CategoriasDTO resultado = categoriasService.buscarPorId(idSimulado);

        assertNotNull(resultado, "El DTO de relación categoría-item no debe ser nulo");
        assertEquals(idSimulado, resultado.getId_categorias(), "El ID de la relación no coincide");
        assertEquals(1, resultado.getId_categoria_fk(), "El ID de la categoría no coincide");
        assertEquals(1, resultado.getId_item_fk(), "El ID del ítem no coincide");

        verify(categoriasRepository, times(1)).findById(idSimulado);

    }

    @Test
    void testBuscarPorId_NoEncontrado() {

        Integer idSimulado = 999;

        when(categoriasRepository.findById(idSimulado)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> categoriasService.buscarPorId(idSimulado));

        assertEquals("Relación Categoría-Item no encontrada", exception.getMessage(), "El mensaje de la excepción no coincide");

        verify(categoriasRepository, times(1)).findById(idSimulado);

    }

    @Test
    void testGuardar_Exitoso() {

        Categorias relacionFalsa = new Categorias();
        relacionFalsa.setId_categorias(1);

        Categoria categoria = new Categoria();
        categoria.setId_categoria(1);

        Item item = new Item();
        item.setId_item(1);

        relacionFalsa.setCategoria(categoria);
        relacionFalsa.setItem(item);

        when(categoriasRepository.save(relacionFalsa)).thenReturn(relacionFalsa);

        CategoriasDTO resultado = categoriasService.guardar(relacionFalsa);

        assertNotNull(resultado, "El DTO guardado no debe ser nulo");
        assertEquals(1, resultado.getId_categorias(), "El ID no coincide");
        assertEquals(1, resultado.getId_categoria_fk(), "El ID de la categoría no coincide");
        assertEquals(1, resultado.getId_item_fk(), "El ID del ítem no coincide");

        verify(categoriasRepository, times(1)).save(relacionFalsa);

    }

    @Test
    void testActualizar_Exitoso() {

        Integer idSimulado = 7;

        Categorias relacionExistente = new Categorias();
        relacionExistente.setId_categorias(idSimulado);

        Categoria categoriaActualizada = new Categoria();
        categoriaActualizada.setId_categoria(2);

        Item itemActualizado = new Item();
        itemActualizado.setId_item(3);

        CategoriasDTO categoriasDTO = new CategoriasDTO();
        categoriasDTO.setId_categoria_fk(2);
        categoriasDTO.setId_item_fk(3);

        when(categoriasRepository.findById(idSimulado)).thenReturn(Optional.of(relacionExistente));
        when(categoriaService.buscarEntidadPorId(2)).thenReturn(categoriaActualizada);
        when(itemService.buscarEntidadPorId(3)).thenReturn(itemActualizado);
        when(categoriasRepository.save(relacionExistente)).thenReturn(relacionExistente);

        CategoriasDTO resultado = categoriasService.actualizar(idSimulado, categoriasDTO);

        assertNotNull(resultado, "El DTO actualizado no debe ser nulo");
        assertEquals(idSimulado, resultado.getId_categorias(), "El ID no coincide");
        assertEquals(2, resultado.getId_categoria_fk(), "El ID de la categoría actualizada no coincide");
        assertEquals(3, resultado.getId_item_fk(), "El ID del ítem actualizado no coincide");

        verify(categoriasRepository, times(1)).findById(idSimulado);
        verify(categoriaService, times(1)).buscarEntidadPorId(2);
        verify(itemService, times(1)).buscarEntidadPorId(3);
        verify(categoriasRepository, times(1)).save(relacionExistente);

    }

    @Test
    void testActualizar_NoEncontrado() {

        Integer idSimulado = 999;

        CategoriasDTO categoriasDTO = new CategoriasDTO();
        categoriasDTO.setId_categoria_fk(2);
        categoriasDTO.setId_item_fk(3);

        when(categoriasRepository.findById(idSimulado)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> categoriasService.actualizar(idSimulado, categoriasDTO));

        assertEquals("Relación Categoría-Item no encontrada", exception.getMessage(), "El mensaje de la excepción no coincide");

        verify(categoriasRepository, times(1)).findById(idSimulado);

    }

    @Test
    void testEliminar_Exitoso() {

        Integer idSimulado = 7;

        Categorias relacionFalsa = new Categorias();
        relacionFalsa.setId_categorias(idSimulado);

        when(categoriasRepository.findById(idSimulado)).thenReturn(Optional.of(relacionFalsa));

        String resultado = categoriasService.eliminar(idSimulado);

        assertEquals("Relación Categoría-Item eliminada exitosamente", resultado, "El mensaje de eliminación no coincide");

        verify(categoriasRepository, times(1)).findById(idSimulado);
        verify(categoriasRepository, times(1)).delete(relacionFalsa);

    }

    @Test
    void testEliminar_NoEncontrado() {

        Integer idSimulado = 999;

        when(categoriasRepository.findById(idSimulado)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> categoriasService.eliminar(idSimulado));

        assertEquals("Relación Categoría-Item no encontrada", exception.getMessage(), "El mensaje de la excepción no coincide");

        verify(categoriasRepository, times(1)).findById(idSimulado);
        
    }

}
