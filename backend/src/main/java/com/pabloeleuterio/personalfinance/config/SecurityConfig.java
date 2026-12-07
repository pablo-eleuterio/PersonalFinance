package com.pabloeleuterio.personalfinance.config;

import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.http.HttpMethod;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain (HttpSecurity http) throws Exception{
        http.authorizeHttpRequests(auth -> auth.requestMatchers(HttpMethod.POST, "/usuarios", "/usuarios/login").permitAll().requestMatchers(HttpMethod.GET,
                "/swagger-ui/**",
                "/swagger-ui.html",
                "/v3/api-docs/**",
                "/v3/api-docs").
                permitAll().anyRequest().authenticated());

        http.csrf(csrf -> csrf.ignoringRequestMatchers(request -> request.getMethod().equals("POST") && (request.getServletPath().equals("/usuarios") || request.getServletPath().equals("/usuarios/login") )));

        return http.build();
    }

}
