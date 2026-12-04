package com.Voyaga.ReservationVoyage.repository;

import com.Voyaga.ReservationVoyage.model.Reservation;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    @EntityGraph(attributePaths = {"voyage", "user"})
    List<Reservation> findByUserIdOrderByCreatedAtDesc(Long userId);

    @EntityGraph(attributePaths = {"voyage", "user"})
    List<Reservation> findAllByOrderByCreatedAtDesc();

    boolean existsByVoyageId(Long voyageId);
}
