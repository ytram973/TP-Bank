package com.tpbank.model;

import java.sql.Date;

public class Operation {
    // Attributs d'une opération bancaire
    private double montant;
    private String type; // "depot" ou "retrait"
    private Date date;

    // Constructeur pour nouvelle opération (sans date, sera générée par la BDD)
    public Operation(double montant, String type) {
        this.montant = montant;
        this.type = type;
    }

    // Constructeur pour opération existante (avec date, venant de la BDD)
    public Operation(double montant, String type, Date date) {
        this.montant = montant;
        this.type = type;
        this.date = date;
    }

    // Affichage des détails de l'opération
    @Override
    public String toString() {
        return "Operation{" +
                "montant=" + montant +
                ", type='" + type + '\'' +
                ", date=" + date +
                '}';
    }

    // Getters
    public double getMontant() { return montant; }
    public String getType() { return type; }
    public Date getDate() { return date; }
}