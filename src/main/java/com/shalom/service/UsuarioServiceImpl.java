package com.shalom.service;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.shalom.entity.Usuario;
import com.shalom.repository.UsuarioRepository;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private UsuarioRepository repoUsuario;

    @Override
    public List<Usuario> listarTodos() {
        return repoUsuario.findAll();
    }

    @Override
    public Usuario obtenerPorId(int id) {
        return repoUsuario.findById(id).orElse(null);
    }

    @Override
    public Usuario registrar(Usuario usuario) {
        usuario.setEstado("Activo");
        usuario.setFechaCreacion(LocalDateTime.now());
        return repoUsuario.save(usuario);
    }

    @Override
    public Usuario actualizar(Usuario usuario) {
        Usuario existente = obtenerPorId(usuario.getIdUsuario());
        if (existente != null) {
            usuario.setFechaCreacion(existente.getFechaCreacion());  
            usuario.setFechaModificacion(LocalDateTime.now());
        }
        return repoUsuario.save(usuario);
    }

    @Override
    public void eliminar(int id) {
        repoUsuario.deleteById(id);
    }

    @Override
    public Usuario buscarPorUsernameYPassword(String username, String password) {
        return repoUsuario.findAll().stream()
                .filter(u -> u.getUsername().equals(username) && u.getPassword().equals(password))
                .findFirst()
                .orElse(null);
    }
}