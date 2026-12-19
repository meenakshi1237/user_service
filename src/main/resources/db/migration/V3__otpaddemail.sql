ALTER TABLE otp_verification
ADD COLUMN email VARCHAR(30) NOT NULL DEFAULT 'default@gmail.com';