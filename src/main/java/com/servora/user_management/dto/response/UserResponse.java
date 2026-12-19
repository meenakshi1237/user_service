package com.servora.user_management.dto.response;

import com.servora.core_service.enums.RoleType;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Setter
@Getter
public class UserResponse {
    private Long id;
    private String name;
    private String email;
    private String mobile;
    private String status;
    private Set<RoleType> roles;
}
