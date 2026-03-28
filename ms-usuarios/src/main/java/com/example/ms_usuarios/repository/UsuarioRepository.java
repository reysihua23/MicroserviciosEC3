package com.example.ms_usuarios.repository;

import com.example.ms_usuarios.model.Usuario;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class UsuarioRepository {
    private final ConcurrentHashMap<Long, Usuario> usuarios = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public Optional<Usuario> findByUsername(String username) {
        return usuarios.values().stream()
                .filter(u -> u.getUsername().equals(username))
                .findFirst();
    }

    public List<Usuario> findAll() {
        return new ArrayList<>(usuarios.values());
    }

    public Usuario save(Usuario usuario) {
        if (usuario.getId() == null) {
            usuario.setId(idGenerator.getAndIncrement());
        }
        usuarios.put(usuario.getId(), usuario);
        return usuario;
    }

    public boolean existsByUsername(String username) {
        return usuarios.values().stream()
                .anyMatch(u -> u.getUsername().equals(username));
    }
}