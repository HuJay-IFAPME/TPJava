import java.util.*;

public class Joueur {
    private String nom;
    private int score;
    private Chevalet chevalet;

    public Joueur(String nom) {
        this.nom = nom;
        this.score = 0;
        this.chevalet = new Chevalet(new ArrayList<>());
    }

    public void ajouterPoints(int points) {
        score += points;
    }

    public int getScore() {
        return score;
    }

    public Chevalet getChevalet() {
        return chevalet;
    }
}
