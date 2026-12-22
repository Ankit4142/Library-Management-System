package com.ankit.librarymanagement.controller;

import com.ankit.librarymanagement.entity.Book;
import com.ankit.librarymanagement.repository.BookRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/student")
public class StudentBookController {

    private final BookRepository bookRepository;

    public StudentBookController(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @GetMapping("/books")
    public String browseBooks(
            @RequestParam(required = false) String keyword,
            Model model) {

        List<Book> books;

        if (keyword != null && !keyword.trim().isEmpty()) {

            String search = keyword.trim();

            books = bookRepository
                    .findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCaseOrIsbnContainingIgnoreCase(
                            search, search, search
                    );

        } else {

            books = bookRepository.findAll();
        }

        model.addAttribute("books", books);
        model.addAttribute("keyword", keyword);

        return "student-books";
    }
}

