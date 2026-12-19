package com.servora.user_management.mapper;

import com.servora.user_management.dto.request.ProviderProfileRequest;
import com.servora.user_management.dto.response.ProviderProfileResponse;
import com.servora.user_management.entiry.ProviderProfile;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProviderProfileMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "pinCode", source = "pinCode")
    @Mapping(target = "onboardingStatus", ignore = true)
    @Mapping(target = "otpVerified", ignore = true)
    @Mapping(target = "approvedAt", ignore = true)
    @Mapping(target = "approvedBy", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    ProviderProfile toEntity(ProviderProfileRequest request);

    ProviderProfileResponse toResponse(ProviderProfile providerProfile);
}