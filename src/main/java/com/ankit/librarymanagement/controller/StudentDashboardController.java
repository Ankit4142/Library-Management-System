package com.ankit.librarymanagement.controller;

import com.ankit.librarymanagement.entity.Student;
import com.ankit.librarymanagement.repository.StudentRepository;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StudentDashboardController {

    private final StudentRepository studentRepository;

    public StudentDashboardController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @GetMapping("/student/dashboard")
    public String studentDashboard(Authentication authentication, Model model) {

        String email = authentication.getName();

        Student student = studentRepository.findByEmail(email)
                .orElse(null);

        model.addAttribute("student", student);

        return "student-dashboard";
    }
}