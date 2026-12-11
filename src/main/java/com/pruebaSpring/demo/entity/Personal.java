package com.pruebaSpring.demo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@ToString
public class Personal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idPersonal;

    @Column(unique = true)
    private String cedula;
    private String nombres;
    private String apellidos;
    private Boolean isCoordinador;

    @OneToOne
    @JoinColumn(unique = true)
    @Enumerated(EnumType.STRING)
    private Usuario usuario;

    @OneToMany(mappedBy = "personal", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProyectoPersonal> asignaciones = new ArrayList<>();
}
