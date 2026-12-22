package com.ankit.librarymanagement.controller;

import com.ankit.librarymanagement.service.ReservationService;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/student")
public class StudentReservationController {

    private final ReservationService reservationService;

    public StudentReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping("/reservations")
    public String myReservations(Authentication authentication, Model model) {

        String email = authentication.getName();

        model.addAttribute(
                "reservations",
                reservationService.getStudentReservations(email)
        );

        return "student-reservations";
    }

    @PostMapping("/reservations/create")
    public String createReservation(
            @RequestParam Long bookId,
            Authentication authentication,
            RedirectAttributes redirectAttributes) {

        try {
            reservationService.createReservation(
                    bookId,
                    authentication.getName()
            );

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Book Reserved Successfully!"
            );

        } catch (IllegalArgumentException e) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    e.getMessage()
            );
        }

        return "redirect:/student/reservations";
    }
}
