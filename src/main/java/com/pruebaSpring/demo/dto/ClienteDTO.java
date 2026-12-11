package com.pruebaSpring.demo.dto;

import jakarta.validation.constraints.NotBlank;

public record ClienteDTO (
        @NotBlank(message= "El nombre del clienteb es obligatorio" )
        String nombre
){}
