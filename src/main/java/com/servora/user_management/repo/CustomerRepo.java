package com.servora.user_management.repo;

import com.servora.user_management.entiry.CustomerProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepo extends JpaRepository<CustomerProfile,Long> {
}
