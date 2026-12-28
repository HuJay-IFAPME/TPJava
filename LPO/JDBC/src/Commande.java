import java.time.LocalDateTime;

public class Commande {
    private int idCommande;
    private String numCommande;
    private java.time.LocalDateTime date;
    private int clientId;

    public Commande(int idCommande, String numCommande, LocalDateTime date, int clientId) {
        this.idCommande = idCommande;
        this.numCommande = numCommande;
        this.date = date;
        this.clientId = clientId;
    }

    public int getIdCommande() {
        return idCommande;
    }

    public void setIdCommande(int idCommande) {
        this.idCommande = idCommande;
    }

    public String getNumCommande() {
        return numCommande;
    }

    public void setNumCommande(String numCommande) {
        this.numCommande = numCommande;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }
}
