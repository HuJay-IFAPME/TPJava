public class Livre {
    private int isbn;
    private String titre;
    private String edition;

    public Livre(int isbn, String titre, String edition) {
        this.isbn = isbn;
        this.titre = titre;
        this.edition = edition;
    }

    public String getTitre() {
        return titre;
    }

    public Livre getLivre(){
        return this;
    }

    public Livre clone(){
        return new Livre(isbn, titre, edition);
    }

    public int getIsbn() {
        return isbn;
    }
}
