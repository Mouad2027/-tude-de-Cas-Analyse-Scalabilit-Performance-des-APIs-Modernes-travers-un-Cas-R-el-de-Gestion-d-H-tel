package com.hotel.performance.config;

import com.hotel.performance.soap.SoapService;
import jakarta.xml.ws.Endpoint;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration Apache CXF pour l'exposition du service SOAP.
 * Cette classe configure l'endpoint SOAP pour les web services.
 * 
 * @author Goaichi Mouad
 * @version 1.0
 * @since 2026-01-02
 */
@Configuration
public class CxfConfig {

    /**
     * Bus CXF pour la gestion des transports et protocoles.
     */
    @Autowired
    private Bus bus;

    /**
     * Implémentation du service SOAP à exposer.
     */
    @Autowired
    private SoapService soapService;

    /**
     * Configure et publie l'endpoint SOAP pour les réservations.
     * 
     * @return L'endpoint SOAP configuré
     */
    @Bean
    public Endpoint endpoint() {
        EndpointImpl endpoint = new EndpointImpl(bus, soapService);
        endpoint.publish("/reservations");
        return endpoint;
    }
}
