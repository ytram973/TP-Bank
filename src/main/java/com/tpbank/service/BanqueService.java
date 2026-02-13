package com.tpbank.service;

import com.tpbank.dao.CompteDAO;
import com.tpbank.dao.OperationDAO;
import com.tpbank.model.Compte;
import com.tpbank.model.Operation;

import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;

public class BanqueService {
    // Accès aux données
    private CompteDAO compteDAO = new CompteDAO();
    private OperationDAO operationDAO = new OperationDAO();

    // Ajoute de l'argent sur un compte
    public void effectuerDepot(String numeroCompte, double montant) throws Exception {
        // 1. Recherche du compte
        Compte c = compteDAO.trouverCompteParNumero(numeroCompte);
        if (c == null) throw new Exception("Compte introuvable");

        // 2. Mise à jour du solde
        c.setSolde(c.getSolde() + montant);
        
        try {
            // 3. Sauvegarde en base
            compteDAO.mettreAJourSolde(c);
            operationDAO.enregistrer(new Operation(montant, "DEPOT"), c.getId());
        } catch (SQLException e) {
            throw new Exception("Erreur technique : " + e.getMessage());
        }
    }

    // Retire de l'argent d'un compte
    public void effectuerRetrait(String numeroCompte, double montant) throws Exception {
        // 1. Recherche du compte
        Compte c = compteDAO.trouverCompteParNumero(numeroCompte);
        if (c == null) throw new Exception("Compte introuvable");

        // 2. Vérification du solde (selon type de compte)
        if (!c.peutRetirer(montant)) {
            throw new Exception("Solde insuffisant !");
        }

        // 3. Mise à jour du solde
        c.setSolde(c.getSolde() - montant);

        try {
            // 4. Sauvegarde en base
            compteDAO.mettreAJourSolde(c);
            operationDAO.enregistrer(new Operation(montant, "RETRAIT"), c.getId());
        } catch (SQLException e) {
            throw new Exception("Erreur technique : " + e.getMessage());
        }
    }
    
    // Récupère les comptes d'un client
    public List<Compte> getComptesClient(int clientId) {
        return compteDAO.trouverComptesClient(clientId);
    }

    // Récupère tous les comptes
    public List<Compte> getTousComptes() {
        return compteDAO.trouverTousComptes();
    }    
    
    // Récupère l'historique des opérations d'un compte
    public List<Operation> getHistorique(String numeroCompte) {
        Compte c = compteDAO.trouverCompteParNumero(numeroCompte);
        if(c != null) return operationDAO.lireHistorique(c.getId());
        return new ArrayList<>(); // Liste vide si compte inexistant
    }
}