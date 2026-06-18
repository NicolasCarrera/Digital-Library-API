package com.kamina.digitallibrary.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserRequest(
        @NotBlank String nombre,
        @NotBlank @Email String email) {
}
