package com.ankit.librarymanagement.service;

import com.ankit.librarymanagement.entity.Book;
import com.ankit.librarymanagement.entity.Reservation;
import com.ankit.librarymanagement.entity.Student;
import com.ankit.librarymanagement.repository.BookRepository;
import com.ankit.librarymanagement.repository.ReservationRepository;
import com.ankit.librarymanagement.repository.StudentRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final BookRepository bookRepository;
    private final StudentRepository studentRepository;

    public ReservationService(
            ReservationRepository reservationRepository,
            BookRepository bookRepository,
            StudentRepository studentRepository) {

        this.reservationRepository = reservationRepository;
        this.bookRepository = bookRepository;
        this.studentRepository = studentRepository;
    }

    // Create Reservation
    @Transactional
    public Reservation createReservation(Long bookId, String email) {

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Book not found!"));

        Student student = studentRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Student not found!"));

        if (book.getQuantity() <= 0) {
            throw new IllegalArgumentException("Book is currently unavailable!");
        }

        boolean alreadyReserved =
                reservationRepository.existsByBook_IdAndStudent_EmailAndStatus(
                        bookId, email, "PENDING"
                );

        if (alreadyReserved) {
            throw new IllegalArgumentException(
                    "You have already reserved this book!"
            );
        }

        Reservation reservation = new Reservation();

        reservation.setBook(book);
        reservation.setStudent(student);
        reservation.setReservationDate(LocalDate.now());
        reservation.setStatus("PENDING");

        return reservationRepository.save(reservation);
    }

    // Get Student Reservations
    public List<Reservation> getStudentReservations(String email) {
        return reservationRepository
                .findByStudent_EmailOrderByReservationDateDesc(email);
    }

    // Get All Reservations
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAllByOrderByReservationDateDesc();
    }

    // Approve or Reject Reservation
    @Transactional
    public void updateReservationStatus(Long id, String status) {

        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Reservation not found!"));

        if (!"PENDING".equals(reservation.getStatus())) {
            throw new IllegalArgumentException(
                    "This reservation has already been processed!");
        }

        if (!"APPROVED".equals(status) && !"REJECTED".equals(status)) {
            throw new IllegalArgumentException("Invalid reservation status!");
        }

        reservation.setStatus(status);
        reservationRepository.save(reservation);
    }
}
