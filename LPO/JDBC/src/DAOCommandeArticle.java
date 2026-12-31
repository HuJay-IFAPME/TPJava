import java.sql.*;
import java.util.*;

public class DAOCommandeArticle {

    public void ajouterArticle(CommandeArticle ca) throws SQLException {
        String sql = "INSERT INTO articlescommandes (CommandeId, ArticleId, Quantite) VALUES (?, ?, ?)";
        try (PreparedStatement ps = Connexion.getConnexion().prepareStatement(sql)) {
            ps.setInt(1, ca.getCommandeId());
            ps.setInt(2, ca.getArticleId());
            ps.setInt(3, ca.getQuantite());
            ps.executeUpdate();
        }
    }

    public List<CommandeArticle> lister() throws SQLException {
        List<CommandeArticle> lignes = new ArrayList<>();
        String sql = "SELECT * FROM articlescommandes";
        try (PreparedStatement ps = Connexion.getConnexion().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lignes.add(new CommandeArticle(rs.getInt("CommandeId"),
                        rs.getInt("ArticleId"), rs.getInt("Quantite")));
            }
        }
        return lignes;
    }

    public void modifierQuantite(CommandeArticle ca) throws SQLException {
        String sql = "UPDATE articlescommandes SET Quantite = ? WHERE CommandeId = ? AND ArticleId = ?";
        try (PreparedStatement ps = Connexion.getConnexion().prepareStatement(sql)) {
            ps.setInt(1, ca.getQuantite());
            ps.setInt(2, ca.getCommandeId());
            ps.setInt(3, ca.getArticleId());
            ps.executeUpdate();
        }
    }

    public void supprimerArticle(int commandeId, int articleId) throws SQLException {
        String sql = "DELETE FROM articlescommandes WHERE CommandeId = ? AND ArticleId = ?";
        try (PreparedStatement ps = Connexion.getConnexion().prepareStatement(sql)) {
            ps.setInt(1, commandeId);
            ps.setInt(2, articleId);
            ps.executeUpdate();
        }
    }

    public List<Article> listerArticlesDeCommande(int commandeId) throws SQLException {
        List<Article> articles = new ArrayList<>();
        String sql = "SELECT a.* FROM articles a "
                + "JOIN articlescommandes ac ON ac.ArticleId = a.IdArticle "
                + "WHERE ac.CommandeId = ?";
        try (PreparedStatement ps = Connexion.getConnexion().prepareStatement(sql)) {
            ps.setInt(1, commandeId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    articles.add(new Article(rs.getInt("IdArticle"), rs.getString("Nom"),
                            rs.getString("Description"), rs.getBigDecimal("PrixUnitaire"),
                            rs.getInt("Stock")));
                }
            }
        }
        return articles;
    }

    public List<Commande> listerCommandesAvecArticle(int articleId) throws SQLException {
        List<Commande> commandes = new ArrayList<>();
        String sql = "SELECT c.* FROM commandes c "
                + "JOIN articlescommandes ac ON ac.CommandeId = c.IdCommande "
                + "WHERE ac.ArticleId = ?";
        try (PreparedStatement ps = Connexion.getConnexion().prepareStatement(sql)) {
            ps.setInt(1, articleId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    commandes.add(new Commande(rs.getInt("IdCommande"), rs.getString("NumCommande"),
                            rs.getTimestamp("Date").toLocalDateTime(), rs.getInt("ClientId")));
                }
            }
        }
        return commandes;
    }
}