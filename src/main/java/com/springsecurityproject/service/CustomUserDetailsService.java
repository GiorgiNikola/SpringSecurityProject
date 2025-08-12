package com.springsecurityproject.service;

import com.springsecurityproject.model.UserEntity;
import com.springsecurityproject.repository.UserRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository repo;

    public CustomUserDetailsService(UserRepository repo) {
        this.repo = repo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity u = repo.findByUsername(username).orElseThrow(
                () -> new UsernameNotFoundException("Not found: " + username)
        );

        // grant authority based on role enum name
        return User.withUsername(u.getUsername())
                .password(u.getPassword())
                .authorities(u.getRole().name())
                .build();
    }
}