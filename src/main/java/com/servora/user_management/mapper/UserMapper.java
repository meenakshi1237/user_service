package com.servora.user_management.mapper;

import com.servora.core_service.enums.RoleType;
import com.servora.user_management.dto.request.RegisterCustomer;
import com.servora.user_management.dto.response.UserResponse;
import com.servora.user_management.entiry.Role;
import com.servora.user_management.entiry.Users;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "id",ignore = true)
    @Mapping(target = "status",ignore = true)
    @Mapping(target = "roles",ignore = true)
    @Mapping(target = "createdAt",ignore = true)
    @Mapping(target = "createdBy",ignore = true)
    @Mapping(target = "updatedAt",ignore = true)
    @Mapping(target = "updatedBy",ignore = true)
    @Mapping(target = "name",source = "fullName")
    Users toEntity(RegisterCustomer registerCustomer);

    @Mapping(source = "roles",target = "roles")
    UserResponse toResponse(Users users);

    default RoleType map(Role role) {
        return role == null ? null : role.getRole();
    }
}
