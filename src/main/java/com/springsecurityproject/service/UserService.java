package com.springsecurityproject.service;

import com.springsecurityproject.model.AppUser;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserService {
    private final Map<String, AppUser> users = new HashMap<>();

    public UserService() {
        users.put("admin", new AppUser("admin", "admin123", "ADMIN"));
        users.put("user", new AppUser("user", "user123", "USER"));
    }

    public AppUser authenticate(String username, String password) {
        AppUser user = users.get(username);
        return (user != null && user.getPassword().equals(password)) ? user : null;
    }

    public AppUser findByUsername(String username) {
        return users.get(username);
    }
}
