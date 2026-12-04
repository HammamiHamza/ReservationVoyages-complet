package com.Voyaga.ReservationVoyage.controller;

import com.Voyaga.ReservationVoyage.dto.VoyageRequest;
import com.Voyaga.ReservationVoyage.dto.VoyageResponse;
import com.Voyaga.ReservationVoyage.service.VoyageService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Consultation publique (GET). Création, modification et suppression réservées à l'ADMIN
 * (règle définie dans SecurityConfig).
 */
@RestController
@RequestMapping("/api/voyages")
public class VoyageController {

    private final VoyageService voyageService;

    public VoyageController(VoyageService voyageService) {
        this.voyageService = voyageService;
    }

    @GetMapping
    public List<VoyageResponse> list(@RequestParam(required = false) String destination) {
        return voyageService.search(destination);
    }

    @GetMapping("/{id}")
    public VoyageResponse get(@PathVariable Long id) {
        return voyageService.getById(id);
    }

    @PostMapping
    public ResponseEntity<VoyageResponse> create(@Valid @RequestBody VoyageRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(voyageService.create(request));
    }

    @PutMapping("/{id}")
    public VoyageResponse update(@PathVariable Long id, @Valid @RequestBody VoyageRequest request) {
        return voyageService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        voyageService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
