package com.Voyaga.ReservationVoyage;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Point d'entrée de l'application.
 * Spring scanne ce package et tous ses sous-packages :
 * controller, service, repository, model, dto et security.
 */
@SpringBootApplication
public class ReservationVoyageApplication {

    public static void main(String[] args) {
        SpringApplication.run(ReservationVoyageApplication.class, args);
    }
}
