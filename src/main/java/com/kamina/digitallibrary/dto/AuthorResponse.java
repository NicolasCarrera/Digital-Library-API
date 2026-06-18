package com.kamina.digitallibrary.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.kamina.digitallibrary.entity.Author;
import java.time.LocalDate;

public record AuthorResponse(
        Integer id,
        String nombre,
        @JsonFormat(pattern = "dd/MM/yyyy") LocalDate fechaNacimiento) {

    public static AuthorResponse from(Author author) {
        return new AuthorResponse(author.getId(), author.getNombre(), author.getFechaNacimiento());
    }
}
