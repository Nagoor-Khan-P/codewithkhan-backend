package com.codewithkhan.api;

import com.codewithkhan.api.entity.Role;
import com.codewithkhan.api.entity.User;
import com.codewithkhan.api.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.Instant;

@SpringBootApplication
public class CodeWithKhanBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(CodeWithKhanBackendApplication.class, args);
    }

    @Bean
    CommandLineRunner initAdminUser(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (!userRepository.existsByUsername("admin")) {
                User adminUser = User.builder()
                        .username("admin")
                        .password(passwordEncoder.encode("nagoorkhan@1"))
                        .firstName("Nagoor Khan")
                        .lastName("Patan")
                        .email("admin@codewithkhan.com")
                        .role(Role.ADMIN)
                        .createdAt(Instant.now())
                        .build();
                userRepository.save(adminUser);
            }
        };
    }

}
