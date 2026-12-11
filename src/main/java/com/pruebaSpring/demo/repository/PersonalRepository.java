package com.pruebaSpring.demo.repository;

import com.pruebaSpring.demo.entity.Personal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PersonalRepository extends JpaRepository<Personal, Long> {
    Optional<Personal> findByIdPersonal( int idPersonal);
    Optional<Personal> findByCedula(String cedula);
}
