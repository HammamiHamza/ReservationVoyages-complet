package com.Voyaga.ReservationVoyage.dto;

import com.Voyaga.ReservationVoyage.model.Voyage;

import java.math.BigDecimal;
import java.time.LocalDate;

public record VoyageResponse(
        Long id,
        String destination,
        String description,
        LocalDate departureDate,
        LocalDate returnDate,
        BigDecimal price,
        int availableSeats
) {
    public static VoyageResponse from(Voyage v) {
        return new VoyageResponse(
                v.getId(),
                v.getDestination(),
                v.getDescription(),
                v.getDepartureDate(),
                v.getReturnDate(),
                v.getPrice(),
                v.getAvailableSeats()
        );
    }
}
