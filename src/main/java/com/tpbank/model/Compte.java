package com.tpbank.model;

public abstract class Compte {
    // Attributs communs à tous les comptes
    protected int id;
    protected String numero;
    protected double solde;
    protected int clientId;

    // Constructeur
    public Compte(String numero, double solde, int clientId) {
        this.numero = numero;
        this.solde = solde;
        this.clientId = clientId;
    }

    // Méthodes abstraites (à implémenter par les classes filles)
    public abstract boolean peutRetirer(double montant);
    public abstract String getType();

    // Getters et Setters communs
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNumero() { return numero; }
    public double getSolde() { return solde; }
    public void setSolde(double solde) { this.solde = solde; }
    public int getClientId() { return clientId; }

    // Affichage formaté d'un compte
    @Override
    public String toString() {
        return String.format("| ID: %d | N° %-10s | Solde: %10.2f€ | Client ID: %d", 
                            id, numero, solde, clientId);
    }
}