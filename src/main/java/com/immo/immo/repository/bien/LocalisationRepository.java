package com.immo.immo.repository.bien;

import com.immo.immo.modele.bien.Localisation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface LocalisationRepository extends JpaRepository<Localisation, UUID> {
    List<Localisation> findByVilleIgnoreCase(String ville);
    List<Localisation> findByCodePays(String codePays);
}
