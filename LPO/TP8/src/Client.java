import java.util.Arrays;

public class Client {
    protected String nom;
    protected int[] tabEmprunt =  new int[4];

    public Client(String nom) {
        this.nom = nom;
    }

    public void ajoutEmprunt(int numDoc) throws ArrayIndexOutOfBoundsException {
        if(this.tabEmprunt.length>4){ // ou 3 ? A voir si c'est l'indice ou non lors des tests
            throw new ArrayIndexOutOfBoundsException("Nombre d'emprunts maximal atteint (4)");
        }
        this.tabEmprunt [numDoc] = numDoc;
    }

    public String toString(){
        return "Nom: "+nom+"\n Emprunts: "+ Arrays.toString(tabEmprunt);
    }

    public String getNom() {
        return nom;
    }
}