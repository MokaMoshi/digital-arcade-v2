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

import com.digitalarcadev2.ms_catalogo.DTO.ImagenDTO;
import com.digitalarcadev2.ms_catalogo.model.Imagen;
import com.digitalarcadev2.ms_catalogo.model.Item;
import com.digitalarcadev2.ms_catalogo.repository.ImagenRepository;

@ExtendWith(MockitoExtension.class)
class ImagenServiceTest {

    @Mock
    private ImagenRepository imagenRepository;

    @Mock
    private ItemService itemService;

    @InjectMocks
    private ImagenService imagenService;

    private Imagen crearImagen() {
        Imagen i = new Imagen();
        i.setId_imagen(1);
        i.setNombre("portada.png");
        i.setUrl("https://cdn.digitalarcade.cl/portada.png");
        i.setDescripcion("Portada del juego");

        Item item = new Item();
        item.setId_item(1);
        i.setItem(item);

        return i;
    }

    @Test
    @DisplayName("Debería listar todas las imágenes registradas")
    void shouldReturnAllImagenes() {
        // Given
        when(imagenRepository.findAll()).thenReturn(List.of(crearImagen()));

        // When
        List<ImagenDTO> resultado = imagenService.obtenerTodos();

        // Then
        assertEquals(1, resultado.size());
        assertEquals("portada.png", resultado.get(0).getNombre());
        verify(imagenRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Debería encontrar una imagen existente por su ID")
    void shouldFindImagenById() {
        // Given
        Imagen i = crearImagen();
        when(imagenRepository.findById(1)).thenReturn(Optional.of(i));

        // When
        ImagenDTO resultado = imagenService.buscarPorId(1);

        // Then
        assertEquals(1, resultado.getId_imagen());
        assertEquals(1, resultado.getId_item_fk());
    }

    @Test
    @DisplayName("Debería lanzar una excepción al buscar una imagen que no existe")
    void shouldThrowExceptionWhenImagenNotFoundById() {
        // Given
        when(imagenRepository.findById(99)).thenReturn(Optional.empty());

        // When
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> imagenService.buscarPorId(99));

        // Then
        assertEquals("Imagen no encontrada", exception.getMessage());
    }

    @Test
    @DisplayName("Debería guardar una nueva imagen")
    void shouldSaveNewImagen() {
        // Given
        Imagen nueva = crearImagen();
        when(imagenRepository.save(nueva)).thenReturn(nueva);

        // When
        ImagenDTO resultado = imagenService.guardar(nueva);

        // Then
        assertEquals("https://cdn.digitalarcade.cl/portada.png", resultado.getUrl());
        verify(imagenRepository, times(1)).save(nueva);
    }

    @Test
    @DisplayName("Debería actualizar los datos de una imagen existente, incluyendo el item asociado")
    void shouldUpdateExistingImagen() {
        // Given
        Imagen i = crearImagen();
        Item nuevoItem = new Item();
        nuevoItem.setId_item(5);

        ImagenDTO cambios = new ImagenDTO();
        cambios.setNombre("nueva-portada.png");
        cambios.setId_item_fk(5);

        when(imagenRepository.findById(1)).thenReturn(Optional.of(i));
        when(itemService.buscarEntidadPorId(5)).thenReturn(nuevoItem);
        when(imagenRepository.save(any(Imagen.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // When
        ImagenDTO resultado = imagenService.actualizar(1, cambios);

        // Then
        assertEquals("nueva-portada.png", resultado.getNombre());
        assertEquals(5, resultado.getId_item_fk());
    }

    @Test
    @DisplayName("Debería lanzar una excepción al actualizar una imagen que no existe")
    void shouldThrowExceptionWhenUpdatingNonExistentImagen() {
        // Given
        when(imagenRepository.findById(99)).thenReturn(Optional.empty());

        // When
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> imagenService.actualizar(99, new ImagenDTO()));

        // Then
        assertEquals("Imagen no encontrada", exception.getMessage());
        verify(imagenRepository, never()).save(any(Imagen.class));
    }

    @Test
    @DisplayName("Debería eliminar una imagen existente")
    void shouldDeleteExistingImagen() {
        // Given
        Imagen i = crearImagen();
        when(imagenRepository.findById(1)).thenReturn(Optional.of(i));

        // When
        String resultado = imagenService.eliminar(1);

        // Then
        assertEquals("Imagen eliminada exitosamente", resultado);
        verify(imagenRepository, times(1)).delete(i);
    }

    @Test
    @DisplayName("Debería lanzar una excepción al eliminar una imagen que no existe")
    void shouldThrowExceptionWhenDeletingNonExistentImagen() {
        // Given
        when(imagenRepository.findById(99)).thenReturn(Optional.empty());

        // When
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> imagenService.eliminar(99));

        // Then
        assertEquals("Imagen no encontrada", exception.getMessage());
    }
}
