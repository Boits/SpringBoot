//package org.example2.security.basic;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
//import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
//import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.web.SecurityFilterChain;
//import org.springframework.web.cors.CorsConfiguration;
//import org.springframework.web.cors.CorsConfigurationSource;
//import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
//
//import java.util.Arrays;
//import java.util.List;
//
//@Configuration
//@EnableWebSecurity
//@EnableMethodSecurity // Включаем @PreAuthorize и @PostAuthorize
//@RequiredArgsConstructor
//public class SecurityConfig {
//
//    private final UserDetailsService userDetailsService;
//
//    /*
//     extends WebSecurityConfigurerAdapter - устарело
//     убрали с Spring Security 5.7
//     */
//
//
//    /**
//     * 1 - Конфигурация цепочки фильтров безопасности через Form-based authentication
//     */
///*
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http
//                .authorizeHttpRequests((requests) -> requests
//                        .anyRequest().authenticated()  // Все запросы требуют аутентификации
//                )
//                .formLogin((form) -> form
//                        .loginPage("/login")  // Кастомная страница логина
//                        .permitAll()  // Разрешить доступ к странице логина для всех
//                )
//                .logout((logout) -> logout
//                        .permitAll()  // Разрешить логаут для всех
//                );
//        return http.build();
//    }
//*/
//
//    /**
//     * 2- Конфигурация цепочки фильтров безопасности через Basic Authentication
//     */
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http
//                .csrf(AbstractHttpConfigurer::disable)  // Отключаем CSRF через лямбду
//                .cors(cors -> cors.configurationSource(corsConfigurationSource())) // Включаем CORS
//                .authorizeHttpRequests((requests) -> requests
//                                .requestMatchers("/api/**", "/properties",
//                                        "/actuator/**", "/validate").permitAll()  // Разрешаем доступ без аутентификации
////                        .requestMatchers("/admin").hasRole("ADMIN") //или @EnableMethodSecurity + @PreAuthorize("hasRole('ADMIN')")
//                                .anyRequest().authenticated()  // Все запросы требуют аутентификации
//                )
//                .sessionManagement(sessionManagement -> sessionManagement
//                        .sessionFixation().migrateSession()  // Защита от атаки фиксации сессий
//                        .maximumSessions(1)  // Ограничиваем до 1 активной сессии
//                        .maxSessionsPreventsLogin(true)  // Предотвращаем новую сессию при достижении лимита
//                )
//                .httpBasic(httpBasic -> {
//                });  // Включаем Basic Authentication
//        return http.build();
//    }
//
//    @Bean
//    public CorsConfigurationSource corsConfigurationSource() {
//        CorsConfiguration configuration = new CorsConfiguration();
//        configuration.setAllowedOrigins(List.of("http://localhost:8080")); // Разрешенные домены
//        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE")); // Разрешенные методы
//        configuration.setAllowedHeaders(List.of("Authorization", "Content-Type")); // Разрешенные заголовки
//        configuration.setAllowCredentials(true); // Разрешить отправку учетных данных
//        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
//        source.registerCorsConfiguration("/**", configuration); // Применить к всем URL
//        return source;
//    }
//
//    // Бин для шифрования паролей
//    @Bean
//    public PasswordEncoder passwordEncoder() {
//        return new BCryptPasswordEncoder(); // Используем BCrypt для шифрования паролей
//    }
//
//    @Bean
//    public DaoAuthenticationProvider daoAuthenticationProvider() {
//        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
//        provider.setUserDetailsService(userDetailsService);
//        provider.setPasswordEncoder(passwordEncoder());
//        return provider;
//    }
//
//    // Создание AuthenticationManager
//    @Bean
//    public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
//        return http.getSharedObject(AuthenticationManagerBuilder.class)
//                .authenticationProvider(daoAuthenticationProvider())
//                .build();
//    }
//}
