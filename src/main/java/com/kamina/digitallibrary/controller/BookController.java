package com.kamina.digitallibrary.controller;

import com.kamina.digitallibrary.dto.BookRequest;
import com.kamina.digitallibrary.dto.BookResponse;
import com.kamina.digitallibrary.dto.BorrowRequest;
import com.kamina.digitallibrary.service.BookManagementService;
import com.kamina.digitallibrary.service.BookService;
import com.kamina.digitallibrary.service.LoanService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;
    private final BookManagementService bookManagementService;
    private final LoanService loanService;

    @GetMapping
    public List<BookResponse> findAll() {
        return bookService.findAll();
    }

    @GetMapping("/{id}")
    public BookResponse findById(@PathVariable Integer id) {
        return bookService.findById(id);
    }

    @GetMapping("/search")
    public List<BookResponse> search(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author,
            @RequestParam(required = false) Integer year) {
        return bookService.search(title, author, year);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookResponse create(@Valid @RequestBody BookRequest request) {
        return bookManagementService.create(request);
    }

    @PutMapping("/{id}")
    public BookResponse update(@PathVariable Integer id, @Valid @RequestBody BookRequest request) {
        return bookManagementService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        bookService.delete(id);
    }

    @PostMapping("/{bookId}/borrow")
    public BookResponse borrow(@PathVariable Integer bookId, @Valid @RequestBody BorrowRequest request) {
        return loanService.borrow(bookId, request.userId());
    }

    @PostMapping("/{bookId}/return")
    public BookResponse returnBook(@PathVariable Integer bookId) {
        return loanService.returnBook(bookId);
    }
}
