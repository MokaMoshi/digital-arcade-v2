package com.digitalarcadev2.ms_usuarios.service;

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

import com.digitalarcadev2.ms_usuarios.DTO.RolDTO;
import com.digitalarcadev2.ms_usuarios.model.Rol;
import com.digitalarcadev2.ms_usuarios.repository.RolRepository;

@ExtendWith(MockitoExtension.class)
class RolServiceTest {

    @Mock
    private RolRepository rolRepository;

    @InjectMocks
    private RolService rolService;

    private final Faker faker = new Faker();

    @Test
    void testObtenerTodos_Exitoso() {
        Rol rol1 = new Rol();
        rol1.setId_rol(1);
        rol1.setNombre("Administrador");
        rol1.setDescripcion(faker.lorem().sentence());

        Rol rol2 = new Rol();
        rol2.setId_rol(2);
        rol2.setNombre("Comprador");
        rol2.setDescripcion(faker.lorem().sentence());

        when(rolRepository.findAll()).thenReturn(List.of(rol1, rol2));

        List<RolDTO> resultado = rolService.obtenerTodos();

        assertNotNull(resultado, "El resultado no debe ser nulo");
        assertEquals(2, resultado.size(), "El tamaño de la lista no coincide");
        assertEquals("Administrador", resultado.get(0).getNombre(), "El nombre del primer rol no coincide");

        verify(rolRepository, times(1)).findAll();
    }

    @Test
    void testObtenerTodos_Vacio() {
        when(rolRepository.findAll()).thenReturn(List.of());

        List<RolDTO> resultado = rolService.obtenerTodos();

        assertNotNull(resultado, "El resultado no debe ser nulo");
        assertEquals(0, resultado.size(), "La lista debería estar vacía");

        verify(rolRepository, times(1)).findAll();
    }

    @Test
    void testBuscarPorId_Exitoso() {
        Integer idSimulado = 7;

        Rol rol = new Rol();
        rol.setId_rol(idSimulado);
        rol.setNombre("Vendedor");
        rol.setDescripcion(faker.lorem().sentence());

        when(rolRepository.findById(idSimulado)).thenReturn(Optional.of(rol));

        RolDTO resultado = rolService.buscarPorId(idSimulado);

        assertNotNull(resultado, "El DTO resultante no debe ser nulo");
        assertEquals(idSimulado, resultado.getId_rol(), "El ID no coincide");
        assertEquals("Vendedor", resultado.getNombre(), "El nombre no coincide");

        verify(rolRepository, times(1)).findById(idSimulado);
    }

    @Test
    void testBuscarPorId_NoEncontrado() {
        Integer idSimulado = 999;

        when(rolRepository.findById(idSimulado)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> rolService.buscarPorId(idSimulado));

        assertEquals("Rol no encontrado", exception.getMessage(), "El mensaje de la excepción no coincide");

        verify(rolRepository, times(1)).findById(idSimulado);
    }

    @Test
    void testGuardar_Exitoso() {
        Rol rol = new Rol();
        rol.setId_rol(1);
        rol.setNombre("Administrador");
        rol.setDescripcion(faker.lorem().sentence());

        when(rolRepository.save(rol)).thenReturn(rol);

        RolDTO resultado = rolService.guardar(rol);

        assertNotNull(resultado, "El DTO guardado no debe ser nulo");
        assertEquals(rol.getId_rol(), resultado.getId_rol(), "El ID no coincide");
        assertEquals(rol.getNombre(), resultado.getNombre(), "El nombre no coincide");
        assertEquals(rol.getDescripcion(), resultado.getDescripcion(), "La descripción no coincide");

        verify(rolRepository, times(1)).save(rol);
    }

    @Test
    void testActualizar_Exitoso() {
        Integer idSimulado = 7;

        Rol rol = new Rol();
        rol.setId_rol(idSimulado);
        rol.setNombre("Comprador");
        rol.setDescripcion("Rol original");

        RolDTO dto = new RolDTO();
        dto.setNombre("Vendedor");
        dto.setDescripcion("Rol actualizado");

        when(rolRepository.findById(idSimulado)).thenReturn(Optional.of(rol));
        when(rolRepository.save(rol)).thenReturn(rol);

        RolDTO resultado = rolService.actualizar(idSimulado, dto);

        assertNotNull(resultado, "El DTO actualizado no debe ser nulo");
        assertEquals(idSimulado, resultado.getId_rol(), "El ID no coincide");
        assertEquals("Vendedor", resultado.getNombre(), "El nombre actualizado no coincide");
        assertEquals("Rol actualizado", resultado.getDescripcion(), "La descripción actualizada no coincide");

        verify(rolRepository, times(1)).findById(idSimulado);
        verify(rolRepository, times(1)).save(rol);
    }

    @Test
    void testActualizar_NoEncontrado() {
        Integer idSimulado = 999;

        RolDTO dto = new RolDTO();
        dto.setNombre("Vendedor");
        dto.setDescripcion("Rol actualizado");

        when(rolRepository.findById(idSimulado)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> rolService.actualizar(idSimulado, dto));

        assertEquals("Rol no encontrado", exception.getMessage(), "El mensaje de la excepción no coincide");

        verify(rolRepository, times(1)).findById(idSimulado);
    }

    @Test
    void testEliminar_Exitoso() {
        Integer idSimulado = 7;

        Rol rol = new Rol();
        rol.setId_rol(idSimulado);
        rol.setNombre("Comprador");
        rol.setDescripcion(faker.lorem().sentence());

        when(rolRepository.findById(idSimulado)).thenReturn(Optional.of(rol));

        String resultado = rolService.eliminar(idSimulado);

        assertEquals("Rol eliminado exitosamente", resultado, "El mensaje de eliminación no coincide");

        verify(rolRepository, times(1)).findById(idSimulado);
        verify(rolRepository, times(1)).delete(rol);
    }

    @Test
    void testEliminar_NoEncontrado() {
        Integer idSimulado = 999;

        when(rolRepository.findById(idSimulado)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> rolService.eliminar(idSimulado));

        assertEquals("Rol no encontrado", exception.getMessage(), "El mensaje de la excepción no coincide");

        verify(rolRepository, times(1)).findById(idSimulado);
    }

}
