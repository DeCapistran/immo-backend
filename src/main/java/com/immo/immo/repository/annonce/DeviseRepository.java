package com.immo.immo.repository.annonce;

import com.immo.immo.modele.annonce.Devise;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeviseRepository extends JpaRepository<Devise, String> {}
