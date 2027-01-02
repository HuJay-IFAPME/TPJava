import java.util.*;

public class Sac {
    private List<Lettre> lettres;

    public Sac() {
        this.lettres = new ArrayList<>();
        // 1 point
        for (int i = 0; i < 9; i++)  lettres.add(new Lettre(1, 'A'));
        for (int i = 0; i < 15; i++) lettres.add(new Lettre(1, 'E'));
        for (int i = 0; i < 8; i++)  lettres.add(new Lettre(1, 'I'));
        for (int i = 0; i < 5; i++)  lettres.add(new Lettre(1, 'L'));
        for (int i = 0; i < 6; i++)  lettres.add(new Lettre(1, 'N'));
        for (int i = 0; i < 6; i++)  lettres.add(new Lettre(1, 'O'));
        for (int i = 0; i < 6; i++)  lettres.add(new Lettre(1, 'R'));
        for (int i = 0; i < 6; i++)  lettres.add(new Lettre(1, 'S'));
        for (int i = 0; i < 6; i++)  lettres.add(new Lettre(1, 'T'));
        for (int i = 0; i < 6; i++)  lettres.add(new Lettre(1, 'U'));

        // 2 points
        for (int i = 0; i < 3; i++)  lettres.add(new Lettre(2, 'D'));
        for (int i = 0; i < 2; i++)  lettres.add(new Lettre(2, 'G'));
        for (int i = 0; i < 3; i++)  lettres.add(new Lettre(2, 'M'));

        // 3 points
        for (int i = 0; i < 2; i++)  lettres.add(new Lettre(3, 'B'));
        for (int i = 0; i < 2; i++)  lettres.add(new Lettre(3, 'C'));
        for (int i = 0; i < 2; i++)  lettres.add(new Lettre(3, 'P'));

        // 4 points
        for (int i = 0; i < 2; i++)  lettres.add(new Lettre(4, 'F'));
        for (int i = 0; i < 2; i++)  lettres.add(new Lettre(4, 'H'));
        for (int i = 0; i < 2; i++)  lettres.add(new Lettre(4, 'V'));

        // 8 points
        lettres.add(new Lettre(8, 'J'));
        lettres.add(new Lettre(8, 'Q'));

        // 10 points
        lettres.add(new Lettre(10, 'K'));
        lettres.add(new Lettre(10, 'W'));
        lettres.add(new Lettre(10, 'X'));
        lettres.add(new Lettre(10, 'Y'));
        lettres.add(new Lettre(10, 'Z'));

        // 2 jokers
        for (int i = 0; i < 2; i++){
            lettres.add(new Lettre('*', '*', 0, true));
        }
    }

    public Lettre piocher(){
        if(estVide()){
            return null;
        }
        Random r = new Random();
        int aleatoire = r.nextInt(lettres.size());
        return lettres.remove(aleatoire);
    }

    public boolean estVide(){
        return lettres.isEmpty();
    }

    public int nbLettresRestantes(){
        return lettres.size();
    }

    public void ajouterLettre(List <Lettre> lettres){
        lettres.addAll(lettres);
    }
}
