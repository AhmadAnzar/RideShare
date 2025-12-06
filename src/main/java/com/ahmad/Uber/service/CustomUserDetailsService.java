package com.ahmad.Uber.service;

import com.ahmad.Uber.model.User;
import com.ahmad.Uber.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        // Remove "ROLE_" prefix if it exists in DB to avoid double "ROLE_ROLE_" issues,
        // OR standard practice: Spring expects roles usually without prefix in some builders,
        // but let's just use the raw string and let Spring handle the Authority.
        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getUsername())
                .password(user.getPassword())
                .roles(user.getRole().replace("ROLE_", "")) // Spring adds ROLE_ automatically
                .build();
    }
}