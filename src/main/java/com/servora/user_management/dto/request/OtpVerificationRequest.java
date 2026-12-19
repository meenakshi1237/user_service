package com.servora.user_management.dto.request;

public record OtpVerificationRequest(
        String email,
        int otp
) {
}