package com.kamina.digitallibrary.dto;

public record LoginResponse(
        String token,
        String tokenType,
        long expiresInMinutes) {
}
