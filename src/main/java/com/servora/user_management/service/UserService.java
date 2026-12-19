package com.servora.user_management.service;

import com.servora.user_management.dto.request.RegisterCustomer;
import com.servora.user_management.dto.response.CustomerProfileResponse;
import com.servora.user_management.dto.response.UserResponse;
import com.servora.user_management.entiry.Users;
import jakarta.transaction.Transactional;

public interface UserService {
    @Transactional
    UserResponse registerCustomer(RegisterCustomer registerCustomer);

    UserResponse getUserByEmail(String email);

    UserResponse findById(Long id);

    Users findUserById(Long id);

    Users findByEmailOrMobile(String email, String mobile);
}

