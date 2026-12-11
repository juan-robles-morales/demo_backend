package com.pruebaSpring.demo.services;

import com.pruebaSpring.demo.dto.UsuarioDTO;
import com.pruebaSpring.demo.entity.Usuario;
import com.pruebaSpring.demo.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class UsuarioService {
    private final UserRepository users;
    private final PasswordEncoder encoder;

    public UsuarioService(UserRepository users, PasswordEncoder encoder) {
        this.users = users;
        this.encoder = encoder;
    }

    @Transactional
    public ResponseEntity registrar(UsuarioDTO c){
        if (users.findByUsername(c.username()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", "usuario ya existe"));
        }
        Usuario u = new Usuario();
        u.setUsername(c.username());
        u.setPassword(encoder.encode(c.password()));

        users.save(u);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Usuario creado exitosamente");
    }
}
