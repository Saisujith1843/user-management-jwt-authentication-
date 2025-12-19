package com.sujith.springWeb.service;

import com.sujith.springWeb.model.User;
import com.sujith.springWeb.repository.AuthRepository;
import com.sujith.springWeb.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final AuthRepository authRepository;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    public AuthService(AuthRepository authRepository, JwtUtil jwtUtil, PasswordEncoder passwordEncoder) {
        this.authRepository = authRepository;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }
    public String signup(User user) {
        if (authRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(user.getRole().toUpperCase()); // ADMIN / USER

        authRepository.save(user);
        return "User registered successfully";
    }

    public String login(User user) {

        User dbUser = authRepository
                .findByUsername(user.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(user.getPassword(), dbUser.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return jwtUtil.generateToken(
                dbUser.getUsername(),
                dbUser.getRole()
        );
    }

}
