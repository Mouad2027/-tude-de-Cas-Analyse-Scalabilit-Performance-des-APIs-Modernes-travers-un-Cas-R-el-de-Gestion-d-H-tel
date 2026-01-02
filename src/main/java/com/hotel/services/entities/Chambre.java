package com.hotel.performance.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

/**
 * Entité représentant une chambre d'hôtel.
 * Contient les informations essentielles sur une chambre : type, prix et disponibilité.
 * 
 * @author Goaichi Mouad
 * @version 1.0
 * @since 2026-01-02
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Chambre {
    
    /**
     * Identifiant unique de la chambre (clé primaire auto-générée).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    /**
     * Type de la chambre (ex: Simple, Double, Suite).
     */
    private String type;
    
    /**
     * Prix de la chambre par nuit.
     */
    private Double prix;
    
    /**
     * Indicateur de disponibilité de la chambre.
     */
    private Boolean disponible;
}
