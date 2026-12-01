import java.util.*;

public class Mediatheque {
    protected ArrayList<Client> clients;
    protected static int tabGenre[];

    public void ajoutClient(String nom){
        Client c = new Client(nom);
        clients.add(c);
    }

    public void ajoutEmprunt(String nomClient, int numDoc){
        Client c = new Client(nomClient);
        clients.add(c);
        c.ajoutEmprunt(numDoc);
    }

    public void afficheStat(){

    }

    public void afficheClients(){
        for(Client c : clients){
            System.out.println(c.toString());
        }
    }

    public static int[] getTabGenre() {
        return tabGenre;
    }
}
