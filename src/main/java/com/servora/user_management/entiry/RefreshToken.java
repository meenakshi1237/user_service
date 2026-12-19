package com.servora.user_management.entiry;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Entity
@Getter
@Setter
public class RefreshToken {

    @Id
    private String tokenHash;
    private OffsetDateTime createdAt;
    private OffsetDateTime expiresAt;
    private Long userId;
    private boolean revoked=false;
    private OffsetDateTime revokedAt;
    private String tokenFamily;

    /**
     * token is stored in hash for security purpose
     */
    /**
     * token family is used to invalidate all refresh tokens at once
     * when someone tries to generate token with already used refresh tokens
     */

}
