package com.servora.user_management.interseptors;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class LoggedInUser {

    private Long userId;
    private String username;
    private String email;
//    private String role;
}