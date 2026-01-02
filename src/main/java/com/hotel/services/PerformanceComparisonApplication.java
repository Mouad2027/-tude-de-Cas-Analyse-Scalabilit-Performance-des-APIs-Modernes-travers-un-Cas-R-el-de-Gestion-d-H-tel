package com.hotel.performance;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Application principale pour la comparaison de performances des APIs.
 * Cette application expose les mêmes fonctionnalités métier via REST, SOAP, GraphQL et gRPC
 * pour permettre une analyse comparative des performances.
 * 
 * @author Goaichi Mouad
 * @version 1.0
 * @since 2026-01-02
 */
@SpringBootApplication
public class PerformanceComparisonApplication {

	/**
	 * Point d'entrée principal de l'application Spring Boot.
	 * 
	 * @param args Arguments de la ligne de commande
	 */
	public static void main(String[] args) {
		SpringApplication.run(PerformanceComparisonApplication.class, args);
	}

}
