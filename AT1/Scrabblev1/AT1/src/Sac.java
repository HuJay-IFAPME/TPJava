import java.util.*;

public class Sac {
    Map<Lettre, Integer> bag = new HashMap<>();

    public Sac() {
        initialiser();
    }

    private void initialiser() {
        // 1 point
        bag.put(new Lettre(1, 'A'), 9);
        bag.put(new Lettre(1, 'E'), 15);
        bag.put(new Lettre(1, 'I'), 8);
        bag.put(new Lettre(1, 'L'), 5);
        bag.put(new Lettre(1, 'N'), 6);
        bag.put(new Lettre(1, 'O'), 6);
        bag.put(new Lettre(1, 'R'), 6);
        bag.put(new Lettre(1, 'S'), 6);
        bag.put(new Lettre(1, 'T'), 6);
        bag.put(new Lettre(1, 'U'), 6);

        // 2 points
        bag.put(new Lettre(2, 'D'), 3);
        bag.put(new Lettre(2, 'G'), 2);
        bag.put(new Lettre(2, 'M'), 3);

        // 3 points
        bag.put(new Lettre(3, 'B'), 2);
        bag.put(new Lettre(3, 'C'), 2);
        bag.put(new Lettre(3, 'P'), 2);

        // 4 points
        bag.put(new Lettre(4, 'F'), 2);
        bag.put(new Lettre(4, 'H'), 2);
        bag.put(new Lettre(4, 'V'), 2);

        // 8 points
        bag.put(new Lettre(8, 'J'), 1);
        bag.put(new Lettre(8, 'Q'), 1);

        // 10 points
        bag.put(new Lettre(10, 'K'), 1);
        bag.put(new Lettre(10, 'W'), 1);
        bag.put(new Lettre(10, 'X'), 1);
        bag.put(new Lettre(10, 'Y'), 1);
        bag.put(new Lettre(10, 'Z'), 1);

        // Joker
        bag.put(new Lettre(0, '*'), 2);
    }

    public Lettre piocher(){
        if(estVide()){
            return null;
        }
        Random r = new Random();
        int aleatoire = r.nextInt(bag.size());
        bag.remove(aleatoire);

    }

    public boolean estVide(){
        return true;
    }

    public int nbLettresRestantes(){
        return bag.size();
    }

    public void ajouterLettre(List <Lettre> lettres){

    }
}
