package com.servora.user_management.service;

import com.servora.user_management.dto.request.LoginRequest;
import com.servora.user_management.dto.request.RefreshTokenRequest;
import com.servora.user_management.dto.response.LoginResponse;
import jakarta.transaction.Transactional;

public interface AuthService {
    LoginResponse login(LoginRequest loginRequest);

    @Transactional
    LoginResponse generateTokensByRefreshToken(RefreshTokenRequest refreshTokenRequest);
}
