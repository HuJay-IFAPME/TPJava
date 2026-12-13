public class Etagere {
    private String[] livres;

    public Etagere(String[] livres) {
        this.livres = livres;
    }

    public void afficher(){
        for(String livre : livres){
            System.out.println(livre);
        }
    }

    public void ajouterLivre(Livre livre) throws EtagerePleineException{
        for (int i = 0; i < livres.length; i++) {
            if (livres[i] == null){
                livres[i] = livre.getTitre();
                System.out.println("Vous avez ajouté "+livre.getTitre());
                return;
            }
        }
        throw new EtagerePleineException("Nombre maximum de livres atteint");
    }

    public void ajouterLivre(Livre livre, int position) throws EtagerePleineException{

        //vérification de la position (valide ou pas)
        if (position < 1 || position > livres.length){
            throw new IllegalArgumentException("Position non valide");
        }

        int i; // variable pour stocker la case libre

        //vérif vers la droite
        for (i = position -1; i < livres.length; i++) {
            if (livres[i] == null){
                break;
            }
        }

        // Décalage + placement du livre
        if (i < livres.length){
            for (int j = i; j > position -1; j--){
                livres[j] = livres[j-1];
            }
            livres[position-1] = livre.getTitre();
            System.out.println("Livre rangé à la position "+position);
        }else { // Lancement de la boucle côté gauche si pas de place à droite + placement
            for (i = position -2; i >=0 ; i--){
                if (livres[i] == null){
                    break;
                }
            }
            if (i >= 0){
                for (int j = i; j <= position -2; j++) {
                    livres[j] = livres[j+1];
                }
                livres[position-1] = livre.getTitre();
                System.out.println("Livre rangé à la position "+position);
            } else{
                throw new EtagerePleineException("Nombre maximum de livres atteint");
            }
        }
    }

    public String lireTitre(String isbn){
        return Livre.
    }
}
