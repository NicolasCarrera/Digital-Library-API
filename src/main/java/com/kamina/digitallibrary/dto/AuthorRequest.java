package com.kamina.digitallibrary.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

public record AuthorRequest(
        @NotBlank String nombre,
        @JsonFormat(pattern = "dd/MM/yyyy") LocalDate fechaNacimiento) {
}
