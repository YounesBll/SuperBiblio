package com.example.SuperBiblio.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

/**
 * Représente la table 'AUTEUR' dans la base de données H2.
 */
@Entity
@Data // Génère automatiquement Getters, Setters, toString, etc. via Lombok
public class Auteur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false) // Le nom de l'auteur est obligatoire
    private String nom;

    /**
     * Relation bidirectionnelle : Un auteur possède plusieurs livres.
     * mappedBy désigne le nom du champ 'auteur' dans la classe Livre.
     */
    @OneToMany(mappedBy = "auteur", cascade = CascadeType.ALL)
    private List<Livre> livres;
}