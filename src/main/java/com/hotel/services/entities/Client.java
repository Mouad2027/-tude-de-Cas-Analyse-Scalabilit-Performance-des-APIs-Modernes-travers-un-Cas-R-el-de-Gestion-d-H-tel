package com.hotel.performance.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

/**
 * Entity representing a client.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Client {

    /**
     * Unique identifier for the client.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long clientId;

    /**
     * The client's last name.
     */
    private String lastName;

    /**
     * The client's first name.
     */
    private String firstName;

    /**
     * The client's email address.
     */
    private String emailAddress;

    /**
     * The client's phone number.
     */
    private String phoneNumber;
}
