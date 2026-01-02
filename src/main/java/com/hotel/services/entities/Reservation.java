package com.hotel.performance.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

/**
 * Entity representing a hotel reservation.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Reservation {

    /**
     * Unique identifier for the reservation.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reservationId;

    /**
     * The client associated with the reservation.
     */
    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client associatedClient;

    /**
     * The room associated with the reservation.
     */
    @ManyToOne
    @JoinColumn(name = "chambre_id")
    private Chambre associatedRoom;

    /**
     * Start date of the reservation.
     */
    private String startDate;

    /**
     * End date of the reservation.
     */
    private String endDate;

    /**
     * Additional preferences for the reservation.
     */
    private String additionalPreferences;
}
