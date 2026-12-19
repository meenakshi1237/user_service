package com.servora.user_management.mapper;

import com.servora.user_management.dto.request.RoleRequest;
import com.servora.user_management.dto.response.RoleResponse;
import com.servora.user_management.entiry.Role;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RoleMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "users", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    Role toEntity(RoleRequest request);

    RoleResponse toResponse(Role role);
}