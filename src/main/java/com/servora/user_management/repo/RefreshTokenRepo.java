package com.servora.user_management.repo;

import com.servora.user_management.entiry.RefreshToken;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface RefreshTokenRepo extends JpaRepository<RefreshToken,String> {

    @Modifying
    @Transactional
    @Query("UPDATE RefreshToken r SET r.revoked = true, r.revokedAt = CURRENT_TIMESTAMP WHERE r.tokenFamily = :family")
    void invalidateRefreshTokensByFamily(String family);
}
