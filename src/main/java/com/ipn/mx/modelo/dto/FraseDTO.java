package com.ipn.mx.modelo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Datos que el cliente puede enviar para crear o actualizar una frase.
 * Sustituye a la entidad en los endpoints para no exponer el modelo de la base de datos.
 */
public record FraseDTO(
        @NotBlank(message = "El texto de la frase es obligatorio")
        @Size(max = 500, message = "El texto no puede exceder 500 caracteres")
        String textoFrase,

        @NotBlank(message = "El autor es obligatorio")
        @Size(max = 150, message = "El autor no puede exceder 150 caracteres")
        String autorFrase) {
}
