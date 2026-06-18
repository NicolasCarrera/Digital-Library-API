package com.kamina.digitallibrary.dto;

import com.kamina.digitallibrary.entity.Book;

public record BookResponse(
        Integer id,
        String titulo,
        Integer anioPublicacion,
        Integer autorId,
        String autorNombre,
        Integer usuarioPrestadoId,
        String usuarioPrestadoNombre,
        boolean disponible) {

    public static BookResponse from(Book book) {
        var user = book.getUsuarioPrestado();
        return new BookResponse(
                book.getId(),
                book.getTitulo(),
                book.getAnioPublicacion(),
                book.getAutor().getId(),
                book.getAutor().getNombre(),
                user == null ? null : user.getId(),
                user == null ? null : user.getNombre(),
                user == null);
    }
}
