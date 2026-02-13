package com.tpbank.model;

public class CompteFactory {
    // Fabrique qui crée le bon type de compte selon le type demandé
    public static Compte creerCompte(String type, String numero, double solde, int clientId, double paramSpecifique) {
        if (type.equalsIgnoreCase("COURANT")) {
            return new CompteCourant(numero, solde, clientId, paramSpecifique); // param = découvert
        } else if (type.equalsIgnoreCase("EPARGNE")) {
            return new CompteEpargne(numero, solde, clientId, paramSpecifique); // param = taux
        }
        // Si le type n'existe pas, on lance une erreur
        throw new IllegalArgumentException("Type de compte inconnu : " + type);
    }
}