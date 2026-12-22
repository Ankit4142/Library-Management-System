package com.ankit.librarymanagement.service;

import com.ankit.librarymanagement.entity.AppUser;
import com.ankit.librarymanagement.repository.AppUserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class StudentRegistrationService {

    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    public StudentRegistrationService(
            AppUserRepository appUserRepository,
            PasswordEncoder passwordEncoder) {

        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void registerStudent(
            String name,
            String email,
            String password) {

        if (appUserRepository.existsByEmail(email)) {
            throw new IllegalArgumentException(
                "This email is already registered."
            );
        }

        AppUser student = new AppUser();

        student.setName(name);
        student.setEmail(email);
        student.setPassword(passwordEncoder.encode(password));
        student.setRole("STUDENT");
        student.setEnabled(true);

        appUserRepository.save(student);
    }
}
