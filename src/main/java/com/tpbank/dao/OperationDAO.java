package com.tpbank.dao;

import com.tpbank.config.DatabaseConnection;
import com.tpbank.model.Operation;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OperationDAO {
    // Connexion à la base de données
    private Connection conn = DatabaseConnection.getInstance().getConnection();

    // Sauvegarde une opération en base
    public void enregistrer(Operation op, int compteId) throws SQLException {
        String sql = "INSERT INTO operations (montant, type_operation, compte_id) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, op.getMontant());
            ps.setString(2, op.getType());
            ps.setInt(3, compteId);
            ps.executeUpdate();
        }
    }
    
    // Récupère l'historique des opérations d'un compte (du plus récent au plus ancien)
    public List<Operation> lireHistorique(int compteId) {
        List<Operation> liste = new ArrayList<>();
        String sql = "SELECT * FROM operations WHERE compte_id = ? ORDER BY date_operation DESC";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, compteId);
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                liste.add(new Operation(
                    rs.getDouble("montant"), 
                    rs.getString("type_operation"),
                    rs.getDate("date_operation")
                ));
            }
        } catch (SQLException e) { 
            e.printStackTrace(); 
        }
        return liste;
    }
}