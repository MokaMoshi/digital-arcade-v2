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

    private Categorias crearCategorias() {
        Categorias c = new Categorias();
        c.setId_categorias(1);

        Categoria categoria = new Categoria();
        categoria.setId_categoria(1);
        c.setCategoria(categoria);

        Item item = new Item();
        item.setId_item(1);
        c.setItem(item);

        return c;
    }

    @Test
    @DisplayName("Debería listar todas las relaciones Categoría-Item registradas")
    void shouldReturnAllCategorias() {
        // Given
        when(categoriasRepository.findAll()).thenReturn(List.of(crearCategorias()));

        // When
        List<CategoriasDTO> resultado = categoriasService.obtenerTodos();

        // Then
        assertEquals(1, resultado.size());
        assertEquals(1, resultado.get(0).getId_categoria_fk());
        verify(categoriasRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Debería encontrar una relación Categoría-Item existente por su ID")
    void shouldFindCategoriasById() {
        // Given
        Categorias c = crearCategorias();
        when(categoriasRepository.findById(1)).thenReturn(Optional.of(c));

        // When
        CategoriasDTO resultado = categoriasService.buscarPorId(1);

        // Then
        assertEquals(1, resultado.getId_categorias());
        assertEquals(1, resultado.getId_item_fk());
    }

    @Test
    @DisplayName("Debería lanzar una excepción al buscar una relación Categoría-Item que no existe")
    void shouldThrowExceptionWhenCategoriasNotFoundById() {
        // Given
        when(categoriasRepository.findById(99)).thenReturn(Optional.empty());

        // When
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> categoriasService.buscarPorId(99));

        // Then
        assertEquals("Relación Categoría-Item no encontrada", exception.getMessage());
    }

    @Test
    @DisplayName("Debería guardar una nueva relación Categoría-Item")
    void shouldSaveNewCategorias() {
        // Given
        Categorias nueva = crearCategorias();
        when(categoriasRepository.save(nueva)).thenReturn(nueva);

        // When
        CategoriasDTO resultado = categoriasService.guardar(nueva);

        // Then
        assertEquals(1, resultado.getId_categoria_fk());
        verify(categoriasRepository, times(1)).save(nueva);
    }

    @Test
    @DisplayName("Debería actualizar la categoría y el item de una relación existente")
    void shouldUpdateExistingCategorias() {
        // Given
        Categorias c = crearCategorias();

        Categoria nuevaCategoria = new Categoria();
        nuevaCategoria.setId_categoria(2);

        Item nuevoItem = new Item();
        nuevoItem.setId_item(3);

        CategoriasDTO cambios = new CategoriasDTO();
        cambios.setId_categoria_fk(2);
        cambios.setId_item_fk(3);

        when(categoriasRepository.findById(1)).thenReturn(Optional.of(c));
        when(categoriaService.buscarEntidadPorId(2)).thenReturn(nuevaCategoria);
        when(itemService.buscarEntidadPorId(3)).thenReturn(nuevoItem);
        when(categoriasRepository.save(any(Categorias.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // When
        CategoriasDTO resultado = categoriasService.actualizar(1, cambios);

        // Then
        assertEquals(2, resultado.getId_categoria_fk());
        assertEquals(3, resultado.getId_item_fk());
    }

    @Test
    @DisplayName("Debería lanzar una excepción al actualizar una relación Categoría-Item que no existe")
    void shouldThrowExceptionWhenUpdatingNonExistentCategorias() {
        // Given
        when(categoriasRepository.findById(99)).thenReturn(Optional.empty());

        // When
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> categoriasService.actualizar(99, new CategoriasDTO()));

        // Then
        assertEquals("Relación Categoría-Item no encontrada", exception.getMessage());
        verify(categoriasRepository, never()).save(any(Categorias.class));
    }

    @Test
    @DisplayName("Debería eliminar una relación Categoría-Item existente")
    void shouldDeleteExistingCategorias() {
        // Given
        Categorias c = crearCategorias();
        when(categoriasRepository.findById(1)).thenReturn(Optional.of(c));

        // When
        String resultado = categoriasService.eliminar(1);

        // Then
        assertEquals("Relación Categoría-Item eliminada exitosamente", resultado);
        verify(categoriasRepository, times(1)).delete(c);
    }

    @Test
    @DisplayName("Debería lanzar una excepción al eliminar una relación Categoría-Item que no existe")
    void shouldThrowExceptionWhenDeletingNonExistentCategorias() {
        // Given
        when(categoriasRepository.findById(99)).thenReturn(Optional.empty());

        // When
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> categoriasService.eliminar(99));

        // Then
        assertEquals("Relación Categoría-Item no encontrada", exception.getMessage());
    }
}
