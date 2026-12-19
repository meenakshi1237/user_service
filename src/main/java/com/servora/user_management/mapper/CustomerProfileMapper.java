package com.servora.user_management.mapper;

import com.servora.user_management.dto.request.CustomerProfileRequest;
import com.servora.user_management.dto.response.CustomerProfileResponse;
import com.servora.user_management.entiry.CustomerProfile;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CustomerProfileMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "otpVerified", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    CustomerProfile toEntity(CustomerProfileRequest request);

    CustomerProfileResponse toResponse(CustomerProfile customerProfile);
}