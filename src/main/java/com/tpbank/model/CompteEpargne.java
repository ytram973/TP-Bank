package com.tpbank.model;

public class CompteEpargne extends Compte {
    // Attribut spécifique au compte épargne
    private double tauxInteret;

    // Constructeur
    public CompteEpargne(String numero, double solde, int clientId, double tauxInteret) {
        super(numero, solde, clientId); // Appel au constructeur parent
        this.tauxInteret = tauxInteret;
    }

    // Vérifie si un retrait est possible (solde doit rester positif)
    @Override
    public boolean peutRetirer(double montant) {
        return (this.solde - montant) >= 0; // Pas de découvert autorisé
    }

    // Retourne le type de compte
    @Override
    public String getType() { return "EPARGNE"; }
    
    // Getter spécifique
    public double getTauxInteret() { return tauxInteret; }
}