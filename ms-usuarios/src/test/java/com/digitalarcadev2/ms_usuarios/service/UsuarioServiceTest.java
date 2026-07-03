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

import com.digitalarcadev2.ms_usuarios.DTO.UsuarioDTO;
import com.digitalarcadev2.ms_usuarios.model.Rol;
import com.digitalarcadev2.ms_usuarios.model.Usuario;
import com.digitalarcadev2.ms_usuarios.repository.UsuarioRepository;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private RolService rolService;

    @InjectMocks
    private UsuarioService usuarioService;

    private final Faker faker = new Faker();

    @Test
    void testObtenerTodos_Exitoso() {
        
        Rol rol1 = new Rol();
        rol1.setId_rol(1);

        Usuario usuario1 = new Usuario();
        usuario1.setId_usuario(1);
        usuario1.setNombre("Lucas");
        usuario1.setCorreo(faker.internet().emailAddress());
        usuario1.setContrasena("12345678");
        usuario1.setNombre_usuario("LucasR");
        usuario1.setEstado("Activo");
        usuario1.setRol(rol1);

        Rol rol2 = new Rol();
        rol2.setId_rol(2);

        Usuario usuario2 = new Usuario();
        usuario2.setId_usuario(2);
        usuario2.setNombre("Valentina");
        usuario2.setCorreo(faker.internet().emailAddress());
        usuario2.setContrasena("87654321");
        usuario2.setNombre_usuario("ValeR");
        usuario2.setEstado("Activo");
        usuario2.setRol(rol2);

        when(usuarioRepository.findAll()).thenReturn(List.of(usuario1, usuario2));

        List<UsuarioDTO> resultado = usuarioService.obtenerTodos();

        assertNotNull(resultado, "El resultado no debe ser nulo");
        assertEquals(2, resultado.size(), "El tamaño de la lista no coincide");
        assertEquals("Lucas", resultado.get(0).getNombre(), "El nombre del primer usuario no coincide");
        assertEquals(1, resultado.get(0).getId_rol_fk(), "El ID del primer rol no coincide");

        verify(usuarioRepository, times(1)).findAll();

    }

    @Test
    void testObtenerTodos_Vacio() {

        when(usuarioRepository.findAll()).thenReturn(List.of());

        List<UsuarioDTO> resultado = usuarioService.obtenerTodos();

        assertNotNull(resultado, "El resultado no debe ser nulo");
        assertEquals(0, resultado.size(), "La lista debería estar vacía");

        verify(usuarioRepository, times(1)).findAll();

    }

    @Test
    void testBuscarPorId_Exitoso() {

        Integer idSimulado = 7;

        Rol rol = new Rol();
        rol.setId_rol(1);

        Usuario usuario = new Usuario();
        usuario.setId_usuario(idSimulado);
        usuario.setNombre("Lucas");
        usuario.setCorreo("lucas@test.cl");
        usuario.setContrasena("12345678");
        usuario.setNombre_usuario("LucasR");
        usuario.setEstado("Activo");
        usuario.setRol(rol);

        when(usuarioRepository.findById(idSimulado)).thenReturn(Optional.of(usuario));

        UsuarioDTO resultado = usuarioService.buscarPorId(idSimulado);

        assertNotNull(resultado, "El DTO resultante no debe ser nulo");
        assertEquals(idSimulado, resultado.getId_usuario(), "El ID no coincide");
        assertEquals("Lucas", resultado.getNombre(), "El nombre no coincide");
        assertEquals("LucasR", resultado.getNombre_usuario(), "El nombre de usuario no coincide");
        assertEquals(1, resultado.getId_rol_fk(), "El rol no coincide");

        verify(usuarioRepository, times(1)).findById(idSimulado);

    }

    @Test
    void testBuscarPorId_NoEncontrado() {

        Integer idSimulado = 999;

        when(usuarioRepository.findById(idSimulado)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> usuarioService.buscarPorId(idSimulado));

        assertEquals("Usuario no encontrado", exception.getMessage(), "El mensaje de la excepción no coincide");

        verify(usuarioRepository, times(1)).findById(idSimulado);

    }

    @Test
    void testGuardar_Exitoso() {

        Rol rol = new Rol();
        rol.setId_rol(1);

        Usuario usuario = new Usuario();
        usuario.setId_usuario(1);
        usuario.setNombre("Camila");
        usuario.setCorreo(faker.internet().emailAddress());
        usuario.setContrasena("12345678");
        usuario.setNombre_usuario("CamiG");
        usuario.setEstado("Activo");
        usuario.setRol(rol);

        when(usuarioRepository.save(usuario)).thenReturn(usuario);

        UsuarioDTO resultado = usuarioService.guardar(usuario);

        assertNotNull(resultado, "El DTO guardado no debe ser nulo");
        assertEquals(usuario.getId_usuario(), resultado.getId_usuario(), "El ID no coincide");
        assertEquals(usuario.getNombre(), resultado.getNombre(), "El nombre no coincide");
        assertEquals(usuario.getNombre_usuario(), resultado.getNombre_usuario(), "El nombre de usuario no coincide");
        assertEquals(1, resultado.getId_rol_fk(), "El rol no coincide");

        verify(usuarioRepository, times(1)).save(usuario);

    }

    @Test
    void testActualizar_Exitoso() {

        Integer idSimulado = 7;

        Rol rolOriginal = new Rol();
        rolOriginal.setId_rol(1);

        Usuario usuario = new Usuario();
        usuario.setId_usuario(idSimulado);
        usuario.setNombre("Lucas");
        usuario.setCorreo("lucas@test.cl");
        usuario.setContrasena("12345678");
        usuario.setNombre_usuario("LucasR");
        usuario.setEstado("Activo");
        usuario.setRol(rolOriginal);

        Rol rolActualizado = new Rol();
        rolActualizado.setId_rol(2);

        UsuarioDTO dto = new UsuarioDTO();
        dto.setNombre("Valentina");
        dto.setCorreo("vale@test.cl");
        dto.setContrasena("87654321");
        dto.setNombre_usuario("ValeR");
        dto.setEstado("Activo");
        dto.setId_rol_fk(2);

        when(usuarioRepository.findById(idSimulado)).thenReturn(Optional.of(usuario));
        when(rolService.buscarEntidadPorId(2)).thenReturn(rolActualizado);
        when(usuarioRepository.save(usuario)).thenReturn(usuario);

        UsuarioDTO resultado = usuarioService.actualizar(idSimulado, dto);

        assertNotNull(resultado, "El DTO actualizado no debe ser nulo");
        assertEquals(idSimulado, resultado.getId_usuario(), "El ID no coincide");
        assertEquals("Valentina", resultado.getNombre(), "El nombre actualizado no coincide");
        assertEquals("vale@test.cl", resultado.getCorreo(), "El correo actualizado no coincide");
        assertEquals("ValeR", resultado.getNombre_usuario(), "El nombre de usuario actualizado no coincide");
        assertEquals(2, resultado.getId_rol_fk(), "El rol actualizado no coincide");

        verify(usuarioRepository, times(1)).findById(idSimulado);
        verify(rolService, times(1)).buscarEntidadPorId(2);
        verify(usuarioRepository, times(1)).save(usuario);

    }

    @Test
    void testActualizar_NoEncontrado() {

        Integer idSimulado = 999;

        UsuarioDTO dto = new UsuarioDTO();
        dto.setNombre("Valentina");
        dto.setId_rol_fk(2);

        when(usuarioRepository.findById(idSimulado)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> usuarioService.actualizar(idSimulado, dto));

        assertEquals("Usuario no encontrado", exception.getMessage(), "El mensaje de la excepción no coincide");

        verify(usuarioRepository, times(1)).findById(idSimulado);

    }

    @Test
    void testEliminar_Exitoso() {

        Integer idSimulado = 7;

        Usuario usuario = new Usuario();
        usuario.setId_usuario(idSimulado);
        usuario.setNombre("Lucas");

        when(usuarioRepository.findById(idSimulado)).thenReturn(Optional.of(usuario));

        String resultado = usuarioService.eliminar(idSimulado);

        assertEquals("Usuario eliminado exitosamente", resultado, "El mensaje de eliminación no coincide");

        verify(usuarioRepository, times(1)).findById(idSimulado);
        verify(usuarioRepository, times(1)).delete(usuario);

    }

    @Test
    void testEliminar_NoEncontrado() {

        Integer idSimulado = 999;

        when(usuarioRepository.findById(idSimulado)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> usuarioService.eliminar(idSimulado));

        assertEquals("Usuario no encontrado", exception.getMessage(), "El mensaje de la excepción no coincide");

        verify(usuarioRepository, times(1)).findById(idSimulado);

    }

}
