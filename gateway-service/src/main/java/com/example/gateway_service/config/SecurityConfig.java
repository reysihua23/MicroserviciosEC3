package com.example.gateway_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    @Bean
    public SecurityWebFilterChain springSecurityFilterChain(ServerHttpSecurity http) {
        return http
                // Deshabilitar CSRF para APIs REST
                .csrf(csrf -> csrf.disable())

                // Configurar autorización de rutas
                .authorizeExchange(exchanges -> exchanges
                        // Rutas públicas (no requieren autenticación)
                        .pathMatchers("/health", "/fallback/**").permitAll()
                        // Todas las demás rutas - permisos manejados por JwtAuthenticationFilter
                        .anyExchange().permitAll()
                )

                // Deshabilitar formulario de login
                .formLogin(form -> form.disable())

                // Deshabilitar autenticación
                .httpBasic(basic -> basic.disable())

                .build();
    }
}