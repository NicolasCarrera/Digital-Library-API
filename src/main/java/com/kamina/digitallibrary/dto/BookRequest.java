package com.kamina.digitallibrary.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record BookRequest(
        @NotBlank String titulo,
        Integer anioPublicacion,
        @NotNull Integer autorId,
        Integer usuarioPrestadoId) {
}
