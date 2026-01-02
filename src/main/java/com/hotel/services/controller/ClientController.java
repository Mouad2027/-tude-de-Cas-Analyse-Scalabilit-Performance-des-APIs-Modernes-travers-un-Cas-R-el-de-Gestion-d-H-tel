package com.hotel.performance.controller;

import com.hotel.performance.model.Client;
import com.hotel.performance.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * Contrôleur REST pour la gestion des clients.
 * Expose des endpoints HTTP pour les opérations liées aux clients.
 * 
 * @author Goaichi Mouad
 * @version 1.0
 * @since 2026-01-02
 */
@RestController
@RequestMapping("/api/rest")
public class ClientController {

    /**
     * Service métier pour la gestion des opérations hôtelières.
     */
    @Autowired
    private HotelService hotelService;

    /**
     * Crée un nouveau client dans le système.
     * 
     * @param client Informations du client à créer
     * @return Le client créé avec son identifiant généré
     */
    @PostMapping("/clients")
    public Client createClient(@RequestBody Client client) {
        return hotelService.createClient(client);
    }
}
