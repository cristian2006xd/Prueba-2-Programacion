package com.itsqmet.service;

import com.itsqmet.entity.Usuario;
import com.itsqmet.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder; // Inyecta el bean BCrypt definido en SecurityConfig

    public void registrarUsuario(Usuario usuario) {
        // Cifrar la contraseña antes de guardar (Requisito 6)
        String passwordCifrada = passwordEncoder.encode(usuario.getPassword());
        usuario.setPassword(passwordCifrada);

        // Guardar en la tabla 'usuarios' (Requisito 5)
        usuarioRepository.save(usuario);
    }
}