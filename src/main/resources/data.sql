-- Désactive temporairement les contraintes pour vider les tables proprement
SET REFERENTIAL_INTEGRITY FALSE;
TRUNCATE TABLE livre;
TRUNCATE TABLE auteur;
SET REFERENTIAL_INTEGRITY TRUE;

-- Insertion des auteurs (sans forcer l'ID pour laisser Hibernate gérer)
INSERT INTO auteur (nom) VALUES ('Younes');        -- Sera l'ID 1
INSERT INTO auteur (nom) VALUES ('J.K. Rowling'); -- Sera l'ID 2
INSERT INTO auteur (nom) VALUES ('Eiichiro Oda');  -- Sera l'ID 3

-- Insertion des livres liés aux IDs générés
INSERT INTO livre (titre, auteur_id) VALUES ('Maîtrise de Spring Boot 3', 1);
INSERT INTO livre (titre, auteur_id) VALUES ('Guide du Développeur Java', 1);
INSERT INTO livre (titre, auteur_id) VALUES ('Harry Potter à l''école des sorciers', 2);
INSERT INTO livre (titre, auteur_id) VALUES ('One Piece Tome 1', 3);