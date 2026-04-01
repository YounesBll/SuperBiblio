package com.example.SuperBiblio;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principale de l'application SuperBiblio.
 * L'annotation @SpringBootApplication active l'auto-configuration,
 * le scan des composants (Entity, Repository) et la configuration Spring Boot.
 */
@SpringBootApplication
public class SuperBiblioApplication {

    public static void main(String[] args) {
        // Lance le serveur embarqué Tomcat et initialise le contexte de l'application
        SpringApplication.run(SuperBiblioApplication.class, args);
    }
}