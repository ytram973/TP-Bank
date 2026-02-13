package com.tpbank.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static DatabaseConnection instance;
    private Connection connection;

    // Paramètres de connexion à la BDD
    private final String url = "jdbc:mariadb://localhost:4000/tpbank"; 
    private final String user = "root";
    private final String password = "fms2025";

    // Constructeur privé (pattern Singleton)
    private DatabaseConnection() {
        try {
            // Chargement du driver MariaDB
            Class.forName("org.mariadb.jdbc.Driver"); 
            
            // Établissement de la connexion
            this.connection = DriverManager.getConnection(url, user, password);
            
            System.out.println("Connexion réussie à MariaDB");
        } catch (ClassNotFoundException e) {
            System.err.println("Driver MariaDB non trouvé");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Échec de connexion - Vérifie que MariaDB est démarré");
            e.printStackTrace();
        }
    }

    // Retourne l'instance unique (crée une nouvelle si fermée ou inexistante)
    public static DatabaseConnection getInstance() {
        try {
            if (instance == null || instance.getConnection() == null || instance.getConnection().isClosed()) {
                instance = new DatabaseConnection();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return instance;
    }

    // Getter pour la connexion
    public Connection getConnection() {
        return connection;
    }
}