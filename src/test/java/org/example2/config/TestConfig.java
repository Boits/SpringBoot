package org.example2.config;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Profile;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@TestConfiguration
@Profile("test")
@EnableWebSecurity
public class TestConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        // Настройка безопасности для тестирования
        http
                .csrf(AbstractHttpConfigurer::disable)  // Отключение CSRF для тестов
                .authorizeHttpRequests((requests) -> requests
                        .requestMatchers("/api/**", "/properties", "/actuator/**").permitAll()  // Разрешаем доступ без аутентификации
                        .anyRequest().authenticated()  // Все запросы требуют аутентификации
                )
                .httpBasic(httpBasic -> {
                }); // Используем Basic Authentication

        return http.build();
    }
}

