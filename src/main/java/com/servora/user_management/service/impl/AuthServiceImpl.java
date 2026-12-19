package com.servora.user_management.service.impl;

import com.servora.core_service.dto.JwtUserRequest;
import com.servora.core_service.enums.AccountStatus;
import com.servora.core_service.enums.ApiResponseCode;
import com.servora.core_service.exception.ApiException;
import com.servora.core_service.service.JwtService;
import com.servora.user_management.dto.request.LoginRequest;
import com.servora.user_management.dto.request.RefreshTokenRequest;
import com.servora.user_management.dto.response.LoginResponse;
import com.servora.user_management.entiry.RefreshToken;
import com.servora.user_management.entiry.Users;
import com.servora.user_management.mapper.UserMapper;
import com.servora.user_management.service.AuthService;
import com.servora.user_management.service.UserService;
import com.servora.user_management.service.jwt.RefreshTokenService;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Slf4j
public class AuthServiceImpl implements AuthService {

    private final UserMapper userMapper;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    public AuthServiceImpl(
            UserMapper userMapper, JwtService jwtService,
            RefreshTokenService refreshTokenService,
            UserService userService, PasswordEncoder passwordEncoder){
        this.userMapper=userMapper;
        this.jwtService=jwtService;
        this.refreshTokenService=refreshTokenService;
        this.userService=userService;
        this.passwordEncoder=passwordEncoder;
    }

    @Override
    public LoginResponse login(LoginRequest loginRequest){
        log.info("Login request received for: {}", loginRequest.userName());

        Users user=userService.findByEmailOrMobile(loginRequest.userName(),loginRequest.userName());
        if(!passwordEncoder.matches(loginRequest.password(),user.getPassword())){
            throw new ApiException(ApiResponseCode.INCORRECT_USER_NAME_PASSWORD);
        }
        validateUser(user);

        JwtUserRequest jwtUserRequest=createRequestForJwt(user);
        String jwtToken = jwtService.generateToken(jwtUserRequest);
        String refreshToken=generateRefreshToken(user.getId(),null);

        return LoginResponse.builder()
                .accessToken(jwtToken)
                .refreshToken(refreshToken)
                .build();

    }

    private String generateRefreshToken(Long userId, String tokenFamily){
        String token=refreshTokenService.generateRefreshToken();
        String hashToken=refreshTokenService.hashToken(token);
        refreshTokenService.saveRefreshToken(hashToken,tokenFamily,userId);
        return token;
    }

    @Transactional
    @Override
    public LoginResponse generateTokensByRefreshToken(RefreshTokenRequest refreshTokenRequest) {
        String tokenHash = refreshTokenService.hashToken(refreshTokenRequest.refreshToken());
        RefreshToken refreshToken = refreshTokenService.findByToken(tokenHash);
        Users user = userService.findUserById(refreshToken.getUserId());
        log.info("generating new tokens using refresh token for user: {}", user.getId());
        validateRefreshToken(refreshToken);
        validateUser(user);
        JwtUserRequest jwtUserRequest=createRequestForJwt(user);
        String jwtToken = jwtService.generateToken(jwtUserRequest);
        String newRefreshToken = generateRefreshToken(user.getId(), refreshToken.getTokenFamily());
        //generating new token and invalidating current one
        refreshTokenService.inValidateRefreshToken(tokenHash);
        return LoginResponse.builder()
                .accessToken(jwtToken)
                .refreshToken(newRefreshToken)
                .build();

    }

    private void validateRefreshToken(RefreshToken refreshToken){
        log.info("validating refresh token");
        if(Objects.isNull(refreshToken)){
            throw new ApiException(ApiResponseCode.INVALID_REFRESH_TOKEN);
        }

        if(OffsetDateTime.now().isAfter(refreshToken.getExpiresAt())){
            refreshTokenService.invalidateRefreshTokensByFamily(refreshToken.getTokenFamily());
            throw new ApiException(ApiResponseCode.REFRESH_TOKEN_EXPIRED);
        }

        if(refreshToken.isRevoked() || Objects.nonNull(refreshToken.getRevokedAt())){
            refreshTokenService.invalidateRefreshTokensByFamily(refreshToken.getTokenFamily());
            throw new ApiException(ApiResponseCode.INVALID_REFRESH_TOKEN,"Something wrong! please login again");
        }
    }

    private void validateUser(Users user){
        if(AccountStatus.DELETED.equals(user.getStatus())){
            log.error("user account deleted for :{}",user.getId());
            throw new ApiException(ApiResponseCode.USER_ACCOUNT_DELETED,"user account had deleted :"+user.getId());
        }

        if(AccountStatus.SUSPENDED.equals(user.getStatus())){
            log.error("user account suspended for :{}",user.getId());
            throw new ApiException(ApiResponseCode.USER_ACCOUNT_DELETED,"user account had suspended :"+user.getId());
        }
    }

    private JwtUserRequest createRequestForJwt(Users user){
        Set<String> roles=user.getRoles()
                .stream()
                .map(ele->ele.getRole().name())
                .collect(Collectors.toSet());
        return JwtUserRequest.builder()
                .id(user.getId())
                .email(user.getEmail())
                .mobile(user.getMobile())
                .name(user.getName())
                .roles(roles)
                .status(user.getStatus().name())
                .build();
    }

}
