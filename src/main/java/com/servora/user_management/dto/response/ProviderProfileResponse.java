package com.servora.user_management.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
public class ProviderProfileResponse {

    private Long id;
    private String name;
    private String address;
    private String pinCode;
    private String onboardingStatus;
    private boolean otpVerified;
    private Long approvedBy;
    private Long userId;
}