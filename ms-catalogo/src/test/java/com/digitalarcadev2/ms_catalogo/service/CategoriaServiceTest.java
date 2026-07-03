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

import com.digitalarcadev2.ms_catalogo.DTO.CategoriaDTO;
import com.digitalarcadev2.ms_catalogo.model.Categoria;
import com.digitalarcadev2.ms_catalogo.repository.CategoriaRepository;

@ExtendWith(MockitoExtension.class)
class CategoriaServiceTest {

    @Mock
    private CategoriaRepository categoriaRepository;

    @InjectMocks
    private CategoriaService categoriaService;
    private final Faker faker = new Faker();

    @Test
    void testObtenerTodos_Exitoso() {

        Categoria categoria1 = new Categoria();
        categoria1.setId_categoria(1);
        categoria1.setNombre("Skin");
        categoria1.setDescripcion(faker.lorem().sentence());

        Categoria categoria2 = new Categoria();
        categoria2.setId_categoria(2);
        categoria2.setNombre("Arma");
        categoria2.setDescripcion(faker.lorem().sentence());

        when(categoriaRepository.findAll()).thenReturn(List.of(categoria1, categoria2));

        List<CategoriaDTO> resultado = categoriaService.obtenerTodos();

        assertNotNull(resultado, "El resultado no debe ser nulo");
        assertEquals(2, resultado.size(), "El tamaño de la lista no coincide");
        assertEquals("Skin", resultado.get(0).getNombre(), "El nombre de la primera categoría no coincide");

        verify(categoriaRepository, times(1)).findAll();

    }

    @Test
    void testObtenerTodos_Vacio() {

        when(categoriaRepository.findAll()).thenReturn(List.of());

        List<CategoriaDTO> resultado = categoriaService.obtenerTodos();

        assertNotNull(resultado, "El resultado no debe ser nulo");
        assertEquals(0, resultado.size(), "La lista debería estar vacía");

        verify(categoriaRepository, times(1)).findAll();

    }

    @Test
    void testBuscarPorId_Exitoso() {

        Integer idSimulado = 7;
        String nombreAleatorio = faker.options().option("Skin", "Arma", "Cosmético", "Mod", "Coleccionable");
        Categoria categoriaFalsa = new Categoria();
        categoriaFalsa.setId_categoria(idSimulado);
        categoriaFalsa.setNombre(nombreAleatorio);
        categoriaFalsa.setDescripcion(faker.lorem().sentence());

        when(categoriaRepository.findById(idSimulado)).thenReturn(Optional.of(categoriaFalsa));

        CategoriaDTO resultado = categoriaService.buscarPorId(idSimulado);

        assertNotNull(resultado, "El DTO de categoría resultante no debe ser nulo");
        assertEquals(idSimulado, resultado.getId_categoria(), "El ID de la categoría no coincide");
        assertEquals(nombreAleatorio, resultado.getNombre(), "El nombre de la categoría no coincide");
        assertEquals(categoriaFalsa.getDescripcion(), resultado.getDescripcion(), "La descripción de la categoría no coincide");

        verify(categoriaRepository, times(1)).findById(idSimulado);

    }

    @Test
    void testBuscarPorId_NoEncontrado() {

        Integer idSimulado = 999;

        when(categoriaRepository.findById(idSimulado)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> categoriaService.buscarPorId(idSimulado));
        
        assertEquals("Categoría no encontrada", exception.getMessage(), "El mensaje de la excepción no coincide");

        verify(categoriaRepository, times(1)).findById(idSimulado);

    }

    @Test
    void testGuardar_Exitoso() {

        Categoria categoriaFalsa = new Categoria();
        categoriaFalsa.setId_categoria(1);
        categoriaFalsa.setNombre("Cosmético");
        categoriaFalsa.setDescripcion(faker.lorem().sentence());

        when(categoriaRepository.save(categoriaFalsa)).thenReturn(categoriaFalsa);

        CategoriaDTO resultado = categoriaService.guardar(categoriaFalsa);

        assertNotNull(resultado, "El DTO guardado no debe ser nulo");
        assertEquals(categoriaFalsa.getId_categoria(), resultado.getId_categoria(), "El ID no coincide");
        assertEquals(categoriaFalsa.getNombre(), resultado.getNombre(), "El nombre no coincide");
        assertEquals(categoriaFalsa.getDescripcion(), resultado.getDescripcion(), "La descripción no coincide");

        verify(categoriaRepository, times(1)).save(categoriaFalsa);

    }

    @Test
    void testActualizar_Exitoso() {

        Integer idSimulado = 7;

        Categoria categoriaExistente = new Categoria();
        categoriaExistente.setId_categoria(idSimulado);
        categoriaExistente.setNombre("Skin");
        categoriaExistente.setDescripcion("Categoría de skins para videojuegos");

        CategoriaDTO categoriaDTO = new CategoriaDTO();
        categoriaDTO.setNombre("Coleccionable");
        categoriaDTO.setDescripcion("Categoría actualizada con objetos coleccionables");

        when(categoriaRepository.findById(idSimulado)).thenReturn(Optional.of(categoriaExistente));
        when(categoriaRepository.save(categoriaExistente)).thenReturn(categoriaExistente);

        CategoriaDTO resultado = categoriaService.actualizar(idSimulado, categoriaDTO);

        assertNotNull(resultado, "El DTO actualizado no debe ser nulo");
        assertEquals(idSimulado, resultado.getId_categoria(), "El ID no coincide");
        assertEquals("Coleccionable", resultado.getNombre(), "El nombre actualizado no coincide");
        assertEquals("Categoría actualizada con DataFaker", resultado.getDescripcion(), "La descripción actualizada no coincide");

        verify(categoriaRepository, times(1)).findById(idSimulado);
        verify(categoriaRepository, times(1)).save(categoriaExistente);

    }

    @Test
    void testActualizar_NoEncontrado() {

        Integer idSimulado = 999;

        CategoriaDTO categoriaDTO = new CategoriaDTO();
        categoriaDTO.setNombre("Coleccionable");
        categoriaDTO.setDescripcion("Categoría de objetos coleccionables");

        when(categoriaRepository.findById(idSimulado)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> categoriaService.actualizar(idSimulado, categoriaDTO));

        assertEquals("Categoría no encontrada", exception.getMessage(), "El mensaje de la excepción no coincide");

        verify(categoriaRepository, times(1)).findById(idSimulado);

    }

    @Test
    void testEliminar_Exitoso() {

        Integer idSimulado = 7;

        Categoria categoriaFalsa = new Categoria();
        categoriaFalsa.setId_categoria(idSimulado);
        categoriaFalsa.setNombre("Mod");
        categoriaFalsa.setDescripcion("Categoría de modificaciones para ítems");

        when(categoriaRepository.findById(idSimulado)).thenReturn(Optional.of(categoriaFalsa));

        String resultado = categoriaService.eliminar(idSimulado);

        assertEquals("Categoría eliminada exitosamente", resultado, "El mensaje de eliminación no coincide");

        verify(categoriaRepository, times(1)).findById(idSimulado);
        verify(categoriaRepository, times(1)).delete(categoriaFalsa);

    }

    @Test
    void testEliminar_NoEncontrado() {

        Integer idSimulado = 999;

        when(categoriaRepository.findById(idSimulado)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> categoriaService.eliminar(idSimulado));

        assertEquals("Categoría no encontrada", exception.getMessage(), "El mensaje de la excepción no coincide");

        verify(categoriaRepository, times(1)).findById(idSimulado);
        
    }

}
