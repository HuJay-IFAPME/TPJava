import Exceptions.ChevaletPleinException;

import java.util.*;

public class Chevalet {
    private List <Lettre> lettres;
    private static final int CAPACITE = 7;

    public Chevalet(List<Lettre> lettres) {
        this.lettres = lettres;
    }

    public void ajouterLettre(Lettre l) throws ChevaletPleinException{
        if(lettres.size() <7) {
            lettres.add(l);
        }else {
            throw new ChevaletPleinException("Chevalet Plein");
        }
    }

    public void retirerLettre(Lettre l){
        lettres.remove(l);
    }

    public boolean estVide(){
        return lettres.isEmpty();
    }

    //Ajouter une fonction de vérification des lettres présente dans Grille
    // pour appeler ici
    public boolean contientLettres(String mot) {
        List<Lettre> copie = new ArrayList<>(lettres);

        for (char c : mot.toUpperCase().toCharArray()) {
            int index = -1;
            for (int i = 0; i < copie.size(); i++) {
                if (!copie.get(i).estJoker() && copie.get(i).getCaractere() == c) {
                    index = i;
                    break;
                }
            }
            if (index == -1) {
                for (int i = 0; i < copie.size(); i++) {
                    if (copie.get(i).estJoker()) {
                        index = i;
                        break;
                    }
                }
            }
            if (index == -1) {
                return false;
            }
            copie.remove(index);
        }
        return true;
    }


    public List<Lettre> getLettres() {
        return lettres;
    }


}
