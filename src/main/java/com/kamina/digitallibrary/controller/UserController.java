package com.kamina.digitallibrary.controller;

import static com.kamina.digitallibrary.config.OpenApiExamples.BAD_REQUEST;
import static com.kamina.digitallibrary.config.OpenApiExamples.CONFLICT;
import static com.kamina.digitallibrary.config.OpenApiExamples.NOT_FOUND;
import static com.kamina.digitallibrary.config.OpenApiExamples.USER_REQUEST;
import static com.kamina.digitallibrary.config.OpenApiExamples.USER_RESPONSE;

import com.kamina.digitallibrary.dto.UserRequest;
import com.kamina.digitallibrary.dto.UserResponse;
import com.kamina.digitallibrary.service.UserService;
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
@RequestMapping("/users")
@RequiredArgsConstructor
@Tag(name = "Users", description = "User CRUD endpoints")
public class UserController {

    private final UserService userService;

    @GetMapping
    @Operation(summary = "List users")
    @ApiResponse(responseCode = "200", description = "Users listed")
    public List<UserResponse> findAll() {
        return userService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get user by id")
    @ApiResponse(responseCode = "200", description = "User found", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "user-response", value = USER_RESPONSE)))
    @ApiResponse(responseCode = "404", description = "User not found", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "not-found", value = NOT_FOUND)))
    public UserResponse findById(@Parameter(description = "User id") @PathVariable Integer id) {
        return userService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create user")
    @ApiResponse(responseCode = "201", description = "User created", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "user-response", value = USER_RESPONSE)))
    @ApiResponse(responseCode = "400", description = "Invalid request", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "bad-request", value = BAD_REQUEST)))
    @ApiResponse(responseCode = "409", description = "Email already exists", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "conflict", value = CONFLICT)))
    public UserResponse create(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "user-request", value = USER_REQUEST)))
            @Valid @RequestBody UserRequest request) {
        return userService.create(request);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update user")
    @ApiResponse(responseCode = "200", description = "User updated", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "user-response", value = USER_RESPONSE)))
    @ApiResponse(responseCode = "400", description = "Invalid request", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "bad-request", value = BAD_REQUEST)))
    @ApiResponse(responseCode = "404", description = "User not found", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "not-found", value = NOT_FOUND)))
    @ApiResponse(responseCode = "409", description = "Email already exists", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "conflict", value = CONFLICT)))
    public UserResponse update(@Parameter(description = "User id") @PathVariable Integer id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "user-request", value = USER_REQUEST)))
            @Valid @RequestBody UserRequest request) {
        return userService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete user")
    @ApiResponse(responseCode = "204", description = "User deleted")
    @ApiResponse(responseCode = "404", description = "User not found")
    @ApiResponse(responseCode = "409", description = "User referenced by books")
    public void delete(@Parameter(description = "User id") @PathVariable Integer id) {
        userService.delete(id);
    }
}
