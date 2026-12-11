package com.pruebaSpring.demo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@ToString
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idUsuario;
    @Column(unique=true , nullable = false)
    private String username;
    @Column(nullable = false)
    private String password;
    private Rol Rol;
}
