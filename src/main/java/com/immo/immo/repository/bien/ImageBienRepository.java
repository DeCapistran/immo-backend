package com.immo.immo.repository.bien;

import com.immo.immo.modele.bien.ImageBien;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ImageBienRepository extends JpaRepository<ImageBien, UUID> {
    List<ImageBien> findByBienIdOrderByOrdreAsc(UUID bienId);
    ImageBien findFirstByBienIdAndImagePrincipaleTrue(UUID bienId);
}
