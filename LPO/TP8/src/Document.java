import java.util.ArrayList;

public class Document implements iDocument {
    protected int numDoc;
    protected String titre;
    protected int genre;
    protected boolean disponible;

    public Document(int numDoc, String titre, int genre) {
        this.numDoc = numDoc;
        this.titre = titre;
        this.genre = genre;
        this.disponible = true;
    }

    public String toString() {
        return "Document: "+numDoc+"\n Titre: "+titre+"\n Genre: "+genre+"\n Disponibilité: "+disponible;
    }

    public int getGenre() {
        return genre;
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
