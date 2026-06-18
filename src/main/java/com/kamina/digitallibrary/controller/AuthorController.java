package com.kamina.digitallibrary.controller;

import com.kamina.digitallibrary.dto.AuthorRequest;
import com.kamina.digitallibrary.dto.AuthorResponse;
import com.kamina.digitallibrary.service.AuthorService;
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
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/authors")
@RequiredArgsConstructor
@Tag(name = "Authors", description = "Author CRUD endpoints")
public class AuthorController {

    private final AuthorService authorService;

    @GetMapping
    @Operation(summary = "List authors")
    @ApiResponse(responseCode = "200", description = "Authors listed")
    public List<AuthorResponse> findAll() {
        return authorService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get author by id")
    @ApiResponse(responseCode = "200", description = "Author found")
    @ApiResponse(responseCode = "404", description = "Author not found")
    public AuthorResponse findById(@Parameter(description = "Author id") @PathVariable Integer id) {
        return authorService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create author", description = "fechaNacimiento accepts dd/MM/yyyy")
    @ApiResponse(responseCode = "201", description = "Author created")
    @ApiResponse(responseCode = "400", description = "Invalid request")
    public AuthorResponse create(@Valid @RequestBody AuthorRequest request) {
        return authorService.create(request);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update author", description = "fechaNacimiento accepts dd/MM/yyyy")
    @ApiResponse(responseCode = "200", description = "Author updated")
    @ApiResponse(responseCode = "400", description = "Invalid request")
    @ApiResponse(responseCode = "404", description = "Author not found")
    public AuthorResponse update(@Parameter(description = "Author id") @PathVariable Integer id,
            @Valid @RequestBody AuthorRequest request) {
        return authorService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete author")
    @ApiResponse(responseCode = "204", description = "Author deleted")
    @ApiResponse(responseCode = "404", description = "Author not found")
    @ApiResponse(responseCode = "409", description = "Author referenced by books")
    public void delete(@Parameter(description = "Author id") @PathVariable Integer id) {
        authorService.delete(id);
    }
}
