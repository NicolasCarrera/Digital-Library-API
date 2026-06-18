package com.kamina.digitallibrary.service;

import com.kamina.digitallibrary.dto.BookRequest;
import com.kamina.digitallibrary.dto.BookResponse;
import com.kamina.digitallibrary.entity.Book;
import com.kamina.digitallibrary.exception.NotFoundException;
import com.kamina.digitallibrary.repository.BookRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;

    @Transactional(readOnly = true)
    public List<BookResponse> findAll() {
        return bookRepository.findAll().stream().map(BookResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public BookResponse findById(Integer id) {
        return BookResponse.from(findEntity(id));
    }

    @Transactional(readOnly = true)
    public List<BookResponse> search(String title, String author, Integer year) {
        return bookRepository.search(blankToNull(title), blankToNull(author), year).stream()
                .map(BookResponse::from)
                .toList();
    }

    @Transactional
    public BookResponse create(Book book) {
        return BookResponse.from(bookRepository.save(book));
    }

    @Transactional
    public BookResponse update(Book book, BookRequest request) {
        book.setTitulo(request.titulo());
        book.setAnioPublicacion(request.anioPublicacion());
        return BookResponse.from(book);
    }

    @Transactional
    public void delete(Integer id) {
        bookRepository.delete(findEntity(id));
    }

    @Transactional(readOnly = true)
    public Book findEntity(Integer id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Book not found with id " + id));
    }

    private String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value;
    }
}
