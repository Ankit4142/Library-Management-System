package com.ankit.librarymanagement.controller;

import com.ankit.librarymanagement.entity.BookIssue;
import com.ankit.librarymanagement.repository.BookIssueRepository;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Controller
@RequestMapping("/student")
public class StudentIssueController {

    private static final double FINE_PER_DAY = 5.0;

    private final BookIssueRepository bookIssueRepository;

    public StudentIssueController(BookIssueRepository bookIssueRepository) {
        this.bookIssueRepository = bookIssueRepository;
    }

    @GetMapping("/my-books")
    public String myIssuedBooks(Authentication authentication, Model model) {

        String email = authentication.getName();

        List<BookIssue> bookIssues =
                bookIssueRepository.findByStudent_EmailOrderByIssueDateDesc(email);

        double totalFineDue = 0.0;

        for (BookIssue issue : bookIssues) {

            double fine = calculateFine(issue);

            issue.setFineAmount(fine);

            if (fine > 0 && !"PAID".equals(issue.getPaymentStatus())) {
                totalFineDue += fine;
            }
        }

        model.addAttribute("bookIssues", bookIssues);
        model.addAttribute("totalFineDue", totalFineDue);

        return "student-my-books";
    }

    // Student Fine Payment History

    @GetMapping("/fine-history")
    public String fineHistory(Authentication authentication, Model model) {

        String email = authentication.getName();

        List<BookIssue> bookIssues =
                bookIssueRepository.findByStudent_EmailOrderByIssueDateDesc(email);

        double totalFine = 0.0;
        double paidFine = 0.0;
        double unpaidFine = 0.0;

        for (BookIssue issue : bookIssues) {

            double fine = calculateFine(issue);

            issue.setFineAmount(fine);

            if (fine <= 0) {

                issue.setPaymentStatus("NO_FINE");

            } else if ("PAID".equals(issue.getPaymentStatus())) {

                paidFine += fine;

            } else {

                issue.setPaymentStatus("UNPAID");
                unpaidFine += fine;
            }

            totalFine += fine;
        }

        model.addAttribute("bookIssues", bookIssues);
        model.addAttribute("totalFine", totalFine);
        model.addAttribute("paidFine", paidFine);
        model.addAttribute("unpaidFine", unpaidFine);

        return "student-fine-history";
    }

    // Fine Calculation Method

    private double calculateFine(BookIssue issue) {

        if (issue.getDueDate() == null) {
            return 0.0;
        }

        LocalDate endDate = LocalDate.now();

        if ("RETURNED".equals(issue.getStatus())
                && issue.getReturnDate() != null) {

            endDate = issue.getReturnDate();
        }

        if (endDate.isAfter(issue.getDueDate())) {

            long lateDays = ChronoUnit.DAYS.between(
                    issue.getDueDate(), endDate
            );

            return lateDays * FINE_PER_DAY;
        }

        return 0.0;
    }
}