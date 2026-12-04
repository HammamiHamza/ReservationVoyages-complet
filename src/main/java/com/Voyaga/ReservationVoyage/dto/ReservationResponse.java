package com.Voyaga.ReservationVoyage.dto;

import com.Voyaga.ReservationVoyage.model.Reservation;
import com.Voyaga.ReservationVoyage.model.ReservationStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record ReservationResponse(
        Long id,
        Long voyageId,
        String destination,
        LocalDate departureDate,
        LocalDate returnDate,
        int seats,
        BigDecimal totalPrice,
        ReservationStatus status,
        LocalDateTime createdAt,
        String userEmail
) {
    public static ReservationResponse from(Reservation r) {
        return new ReservationResponse(
                r.getId(),
                r.getVoyage().getId(),
                r.getVoyage().getDestination(),
                r.getVoyage().getDepartureDate(),
                r.getVoyage().getReturnDate(),
                r.getSeats(),
                r.getTotalPrice(),
                r.getStatus(),
                r.getCreatedAt(),
                r.getUser().getEmail()
        );
    }
}
