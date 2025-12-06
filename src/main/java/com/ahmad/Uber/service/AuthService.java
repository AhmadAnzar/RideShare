package com.ahmad.Uber.service;

import com.ahmad.Uber.dto.AuthRequest;
import com.ahmad.Uber.dto.RegisterRequest;
import com.ahmad.Uber.model.User;
import com.ahmad.Uber.repository.UserRepository;
import com.ahmad.Uber.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private AuthenticationManager authenticationManager;

    public Map<String, String> register(RegisterRequest request) {
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole()); // ROLE_USER or ROLE_DRIVER
        userRepository.save(user);

        Map<String, String> res = new HashMap<>();
        res.put("message", "User registered successfully");
        return res;
    }

    public Map<String, String> login(AuthRequest request) {

        // authenticate username + password
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        // get user from DB
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow();

        // FIX: remove ROLE_ prefix before adding into JWT claim
        String cleanRole = user.getRole().replace("ROLE_", "");

        // generate token with clean role
        String token = jwtUtil.generateToken(user.getUsername(), cleanRole);

        Map<String, String> res = new HashMap<>();
        res.put("token", token);
        return res;
    }
}
