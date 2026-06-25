package integrado.prog2.services;

import integrado.prog2.entities.Usuario;
import integrado.prog2.exception.EntidadNoEncontradaException;
import integrado.prog2.exception.ReglaNegocioException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioService {
    // Lista en memoria que actúa como persistencia temporal de usuarios
    private final List<Usuario> usuarios = new ArrayList<>();
    private long ultimoId = 0; // Simulador de secuencia auto-incremental

    // CREATE: Guarda un usuario validando que el correo sea único
    public Usuario crear(Usuario usuario) throws ReglaNegocioException {
        if (usuario.getMail() == null || usuario.getMail().trim().isEmpty()) {
            throw new ReglaNegocioException("El correo electrónico no puede estar vacío."); 
        }
        
        // Regla: Recorrer la colección para asegurar que el mail sea único
        for (Usuario u : usuarios) {
            if (!u.isEliminado() && u.getMail().equalsIgnoreCase(usuario.getMail())) {
                throw new ReglaNegocioException("Error: Ya existe un usuario activo con el correo: " + usuario.getMail()); 
            }
        }
        
        ultimoId++;
        usuario.setId(ultimoId); // Asigna ID único autogenerado
        usuarios.add(usuario);
        return usuario;
    }

    // READ: Lista únicamente usuarios activos (no eliminados lógicamente)
    public List<Usuario> listarActivos() {
        List<Usuario> activos = new ArrayList<>();
        for (Usuario u : usuarios) {
            if (!u.isEliminado()) { // Filtro para ocultar bajas lógicas
                activos.add(u);
            }
        }
        return activos;
    }

    // READ BY ID: Busca un usuario o lanza excepción si no existe
    public Usuario buscarPorId(Long id) throws EntidadNoEncontradaException {
        for (Usuario u : usuarios) {
            if (u.getId().equals(id) && !u.isEliminado()) {
                return u;
            }
        }
        throw new EntidadNoEncontradaException("Usuario con ID " + id + " no encontrado o dado de baja.");
    }

    // UPDATE: Modifica los datos controlando nuevamente la unicidad del mail
    public void editar(Long id, Usuario datosNuevos) throws EntidadNoEncontradaException, ReglaNegocioException {
        Usuario usuarioExistente = buscarPorId(id); // Si no existe, este método ya lanza la excepción
        
        // Validar unicidad de email si es que se modificó
        if (!usuarioExistente.getMail().equalsIgnoreCase(datosNuevos.getMail())) {
            for (Usuario u : usuarios) {
                if (!u.isEliminado() && u.getMail().equalsIgnoreCase(datosNuevos.getMail())) {
                    throw new ReglaNegocioException("No se puede actualizar: El correo " + datosNuevos.getMail() + " ya está en uso."); 
                }
            }
            usuarioExistente.setMail(datosNuevos.getMail());
        }
        
        usuarioExistente.setNombre(datosNuevos.getNombre());
        usuarioExistente.setApellido(datosNuevos.getApellido());
        usuarioExistente.setCelular(datosNuevos.getCelular());
        usuarioExistente.setContraseña(datosNuevos.getContraseña());
        usuarioExistente.setRol(datosNuevos.getRol());
    }

    // DELETE: Soft Delete (Baja lógica exigida en las pautas)
    public void eliminarLogico(Long id) throws EntidadNoEncontradaException {
        Usuario usuario = buscarPorId(id);
        usuario.setEliminado(true); // Se apaga la bandera en lugar de borrarlo físicamente del ArrayList 
    }
}