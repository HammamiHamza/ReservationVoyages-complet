package com.Voyaga.ReservationVoyage.service;

import com.Voyaga.ReservationVoyage.dto.VoyageRequest;
import com.Voyaga.ReservationVoyage.dto.VoyageResponse;
import com.Voyaga.ReservationVoyage.model.Voyage;
import com.Voyaga.ReservationVoyage.repository.ReservationRepository;
import com.Voyaga.ReservationVoyage.repository.VoyageRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
public class VoyageService {

    private final VoyageRepository voyageRepository;
    private final ReservationRepository reservationRepository;

    public VoyageService(VoyageRepository voyageRepository, ReservationRepository reservationRepository) {
        this.voyageRepository = voyageRepository;
        this.reservationRepository = reservationRepository;
    }

    @Transactional(readOnly = true)
    public List<VoyageResponse> search(String destination) {
        List<Voyage> voyages = (destination == null || destination.isBlank())
                ? voyageRepository.findAllByOrderByDepartureDateAsc()
                : voyageRepository.findByDestinationContainingIgnoreCaseOrderByDepartureDateAsc(destination.trim());
        return voyages.stream().map(VoyageResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public VoyageResponse getById(Long id) {
        return VoyageResponse.from(findOrThrow(id));
    }

    @Transactional
    public VoyageResponse create(VoyageRequest request) {
        checkDates(request);
        if (request.departureDate().isBefore(LocalDate.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La date de départ ne peut pas être dans le passé");
        }
        Voyage voyage = new Voyage();
        apply(voyage, request);
        return VoyageResponse.from(voyageRepository.save(voyage));
    }

    @Transactional
    public VoyageResponse update(Long id, VoyageRequest request) {
        checkDates(request);
        Voyage voyage = findOrThrow(id);
        apply(voyage, request);
        return VoyageResponse.from(voyage); // enregistré automatiquement à la fin de la transaction
    }

    @Transactional
    public void delete(Long id) {
        Voyage voyage = findOrThrow(id);
        if (reservationRepository.existsByVoyageId(id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ce voyage a des réservations : suppression impossible");
        }
        voyageRepository.delete(voyage);
    }

    private Voyage findOrThrow(Long id) {
        return voyageRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Voyage introuvable"));
    }

    private void checkDates(VoyageRequest request) {
        if (!request.returnDate().isAfter(request.departureDate())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La date de retour doit être après la date de départ");
        }
    }

    private void apply(Voyage voyage, VoyageRequest request) {
        voyage.setDestination(request.destination().trim());
        voyage.setDescription(request.description());
        voyage.setDepartureDate(request.departureDate());
        voyage.setReturnDate(request.returnDate());
        voyage.setPrice(request.price());
        voyage.setAvailableSeats(request.availableSeats());
    }
}
