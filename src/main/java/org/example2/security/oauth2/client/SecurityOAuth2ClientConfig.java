//package org.example2.security.oauth2.client;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.Customizer;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.web.SecurityFilterChain;
//
///**
// * Конфигурация цепочки фильтров безопасности с OAuth2 аутентификацией
// * Authorization: Bearer <your-access-token>
// * <p>
// * Не нужно настраивать PasswordEncoder, AuthenticationManager и UserDetailsService,
// * если вы используете стандартные механизмы OAuth2.
// * Вместо этого вы просто конфигурируете сам OAuth2 клиент и указываете параметры провайдера.
// * <p>
// * 1 - Добавить зависимость в pom.xml
// * 2 - Добавьте настройки для вашего OAuth2 провайдера (] Google) в application.yml
// * 3 - Настроить конфигурацию SecurityFilterChain
// */
//@Configuration
//@EnableWebSecurity
//public class SecurityOAuth2ClientConfig {
//
//    /**
//     * 1 - Настройка OAuth2 Client
//     */
//    @Bean
//    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//        http
//                .authorizeHttpRequests(authz -> authz
//                        .requestMatchers("/api/**", "/login", "/error").permitAll()  // Разрешаем доступ к /api/*
//                        .anyRequest().authenticated()  // Все остальные запросы требуют аутентификации
//                )
//                .oauth2Login(Customizer.withDefaults()); // подключает OIDC
//        return http.build();
//    }
//}
