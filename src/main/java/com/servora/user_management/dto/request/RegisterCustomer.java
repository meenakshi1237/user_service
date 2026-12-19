package com.servora.user_management.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RegisterCustomer(
        String firstName,
        String lastName,

        @NotBlank(message = "please provide name")
        @Size(min = 3, max = 30, message = "provide valid name")
        String fullName,

        @Email(message = "invalid email")
        @NotBlank(message = "please provide email. email cannot be blank")
        String email,
        @Size(min = 10, max = 13, message = "phone number must have 10 characters")
        @NotBlank(message = "please enter your phone number. Phone number cannot be empty")
        String mobile,

        @NotBlank(message = "Please provide password. Password cannot be empty")
        @Size(min = 8, max = 20, message = "Password must be between 8 and 20 characters")
        @Pattern(
                regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^&+=!]).*$",
                message = "Password must contain at least one uppercase letter, one lowercase letter, one number, and one special character"
        )
        String password,

        @NotBlank(message = "Please provide Conform password. conform Password cannot be empty")
        String conformPassword

) {
}
