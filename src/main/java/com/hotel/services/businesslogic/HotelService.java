package com.hotel.performance.service;

import com.hotel.performance.model.Chambre;
import com.hotel.performance.model.Client;
import com.hotel.performance.model.Reservation;
import com.hotel.performance.repository.ChambreRepository;
import com.hotel.performance.repository.ClientRepository;
import com.hotel.performance.repository.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service métier pour la gestion des opérations hôtelières.
 * Cette classe contient la logique métier pour gérer les réservations, clients et chambres.
 * Elle sert de couche intermédiaire entre les contrôleurs et les repositories.
 * 
 * @author Goaichi Mouad
 * @version 1.0
 * @since 2026-01-02
 */
@Service
public class HotelService {

    /**
     * Repository pour l'accès aux données des réservations.
     */
    @Autowired
    private ReservationRepository reservationRepository;
    
    /**
     * Repository pour l'accès aux données des clients.
     */
    @Autowired
    private ClientRepository clientRepository;
    
    /**
     * Repository pour l'accès aux données des chambres.
     */
    @Autowired
    private ChambreRepository chambreRepository;

    /**
     * Crée une nouvelle réservation en associant un client et une chambre.
     * 
     * @param reservation Objet réservation contenant les dates et préférences
     * @param clientId Identifiant du client
     * @param chambreId Identifiant de la chambre
     * @return La réservation créée et persistée
     * @throws RuntimeException si le client ou la chambre n'existe pas
     */
    public Reservation createReservation(Reservation reservation, Long clientId, Long chambreId) {
        Client client = clientRepository.findById(clientId).orElseThrow(() -> new RuntimeException("Client not found"));
        Chambre chambre = chambreRepository.findById(chambreId)
                .orElseThrow(() -> new RuntimeException("Chambre not found"));
        reservation.setClient(client);
        reservation.setChambre(chambre);
        return reservationRepository.save(reservation);
    }

    /**
     * Récupère une réservation par son identifiant.
     * 
     * @param id Identifiant de la réservation
     * @return La réservation trouvée
     * @throws RuntimeException si la réservation n'existe pas
     */
    public Reservation getReservation(Long id) {
        return reservationRepository.findById(id).orElseThrow(() -> new RuntimeException("Reservation not found"));
    }

    /**
     * Récupère toutes les réservations existantes.
     * 
     * @return Liste complète des réservations
     */
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    /**
     * Met à jour les informations d'une réservation existante.
     * 
     * @param id Identifiant de la réservation à mettre à jour
     * @param reservationDetails Nouvelles données de la réservation
     * @return La réservation mise à jour
     */
    public Reservation updateReservation(Long id, Reservation reservationDetails) {
        Reservation reservation = getReservation(id);
        reservation.setDateDebut(reservationDetails.getDateDebut());
        reservation.setDateFin(reservationDetails.getDateFin());
        reservation.setPreferences(reservationDetails.getPreferences());
        return reservationRepository.save(reservation);
    }

    /**
     * Supprime une réservation de la base de données.
     * 
     * @param id Identifiant de la réservation à supprimer
     */
    public void deleteReservation(Long id) {
        reservationRepository.deleteById(id);
    }

    /**
     * Crée un nouveau client dans le système.
     * Méthode utilitaire pour générer des données de test.
     * 
     * @param client Objet client à créer
     * @return Le client créé avec son identifiant généré
     */
    public Client createClient(Client client) {
        return clientRepository.save(client);
    }

    /**
     * Crée une nouvelle chambre dans le système.
     * Méthode utilitaire pour générer des données de test.
     * 
     * @param chambre Objet chambre à créer
     * @return La chambre créée avec son identifiant généré
     */
    public Chambre createChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }
}
