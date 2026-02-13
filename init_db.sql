-- 1. Création de la base
CREATE DATABASE IF NOT EXISTS tpbank;
USE tpbank;

-- 2. Nettoyage (au cas où)
DROP TABLE IF EXISTS operations;
DROP TABLE IF EXISTS comptes;
DROP TABLE IF EXISTS clients;

-- 3. Table Clients (Correspond à ta classe Client.java)
CREATE TABLE clients (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL
);

-- 4. Table Comptes (Correspond à tes classes Compte, CompteCourant, CompteEpargne)
CREATE TABLE comptes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    numero VARCHAR(50) NOT NULL UNIQUE,  -- Correspond à c.getNumero()
    solde DECIMAL(15,2) DEFAULT 0.0,     -- Correspond à c.getSolde()
    type_compte VARCHAR(20) NOT NULL,    -- 'COURANT' ou 'EPARGNE'
    client_id INT NOT NULL,              -- Lien vers le client
    
    -- Colonnes spécifiques aux sous-classes
    decouvert_autorise DECIMAL(15,2) DEFAULT 0.0, -- Pour CompteCourant
    taux_interet DECIMAL(5,4) DEFAULT 0.0,        -- Pour CompteEpargne
    
    FOREIGN KEY (client_id) REFERENCES clients(id)
);

-- 5. Table Operations (Correspond à ta classe Operation.java)
CREATE TABLE operations (
    id INT AUTO_INCREMENT PRIMARY KEY,
    date_operation DATETIME DEFAULT CURRENT_TIMESTAMP,
    montant DECIMAL(15,2) NOT NULL,
    type_operation VARCHAR(20) NOT NULL, -- 'DEPOT' ou 'RETRAIT'
    compte_id INT NOT NULL,
    FOREIGN KEY (compte_id) REFERENCES comptes(id)
);

-- --- DONNÉES DE TEST ---

-- Création de 2 clients
INSERT INTO clients (nom, prenom) VALUES 
('Dupont', 'Jean'),
('Martin', 'Sophie');

-- Création des comptes
-- Jean a un Compte Courant (id 1) avec 1000€ et 200€ de découvert
INSERT INTO comptes (numero, solde, type_compte, client_id, decouvert_autorise, taux_interet) 
VALUES ('CC-1001', 1000.00, 'COURANT', 1, 200.00, 0);

-- Sophie a un Compte Epargne (id 2) avec 5000€ et 2% d'intérêts
INSERT INTO comptes (numero, solde, type_compte, client_id, decouvert_autorise, taux_interet) 
VALUES ('CE-2002', 5000.00, 'EPARGNE', 2, 0, 0.02);

-- Quelques opérations historiques
INSERT INTO operations (date_operation, montant, type_operation, compte_id) VALUES
(NOW(), 1000.00, 'DEPOT', 1),
(NOW(), 5000.00, 'DEPOT', 2);