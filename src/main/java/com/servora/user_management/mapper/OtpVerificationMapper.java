package com.servora.user_management.mapper;

import com.servora.user_management.dto.response.OtpVerificationResponse;
import com.servora.user_management.entiry.OtpVerification;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OtpVerificationMapper {

//    @Mapping(target = "id", ignore = true)
//    @Mapping(target = "isUsed", ignore = true)
//    @Mapping(target = "createdAt", ignore = true)
//    @Mapping(target = "createdBy", ignore = true)
//    @Mapping(target = "updatedAt", ignore = true)
//    @Mapping(target = "updatedBy", ignore = true)
//    @Mapping(target = "")
//    OtpVerification toEntity(OtpVerificationRequest request);
//


    OtpVerificationResponse toResponse(OtpVerification otpVerification);
}