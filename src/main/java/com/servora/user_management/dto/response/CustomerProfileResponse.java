package com.servora.user_management.dto.response;

import com.servora.core_service.enums.RoleType;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class CustomerProfileResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private boolean otpVerified;
    private Long userId;
    private Set<RoleType> roles;
}