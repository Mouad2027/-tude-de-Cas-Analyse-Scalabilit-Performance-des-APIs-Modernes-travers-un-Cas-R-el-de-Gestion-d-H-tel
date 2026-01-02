package com.hotel.performance.soap;

import com.hotel.performance.model.Reservation;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

import java.util.List;

/**
 * SOAP service interface for managing hotel reservations.
 */
@WebService
public interface SoapService {

    /**
     * Creates a new reservation.
     *
     * @param reservation The reservation details.
     * @param clientId The ID of the client.
     * @param roomId The ID of the room.
     * @return The created reservation.
     */
    @WebMethod
    Reservation createReservation(@WebParam(name = "reservation") Reservation reservation,
                                  @WebParam(name = "clientId") Long clientId,
                                  @WebParam(name = "roomId") Long roomId);

    /**
     * Retrieves a reservation by its ID.
     *
     * @param reservationId The ID of the reservation.
     * @return The reservation details.
     */
    @WebMethod
    Reservation getReservation(@WebParam(name = "reservationId") Long reservationId);

    /**
     * Retrieves all reservations.
     *
     * @return A list of all reservations.
     */
    @WebMethod
    List<Reservation> getAllReservations();

    /**
     * Updates an existing reservation.
     *
     * @param reservationId The ID of the reservation to update.
     * @param updatedReservation The updated reservation details.
     * @return The updated reservation.
     */
    @WebMethod
    Reservation updateReservation(@WebParam(name = "reservationId") Long reservationId,
                                  @WebParam(name = "updatedReservation") Reservation updatedReservation);

    /**
     * Deletes a reservation by its ID.
     *
     * @param reservationId The ID of the reservation to delete.
     */
    @WebMethod
    void deleteReservation(@WebParam(name = "reservationId") Long reservationId);
}
