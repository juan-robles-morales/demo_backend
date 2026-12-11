package com.pruebaSpring.demo.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UsuarioDTO(
        @NotBlank(message = "El usuario obligatorios")
        @Size(max = 100)
        String username,

        @NotBlank(message = "La contrasenia es obligatorio")
        @Size(max = 100)
        String password,

        String nombres,
        String apellidos,
        String cedula
) {}
