package com.pruebaSpring.demo.controller;

import com.pruebaSpring.demo.dto.PersonalDTO;
import com.pruebaSpring.demo.repository.PersonalRepository;
import com.pruebaSpring.demo.services.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class PersonalController {
    private PersonalRepository employees;
    private JwtService jwt;

    @GetMapping
    public ResponseEntity<List<PersonalDTO>> listarPersonal() {
        return ResponseEntity.ok(personalService.listarTodo());
    }
}
