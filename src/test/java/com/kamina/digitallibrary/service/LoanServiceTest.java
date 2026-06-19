package com.kamina.digitallibrary.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.kamina.digitallibrary.entity.Author;
import com.kamina.digitallibrary.entity.Book;
import com.kamina.digitallibrary.entity.User;
import com.kamina.digitallibrary.exception.ConflictException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class LoanServiceTest {

    @Mock
    private BookService bookService;

    @Mock
    private UserService userService;

    @InjectMocks
    private LoanService loanService;

    @Test
    void borrowAssignsUserWhenBookAvailable() {
        Book book = book(10, null);
        User user = user(20);
        when(bookService.findEntity(10)).thenReturn(book);
        when(userService.findEntity(20)).thenReturn(user);

        var response = loanService.borrow(10, 20);

        assertThat(book.getUsuarioPrestado()).isEqualTo(user);
        assertThat(response.disponible()).isFalse();
        assertThat(response.usuarioPrestadoId()).isEqualTo(20);
        verify(bookService).findEntity(10);
        verify(userService).findEntity(20);
    }

    @Test
    void borrowThrowsConflictWhenBookAlreadyBorrowed() {
        Book book = book(10, user(20));
        when(bookService.findEntity(10)).thenReturn(book);

        assertThatThrownBy(() -> loanService.borrow(10, 30))
                .isInstanceOf(ConflictException.class)
                .hasMessage("Book already borrowed with id 10");
    }

    @Test
    void returnBookClearsBorrowedUser() {
        Book book = book(10, user(20));
        when(bookService.findEntity(10)).thenReturn(book);

        var response = loanService.returnBook(10);

        assertThat(book.getUsuarioPrestado()).isNull();
        assertThat(response.disponible()).isTrue();
        assertThat(response.usuarioPrestadoId()).isNull();
    }

    @Test
    void returnBookThrowsConflictWhenBookIsAvailable() {
        Book book = book(10, null);
        when(bookService.findEntity(10)).thenReturn(book);

        assertThatThrownBy(() -> loanService.returnBook(10))
                .isInstanceOf(ConflictException.class)
                .hasMessage("Book is not borrowed with id 10");
    }

    private Book book(Integer id, User borrowedUser) {
        Author author = new Author();
        author.setId(1);
        author.setNombre("Author");

        Book book = new Book();
        book.setId(id);
        book.setTitulo("Book");
        book.setAnioPublicacion(2024);
        book.setAutor(author);
        book.setUsuarioPrestado(borrowedUser);
        return book;
    }

    private User user(Integer id) {
        User user = new User();
        user.setId(id);
        user.setNombre("User");
        user.setEmail("user" + id + "@example.com");
        return user;
    }
}
