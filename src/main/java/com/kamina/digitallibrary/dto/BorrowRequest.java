package com.kamina.digitallibrary.dto;

import jakarta.validation.constraints.NotNull;

public record BorrowRequest(@NotNull Integer userId) {
}
