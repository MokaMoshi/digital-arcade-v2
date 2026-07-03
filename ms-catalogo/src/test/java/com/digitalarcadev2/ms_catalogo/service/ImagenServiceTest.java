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

    private final Faker faker = new Faker();

    @Test
    void testObtenerTodos_Exitoso() {

        Imagen imagen1 = new Imagen();
        imagen1.setId_imagen(1);
        imagen1.setNombre("Imagen Principal");
        imagen1.setUrl("/imagenes/imagen_principal.png");
        imagen1.setDescripcion(faker.lorem().sentence());

        Item item1 = new Item();
        item1.setId_item(1);
        imagen1.setItem(item1);

        Imagen imagen2 = new Imagen();
        imagen2.setId_imagen(2);
        imagen2.setNombre("Imagen Secundaria");
        imagen2.setUrl("/imagenes/imagen_secundaria.png");
        imagen2.setDescripcion(faker.lorem().sentence());

        Item item2 = new Item();
        item2.setId_item(2);
        imagen2.setItem(item2);

        when(imagenRepository.findAll()).thenReturn(List.of(imagen1, imagen2));

        List<ImagenDTO> resultado = imagenService.obtenerTodos();

        assertNotNull(resultado, "El resultado no debe ser nulo");
        assertEquals(2, resultado.size(), "El tamaño de la lista no coincide");
        assertEquals("Imagen Principal", resultado.get(0).getNombre(), "El nombre de la primera imagen no coincide");
        assertEquals(1, resultado.get(0).getId_item_fk(), "El ID del primer ítem no coincide");

        verify(imagenRepository, times(1)).findAll();

    }

    @Test
    void testObtenerTodos_Vacio() {

        when(imagenRepository.findAll()).thenReturn(List.of());

        List<ImagenDTO> resultado = imagenService.obtenerTodos();

        assertNotNull(resultado, "El resultado no debe ser nulo");
        assertEquals(0, resultado.size(), "La lista debería estar vacía");

        verify(imagenRepository, times(1)).findAll();

    }

    @Test
    void testBuscarPorId_Exitoso() {

        Integer idSimulado = 7;

        Imagen imagenFalsa = new Imagen();
        imagenFalsa.setId_imagen(idSimulado);
        imagenFalsa.setNombre("Imagen de Prueba");
        imagenFalsa.setUrl("/imagenes/prueba.png");
        imagenFalsa.setDescripcion(faker.lorem().sentence());

        Item item = new Item();
        item.setId_item(1);
        imagenFalsa.setItem(item);

        when(imagenRepository.findById(idSimulado)).thenReturn(Optional.of(imagenFalsa));

        ImagenDTO resultado = imagenService.buscarPorId(idSimulado);

        assertNotNull(resultado, "El DTO de imagen resultante no debe ser nulo");
        assertEquals(idSimulado, resultado.getId_imagen(), "El ID de la imagen no coincide");
        assertEquals("Imagen de Prueba", resultado.getNombre(), "El nombre de la imagen no coincide");
        assertEquals("/imagenes/prueba.png", resultado.getUrl(), "La URL de la imagen no coincide");
        assertEquals(1, resultado.getId_item_fk(), "El ID del ítem no coincide");

        verify(imagenRepository, times(1)).findById(idSimulado);

    }

    @Test
    void testBuscarPorId_NoEncontrado() {

        Integer idSimulado = 999;

        when(imagenRepository.findById(idSimulado)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> imagenService.buscarPorId(idSimulado));

        assertEquals("Imagen no encontrada", exception.getMessage(), "El mensaje de la excepción no coincide");

        verify(imagenRepository, times(1)).findById(idSimulado);

    }

    @Test
    void testGuardar_Exitoso() {

        Imagen imagenFalsa = new Imagen();
        imagenFalsa.setId_imagen(1);
        imagenFalsa.setNombre("Imagen Guardada");
        imagenFalsa.setUrl("/imagenes/guardada.png");
        imagenFalsa.setDescripcion(faker.lorem().sentence());

        Item item = new Item();
        item.setId_item(1);
        imagenFalsa.setItem(item);

        when(imagenRepository.save(imagenFalsa)).thenReturn(imagenFalsa);

        ImagenDTO resultado = imagenService.guardar(imagenFalsa);

        assertNotNull(resultado, "El DTO guardado no debe ser nulo");
        assertEquals(imagenFalsa.getId_imagen(), resultado.getId_imagen(), "El ID no coincide");
        assertEquals(imagenFalsa.getNombre(), resultado.getNombre(), "El nombre no coincide");
        assertEquals(imagenFalsa.getUrl(), resultado.getUrl(), "La URL no coincide");
        assertEquals(1, resultado.getId_item_fk(), "El ID del ítem no coincide");

        verify(imagenRepository, times(1)).save(imagenFalsa);

    }

    @Test
    void testActualizar_Exitoso() {

        Integer idSimulado = 7;

        Imagen imagenExistente = new Imagen();
        imagenExistente.setId_imagen(idSimulado);
        imagenExistente.setNombre("Imagen Original");
        imagenExistente.setUrl("/imagenes/original.png");
        imagenExistente.setDescripcion("Descripción original");

        ImagenDTO imagenDTO = new ImagenDTO();
        imagenDTO.setNombre("Imagen Actualizada");
        imagenDTO.setUrl("/imagenes/actualizada.png");
        imagenDTO.setDescripcion("Descripción actualizada");
        imagenDTO.setId_item_fk(2);

        Item itemActualizado = new Item();
        itemActualizado.setId_item(2);

        when(imagenRepository.findById(idSimulado)).thenReturn(Optional.of(imagenExistente));
        when(itemService.buscarEntidadPorId(2)).thenReturn(itemActualizado);
        when(imagenRepository.save(imagenExistente)).thenReturn(imagenExistente);

        ImagenDTO resultado = imagenService.actualizar(idSimulado, imagenDTO);

        assertNotNull(resultado, "El DTO actualizado no debe ser nulo");
        assertEquals(idSimulado, resultado.getId_imagen(), "El ID no coincide");
        assertEquals("Imagen Actualizada", resultado.getNombre(), "El nombre actualizado no coincide");
        assertEquals("/imagenes/actualizada.png", resultado.getUrl(), "La URL actualizada no coincide");
        assertEquals("Descripción actualizada", resultado.getDescripcion(), "La descripción actualizada no coincide");
        assertEquals(2, resultado.getId_item_fk(), "El ID del ítem actualizado no coincide");

        verify(imagenRepository, times(1)).findById(idSimulado);
        verify(itemService, times(1)).buscarEntidadPorId(2);
        verify(imagenRepository, times(1)).save(imagenExistente);

    }

    @Test
    void testActualizar_NoEncontrado() {

        Integer idSimulado = 999;

        ImagenDTO imagenDTO = new ImagenDTO();
        imagenDTO.setNombre("Imagen Actualizada");
        imagenDTO.setUrl("/imagenes/actualizada.png");
        imagenDTO.setDescripcion("Descripción actualizada");
        imagenDTO.setId_item_fk(2);

        when(imagenRepository.findById(idSimulado)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> imagenService.actualizar(idSimulado, imagenDTO));

        assertEquals("Imagen no encontrada", exception.getMessage(), "El mensaje de la excepción no coincide");

        verify(imagenRepository, times(1)).findById(idSimulado);

    }

    @Test
    void testEliminar_Exitoso() {

        Integer idSimulado = 7;

        Imagen imagenFalsa = new Imagen();
        imagenFalsa.setId_imagen(idSimulado);
        imagenFalsa.setNombre("Imagen Eliminada");
        imagenFalsa.setUrl("/imagenes/eliminada.png");
        imagenFalsa.setDescripcion(faker.lorem().sentence());

        when(imagenRepository.findById(idSimulado)).thenReturn(Optional.of(imagenFalsa));

        String resultado = imagenService.eliminar(idSimulado);

        assertEquals("Imagen eliminada exitosamente", resultado, "El mensaje de eliminación no coincide");

        verify(imagenRepository, times(1)).findById(idSimulado);
        verify(imagenRepository, times(1)).delete(imagenFalsa);

    }

    @Test
    void testEliminar_NoEncontrado() {

        Integer idSimulado = 999;

        when(imagenRepository.findById(idSimulado)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> imagenService.eliminar(idSimulado));

        assertEquals("Imagen no encontrada", exception.getMessage(), "El mensaje de la excepción no coincide");

        verify(imagenRepository, times(1)).findById(idSimulado);
        
    }

}
