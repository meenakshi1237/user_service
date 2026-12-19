CREATE TABLE refresh_token(
    token_hash   VARCHAR(64) PRIMARY KEY,
    created_at   TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    expires_at   TIMESTAMPTZ NOT NULL,
    user_id      BIGINT      NOT NULL,
    revoked      BOOLEAN     NOT NULL DEFAULT false,
    revoked_at   TIMESTAMPTZ,
    token_family VARCHAR(36) NOT NULL
);

CREATE INDEX idx_refresh_token_user_id
    ON refresh_token(user_id);