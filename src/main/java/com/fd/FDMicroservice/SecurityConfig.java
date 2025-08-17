package com.fd.FDMicroservice;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Value("${app.security.allowed-url}")
    private String[] allowedPaths;

    private static final String CONTEXT_PATH = "/FDMicroservice";

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        String[] permitAllUrls = new String[allowedPaths.length];
        for (int i = 0; i < allowedPaths.length; i++) {

            String path = allowedPaths[i].startsWith("/") ? allowedPaths[i] : "/" + allowedPaths[i];
            permitAllUrls[i] = CONTEXT_PATH + path;
        }

        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(permitAllUrls).permitAll() 
                .anyRequest().authenticated()            
            )
            .httpBasic(basic -> {});

        return http.build();
    }
}
