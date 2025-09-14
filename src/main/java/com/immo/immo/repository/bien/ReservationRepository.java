package com.immo.immo.repository.bien;

import com.immo.immo.modele.bien.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface ReservationRepository extends JpaRepository<Reservation, UUID> {
    List<Reservation> findByAnnonceId(UUID annonceId);
    List<Reservation> findByVoyageurId(UUID voyageurId);

    // utile pour vérifier chevauchements applicatifs si besoin en plus du trigger
    List<Reservation> findByAnnonceIdAndDateArriveeLessThanAndDateDepartGreaterThan(
            UUID annonceId, LocalDate endExclusive, LocalDate startExclusive);
}
