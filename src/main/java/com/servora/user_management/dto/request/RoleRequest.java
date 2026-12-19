package com.servora.user_management.dto.request;

import com.servora.core_service.enums.RoleType;

public record RoleRequest(
        RoleType role,
        String description
) {
}