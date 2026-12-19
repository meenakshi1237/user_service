package com.servora.user_management.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Builder
public class LoginResponse {

    private String accessToken;
    private String refreshToken;
}
