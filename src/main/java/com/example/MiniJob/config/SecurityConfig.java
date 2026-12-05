package com.example.MiniJob.config;

import com.example.MiniJob.security.JwtAuthenticationFilter;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }
@Bean
public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
}
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            .authorizeHttpRequests(auth -> auth

                // Public website pages and static files
                .requestMatchers(
                    "/",
                    "/admin/**",
                    "/css/**",
                    "/js/**",
                    "/images/**"
                ).permitAll()

                // Anyone can register or log in
                .requestMatchers(
                    "/api/auth/register",
                    "/api/auth/login"
                ).permitAll()

                // Anyone can view the available jobs
                .requestMatchers(HttpMethod.GET, "/api/jobs/**").permitAll()

                // These endpoints require a valid JWT
                .requestMatchers(
                    "/api/auth/profile",
                    "/api/auth/logout"
                ).authenticated()

                // Other API endpoints require authentication
                .requestMatchers("/api/**").authenticated()

                // Keep other non-API pages accessible
                .anyRequest().permitAll()
            )

            // Check the JWT before Spring Security processes the request
            .addFilterBefore(
                jwtAuthenticationFilter,
                UsernamePasswordAuthenticationFilter.class
            );

        return http.build();
    }
}