package com.example.hotelbookingapplication.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
public class SecurityConfig {

    // Password encryption
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // CORS configuration
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration configuration = new CorsConfiguration();

        configuration.setAllowedOrigins(
                List.of("http://localhost:63342")
        );

        configuration.setAllowedMethods(
                List.of("GET", "POST", "PUT", "DELETE", "OPTIONS")
        );

        configuration.setAllowedHeaders(
                List.of("Authorization", "Content-Type", "Accept")
        );

        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source =
                new UrlBasedCorsConfigurationSource();

        source.registerCorsConfiguration("/**", configuration);

        return source;
    }

    // Spring Security configuration
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                // Enable CORS
                .cors(cors ->
                        cors.configurationSource(corsConfigurationSource())
                )

                // Disable CSRF for REST APIs
                .csrf(csrf -> csrf.disable())

                // API permissions
                .authorizeHttpRequests(auth -> auth

                        // Allow browser preflight requests
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                        // Public endpoints
                        .requestMatchers(
                                "/",
                                "/index.html",
                                "/favicon.ico",
                                "/error"
                        ).permitAll()

                        // Public authentication endpoint (registration only)
                        .requestMatchers(HttpMethod.POST, "/api/auth/register").permitAll()

                        // Current user info: requires login (must come before any broader rule)
                        .requestMatchers(HttpMethod.GET, "/api/auth/me").authenticated()

                        // Public GET APIs
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/hotels/**",
                                "/api/rooms/**",
                                "/api/search/**"
                        ).permitAll()

                        // Admin-only hotel and room modifications
                        .requestMatchers(
                                "/api/hotels/**",
                                "/api/rooms/**"
                        ).hasRole("ADMIN")

                        // Admin-only booking list
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/bookings"
                        ).hasRole("ADMIN")

                        // All other endpoints require authentication
                        .anyRequest().authenticated()
                )

                // HTTP Basic authentication
                .httpBasic(basic -> basic.authenticationEntryPoint(
                        (req, res, ex) -> {

                            // Custom JSON 401 response
                            res.setStatus(401);
                            res.setContentType("application/json");

                            res.getWriter().write(
                                    "{\"status\":401,\"error\":\"Invalid email or password\"}"
                            );
                        }
                ));

        return http.build();
    }
}