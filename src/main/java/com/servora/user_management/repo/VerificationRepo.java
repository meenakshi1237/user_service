package com.servora.user_management.repo;

import com.servora.user_management.entiry.OtpVerification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VerificationRepo extends JpaRepository<OtpVerification,Long> {

    Optional<OtpVerification> findByOtp(int Otp);
}
