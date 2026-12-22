package com.ankit.librarymanagement.config;

import com.ankit.librarymanagement.entity.AppUser;
import com.ankit.librarymanagement.repository.AppUserRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminDataInitializer {

    @Value("${app.admin.name}")
    private String adminName;

    @Value("${app.admin.email}")
    private String adminEmail;

    @Value("${app.admin.password}")
    private String adminPassword;

    @Bean
    public CommandLineRunner createDefaultAdmin(
            AppUserRepository repository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            AppUser admin = repository.findByEmail(adminEmail)
                    .orElseGet(AppUser::new);

            admin.setName(adminName);
            admin.setEmail(adminEmail);
            admin.setPassword(passwordEncoder.encode(adminPassword));
            admin.setRole("ADMIN");
            admin.setEnabled(true);

            repository.save(admin);

            System.out.println("Admin Account Password Reset Successfully!");
        };
    }
}