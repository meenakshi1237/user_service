package com.servora.user_management.dto.request;

public record ProviderProfileRequest(
        String name,
        String address,
        String pinCode,
        Long userId
) {
}