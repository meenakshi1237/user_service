package com.servora.user_management.service.jwt;

import com.servora.core_service.enums.ApiResponseCode;
import com.servora.core_service.exception.ApiException;
import com.servora.user_management.entiry.RefreshToken;
import com.servora.user_management.repo.RefreshTokenRepo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.OffsetDateTime;
import java.util.Base64;
import java.util.HexFormat;
import java.util.UUID;

@Service
public class RefreshTokenService {

    private final RefreshTokenRepo refreshTokenRepo;
    private final SecureRandom secureRandom = new SecureRandom();

    public RefreshTokenService(RefreshTokenRepo refreshTokenRepo){
        this.refreshTokenRepo=refreshTokenRepo;
    }

    public String hashToken(String token) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");

            byte[] hashBytes = digest.digest(
                    token.getBytes(StandardCharsets.UTF_8)
            );

            return HexFormat.of().formatHex(hashBytes);

        } catch (NoSuchAlgorithmException exception) {
            throw new IllegalStateException("SHA-256 algorithm not available", exception);
        }
    }

    public String generateRefreshToken() {
        byte[] randomBytes = new byte[32];

        secureRandom.nextBytes(randomBytes);

        return Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(randomBytes);
    }

    public void saveRefreshToken(String token, String tokenFamily, Long userId){
        RefreshToken refreshToken=new RefreshToken();
        refreshToken.setTokenHash(token);
        refreshToken.setTokenFamily(StringUtils.isNotBlank(tokenFamily)?tokenFamily: UUID.randomUUID().toString());
        refreshToken.setUserId(userId);
        refreshToken.setCreatedAt(OffsetDateTime.now());
        refreshToken.setExpiresAt(OffsetDateTime.now().plusDays(12));
        refreshTokenRepo.save(refreshToken);
    }


    public RefreshToken findByToken(String tokenHash){
        return refreshTokenRepo.findById(tokenHash)
                .orElseThrow(()->new ApiException(ApiResponseCode.INVALID_REFRESH_TOKEN));
    }

    public void inValidateRefreshToken(String tokenHash){
        RefreshToken token=refreshTokenRepo.getReferenceById(tokenHash);
        token.setRevoked(Boolean.TRUE);
        token.setRevokedAt(OffsetDateTime.now());
        refreshTokenRepo.save(token);
    }

    public void invalidateRefreshTokensByFamily(String tokenFamily){
        refreshTokenRepo.invalidateRefreshTokensByFamily(tokenFamily);
    }
}