package com.hotel.performance.controller;

import com.hotel.performance.model.Chambre;
import com.hotel.performance.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * Contrôleur REST pour la gestion des chambres.
 * Expose des endpoints HTTP pour les opérations liées aux chambres d'hôtel.
 * 
 * @author Goaichi Mouad
 * @version 1.0
 * @since 2026-01-02
 */
@RestController
@RequestMapping("/api/rest")
public class ChambreController {

    /**
     * Service métier pour la gestion des opérations hôtelières.
     */
    @Autowired
    private HotelService hotelService;

    /**
     * Crée une nouvelle chambre dans le système.
     * 
     * @param chambre Informations de la chambre à créer
     * @return La chambre créée avec son identifiant généré
     */
    @PostMapping("/chambres")
    public Chambre createChambre(@RequestBody Chambre chambre) {
        return hotelService.createChambre(chambre);
    }
}
