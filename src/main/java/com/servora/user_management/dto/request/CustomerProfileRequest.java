package com.servora.user_management.dto.request;

import lombok.Builder;

import java.time.OffsetDateTime;

@Builder
public record CustomerProfileRequest(
        String firstName,
        String lastName,
        String email,
        Long userId,
        OffsetDateTime createdAt
) {
}