package org.example.service;

import org.example.dto.ReservationRequest;
import org.example.dto.ReservationResponse;

import java.time.LocalDate;
import java.util.List;

public interface ReservationService {
    List<ReservationResponse> getAllReservations();
    List<ReservationResponse> getReservationsByClientId(Long clientId);
    List<ReservationResponse> getReservationsByDateRange(LocalDate startDate, LocalDate endDate);
    ReservationResponse getReservationById(Long id);
    ReservationResponse createReservation(ReservationRequest reservationRequest);
    ReservationResponse updateReservation(Long id, ReservationRequest reservationRequest);
    void cancelReservation(Long id);
    boolean isChambreAvailable(Long chambreId, LocalDate startDate, LocalDate endDate);
}
