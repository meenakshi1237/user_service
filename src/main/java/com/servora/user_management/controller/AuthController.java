package com.servora.user_management.controller;

import com.servora.core_service.dto.api.ApiResponse;
import com.servora.user_management.dto.request.LoginRequest;
import com.servora.user_management.dto.request.RefreshTokenRequest;
import com.servora.user_management.dto.response.LoginResponse;
import com.servora.user_management.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService){
        this.authService=authService;
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@RequestBody @Valid LoginRequest loginRequest){
        return new ResponseEntity<>(ApiResponse.ok(authService.login(loginRequest),"login successful"), HttpStatus.OK);
    }

    @PostMapping("/refresh-token")
    public ResponseEntity<ApiResponse<LoginResponse>> generateTokenByRefreshToken(@RequestBody RefreshTokenRequest refreshTokenRequest){
        return new ResponseEntity<>(ApiResponse.ok(authService.generateTokensByRefreshToken(refreshTokenRequest),"login successful"), HttpStatus.OK);
    }
}
