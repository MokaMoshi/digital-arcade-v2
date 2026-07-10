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

import com.digitalarcadev2.ms_catalogo.DTO.CategoriaDTO;
import com.digitalarcadev2.ms_catalogo.model.Categoria;
import com.digitalarcadev2.ms_catalogo.repository.CategoriaRepository;

@ExtendWith(MockitoExtension.class)
class CategoriaServiceTest {

    @Mock
    private CategoriaRepository categoriaRepository;

    @InjectMocks
    private CategoriaService categoriaService;

    private Categoria crearCategoria() {
        Categoria c = new Categoria();
        c.setId_categoria(1);
        c.setNombre("Acción");
        c.setDescripcion("Juegos de acción");
        return c;
    }

    @Test
    @DisplayName("Debería listar todas las categorías registradas")
    void shouldReturnAllCategorias() {
        // Given
        when(categoriaRepository.findAll()).thenReturn(List.of(crearCategoria()));

        // When
        List<CategoriaDTO> resultado = categoriaService.obtenerTodos();

        // Then
        assertEquals(1, resultado.size());
        assertEquals("Acción", resultado.get(0).getNombre());
        verify(categoriaRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Debería encontrar una categoría existente por su ID")
    void shouldFindCategoriaById() {
        // Given
        Categoria c = crearCategoria();
        when(categoriaRepository.findById(1)).thenReturn(Optional.of(c));

        // When
        CategoriaDTO resultado = categoriaService.buscarPorId(1);

        // Then
        assertEquals(1, resultado.getId_categoria());
        assertEquals("Juegos de acción", resultado.getDescripcion());
    }

    @Test
    @DisplayName("Debería lanzar una excepción al buscar una categoría que no existe")
    void shouldThrowExceptionWhenCategoriaNotFoundById() {
        // Given
        when(categoriaRepository.findById(99)).thenReturn(Optional.empty());

        // When
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> categoriaService.buscarPorId(99));

        // Then
        assertEquals("Categoría no encontrada", exception.getMessage());
    }

    @Test
    @DisplayName("Debería obtener la entidad Categoria directamente por su ID")
    void shouldFindCategoriaEntityById() {
        // Given
        Categoria c = crearCategoria();
        when(categoriaRepository.findById(1)).thenReturn(Optional.of(c));

        // When
        Categoria resultado = categoriaService.buscarEntidadPorId(1);

        // Then
        assertEquals(c, resultado);
    }

    @Test
    @DisplayName("Debería guardar una nueva categoría")
    void shouldSaveNewCategoria() {
        // Given
        Categoria nueva = crearCategoria();
        when(categoriaRepository.save(nueva)).thenReturn(nueva);

        // When
        CategoriaDTO resultado = categoriaService.guardar(nueva);

        // Then
        assertEquals("Acción", resultado.getNombre());
        verify(categoriaRepository, times(1)).save(nueva);
    }

    @Test
    @DisplayName("Debería actualizar los datos de una categoría existente")
    void shouldUpdateExistingCategoria() {
        // Given
        Categoria c = crearCategoria();
        CategoriaDTO cambios = new CategoriaDTO();
        cambios.setNombre("Aventura");

        when(categoriaRepository.findById(1)).thenReturn(Optional.of(c));
        when(categoriaRepository.save(any(Categoria.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // When
        CategoriaDTO resultado = categoriaService.actualizar(1, cambios);

        // Then
        assertEquals("Aventura", resultado.getNombre());
        assertEquals("Juegos de acción", resultado.getDescripcion());
    }

    @Test
    @DisplayName("Debería lanzar una excepción al actualizar una categoría que no existe")
    void shouldThrowExceptionWhenUpdatingNonExistentCategoria() {
        // Given
        when(categoriaRepository.findById(99)).thenReturn(Optional.empty());

        // When
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> categoriaService.actualizar(99, new CategoriaDTO()));

        // Then
        assertEquals("Categoría no encontrada", exception.getMessage());
        verify(categoriaRepository, never()).save(any(Categoria.class));
    }

    @Test
    @DisplayName("Debería eliminar una categoría existente")
    void shouldDeleteExistingCategoria() {
        // Given
        Categoria c = crearCategoria();
        when(categoriaRepository.findById(1)).thenReturn(Optional.of(c));

        // When
        String resultado = categoriaService.eliminar(1);

        // Then
        assertEquals("Categoría eliminada exitosamente", resultado);
        verify(categoriaRepository, times(1)).delete(c);
    }

    @Test
    @DisplayName("Debería lanzar una excepción al eliminar una categoría que no existe")
    void shouldThrowExceptionWhenDeletingNonExistentCategoria() {
        // Given
        when(categoriaRepository.findById(99)).thenReturn(Optional.empty());

        // When
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> categoriaService.eliminar(99));

        // Then
        assertEquals("Categoría no encontrada", exception.getMessage());
    }
}
