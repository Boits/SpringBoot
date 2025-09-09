package org.example2.security.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

//    private final PasswordEncoder passwordEncoder; //можно вернуть, когда работаем с SecurityConfig классом

    /**
     * Этот метод загружает пользователя по имени
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Здесь можно подключить базу данных для получения информации о пользователе
        if (username.equals("user")) {
            return User.withUsername("user")
                    .password(new BCryptPasswordEncoder().encode("user")) //passwordEncoder
                    .roles("USER")
                    .build();
        }
        if (username.equals("admin")) {
            return User.withUsername("admin")
                    .password(new BCryptPasswordEncoder().encode("admin")) //passwordEncoder
                    .roles("ADMIN")
                    .build();
        }
        throw new UsernameNotFoundException("User not found");
    }

    //new InMemoryUserDetailsManager(user, admin); //создает пользователя в памяти, обычно работаем с БД
}