package com.servora.user_management.service.impl;

import com.servora.user_management.dto.request.CustomerProfileRequest;
import com.servora.user_management.dto.response.CustomerProfileResponse;
import com.servora.user_management.entiry.CustomerProfile;
import com.servora.user_management.mapper.CustomerProfileMapper;
import com.servora.user_management.repo.CustomerRepo;
import com.servora.user_management.service.CustomerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;

@Service
@Slf4j
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepo customerRepo;
    private final CustomerProfileMapper customerProfileMapper;

    public CustomerServiceImpl(CustomerRepo customerRepo, CustomerProfileMapper customerProfileMapper){
        this.customerRepo=customerRepo;
        this.customerProfileMapper=customerProfileMapper;
    }

    @Override
    public CustomerProfileResponse registerCustomer(CustomerProfileRequest customerProfileRequest){
        CustomerProfile customerProfile=customerProfileMapper.toEntity(customerProfileRequest);
        customerProfile.setCreatedAt(OffsetDateTime.now());
        CustomerProfile profile = customerRepo.save(customerProfile);
        log.info("customer saved into customer table successfully:{}",customerProfileRequest.email());
        return customerProfileMapper.toResponse(profile);
    }
}
