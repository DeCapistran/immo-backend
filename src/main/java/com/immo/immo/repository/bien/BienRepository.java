package com.immo.immo.repository.bien;

import com.immo.immo.modele.bien.Bien;
import com.immo.immo.modele.enums.TypeBien;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface BienRepository extends JpaRepository<Bien, UUID> {
    List<Bien> findByAgentId(UUID agentId);
    List<Bien> findByLocalisationId(UUID localisationId);
    List<Bien> findByTypeBien(String typeBien);
    List<Bien> findByTypeBien(TypeBien typeBien);
}
