package com.tpbank.model;

public class Client {
    // Attributs d'un client
    private int id;
    private String nom;
    private String prenom;

    // Constructeur
    public Client(int id, String nom, String prenom) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
    }
    
    // Getters (accès aux attributs)
    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
}