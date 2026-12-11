package com.pruebaSpring.demo.controller;

import com.pruebaSpring.demo.dto.PersonalDTO;
import com.pruebaSpring.demo.dto.PersonalResponseDTO;
import com.pruebaSpring.demo.repository.PersonalRepository;
import com.pruebaSpring.demo.services.JwtService;
import com.pruebaSpring.demo.services.PersonalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/personal")
public class PersonalController {
    private PersonalRepository employees;
    private JwtService jwt;
    private PersonalService personalService;

    @GetMapping
    public ResponseEntity<List<PersonalResponseDTO>> listarPersonal() {
        return ResponseEntity.ok(personalService.getAll());
    }
}
