package org.example2.security.oauth2.resource_server;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.web.SecurityFilterChain;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Конфигурация цепочки фильтров безопасности с OAuth2 аутентификацией
 * Authorization: Bearer <your-access-token>
 * <p>
 * Не нужно настраивать PasswordEncoder, AuthenticationManager и UserDetailsService,
 * если вы используете стандартные механизмы OAuth2.
 * Вместо этого вы просто конфигурируете сам OAuth2 клиент и указываете параметры провайдера.
 * <p>
 * 1 - Добавить зависимость в pom.xml
 * 2 - Добавьте настройки для вашего OAuth2 провайдера (] Google) в application.yml
 * 3 - Настроить конфигурацию SecurityFilterChain
 */
@Configuration
@EnableMethodSecurity // Включаем @PreAuthorize и @PostAuthorize
@EnableWebSecurity
public class SecurityOAuth2ResourceServerConfig {

    /**
     * 2 - Настройка OAuth2 Resource Server
     * Keycloak:
     * 1) Уже подписывает токены
     * 2) Уже хранит пользователей и пароли
     * 3) Выдаёт тебе готовый access_token
     * <p>
     * А Spring Boot:
     * 1) Проверяет подпись токена
     * 2) Извлекает из него данные и добавляет в SecurityContext
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(authz -> authz
                        .requestMatchers("/api/**", "/properties").permitAll()  // Разрешаем доступ к /api/*
                        .anyRequest().authenticated()  // Все остальные запросы требуют аутентификации
                )
//                .oauth2ResourceServer(resourceServer ->
//                        resourceServer.jwt(Customizer.withDefaults()) // Настройка проверки JWT
//                );
                .oauth2ResourceServer(resourceServer ->
                        resourceServer.jwt(jwt ->
                                jwt.jwtAuthenticationConverter(jwtAuthenticationConverter())
                                // Настройка проверки JWT и добавление ролей из токена, раньше спринг о них не знал
                        ));
        return http.build();
    }

    /**
     * Кастомный маппинг ролей из Keycloak токена
     */
    @Bean
    public JwtAuthenticationConverter jwtAuthenticationConverter() {
        JwtAuthenticationConverter converter = new JwtAuthenticationConverter();
        converter.setJwtGrantedAuthoritiesConverter(jwt -> {
            List<GrantedAuthority> authorities = new ArrayList<>();

            // Достаем роли из realm_access.roles
            Map<String, Object> realmAccess = jwt.getClaim("realm_access");
            if (realmAccess != null && realmAccess.containsKey("roles")) {
                List<String> roles = (List<String>) realmAccess.get("roles");
                roles.forEach(r -> authorities.add(new SimpleGrantedAuthority("ROLE_" + r)));
            }
            return authorities;

        });
        return converter;
    }
}
