package com.ankit.librarymanagement.controller;

import com.ankit.librarymanagement.entity.BookIssue;
import com.ankit.librarymanagement.repository.BookRepository;
import com.ankit.librarymanagement.repository.StudentRepository;
import com.ankit.librarymanagement.service.BookIssueService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/issue-books")
public class BookIssueController {

    private final BookIssueService bookIssueService;
    private final BookRepository bookRepository;
    private final StudentRepository studentRepository;

    public BookIssueController(
            BookIssueService bookIssueService,
            BookRepository bookRepository,
            StudentRepository studentRepository) {

        this.bookIssueService = bookIssueService;
        this.bookRepository = bookRepository;
        this.studentRepository = studentRepository;
    }

    // Show Issue Book Form
    @GetMapping("/add")
    public String showIssueForm(Model model) {

        model.addAttribute("books", bookRepository.findAll());
        model.addAttribute("students", studentRepository.findAll());
        model.addAttribute("today", LocalDate.now());

        return "issue-book";
    }

    // Save Issued Book
    @PostMapping("/save")
    public String issueBook(
            @RequestParam Long bookId,
            @RequestParam Long studentId,
            @RequestParam LocalDate dueDate) {

        bookIssueService.issueBook(bookId, studentId, dueDate);

        return "redirect:/issue-books";
    }

    // View All Issued Books
    @GetMapping
    public String viewIssuedBooks(Model model) {

        model.addAttribute("issues", bookIssueService.getAllIssues());

        return "issue-books";
    }

    // Return Book
    @PostMapping("/return/{id}")
    public String returnBook(@PathVariable Long id) {

        bookIssueService.returnBook(id);

        return "redirect:/issue-books";
    }

    // Fine Management
    @GetMapping("/fines")
    public String viewFineManagement(Model model) {

        List<BookIssue> issues = bookIssueService.getAllIssues();

        double totalFine = issues.stream()
                .mapToDouble(BookIssue::getFineAmount)
                .sum();

        model.addAttribute("issues", issues);
        model.addAttribute("totalFine", totalFine);

        return "fine-management";
    }

    // Mark Fine as PAID
    @PostMapping("/mark-paid/{id}")
    public String markFinePaid(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        try {
            bookIssueService.markFinePaid(id);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Fine Payment Marked as PAID Successfully!"
            );

        } catch (RuntimeException e) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    e.getMessage()
            );
        }

        return "redirect:/issue-books/fines";
    }
}