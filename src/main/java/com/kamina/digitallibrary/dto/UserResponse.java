package com.kamina.digitallibrary.dto;

import com.kamina.digitallibrary.entity.User;
import java.time.LocalDateTime;

public record UserResponse(
        Integer id,
        String nombre,
        String email,
        LocalDateTime fechaRegistro) {

    public static UserResponse from(User user) {
        return new UserResponse(user.getId(), user.getNombre(), user.getEmail(), user.getFechaRegistro());
    }
}
