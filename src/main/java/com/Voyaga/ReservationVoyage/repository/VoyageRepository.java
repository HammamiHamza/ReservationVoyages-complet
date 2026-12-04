package com.Voyaga.ReservationVoyage.repository;

import com.Voyaga.ReservationVoyage.model.Voyage;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface VoyageRepository extends JpaRepository<Voyage, Long> {

    List<Voyage> findAllByOrderByDepartureDateAsc();

    List<Voyage> findByDestinationContainingIgnoreCaseOrderByDepartureDateAsc(String destination);

    /** Verrouille la ligne pendant la transaction : empêche de vendre deux fois la même place. */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select v from Voyage v where v.id = :id")
    Optional<Voyage> findByIdForUpdate(@Param("id") Long id);
}
