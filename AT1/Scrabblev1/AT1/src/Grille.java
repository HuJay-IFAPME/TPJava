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

    public boolean estPlacementValide(String mot, int ligne, int col, char sens){
        for(int i=0;i<cases.length;i++){
            for(int j=0;j<cases[i].length;j++){

            }
        }
        return false;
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

    public void placerMot(String mot, int ligne, int col, char sens){

    }

    public Case getCase(int ligne, int col){
        return cases[ligne][col];
    }
}