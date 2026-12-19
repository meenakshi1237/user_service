package com.servora.user_management.entiry;

import jakarta.persistence.Entity;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "otp_verification")
@SequenceGenerator(
        name = "otp_verification_generator",
        sequenceName = "otp_verification_seq",
        allocationSize = 1
)
public class OtpVerification extends BaseEntity{
    private int otp;
    private boolean isUsed;
    private String purpose;
    private String email;
}
