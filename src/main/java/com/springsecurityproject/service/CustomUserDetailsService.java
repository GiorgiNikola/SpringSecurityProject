package com.springsecurityproject.service;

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

    private final Map<String, InMemoryUser> users = new HashMap<>();

    public void createUser(String username, String encodedPassword, String... roles){
        users.put(username, new InMemoryUser(username, encodedPassword, Arrays.asList(roles)));
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        InMemoryUser u = users.get(username);
        if (u == null) throw new UsernameNotFoundException("User not found: " + username);

        List<GrantedAuthority> authorities = new ArrayList<>();
        for (String r : u.getRoles()) authorities.add(new SimpleGrantedAuthority(r));

        return User.withUsername(u.getUsername()).password(u.getPassword()).authorities(authorities).build();
    }

    private static class InMemoryUser{
        private final String username;
        private final String password;
        private final List<String> roles;

        public InMemoryUser(String username, String password, List<String> roles) {
            this.username = username;
            this.password = password;
            this.roles = roles;
        }

        public String getUsername() {
            return username;
        }
        public String getPassword() {
            return password;
        }
        public List<String> getRoles() {
            return roles;
        }
    }
}