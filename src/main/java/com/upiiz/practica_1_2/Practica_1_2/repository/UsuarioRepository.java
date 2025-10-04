package com.upiiz.practica_1_2.Practica_1_2.repository;

import com.upiiz.practica_1_2.Practica_1_2.model.Usuario;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class UsuarioRepository {
    // Usamos una lista estática para que actúe como nuestra "base de datos" en memoria
    private static final List<Usuario> usuarios = new ArrayList<>();
    // Un generador de IDs para simular el AUTO_INCREMENT
    private static final AtomicLong counter = new AtomicLong();

    // Bloque estático para agregar un usuario de prueba al iniciar
    static {
        usuarios.add(new Usuario(counter.incrementAndGet(), "Usuario Prueba", "test@test.com", "123"));
    }

    public Usuario save(Usuario usuario) {
        if (usuario.getId() == null) {
            usuario.setId(counter.incrementAndGet());
        }
        usuarios.removeIf(u -> u.getId().equals(usuario.getId()));
        usuarios.add(usuario);
        return usuario;
    }

    public Optional<Usuario> findByCorreo(String correo) {
        return usuarios.stream()
                .filter(usuario -> usuario.getCorreo().equalsIgnoreCase(correo))
                .findFirst();
    }
}