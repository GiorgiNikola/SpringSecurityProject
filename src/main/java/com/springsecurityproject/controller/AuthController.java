package com.springsecurityproject.controller;

import com.springsecurityproject.security.JwtUtil;
import com.springsecurityproject.service.CustomUserDetailsService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final CustomUserDetailsService userDetailsService;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AuthenticationManager authenticationManager, JwtUtil jwtUtil,
                          CustomUserDetailsService userDetailsService, PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.userDetailsService = userDetailsService;
        this.passwordEncoder = passwordEncoder;
    }

    record AuthRequest(String username, String password){}
    record AuthResponse(String token){}

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody @Valid AuthRequest req){
        String encoded = passwordEncoder.encode(req.password);
        userDetailsService.createUser(req.username, encoded, "ROLE_USER");
        return ResponseEntity.ok(Map.of("msg", "user registered"));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest req){
        try{
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(req.username, req.password)
            );

            String token = jwtUtil.generateToken(req.username);
            return ResponseEntity.ok(new AuthResponse(token));
        }catch (AuthenticationException ex){
            return ResponseEntity.status(401).body(Map.of("error", "invalid credentials"));
        }
    }
}
