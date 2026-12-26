package com.example.hotelbookingapplication.config;

import com.example.hotelbookingapplication.entity.Role;
import com.example.hotelbookingapplication.entity.User;
import com.example.hotelbookingapplication.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedAdmin(UserRepository users, PasswordEncoder encoder) {
        return args -> {
            if (!users.existsByEmail("admin@hotel.com")) {
                users.save(new User("Admin", "admin@hotel.com",
                        encoder.encode("admin123"), Role.ADMIN));
            }
        };
    }
}