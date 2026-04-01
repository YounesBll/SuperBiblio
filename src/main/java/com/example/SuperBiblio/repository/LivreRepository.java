package com.example.SuperBiblio.repository;

import com.example.SuperBiblio.model.Livre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Interface Repository permettant d'effectuer les opérations CRUD sur l'entité Livre.
 * Hérite de JpaRepository pour bénéficier des méthodes de base (save, findById, findAll, etc.).
 */
@Repository
public interface LivreRepository extends JpaRepository<Livre, Long> {
}