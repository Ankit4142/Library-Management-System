package com.ankit.librarymanagement.service;

import com.ankit.librarymanagement.entity.Book;
import com.ankit.librarymanagement.entity.Student;
import com.ankit.librarymanagement.entity.BookIssue;

import com.ankit.librarymanagement.repository.BookRepository;
import com.ankit.librarymanagement.repository.StudentRepository;
import com.ankit.librarymanagement.repository.BookIssueRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class BookIssueService {

    private static final double FINE_PER_DAY = 5.0;

    private final BookIssueRepository bookIssueRepository;
    private final BookRepository bookRepository;
    private final StudentRepository studentRepository;

    public BookIssueService(
            BookIssueRepository bookIssueRepository,
            BookRepository bookRepository,
            StudentRepository studentRepository) {

        this.bookIssueRepository = bookIssueRepository;
        this.bookRepository = bookRepository;
        this.studentRepository = studentRepository;
    }

    // Issue Book
    @Transactional
    public BookIssue issueBook(Long bookId, Long studentId, LocalDate dueDate) {

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        if (book.getQuantity() <= 0) {
            throw new RuntimeException("Book is not available");
        }

        if (dueDate == null || dueDate.isBefore(LocalDate.now())) {
            throw new RuntimeException("Please select a valid due date");
        }

        book.setQuantity(book.getQuantity() - 1);
        bookRepository.save(book);

        BookIssue issue = new BookIssue();

        issue.setBook(book);
        issue.setStudent(student);
        issue.setIssueDate(LocalDate.now());
        issue.setDueDate(dueDate);
        issue.setStatus("ISSUED");
        issue.setFineAmount(0.0);
        issue.setPaymentStatus("NO_FINE");

        return bookIssueRepository.save(issue);
    }

    // Calculate Fine
    private double calculateFine(BookIssue issue, LocalDate calculationDate) {

        if (issue.getDueDate() == null) {
            return 0.0;
        }

        LocalDate endDate = calculationDate;

        if ("RETURNED".equals(issue.getStatus())
                && issue.getReturnDate() != null) {
            endDate = issue.getReturnDate();
        }

        if (!endDate.isAfter(issue.getDueDate())) {
            return 0.0;
        }

        long lateDays = ChronoUnit.DAYS.between(
                issue.getDueDate(), endDate
        );

        return lateDays * FINE_PER_DAY;
    }

    // Get All Issues with Automatic Fine and Payment Status
    public List<BookIssue> getAllIssues() {

        List<BookIssue> issues = bookIssueRepository.findAll();

        LocalDate today = LocalDate.now();

        for (BookIssue issue : issues) {

            double fine = calculateFine(issue, today);

            issue.setFineAmount(fine);

            if (fine <= 0) {

                issue.setPaymentStatus("NO_FINE");

            } else if (!"PAID".equals(issue.getPaymentStatus())) {

                issue.setPaymentStatus("UNPAID");
            }
        }

        return issues;
    }

    // Return Book with Final Fine Calculation
    @Transactional
    public void returnBook(Long issueId) {

        BookIssue issue = bookIssueRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue record not found"));

        if (!"ISSUED".equals(issue.getStatus())) {
            throw new RuntimeException("This book has already been returned");
        }

        LocalDate returnDate = LocalDate.now();

        double fineAmount = calculateFine(issue, returnDate);

        Book book = issue.getBook();

        book.setQuantity(book.getQuantity() + 1);
        bookRepository.save(book);

        issue.setReturnDate(returnDate);
        issue.setFineAmount(fineAmount);
        issue.setStatus("RETURNED");

        if (fineAmount <= 0) {
            issue.setPaymentStatus("NO_FINE");
        } else {
            issue.setPaymentStatus("UNPAID");
        }

        bookIssueRepository.save(issue);
    }

    // Mark Fine Payment as PAID
    @Transactional
    public void markFinePaid(Long issueId) {

        BookIssue issue = bookIssueRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue record not found"));

        if (!"RETURNED".equals(issue.getStatus())) {
            throw new RuntimeException(
                    "Fine payment can be marked only after book return"
            );
        }

        double finalFine = calculateFine(issue, LocalDate.now());

        issue.setFineAmount(finalFine);

        if (finalFine <= 0) {
            throw new RuntimeException("No fine is due for this book");
        }

        if ("PAID".equals(issue.getPaymentStatus())) {
            throw new RuntimeException("Fine is already marked as PAID");
        }

        issue.setPaymentStatus("PAID");

        bookIssueRepository.save(issue);
    }
}