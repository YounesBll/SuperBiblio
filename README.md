# SuperBiblio 📚 - Système de Gestion de Bibliothèque

Ce projet est une application de démonstration développée avec **Spring Boot** et **JPA/Hibernate**. Il a été réalisé dans le cadre du cours de Développement d'Applications Web au **Cégep de Valleyfield**.

## 🚀 Fonctionnalités
- **Modélisation de données** : Relation One-to-Many entre Auteur et Livre.
- **Persistance** : Utilisation d'Hibernate pour la génération automatique du schéma SQL.
- **Base de données** : H2 en mémoire pour des tests rapides.
- **Initialisation** : Chargement automatique de données de test via `data.sql`.

## 🛠️ Technologies
- **Java 23**
- **Spring Boot 4.0.5**
- **Spring Data JPA**
- **Lombok** (pour un code plus propre)
- **H2 Database**

## 📖 Comment tester ?
1. Clonez le dépôt.
2. Lancez l'application via `SuperBiblioApplication.java`.
3. Accédez à la console H2 : `http://localhost:8080/h2-console`.
    - **JDBC URL** : `jdbc:h2:mem:superbiblio`
    - **User** : `sa` / **Password** : (vide)