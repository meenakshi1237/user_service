package com.servora.user_management.service.impl;

import com.servora.user_management.repo.ProviderRepo;
import com.servora.user_management.service.ProviderService;
import org.springframework.stereotype.Service;

@Service
public class ProviderServiceImpl implements ProviderService {

    private final ProviderRepo providerRepo;

    public ProviderServiceImpl(ProviderRepo providerRepo){
        this.providerRepo=providerRepo;
    }
}
