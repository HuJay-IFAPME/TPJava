import java.sql.*;
import java.util.*;

public class DAOCommande {
    public void ajouter(Commande c) throws SQLException {
        String sql = "INSERT INTO commandes (IdCommande, NumCommande, `Date`, ClientId) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = Connexion.getConnexion().prepareStatement(sql)) {
            ps.setInt(1, c.getIdCommande());
            ps.setString(2, c.getNumCommande());
            ps.setTimestamp(3, Timestamp.valueOf(c.getDate()));
            ps.setInt(4, c.getClientId());
            ps.executeUpdate();
        }
    }

    public List<Commande> lister() throws SQLException {
        List<Commande> commandes = new ArrayList<>();
        String sql = "SELECT * FROM commandes";
        try (PreparedStatement ps = Connexion.getConnexion().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                commandes.add(new Commande(rs.getInt("IdCommande"), rs.getString("NumCommande"),
                        rs.getTimestamp("Date").toLocalDateTime(), rs.getInt("ClientId")));
            }
        }
        return commandes;
    }

    public void modifier(Commande c) throws SQLException {
        String sql = "UPDATE commandes SET NumCommande = ?, `Date` = ?, ClientId = ? WHERE IdCommande = ?";
        try (PreparedStatement ps = Connexion.getConnexion().prepareStatement(sql)) {
            ps.setString(1, c.getNumCommande());
            ps.setTimestamp(2, Timestamp.valueOf(c.getDate()));
            ps.setInt(3, c.getClientId());
            ps.setInt(4, c.getIdCommande());
            ps.executeUpdate();
        }
    }

    public void supprimer(int idCommande) throws SQLException {
        String sql = "DELETE FROM commandes WHERE IdCommande = ?";
        try (PreparedStatement ps = Connexion.getConnexion().prepareStatement(sql)) {
            ps.setInt(1, idCommande);
            ps.executeUpdate();
        }
    }
}
