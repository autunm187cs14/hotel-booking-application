package com.example.hotelbookingapplication.controller;

import com.example.hotelbookingapplication.dto.RegisterRequest;
import com.example.hotelbookingapplication.entity.Role;
import com.example.hotelbookingapplication.entity.User;
import com.example.hotelbookingapplication.exception.BadRequestException;
import com.example.hotelbookingapplication.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> register(@Valid @RequestBody RegisterRequest req) {
        if (userRepository.existsByEmail(req.email()))
            throw new BadRequestException("Email already registered");
        User saved = userRepository.save(new User(
                req.name(), req.email(), passwordEncoder.encode(req.password()), Role.USER));
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("id", saved.getId(), "email", saved.getEmail()));
    }

    @GetMapping("/me")
    public Map<String, Object> me(Authentication auth) {
        boolean admin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        return Map.of(
                "email", auth.getName(),
                "role", admin ? "ADMIN" : "USER"
        );
    }
}