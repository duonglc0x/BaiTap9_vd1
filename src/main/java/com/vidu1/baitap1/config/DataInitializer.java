package com.vidu1.baitap1.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.vidu1.baitap1.entity.Role;
import com.vidu1.baitap1.entity.User;
import com.vidu1.baitap1.repository.RoleRepository;
import com.vidu1.baitap1.repository.UserRepository;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner initData(RoleRepository roles, UserRepository users, PasswordEncoder encoder,
            @Value("${app.demo.username}") String username,
            @Value("${app.demo.email}") String email,
            @Value("${app.demo.password}") String password) {
        return args -> {
            Role userRole = roles.findByName("ROLE_USER")
                .orElseGet(() -> roles.save(new Role("ROLE_USER")));
            if (users.findByUsername(username).isEmpty()) {
                users.save(new User(username, email, encoder.encode(password),
                    "Lê Châu Dưỡng", "/images/avatar-default.svg", userRole));
            }
        };
    }
}
