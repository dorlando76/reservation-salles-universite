package com.university.reservation.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI universityReservationOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("API de Réservation de Salles Universitaires")
                .description("Documentation des endpoints REST pour la gestion des réservations de salles")
                .version("1.0.0")
                .contact(new Contact().name("Université X").email("contact@universitex.edu")));
    }
}
