import Exceptions.CaseOccupeeException;

import java.util.*;

public class Grille {
    private Case[][] cases;

    public Grille() {
        initialiser();
    }

    public void afficherGrille(){
        for (int ligne = 0; ligne < cases.length; ligne++) {
            for (int col = 0;  col < cases[ligne].length; col++) {
                Lettre lettre = cases[ligne][col].getLettre();
                if(lettre == null){
                    System.out.print("[ ]");
                }
                else{
                    System.out.print("["+lettre.getCaractere()+"]");
                }
            }
            System.out.println();
        }
    }

    private void initialiser(){
        this.cases = new Case[15][15];
        for(int ligne = 0; ligne < cases.length; ligne++){
            for(int col = 0;  col < cases[ligne].length; col++){
                cases[ligne][col] = new Case();
            }
        }
    }

    public boolean estPlacementValide(String mot, int ligne, int col, String sens) {
        mot = mot.toUpperCase();
        int longueur = mot.length();

        // Verif de la taille
        if(longueur < 2){
            return false;
        }
        if(!sens.equals("horizontal") && !sens.equals("vertical")){
            return false;
        }
        if(ligne < 0 || col < 0 || ligne > 14 || col > 14){
            return false;
        }
        if(sens.equals("horizontal") && col + longueur > 15){
            return false;
        }
        if(sens.equals("vertical") && ligne + longueur > 15){
            return false;
        }

        // Verif grille vide
        boolean grilleVide = true;
        for (int i = 0; i < cases.length; i++) {
            for (int j = 0; j < cases[i].length; j++) {
                if (cases[i][j].estOccupee()) {
                    grilleVide = false;
                }
            }
        }

        // Verif des cases
        boolean Centre = false;
        boolean motRelie = false;
        boolean lettreNouvelle = false;

        for (int i = 0; i < longueur; i++) {
            int l;
            int c;
            if(sens.equals("horizontal")){
                l = ligne;
                c = col + i;
            }else{
                l = ligne + i;
                c = col;
            }

            if(l == 7 && c == 7){
                Centre = true;
            }

            if (cases[l][c].estOccupee()) {
                // Croisement de mots
                Lettre posee = cases[l][c].getLettre();

                char effective;
                if(posee.estJoker()){
                    effective = posee.getLettreRepresentee();
                }else{
                    effective = posee.getCaractere();
                }

                if(effective != mot.charAt(i)){
                    return false;
                }
                motRelie = true;
            }else{
                lettreNouvelle = true;

                // juxtaposition de deux lettres > haut, bas, gauche, droite
                if(l > 0  && cases[l - 1][c].estOccupee()){
                    motRelie = true;
                }
                if(l < 14 && cases[l + 1][c].estOccupee()){
                    motRelie = true;
                }
                if(c > 0  && cases[l][c - 1].estOccupee()){
                    motRelie = true;
                }
                if(c < 14 && cases[l][c + 1].estOccupee()){
                    motRelie = true;
                }
            }
        }

        // Verif finale : 1er coup centré, sinon connexion au reste du jeu
        if (grilleVide) {
            return Centre;
        }
        return motRelie && lettreNouvelle;
    }

    // Renvoie les lettres du mot qui ne sont pas déjà sur la grille
    public String lettresManquantes(String mot, int ligne, int col, String sens) {
        StringBuilder manquantes = new StringBuilder();
        for (int i = 0; i < mot.length(); i++) {
            int l;
            int c;
            if (sens.equals("horizontal")){
                l = ligne;
                c = col + i;
            }else {
                l = ligne + i;
                c = col;
            }
            if (!cases[l][c].estOccupee()) {
                manquantes.append(mot.charAt(i));
            }
        }
        return manquantes.toString();
    }

    public void placerMot(String mot, int ligne, int col, String sens, List<Lettre> aPlacer) {
        int index = 0;
        for (int i = 0; i < mot.length(); i++) {
            int l;
            int c;
            if(sens.equals("horizontal")){
                l = ligne;
                c = col + i;
            }else{
                l = ligne + i;
                c = col;
            }

            if(!cases[l][c].estOccupee()){
                try {
                    cases[l][c].placerLettre(aPlacer.get(index));
                }catch (CaseOccupeeException e){
                    System.out.println("Erreur : "+e.getMessage());
                }
                index++;
            }
        }
    }

    public Case getCase(int ligne, int col){
        return cases[ligne][col];
    }
}