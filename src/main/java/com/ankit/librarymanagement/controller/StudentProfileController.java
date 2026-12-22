package com.ankit.librarymanagement.controller;

import com.ankit.librarymanagement.entity.Student;
import com.ankit.librarymanagement.repository.StudentRepository;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/student")
public class StudentProfileController {

    private final StudentRepository studentRepository;

    public StudentProfileController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @GetMapping("/profile")
    public String studentProfile(Authentication authentication, Model model) {

        String email = authentication.getName();

        Student student = studentRepository.findByEmail(email)
                .orElse(null);

        model.addAttribute("student", student);

        return "student-profile";
    }

    @GetMapping("/profile/edit")
    public String editProfile(Authentication authentication, Model model) {

        String email = authentication.getName();

        Student student = studentRepository.findByEmail(email)
                .orElse(null);

        if (student == null) {
            return "redirect:/student/profile";
        }

        model.addAttribute("student", student);

        return "edit-student-profile";
    }

    @PostMapping("/profile/update")
    public String updateProfile(
            Authentication authentication,
            @RequestParam String name,
            @RequestParam String phone,
            @RequestParam String course,
            RedirectAttributes redirectAttributes) {

        String email = authentication.getName();

        Student student = studentRepository.findByEmail(email)
                .orElse(null);

        if (student == null) {
            return "redirect:/student/profile";
        }

        student.setName(name.trim());
        student.setPhone(phone.trim());
        student.setCourse(course.trim());

        studentRepository.save(student);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Profile Updated Successfully!"
        );

        return "redirect:/student/profile";
    }
}