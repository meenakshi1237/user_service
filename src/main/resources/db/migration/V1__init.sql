CREATE TABLE users (
    id BIGINT PRIMARY KEY,
    name VARCHAR(150),
    email VARCHAR(255) UNIQUE,
    password VARCHAR(255),
    mobile VARCHAR(20) NOT NULL UNIQUE,
    status VARCHAR(30) NOT NULL,
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ,
    created_by BIGINT,
    updated_by BIGINT
);

create table customer_profile(
    id BIGINT primary key ,
    first_name varchar,
    last_name varchar,
    email varchar unique,
    otp_verified BOOLEAN NOT NULL DEFAULT false,
    user_id BIGINT not null unique,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ,
    created_by BIGINT,
    updated_by BIGINT
);
CREATE TABLE provider_profile(
    id BIGINT PRIMARY KEY,
    name VARCHAR(150),
    address TEXT,
    pin_code int,
    onboarding_status VARCHAR(30) NOT NULL,
    otp_verified BOOLEAN DEFAULT false,
    approved_at TIMESTAMPTZ,
    approved_by BIGINT,
    user_id BIGINT NOT NULL UNIQUE,
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ,
    created_by BIGINT,
    updated_by BIGINT

);
create table otp_verification(
    id BIGINT primary key ,
    otp int unique ,
    is_used BOOLEAN not null DEFAULT false,
    purpose varchar(20),
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by BIGINT,
    updated_at TIMESTAMPTZ,
    updated_by BIGINT
);

CREATE TABLE role(
    id          BIGINT PRIMARY KEY,
    role        VARCHAR(50) NOT NULL UNIQUE,
    description VARCHAR(255),
    created_at  TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at  TIMESTAMPTZ,
    created_by  BIGINT,
    updated_by  BIGINT
);


CREATE TABLE user_roles(
    user_id    BIGINT NOT NULL,
    role_id    BIGINT NOT NULL,

    FOREIGN KEY (user_id)
        REFERENCES users(id),

    FOREIGN KEY (role_id )
        REFERENCES role(id)
);

create sequence users_seq start with 1000000 increment by 1;
create sequence customer_profile_seq start with 200000 increment by 1;
CREATE SEQUENCE provider_profile_seq START WITH 300000 INCREMENT BY 1;
CREATE SEQUENCE otp_verification_seq START WITH 400000 INCREMENT BY 1;
CREATE SEQUENCE role_seq START WITH 500000 INCREMENT BY 1;