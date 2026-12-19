package com.servora.user_management.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RoleResponse {

    private Long id;
    private String role;
    private String description;
}