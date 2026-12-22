package com.ankit.librarymanagement.controller;

import com.ankit.librarymanagement.repository.BookRepository;
import com.ankit.librarymanagement.repository.StudentRepository;
import com.ankit.librarymanagement.repository.BookIssueRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final BookRepository bookRepository;
    private final StudentRepository studentRepository;
    private final BookIssueRepository bookIssueRepository;

    public DashboardController(
            BookRepository bookRepository,
            StudentRepository studentRepository,
            BookIssueRepository bookIssueRepository) {

        this.bookRepository = bookRepository;
        this.studentRepository = studentRepository;
        this.bookIssueRepository = bookIssueRepository;
    }

    @GetMapping("/")
    public String dashboard(Model model) {

        long totalBooks = bookRepository.count();
        long totalStudents = studentRepository.count();

        long issuedBooks = bookIssueRepository.countByStatus("ISSUED");
        long returnedBooks = bookIssueRepository.countByStatus("RETURNED");

        model.addAttribute("totalBooks", totalBooks);
        model.addAttribute("totalStudents", totalStudents);
        model.addAttribute("issuedBooks", issuedBooks);
        model.addAttribute("returnedBooks", returnedBooks);

        return "dashboard";
    }
}