import java.sql.*;
import java.util.*;

public class DAOClient {

    public void ajouter(Client c) throws SQLException {
        String sql = "INSERT INTO clients (IdClient, Nom, Prenom, Email) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = Connexion.getConnexion().prepareStatement(sql)) {
            ps.setInt(1, c.getIdClient());
            ps.setString(2, c.getNom());
            ps.setString(3, c.getPrenom());
            ps.setString(4, c.getEmail());
            ps.executeUpdate();
        }
    }

    public List<Client> lister() throws SQLException {
        List<Client> clients = new ArrayList<>();
        String sql = "SELECT * FROM clients";
        try (PreparedStatement ps = Connexion.getConnexion().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                clients.add(new Client(rs.getInt("IdClient"), rs.getString("Nom"),
                        rs.getString("Prenom"), rs.getString("Email")));
            }
        }
        return clients;
    }

    public void modifier(Client c) throws SQLException {
        String sql = "UPDATE clients SET Nom = ?, Prenom = ?, Email = ? WHERE IdClient = ?";
        try (PreparedStatement ps = Connexion.getConnexion().prepareStatement(sql)) {
            ps.setString(1, c.getNom());
            ps.setString(2, c.getPrenom());
            ps.setString(3, c.getEmail());
            ps.setInt(4, c.getIdClient());
            ps.executeUpdate();
        }
    }

    public void supprimer(int idClient) throws SQLException {
        String sql = "DELETE FROM clients WHERE IdClient = ?";
        try (PreparedStatement ps = Connexion.getConnexion().prepareStatement(sql)) {
            ps.setInt(1, idClient);
            ps.executeUpdate();
        }
    }
}