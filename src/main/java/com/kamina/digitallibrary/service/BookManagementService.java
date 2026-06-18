package com.kamina.digitallibrary.service;

import com.kamina.digitallibrary.dto.BookRequest;
import com.kamina.digitallibrary.dto.BookResponse;
import com.kamina.digitallibrary.entity.Book;
import com.kamina.digitallibrary.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class BookManagementService {

    private final BookService bookService;
    private final AuthorService authorService;
    private final UserService userService;

    @Transactional
    public BookResponse create(BookRequest request) {
        Book book = new Book();
        applyRequest(book, request);
        return bookService.create(book);
    }

    @Transactional
    public BookResponse update(Integer id, BookRequest request) {
        Book book = bookService.findEntity(id);
        applyRequest(book, request);
        return bookService.update(book, request);
    }

    private void applyRequest(Book book, BookRequest request) {
        book.setTitulo(request.titulo());
        book.setAnioPublicacion(request.anioPublicacion());
        book.setAutor(authorService.findEntity(request.autorId()));
        User borrowedUser = request.usuarioPrestadoId() == null ? null : userService.findEntity(request.usuarioPrestadoId());
        book.setUsuarioPrestado(borrowedUser);
    }
}
