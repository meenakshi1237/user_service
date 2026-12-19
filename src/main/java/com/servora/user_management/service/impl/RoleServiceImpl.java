package com.servora.user_management.service.impl;

import com.servora.core_service.enums.ApiResponseCode;
import com.servora.core_service.enums.RoleType;
import com.servora.core_service.exception.ApiException;
import com.servora.user_management.dto.request.RoleRequest;
import com.servora.user_management.dto.response.RoleResponse;
import com.servora.user_management.entiry.Role;
import com.servora.user_management.interseptors.UserContext;
import com.servora.user_management.mapper.RoleMapper;
import com.servora.user_management.repo.RoleRepo;
import com.servora.user_management.service.RoleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.Optional;

@Service
@Slf4j
public class RoleServiceImpl implements RoleService {

    private final RoleRepo roleRepo;
    private final RoleMapper roleMapper;

    public RoleServiceImpl(RoleRepo roleRepo, RoleMapper roleMapper){
        this.roleRepo=roleRepo;
        this.roleMapper=roleMapper;
    }

    @Override
    public RoleResponse createRole(RoleRequest roleRequest){
        log.info("logged in user is: {}",UserContext.getUserId());
        Optional<Role> existing=roleRepo.findByRole(roleRequest.role());
        if(existing.isPresent()){
            log.info("Role already exist for : {}",roleRequest.role());
            throw new ApiException(ApiResponseCode.ROLE_ALREADY_EXIST,"Role already present for: "+roleRequest.role());
        }
        Role role=roleMapper.toEntity(roleRequest);
        role.setCreatedAt(OffsetDateTime.now());
        role.setCreatedBy(UserContext.getUserId());
        role=roleRepo.save(role);
        return roleMapper.toResponse(role);
    }

    @Override
    public Role findRoleByType(RoleType role){
        return roleRepo.findByRole(role)
                .orElseThrow(()->new ApiException(ApiResponseCode.ROLE_NOT_EXIST,"Role not found for: "+role));
    }
}
