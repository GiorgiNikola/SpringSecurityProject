package com.springsecurityproject.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class AppUser {
    private String username;
    private String password;
    private String role;
}
