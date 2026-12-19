package com.servora.user_management.service;

import com.servora.user_management.dto.request.OtpRequest;
import com.servora.user_management.dto.request.OtpVerificationRequest;
import com.servora.user_management.dto.response.OtpVerificationResponse;

public interface VerificationService {
    OtpVerificationResponse sendMailCode(OtpRequest otpRequest);

    boolean validateOtp(OtpVerificationRequest otpVerificationRequest);
}
