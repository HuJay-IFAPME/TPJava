import java.util.Arrays;

public class Client {
    protected String nom;
    protected int[] tabEmprunt;
    private int nbDocTabEmprunt = 0;

    public Client(String nom) {
        this.nom = nom;
        this.tabEmprunt = new int[4];
    }

    public void ajoutEmprunt(Document document) {
        if (this.nbDocTabEmprunt < 4) {
            this.tabEmprunt[this.nbDocTabEmprunt++] = document.getNumDoc();
            document.rendreIndisponible();
        } else
            throw new ArrayIndexOutOfBoundsException("Nombre d'emprunts maximal atteint (4)");
    }

    public String toString(){
        return "Nom: "+nom+"\n Emprunts: "+ Arrays.toString(tabEmprunt);
        // OU on crée une liste
//        String str = "";
//        for (int i=0; i<this.nbDocTabEmprunt; i++){
//            str += this.tabEmprunt[i]+"\n";
//        }
//        return "Nom: "+nom+"\n Emprunts: "+str;
    }

    public String getNom() {
        return nom;
    }
}