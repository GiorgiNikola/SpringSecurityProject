package com.springsecurityproject.service;

import com.springsecurityproject.model.AppUser;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class TokenStore {
    private final Map<String, Session> sessions = new ConcurrentHashMap<>();

    public String createToken(AppUser user) {
        String token = UUID.randomUUID().toString();
        sessions.put(token, new Session(user, Instant.now()));
        return token;
    }

    public AppUser validateToken(String token) {
        Session session = sessions.get(token);
        if (session == null) return null;

        if (Duration.between(session.timestamp(), Instant.now()).getSeconds() > 30) {
            sessions.remove(token);
            return null;
        }

        return session.user();
    }

    private record Session(AppUser user, Instant timestamp) {}
}