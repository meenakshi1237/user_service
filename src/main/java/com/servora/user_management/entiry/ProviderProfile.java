package com.servora.user_management.entiry;

import com.servora.core_service.enums.OnboardingStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Entity
@Getter
@Setter
@Table(name = "provider_profile")
@SequenceGenerator(
        name = "pro_prof_seq_generator",
        sequenceName = "provider_profile_seq",
        allocationSize = 1
)
public class ProviderProfile extends BaseEntity{

    private String name;
    private String address;
    private int pinCode;
    @Enumerated(EnumType.STRING)
    private OnboardingStatus onboardingStatus;
    private boolean otpVerified=false;
    private OffsetDateTime approvedAt;
    private Long approvedBy;
    private Long userId;

}
