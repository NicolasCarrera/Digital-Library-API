package com.kamina.digitallibrary.controller;

import static com.kamina.digitallibrary.config.OpenApiExamples.BAD_REQUEST;
import static com.kamina.digitallibrary.config.OpenApiExamples.BOOK_REQUEST;
import static com.kamina.digitallibrary.config.OpenApiExamples.BOOK_RESPONSE;
import static com.kamina.digitallibrary.config.OpenApiExamples.BORROW_REQUEST;
import static com.kamina.digitallibrary.config.OpenApiExamples.BORROW_RESPONSE;
import static com.kamina.digitallibrary.config.OpenApiExamples.CONFLICT;
import static com.kamina.digitallibrary.config.OpenApiExamples.NOT_FOUND;

import com.kamina.digitallibrary.dto.BookRequest;
import com.kamina.digitallibrary.dto.BookResponse;
import com.kamina.digitallibrary.dto.BorrowRequest;
import com.kamina.digitallibrary.service.BookManagementService;
import com.kamina.digitallibrary.service.BookService;
import com.kamina.digitallibrary.service.LoanService;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name = "Books", description = "Book CRUD, search, borrow and return endpoints")
public class BookController {

    private final BookService bookService;
    private final BookManagementService bookManagementService;
    private final LoanService loanService;

    @GetMapping
    @Operation(summary = "List books")
    @ApiResponse(responseCode = "200", description = "Books listed")
    public List<BookResponse> findAll() {
        return bookService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get book by id")
    @ApiResponse(responseCode = "200", description = "Book found", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "book-response", value = BOOK_RESPONSE)))
    @ApiResponse(responseCode = "404", description = "Book not found", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "not-found", value = NOT_FOUND)))
    public BookResponse findById(@Parameter(description = "Book id") @PathVariable Integer id) {
        return bookService.findById(id);
    }

    @GetMapping("/search")
    @Operation(summary = "Search books", description = "Example: GET /api/v1/books/search?title=Cien&author=Gabriel&year=1967")
    @ApiResponse(responseCode = "200", description = "Books found", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "books-response", value = "[" + BOOK_RESPONSE + "]")))
    public List<BookResponse> search(
            @Parameter(description = "Title contains") @RequestParam(required = false) String title,
            @Parameter(description = "Author name contains") @RequestParam(required = false) String author,
            @Parameter(description = "Publication year") @RequestParam(required = false) Integer year) {
        return bookService.search(title, author, year);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create book")
    @ApiResponse(responseCode = "201", description = "Book created", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "book-response", value = BOOK_RESPONSE)))
    @ApiResponse(responseCode = "400", description = "Invalid request", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "bad-request", value = BAD_REQUEST)))
    @ApiResponse(responseCode = "404", description = "Author or user not found", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "not-found", value = NOT_FOUND)))
    public BookResponse create(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "book-request", value = BOOK_REQUEST)))
            @Valid @RequestBody BookRequest request) {
        return bookManagementService.create(request);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update book")
    @ApiResponse(responseCode = "200", description = "Book updated", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "book-response", value = BOOK_RESPONSE)))
    @ApiResponse(responseCode = "400", description = "Invalid request", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "bad-request", value = BAD_REQUEST)))
    @ApiResponse(responseCode = "404", description = "Book, author or user not found", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "not-found", value = NOT_FOUND)))
    public BookResponse update(@Parameter(description = "Book id") @PathVariable Integer id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "book-request", value = BOOK_REQUEST)))
            @Valid @RequestBody BookRequest request) {
        return bookManagementService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete book")
    @ApiResponse(responseCode = "204", description = "Book deleted")
    @ApiResponse(responseCode = "404", description = "Book not found")
    public void delete(@Parameter(description = "Book id") @PathVariable Integer id) {
        bookService.delete(id);
    }

    @PostMapping("/{bookId}/borrow")
    @Operation(summary = "Borrow book")
    @ApiResponse(responseCode = "200", description = "Book borrowed", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "borrow-response", value = BORROW_RESPONSE)))
    @ApiResponse(responseCode = "400", description = "Invalid request", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "bad-request", value = BAD_REQUEST)))
    @ApiResponse(responseCode = "404", description = "Book or user not found", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "not-found", value = NOT_FOUND)))
    @ApiResponse(responseCode = "409", description = "Book already borrowed", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "conflict", value = CONFLICT)))
    public BookResponse borrow(@Parameter(description = "Book id") @PathVariable Integer bookId,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "borrow-request", value = BORROW_REQUEST)))
            @Valid @RequestBody BorrowRequest request) {
        return loanService.borrow(bookId, request.userId());
    }

    @PostMapping("/{bookId}/return")
    @Operation(summary = "Return book")
    @ApiResponse(responseCode = "200", description = "Book returned", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "book-response", value = BOOK_RESPONSE)))
    @ApiResponse(responseCode = "404", description = "Book not found", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "not-found", value = NOT_FOUND)))
    @ApiResponse(responseCode = "409", description = "Book is not borrowed", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "conflict", value = CONFLICT)))
    public BookResponse returnBook(@Parameter(description = "Book id") @PathVariable Integer bookId) {
        return loanService.returnBook(bookId);
    }
}
