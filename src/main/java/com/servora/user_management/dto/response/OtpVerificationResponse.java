package com.servora.user_management.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
public class OtpVerificationResponse {

    private Long id;
    private boolean isUsed;
    private OffsetDateTime createdAt;
    private String email;
}