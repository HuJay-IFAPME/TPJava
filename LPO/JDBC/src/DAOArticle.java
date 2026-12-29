import java.sql.*;
import java.util.*;

public class DAOArticle {

    public void ajouter(Article a) throws SQLException {
        String sql = "INSERT INTO articles (IdArticle, Nom, Description, PrixUnitaire, Stock) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = Connexion.getConnexion().prepareStatement(sql)) {
            ps.setInt(1, a.getIdArticle());
            ps.setString(2, a.getNom());
            ps.setString(3, a.getDescription());
            ps.setBigDecimal(4, a.getPrixUnitaire());
            ps.setInt(5, a.getStock());
            ps.executeUpdate();
        }
    }

    public List<Article> lister() throws SQLException {
        List<Article> articles = new ArrayList<>();
        String sql = "SELECT * FROM articles";
        try (PreparedStatement ps = Connexion.getConnexion().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                articles.add(new Article(rs.getInt("IdArticle"), rs.getString("Nom"),
                        rs.getString("Description"), rs.getBigDecimal("PrixUnitaire"),
                        rs.getInt("Stock")));
            }
        }
        return articles;
    }

    public void modifier(Article a) throws SQLException {
        String sql = "UPDATE articles SET Nom = ?, Description = ?, PrixUnitaire = ?, Stock = ? WHERE IdArticle = ?";
        try (PreparedStatement ps = Connexion.getConnexion().prepareStatement(sql)) {
            ps.setString(1, a.getNom());
            ps.setString(2, a.getDescription());
            ps.setBigDecimal(3, a.getPrixUnitaire());
            ps.setInt(4, a.getStock());
            ps.setInt(5, a.getIdArticle());
            ps.executeUpdate();
        }
    }

    public void supprimer(int idArticle) throws SQLException {
        String sql = "DELETE FROM articles WHERE IdArticle = ?";
        try (PreparedStatement ps = Connexion.getConnexion().prepareStatement(sql)) {
            ps.setInt(1, idArticle);
            ps.executeUpdate();
        }
    }
}
