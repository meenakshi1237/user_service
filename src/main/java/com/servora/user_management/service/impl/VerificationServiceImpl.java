package com.servora.user_management.service.impl;

import com.servora.core_service.dto.request.EmailRequest;
import com.servora.core_service.enums.ApiResponseCode;
import com.servora.core_service.exception.ApiException;
import com.servora.core_service.util.FeignClientUtil;
import com.servora.user_management.dto.request.OtpRequest;
import com.servora.user_management.dto.request.OtpVerificationRequest;
import com.servora.user_management.dto.response.OtpVerificationResponse;
import com.servora.user_management.entiry.OtpVerification;
import com.servora.user_management.feignclient.NotificationService;
import com.servora.user_management.mapper.OtpVerificationMapper;
import com.servora.user_management.repo.VerificationRepo;
import com.servora.user_management.service.UserService;
import com.servora.user_management.service.VerificationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.OffsetDateTime;

@Service
@Slf4j
public class VerificationServiceImpl implements VerificationService {

    private final VerificationRepo verificationRepo;
    private final UserService userService;
    private final OtpVerificationMapper otpVerificationMapper;
    private final NotificationService notificationService;


    private static final SecureRandom secureRandom = new SecureRandom();

    public VerificationServiceImpl(VerificationRepo verificationRepo,
                                   UserService userService, OtpVerificationMapper otpVerificationMapper,
                                   NotificationService notificationService){
        this.verificationRepo=verificationRepo;
        this.userService=userService;
        this.otpVerificationMapper=otpVerificationMapper;
        this.notificationService=notificationService;
    }

    @Override
    public OtpVerificationResponse sendMailCode(OtpRequest otpRequest){
        log.info("request received to send otp for: "+otpRequest.email());
        OtpVerification otpVerification= new OtpVerification();
        String otp=generateOtp();
        otpVerification.setOtp(Integer.parseInt(otp));
        otpVerification.setPurpose(otpRequest.purpose());
        otpVerification.setUsed(Boolean.FALSE);
        otpVerification.setCreatedAt(OffsetDateTime.now());
        otpVerification.setEmail(otpRequest.email());
//        otpVerification.setCreatedBy(UserContext.getUserId());
        otpVerification=verificationRepo.save(otpVerification);

        String body = "Your OTP for "+otpRequest.purpose()+" is: "
                +otp+
                "and OTP is valid only for 2 min kindly do not share with anyone";
        String subject="Otp validation";

        sendEmail(otpRequest.email(),body,subject);

        return otpVerificationMapper.toResponse(otpVerification);
    }

    private static String generateOtp() {
        int otp = secureRandom.nextInt(10000);
        return String.format("%04d", otp);
    }

    private void sendEmail(String to, String body, String subject){
        EmailRequest emailRequest=new EmailRequest(to,body,subject);

        FeignClientUtil.executeVoidWithException(
                ()->notificationService.sendEmail(emailRequest),
                "sendingRequestToSendEmail"
        );
    }

    @Override
    public boolean validateOtp(OtpVerificationRequest verificationRequest){
        OtpVerification verification=verificationRepo.findByOtp(verificationRequest.otp())
                .orElseThrow(()->new ApiException(ApiResponseCode.INVALID_OTP));
        if(!verificationRequest.email().equals(verification.getEmail())){
            log.error("otp and mail doesnt match for:{} and:{}",verificationRequest.email(),verification.getEmail());
           throw new ApiException(ApiResponseCode.INVALID_OTP);
        }
        OffsetDateTime expirationTime=verification.getCreatedAt().plusMinutes(2);
        if(OffsetDateTime.now().isAfter(expirationTime) || verification.isUsed()){
            throw new ApiException(ApiResponseCode.OTP_EXPIRED);
        }
        verification.setUsed(Boolean.TRUE);
        verificationRepo.save(verification);

        return true;
    }
}
