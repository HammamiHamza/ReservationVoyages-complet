package com.Voyaga.ReservationVoyage.controller;

import com.Voyaga.ReservationVoyage.dto.ReservationRequest;
import com.Voyaga.ReservationVoyage.dto.ReservationResponse;
import com.Voyaga.ReservationVoyage.model.Role;
import com.Voyaga.ReservationVoyage.model.User;
import com.Voyaga.ReservationVoyage.service.ReservationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    /** Réserver des places (utilisateur connecté). */
    @PostMapping("/reservations")
    public ResponseEntity<ReservationResponse> create(@AuthenticationPrincipal User user,
                                                      @Valid @RequestBody ReservationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reservationService.create(user.getId(), request));
    }

    /** Historique des réservations de l'utilisateur connecté. */
    @GetMapping("/reservations/me")
    public List<ReservationResponse> mine(@AuthenticationPrincipal User user) {
        return reservationService.findByUser(user.getId());
    }

    /** Annuler une réservation (la sienne, ou n'importe laquelle pour un ADMIN). */
    @PatchMapping("/reservations/{id}/cancel")
    public ReservationResponse cancel(@PathVariable Long id, @AuthenticationPrincipal User user) {
        return reservationService.cancel(id, user.getId(), user.getRole() == Role.ADMIN);
    }

    /** Toutes les réservations (ADMIN uniquement, voir SecurityConfig). */
    @GetMapping("/admin/reservations")
    public List<ReservationResponse> all() {
        return reservationService.findAll();
    }
}
