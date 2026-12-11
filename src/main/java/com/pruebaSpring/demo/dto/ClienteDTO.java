package com.pruebaSpring.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ClienteDTO (
        @NotBlank(message= "El nombre del clienteb es obligatorio" )
        @NotNull(message = "Ingrese un nombre valido")
        String nombre
){}
