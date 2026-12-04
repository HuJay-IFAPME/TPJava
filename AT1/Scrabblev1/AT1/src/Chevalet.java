import Exceptions.ChevaletPleinException;

import java.util.*;

public class Chevalet {
    private List <Lettre> lettres;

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
    public boolean contientLettres(String mot){
        for (char c : mot.toCharArray()){
            if (lettres.contains(new Lettre(c))){
                return true;
            }
        }
        return false;
    }


    public List<Lettre> getLettres() {
        return lettres;
    }

    public void setLettres(List<Lettre> lettres) {
        this.lettres = lettres;
    }


}
