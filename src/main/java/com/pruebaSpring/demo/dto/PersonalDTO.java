package com.pruebaSpring.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PersonalDTO (
        @NotBlank(message = "El nombre es obligatorios")
        @Size(max = 100)
        String nombres,
        @NotBlank(message = "Los apellidos son obligatorios")
        @Size(max = 100)
        String apellidos,
        @NotBlank(message = "Los apellidos son obligatorios")
        @Size(min = 10,max = 10, message ="la cedula debe ser 10 digitos")
        String cedula,

        boolean isCoordinador
){}
