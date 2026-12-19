package com.servora.user_management.service;

import com.servora.core_service.enums.RoleType;
import com.servora.user_management.dto.request.RoleRequest;
import com.servora.user_management.dto.response.RoleResponse;
import com.servora.user_management.entiry.Role;

public interface RoleService {
    RoleResponse createRole(RoleRequest roleRequest);

    Role findRoleByType(RoleType role);
}
