public class CommandeArticle {
    private int commandeId;
    private int articleId;
    private int quantite;

    public CommandeArticle(int commandeId, int articleId, int quantite) {
        this.commandeId = commandeId;
        this.articleId = articleId;
        this.quantite = quantite;
    }

    public int getCommandeId() {
        return commandeId;
    }

    public void setCommandeId(int commandeId) {
        this.commandeId = commandeId;
    }

    public int getArticleId() {
        return articleId;
    }

    public void setArticleId(int articleId) {
        this.articleId = articleId;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }
}
