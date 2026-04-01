package com.example.SuperBiblio.model;

import jakarta.persistence.*;
import lombok.Data;

/**
 * Représente la table 'LIVRE' dans la base de données H2.
 */
@Entity
@Data
public class Livre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titre;

    /**
     * Relation Many-To-One : Plusieurs livres sont écrits par un seul auteur.
     * JoinColumn définit la clé étrangère 'auteur_id' dans la table LIVRE.
     */
    @ManyToOne
    @JoinColumn(name = "auteur_id", nullable = false)
    private Auteur auteur;
}