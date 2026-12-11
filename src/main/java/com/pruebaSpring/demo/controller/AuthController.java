package com.pruebaSpring.demo.controller;

import com.pruebaSpring.demo.dto.PersonalDTO;
import com.pruebaSpring.demo.dto.UsuarioDTO;
import com.pruebaSpring.demo.entity.Usuario;
import com.pruebaSpring.demo.repository.PersonalRepository;
import com.pruebaSpring.demo.repository.UserRepository;
import com.pruebaSpring.demo.services.UsuarioService;
import com.pruebaSpring.demo.services.JwtService;
import com.pruebaSpring.demo.services.PersonalService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.Duration;
import java.util.Map;

@RestController
public class AuthController {
    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final JwtService jwt;
    private final UsuarioService usuarioService;
    private final PersonalService personalService;

    public AuthController(UserRepository users, PasswordEncoder encoder, JwtService jwt, UsuarioService usuarioService, PersonalService personalService) {
        this.users = users;
        this.encoder = encoder;
        this.jwt = jwt;
        this.usuarioService = usuarioService;
        this.personalService = personalService;
    }

    @PostMapping("/auth/register")
    public ResponseEntity<?> register(@RequestBody UsuarioDTO c) {

        usuarioService.registrar(c);
        personalService.registrar(new PersonalDTO(c.nombres(),c.apellidos(), c.cedula(),false));

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Usuario creado exitosamente");
    }

    @PostMapping("/auth/login")
    public ResponseEntity<?> login(@RequestBody UsuarioDTO c) {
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
