package com.kamina.digitallibrary.controller;

import static com.kamina.digitallibrary.config.OpenApiExamples.AUTHOR_REQUEST;
import static com.kamina.digitallibrary.config.OpenApiExamples.AUTHOR_RESPONSE;
import static com.kamina.digitallibrary.config.OpenApiExamples.BAD_REQUEST;
import static com.kamina.digitallibrary.config.OpenApiExamples.NOT_FOUND;

import com.kamina.digitallibrary.dto.AuthorRequest;
import com.kamina.digitallibrary.dto.AuthorResponse;
import com.kamina.digitallibrary.service.AuthorService;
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
    @ApiResponse(responseCode = "200", description = "Author found", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "author-response", value = AUTHOR_RESPONSE)))
    @ApiResponse(responseCode = "404", description = "Author not found", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "not-found", value = NOT_FOUND)))
    public AuthorResponse findById(@Parameter(description = "Author id") @PathVariable Integer id) {
        return authorService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create author", description = "fechaNacimiento accepts dd/MM/yyyy")
    @ApiResponse(responseCode = "201", description = "Author created", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "author-response", value = AUTHOR_RESPONSE)))
    @ApiResponse(responseCode = "400", description = "Invalid request", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "bad-request", value = BAD_REQUEST)))
    public AuthorResponse create(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "author-request", value = AUTHOR_REQUEST)))
            @Valid @RequestBody AuthorRequest request) {
        return authorService.create(request);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update author", description = "fechaNacimiento accepts dd/MM/yyyy")
    @ApiResponse(responseCode = "200", description = "Author updated", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "author-response", value = AUTHOR_RESPONSE)))
    @ApiResponse(responseCode = "400", description = "Invalid request", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "bad-request", value = BAD_REQUEST)))
    @ApiResponse(responseCode = "404", description = "Author not found", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "not-found", value = NOT_FOUND)))
    public AuthorResponse update(@Parameter(description = "Author id") @PathVariable Integer id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "author-request", value = AUTHOR_REQUEST)))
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
