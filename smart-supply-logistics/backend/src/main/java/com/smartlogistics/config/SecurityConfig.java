package com.smartlogistics.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Spring Security yapılandırması.
 *
 * Geliştirme aşamasında tüm endpoint'lere erişim açıktır.
 * İlerleyen aşamalarda JWT tabanlı kimlik doğrulama eklenecektir.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .cors(cors -> cors.configurationSource(
                        http.getSharedObject(org.springframework.web.cors.CorsConfigurationSource.class)
                ))
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/health").permitAll()
                        .anyRequest().permitAll() // Geliştirme aşaması — ileride kısıtlanacak
                );

        return http.build();
    }
}
