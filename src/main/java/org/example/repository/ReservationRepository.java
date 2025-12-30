package org.example.repository;

import org.example.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByClientId(Long clientId);
    
    @Query("SELECT r FROM Reservation r WHERE r.chambre.id = :chambreId " +
           "AND ((r.dateDebut <= :endDate AND r.dateFin >= :startDate))")
    List<Reservation> findOverlappingReservations(
        @Param("chambreId") Long chambreId,
        @Param("startDate") LocalDate startDate,
        @Param("endDate") LocalDate endDate
    );
}
