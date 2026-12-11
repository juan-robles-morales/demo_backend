package com.pruebaSpring.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PersonalResponseDTO(
        int idPersonal,
        String nombres,
        String apellidos,
        String cedula,
        boolean isCoordinador
) {
}
