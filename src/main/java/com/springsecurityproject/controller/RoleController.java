package com.springsecurityproject.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class RoleController {

    @GetMapping("/user/hello")
    public String userHello() {
        return "Hello, USER or any higher role!";
    }

    @GetMapping("/moderator/hello")
    public String moderatorHello() {
        return "Hello, MODERATOR!";
    }

    @GetMapping("/admin/hello")
    public String adminHello() {
        return "Hello, ADMIN!";
    }
}