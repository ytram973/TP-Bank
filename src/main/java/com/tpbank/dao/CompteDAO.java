package com.tpbank.dao;

import com.tpbank.config.DatabaseConnection;
import com.tpbank.model.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CompteDAO {
    // Connexion à la base de données
    private Connection conn = DatabaseConnection.getInstance().getConnection();

    // Recherche un compte par son numéro
    public Compte trouverCompteParNumero(String numero) {
        String sql = "SELECT * FROM comptes WHERE numero = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, numero);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                // Récupération du type et du paramètre spécifique
                String type = rs.getString("type_compte");
                double param = type.equals("COURANT") ? rs.getDouble("decouvert_autorise")
                        : rs.getDouble("taux_interet");

                // Création du compte via la factory
                Compte c = CompteFactory.creerCompte(type, rs.getString("numero"), rs.getDouble("solde"),
                        rs.getInt("client_id"), param);
                c.setId(rs.getInt("id"));
                return c;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Met à jour le solde d'un compte
    public void mettreAJourSolde(Compte c) throws SQLException {
        String sql = "UPDATE comptes SET solde = ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, c.getSolde());
            ps.setInt(2, c.getId());
            ps.executeUpdate();
        }
    }

    // Récupère tous les comptes d'un client
    public List<Compte> trouverComptesClient(int clientId) {
        List<Compte> liste = new ArrayList<>();
        String sql = "SELECT * FROM comptes WHERE client_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, clientId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String type = rs.getString("type_compte");
                double param = type.equals("COURANT") ? rs.getDouble("decouvert_autorise")
                        : rs.getDouble("taux_interet");
                Compte c = CompteFactory.creerCompte(type, rs.getString("numero"), rs.getDouble("solde"),
                        rs.getInt("client_id"), param);
                c.setId(rs.getInt("id"));
                liste.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }

    // Récupère tous les comptes de la base
    public List<Compte> trouverTousComptes() {
        List<Compte> liste = new ArrayList<>();
        String sql = "SELECT * FROM comptes";
        try (Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                String type = rs.getString("type_compte");
                double param = type.equals("COURANT") ? rs.getDouble("decouvert_autorise")
                        : rs.getDouble("taux_interet");
                Compte c = CompteFactory.creerCompte(type, rs.getString("numero"), rs.getDouble("solde"),
                        rs.getInt("client_id"), param);
                c.setId(rs.getInt("id"));
                liste.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }
}