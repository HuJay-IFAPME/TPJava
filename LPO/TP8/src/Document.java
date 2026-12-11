import java.util.ArrayList;

public class Document implements iDocument {
    protected int numDoc;
    protected String titre;
    protected int genre;
    protected boolean disponible;
    protected static int compteur = 0;

    public Document( String titre, int genre) {
        this.numDoc = compteur;
        this.titre = titre;
        this.genre = genre;
        this.disponible = true;
        compteur++;
    }

    public String toString() {
        return "Document: "+numDoc+"\n Titre: "+titre+"\n Genre: "+genre+"\n Disponibilité: "+disponible;
    }

    public int getGenre() {
        return genre;
    }

    public int getNumDoc() {
        return numDoc;
    }

    @Override
    public void rendreIndisponible() {
        this.disponible = false;
    }

    @Override
    public void rendreDisponible() {
        this.disponible = true;
    }
}
