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

    public boolean estPlacementValide(String mot, int ligne, int col, char sens) {
        mot = mot.toUpperCase();
        int longueur = mot.length();

        // Verif de la taille
        if(longueur < 2){
            return false;
        }
        if(sens != 'H' && sens != 'V'){
            return false;
        }
        if(ligne < 0 || col < 0 || ligne > 14 || col > 14){
            return false;
        }
        if(sens == 'H' && col + longueur > 15){
            return false;
        }
        if(sens == 'V' && ligne + longueur > 15){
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
        boolean passeParCentre = false;
        boolean toucheLePlateau = false;
        boolean auMoinsUneNouvelle = false;

        for (int i = 0; i < longueur; i++) {
            int l;
            int c;
            if(sens == 'H'){
                l = ligne;
                c = col + i;
            }else{
                l = ligne + i;
                c = col;
            }

            if(l == 7 && c == 7){
                passeParCentre = true;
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
                toucheLePlateau = true;
            }else{
                auMoinsUneNouvelle = true;

                // juxtaposition de deux lettres > haut, bas, gauche, droite
                if(l > 0  && cases[l - 1][c].estOccupee()){
                    toucheLePlateau = true;
                }
                if(l < 14 && cases[l + 1][c].estOccupee()){
                    toucheLePlateau = true;
                }
                if(c > 0  && cases[l][c - 1].estOccupee()){
                    toucheLePlateau = true;
                }
                if(c < 14 && cases[l][c + 1].estOccupee()){
                    toucheLePlateau = true;
                }
            }
        }

        // Verif finale : 1er coup centré, sinon connexion au reste du jeu
        if (grilleVide) {
            return passeParCentre;
        }
        return toucheLePlateau && auMoinsUneNouvelle;
    }

    // Renvoie les lettres du mot qui ne sont pas déjà sur la grille
    public String lettresManquantes(String mot, int ligne, int col, char sens) {
        StringBuilder manquantes = new StringBuilder();
        for (int i = 0; i < mot.length(); i++) {
            int l = (sens == 'H') ? ligne : ligne + i;
            int c = (sens == 'H') ? col + i : col;
            if (!cases[l][c].estOccupee()) {
                manquantes.append(mot.charAt(i));
            }
        }
        return manquantes.toString();
    }

    public void placerMot(String mot, int ligne, int col, char sens, List<Lettre> aPlacer) {
        int index = 0;
        for (int i = 0; i < mot.length(); i++) {
            int l;
            int c;
            if(sens == 'H'){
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