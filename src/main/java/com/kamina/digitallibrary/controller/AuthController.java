package com.kamina.digitallibrary.controller;

import com.kamina.digitallibrary.config.SecurityProperties;
import com.kamina.digitallibrary.dto.LoginRequest;
import com.kamina.digitallibrary.dto.LoginResponse;
import com.kamina.digitallibrary.exception.UnauthorizedException;
import com.kamina.digitallibrary.security.JwtService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Tag(name = "Auth", description = "Token-based authentication endpoints")
public class AuthController {

    private final SecurityProperties securityProperties;
    private final JwtService jwtService;

    @PostMapping("/login")
    @SecurityRequirements
    @Operation(summary = "Login", description = "Returns a Bearer JWT token")
    @ApiResponse(responseCode = "200", description = "Token generated")
    @ApiResponse(responseCode = "400", description = "Invalid request")
    @ApiResponse(responseCode = "401", description = "Invalid credentials")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        if (!securityProperties.username().equals(request.username())
                || !securityProperties.password().equals(request.password())) {
            throw new UnauthorizedException("Invalid credentials");
        }
        return new LoginResponse(
                jwtService.generateToken(request.username()),
                "Bearer",
                securityProperties.jwtExpirationMinutes());
    }
}
