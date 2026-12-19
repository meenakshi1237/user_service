package com.servora.user_management.dto.request;


import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
        @NotBlank(message = "user name is required")
        String userName,

        @NotBlank(message = "Password is required")
        String password
) {
}
