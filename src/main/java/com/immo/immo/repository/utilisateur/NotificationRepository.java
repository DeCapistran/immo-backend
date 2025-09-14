package com.immo.immo.repository.utilisateur;

import com.immo.immo.modele.utilisateur.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, UUID> {
    List<Notification> findByUtilisateurIdOrderByCreeLeDesc(UUID utilisateurId);
    long countByUtilisateurIdAndLuFalse(UUID utilisateurId);
}
