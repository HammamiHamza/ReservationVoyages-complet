package com.Voyaga.ReservationVoyage.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record ReservationRequest(
        @NotNull(message = "Le voyage est obligatoire")
        Long voyageId,

        @NotNull(message = "Le nombre de places est obligatoire")
        @Min(value = 1, message = "Il faut réserver au moins 1 place")
        @Max(value = 10, message = "Maximum 10 places par réservation")
        Integer seats
) {}
