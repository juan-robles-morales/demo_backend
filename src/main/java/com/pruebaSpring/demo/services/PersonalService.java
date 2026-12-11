package com.pruebaSpring.demo.services;

import com.pruebaSpring.demo.dto.PersonalDTO;
import com.pruebaSpring.demo.dto.UsuarioDTO;
import com.pruebaSpring.demo.entity.Personal;
import com.pruebaSpring.demo.entity.Usuario;
import com.pruebaSpring.demo.repository.PersonalRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class PersonalService {
    private final PersonalRepository employees;

    public PersonalService(PersonalRepository employees) {
        this.employees = employees;
    }

    public ResponseEntity registrar(PersonalDTO req){
        if (employees.findByCedula(req.cedula()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", "usuario ya existe"));
        }
        Personal per = new Personal();
        per.setCedula(req.cedula());
        per.setApellidos(req.apellidos());
        per.setNombres(req.nombres());

        employees.save(per);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Usuario creado exitosamente");
    }
}
