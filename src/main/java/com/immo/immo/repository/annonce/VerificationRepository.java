package com.immo.immo.repository.annonce;

import com.immo.immo.modele.annonce.Verification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface VerificationRepository extends JpaRepository<Verification, UUID> {
    List<Verification> findByUtilisateurId(UUID utilisateurId);
}
