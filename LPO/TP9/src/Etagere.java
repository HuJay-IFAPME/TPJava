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
        int i;
        for (i = position -1; i < livres.length; i++) {
            if (livres[i] == null){
                break;
            }
        }
        for (j = position -1; i >0 ; i--){
            if (livres[i] == null){
                break;
            }
        }

        //        if (position > 0 && position <= livres.length){
//            if(livres[position-1] == null) {
//                livres[position - 1] = livre.getTitre();
//                System.out.println("Vous avez ajouté " + livre.getTitre());
//            }
//        } else {
//            throw new EtagerePleineException("Nombre maximum de livres atteint");
//        }
    }
}
