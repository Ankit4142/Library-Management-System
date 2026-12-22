package com.ankit.librarymanagement.repository;

import com.ankit.librarymanagement.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByStudent_EmailOrderByReservationDateDesc(String email);

    List<Reservation> findAllByOrderByReservationDateDesc();

    boolean existsByBook_IdAndStudent_EmailAndStatus(
            Long bookId, String email, String status
    );
}
