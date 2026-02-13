package com.tpbank.model;

public class CompteCourant extends Compte {
    // Attribut spécifique au compte courant
    private double decouvertAutorise;

    // Constructeur
    public CompteCourant(String numero, double solde, int clientId, double decouvertAutorise) {
        super(numero, solde, clientId); // Appel au constructeur de la classe parente
        this.decouvertAutorise = decouvertAutorise;
    }

    // Vérifie si un retrait est possible (avec découvert autorisé)
    @Override
    public boolean peutRetirer(double montant) {
        return (this.solde - montant) >= -decouvertAutorise;
    }

    // Retourne le type de compte
    @Override
    public String getType() { return "COURANT"; }
    
    // Getter spécifique
    public double getDecouvertAutorise() { return decouvertAutorise; }
}