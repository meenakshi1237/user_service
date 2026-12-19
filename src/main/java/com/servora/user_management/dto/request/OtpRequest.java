package com.servora.user_management.dto.request;

public record OtpRequest(
        String email,
        String purpose

) {
}
