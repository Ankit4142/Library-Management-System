package com.ankit.librarymanagement.controller;

import com.ankit.librarymanagement.service.ReservationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping("/reservations")
    public String viewAllReservations(Model model) {
        model.addAttribute("reservations",
                reservationService.getAllReservations());
        return "reservations";
    }

    @PostMapping("/reservations/approve/{id}")
    public String approveReservation(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        try {
            reservationService.updateReservationStatus(id, "APPROVED");
            redirectAttributes.addFlashAttribute(
                    "successMessage", "Reservation Approved Successfully!");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute(
                    "errorMessage", e.getMessage());
        }

        return "redirect:/reservations";
    }

    @PostMapping("/reservations/reject/{id}")
    public String rejectReservation(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        try {
            reservationService.updateReservationStatus(id, "REJECTED");
            redirectAttributes.addFlashAttribute(
                    "successMessage", "Reservation Rejected Successfully!");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute(
                    "errorMessage", e.getMessage());
        }

        return "redirect:/reservations";
    }
}
