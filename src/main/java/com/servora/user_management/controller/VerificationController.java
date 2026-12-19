package com.servora.user_management.controller;

import com.servora.core_service.dto.api.ApiResponse;
import com.servora.user_management.dto.request.OtpRequest;
import com.servora.user_management.dto.request.OtpVerificationRequest;
import com.servora.user_management.dto.response.OtpVerificationResponse;
import com.servora.user_management.service.VerificationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/verification")
public class VerificationController {

    private final VerificationService verificationService;

    public VerificationController(VerificationService verificationService){
        this.verificationService=verificationService;
    }

    @PostMapping("/sendVerificationEmail")
    public ResponseEntity<ApiResponse<OtpVerificationResponse>> sendVerificationMail(@RequestBody OtpRequest otpRequest){
        return new ResponseEntity<>(ApiResponse.ok(verificationService.sendMailCode(otpRequest)), HttpStatus.OK);
    }

    @PostMapping("/verifyOtp")
    public ResponseEntity<ApiResponse<Boolean>> verifyOtp(@RequestBody OtpVerificationRequest otpVerificationRequest){
        return new ResponseEntity<>(ApiResponse.ok(verificationService.validateOtp(otpVerificationRequest),"Otp verified successfully"),HttpStatus.OK);
    }

}
