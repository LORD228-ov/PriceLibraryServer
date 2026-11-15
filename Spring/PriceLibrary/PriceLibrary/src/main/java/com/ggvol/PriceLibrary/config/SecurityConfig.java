package com.ggvol.PriceLibrary.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        return http
                .authorizeHttpRequests(
                auth -> auth
                        .requestMatchers(HttpMethod.DELETE,"/api")
                        .hasAnyRole("admin")
                        .anyRequest().permitAll()

        ).sessionManagement(
                session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)

        ).oauth2ResourceServer(
                o2auth->o2auth.jwt(
                        jwt-> {}
                )
                )
                .build();
    }
}
