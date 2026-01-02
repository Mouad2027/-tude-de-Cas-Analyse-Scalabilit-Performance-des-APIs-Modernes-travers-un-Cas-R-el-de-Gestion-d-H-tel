package com.hotel.performance.repository;

import com.hotel.performance.model.Chambre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository pour l'accès aux données des chambres.
 * Fournit les opérations CRUD standards pour l'entité Chambre via Spring Data JPA.
 * 
 * @author Goaichi Mouad
 * @version 1.0
 * @since 2026-01-02
 */
@Repository
public interface ChambreRepository extends JpaRepository<Chambre, Long> {
}
