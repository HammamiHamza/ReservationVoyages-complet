package com.Voyaga.ReservationVoyage.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

public record VoyageRequest(
        @NotBlank(message = "La destination est obligatoire")
        @Size(max = 150, message = "La destination ne doit pas dépasser 150 caractères")
        String destination,

        @Size(max = 2000, message = "La description ne doit pas dépasser 2000 caractères")
        String description,

        @NotNull(message = "La date de départ est obligatoire")
        LocalDate departureDate,

        @NotNull(message = "La date de retour est obligatoire")
        LocalDate returnDate,

        @NotNull(message = "Le prix est obligatoire")
        @DecimalMin(value = "0.01", message = "Le prix doit être supérieur à 0")
        BigDecimal price,

        @NotNull(message = "Le nombre de places est obligatoire")
        @Min(value = 1, message = "Il faut au moins 1 place")
        Integer availableSeats
) {}
