package com.hotel.performance.controller;

import com.hotel.performance.model.Reservation;
import com.hotel.performance.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Contrôleur REST pour la gestion des réservations d'hôtel.
 * Expose les endpoints HTTP suivant l'architecture REST pour créer, lire, mettre à jour et supprimer des réservations.
 * 
 * @author Goaichi Mouad
 * @version 1.0
 * @since 2026-01-02
 */
@RestController
@RequestMapping("/api/rest")
public class RestApiController {

    /**
     * Service métier pour la gestion des opérations hôtelières.
     */
    @Autowired
    private HotelService hotelService;

    /**
     * Crée une nouvelle réservation.
     * 
     * @param reservation Détails de la réservation à créer
     * @param clientId Identifiant du client
     * @param chambreId Identifiant de la chambre
     * @return La réservation créée avec son identifiant généré
     */
    @PostMapping("/reservations")
    public Reservation createReservation(@RequestBody Reservation reservation, @RequestParam Long clientId,
            @RequestParam Long chambreId) {
        return hotelService.createReservation(reservation, clientId, chambreId);
    }

    /**
     * Récupère une réservation par son identifiant.
     * 
     * @param id Identifiant de la réservation
     * @return La réservation correspondante
     */
    @GetMapping("/reservations/{id}")
    public Reservation getReservation(@PathVariable Long id) {
        return hotelService.getReservation(id);
    }

    /**
     * Récupère toutes les réservations.
     * 
     * @return Liste de toutes les réservations
     */
    @GetMapping("/reservations")
    public List<Reservation> getAllReservations() {
        return hotelService.getAllReservations();
    }

    /**
     * Met à jour une réservation existante.
     * 
     * @param id Identifiant de la réservation à mettre à jour
     * @param reservation Nouvelles données de la réservation
     * @return La réservation mise à jour
     */
    @PutMapping("/reservations/{id}")
    public Reservation updateReservation(@PathVariable Long id, @RequestBody Reservation reservation) {
        return hotelService.updateReservation(id, reservation);
    }

    /**
     * Supprime une réservation.
     * 
     * @param id Identifiant de la réservation à supprimer
     */
    @DeleteMapping("/reservations/{id}")
    public void deleteReservation(@PathVariable Long id) {
        hotelService.deleteReservation(id);
    }
}
