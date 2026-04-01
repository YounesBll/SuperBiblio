package com.example.SuperBiblio.repository;

import com.example.SuperBiblio.model.Auteur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Interface Repository pour l'entité Auteur.
 * * En étendant JpaRepository, Spring Boot génère automatiquement les méthodes
 * de manipulation de données (CRUD) : save(), findAll(), findById(), delete(), etc.
 * * Les paramètres de JpaRepository sont :
 * - Auteur : Le type de l'entité gérée.
 * - Long : Le type de la clé primaire (@Id) de l'entité.
 */
@Repository
public interface AuteurRepository extends JpaRepository<Auteur, Long> {
    // Tu pourrais ajouter ici des méthodes de recherche personnalisées, par exemple :
    // List<Auteur> findByNomContaining(String nom);
}