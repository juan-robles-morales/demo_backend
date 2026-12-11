package com.pruebaSpring.demo.dto;

import com.pruebaSpring.demo.entity.Cliente;

public record ProyectoDTO(
    String nombre,
    Cliente cliente

) {
}
