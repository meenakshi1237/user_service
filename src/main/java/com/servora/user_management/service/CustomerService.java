package com.servora.user_management.service;

import com.servora.user_management.dto.request.CustomerProfileRequest;
import com.servora.user_management.dto.response.CustomerProfileResponse;

public interface CustomerService {
    CustomerProfileResponse registerCustomer(CustomerProfileRequest customerProfileRequest);
}
