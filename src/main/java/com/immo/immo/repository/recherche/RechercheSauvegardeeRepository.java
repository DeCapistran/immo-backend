package com.immo.immo.repository.recherche;

import com.immo.immo.modele.recherche.RechercheSauvegardee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface RechercheSauvegardeeRepository extends JpaRepository<RechercheSauvegardee, UUID> {
    List<RechercheSauvegardee> findByUtilisateurIdOrderByCreeLeDesc(UUID utilisateurId);
}
