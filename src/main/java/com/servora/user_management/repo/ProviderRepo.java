package com.servora.user_management.repo;

import com.servora.user_management.entiry.ProviderProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProviderRepo extends JpaRepository<ProviderProfile,Long> {
}
