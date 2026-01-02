package com.hotel.performance.grpc;

import com.hotel.performance.model.Reservation;
import com.hotel.performance.service.HotelService;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * Implémentation du service gRPC pour la gestion des réservations d'hôtel.
 * Cette classe expose les opérations CRUD via le protocole gRPC pour des performances optimales.
 * 
 * @author Goaichi Mouad
 * @version 1.0
 * @since 2026-01-02
 */
@GrpcService
public class GrpcServiceImpl extends HotelServiceGrpcGrpc.HotelServiceGrpcImplBase {

    /**
     * Service métier pour la gestion des opérations hôtelières.
     */
    @Autowired
    private HotelService hotelService;

    /**
     * Crée une nouvelle réservation via gRPC.
     * Traite la requête gRPC, crée la réservation et envoie la réponse au client.
     * 
     * @param request Requête de création contenant les détails de la réservation
     * @param responseObserver Observateur pour envoyer la réponse asynchrone
     */
    @Override
    public void createReservation(CreateReservationRequest request,
            StreamObserver<ReservationResponse> responseObserver) {
        Reservation reservation = new Reservation();
        reservation.setDateDebut(request.getDateDebut());
        reservation.setDateFin(request.getDateFin());
        reservation.setPreferences(request.getPreferences());

        Reservation saved = hotelService.createReservation(reservation, request.getClientId(), request.getChambreId());
        responseObserver.onNext(mapToResponse(saved));
        responseObserver.onCompleted();
    }

    /**
     * Récupère une réservation par son identifiant via gRPC.
     * 
     * @param request Requête contenant l'identifiant de la réservation
     * @param responseObserver Observateur pour envoyer la réponse asynchrone
     */
    @Override
    public void getReservation(GetReservationRequest request, StreamObserver<ReservationResponse> responseObserver) {
        Reservation reservation = hotelService.getReservation(request.getId());
        responseObserver.onNext(mapToResponse(reservation));
        responseObserver.onCompleted();
    }

    /**
     * Met à jour une réservation existante via gRPC.
     * 
     * @param request Requête contenant l'identifiant et les nouvelles données
     * @param responseObserver Observateur pour envoyer la réponse asynchrone
     */
    @Override
    public void updateReservation(UpdateReservationRequest request,
            StreamObserver<ReservationResponse> responseObserver) {
        Reservation reservation = new Reservation();
        reservation.setDateDebut(request.getDateDebut());
        reservation.setDateFin(request.getDateFin());
        reservation.setPreferences(request.getPreferences());

        Reservation updated = hotelService.updateReservation(request.getId(), reservation);
        responseObserver.onNext(mapToResponse(updated));
        responseObserver.onCompleted();
    }

    /**
     * Supprime une réservation via gRPC.
     * 
     * @param request Requête contenant l'identifiant de la réservation à supprimer
     * @param responseObserver Observateur pour envoyer la confirmation
     */
    @Override
    public void deleteReservation(DeleteReservationRequest request,
            StreamObserver<DeleteReservationResponse> responseObserver) {
        hotelService.deleteReservation(request.getId());
        responseObserver.onNext(DeleteReservationResponse.newBuilder().setSuccess(true).build());
        responseObserver.onCompleted();
    }

    /**
     * Convertit une entité Reservation en message gRPC ReservationResponse.
     * 
     * @param reservation L'entité réservation à convertir
     * @return Le message gRPC correspondant
     */
    private ReservationResponse mapToResponse(Reservation reservation) {
        return ReservationResponse.newBuilder()
                .setId(reservation.getId())
                .setClient(ClientResponse.newBuilder()
                        .setId(reservation.getClient().getId())
                        .setNom(reservation.getClient().getNom())
                        .setPrenom(reservation.getClient().getPrenom())
                        .setEmail(reservation.getClient().getEmail())
                        .setTelephone(reservation.getClient().getTelephone())
                        .build())
                .setChambre(ChambreResponse.newBuilder()
                        .setId(reservation.getChambre().getId())
                        .setType(reservation.getChambre().getType())
                        .setPrix(reservation.getChambre().getPrix())
                        .setDisponible(reservation.getChambre().getDisponible())
                        .build())
                .setDateDebut(reservation.getDateDebut())
                .setDateFin(reservation.getDateFin())
                .setPreferences(reservation.getPreferences())
                .build();
    }
}
