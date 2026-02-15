package com.realestateapp.users.config;

import com.realestateapp.common.security.JwtRoleExtractor;
import com.realestateapp.common.security.KeycloakRoles;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable());

        http.authorizeHttpRequests(
                auth ->
                        auth.requestMatchers("/actuator/health", "/actuator/info")
                                .permitAll()
                                .requestMatchers("/users/admin/**")
                                .hasRole(KeycloakRoles.ADMIN)
                                .requestMatchers("/users/**")
                                .authenticated()
                                .anyRequest()
                                .denyAll());

        http.oauth2ResourceServer(
                oauth2 -> oauth2.jwt(jwt -> jwt.jwtAuthenticationConverter(new JwtRoleExtractor())));

        return http.build();
    }
}
