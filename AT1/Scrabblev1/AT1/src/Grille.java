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

    public void placerMot(String mot, int ligne, int col, char sens){

    }

    public Case getCase(int ligne, int col){
        return cases[ligne][col];
    }
}