package com.hotel.performance.controller;

import com.hotel.performance.model.Reservation;
import com.hotel.performance.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

/**
 * Contrôleur GraphQL pour la gestion des réservations d'hôtel.
 * Expose des queries et mutations GraphQL pour une flexibilité maximale dans les requêtes.
 * 
 * @author Goaichi Mouad
 * @version 1.0
 * @since 2026-01-02
 */
@Controller
public class GraphqlController {

    /**
     * Service métier pour la gestion des opérations hôtelières.
     */
    @Autowired
    private HotelService hotelService;

    /**
     * Query GraphQL pour récupérer une réservation par son identifiant.
     * 
     * @param id Identifiant de la réservation
     * @return La réservation correspondante
     */
    @QueryMapping
    public Reservation getReservation(@Argument Long id) {
        return hotelService.getReservation(id);
    }

    /**
     * Query GraphQL pour récupérer toutes les réservations.
     * 
     * @return Liste de toutes les réservations
     */
    @QueryMapping
    public List<Reservation> getAllReservations() {
        return hotelService.getAllReservations();
    }

    /**
     * Mutation GraphQL pour créer une nouvelle réservation.
     * 
     * @param reservationInput Données d'entrée de la réservation
     * @param clientId Identifiant du client
     * @param chambreId Identifiant de la chambre
     * @return La réservation créée
     */
    @MutationMapping
    public Reservation createReservation(@Argument ReservationInput reservationInput, @Argument Long clientId,
            @Argument Long chambreId) {
        Reservation reservation = new Reservation();
        reservation.setDateDebut(reservationInput.dateDebut());
        reservation.setDateFin(reservationInput.dateFin());
        reservation.setPreferences(reservationInput.preferences());
        return hotelService.createReservation(reservation, clientId, chambreId);
    }

    /**
     * Mutation GraphQL pour mettre à jour une réservation.
     * 
     * @param id Identifiant de la réservation à mettre à jour
     * @param reservationInput Nouvelles données de la réservation
     * @return La réservation mise à jour
     */
    @MutationMapping
    public Reservation updateReservation(@Argument Long id, @Argument ReservationInput reservationInput) {
        Reservation reservation = new Reservation();
        reservation.setDateDebut(reservationInput.dateDebut());
        reservation.setDateFin(reservationInput.dateFin());
        reservation.setPreferences(reservationInput.preferences());
        return hotelService.updateReservation(id, reservation);
    }

    /**
     * Mutation GraphQL pour supprimer une réservation.
     * 
     * @param id Identifiant de la réservation à supprimer
     * @return true si la suppression a réussi
     */
    @MutationMapping
    public Boolean deleteReservation(@Argument Long id) {
        hotelService.deleteReservation(id);
        return true;
    }

    /**
     * Record représentant les données d'entrée pour une réservation via GraphQL.
     * 
     * @param dateDebut Date de début de la réservation
     * @param dateFin Date de fin de la réservation
     * @param preferences Préférences du client
     */
    record ReservationInput(String dateDebut, String dateFin, String preferences) {
    }
}
