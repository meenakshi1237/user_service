package com.servora.user_management.entiry;

import jakarta.persistence.Entity;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "customer_profile")
@Getter
@Setter
@SequenceGenerator(
        name = "cust_prof_seq_generator",
        sequenceName = "customer_profile_seq",
        allocationSize = 1
)
public class CustomerProfile extends BaseEntity {
    private String firstName;
    private String lastName;
    private String email;
    private boolean otpVerified=false;
    private Long userId;
}
