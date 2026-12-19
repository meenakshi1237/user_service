package com.servora.user_management.controller;

import com.servora.core_service.dto.api.ApiResponse;
import com.servora.user_management.dto.request.RoleRequest;
import com.servora.user_management.dto.response.RoleResponse;
import com.servora.user_management.service.RoleService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/admin/role")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService){
        this.roleService=roleService;
    }

    @Operation(
            summary = "create role",
            description = "role creation is only for admin"
    )
    @PostMapping
//    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<RoleResponse>> createRole(@RequestBody RoleRequest roleRequest){
        return new ResponseEntity<>(ApiResponse
                .created(roleService.createRole(roleRequest),"Role created successfully for: "+roleRequest.role())
                , HttpStatus.CREATED);
    }
}
