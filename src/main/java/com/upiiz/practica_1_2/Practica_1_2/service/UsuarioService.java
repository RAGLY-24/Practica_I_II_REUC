package com.upiiz.practica_1_2.Practica_1_2.service;

import com.upiiz.practica_1_2.Practica_1_2.model.Usuario;
import com.upiiz.practica_1_2.Practica_1_2.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Usuario registrar(Usuario usuario) {
        // Podríamos agregar validación, como verificar si el correo ya existe
        return usuarioRepository.save(usuario);
    }

    public Optional<Usuario> login(String correo, String password) {
        Optional<Usuario> usuarioOptional = usuarioRepository.findByCorreo(correo);
        if (usuarioOptional.isPresent() && usuarioOptional.get().getPassword().equals(password)) {
            return usuarioOptional;
        }
        return Optional.empty();
    }
}