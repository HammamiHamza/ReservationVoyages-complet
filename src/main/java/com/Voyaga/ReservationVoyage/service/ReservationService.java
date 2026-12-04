package com.Voyaga.ReservationVoyage.service;

import com.Voyaga.ReservationVoyage.dto.ReservationRequest;
import com.Voyaga.ReservationVoyage.dto.ReservationResponse;
import com.Voyaga.ReservationVoyage.model.Reservation;
import com.Voyaga.ReservationVoyage.model.ReservationStatus;
import com.Voyaga.ReservationVoyage.model.User;
import com.Voyaga.ReservationVoyage.model.Voyage;
import com.Voyaga.ReservationVoyage.repository.ReservationRepository;
import com.Voyaga.ReservationVoyage.repository.UserRepository;
import com.Voyaga.ReservationVoyage.repository.VoyageRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final VoyageRepository voyageRepository;
    private final UserRepository userRepository;

    public ReservationService(ReservationRepository reservationRepository,
                              VoyageRepository voyageRepository,
                              UserRepository userRepository) {
        this.reservationRepository = reservationRepository;
        this.voyageRepository = voyageRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public ReservationResponse create(Long userId, ReservationRequest request) {
        // Verrou sur le voyage : deux clients ne peuvent pas prendre la dernière place en même temps
        Voyage voyage = voyageRepository.findByIdForUpdate(request.voyageId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Voyage introuvable"));

        if (voyage.getDepartureDate().isBefore(LocalDate.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ce voyage est déjà parti");
        }

        int seats = request.seats();
        if (seats > voyage.getAvailableSeats()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Places insuffisantes : il reste " + voyage.getAvailableSeats() + " place(s)");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Utilisateur introuvable"));

        voyage.setAvailableSeats(voyage.getAvailableSeats() - seats);

        Reservation reservation = new Reservation();
        reservation.setUser(user);
        reservation.setVoyage(voyage);
        reservation.setSeats(seats);
        reservation.setTotalPrice(voyage.getPrice().multiply(BigDecimal.valueOf(seats)));
        reservation.setStatus(ReservationStatus.CONFIRMED);
        reservationRepository.save(reservation);

        return ReservationResponse.from(reservation);
    }

    @Transactional
    public ReservationResponse cancel(Long reservationId, Long userId, boolean isAdmin) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Réservation introuvable"));

        // Un client ne peut annuler que ses propres réservations (on répond 404 pour ne rien révéler)
        if (!isAdmin && !reservation.getUser().getId().equals(userId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Réservation introuvable");
        }
        if (reservation.getStatus() == ReservationStatus.CANCELLED) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Cette réservation est déjà annulée");
        }

        Voyage voyage = voyageRepository.findByIdForUpdate(reservation.getVoyage().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Voyage introuvable"));
        if (voyage.getDepartureDate().isBefore(LocalDate.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Impossible d'annuler une réservation pour un voyage déjà parti");
        }

        voyage.setAvailableSeats(voyage.getAvailableSeats() + reservation.getSeats());
        reservation.setStatus(ReservationStatus.CANCELLED);

        return ReservationResponse.from(reservation);
    }

    @Transactional(readOnly = true)
    public List<ReservationResponse> findByUser(Long userId) {
        return reservationRepository.findByUserIdOrderByCreatedAtDesc(userId)
                .stream().map(ReservationResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public List<ReservationResponse> findAll() {
        return reservationRepository.findAllByOrderByCreatedAtDesc()
                .stream().map(ReservationResponse::from).toList();
    }
}
