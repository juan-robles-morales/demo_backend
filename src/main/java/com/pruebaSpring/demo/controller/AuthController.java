package com.pruebaSpring.demo.controller;

import com.pruebaSpring.demo.entity.Usuario;
import com.pruebaSpring.demo.repository.UserRepository;
import com.pruebaSpring.demo.services.JwtService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.Duration;
import java.util.Map;

public class AuthController {
    public record Credentials(String username, String password) {}

    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final JwtService jwt;

    public AuthController(UserRepository users, PasswordEncoder encoder, JwtService jwt) {
        this.users = users;
        this.encoder = encoder;
        this.jwt = jwt;
    }

    @PostMapping("/auth/register")
    public ResponseEntity<?> register(@RequestBody Credentials c) {
        if (users.findByUsername(c.username()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", "usuario ya existe"));
        }
        Usuario u = new Usuario();
        u.setUsername(c.username());
        u.setPassword(encoder.encode(c.password()));
        users.save(u);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("id", u.getIdUsuario(), "username", u.getUsername()));
    }

    @PostMapping("/auth/login")
    public ResponseEntity<?> login(@RequestBody Credentials c) {
        Usuario u = users.findByUsername(c.username()).orElse(null);
        if (u == null || !encoder.matches(c.password(), u.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "credenciales invalidas"));
        }
        String token = jwt.generate(u.getUsername());

        ResponseCookie cookie = ResponseCookie.from("token", token)
                .httpOnly(false)
                .secure(false)            // true en produccion (HTTPS)
                .path("/")
                .maxAge(Duration.ofMillis(jwt.getExpirationMs()))
                .sameSite("Lax")
                .build();

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body(Map.of("token", token));
    }
}
