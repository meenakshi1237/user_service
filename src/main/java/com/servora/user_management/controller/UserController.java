package com.servora.user_management.controller;

import com.servora.core_service.dto.api.ApiResponse;
import com.servora.user_management.dto.request.RegisterCustomer;
import com.servora.user_management.dto.response.UserResponse;
import com.servora.user_management.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService=userService;
    }

    @Operation(
            summary = "Register customer",
            description = "Registers a new customer"
    )
    @PostMapping("/registerCustomer")
    public ResponseEntity<ApiResponse<UserResponse>> registerCustomer(@RequestBody @Valid RegisterCustomer registerCustomerRequest){
        return new ResponseEntity<>(ApiResponse
                .created(userService.registerCustomer(registerCustomerRequest),"registration successful")
                , HttpStatus.CREATED);
    }

    @Operation(
            summary = "get customer",
            description = "get customer by email"
    )
    @GetMapping("/{email}")
    @PreAuthorize("hasAnyRole('ADMIN','CUSTOMER','PROVIDER')")
    public ResponseEntity<ApiResponse<UserResponse>> getUserByEmail(@PathVariable String email){
        return new ResponseEntity<>(ApiResponse.ok(userService.getUserByEmail(email)),HttpStatus.OK);
    }
}
