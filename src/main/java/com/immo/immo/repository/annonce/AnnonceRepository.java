package com.immo.immo.repository.annonce;

import com.immo.immo.modele.annonce.Annonce;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AnnonceRepository extends JpaRepository<Annonce, UUID> {
    Annonce findByBienId(UUID bienId);
    Page<Annonce> findByStatut(String statut, Pageable pageable);
    Page<Annonce> findByTypeAnnonce(String typeAnnonce, Pageable pageable);
    Page<Annonce> findByStatutAndTypeAnnonce(String statut, String typeAnnonce, Pageable pageable);
}
