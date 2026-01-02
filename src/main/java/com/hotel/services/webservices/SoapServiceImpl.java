package com.hotel.performance.soap;

import com.hotel.performance.model.Reservation;
import com.hotel.performance.service.HotelService;
import jakarta.jws.WebService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementation of the SoapService interface for managing hotel reservations.
 */
@Service
@WebService(endpointInterface = "com.hotel.performance.soap.SoapService")
public class SoapServiceImpl implements SoapService {

    /**
     * Service for handling hotel operations.
     */
    @Autowired
    private HotelService hotelService;

    /**
     * Creates a new reservation.
     *
     * @param reservation The reservation details.
     * @param clientId The ID of the client.
     * @param roomId The ID of the room.
     * @return The created reservation.
     */
    @Override
    public Reservation createReservation(Reservation reservation, Long clientId, Long roomId) {
        return hotelService.createReservation(reservation, clientId, roomId);
    }

    /**
     * Retrieves a reservation by its ID.
     *
     * @param reservationId The ID of the reservation.
     * @return The reservation details.
     */
    @Override
    public Reservation getReservation(Long reservationId) {
        return hotelService.getReservation(reservationId);
    }

    /**
     * Retrieves all reservations.
     *
     * @return A list of all reservations.
     */
    @Override
    public List<Reservation> getAllReservations() {
        return hotelService.getAllReservations();
    }

    /**
     * Updates an existing reservation.
     *
     * @param reservationId The ID of the reservation to update.
     * @param updatedReservation The updated reservation details.
     * @return The updated reservation.
     */
    @Override
    public Reservation updateReservation(Long reservationId, Reservation updatedReservation) {
        return hotelService.updateReservation(reservationId, updatedReservation);
    }

    /**
     * Deletes a reservation by its ID.
     *
     * @param reservationId The ID of the reservation to delete.
     */
    @Override
    public void deleteReservation(Long reservationId) {
        hotelService.deleteReservation(reservationId);
    }
}
