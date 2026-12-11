package com.Voyaga.ReservationVoyage.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

/**
 * Documentation Swagger : http://localhost:8080/swagger-ui/index.html
 * Le bouton « Authorize » permet de coller un token JWT pour tester les routes protégées.
 */
@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "ReservationVoyage API",
                version = "1.0",
                description = "API REST de réservation de voyages : authentification JWT, voyages et réservations."),
        security = @SecurityRequirement(name = "bearerAuth"))
@SecurityScheme(
        name = "bearerAuth",
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",
        bearerFormat = "JWT")
public class OpenApiConfig {
}
