package com.immo.immo.repository.bien;

import com.immo.immo.modele.bien.Agence;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AgenceRepository extends JpaRepository<Agence, UUID> {}
