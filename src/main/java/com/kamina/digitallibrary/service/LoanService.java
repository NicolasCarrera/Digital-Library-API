package com.kamina.digitallibrary.service;

import com.kamina.digitallibrary.dto.BookResponse;
import com.kamina.digitallibrary.entity.Book;
import com.kamina.digitallibrary.exception.ConflictException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class LoanService {

    private final BookService bookService;
    private final UserService userService;

    @Transactional
    public BookResponse borrow(Integer bookId, Integer userId) {
        Book book = bookService.findEntity(bookId);
        if (book.getUsuarioPrestado() != null) {
            throw new ConflictException("Book already borrowed with id " + bookId);
        }
        book.setUsuarioPrestado(userService.findEntity(userId));
        return BookResponse.from(book);
    }

    @Transactional
    public BookResponse returnBook(Integer bookId) {
        Book book = bookService.findEntity(bookId);
        if (book.getUsuarioPrestado() == null) {
            throw new ConflictException("Book is not borrowed with id " + bookId);
        }
        book.setUsuarioPrestado(null);
        return BookResponse.from(book);
    }
}
