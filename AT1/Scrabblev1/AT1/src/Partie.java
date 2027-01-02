import java.util.*;
import Exceptions.ChevaletPleinException;

public class Partie {
    private Joueur joueur;
    private Grille grille;
    private Sac sac;
    private Dictionnaire dictionnaire;

    public Partie(String nom, String fichierDictionnaire) {
        this.joueur = new Joueur(nom);
        this.grille = new Grille();
        this.sac = new Sac();
        this.dictionnaire = new Dictionnaire();
        dictionnaire.chargerFichier(fichierDictionnaire);
    }

    public void demarrer(){
        Chevalet chevalet = joueur.getChevalet();
        while (chevalet.getLettres().size() <7 && !sac.estVide()){
            try{
                chevalet.ajouterLettre(sac.piocher());
            }catch (ChevaletPleinException e){
                System.out.println(e.getMessage());
            }
        }

        while (!sac.estVide() && !chevalet.estVide()){
            boolean coupJoueur = jouerTour();
            if (!coupJoueur){
                System.out.println("Coup refusé");
            }
        }
        terminer();
    }

    public boolean jouerTour(){
        Scanner sc = new Scanner(System.in);
        Chevalet chevalet = joueur.getChevalet();

        //Afficher grille, chevalet et score + saisie du mot
        grille.afficherGrille();
        System.out.println("Chevalet : ");
        for (Lettre l : chevalet.getLettres()){
            System.out.println("("+l.getCaractere()+":"+l.getValeur()+")");
        }
        System.out.println();
        System.out.println("Score : "+joueur.getScore());

        System.out.println("Mot : ");
        String mot = sc.nextLine();
        mot = mot.toUpperCase();

        int ligne;
        int col;
        try{
            System.out.println("Choisissez une ligne (1-15) :  ");
            ligne = sc.nextInt() -1;
            System.out.println("Choisissez une colonne (1-15) : ");
            col = sc.nextInt() -1;
        }catch (InputMismatchException e){
            System.out.println("Placement invalide");
            sc.nextLine(); //flush de la saisie
            return false;
        }
        sc.nextLine();

        System.out.println("Sens (horizontal/vertical) : ");
        String sens = sc.nextLine();
        sens.toLowerCase();

        //verif depuis les autres class
        if (!dictionnaire.estValide(mot)){
            System.out.println("Mot inexistant");
            return false;
        }

        if(!grille.estPlacementValide(mot, ligne, col, sens)){
            System.out.println("Placement invalide");
            return false;
        }

        if (!chevalet.contientLettres(grille.lettresManquantes(mot, ligne, col, sens))){
            System.out.println("Il vous manque des lettres");
            return false;
        }

        //placement du mot
        List<Lettre> aPlacer = new ArrayList<>();
        for(int i = 0; i <grille.lettresManquantes(mot, ligne, col, sens).length(); i++) {
            char voulue = grille.lettresManquantes(mot, ligne, col, sens).charAt(i);
            Lettre choisie = null;

            for (Lettre lettre : chevalet.getLettres()) {
                if (choisie == null && !lettre.estJoker() && lettre.getCaractere() == voulue) {
                    choisie = lettre;
                }
            }

            if (choisie != null) {
                chevalet.retirerLettre(choisie);
                aPlacer.add(choisie);
            }else {
                Lettre joker = null;
                for (Lettre lettre : chevalet.getLettres()) {
                    if(joker == null && lettre.estJoker()) {
                        joker = lettre;
                    }
                }
                chevalet.retirerLettre(joker);
                aPlacer.add(joker);
            }
        }

        grille.placerMot(mot, ligne, col, sens, aPlacer);

        //maj du score
        int points = 0;
        for(int i =0; i<mot.length(); i++){
            int l;
            int c;
            if(sens.equals("horizontal")){
                l = ligne;
                c = col+i;
            }else {
                l = ligne+i;
                c = col;
            }
            points += grille.getCase(l, c).getLettre().getValeur();
        }

        //bonus bingo
        if(aPlacer.size() == 7){
            points +=50;
        }
        joueur.ajouterPoints(points);

        //nouvelle pioche
        while(chevalet.getLettres().size() < 7 && !sac.estVide()){
            try{
                chevalet.ajouterLettre(sac.piocher());
            }catch (ChevaletPleinException e){
                System.out.println(e.getMessage());
            }
        }
        return true;
    }

    public void terminer(){
        System.out.println("Partie terminée. Score final : "+joueur.getScore());
    }
}
