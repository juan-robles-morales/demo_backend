package com.pruebaSpring.demo.services;

import com.pruebaSpring.demo.dto.PersonalDTO;
import com.pruebaSpring.demo.dto.PersonalResponseDTO;
import com.pruebaSpring.demo.entity.Personal;
import com.pruebaSpring.demo.repository.PersonalRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class PersonalService {
    private final PersonalRepository employees;

    public PersonalService(PersonalRepository employees) {
        this.employees = employees;
    }

    @Transactional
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

    @Transactional
    public List<PersonalResponseDTO> getAll(){
        return employees.findAll()
                .stream()
                .map(this::mapearToDTO)
                .toList();
    }

    private PersonalResponseDTO mapearToDTO(Personal p){
        return new PersonalResponseDTO(
                p.getIdPersonal(),
                p.getNombres(),
                p.getApellidos(),
                p.getCedula(),
                p.getIsCoordinador());
    }


}
